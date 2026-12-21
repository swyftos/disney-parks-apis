package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.storage.t0;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f24778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f24779b;

    public t0(Context context) {
        C4448t.f(context, "context");
        this.f24778a = new s0(context);
        this.f24779b = new CopyOnWriteArrayList();
    }

    public static final String a(boolean z10) {
        return "Setting delayed initialization enabled to: " + z10;
    }

    public final void b(final boolean z10) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: a3.W2
            @Override // Ka.a
            public final Object invoke() {
                return t0.a(z10);
            }
        }, 6, (Object) null);
        this.f24778a.writeData(DataStoreKey.DELAYED_INIT_ENABLED, Boolean.valueOf(z10));
    }

    public final boolean c() {
        return C4448t.a(this.f24778a.readBoolean(DataStoreKey.DELAYED_INIT_ENABLED, Boolean.FALSE), Boolean.TRUE);
    }

    public static final String a(DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior) {
        return "Setting delayed initialization analytics behavior to: " + delayedInitializationAnalyticsBehavior.getValue();
    }

    public final void c(final DelayedInitializationAnalyticsBehavior analyticsBehavior) {
        C4448t.f(analyticsBehavior, "analyticsBehavior");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: a3.V2
            @Override // Ka.a
            public final Object invoke() {
                return t0.a(analyticsBehavior);
            }
        }, 6, (Object) null);
        this.f24778a.writeData(DataStoreKey.DELAYED_INIT_ANALYTICS_BEHAVIOR_FLAG, analyticsBehavior.getValue());
    }

    public static final String b() {
        return "Enqueuing push analytics event";
    }

    public final void a(com.braze.models.k pushEvent) {
        C4448t.f(pushEvent, "pushEvent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.X2
            @Override // Ka.a
            public final Object invoke() {
                return t0.b();
            }
        }, 6, (Object) null);
        if (DelayedInitializationAnalyticsBehavior.INSTANCE.fromString(this.f24778a.readString(DataStoreKey.DELAYED_INIT_ANALYTICS_BEHAVIOR_FLAG, "")) == DelayedInitializationAnalyticsBehavior.QUEUE) {
            this.f24779b.add(pushEvent);
        }
    }
}
