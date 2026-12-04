package androidx.media3.extractor.flv;

import K0.r;
import N0.v;
import androidx.media3.common.ParserException;
import p023e1.C1149d;
import p023e1.O;

/* JADX INFO: compiled from: VideoTagPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f11528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f11529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11533g;

    public d(O o5) {
        super(o5);
        this.f11528b = new v(O0.d.f3286a);
        this.f11529c = new v(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        int iH = vVar.H();
        int i5 = (iH >> 4) & 15;
        int i6 = iH & 15;
        if (i6 == 7) {
            this.f11533g = i5;
            return i5 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i6);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(v vVar, long j5) throws ParserException {
        int iH = vVar.H();
        long jR = j5 + (((long) vVar.r()) * 1000);
        if (iH == 0 && !this.f11531e) {
            v vVar2 = new v(new byte[vVar.a()]);
            vVar.l(vVar2.e(), 0, vVar.a());
            C1149d c1149dB = C1149d.b(vVar2);
            this.f11530d = c1149dB.f17068b;
            this.f11503a.a(new r.b().o0("video/avc").O(c1149dB.f17078l).t0(c1149dB.f17069c).Y(c1149dB.f17070d).k0(c1149dB.f17077k).b0(c1149dB.f17067a).K());
            this.f11531e = true;
            return false;
        }
        if (iH != 1 || !this.f11531e) {
            return false;
        }
        int i5 = this.f11533g == 1 ? 1 : 0;
        if (!this.f11532f && i5 == 0) {
            return false;
        }
        byte[] bArrE = this.f11529c.e();
        bArrE[0] = 0;
        bArrE[1] = 0;
        bArrE[2] = 0;
        int i6 = 4 - this.f11530d;
        int i7 = 0;
        while (vVar.a() > 0) {
            vVar.l(this.f11529c.e(), i6, this.f11530d);
            this.f11529c.U(0);
            int iL = this.f11529c.L();
            this.f11528b.U(0);
            this.f11503a.e(this.f11528b, 4);
            this.f11503a.e(vVar, iL);
            i7 = i7 + 4 + iL;
        }
        this.f11503a.b(jR, i5, i7, 0, null);
        this.f11532f = true;
        return true;
    }
}
