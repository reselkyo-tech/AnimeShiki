package com.animeshiki.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.graphics.Color;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(Color.rgb(16,9,29));
        getWindow().setNavigationBarColor(Color.rgb(16,9,29));

        WebView w = new WebView(this);
        w.setBackgroundColor(Color.rgb(16,9,29));

        WebSettings s = w.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setLoadsImagesAutomatically(true);

        w.setWebViewClient(new WebViewClient());
        w.setWebChromeClient(new WebChromeClient());

        setContentView(w);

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

            w.loadDataWithBaseURL(
                "https://api.axai.my.id/",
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
        super.onBackPressed();
    }
}
