package com.animeshiki.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.graphics.Color;
import android.view.View;
import android.view.WindowManager;
import android.content.pm.ApplicationInfo;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(Color.rgb(16, 9, 29));
        getWindow().setNavigationBarColor(Color.rgb(16, 9, 29));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(16, 9, 29));

        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setLoadsImagesAutomatically(true);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);

        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        setContentView(webView);

        try {
            InputStream is = getAssets().open("index.html");
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] data = new byte[4096];
            int n;

            while ((n = is.read(data)) != -1) {
                buffer.write(data, 0, n);
            }

            is.close();

            String html = buffer.toString("UTF-8");
            webView.loadDataWithBaseURL(
                "https://animeshiki.local/",
                html,
                "text/html",
                "UTF-8",
                null
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
