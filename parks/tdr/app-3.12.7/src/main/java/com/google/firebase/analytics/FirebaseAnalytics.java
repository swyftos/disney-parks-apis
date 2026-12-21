package com.google.firebase.analytics;

import S4.u;
import W4.C2005m;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.measurement.F0;
import com.google.firebase.installations.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile FirebaseAnalytics f31741b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F0 f31742a;

    public FirebaseAnalytics(F0 f10) {
        C2608m.l(f10);
        this.f31742a = f10;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f31741b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f31741b == null) {
                        f31741b = new FirebaseAnalytics(F0.t(context, null, null, null, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f31741b;
    }

    @Keep
    public static u getScionFrontendApiImplementation(Context context, Bundle bundle) {
        F0 f0T = F0.t(context, null, null, null, bundle);
        if (f0T == null) {
            return null;
        }
        return new a(f0T);
    }

    public void a(String str, Bundle bundle) {
        this.f31742a.H(str, bundle);
    }

    public void b(String str) {
        this.f31742a.f(str);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) C2005m.b(c.s().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f31742a.d(activity, str, str2);
    }
}
