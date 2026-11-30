package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vh1 {
    public static final qj a(final gy gyVar, final bd4 bd4Var, final fv3 fv3Var, final Map map) {
        vc0.j(gyVar, "eventReporterTriggerSignal");
        vc0.j(bd4Var, "triggerPublishWhen");
        vc0.j(fv3Var, "triggerPublishTransformer");
        vc0.j(map, "publishActions");
        return ep4.a(new h34() { // from class: com.snap.camerakit.internal.ph1
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                vh1.f(map, gyVar, bd4Var, fv3Var, guVar);
            }
        });
    }

    public static final ep4 b(Map map, long j, yq5 yq5Var) {
        vc0.j(map, "publishActions");
        vc0.j(yq5Var, "schedulersProvider");
        if (j <= 0) {
            return u40.a;
        }
        nu nuVarB = ep4.h(map.values()).b(j, TimeUnit.MILLISECONDS, new a5(new l2("EventAggregator.Module#mergedPublishAction"), yq5Var.a).g);
        uh5 uh5Var = uh5.a;
        o62 o62Var = oi4.d;
        jw1 jw1Var = oi4.c;
        lp4 lp4VarI = nuVarB.i(uh5Var, o62Var, jw1Var, jw1Var).i(o62Var, o62Var, jw1Var, new jz4() { // from class: com.snap.camerakit.internal.qh1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                vh1.d();
            }
        }).i(o62Var, o62Var, new jz4() { // from class: com.snap.camerakit.internal.rh1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                vh1.h();
            }
        }, jw1Var);
        lp4VarI.getClass();
        return new es3(lp4VarI, rr5.a);
    }

    public static final LinkedHashMap c(Map map, Map map2, yq5 yq5Var) {
        vc0.j(map, "eventHandlers");
        vc0.j(map2, "objectQueueLeasers");
        vc0.j(yq5Var, "schedulersProvider");
        final l2 l2Var = new l2("EventAggregator.Module#publishActions");
        final a5 a5Var = new a5(l2Var, yq5Var.a);
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iA = i45.a(t26.e(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            final Class cls = (Class) entry.getKey();
            final d85 d85Var = (d85) entry.getValue();
            final Map map3 = map2;
            vj3 vj3VarR = bd4.r(new u0() { // from class: com.snap.camerakit.internal.sh1
                @Override // com.snap.camerakit.internal.u0
                public final void a(oj5 oj5Var) throws InterruptedException, IOException {
                    vh1.g(map3, cls, l2Var, d85Var, a5Var, oj5Var);
                }
            }).R(a5Var.i);
            k30 k30Var = new k30(d85Var);
            jw1 jw1Var = oi4.c;
            linkedHashMap.put(cls, new s91(new rq0(vj3VarR.q(k30Var).Q(new jz4() { // from class: com.snap.camerakit.internal.th1
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    vh1.e(d85Var);
                }
            }).r0().z0(1L, TimeUnit.SECONDS, a5Var.g))).i(oi4.d, id0.a, jw1Var, jw1Var).n());
            map2 = map3;
        }
        return linkedHashMap;
    }

    public static final void d() {
        fu0.a.a("EventAggregator", "mergedPublishAction#onDispose", new Object[0]);
    }

    public static final void e(d85 d85Var) {
        vc0.j(d85Var, "$handler");
        fu0.a.e("EventAggregator", ej1.a(new StringBuilder("Unsubscribed to publish ["), d85Var.a, "] events"), new Object[0]);
    }

    public static final void f(Map map, gy gyVar, bd4 bd4Var, fv3 fv3Var, gu guVar) {
        vc0.j(map, "$publishActions");
        vc0.j(gyVar, "$eventReporterTriggerSignal");
        vc0.j(bd4Var, "$triggerPublishWhen");
        vc0.j(fv3Var, "$triggerPublishTransformer");
        vc0.j(guVar, "emitter");
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(bd4.u(va1.a, bd4Var, gyVar.e(new tn0((Class) ((Map.Entry) it.next()).getKey()))).h0(new xx0(fv3Var, map)));
        }
        qx2 qx2VarH = ep4.h(arrayList);
        t71 t71Var = t71.a;
        o62 o62Var = oi4.d;
        jw1 jw1Var = oi4.c;
        d04.b((m9) guVar, rb4.a(qx2VarH.i(t71Var, o62Var, jw1Var, jw1Var).i(o62Var, o62Var, jw1Var, new jz4() { // from class: com.snap.camerakit.internal.uh1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                vh1.i();
            }
        })));
    }

    public static final void g(Map map, Class cls, l2 l2Var, d85 d85Var, sc3 sc3Var, oj5 oj5Var) throws InterruptedException, IOException {
        vc0.j(map, "$objectQueueLeasers");
        vc0.j(cls, "$clazz");
        vc0.j(l2Var, "$callsite");
        vc0.j(d85Var, "$handler");
        vc0.j(sc3Var, "$qualifiedSchedulers");
        vc0.j(oj5Var, "emitter");
        an2 an2Var = (an2) map.get(cls);
        if (an2Var == null) {
            throw new IllegalStateException("Missing queue for type [" + cls + "], use EventAggregator.Builder#handleEventsOf to register a handler");
        }
        List list = l2Var.a;
        vc0.j(list, "<this>");
        ArrayList arrayList = new ArrayList(list);
        arrayList.add("read");
        e32 e32VarA = an2Var.a(new l2(arrayList));
        zx2 zx2Var = e32VarA.a;
        int i = zx2Var.a.f;
        if (i < d85Var.d) {
            e32VarA.c.close();
            ((bs3) oj5Var).a();
            return;
        }
        try {
            ArrayList arrayList2 = new ArrayList(i);
            Iterator it = zx2Var.iterator();
            while (((tn2) it).a.hasNext()) {
                try {
                    arrayList2.add(((tn2) it).next());
                    long j = e32VarA.b.get();
                    if (j >= d85Var.e) {
                        fu0.a.a("EventAggregator", "Read [" + j + "] bytes reaching the [" + d85Var.e + "] bytes limit for the [" + d85Var.a + "] event type, [" + arrayList2.size() + "] events out of [" + i + "] will be published, remaining events will be kept back until the next iteration", new Object[0]);
                        break;
                    }
                    continue;
                } catch (IOException e) {
                    fu0.a.b("EventAggregator", e, "Failure while reading event to publish, ignoring it", new Object[0]);
                }
            }
            long jNanoTime = System.nanoTime();
            x60 x60VarX = d85Var.c.a(arrayList2).r(((a5) sc3Var).i).x(((a5) sc3Var).i);
            ii iiVar = new ii(d85Var, arrayList2);
            x60VarX.getClass();
            d04.b((bs3) oj5Var, new ll(x60VarX, iiVar).g(new vs(jNanoTime, arrayList2, d85Var, an2Var, l2Var, oj5Var), oi4.e));
        } catch (Throwable th) {
            try {
                ((bs3) oj5Var).b(th);
            } finally {
                e32VarA.c.close();
            }
        }
    }

    public static final void h() {
        fu0.a.a("EventAggregator", "Successfully published events on close", new Object[0]);
    }

    public static final void i() {
        fu0.a.a("EventAggregator", "triggeredPublishAction#onDispose", new Object[0]);
    }
}
