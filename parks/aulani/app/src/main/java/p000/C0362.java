package p000;

import java.security.SecureRandom;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήήήξξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0362 extends AbstractC0399 {

    /* JADX INFO: renamed from: ѣ04630463ѣѣѣ0463, reason: contains not printable characters */
    private SecureRandom f1107046304630463 = new SecureRandom();

    @Override // p000.AbstractC0399
    /* JADX INFO: renamed from: ф0444ф0444044404440444, reason: contains not printable characters */
    public void mo132604440444044404440444(byte[] bArr, short s, short s2) {
        byte[] bArr2 = new byte[s2];
        int i = s2 + s;
        int i2 = 0;
        for (int i3 = s; i3 < i; i3++) {
            bArr2[i2] = bArr[i3];
            i2++;
        }
        this.f1107046304630463.setSeed(bArr2);
    }

    @Override // p000.AbstractC0399
    /* JADX INFO: renamed from: ффф0444044404440444, reason: contains not printable characters */
    public void mo13270444044404440444(byte[] bArr, short s, short s2) throws C0417 {
        byte[] bArr2 = new byte[s2];
        this.f1107046304630463.nextBytes(bArr2);
        int i = 0;
        int i2 = s;
        while (i < s2) {
            bArr[i2] = bArr2[i];
            i++;
            i2++;
        }
    }
}
