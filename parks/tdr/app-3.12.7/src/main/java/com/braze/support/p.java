package com.braze.support;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.braze.support.p;
import com.google.android.gms.common.GoogleApiAvailability;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f24852a = new p();

    public static final boolean a(Context context) {
        C4448t.f(context, "context");
        final int iG = GoogleApiAvailability.m().g(context);
        if (iG == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24852a, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.j1
                @Override // Ka.a
                public final Object invoke() {
                    return p.b();
                }
            }, 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24852a, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.k1
            @Override // Ka.a
            public final Object invoke() {
                return p.a(iG);
            }
        }, 7, (Object) null);
        return false;
    }

    public static final String b() {
        return "Google Play Services is available.";
    }

    public static final String c() {
        return "Unexpected exception while checking for com.google.android.gsf";
    }

    public static final boolean b(Context context) {
        C4448t.f(context, "context");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.getPackageManager().getPackageInfo("com.google.android.gsf", PackageManager.PackageInfoFlags.of(0L));
                return true;
            }
            context.getPackageManager().getPackageInfo("com.google.android.gsf", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24852a, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: b3.i1
                @Override // Ka.a
                public final Object invoke() {
                    return p.c();
                }
            }, 4, (Object) null);
            return false;
        }
    }

    public static final String a(int i10) {
        return "Google Play Services is unavailable. Connection result: " + i10;
    }
}
