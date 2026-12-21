package com.braze.storage;

import Xa.C2057k;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.storage.w1;
import com.braze.support.BrazeLogger;
import java.util.Collection;
import java.util.Set;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f24807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24809c;

    public w1(j storage, com.braze.events.d eventPublisher) {
        C4448t.f(storage, "storage");
        C4448t.f(eventPublisher, "eventPublisher");
        this.f24807a = storage;
        this.f24808b = eventPublisher;
    }

    public static final String a() {
        return "Storage provider is closed. Not getting all events.";
    }

    public static final String b() {
        return "Failed to get all events from storage.";
    }

    public static final String d() {
        return "Failed to log storage exception";
    }

    public final Collection c() {
        if (this.f24809c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: a3.p3
                @Override // Ka.a
                public final Object invoke() {
                    return w1.a();
                }
            }, 6, (Object) null);
            return U.d();
        }
        try {
            return this.f24807a.b();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.q3
                @Override // Ka.a
                public final Object invoke() {
                    return w1.b();
                }
            }, 4, (Object) null);
            a(e10);
            return U.d();
        }
    }

    public final void a(final com.braze.models.k event) {
        C4448t.f(event, "event");
        a("add event " + event, new Ka.a() { // from class: a3.s3
            @Override // Ka.a
            public final Object invoke() {
                return w1.a(this.f14583a, event);
            }
        });
    }

    public static final G a(w1 w1Var, com.braze.models.k kVar) {
        w1Var.f24807a.a(kVar);
        return G.f62060a;
    }

    public final void a(final Set events) {
        C4448t.f(events, "events");
        a("delete events " + events, new Ka.a() { // from class: a3.u3
            @Override // Ka.a
            public final Object invoke() {
                return w1.a(this.f14593a, events);
            }
        });
    }

    public static final G a(w1 w1Var, Set set) {
        w1Var.f24807a.a(set);
        return G.f62060a;
    }

    public final void a(Exception exc) {
        try {
            this.f24808b.b(new com.braze.exceptions.b("A storage exception has occurred!", exc), com.braze.exceptions.b.class);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.r3
                @Override // Ka.a
                public final Object invoke() {
                    return w1.d();
                }
            }, 4, (Object) null);
        }
    }

    public final void a(final String str, Ka.a aVar) {
        if (!this.f24809c) {
            C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new v1(aVar, this, str, null), 3, null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: a3.t3
                @Override // Ka.a
                public final Object invoke() {
                    return w1.a(str);
                }
            }, 6, (Object) null);
        }
    }

    public static final String a(String str) {
        return "Storage provider is closed. Failed to " + str;
    }
}
