package com.braze.managers;

import Xa.C2057k;
import android.graphics.Rect;
import android.view.View;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import java.util.concurrent.locks.ReentrantLock;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {
    public static void b() {
        ReentrantLock reentrantLock = j.f24102k;
        reentrantLock.lock();
        try {
            for (final d dVar : j.f24103l) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f24099h, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.Z
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.g.c(dVar);
                    }
                }, 6, (Object) null);
                dVar.f24059c = false;
            }
            G g10 = G.f62060a;
            reentrantLock.unlock();
            d();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String c(d dVar) {
        return "Resetting impression for " + dVar.a();
    }

    public static void d() {
        if (j.f24101j != null) {
            return;
        }
        j.f24101j = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, 200L, null, new f(null), 2, null);
    }

    public final boolean a(final d dVar) {
        View view = (View) dVar.f24058b.get();
        if (view == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.X
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.g.b(dVar);
                }
            }, 7, (Object) null);
            return true;
        }
        final String str = dVar.f24057a;
        if (view.isShown()) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && rect.width() != 0 && rect.height() != 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.Y
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.g.a(str);
                    }
                }, 7, (Object) null);
                C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new e(view, str, dVar, null), 3, null);
            }
        }
        return false;
    }

    public static final String a(String str) {
        return "Banner is shown " + str + ".";
    }

    public static final String b(d dVar) {
        return "Banner is not shown " + dVar.a() + " because view is null";
    }
}
