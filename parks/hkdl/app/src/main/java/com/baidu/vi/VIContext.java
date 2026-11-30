package com.baidu.vi;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class VIContext {
    static Context a;

    public static Context getContext() {
        return a;
    }

    public static void init(Context context) {
        a = context;
    }
}
