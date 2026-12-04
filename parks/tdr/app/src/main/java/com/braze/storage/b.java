package com.braze.storage;

import com.braze.storage.b;
import com.braze.support.BrazeLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gb.h f15123a = gb.l.b(1, 0, 2, (Object) null);

    public static final String b(b bVar) {
        return "Cache locked successfully for export: " + bVar;
    }

    public final synchronized Object a() {
        Object objC;
        try {
            if (this.f15123a.c()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.Q0
                    public final Object invoke() {
                        return b.b(this.f13270a);
                    }
                }, 7, (Object) null);
                objC = c();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.R0
                    public final Object invoke() {
                        return b.b();
                    }
                }, 7, (Object) null);
                objC = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return objC;
    }

    public abstract Object c();

    public abstract void c(Object obj, boolean z4);

    public static final String b() {
        return "Received call to export dirty object, but the cache was already locked.";
    }

    public static final String b(Object obj, boolean z4) {
        return "Tried to confirm outboundObject [" + obj + "] with success [" + z4 + "], but the cache wasn't locked, so not doing anything.";
    }

    public final synchronized void a(final Object obj, final boolean z4) {
        if (this.f15123a.b() != 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.O0
                public final Object invoke() {
                    return b.b(obj, z4);
                }
            }, 6, (Object) null);
            return;
        }
        c(obj, z4);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.P0
            public final Object invoke() {
                return b.a(this.f13267a);
            }
        }, 6, (Object) null);
        this.f15123a.a();
    }

    public static final String a(b bVar) {
        return "Notifying confirmAndUnlock listeners for cache: " + bVar;
    }
}
