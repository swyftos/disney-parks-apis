package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class z implements p012ab.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p012ab.d f24821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24822b;

    public z(p012ab.d dVar, z0.f.a aVar) {
        this.f24821a = dVar;
        this.f24822b = aVar;
    }

    @Override // p012ab.d
    public final Object collect(p012ab.e eVar, Ca.e eVar2) {
        Object objCollect = this.f24821a.collect(new y(eVar, this.f24822b), eVar2);
        return objCollect == Da.b.f() ? objCollect : G.f62060a;
    }
}
