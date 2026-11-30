package com.baidu.mapapi.map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
interface IBackgroundDrawLayer {
    void onCreate();

    void onDestroy();

    void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy);

    void onSizeChanged(int i, int i2);

    void onUpdated();
}
