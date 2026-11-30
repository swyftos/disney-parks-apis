package com.baidu.mapapi.search.route.v2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface RoutePlanResultCallback<T> {
    void failed(int i, String str);

    void success(T t);
}
