package com.braze.requests.framework.queue;

import com.braze.requests.framework.queue.i;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.requests.x;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i extends com.braze.requests.framework.b {
    public final com.braze.requests.util.b k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(com.braze.dispatch.h hVar) {
        super(m.TEMPLATE_REQUEST, hVar);
        Intrinsics.checkNotNullParameter(hVar, "dispatchDataProvider");
        this.k = new com.braze.requests.util.b((int) TimeUnit.MINUTES.toMillis(1L), hVar.a.n.k(), hVar.a.n.l());
    }

    public static final String b(com.braze.requests.framework.h hVar, long j) {
        return "Template request will not be retried. Marking as complete. " + hVar.a(j);
    }

    public static final String c(com.braze.requests.framework.h hVar, long j) {
        return "Template request will expire before send time and is not eligible for a request retry. Not retrying or performing any fallback triggers. " + hVar.a(j);
    }

    @Override // com.braze.requests.framework.b
    public final com.braze.requests.util.b a() {
        return this.k;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.framework.b
    public final void a(final long j) throws NoWhenBranchMatchedException {
        ArrayList arrayList = this.e;
        ArrayList<com.braze.requests.framework.h> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((com.braze.requests.framework.h) obj).d == com.braze.requests.framework.i.PENDING_RETRY) {
                arrayList2.add(obj);
            }
        }
        for (final com.braze.requests.framework.h hVar : arrayList2) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: tf.d
                public final Object invoke() {
                    return i.b(hVar, j);
                }
            }, 7, (Object) null);
            hVar.a(j, com.braze.requests.framework.i.COMPLETE);
        }
        ArrayList arrayList3 = this.e;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((com.braze.requests.framework.h) obj2).d == com.braze.requests.framework.i.PENDING_START) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<com.braze.requests.framework.h> arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            com.braze.requests.framework.h hVar2 = (com.braze.requests.framework.h) obj3;
            n nVar = hVar2.a;
            x xVar = nVar instanceof x ? (x) nVar : null;
            if ((xVar != null ? ((com.braze.triggers.events.i) xVar.k).b + xVar.n : -1L) < hVar2.b) {
                arrayList5.add(obj3);
            }
        }
        for (final com.braze.requests.framework.h hVar3 : arrayList5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: tf.e
                public final Object invoke() {
                    return i.c(hVar3, j);
                }
            }, 7, (Object) null);
            hVar3.a(j, com.braze.requests.framework.i.COMPLETE);
        }
    }
}
