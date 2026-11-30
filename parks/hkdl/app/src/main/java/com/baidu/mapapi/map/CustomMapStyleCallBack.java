package com.baidu.mapapi.map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface CustomMapStyleCallBack {
    boolean onCustomMapStyleLoadFailed(int i, String str, String str2);

    boolean onCustomMapStyleLoadSuccess(boolean z, String str);

    boolean onPreLoadLastCustomMapStyle(String str);
}
