package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e0 implements ab.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ab.d f15151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15153c;

    public e0(ab.d dVar, A0.f.a aVar, Object obj) {
        this.f15151a = dVar;
        this.f15152b = aVar;
        this.f15153c = obj;
    }

    public final Object collect(ab.e eVar, Ca.e eVar2) {
        Object objCollect = this.f15151a.collect(new d0(eVar, this.f15152b, this.f15153c), eVar2);
        return objCollect == Da.b.f() ? objCollect : G.a;
    }
}
