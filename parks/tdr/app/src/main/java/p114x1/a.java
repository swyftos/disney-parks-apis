package p114x1;

import p023e1.C1153h;
import p023e1.F;

/* JADX INFO: compiled from: ConstantBitrateSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends C1153h implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21314h;

    public a(long j5, long j6, F.a aVar, boolean z4) {
        this(j5, j6, aVar.f16992f, aVar.f16989c, z4);
    }

    @Override // p114x1.g
    public long g() {
        return -1L;
    }

    @Override // p114x1.g
    public long j(long j5) {
        return b(j5);
    }

    @Override // p114x1.g
    public int l() {
        return this.f21314h;
    }

    public a(long j5, long j6, int i5, int i6, boolean z4) {
        super(j5, j6, i5, i6, z4);
        this.f21314h = i5;
    }
}
