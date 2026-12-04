package com.braze.triggers.managers;

import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends l implements Ka.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.actions.a f15461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f15462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.triggers.events.b f15463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.braze.triggers.actions.a aVar, f fVar, com.braze.triggers.events.b bVar, long j5, Ca.e eVar) {
        super(1, eVar);
        this.f15461a = aVar;
        this.f15462b = fVar;
        this.f15463c = bVar;
        this.f15464d = j5;
    }

    public final Ca.e create(Ca.e eVar) {
        return new e(this.f15461a, this.f15462b, this.f15463c, this.f15464d, eVar);
    }

    public final Object invoke(Object obj) {
        return create((Ca.e) obj).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        com.braze.triggers.actions.a aVar = this.f15461a;
        f fVar = this.f15462b;
        aVar.a(fVar.f15467a, fVar.f15469c, this.f15463c, this.f15464d);
        return G.a;
    }
}
