package com.braze.requests.framework;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements c {
    public static final String b(com.braze.models.response.g gVar) {
        return "Shutdown sync got success response: " + gVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.c
    public final void a(final com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(gVar, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: sf.q
            public final Object invoke() {
                return com.braze.requests.framework.f.b(gVar);
            }
        }, 7, (Object) null);
    }

    public static final String b(com.braze.models.response.a aVar) {
        return "Shutdown sync got error response: " + aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.c
    public final void a(final com.braze.models.response.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(aVar, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: sf.r
            public final Object invoke() {
                return com.braze.requests.framework.f.b(aVar);
            }
        }, 7, (Object) null);
    }
}
