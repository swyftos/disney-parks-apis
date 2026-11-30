package com.braze.managers;

import android.graphics.Rect;
import android.view.View;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f {
    public static void a() {
        ReentrantLock reentrantLock = i.k;
        reentrantLock.lock();
        try {
            for (final c cVar : i.l) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) i.h, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.b2
                    public final Object invoke() {
                        return com.braze.managers.f.c(cVar);
                    }
                }, 6, (Object) null);
                cVar.c = false;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            b();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static void b() {
        if (i.j != null) {
            return;
        }
        i.j = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, 200L, null, new e(null), 2, null);
    }

    public static final String c(c cVar) {
        return "Resetting impression for " + cVar.a();
    }

    public static final String b(c cVar) {
        return "Banner is not shown " + cVar.a() + " because view is null";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a(final c cVar) throws NoWhenBranchMatchedException {
        View view = (View) cVar.b.get();
        if (view == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.z1
                public final Object invoke() {
                    return com.braze.managers.f.b(cVar);
                }
            }, 7, (Object) null);
            return true;
        }
        final String str = cVar.a;
        if (view.isShown()) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && rect.width() != 0 && rect.height() != 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.a2
                    public final Object invoke() {
                        return com.braze.managers.f.a(str);
                    }
                }, 7, (Object) null);
                kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(view, str, cVar, null), 3, (Object) null);
            }
        }
        return false;
    }

    public static final String a(String str) {
        return "Banner is shown " + str + ".";
    }
}
