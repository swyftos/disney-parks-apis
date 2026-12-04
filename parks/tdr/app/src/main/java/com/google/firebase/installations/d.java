package com.google.firebase.installations;

import X4.C0767k;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class d implements g {
    private final h a;
    private final C0767k<f> b;

    public d(h hVar, C0767k<f> c0767k) {
        this.a = hVar;
        this.b = c0767k;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        this.b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(p017g6.d dVar) {
        if (!dVar.k() || this.a.f(dVar)) {
            return false;
        }
        this.b.c(f.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }
}
