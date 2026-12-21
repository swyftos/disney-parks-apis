package androidx.media3.extractor.flv;

import J0.r;
import M0.v;
import androidx.media3.common.ParserException;
import p042d1.C3269d;
import p042d1.O;

/* JADX INFO: compiled from: VideoTagPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f20880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f20881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20885g;

    public d(O o10) {
        super(o10);
        this.f20880b = new v(N0.d.f8924a);
        this.f20881c = new v(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        int iH = vVar.H();
        int i10 = (iH >> 4) & 15;
        int i11 = iH & 15;
        if (i11 == 7) {
            this.f20885g = i10;
            return i10 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i11);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(v vVar, long j10) throws ParserException {
        int iH = vVar.H();
        long jR = j10 + (((long) vVar.r()) * 1000);
        if (iH == 0 && !this.f20883e) {
            v vVar2 = new v(new byte[vVar.a()]);
            vVar.l(vVar2.e(), 0, vVar.a());
            C3269d c3269dB = C3269d.b(vVar2);
            this.f20882d = c3269dB.f32575b;
            this.f20855a.f(new r.b().o0("video/avc").O(c3269dB.f32585l).t0(c3269dB.f32576c).Y(c3269dB.f32577d).k0(c3269dB.f32584k).b0(c3269dB.f32574a).K());
            this.f20883e = true;
            return false;
        }
        if (iH != 1 || !this.f20883e) {
            return false;
        }
        int i10 = this.f20885g == 1 ? 1 : 0;
        if (!this.f20884f && i10 == 0) {
            return false;
        }
        byte[] bArrE = this.f20881c.e();
        bArrE[0] = 0;
        bArrE[1] = 0;
        bArrE[2] = 0;
        int i11 = 4 - this.f20882d;
        int i12 = 0;
        while (vVar.a() > 0) {
            vVar.l(this.f20881c.e(), i11, this.f20882d);
            this.f20881c.U(0);
            int iL = this.f20881c.L();
            this.f20880b.U(0);
            this.f20855a.d(this.f20880b, 4);
            this.f20855a.d(vVar, iL);
            i12 = i12 + 4 + iL;
        }
        this.f20855a.c(jR, i10, i12, 0, null);
        this.f20884f = true;
        return true;
    }
}
