package com.braze.storage;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t0 {
    public final r1 a;
    public final com.braze.events.d b;

    public t0(r1 r1Var, com.braze.events.d dVar) {
        Intrinsics.checkNotNullParameter(r1Var, "sessionStorageManager");
        Intrinsics.checkNotNullParameter(dVar, "eventPublisher");
        this.a = r1Var;
        this.b = dVar;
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
            return this.a.c();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.z4
                public final Object invoke() {
                    return com.braze.storage.t0.a();
                }
            }, 4, (Object) null);
            a(this.b, e);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.p pVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pVar, "session");
        try {
            this.a.a(pVar);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.a5
                public final Object invoke() {
                    return com.braze.storage.t0.e();
                }
            }, 4, (Object) null);
            a(this.b, e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "sessionId");
        try {
            this.a.a(str);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.y4
                public final Object invoke() {
                    return com.braze.storage.t0.b();
                }
            }, 4, (Object) null);
            a(this.b, e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.events.d dVar, Exception exc) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "eventPublisher");
        Intrinsics.checkNotNullParameter(exc, "throwable");
        try {
            dVar.b(new com.braze.exceptions.b("A storage exception has occurred. Please view the stack trace for more details.", exc), com.braze.exceptions.b.class);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.b5
                public final Object invoke() {
                    return com.braze.storage.t0.d();
                }
            }, 4, (Object) null);
        }
    }
}
