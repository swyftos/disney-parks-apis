package com.braze.managers;

import Xa.J;
import android.content.BroadcastReceiver;
import com.braze.support.BrazeLogger;
import java.util.concurrent.locks.ReentrantLock;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f14722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f14723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f14724c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, BroadcastReceiver.PendingResult pendingResult, Ca.e eVar) {
        super(2, eVar);
        this.f14723b = wVar;
        this.f14724c = pendingResult;
    }

    public static final String a() {
        return "Failed to log throwable during seal session.";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        t tVar = new t(this.f14723b, this.f14724c, eVar);
        tVar.f14722a = obj;
        return tVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        J j5 = (J) this.f14722a;
        w wVar = this.f14723b;
        ReentrantLock reentrantLock = wVar.f14743h;
        reentrantLock.lock();
        try {
            try {
                wVar.j();
            } catch (Exception e5) {
                try {
                    wVar.f14738c.b(e5, Throwable.class);
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j5, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: M2.j3
                        public final Object invoke() {
                            return com.braze.managers.t.a();
                        }
                    }, 4, (Object) null);
                }
            }
            G g5 = G.a;
            reentrantLock.unlock();
            this.f14724c.finish();
            return g5;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
