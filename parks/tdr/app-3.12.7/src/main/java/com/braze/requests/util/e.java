package com.braze.requests.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.dispatch.h;
import com.braze.managers.j1;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e {
    public static SharedPreferences a(h dispatchDataProvider, String filePrefix, String specificName) throws NoSuchAlgorithmException {
        C4448t.f(dispatchDataProvider, "dispatchDataProvider");
        C4448t.f(filePrefix, "filePrefix");
        C4448t.f(specificName, "specificName");
        j1 j1Var = (j1) dispatchDataProvider.f();
        Context contextB = j1Var.b();
        SharedPreferences sharedPreferences = contextB.getSharedPreferences(filePrefix + "." + specificName + StringUtils.getCacheFileSuffix(contextB, j1Var.c(), j1Var.a()), 0);
        C4448t.e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
