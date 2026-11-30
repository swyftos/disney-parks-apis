package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class q extends o {
    private final s c;

    q(s sVar, int i) {
        super(sVar.size(), i);
        this.c = sVar;
    }

    @Override // com.google.android.play.integrity.internal.o
    protected final Object a(int i) {
        return this.c.get(i);
    }
}
