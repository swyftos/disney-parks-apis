package com.unity3d.player;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: renamed from: com.unity3d.player.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class C0076n {
    private static C0076n d;
    private wa0.a a;
    private HashSet b;
    private Object c;

    private C0076n(Context context) {
        if (d != null) {
            throw new RuntimeException("AssetPackManagerWrapper should be created only once. Use getInstance() instead.");
        }
        this.a = com.google.android.play.core.assetpacks.c.a(context);
        this.b = new HashSet();
    }

    public static C0076n a(Context context) {
        if (d == null) {
            d = new C0076n(context);
        }
        return d;
    }

    public final void b(String str) {
        this.a.d(str);
    }

    public final Object a(IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        C0064h c0064h = new C0064h(this, iAssetPackManagerDownloadStatusCallback, Looper.myLooper());
        this.a.g(c0064h);
        return c0064h;
    }

    public final String a(String str) {
        com.google.android.play.core.assetpacks.b bVarC = this.a.c(str);
        return bVarC == null ? "" : bVarC.b();
    }

    public final void a(Activity activity, IAssetPackManagerMobileDataConfirmationCallback iAssetPackManagerMobileDataConfirmationCallback) {
        this.a.a(activity).addOnSuccessListener(new C0068j(iAssetPackManagerMobileDataConfirmationCallback));
    }

    public final void a(Object obj) {
        if (obj instanceof C0064h) {
            this.a.f((C0064h) obj);
        }
    }

    public final void a(String[] strArr) {
        this.a.h(Arrays.asList(strArr));
    }

    public final void a(String[] strArr, IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        for (String str : strArr) {
            this.a.e(Collections.singletonList(str)).addOnCompleteListener(new C0070k(str, iAssetPackManagerDownloadStatusCallback));
        }
    }

    public final void a(String[] strArr, IAssetPackManagerStatusQueryCallback iAssetPackManagerStatusQueryCallback) {
        this.a.e(Arrays.asList(strArr)).addOnCompleteListener(new C0074m(strArr, iAssetPackManagerStatusQueryCallback));
    }
}
