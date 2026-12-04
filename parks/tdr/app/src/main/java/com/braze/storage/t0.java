package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.storage.t0;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f15300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f15301b;

    public t0(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        this.f15300a = new s0(context);
        this.f15301b = new CopyOnWriteArrayList();
    }

    public static final String a(boolean z4) {
        return "Setting delayed initialization enabled to: " + z4;
    }

    public final void b(final boolean z4) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.W2
            public final Object invoke() {
                return t0.a(z4);
            }
        }, 6, (Object) null);
        this.f15300a.writeData(DataStoreKey.DELAYED_INIT_ENABLED, Boolean.valueOf(z4));
    }

    public final boolean c() {
        return kotlin.jvm.internal.t.a(this.f15300a.readBoolean(DataStoreKey.DELAYED_INIT_ENABLED, Boolean.FALSE), Boolean.TRUE);
    }

    public static final String a(DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior) {
        return "Setting delayed initialization analytics behavior to: " + delayedInitializationAnalyticsBehavior.getValue();
    }

    public final void c(final DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior) {
        kotlin.jvm.internal.t.f(delayedInitializationAnalyticsBehavior, "analyticsBehavior");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.V2
            public final Object invoke() {
                return t0.a(delayedInitializationAnalyticsBehavior);
            }
        }, 6, (Object) null);
        this.f15300a.writeData(DataStoreKey.DELAYED_INIT_ANALYTICS_BEHAVIOR_FLAG, delayedInitializationAnalyticsBehavior.getValue());
    }

    public static final String b() {
        return "Enqueuing push analytics event";
    }

    public final void a(com.braze.models.k kVar) {
        kotlin.jvm.internal.t.f(kVar, "pushEvent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.X2
            public final Object invoke() {
                return t0.b();
            }
        }, 6, (Object) null);
        if (DelayedInitializationAnalyticsBehavior.INSTANCE.fromString(this.f15300a.readString(DataStoreKey.DELAYED_INIT_ANALYTICS_BEHAVIOR_FLAG, "")) == DelayedInitializationAnalyticsBehavior.QUEUE) {
            this.f15301b.add(kVar);
        }
    }
}
