package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2693g implements InterfaceC2769q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f27421a;

    public C2693g(Boolean bool) {
        this.f27421a = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        return Boolean.toString(this.f27421a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        return Double.valueOf(true != this.f27421a ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        return new C2693g(Boolean.valueOf(this.f27421a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2693g) && this.f27421a == ((C2693g) obj).f27421a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        return Boolean.valueOf(this.f27421a);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f27421a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        if ("toString".equals(str)) {
            return new C2796u(Boolean.toString(this.f27421a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f27421a), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return null;
    }

    public final String toString() {
        return String.valueOf(this.f27421a);
    }
}
