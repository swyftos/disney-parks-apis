package com.baidu.mapapi.search.poi.v3;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface PoiPlaceResultCallback<T> {
    void failed(int i, String str);

    void success(T t);
}
