package com.example.searchaddressexample;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;


public class SearchActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_activitiy);

        WebView webView=findViewById(R.id.webVIEW);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new BridgeInterface(), "Android");
        webView.setWebViewClient(new WebViewClient(){
            @Override
            public void onPageFinished(WebView view, String url) {
                webView.loadUrl("javascript:sample2_execDaumPostcode();");
            }
        });
        //최초 웹뷰 로드 여기서 지도 웹 띄우는듯하다. html파일. firebase 호스팅
        webView.loadUrl("https://searchadress-7d173.web.app");

    }


    private class BridgeInterface {
        @JavascriptInterface
        public void processDATA(String data){
            // 다음(카카오) 주소 검색 결과 api 결과 값이 브릿지 통로를 통해 전달 받는다 form javaScripts
            Intent intent= new Intent();
            intent.putExtra("Data",data);
            setResult(RESULT_OK,intent);
            finish();
        }
    }
}