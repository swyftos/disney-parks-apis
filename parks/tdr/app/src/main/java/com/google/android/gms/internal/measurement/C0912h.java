package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0912h implements InterfaceC0980q {
    private final InterfaceC0980q a;
    private final String b;

    public C0912h(String str) {
        this.a = InterfaceC0980q.N;
        this.b = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final String a() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Double b() {
        throw new IllegalStateException("Control is not a double");
    }

    public final InterfaceC0980q c() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q d() {
        return new C0912h(this.b, this.a.d());
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0912h)) {
            return false;
        }
        C0912h c0912h = (C0912h) obj;
        return this.b.equals(c0912h.b) && this.a.equals(c0912h.a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Boolean h() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q j(String str, C1 c1, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0980q
    public final Iterator n() {
        return null;
    }

    public C0912h(String str, InterfaceC0980q interfaceC0980q) {
        this.a = interfaceC0980q;
        this.b = str;
    }

    public C0912h() {
        throw null;
    }
}
