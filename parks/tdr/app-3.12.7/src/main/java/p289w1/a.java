package p289w1;

import p042d1.C3273h;
import p042d1.F;

/* JADX INFO: compiled from: ConstantBitrateSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends C3273h implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f57890h;

    public a(long j10, long j11, F.a aVar, boolean z10) {
        this(j10, j11, aVar.f32499f, aVar.f32496c, z10);
    }

    @Override // p289w1.g
    public long f() {
        return -1L;
    }

    @Override // p289w1.g
    public long h(long j10) {
        return b(j10);
    }

    @Override // p289w1.g
    public int l() {
        return this.f57890h;
    }

    public a(long j10, long j11, int i10, int i11, boolean z10) {
        super(j10, j11, i10, i11, z10);
        this.f57890h = i10;
    }
}
