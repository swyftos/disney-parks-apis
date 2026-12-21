package M4;

import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M5 extends N5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient int f8019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f8020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ N5 f8021e;

    M5(N5 n10, int i10, int i11) {
        this.f8021e = n10;
        this.f8019c = i10;
        this.f8020d = i11;
    }

    @Override // M4.M4
    final int d() {
        return this.f8021e.g() + this.f8019c + this.f8020d;
    }

    @Override // M4.M4
    final int g() {
        return this.f8021e.g() + this.f8019c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        G1.a(i10, this.f8020d, "index");
        return this.f8021e.get(i10 + this.f8019c);
    }

    @Override // M4.M4
    final Object[] h() {
        return this.f8021e.h();
    }

    @Override // M4.N5
    /* JADX INFO: renamed from: i */
    public final N5 subList(int i10, int i11) {
        G1.c(i10, i11, this.f8020d);
        N5 n10 = this.f8021e;
        int i12 = this.f8019c;
        return n10.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8020d;
    }

    @Override // M4.N5, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
