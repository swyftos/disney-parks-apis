package com.adobe.marketing.mobile.assurance.internal;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class u {
    private final ConcurrentHashMap<String, ConcurrentLinkedQueue<q>> a;
    private final x b;

    u(x xVar) {
        this(xVar, new ConcurrentHashMap());
    }

    void a(q qVar) {
        if (qVar == null) {
            return;
        }
        String strE = qVar.e();
        ConcurrentLinkedQueue<q> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        ConcurrentLinkedQueue<q> concurrentLinkedQueuePutIfAbsent = this.a.putIfAbsent(strE, concurrentLinkedQueue);
        if (concurrentLinkedQueuePutIfAbsent == null) {
            concurrentLinkedQueue.add(qVar);
        } else {
            concurrentLinkedQueuePutIfAbsent.add(qVar);
        }
        qVar.d(this.b);
    }

    void b(k kVar) {
        ConcurrentLinkedQueue<q> concurrentLinkedQueue = this.a.get(kVar.f());
        if (concurrentLinkedQueue == null) {
            ld.t.a("Assurance", "AssurancePluginManager", String.format("There are no plugins registered to handle incoming Assurance event with vendor : %s", kVar.f()), new Object[0]);
            return;
        }
        for (q qVar : concurrentLinkedQueue) {
            String strC = qVar.c();
            if (strC != null && !strC.isEmpty() && !strC.equals("none") && (strC.equals("wildcard") || strC.equals(kVar.b()))) {
                qVar.onEventReceived(kVar);
            }
        }
    }

    void c() {
        Iterator<ConcurrentLinkedQueue<q>> it = this.a.values().iterator();
        while (it.hasNext()) {
            Iterator<q> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    void d(int i) {
        Iterator<ConcurrentLinkedQueue<q>> it = this.a.values().iterator();
        while (it.hasNext()) {
            Iterator<q> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().f(i);
            }
        }
    }

    void e() {
        Iterator<ConcurrentLinkedQueue<q>> it = this.a.values().iterator();
        while (it.hasNext()) {
            Iterator<q> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().b();
            }
        }
    }

    u(x xVar, ConcurrentHashMap<String, ConcurrentLinkedQueue<q>> concurrentHashMap) {
        this.b = xVar;
        this.a = concurrentHashMap;
    }
}
