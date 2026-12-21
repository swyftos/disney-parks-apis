package com.braze.storage;

import com.braze.storage.k1;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h3 f24681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24682b;

    public k1(h3 sessionStorageManager, com.braze.events.d eventPublisher) {
        C4448t.f(sessionStorageManager, "sessionStorageManager");
        C4448t.f(eventPublisher, "eventPublisher");
        this.f24681a = sessionStorageManager;
        this.f24682b = eventPublisher;
    }

    public static final String a() {
        return "Failed to get the active session from the storage.";
    }

    public static final String b() {
        return "Failed to delete the sealed session from the storage.";
    }

    public static final String d() {
        return "Error occured while publishing exception.";
    }

    public static final String e() {
        return "Failed to upsert active session in the storage.";
    }

    public final com.braze.models.p c() {
        try {
            return this.f24681a.c();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.E1
                @Override // Ka.a
                public final Object invoke() {
                    return k1.a();
                }
            }, 4, (Object) null);
            a(this.f24682b, e10);
            return null;
        }
    }

    public final void a(com.braze.models.p session) {
        C4448t.f(session, "session");
        try {
            this.f24681a.a(session);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.F1
                @Override // Ka.a
                public final Object invoke() {
                    return k1.e();
                }
            }, 4, (Object) null);
            a(this.f24682b, e10);
        }
    }

    public final void a(String sessionId) {
        C4448t.f(sessionId, "sessionId");
        try {
            this.f24681a.a(sessionId);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.D1
                @Override // Ka.a
                public final Object invoke() {
                    return k1.b();
                }
            }, 4, (Object) null);
            a(this.f24682b, e10);
        }
    }

    public final void a(com.braze.events.d eventPublisher, Exception throwable) {
        C4448t.f(eventPublisher, "eventPublisher");
        C4448t.f(throwable, "throwable");
        try {
            eventPublisher.b(new com.braze.exceptions.b("A storage exception has occurred. Please view the stack trace for more details.", throwable), com.braze.exceptions.b.class);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.G1
                @Override // Ka.a
                public final Object invoke() {
                    return k1.d();
                }
            }, 4, (Object) null);
        }
    }
}
