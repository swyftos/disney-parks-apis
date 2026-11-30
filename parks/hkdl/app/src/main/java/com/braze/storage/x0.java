package com.braze.storage;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import java.util.Collection;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x0 {
    public final q1 a;
    public final com.braze.events.d b;
    public boolean c;

    public x0(q1 q1Var, com.braze.events.d dVar) {
        Intrinsics.checkNotNullParameter(q1Var, "storage");
        Intrinsics.checkNotNullParameter(dVar, "eventPublisher");
        this.a = q1Var;
        this.b = dVar;
    }

    public static final String a() {
        return "Storage provider is closed. Not getting all events.";
    }

    public static final String b() {
        return "Failed to get all events from storage.";
    }

    public static final String d() {
        return "Failed to log storage exception";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Collection c() throws NoWhenBranchMatchedException {
        if (this.c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: vf.r5
                public final Object invoke() {
                    return com.braze.storage.x0.a();
                }
            }, 6, (Object) null);
            return SetsKt.emptySet();
        }
        try {
            return this.a.b();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.s5
                public final Object invoke() {
                    return com.braze.storage.x0.b();
                }
            }, 4, (Object) null);
            a(e);
            return SetsKt.emptySet();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kVar, "event");
        a("add event " + kVar, new Function0() { // from class: vf.t5
            public final Object invoke() {
                return com.braze.storage.x0.a(this.a, kVar);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(x0 x0Var, com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        x0Var.a.a(kVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final Set set) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(set, "events");
        a("delete events " + set, new Function0() { // from class: vf.w5
            public final Object invoke() {
                return com.braze.storage.x0.a(this.a, set);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit a(x0 x0Var, Set set) throws NoWhenBranchMatchedException {
        x0Var.a.a(set);
        return Unit.INSTANCE;
    }

    public final void a(Exception exc) {
        try {
            this.b.b(new com.braze.exceptions.b("A storage exception has occurred!", exc), com.braze.exceptions.b.class);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.v5
                public final Object invoke() {
                    return com.braze.storage.x0.d();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, Function0 function0) throws NoWhenBranchMatchedException {
        if (this.c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: vf.u5
                public final Object invoke() {
                    return com.braze.storage.x0.a(str);
                }
            }, 6, (Object) null);
        } else {
            kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new w0(function0, this, str, null), 3, (Object) null);
        }
    }

    public static final String a(String str) {
        return "Storage provider is closed. Failed to " + str;
    }
}
