package com.braze.managers;

import com.braze.models.k;
import com.braze.support.BrazeLogger;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c0 {
    public final com.braze.storage.x0 a;
    public boolean b;

    public c0(com.braze.storage.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "brazeEventStorageProvider");
        this.a = x0Var;
    }

    public static final String b(k kVar) {
        return "Storage manager is closed. Not adding event: " + kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final k kVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kVar, "event");
        if (this.b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ff.b1
                public final Object invoke() {
                    return com.braze.managers.c0.b(kVar);
                }
            }, 6, (Object) null);
        } else {
            this.a.a(kVar);
        }
    }

    public static final String b() {
        return "Started offline event recovery task.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final LinkedHashSet linkedHashSet) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(linkedHashSet, "events");
        if (this.b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ff.f1
                public final Object invoke() {
                    return com.braze.managers.c0.a(linkedHashSet);
                }
            }, 6, (Object) null);
        } else {
            this.a.a(linkedHashSet);
        }
    }

    public static final String a(Set set) {
        return "Storage manager is closed. Not deleting events: " + set;
    }

    public final void a(com.braze.events.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "internalEventPublisher");
        if (this.b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ff.c1
                public final Object invoke() {
                    return com.braze.managers.c0.a();
                }
            }, 6, (Object) null);
            return;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.d1
            public final Object invoke() {
                return com.braze.managers.c0.b();
            }
        }, 7, (Object) null);
        final List list = CollectionsKt.toList(this.a.c());
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.e1
            public final Object invoke() {
                return com.braze.managers.c0.a(list);
            }
        }, 6, (Object) null);
        Intrinsics.checkNotNullParameter(list, "events");
        dVar.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, list, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
    }

    public static final String a() {
        return "Storage manager is closed. Not starting offline recovery.";
    }

    public static final String a(List list) {
        return "Adding events to dispatch from storage: " + list;
    }
}
