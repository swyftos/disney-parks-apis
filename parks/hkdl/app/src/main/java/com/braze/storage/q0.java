package com.braze.storage;

import android.content.Context;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.support.BrazeLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q0 {
    public final e a;
    public final CopyOnWriteArrayList b;

    public q0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new e(context);
        this.b = new CopyOnWriteArrayList();
    }

    public static final String a(boolean z) {
        return "Setting delayed initialization enabled to: " + z;
    }

    public final void b(final boolean z) {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: vf.d4
            public final Object invoke() {
                return com.braze.storage.q0.a(z);
            }
        }, 6, (Object) null);
        this.a.edit().putBoolean("delayed_initialization_enabled", z).apply();
    }

    public final boolean c() {
        return this.a.getBoolean("delayed_initialization_enabled", false);
    }

    public static final String a(DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior) {
        return "Setting delayed initialization analytics behavior to: " + delayedInitializationAnalyticsBehavior.getValue();
    }

    public final void c(final DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior) {
        Intrinsics.checkNotNullParameter(delayedInitializationAnalyticsBehavior, "analyticsBehavior");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: vf.e4
            public final Object invoke() {
                return com.braze.storage.q0.a(delayedInitializationAnalyticsBehavior);
            }
        }, 6, (Object) null);
        this.a.edit().putString("analytics_behavior", delayedInitializationAnalyticsBehavior.getValue()).apply();
    }

    public final void a(com.braze.models.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "pushEvent");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.f4
            public final Object invoke() {
                return com.braze.storage.q0.b();
            }
        }, 6, (Object) null);
        if (DelayedInitializationAnalyticsBehavior.INSTANCE.fromString(this.a.getString("analytics_behavior", null)) == DelayedInitializationAnalyticsBehavior.QUEUE) {
            this.b.add(kVar);
        }
    }

    public static final String b() {
        return "Enqueuing push analytics event";
    }
}
