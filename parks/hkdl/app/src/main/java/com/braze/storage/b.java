package com.braze.storage;

import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class b {
    public final rn0.h a = rn0.l.b(1, 0, 2, (Object) null);

    public static final String b(b bVar) {
        return "Cache locked successfully for export: " + bVar;
    }

    public final synchronized Object a() {
        Object objC;
        try {
            if (this.a.a()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.c2
                    public final Object invoke() {
                        return com.braze.storage.b.b(this.a);
                    }
                }, 7, (Object) null);
                objC = c();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: vf.d2
                    public final Object invoke() {
                        return com.braze.storage.b.b();
                    }
                }, 7, (Object) null);
                objC = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return objC;
    }

    public abstract Object c();

    public abstract void c(Object obj, boolean z);

    public static final String b() {
        return "Received call to export dirty object, but the cache was already locked.";
    }

    public static final String b(Object obj, boolean z) {
        return "Tried to confirm outboundObject [" + obj + "] with success [" + z + "], but the cache wasn't locked, so not doing anything.";
    }

    public final synchronized void a(final Object obj, final boolean z) {
        if (this.a.c() != 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: vf.a2
                public final Object invoke() {
                    return com.braze.storage.b.b(obj, z);
                }
            }, 6, (Object) null);
            return;
        }
        c(obj, z);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.b2
            public final Object invoke() {
                return com.braze.storage.b.a(this.a);
            }
        }, 6, (Object) null);
        this.a.release();
    }

    public static final String a(b bVar) {
        return "Notifying confirmAndUnlock listeners for cache: " + bVar;
    }
}
