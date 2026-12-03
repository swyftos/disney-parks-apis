package com.braze.managers;

import com.braze.storage.w1;
import com.braze.support.BrazeLogger;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f14605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14606b;

    public h0(w1 w1Var) {
        kotlin.jvm.internal.t.f(w1Var, "brazeEventStorageProvider");
        this.f14605a = w1Var;
    }

    public static final String b(com.braze.models.k kVar) {
        return "Storage manager is closed. Not adding event: " + kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(kVar, "event");
        if (this.f14606b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.z0
                public final Object invoke() {
                    return com.braze.managers.h0.b(kVar);
                }
            }, 6, (Object) null);
        } else {
            this.f14605a.a(kVar);
        }
    }

    public static final String b() {
        return "Started offline event recovery task.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final LinkedHashSet linkedHashSet) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(linkedHashSet, "events");
        if (this.f14606b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.A0
                public final Object invoke() {
                    return com.braze.managers.h0.a(linkedHashSet);
                }
            }, 6, (Object) null);
        } else {
            this.f14605a.a(linkedHashSet);
        }
    }

    public static final String a(Set set) {
        return "Storage manager is closed. Not deleting events: " + set;
    }

    public final void a(com.braze.events.d dVar) {
        kotlin.jvm.internal.t.f(dVar, "internalEventPublisher");
        if (this.f14606b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.w0
                public final Object invoke() {
                    return com.braze.managers.h0.a();
                }
            }, 6, (Object) null);
            return;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.x0
            public final Object invoke() {
                return com.braze.managers.h0.b();
            }
        }, 7, (Object) null);
        final List listC1 = kotlin.collections.q.c1(this.f14605a.c());
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.y0
            public final Object invoke() {
                return com.braze.managers.h0.a(listC1);
            }
        }, 6, (Object) null);
        kotlin.jvm.internal.t.f(listC1, "events");
        dVar.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, listC1, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
    }

    public static final String a() {
        return "Storage manager is closed. Not starting offline recovery.";
    }

    public static final String a(List list) {
        return "Adding events to dispatch from storage: " + list;
    }
}
