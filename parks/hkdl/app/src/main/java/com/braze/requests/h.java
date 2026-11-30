package com.braze.requests;

import com.baidu.platform.comapi.license.LicenseCode;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h implements p {
    public final com.braze.events.e a;
    public final com.braze.managers.q b;

    public h(com.braze.events.e eVar, com.braze.managers.q qVar) {
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        this.a = eVar;
        this.b = qVar;
        new ArrayList();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.p
    public final void a(com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "requestInfo");
        Intrinsics.checkNotNullParameter(cVar, "requestDispatchCallback");
        final n nVar = hVar.a;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: rf.g0
            public final Object invoke() {
                return com.braze.requests.h.a(nVar);
            }
        }, 7, (Object) null);
        com.braze.models.response.g gVar = new com.braze.models.response.g(nVar, new com.braze.communication.d(LicenseCode.CODE_LICENSE_SERVICE_LICENSE_STATUS_ERROR, MapsKt.emptyMap(), 4), this.b);
        com.braze.events.e eVar = this.a;
        nVar.a(eVar, eVar, gVar);
        nVar.a(this.a);
        cVar.a(gVar);
        ((com.braze.events.d) this.a).b(new com.braze.events.internal.g(nVar), com.braze.events.internal.g.class);
    }

    public static final String a(n nVar) {
        return "Short circuiting execution of network request (" + nVar.hashCode() + ") and immediately marking it as succeeded.";
    }
}
