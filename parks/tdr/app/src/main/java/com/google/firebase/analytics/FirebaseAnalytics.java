package com.google.firebase.analytics;

import T4.u;
import X4.C0769m;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.F0;
import com.google.firebase.installations.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class FirebaseAnalytics {
    private static volatile FirebaseAnalytics b;
    private final F0 a;

    public FirebaseAnalytics(F0 f0) {
        C0819m.l(f0);
        this.a = f0;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (b == null) {
                        b = new FirebaseAnalytics(F0.t(context, null, null, null, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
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
        this.a.H(str, bundle);
    }

    public void b(String str) {
        this.a.f(str);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) C0769m.b(c.s().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.a.d(activity, str, str2);
    }
}
