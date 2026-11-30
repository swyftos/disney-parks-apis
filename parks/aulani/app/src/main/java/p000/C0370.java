package p000;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ξήήξξξξ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0370 extends AbstractC0405 {

    /* JADX INFO: renamed from: ѣ0463ѣѣ04630463ѣ, reason: contains not printable characters */
    private byte f1122046304630463;

    /* JADX INFO: renamed from: ѣѣѣѣ04630463ѣ, reason: contains not printable characters */
    private Digest f112304630463;

    public C0370(byte b) {
        SHA256Digest sHA1Digest;
        this.f1122046304630463 = b;
        if (b == 1) {
            sHA1Digest = new SHA1Digest();
        } else if (b == 2) {
            sHA1Digest = new MD5Digest();
        } else if (b == 3) {
            sHA1Digest = new RIPEMD160Digest();
        } else {
            if (b != 4) {
                C0417.m1513040F040F040F040F((short) 3);
                return;
            }
            sHA1Digest = new SHA256Digest();
        }
        this.f112304630463 = sHA1Digest;
    }

    @Override // p000.AbstractC0405
    /* JADX INFO: renamed from: ф04440444ф0444ф0444, reason: contains not printable characters */
    public void mo13440444044404440444() {
        this.f112304630463.reset();
    }

    @Override // p000.AbstractC0405
    /* JADX INFO: renamed from: ф0444фф0444ф0444, reason: contains not printable characters */
    public byte mo1345044404440444() {
        return this.f1122046304630463;
    }

    @Override // p000.AbstractC0405
    /* JADX INFO: renamed from: фф0444ф0444ф0444, reason: contains not printable characters */
    public byte mo1346044404440444() {
        return (byte) this.f112304630463.getDigestSize();
    }

    @Override // p000.AbstractC0405
    /* JADX INFO: renamed from: ффф04440444ф0444, reason: contains not printable characters */
    public void mo1347044404440444(byte[] bArr, short s, short s2) {
        this.f112304630463.update(bArr, s, s2);
    }

    @Override // p000.AbstractC0405
    /* JADX INFO: renamed from: фффф0444ф0444, reason: contains not printable characters */
    public short mo134804440444(byte[] bArr, short s, short s2, byte[] bArr2, short s3) {
        this.f112304630463.update(bArr, s, s2);
        return (short) this.f112304630463.doFinal(bArr2, s3);
    }
}
