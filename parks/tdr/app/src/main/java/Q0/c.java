package Q0;

import N0.C0574a;
import N0.G;
import android.media.MediaCodec;

/* JADX INFO: compiled from: CryptoInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f3731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f3733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f3738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f3739j;

    /* JADX INFO: compiled from: CryptoInfo.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f3740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f3741b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i5, int i6) {
            this.f3741b.set(i5, i6);
            this.f3740a.setPattern(this.f3741b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f3740a = cryptoInfo;
            this.f3741b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f3738i = cryptoInfo;
        this.f3739j = G.f3052a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f3738i;
    }

    public void b(int i5) {
        if (i5 == 0) {
            return;
        }
        if (this.f3733d == null) {
            int[] iArr = new int[1];
            this.f3733d = iArr;
            this.f3738i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f3733d;
        iArr2[0] = iArr2[0] + i5;
    }

    public void c(int i5, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i6, int i7, int i8) {
        this.f3735f = i5;
        this.f3733d = iArr;
        this.f3734e = iArr2;
        this.f3731b = bArr;
        this.f3730a = bArr2;
        this.f3732c = i6;
        this.f3736g = i7;
        this.f3737h = i8;
        MediaCodec.CryptoInfo cryptoInfo = this.f3738i;
        cryptoInfo.numSubSamples = i5;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i6;
        if (G.f3052a >= 24) {
            ((b) C0574a.e(this.f3739j)).b(i7, i8);
        }
    }
}
