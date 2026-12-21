package com.braze.managers;

import com.braze.storage.w1;
import com.braze.support.BrazeLogger;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f24083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24084b;

    public h0(w1 brazeEventStorageProvider) {
        C4448t.f(brazeEventStorageProvider, "brazeEventStorageProvider");
        this.f24083a = brazeEventStorageProvider;
    }

    public static final String b(com.braze.models.k kVar) {
        return "Storage manager is closed. Not adding event: " + kVar;
    }

    public final void a(final com.braze.models.k event) {
        C4448t.f(event, "event");
        if (this.f24084b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.z0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.h0.b(event);
                }
            }, 6, (Object) null);
        } else {
            this.f24083a.a(event);
        }
    }

    public static final String b() {
        return "Started offline event recovery task.";
    }

    public final void a(final LinkedHashSet events) {
        C4448t.f(events, "events");
        if (this.f24084b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.A0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.h0.a(events);
                }
            }, 6, (Object) null);
        } else {
            this.f24083a.a(events);
        }
    }

    public static final String a(Set set) {
        return "Storage manager is closed. Not deleting events: " + set;
    }

    public final void a(com.braze.events.d internalEventPublisher) {
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        if (this.f24084b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.w0
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.h0.a();
                }
            }, 6, (Object) null);
            return;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.x0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.h0.b();
            }
        }, 7, (Object) null);
        final List events = C4423q.c1(this.f24083a.c());
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.y0
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.h0.a(events);
            }
        }, 6, (Object) null);
        C4448t.f(events, "events");
        internalEventPublisher.b(new com.braze.events.internal.dispatchmanager.c(com.braze.events.internal.dispatchmanager.b.ADD_BRAZE_EVENTS, events, null, null, 12), com.braze.events.internal.dispatchmanager.c.class);
    }

    public static final String a() {
        return "Storage manager is closed. Not starting offline recovery.";
    }

    public static final String a(List list) {
        return "Adding events to dispatch from storage: " + list;
    }
}
