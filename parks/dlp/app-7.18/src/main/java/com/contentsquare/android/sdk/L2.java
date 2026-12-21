package com.contentsquare.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import com.contentsquare.android.internal.features.initialize.CsRuntimeModule;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class L2 implements C0357x5.a {

    @NotNull
    public final Application a;

    @NotNull
    public final I1 b;

    @NotNull
    public final C0214j c;

    @NotNull
    public final Configuration d;

    @NotNull
    public final G1 e;

    @NotNull
    public final L0 f;

    @NotNull
    public final PreferencesStore g;

    @NotNull
    public final Logger h;
    public boolean i;

    @Nullable
    public J0 j;

    @NotNull
    public final CsApplicationModule k;

    @NotNull
    public final P7 l;

    public L2(@NotNull Application application, @NotNull I1 i1, @NotNull C0214j c0214j, @NotNull Configuration configuration, @NotNull G1 g1, @NotNull L0 l0, @NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(i1, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(c0214j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(g1, "eventsProcessor");
        Intrinsics.checkNotNullParameter(l0, "componentListener");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferenceStore");
        this.a = application;
        this.b = i1;
        this.c = c0214j;
        this.d = configuration;
        this.e = g1;
        this.f = l0;
        this.g = preferencesStore;
        this.h = new Logger("LegacyComponentsHolder");
        CsApplicationModule csApplicationModule = CsApplicationModule.getInstance(application);
        Intrinsics.checkNotNullExpressionValue(csApplicationModule, "getInstance(application)");
        this.k = csApplicationModule;
        this.l = new P7(csApplicationModule, c0214j, configuration);
    }

    public final void a() {
        this.h.d("SDK started tracking...");
        if (this.i) {
            this.h.d("SDK was already tracking, moving along...");
        } else {
            if (this.b.a.getBoolean(PreferencesKey.IS_HIDE_EVENT_PENDING, false)) {
                String string = this.b.a.getString(PreferencesKey.SCHEDULED_APP_HIDE_EVENT, null);
                if (string != null) {
                    try {
                        this.h.d("sending hide event");
                        JSONObject jSONObject = new JSONObject(string);
                        C0214j c0214j = this.c;
                        c0214j.getClass();
                        Intrinsics.checkNotNullParameter(jSONObject, "json");
                        BuildersKt.launch$default(c0214j.c, (CoroutineContext) null, (CoroutineStart) null, new C0224k(c0214j, jSONObject, null), 3, (Object) null);
                        this.h.d("hide event pending flag removed");
                    } catch (JSONException e) {
                        Q2.a(this.h, "The serialized hide event: [" + string + "] failed to be parsed into JSON with parsing error message: [" + e.getMessage() + ']', e);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                this.b.a.remove(PreferencesKey.IS_HIDE_EVENT_PENDING);
                this.b.a.remove(PreferencesKey.SCHEDULED_APP_HIDE_EVENT);
            }
            this.h.d("sending start event");
            C0214j c0214j2 = this.c;
            E1 eventsBuildersFactory = this.k.getEventsBuildersFactory();
            Intrinsics.checkNotNullExpressionValue(eventsBuildersFactory, "csApplicationModule.eventsBuildersFactory");
            c0214j2.a(E1.a(eventsBuildersFactory, 0));
            if (this.j == null) {
                this.j = CsRuntimeModule.getInstance(this.a).getCsActivityCallbacks();
            }
            this.h.d("the session was validated, attaching listeners");
            J0 j0 = this.j;
            if (j0 != null) {
                Application application = this.a;
                Intrinsics.checkNotNullParameter(application, "application");
                application.registerActivityLifecycleCallbacks(j0);
                Activity activity = j0.i.a.get();
                if (activity != null) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    J0.a(activity, j0.q, j0.d);
                }
                ((C0227k2) j0.g).i = true;
            }
            this.a.registerComponentCallbacks(this.f);
        }
        this.i = true;
    }

    public final void b() {
        if (this.i) {
            J0 j0 = this.j;
            if (j0 != null) {
                Application application = this.a;
                Intrinsics.checkNotNullParameter(application, "application");
                application.unregisterActivityLifecycleCallbacks(j0);
                C0227k2 c0227k2 = (C0227k2) j0.g;
                c0227k2.i = false;
                Activity activity = j0.m;
                if (activity != null) {
                    c0227k2.b(activity);
                    ViewTreeObserverOnGlobalLayoutListenerC0329u5 viewTreeObserverOnGlobalLayoutListenerC0329u5 = j0.k;
                    viewTreeObserverOnGlobalLayoutListenerC0329u5.getClass();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    WeakHashMap<View, InterfaceC0299r5> weakHashMap = viewTreeObserverOnGlobalLayoutListenerC0329u5.c.get(activity);
                    if (weakHashMap != null) {
                        Iterator<Map.Entry<View, InterfaceC0299r5>> it = weakHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().clear();
                        }
                        weakHashMap.clear();
                    }
                }
                j0.m = null;
            }
            this.a.unregisterComponentCallbacks(this.f);
            this.j = null;
        } else {
            this.h.d("SDK was already stopped, moving along...");
        }
        this.i = false;
    }
}
