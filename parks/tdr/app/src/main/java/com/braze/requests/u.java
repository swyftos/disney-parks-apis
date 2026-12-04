package com.braze.requests;

import Xa.J;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u extends kotlin.coroutines.jvm.internal.l implements Ka.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f15065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.h f15066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.requests.framework.c f15067c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, com.braze.requests.framework.h hVar, com.braze.requests.framework.c cVar, Ca.e eVar) {
        super(2, eVar);
        this.f15065a = vVar;
        this.f15066b = hVar;
        this.f15067c = cVar;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new u(this.f15065a, this.f15066b, this.f15067c, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        za.s.b(obj);
        v vVar = this.f15065a;
        new e(this.f15066b, vVar.f15085a, vVar.f15086b, vVar.f15087c, vVar.f15090f, vVar.f15088d, vVar.f15089e, vVar.f15091g, this.f15067c).c();
        return G.a;
    }
}
