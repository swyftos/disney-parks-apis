package com.braze.requests.framework.queue;

import com.braze.requests.framework.queue.i;
import com.braze.requests.n;
import com.braze.requests.o;
import com.braze.requests.y;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i extends com.braze.requests.framework.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.requests.util.b f15024k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.braze.dispatch.h hVar) {
        super(n.TEMPLATE_REQUEST, hVar);
        t.f(hVar, "dispatchDataProvider");
        int iK = hVar.f14352a.f14656o.k();
        this.f15024k = new com.braze.requests.util.b((int) TimeUnit.MINUTES.toMillis(1L), com.braze.requests.util.b.f15069g, iK, hVar.f14352a.f14656o.l());
    }

    public static final String b(com.braze.requests.framework.h hVar, long j5) {
        return "Template request will not be retried. Marking as complete. " + hVar.a(j5);
    }

    public static final String c(com.braze.requests.framework.h hVar, long j5) {
        return "Template request will expire before send time and is not eligible for a request retry. Not retrying or performing any fallback triggers. " + hVar.a(j5);
    }

    @Override // com.braze.requests.framework.b
    public final com.braze.requests.util.b a() {
        return this.f15024k;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(final long j5) throws NoWhenBranchMatchedException {
        ArrayList arrayList = this.f14980e;
        ArrayList<com.braze.requests.framework.h> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((com.braze.requests.framework.h) obj).f15010d == com.braze.requests.framework.i.PENDING_RETRY) {
                arrayList2.add(obj);
            }
        }
        for (final com.braze.requests.framework.h hVar : arrayList2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.d
                public final Object invoke() {
                    return i.b(hVar, j5);
                }
            }, 7, (Object) null);
            hVar.a(j5, com.braze.requests.framework.i.COMPLETE);
        }
        ArrayList arrayList3 = this.f14980e;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((com.braze.requests.framework.h) obj2).f15010d == com.braze.requests.framework.i.PENDING_START) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<com.braze.requests.framework.h> arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            com.braze.requests.framework.h hVar2 = (com.braze.requests.framework.h) obj3;
            o oVar = hVar2.f15007a;
            y yVar = oVar instanceof y ? (y) oVar : null;
            if ((yVar != null ? ((com.braze.triggers.events.i) yVar.f15096l).f15448b + yVar.f15099o : -1L) < hVar2.f15008b) {
                arrayList5.add(obj3);
            }
        }
        for (final com.braze.requests.framework.h hVar3 : arrayList5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: Z2.e
                public final Object invoke() {
                    return i.c(hVar3, j5);
                }
            }, 7, (Object) null);
            hVar3.a(j5, com.braze.requests.framework.i.COMPLETE);
        }
    }
}
