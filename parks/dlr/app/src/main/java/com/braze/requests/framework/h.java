package com.braze.requests.framework;

import com.braze.requests.n;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h {
    public final n a;
    public long b;
    public final long c;
    public i d;
    public int e;
    public Integer f;
    public long g;
    public int h;

    public h(n nVar, long j, long j2) {
        i iVar = i.PENDING_START;
        Intrinsics.checkNotNullParameter(nVar, "request");
        Intrinsics.checkNotNullParameter(iVar, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        this.a = nVar;
        this.b = j;
        this.c = j2;
        this.d = iVar;
        this.e = 0;
        this.f = null;
        this.g = j2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final long j, final i iVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(iVar, "newState");
        if (this.d != iVar) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Function0() { // from class: xf.g0
                public final Object invoke() {
                    return com.braze.requests.framework.h.a(this.a, iVar, j);
                }
            }, 2, (Object) null);
            this.g = j;
            this.d = iVar;
            if (iVar == i.PENDING_RETRY) {
                this.h++;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, new Function0() { // from class: xf.h0
                    public final Object invoke() {
                        return com.braze.requests.framework.h.a(this.a, j);
                    }
                }, 2, (Object) null);
            }
        }
    }

    public static final String a(h hVar, i iVar, long j) {
        return "Moving from " + hVar.d + " -> " + iVar + " with time " + j + " for \n" + hVar.a(j);
    }

    public static final String a(h hVar, long j) {
        return "Moving to pending retry.Updated retry count: " + hVar.h + " for: \n" + hVar.a(j);
    }

    public final String a(long j) {
        return StringsKt.trimMargin$default("\n            |RequestInfo for " + this.a.hashCode() + " \n            | at " + j + "\n            | request.target = " + ((com.braze.requests.b) this.a).e() + "\n            | nextAdvance = " + (this.b - j) + "\n            | createdAt = " + (this.c - j) + "\n            | state = " + this.d + "\n            | lastStateMovedAt = " + (this.g - j) + "\n            | timesMovedToRetry = " + this.h + "\n        ", (String) null, 1, (Object) null);
    }
}
