package com.braze.managers;

import Xa.L;
import android.graphics.Rect;
import android.view.View;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {
    public static void b() {
        ReentrantLock reentrantLock = j.f14624k;
        reentrantLock.lock();
        try {
            for (final d dVar : j.f14625l) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) j.f14621h, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.Z
                    public final Object invoke() {
                        return com.braze.managers.g.c(dVar);
                    }
                }, 6, (Object) null);
                dVar.f14581c = false;
            }
            G g5 = G.a;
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
        if (j.f14623j != null) {
            return;
        }
        j.f14623j = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, 200L, null, new f(null), 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final d dVar) throws NoWhenBranchMatchedException {
        View view = (View) dVar.f14580b.get();
        if (view == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.X
                public final Object invoke() {
                    return com.braze.managers.g.b(dVar);
                }
            }, 7, (Object) null);
            return true;
        }
        final String str = dVar.f14579a;
        if (view.isShown()) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && rect.width() != 0 && rect.height() != 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.Y
                    public final Object invoke() {
                        return com.braze.managers.g.a(str);
                    }
                }, 7, (Object) null);
                Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new e(view, str, dVar, null), 3, (Object) null);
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
