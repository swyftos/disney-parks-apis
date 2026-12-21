package com.braze.managers;

import Xa.L;
import android.content.BroadcastReceiver;
import com.braze.support.BrazeLogger;
import java.util.concurrent.locks.ReentrantLock;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t extends p144kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f24201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f24202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, BroadcastReceiver.PendingResult pendingResult, Ca.e eVar) {
        super(2, eVar);
        this.f24201b = wVar;
        this.f24202c = pendingResult;
    }

    public static final String a() {
        return "Failed to log throwable during seal session.";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        t tVar = new t(this.f24201b, this.f24202c, eVar);
        tVar.f24200a = obj;
        return tVar;
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((L) obj, (Ca.e) obj2)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        p337za.s.b(obj);
        L l10 = (L) this.f24200a;
        w wVar = this.f24201b;
        ReentrantLock reentrantLock = wVar.f24221h;
        reentrantLock.lock();
        try {
            try {
                wVar.j();
            } catch (Exception e10) {
                try {
                    wVar.f24216c.b(e10, Throwable.class);
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l10, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: L2.j3
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.t.a();
                        }
                    }, 4, (Object) null);
                }
            }
            G g10 = G.f62060a;
            reentrantLock.unlock();
            this.f24202c.finish();
            return g10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
