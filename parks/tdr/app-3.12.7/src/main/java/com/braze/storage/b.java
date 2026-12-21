package com.braze.storage;

import com.braze.storage.b;
import com.braze.support.BrazeLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p091gb.h f24601a = p091gb.l.b(1, 0, 2, null);

    public static final String b(b bVar) {
        return "Cache locked successfully for export: " + bVar;
    }

    public final synchronized Object a() {
        Object objC;
        try {
            if (this.f24601a.c()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.Q0
                    @Override // Ka.a
                    public final Object invoke() {
                        return b.b(this.f14491a);
                    }
                }, 7, (Object) null);
                objC = c();
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.R0
                    @Override // Ka.a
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

    public abstract void c(Object obj, boolean z10);

    public static final String b() {
        return "Received call to export dirty object, but the cache was already locked.";
    }

    public static final String b(Object obj, boolean z10) {
        return "Tried to confirm outboundObject [" + obj + "] with success [" + z10 + "], but the cache wasn't locked, so not doing anything.";
    }

    public final synchronized void a(final Object obj, final boolean z10) {
        if (this.f24601a.b() != 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: a3.O0
                @Override // Ka.a
                public final Object invoke() {
                    return b.b(obj, z10);
                }
            }, 6, (Object) null);
            return;
        }
        c(obj, z10);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.P0
            @Override // Ka.a
            public final Object invoke() {
                return b.a(this.f14488a);
            }
        }, 6, (Object) null);
        this.f24601a.a();
    }

    public static final String a(b bVar) {
        return "Notifying confirmAndUnlock listeners for cache: " + bVar;
    }
}
