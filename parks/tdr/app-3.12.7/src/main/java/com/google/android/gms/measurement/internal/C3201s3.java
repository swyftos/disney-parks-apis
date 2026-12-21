package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3201s3 extends AbstractC3178o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G3 f30300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C3201s3(G3 g10, InterfaceC3191q2 interfaceC3191q2) {
        super(interfaceC3191q2);
        this.f30300e = g10;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3178o
    public final void c() {
        this.f30300e.f30193a.b().w().a("Tasks have been queued for a long time");
    }
}
