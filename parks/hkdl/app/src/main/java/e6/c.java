package e6;

import android.media.MediaCodec;
import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f12191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f12192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f12194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f12195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f12199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f12200j;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f12201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f12202b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i6, int i7) {
            this.f12202b.set(i6, i7);
            this.f12201a.setPattern(this.f12202b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f12201a = cryptoInfo;
            this.f12202b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f12199i = cryptoInfo;
        this.f12200j = new b(cryptoInfo);
    }

    public MediaCodec.CryptoInfo a() {
        return this.f12199i;
    }

    public void b(int i6) {
        if (i6 == 0) {
            return;
        }
        if (this.f12194d == null) {
            int[] iArr = new int[1];
            this.f12194d = iArr;
            this.f12199i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f12194d;
        iArr2[0] = iArr2[0] + i6;
    }

    public void c(int i6, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i7, int i8, int i9) {
        this.f12196f = i6;
        this.f12194d = iArr;
        this.f12195e = iArr2;
        this.f12192b = bArr;
        this.f12191a = bArr2;
        this.f12193c = i7;
        this.f12197g = i8;
        this.f12198h = i9;
        MediaCodec.CryptoInfo cryptoInfo = this.f12199i;
        cryptoInfo.numSubSamples = i6;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i7;
        ((b) p.s(this.f12200j)).b(i8, i9);
    }
}
