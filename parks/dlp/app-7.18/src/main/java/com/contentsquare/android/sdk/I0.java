package com.contentsquare.android.sdk;

import android.app.Activity;
import androidx.core.util.Consumer;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class I0 implements Consumer<Activity> {
    public final /* synthetic */ J0 a;

    public I0(J0 j0) {
        this.a = j0;
    }

    public final void accept(Object obj) {
        Activity activity = (Activity) obj;
        this.a.b.a.remove(PreferencesKey.IS_HIDE_EVENT_PENDING);
        this.a.b.a.remove(PreferencesKey.SCHEDULED_APP_HIDE_EVENT);
        J0 j0 = this.a;
        Runnable runnable = j0.o;
        if (runnable != null) {
            j0.l.d("canceling hide event event");
            j0.n.removeCallbacks(runnable);
        } else {
            G.a aVar = (G.a) E1.a(j0.f, 1);
            j0.l.i("Starting with Session number: " + aVar.h);
            j0.l.d("sending show event");
            j0.c.a(aVar);
        }
        J0 j1 = this.a;
        j1.m = activity;
        if (activity == null) {
            j1.l.d("[onActivityResumed]: the activity was null when trying to call interceptors");
            return;
        }
        C0200h5 c0200h5 = j1.h;
        j1.e.getClass();
        c0200h5.b(C0180f5.b);
        ((C0227k2) this.a.g).a(activity);
        this.a.k.a(activity);
        String canonicalName = activity.getClass().getCanonicalName();
        if (canonicalName != null) {
            L2 l2 = this.a.a;
            l2.getClass();
            Intrinsics.checkNotNullParameter(canonicalName, "name");
            E1 eventsBuildersFactory = l2.k.getEventsBuildersFactory();
            Intrinsics.checkNotNullExpressionValue(eventsBuildersFactory, "csApplicationModule.eventsBuildersFactory");
            C0184g.a aVar2 = (C0184g.a) E1.a(eventsBuildersFactory, 30);
            aVar2.k = canonicalName;
            l2.c.a(aVar2);
        }
    }
}
