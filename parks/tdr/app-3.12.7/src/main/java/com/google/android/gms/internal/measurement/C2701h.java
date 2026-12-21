package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2701h implements InterfaceC2769q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2769q f27447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27448b;

    public C2701h(String str) {
        this.f27447a = InterfaceC2769q.f27557N;
        this.f27448b = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final String a() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Double b() {
        throw new IllegalStateException("Control is not a double");
    }

    public final InterfaceC2769q c() {
        return this.f27447a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q d() {
        return new C2701h(this.f27448b, this.f27447a.d());
    }

    public final String e() {
        return this.f27448b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2701h)) {
            return false;
        }
        C2701h c2701h = (C2701h) obj;
        return this.f27448b.equals(c2701h.f27448b) && this.f27447a.equals(c2701h.f27447a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Boolean h() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final int hashCode() {
        return (this.f27448b.hashCode() * 31) + this.f27447a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2769q
    public final Iterator n() {
        return null;
    }

    public C2701h(String str, InterfaceC2769q interfaceC2769q) {
        this.f27447a = interfaceC2769q;
        this.f27448b = str;
    }

    public C2701h() {
        throw null;
    }
}
