package com.shop.accounting;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
public class MainActivity extends Activity{
 WebView w;
 @Override protected void onCreate(Bundle b){
  super.onCreate(b);
  w=new WebView(this);setContentView(w);
  WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
  w.setWebViewClient(new WebViewClient());w.setWebChromeClient(new WebChromeClient());
  w.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onBackPressed(){
  w.evaluateJavascript("window.back&&window.back()",v->{if(!"true".equals(v))finish();});
 }
}
