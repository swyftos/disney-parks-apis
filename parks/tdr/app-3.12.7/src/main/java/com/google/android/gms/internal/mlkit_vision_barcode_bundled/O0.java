package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27823b;

    O0(Object obj, int i10) {
        this.f27822a = obj;
        this.f27823b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O0)) {
            return false;
        }
        O0 o10 = (O0) obj;
        return this.f27822a == o10.f27822a && this.f27823b == o10.f27823b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f27822a) * 65535) + this.f27823b;
    }
}
