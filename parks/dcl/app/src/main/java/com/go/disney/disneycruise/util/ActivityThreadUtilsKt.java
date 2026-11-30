package com.go.disney.disneycruise.util;

import android.annotation.SuppressLint;
import android.app.Application;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityThreadUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\u0002"}, d2 = {"getApplication", "Landroid/app/Application;", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActivityThreadUtilsKt {
    @SuppressLint({"PrivateApi"})
    public static final Application getApplication() {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.app.Application");
            return (Application) objInvoke;
        } catch (ClassNotFoundException unused) {
            DLog.d("failed getting application from ActivityThread", new Object[0]);
            return null;
        } catch (Exception unused2) {
            DLog.d("failed getting application from ActivityThread", new Object[0]);
            return null;
        }
    }
}
