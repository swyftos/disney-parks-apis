package androidx.media3.extractor.flv;

import J0.r;
import M0.v;
import androidx.media3.common.ParserException;
import java.util.Collections;
import p042d1.C3266a;
import p042d1.O;

/* JADX INFO: compiled from: AudioTagPayloadReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends TagPayloadReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f20856e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20859d;

    public a(O o10) {
        super(o10);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(v vVar) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f20857b) {
            vVar.V(1);
        } else {
            int iH = vVar.H();
            int i10 = (iH >> 4) & 15;
            this.f20859d = i10;
            if (i10 == 2) {
                this.f20855a.f(new r.b().o0("audio/mpeg").N(1).p0(f20856e[(iH >> 2) & 3]).K());
                this.f20858c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f20855a.f(new r.b().o0(i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").N(1).p0(8000).K());
                this.f20858c = true;
            } else if (i10 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f20859d);
            }
            this.f20857b = true;
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(v vVar, long j10) throws ParserException {
        if (this.f20859d == 2) {
            int iA = vVar.a();
            this.f20855a.d(vVar, iA);
            this.f20855a.c(j10, 1, iA, 0, null);
            return true;
        }
        int iH = vVar.H();
        if (iH != 0 || this.f20858c) {
            if (this.f20859d == 10 && iH != 1) {
                return false;
            }
            int iA2 = vVar.a();
            this.f20855a.d(vVar, iA2);
            this.f20855a.c(j10, 1, iA2, 0, null);
            return true;
        }
        int iA3 = vVar.a();
        byte[] bArr = new byte[iA3];
        vVar.l(bArr, 0, iA3);
        C3266a.b bVarE = C3266a.e(bArr);
        this.f20855a.f(new r.b().o0("audio/mp4a-latm").O(bVarE.f32554c).N(bVarE.f32553b).p0(bVarE.f32552a).b0(Collections.singletonList(bArr)).K());
        this.f20858c = true;
        return false;
    }
}
