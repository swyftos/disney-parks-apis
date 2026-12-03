package com.google.firebase.installations;

import X4.C0767k;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class e implements g {
    final C0767k<String> a;

    public e(C0767k<String> c0767k) {
        this.a = c0767k;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(p017g6.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.a.e(dVar.d());
        return true;
    }
}
