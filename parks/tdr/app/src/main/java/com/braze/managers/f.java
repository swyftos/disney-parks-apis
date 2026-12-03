package com.braze.managers;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends kotlin.coroutines.jvm.internal.l implements Ka.l {
    public f(Ca.e eVar) {
        super(1, eVar);
    }

    public static final String a(d dVar) {
        return "Removing banner from monitor list " + dVar.a();
    }

    public static final String b(d dVar) {
        return "Error checking banner visibility for " + dVar.a() + ".Removing banner from visibility monitoring.";
    }

    public final Ca.e create(Ca.e eVar) {
        return new f(eVar);
    }

    public final Object invoke(Object obj) {
        return new f((Ca.e) obj).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        ReentrantLock reentrantLock = j.f14624k;
        reentrantLock.lock();
        try {
            j.f14623j = null;
            Iterator it = j.f14625l.iterator();
            while (it.hasNext()) {
                final d dVar = (d) it.next();
                try {
                    if (!dVar.f14581c) {
                        g gVar = j.f14621h;
                        if (gVar.a(dVar)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) gVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.V
                                public final Object invoke() {
                                    return com.braze.managers.f.a(dVar);
                                }
                            }, 7, (Object) null);
                            it.remove();
                        }
                    }
                } catch (Exception e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f14621h, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.W
                        public final Object invoke() {
                            return com.braze.managers.f.b(dVar);
                        }
                    }, 4, (Object) null);
                    it.remove();
                }
            }
            ArrayList arrayList = j.f14625l;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((d) it2.next()).f14581c) {
                        g gVar2 = j.f14621h;
                        g.d();
                        break;
                    }
                }
            }
            G g5 = G.a;
            reentrantLock.unlock();
            return g5;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
