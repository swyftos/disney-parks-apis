package p000;

import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.prng.DigestRandomGenerator;
import org.bouncycastle.crypto.prng.RandomGenerator;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξξήήξξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0394 extends AbstractC0399 {

    /* JADX INFO: renamed from: ѣѣ0463ѣѣѣ0463, reason: contains not printable characters */
    public RandomGenerator f118304630463 = new DigestRandomGenerator(new SHA1Digest());

    @Override // p000.AbstractC0399
    /* JADX INFO: renamed from: ф0444ф0444044404440444 */
    public void mo132604440444044404440444(byte[] bArr, short s, short s2) {
        byte[] bArrM1498040F = C0408.m1498040F(s2, (byte) 1);
        C0372.m1352040F040F040F040F(bArr, s, bArrM1498040F, (short) 0, s2);
        this.f118304630463.addSeedMaterial(bArrM1498040F);
    }

    @Override // p000.AbstractC0399
    /* JADX INFO: renamed from: ффф0444044404440444 */
    public void mo13270444044404440444(byte[] bArr, short s, short s2) throws C0417 {
        this.f118304630463.nextBytes(bArr, s, s2);
    }
}
