package com.kerim.muzik;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {
    private WebView web;
    private static final int PICK_AUDIO = 44;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView view,
                android.webkit.ValueCallback<Uri[]> callback,
                FileChooserParams params) {
                fileCallback = callback;
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("audio/*");
                startActivityForResult(i, PICK_AUDIO);
                return true;
            }
        });
        web.addJavascriptInterface(new Bridge(this), "Android");
        web.loadUrl("file:///android_asset/index.html");
    }

    private android.webkit.ValueCallback<Uri[]> fileCallback;
    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_AUDIO && fileCallback != null) {
            Uri[] result = (resultCode == RESULT_OK && data != null && data.getData() != null)
                ? new Uri[]{data.getData()} : null;
            fileCallback.onReceiveValue(result);
            fileCallback = null;
        }
    }

    public class Bridge {
        Context context;
        Bridge(Context c) { context = c; }

        @JavascriptInterface public void download(String url, String filename) {
            try {
                Uri uri = Uri.parse(url);
                if (!("https".equalsIgnoreCase(uri.getScheme()))) {
                    Toast.makeText(context, "Yalnızca HTTPS indirmeleri desteklenir.", Toast.LENGTH_LONG).show();
                    return;
                }
                DownloadManager.Request req = new DownloadManager.Request(uri);
                req.setTitle(filename == null || filename.isEmpty() ? "KERİM MÜZİK" : filename);
                req.setDescription("KERİM MÜZİK indirmesi");
                req.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                req.setDestinationInExternalPublicDir(Environment.DIRECTORY_MUSIC, "KERIM_MUZIK/" +
                    ((filename == null || filename.isEmpty()) ? "muzik_dosyasi" : filename.replaceAll("[^a-zA-Z0-9._ -]", "_")));
                DownloadManager dm = (DownloadManager) context.getSystemService(DOWNLOAD_SERVICE);
                dm.enqueue(req);
                Toast.makeText(context, "İndirme başlatıldı. Music/KERIM_MUZIK klasörünü kontrol et.", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                Toast.makeText(context, "İndirme başlatılamadı: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }

        @JavascriptInterface public void openUrl(String url) {
            try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
            catch (Exception e) { Toast.makeText(context, "Bağlantı açılamadı.", Toast.LENGTH_SHORT).show(); }
        }
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
