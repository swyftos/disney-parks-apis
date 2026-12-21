package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@TargetApi(14)
final class T2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ U2 f29741a;

    /* synthetic */ T2(U2 u10, S4.t tVar) {
        this.f29741a = u10;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        T2 t10;
        W1 w10;
        try {
            try {
                this.f29741a.f30193a.b().v().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null) {
                    w10 = this.f29741a.f30193a;
                } else {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        w10 = this.f29741a.f30193a;
                    } else {
                        this.f29741a.f30193a.N();
                        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        String str = ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto";
                        String queryParameter = data.getQueryParameter("referrer");
                        t10 = this;
                        try {
                            this.f29741a.f30193a.a().z(new S2(t10, bundle == null, data, str, queryParameter));
                            w10 = t10.f29741a.f30193a;
                        } catch (RuntimeException e10) {
                            e = e10;
                            t10.f29741a.f30193a.b().r().b("Throwable caught in onActivityCreated", e);
                            w10 = t10.f29741a.f30193a;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                t10.f29741a.f30193a.K().z(activity, bundle);
                throw th;
            }
        } catch (RuntimeException e11) {
            e = e11;
            t10 = this;
        } catch (Throwable th2) {
            th = th2;
            t10 = this;
            t10.f29741a.f30193a.K().z(activity, bundle);
            throw th;
        }
        w10.K().z(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f29741a.f30193a.K().A(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f29741a.f30193a.K().B(activity);
        W3 w3M = this.f29741a.f30193a.M();
        w3M.f30193a.a().z(new P3(w3M, w3M.f30193a.c().c()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        W3 w3M = this.f29741a.f30193a.M();
        w3M.f30193a.a().z(new O3(w3M, w3M.f30193a.c().c()));
        this.f29741a.f30193a.K().C(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f29741a.f30193a.K().D(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
