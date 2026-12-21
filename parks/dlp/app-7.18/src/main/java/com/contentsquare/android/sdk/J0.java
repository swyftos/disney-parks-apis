package com.contentsquare.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Consumer;
import androidx.core.util.Predicate;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.system.DeviceInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nCsActivityCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CsActivityCallbacks.kt\ncom/contentsquare/android/analytics/internal/listeners/CsActivityCallbacks\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1#2:308\n*E\n"})
public final class J0 implements Application.ActivityLifecycleCallbacks {

    @VisibleForTesting
    @NotNull
    public final L2 a;

    @NotNull
    public final I1 b;

    @NotNull
    public final C0214j c;

    @NotNull
    public final List<Predicate<Activity>> d;

    @NotNull
    public final C0180f5 e;

    @NotNull
    public final E1 f;

    @NotNull
    public final InterfaceC0336v2 g;

    @NotNull
    public final C0200h5 h;

    @NotNull
    public final M2 i;

    @NotNull
    public final DeviceInfo j;

    @NotNull
    public final ViewTreeObserverOnGlobalLayoutListenerC0329u5 k;

    @NotNull
    public final Logger l;

    @Nullable
    public Activity m;

    @NotNull
    public final Handler n;

    @Nullable
    public Runnable o;

    @NotNull
    public final Consumer<Activity> p;

    @NotNull
    public final I0 q;

    @NotNull
    public final Consumer<Activity> r;

    @JvmOverloads
    public J0() {
        throw null;
    }

    @JvmOverloads
    public J0(@NotNull L2 l2, @NotNull I1 i1, @NotNull C0214j c0214j, @NotNull List list, @NotNull E1 e1, @NotNull InterfaceC0336v2 interfaceC0336v2, @NotNull C0200h5 c0200h5, @NotNull M2 m2, @NotNull DeviceInfo deviceInfo, @NotNull ViewTreeObserverOnGlobalLayoutListenerC0329u5 viewTreeObserverOnGlobalLayoutListenerC0329u5) {
        C0180f5 c0180f5 = C0180f5.a;
        Intrinsics.checkNotNullParameter(l2, "legacyComponentsHolder");
        Intrinsics.checkNotNullParameter(i1, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(c0214j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(list, "notToBeTrackedActivityFilters");
        Intrinsics.checkNotNullParameter(c0180f5, "screenViewEventsHandler");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(interfaceC0336v2, "gesturesInterceptor");
        Intrinsics.checkNotNullParameter(c0200h5, "screenViewHandler");
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(viewTreeObserverOnGlobalLayoutListenerC0329u5, "scrollWatcherController");
        this.a = l2;
        this.b = i1;
        this.c = c0214j;
        this.d = list;
        this.e = c0180f5;
        this.f = e1;
        this.g = interfaceC0336v2;
        this.h = c0200h5;
        this.i = m2;
        this.j = deviceInfo;
        this.k = viewTreeObserverOnGlobalLayoutListenerC0329u5;
        this.l = new Logger("CsActivityCallbacks");
        this.n = new Handler(Looper.getMainLooper());
        H0 h0 = new H0(this);
        viewTreeObserverOnGlobalLayoutListenerC0329u5.getClass();
        Intrinsics.checkNotNullParameter(h0, "<set-?>");
        viewTreeObserverOnGlobalLayoutListenerC0329u5.b = h0;
        this.p = new Consumer() { // from class: com.contentsquare.android.sdk.J0$$ExternalSyntheticLambda0
            public final void accept(Object obj) {
                J0.b(this.f$0, (Activity) obj);
            }
        };
        this.q = new I0(this);
        this.r = new Consumer() { // from class: com.contentsquare.android.sdk.J0$$ExternalSyntheticLambda1
            public final void accept(Object obj) {
                J0.a(this.f$0, (Activity) obj);
            }
        };
    }

    public static void a(Activity activity, Consumer consumer, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Predicate) it.next()).test(activity)) {
                return;
            }
        }
        consumer.accept(activity);
    }

    public static final void b(J0 j0, Activity activity) {
        Intrinsics.checkNotNullParameter(j0, "this$0");
        if (activity != null) {
            ((C0227k2) j0.g).b(activity);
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
        } else {
            j0.l.d("[onActivityPaused]: the activity was null when trying to detach interceptors");
        }
        j0.m = null;
        j0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, this.p, this.d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, this.q, this.d);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static final void a(J0 j0, Activity activity) {
        Intrinsics.checkNotNullParameter(j0, "this$0");
        j0.m = activity;
        C0200h5 c0200h5 = j0.h;
        j0.e.getClass();
        c0200h5.b(C0180f5.b);
        InterfaceC0336v2 interfaceC0336v2 = j0.g;
        Intrinsics.checkNotNullExpressionValue(activity, "target");
        ((C0227k2) interfaceC0336v2).a(activity);
        j0.k.a(activity);
        String canonicalName = activity.getClass().getCanonicalName();
        if (canonicalName != null) {
            L2 l2 = j0.a;
            l2.getClass();
            Intrinsics.checkNotNullParameter(canonicalName, "name");
            E1 eventsBuildersFactory = l2.k.getEventsBuildersFactory();
            Intrinsics.checkNotNullExpressionValue(eventsBuildersFactory, "csApplicationModule.eventsBuildersFactory");
            C0184g.a aVar = (C0184g.a) E1.a(eventsBuildersFactory, 30);
            aVar.k = canonicalName;
            l2.c.a(aVar);
        }
    }

    @VisibleForTesting
    public final void a() {
        final C.a aVar = (C.a) E1.a(this.f, 2);
        C c = new C(aVar);
        Logger logger = E2.a;
        Intrinsics.checkNotNullParameter(c, DatabaseConstants.EVENT_FIELD);
        String string = E2.c(c).toString();
        Intrinsics.checkNotNullExpressionValue(string, "serializedHideEvent.toString()");
        this.b.a.putBoolean(PreferencesKey.IS_HIDE_EVENT_PENDING, true);
        I1 i1 = this.b;
        i1.getClass();
        Intrinsics.checkNotNullParameter(string, "serializedJson");
        i1.a.putString(PreferencesKey.SCHEDULED_APP_HIDE_EVENT, string);
        Runnable runnable = new Runnable() { // from class: com.contentsquare.android.sdk.J0$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                J0.a(this.f$0, aVar);
            }
        };
        this.o = runnable;
        this.l.d("scheduling hide");
        this.n.postDelayed(runnable, 700L);
    }

    public static final void a(J0 j0, C.a aVar) {
        Intrinsics.checkNotNullParameter(j0, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$builder");
        j0.c.a(aVar);
        j0.b.a.remove(PreferencesKey.IS_HIDE_EVENT_PENDING);
        j0.a.e.a();
        j0.h.d.d = true;
        j0.o = null;
    }
}
