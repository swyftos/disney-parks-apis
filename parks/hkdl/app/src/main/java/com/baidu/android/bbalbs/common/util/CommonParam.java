package com.baidu.android.bbalbs.common.util;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class CommonParam {
    private static final boolean DEBUG = false;
    private static final String TAG = "CommonParam";

    public static String getCUID(Context context) {
        DeviceId.setCuidDataShable(context, true);
        return DeviceId.getCUID(context);
    }
}
