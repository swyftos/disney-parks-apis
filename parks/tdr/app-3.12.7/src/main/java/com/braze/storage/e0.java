package com.braze.storage;

import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e0 implements p012ab.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p012ab.d f24629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.f.a f24630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24631c;

    public e0(p012ab.d dVar, z0.f.a aVar, Object obj) {
        this.f24629a = dVar;
        this.f24630b = aVar;
        this.f24631c = obj;
    }

    @Override // p012ab.d
    public final Object collect(p012ab.e eVar, Ca.e eVar2) {
        Object objCollect = this.f24629a.collect(new d0(eVar, this.f24630b, this.f24631c), eVar2);
        return objCollect == Da.b.f() ? objCollect : G.f62060a;
    }
}
