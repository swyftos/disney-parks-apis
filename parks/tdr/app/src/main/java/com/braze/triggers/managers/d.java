package com.braze.triggers.managers;

import com.braze.support.BrazeLogger;
import com.braze.triggers.managers.d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f15456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f15457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f15458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f15460e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, com.braze.triggers.actions.a aVar, com.braze.triggers.events.b bVar, long j5, long j6, Ca.e eVar) {
        super(1, eVar);
        this.f15456a = fVar;
        this.f15457b = aVar;
        this.f15458c = bVar;
        this.f15459d = j5;
        this.f15460e = j6;
    }

    public static final String a(long j5) {
        return "Performing triggered action after a delay of " + j5 + " ms.";
    }

    public final Ca.e create(Ca.e eVar) {
        return new d(this.f15456a, this.f15457b, this.f15458c, this.f15459d, this.f15460e, eVar);
    }

    public final Object invoke(Object obj) {
        return create((Ca.e) obj).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Da.b.f();
        s.b(obj);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        f fVar = this.f15456a;
        final long j5 = this.f15460e;
        BrazeLogger.brazelog$default(brazeLogger, (Object) fVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: g3.E
            public final Object invoke() {
                return d.a(j5);
            }
        }, 7, (Object) null);
        com.braze.triggers.actions.a aVar = this.f15457b;
        f fVar2 = this.f15456a;
        aVar.a(fVar2.f15467a, fVar2.f15469c, this.f15458c, this.f15459d);
        return G.a;
    }
}
