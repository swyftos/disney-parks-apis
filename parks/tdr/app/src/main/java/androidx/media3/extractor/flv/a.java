package androidx.media3.extractor.flv;

import K0.r;
import N0.v;
import androidx.media3.common.ParserException;
import java.util.Collections;
import p023e1.C1146a;
import p023e1.O;

/* JADX INFO: compiled from: AudioTagPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f11504e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11507d;

    public a(O o5) {
        super(o5);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f11505b) {
            vVar.V(1);
        } else {
            int iH = vVar.H();
            int i5 = (iH >> 4) & 15;
            this.f11507d = i5;
            if (i5 == 2) {
                this.f11503a.a(new r.b().o0("audio/mpeg").N(1).p0(f11504e[(iH >> 2) & 3]).K());
                this.f11506c = true;
            } else if (i5 == 7 || i5 == 8) {
                this.f11503a.a(new r.b().o0(i5 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").N(1).p0(8000).K());
                this.f11506c = true;
            } else if (i5 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f11507d);
            }
            this.f11505b = true;
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(v vVar, long j5) throws ParserException {
        if (this.f11507d == 2) {
            int iA = vVar.a();
            this.f11503a.e(vVar, iA);
            this.f11503a.b(j5, 1, iA, 0, null);
            return true;
        }
        int iH = vVar.H();
        if (iH != 0 || this.f11506c) {
            if (this.f11507d == 10 && iH != 1) {
                return false;
            }
            int iA2 = vVar.a();
            this.f11503a.e(vVar, iA2);
            this.f11503a.b(j5, 1, iA2, 0, null);
            return true;
        }
        int iA3 = vVar.a();
        byte[] bArr = new byte[iA3];
        vVar.l(bArr, 0, iA3);
        C1146a.b bVarE = C1146a.e(bArr);
        this.f11503a.a(new r.b().o0("audio/mp4a-latm").O(bVarE.f17047c).N(bVarE.f17046b).p0(bVarE.f17045a).b0(Collections.singletonList(bArr)).K());
        this.f11506c = true;
        return false;
    }
}
