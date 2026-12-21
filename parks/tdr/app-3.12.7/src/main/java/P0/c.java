package P0;

import M0.C1466a;
import M0.G;
import android.media.MediaCodec;

/* JADX INFO: compiled from: CryptoInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f9669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f9670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f9672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f9673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f9677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f9678j;

    /* JADX INFO: compiled from: CryptoInfo.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f9679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f9680b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f9680b.set(i10, i11);
            this.f9679a.setPattern(this.f9680b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f9679a = cryptoInfo;
            this.f9680b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f9677i = cryptoInfo;
        this.f9678j = G.f7399a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f9677i;
    }

    public void b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f9672d == null) {
            int[] iArr = new int[1];
            this.f9672d = iArr;
            this.f9677i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f9672d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f9674f = i10;
        this.f9672d = iArr;
        this.f9673e = iArr2;
        this.f9670b = bArr;
        this.f9669a = bArr2;
        this.f9671c = i11;
        this.f9675g = i12;
        this.f9676h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f9677i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (G.f7399a >= 24) {
            ((b) C1466a.e(this.f9678j)).b(i12, i13);
        }
    }
}
