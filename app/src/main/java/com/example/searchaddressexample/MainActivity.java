package com.example.searchaddressexample;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.searchaddressexample.BuildConfig;
import com.kakao.vectormap.*;
// 상단 import에 추가
import com.kakao.vectormap.camera.CameraUpdateFactory;
import com.kakao.vectormap.LatLng;   // (IDE가 model.LatLng로 안내하면 그걸로)


public class MainActivity extends AppCompatActivity {
    private MapView mapView;
    private boolean mapReady = false;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1) SDK 명시 초기화
        KakaoMapSdk.init(this, BuildConfig.KAKAO_MAP_KEY);
        Log.d("KakaoMap", "KEY=" + BuildConfig.KAKAO_MAP_KEY);

        setContentView(R.layout.activity_main);

        mapView = findViewById(R.id.map_view);

        // 2) 지도 시작 + 콜백 로그
        mapView.start(new MapLifeCycleCallback() {
            @Override public void onMapDestroy() {}
            @Override public void onMapError(Exception e) {
                Log.e("KakaoMap", "onMapError: " + e.getMessage(), e);
                Toast.makeText(MainActivity.this, "Map error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }, new KakaoMapReadyCallback() {
            @Override public void onMapReady(KakaoMap kakaoMap) {
                mapReady = true;
                Log.d("KakaoMap", "onMapReady");
                // 3) 보이는 변화: 서울로 카메라 이동
                kakaoMap.moveCamera(CameraUpdateFactory.newCenterPosition(
                        LatLng.from(37.5665, 126.9780),  // 서울시청
                        15 /*zoom*/
                ));
            }
        });
    }

    @Override protected void onResume() { super.onResume(); if (mapReady) mapView.resume(); }
    @Override protected void onPause()  { if (mapReady) mapView.pause();  super.onPause(); }
}
