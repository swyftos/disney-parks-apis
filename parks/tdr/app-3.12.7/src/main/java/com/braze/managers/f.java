package com.braze.managers;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f extends p144kotlin.coroutines.jvm.internal.l implements Ka.l {
    public f(Ca.e eVar) {
        super(1, eVar);
    }

    public static final String a(d dVar) {
        return "Removing banner from monitor list " + dVar.a();
    }

    public static final String b(d dVar) {
        return "Error checking banner visibility for " + dVar.a() + ".Removing banner from visibility monitoring.";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Ca.e eVar) {
        return new f(eVar);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return new f((Ca.e) obj).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        ReentrantLock reentrantLock = j.f24102k;
        reentrantLock.lock();
        try {
            j.f24101j = null;
            Iterator it = j.f24103l.iterator();
            while (it.hasNext()) {
                final d dVar = (d) it.next();
                try {
                    if (!dVar.f24059c) {
                        g gVar = j.f24099h;
                        if (gVar.a(dVar)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) gVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.V
                                @Override // Ka.a
                                public final Object invoke() {
                                    return com.braze.managers.f.a(dVar);
                                }
                            }, 7, (Object) null);
                            it.remove();
                        }
                    }
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f24099h, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.W
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.f.b(dVar);
                        }
                    }, 4, (Object) null);
                    it.remove();
                }
            }
            ArrayList arrayList = j.f24103l;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((d) it2.next()).f24059c) {
                        g gVar2 = j.f24099h;
                        g.d();
                        break;
                    }
                }
            }
            G g10 = G.f62060a;
            reentrantLock.unlock();
            return g10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
