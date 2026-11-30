package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕψϕψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0476 extends AbstractC0356 {

    /* JADX INFO: renamed from: С0421ССС04210421, reason: contains not printable characters */
    public static final byte f2237042104210421 = 2;

    /* JADX INFO: renamed from: СС0421СС04210421, reason: contains not printable characters */
    private byte[] f2238042104210421 = C0408.m1498040F(2, (byte) 2);

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: И0418041804180418И0418 */
    public byte mo130404180418041804180418() {
        return (byte) 1;
    }

    /* JADX INFO: renamed from: И0418И04180418И0418, reason: contains not printable characters */
    public void m18450418041804180418(byte[] bArr, short s, short s2) {
        short sM1355040F040F040F = C0372.m1355040F040F040F(this.f2238042104210421, (short) 0);
        for (short s3 = s; s3 < ((short) (s + s2)); s3 = (short) (s3 + 1)) {
            short s4 = (short) (bArr[s3] << 8);
            for (short s5 = 0; s5 < 8; s5 = (short) (s5 + 1)) {
                short s6 = (short) ((sM1355040F040F040F ^ s4) & 32768);
                sM1355040F040F040F = (short) (sM1355040F040F040F << 1);
                if (s6 != 0) {
                    sM1355040F040F040F = (short) (sM1355040F040F040F ^ 4129);
                }
                s4 = (short) (s4 << 1);
            }
        }
        C0372.m1353040F040F040F040F(this.f2238042104210421, (short) 0, sM1355040F040F040F);
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: И0418ИИИ04180418 */
    public void mo1305041804180418(byte[] bArr, short s, short s2) {
        m18450418041804180418(bArr, s, s2);
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: ИИ041804180418И0418 */
    public short mo13060418041804180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) {
        mo1305041804180418(bArr, s, s2);
        C0372.m1353040F040F040F040F(this.f2238042104210421, (short) 0, (short) (~C0372.m1355040F040F040F(this.f2238042104210421, (short) 0)));
        C0372.m1356040F040F040F(this.f2238042104210421, (short) 0, bArr2, s3, (short) 2);
        C0372.m1358040F040F(this.f2238042104210421, (short) 0, (short) 2, (byte) 0);
        return (short) 2;
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: ИИИИИ04180418 */
    public void mo130704180418(byte[] bArr, short s, short s2) throws C0417 {
        if (s2 != 2) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        C0372.m1352040F040F040F040F(bArr, s, this.f2238042104210421, (short) 0, s2);
    }
}
