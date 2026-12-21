package com.braze.triggers.managers;

import com.braze.support.BrazeLogger;
import com.braze.triggers.managers.d;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f24934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f24935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f24936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24938e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, com.braze.triggers.actions.a aVar, com.braze.triggers.events.b bVar, long j10, long j11, Ca.e eVar) {
        super(1, eVar);
        this.f24934a = fVar;
        this.f24935b = aVar;
        this.f24936c = bVar;
        this.f24937d = j10;
        this.f24938e = j11;
    }

    public static final String a(long j10) {
        return "Performing triggered action after a delay of " + j10 + " ms.";
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Ca.e eVar) {
        return new d(this.f24934a, this.f24935b, this.f24936c, this.f24937d, this.f24938e, eVar);
    }

    @Override // Ka.l
    public final Object invoke(Object obj) {
        return ((d) create((Ca.e) obj)).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        f fVar = this.f24934a;
        final long j10 = this.f24938e;
        BrazeLogger.brazelog$default(brazeLogger, (Object) fVar, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: f3.E
            @Override // Ka.a
            public final Object invoke() {
                return d.a(j10);
            }
        }, 7, (Object) null);
        com.braze.triggers.actions.a aVar = this.f24935b;
        f fVar2 = this.f24934a;
        aVar.a(fVar2.f24945a, fVar2.f24947c, this.f24936c, this.f24937d);
        return G.f62060a;
    }
}
