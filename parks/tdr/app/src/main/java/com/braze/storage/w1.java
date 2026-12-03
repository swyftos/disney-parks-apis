package com.braze.storage;

import Xa.L;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.storage.w1;
import com.braze.support.BrazeLogger;
import java.util.Collection;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.U;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f15329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f15330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15331c;

    public w1(j jVar, com.braze.events.d dVar) {
        kotlin.jvm.internal.t.f(jVar, "storage");
        kotlin.jvm.internal.t.f(dVar, "eventPublisher");
        this.f15329a = jVar;
        this.f15330b = dVar;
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
        if (this.f15331c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.p3
                public final Object invoke() {
                    return w1.a();
                }
            }, 6, (Object) null);
            return U.d();
        }
        try {
            return this.f15329a.b();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.q3
                public final Object invoke() {
                    return w1.b();
                }
            }, 4, (Object) null);
            a(e5);
            return U.d();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(kVar, "event");
        a("add event " + kVar, new Ka.a() { // from class: b3.s3
            public final Object invoke() {
                return w1.a(this.f13362a, kVar);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(w1 w1Var, com.braze.models.k kVar) throws NoWhenBranchMatchedException {
        w1Var.f15329a.a(kVar);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final Set set) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(set, "events");
        a("delete events " + set, new Ka.a() { // from class: b3.u3
            public final Object invoke() {
                return w1.a(this.f13372a, set);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G a(w1 w1Var, Set set) throws NoWhenBranchMatchedException {
        w1Var.f15329a.a(set);
        return G.a;
    }

    public final void a(Exception exc) {
        try {
            this.f15330b.b(new com.braze.exceptions.b("A storage exception has occurred!", exc), com.braze.exceptions.b.class);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.r3
                public final Object invoke() {
                    return w1.d();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str, Ka.a aVar) throws NoWhenBranchMatchedException {
        if (this.f15331c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.t3
                public final Object invoke() {
                    return w1.a(str);
                }
            }, 6, (Object) null);
        } else {
            Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new v1(aVar, this, str, null), 3, (Object) null);
        }
    }

    public static final String a(String str) {
        return "Storage provider is closed. Failed to " + str;
    }
}
