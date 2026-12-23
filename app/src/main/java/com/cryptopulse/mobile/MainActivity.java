package com.cryptopulse.mobile;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state){super.onCreate(state);WebView w=new WebView(this);setContentView(w);w.setWebViewClient(new WebViewClient());w.setWebChromeClient(new WebChromeClient());w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.loadUrl("file:///android_asset/index.html");}
}
