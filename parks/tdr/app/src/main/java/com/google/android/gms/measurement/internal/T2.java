package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@TargetApi(14)
final class T2 implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ U2 a;

    /* synthetic */ T2(U2 u2, T4.t tVar) {
        this.a = u2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        T2 t2;
        W1 w1;
        try {
            try {
                this.a.a.b().v().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    w1 = this.a.a;
                } else {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        w1 = this.a.a;
                    } else {
                        this.a.a.N();
                        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        String str = ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto";
                        String queryParameter = data.getQueryParameter("referrer");
                        t2 = this;
                        try {
                            this.a.a.a().z(new S2(t2, bundle == null, data, str, queryParameter));
                            w1 = t2.a.a;
                        } catch (RuntimeException e) {
                            e = e;
                            t2.a.a.b().r().b("Throwable caught in onActivityCreated", e);
                            w1 = t2.a.a;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                t2.a.a.K().z(activity, bundle);
                throw th;
            }
        } catch (RuntimeException e2) {
            e = e2;
            t2 = this;
        } catch (Throwable th2) {
            th = th2;
            t2 = this;
            t2.a.a.K().z(activity, bundle);
            throw th;
        }
        w1.K().z(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.a.a.K().A(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.a.a.K().B(activity);
        W3 w3M = this.a.a.M();
        w3M.a.a().z(new P3(w3M, w3M.a.c().c()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        W3 w3M = this.a.a.M();
        w3M.a.a().z(new O3(w3M, w3M.a.c().c()));
        this.a.a.K().C(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.a.a.K().D(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
