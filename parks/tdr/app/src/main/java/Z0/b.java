package Z0;

import B1.j;
import B1.k;
import B1.r;

/* JADX INFO: compiled from: DelegatingSubtitleDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r f5385p;

    public b(String str, r rVar) {
        super(str);
        this.f5385p = rVar;
    }

    @Override // B1.j
    protected k C(byte[] bArr, int i5, boolean z4) {
        if (z4) {
            this.f5385p.c();
        }
        return this.f5385p.e(bArr, 0, i5);
    }
}
