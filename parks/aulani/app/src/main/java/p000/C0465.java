package p000;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψϕϕψϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0465 extends AbstractC0356 {

    /* JADX INFO: renamed from: С04210421СС04210421, reason: contains not printable characters */
    public static final byte f21560421042104210421 = 4;

    /* JADX INFO: renamed from: С0421С0421С04210421, reason: contains not printable characters */
    private final byte[] f21570421042104210421 = {4, -63, 29, -73};

    /* JADX INFO: renamed from: ССС0421С04210421, reason: contains not printable characters */
    private byte[] f2158042104210421 = C0408.m1498040F(4, (byte) 2);

    /* JADX INFO: renamed from: ИИ0418ИИ04180418, reason: contains not printable characters */
    private void m1738041804180418(byte[] bArr, short s, short s2) {
        short sM1355040F040F040F = C0372.m1355040F040F040F(this.f2158042104210421, (short) 0);
        short sM1355040F040F040F2 = C0372.m1355040F040F040F(this.f2158042104210421, (short) 2);
        short sM1355040F040F040F3 = C0372.m1355040F040F040F(this.f21570421042104210421, (short) 0);
        short sM1355040F040F040F4 = C0372.m1355040F040F040F(this.f21570421042104210421, (short) 2);
        for (short s3 = s; s3 < ((short) (s + s2)); s3 = (short) (s3 + 1)) {
            short s4 = (short) (bArr[s3] << 8);
            for (short s5 = 0; s5 < 8; s5 = (short) (s5 + 1)) {
                int i = (sM1355040F040F040F ^ s4) & 32768;
                sM1355040F040F040F = m17390418041804180418(sM1355040F040F040F);
                if (i != 0) {
                    boolean z = (sM1355040F040F040F2 & Short.MIN_VALUE) != 0;
                    short sM17390418041804180418 = m17390418041804180418(sM1355040F040F040F2);
                    if (z) {
                        sM1355040F040F040F = (short) (sM1355040F040F040F + 1);
                    }
                    sM1355040F040F040F = (short) (sM1355040F040F040F ^ sM1355040F040F040F3);
                    sM1355040F040F040F2 = (short) (sM17390418041804180418 ^ sM1355040F040F040F4);
                } else {
                    boolean z2 = (sM1355040F040F040F2 & Short.MIN_VALUE) != 0;
                    sM1355040F040F040F2 = m17390418041804180418(sM1355040F040F040F2);
                    if (z2) {
                        sM1355040F040F040F = (short) (sM1355040F040F040F + 1);
                    }
                }
                s4 = (short) (s4 << 1);
            }
        }
        C0372.m1353040F040F040F040F(this.f2158042104210421, (short) 2, sM1355040F040F040F2);
        C0372.m1353040F040F040F040F(this.f2158042104210421, (short) 0, sM1355040F040F040F);
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: И0418041804180418И0418 */
    public byte mo130404180418041804180418() {
        return (byte) 2;
    }

    /* JADX INFO: renamed from: И04180418ИИ04180418, reason: contains not printable characters */
    public short m17390418041804180418(short s) {
        return (short) (s << 1);
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: И0418ИИИ04180418 */
    public void mo1305041804180418(byte[] bArr, short s, short s2) {
        m1738041804180418(bArr, s, s2);
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: ИИ041804180418И0418 */
    public short mo13060418041804180418(byte[] bArr, short s, short s2, byte[] bArr2, short s3) {
        mo1305041804180418(bArr, s, s2);
        for (short s4 = 0; s4 < 4; s4 = (short) (s4 + 1)) {
            byte[] bArr3 = this.f2158042104210421;
            bArr3[s4] = (byte) (bArr3[s4] ^ 255);
        }
        C0372.m1356040F040F040F(this.f2158042104210421, (short) 0, bArr2, s3, (short) 4);
        C0372.m1358040F040F(this.f2158042104210421, (short) 0, (short) 4, (byte) 0);
        return (short) 4;
    }

    @Override // p000.AbstractC0356
    /* JADX INFO: renamed from: ИИИИИ04180418 */
    public void mo130704180418(byte[] bArr, short s, short s2) throws C0417 {
        if (s2 != 4) {
            C0417.m1513040F040F040F040F((short) 1);
        }
        C0372.m1352040F040F040F040F(bArr, s, this.f2158042104210421, (short) 0, s2);
    }
}
