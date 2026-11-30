package com.braze.requests.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.dispatch.h;
import com.braze.managers.e1;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class d {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static SharedPreferences a(h hVar, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
        Intrinsics.checkNotNullParameter(str, "filePrefix");
        Intrinsics.checkNotNullParameter(str2, "specificName");
        e1 e1Var = (e1) hVar.f();
        Context contextB = e1Var.b();
        SharedPreferences sharedPreferences = contextB.getSharedPreferences(str + "." + str2 + StringUtils.getCacheFileSuffix(contextB, e1Var.c(), e1Var.a()), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
