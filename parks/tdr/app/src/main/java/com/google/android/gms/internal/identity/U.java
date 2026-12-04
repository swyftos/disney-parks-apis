package com.google.android.gms.internal.identity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class U extends S {
    private final W c;

    U(W w, int i) {
        super(w.size(), i);
        this.c = w;
    }

    @Override // com.google.android.gms.internal.identity.S
    protected final Object a(int i) {
        return this.c.get(i);
    }
}
