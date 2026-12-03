package com.braze.requests.framework;

import Ua.s;
import com.braze.requests.o;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f15007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f15010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f15012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15014h;

    public h(o oVar, long j5, long j6) {
        i iVar = i.PENDING_START;
        t.f(oVar, "request");
        t.f(iVar, "state");
        this.f15007a = oVar;
        this.f15008b = j5;
        this.f15009c = j6;
        this.f15010d = iVar;
        this.f15011e = 0;
        this.f15012f = null;
        this.f15013g = j6;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j5, final i iVar) throws NoWhenBranchMatchedException {
        t.f(iVar, "newState");
        if (this.f15010d != iVar) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Ka.a() { // from class: Y2.G
                public final Object invoke() {
                    return com.braze.requests.framework.h.a(this.f5336a, iVar, j5);
                }
            }, 2, (Object) null);
            this.f15013g = j5;
            this.f15010d = iVar;
            if (iVar == i.PENDING_RETRY) {
                this.f15014h++;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Ka.a() { // from class: Y2.H
                    public final Object invoke() {
                        return com.braze.requests.framework.h.a(this.f5339a, j5);
                    }
                }, 2, (Object) null);
            }
        }
    }

    public static final String a(h hVar, i iVar, long j5) {
        return "Moving from " + hVar.f15010d + " -> " + iVar + " with time " + j5 + " for \n" + hVar.a(j5);
    }

    public static final String a(h hVar, long j5) {
        return "Moving to pending retry.Updated retry count: " + hVar.f15014h + " for: \n" + hVar.a(j5);
    }

    public final String a(long j5) {
        return s.l("\n            |RequestInfo for " + this.f15007a.hashCode() + " \n            | at " + j5 + "\n            | request.target = " + ((com.braze.requests.b) this.f15007a).e() + "\n            | nextAdvance = " + (this.f15008b - j5) + "\n            | createdAt = " + (this.f15009c - j5) + "\n            | state = " + this.f15010d + "\n            | lastStateMovedAt = " + (this.f15013g - j5) + "\n            | timesMovedToRetry = " + this.f15014h + "\n        ", (String) null, 1, (Object) null);
    }
}
