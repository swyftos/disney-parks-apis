package com.braze.requests;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.events.e f15034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.managers.r f15035b;

    public i(com.braze.events.e eVar, com.braze.managers.r rVar) {
        kotlin.jvm.internal.t.f(eVar, "internalEventPublisher");
        kotlin.jvm.internal.t.f(rVar, "brazeManager");
        this.f15034a = eVar;
        this.f15035b = rVar;
        new ArrayList();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.q
    public final void a(com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, boolean z4) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(hVar, "requestInfo");
        kotlin.jvm.internal.t.f(cVar, "requestDispatchCallback");
        final o oVar = hVar.f15007a;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: X2.G
            public final Object invoke() {
                return com.braze.requests.i.a(oVar);
            }
        }, 7, (Object) null);
        com.braze.models.response.g gVar = new com.braze.models.response.g(oVar, new com.braze.communication.d(201, M.h(), 4), this.f15035b);
        com.braze.events.e eVar = this.f15034a;
        oVar.a(eVar, eVar, gVar);
        oVar.a(this.f15034a);
        cVar.a(gVar);
        ((com.braze.events.d) this.f15034a).b(new com.braze.events.internal.g(oVar), com.braze.events.internal.g.class);
    }

    public static final String a(o oVar) {
        return "Short circuiting execution of network request (" + oVar.hashCode() + ") and immediately marking it as succeeded.";
    }
}
