package com.google.firebase.installations;

import W4.C2003k;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C2003k<String> f31925a;

    public e(C2003k<String> c2003k) {
        this.f31925a = c2003k;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(p047d6.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f31925a.e(dVar.d());
        return true;
    }
}
