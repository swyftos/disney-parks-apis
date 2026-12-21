package Y0;

import A1.j;
import A1.k;
import A1.r;

/* JADX INFO: compiled from: DelegatingSubtitleDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r f13552p;

    public b(String str, r rVar) {
        super(str);
        this.f13552p = rVar;
    }

    @Override // A1.j
    protected k C(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f13552p.b();
        }
        return this.f13552p.e(bArr, 0, i10);
    }
}
