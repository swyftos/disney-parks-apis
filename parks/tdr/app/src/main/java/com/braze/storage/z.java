package com.braze.storage;

import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z implements ab.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ab.d f15343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0.f.a f15344b;

    public z(ab.d dVar, A0.f.a aVar) {
        this.f15343a = dVar;
        this.f15344b = aVar;
    }

    public final Object collect(ab.e eVar, Ca.e eVar2) {
        Object objCollect = this.f15343a.collect(new y(eVar, this.f15344b), eVar2);
        return objCollect == Da.b.f() ? objCollect : G.a;
    }
}
