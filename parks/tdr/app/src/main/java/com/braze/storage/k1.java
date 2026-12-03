package com.braze.storage;

import com.braze.storage.k1;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h3 f15203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f15204b;

    public k1(h3 h3Var, com.braze.events.d dVar) {
        kotlin.jvm.internal.t.f(h3Var, "sessionStorageManager");
        kotlin.jvm.internal.t.f(dVar, "eventPublisher");
        this.f15203a = h3Var;
        this.f15204b = dVar;
    }

    public static final String a() {
        return "Failed to get the active session from the storage.";
    }

    public static final String b() {
        return "Failed to delete the sealed session from the storage.";
    }

    public static final String d() {
        return "Error occured while publishing exception.";
    }

    public static final String e() {
        return "Failed to upsert active session in the storage.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.models.p c() throws NoWhenBranchMatchedException {
        try {
            return this.f15203a.c();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.E1
                public final Object invoke() {
                    return k1.a();
                }
            }, 4, (Object) null);
            a(this.f15204b, e5);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.p pVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(pVar, "session");
        try {
            this.f15203a.a(pVar);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.F1
                public final Object invoke() {
                    return k1.e();
                }
            }, 4, (Object) null);
            a(this.f15204b, e5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "sessionId");
        try {
            this.f15203a.a(str);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.D1
                public final Object invoke() {
                    return k1.b();
                }
            }, 4, (Object) null);
            a(this.f15204b, e5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.events.d dVar, Exception exc) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(dVar, "eventPublisher");
        kotlin.jvm.internal.t.f(exc, "throwable");
        try {
            dVar.b(new com.braze.exceptions.b("A storage exception has occurred. Please view the stack trace for more details.", exc), com.braze.exceptions.b.class);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.G1
                public final Object invoke() {
                    return k1.d();
                }
            }, 4, (Object) null);
        }
    }
}
