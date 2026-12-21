package com.braze.requests.framework;

import Ua.s;
import com.braze.requests.o;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f24485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f24488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f24490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24492h;

    public h(o request, long j10, long j11) {
        i state = i.PENDING_START;
        C4448t.f(request, "request");
        C4448t.f(state, "state");
        this.f24485a = request;
        this.f24486b = j10;
        this.f24487c = j11;
        this.f24488d = state;
        this.f24489e = 0;
        this.f24490f = null;
        this.f24491g = j11;
    }

    public final void a(final long j10, final i newState) {
        C4448t.f(newState, "newState");
        if (this.f24488d != newState) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Ka.a() { // from class: X2.G
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.framework.h.a(this.f13093a, newState, j10);
                }
            }, 2, (Object) null);
            this.f24491g = j10;
            this.f24488d = newState;
            if (newState == i.PENDING_RETRY) {
                this.f24492h++;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Ka.a() { // from class: X2.H
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.requests.framework.h.a(this.f13096a, j10);
                    }
                }, 2, (Object) null);
            }
        }
    }

    public static final String a(h hVar, i iVar, long j10) {
        return "Moving from " + hVar.f24488d + " -> " + iVar + " with time " + j10 + " for \n" + hVar.a(j10);
    }

    public static final String a(h hVar, long j10) {
        return "Moving to pending retry.Updated retry count: " + hVar.f24492h + " for: \n" + hVar.a(j10);
    }

    public final String a(long j10) {
        return s.l("\n            |RequestInfo for " + this.f24485a.hashCode() + " \n            | at " + j10 + "\n            | request.target = " + ((com.braze.requests.b) this.f24485a).e() + "\n            | nextAdvance = " + (this.f24486b - j10) + "\n            | createdAt = " + (this.f24487c - j10) + "\n            | state = " + this.f24488d + "\n            | lastStateMovedAt = " + (this.f24491g - j10) + "\n            | timesMovedToRetry = " + this.f24492h + "\n        ", null, 1, null);
    }
}
