package com.braze.requests.framework.queue;

import com.braze.models.outgoing.k;
import com.braze.requests.n;
import com.braze.requests.o;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends com.braze.requests.framework.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f15021k = BrazeLogger.getBrazeLogTag((Class<?>) c.class);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.braze.dispatch.h hVar) {
        super(n.V3_DATA, hVar);
        t.f(hVar, "dispatchDataProvider");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j5, final com.braze.requests.framework.h hVar, List list) throws NoWhenBranchMatchedException {
        com.braze.models.b bVar;
        com.braze.models.b bVar2;
        o oVar = hVar != null ? hVar.f15007a : null;
        com.braze.requests.g gVar = oVar instanceof com.braze.requests.g ? (com.braze.requests.g) oVar : null;
        if (gVar == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final com.braze.requests.framework.h hVar2 = (com.braze.requests.framework.h) it.next();
            o oVar2 = hVar2.f15007a;
            final com.braze.requests.g gVar2 = oVar2 instanceof com.braze.requests.g ? (com.braze.requests.g) oVar2 : null;
            if (gVar2 != null && ((gVar.f15027m == null || gVar2.f15027m == null) && (((bVar = gVar.f15028n) == null || bVar.f14764b) && ((bVar2 = gVar2.f15028n) == null || bVar2.f14764b)))) {
                k kVar = gVar2.f15025k;
                Boolean bool = (gVar.f15025k.c() || kVar.c()) ? Boolean.TRUE : null;
                com.braze.models.outgoing.i iVar = gVar.f15025k.f14831c;
                if (iVar != null) {
                    t.f(iVar, "outboundConfigParams");
                } else {
                    iVar = null;
                }
                com.braze.models.outgoing.i iVar2 = kVar.f14831c;
                if (iVar2 != null) {
                    t.f(iVar2, "outboundConfigParams");
                    iVar = iVar2;
                }
                String str = gVar.f15025k.f14829a;
                if (str == null) {
                    str = null;
                }
                String str2 = kVar.f14829a;
                if (str2 != null) {
                    str = str2;
                }
                gVar.f15025k = new k(str, bool, iVar);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15021k, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.b
                    public final Object invoke() {
                        return com.braze.requests.framework.queue.c.a(hVar2, j5, hVar);
                    }
                }, 14, (Object) null);
                hVar2.a(j5, com.braze.requests.framework.i.BATCHED);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.a
                    public final Object invoke() {
                        return com.braze.requests.framework.queue.c.a(gVar2, hVar);
                    }
                }, 7, (Object) null);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(long j5) throws NoWhenBranchMatchedException {
        ArrayList arrayList = this.f14980e;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((com.braze.requests.framework.h) obj).f15010d.a()) {
                arrayList2.add(obj);
            }
        }
        List listT0 = q.T0(arrayList2, new b());
        int size = listT0.size();
        if (size < 2) {
            return;
        }
        a(j5, (com.braze.requests.framework.h) q.l0(listT0), listT0.subList(1, size));
    }

    public static final String a(com.braze.requests.framework.h hVar, long j5, com.braze.requests.framework.h hVar2) {
        return "Batched request " + hVar.a(j5) + " and combined into " + hVar2.a(j5);
    }

    public static final String a(com.braze.requests.g gVar, com.braze.requests.framework.h hVar) {
        return "Could not merge other request: " + gVar + " into parent: " + hVar;
    }
}
