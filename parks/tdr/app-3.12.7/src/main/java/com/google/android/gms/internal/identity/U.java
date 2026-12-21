package com.google.android.gms.internal.identity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class U extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final W f26926c;

    U(W w10, int i10) {
        super(w10.size(), i10);
        this.f26926c = w10;
    }

    @Override // com.google.android.gms.internal.identity.S
    protected final Object a(int i10) {
        return this.f26926c.get(i10);
    }
}
