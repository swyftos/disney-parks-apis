package com.braze.requests.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.dispatch.h;
import com.braze.managers.j1;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static SharedPreferences a(h hVar, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        t.f(hVar, "dispatchDataProvider");
        t.f(str, "filePrefix");
        t.f(str2, "specificName");
        j1 j1Var = (j1) hVar.f();
        Context contextB = j1Var.b();
        SharedPreferences sharedPreferences = contextB.getSharedPreferences(str + "." + str2 + StringUtils.getCacheFileSuffix(contextB, j1Var.c(), j1Var.a()), 0);
        t.e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
