package com.tagcommander.lib.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public interface ITCDynamicStore {
    void addData(TCDynamicStore tCDynamicStore);

    void addData(String str, String str2);

    String getData(String str);

    String removeData(String str);
}
