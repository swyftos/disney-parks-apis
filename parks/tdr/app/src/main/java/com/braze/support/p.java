package com.braze.support;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.braze.support.p;
import com.google.android.gms.common.GoogleApiAvailability;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f15374a = new p();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean a(Context context) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        final int iG = GoogleApiAvailability.m().g(context);
        if (iG == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15374a, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.j1
                public final Object invoke() {
                    return p.b();
                }
            }, 7, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15374a, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.k1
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean b(Context context) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.getPackageManager().getPackageInfo("com.google.android.gsf", PackageManager.PackageInfoFlags.of(0L));
                return true;
            }
            context.getPackageManager().getPackageInfo("com.google.android.gsf", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15374a, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: c3.i1
                public final Object invoke() {
                    return p.c();
                }
            }, 4, (Object) null);
            return false;
        }
    }

    public static final String a(int i5) {
        return "Google Play Services is unavailable. Connection result: " + i5;
    }
}
