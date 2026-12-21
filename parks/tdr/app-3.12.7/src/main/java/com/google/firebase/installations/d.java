package com.google.firebase.installations;

import W4.C2003k;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f31923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2003k<f> f31924b;

    public d(h hVar, C2003k<f> c2003k) {
        this.f31923a = hVar;
        this.f31924b = c2003k;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        this.f31924b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(p047d6.d dVar) {
        if (!dVar.k() || this.f31923a.f(dVar)) {
            return false;
        }
        this.f31924b.c(f.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }
}
