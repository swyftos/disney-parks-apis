package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψϕϕϕψϕψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0485 implements InterfaceC0464 {

    /* JADX INFO: renamed from: Ѳ0472ѲѲѲѲ0472, reason: contains not printable characters */
    private byte f226904720472;

    /* JADX INFO: renamed from: ѲѲѲѲѲѲ0472, reason: contains not printable characters */
    private byte[] f22700472;

    public C0485(byte[] bArr) {
        this.f226904720472 = (byte) 0;
        if (bArr.length == 5) {
            this.f22700472 = Arrays.copyOf(bArr, bArr.length - 1);
            this.f226904720472 = bArr[bArr.length - 1];
        } else if (bArr.length <= 4 || bArr.length <= (bArr[4] & 255) + 5) {
            this.f22700472 = Arrays.copyOf(bArr, bArr.length);
        } else {
            this.f22700472 = Arrays.copyOf(bArr, bArr.length - 1);
            this.f226904720472 = bArr[bArr.length - 1];
        }
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐ04500450045004500450ѐ */
    public byte mo173104500450045004500450() {
        return this.f22700472[2];
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐ04500450ѐ04500450ѐ */
    public byte[] mo17320450045004500450() {
        byte[] bArr = this.f22700472;
        return Arrays.copyOfRange(bArr, 5, bArr.length);
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐ0450ѐ045004500450ѐ */
    public int mo17330450045004500450() {
        byte[] bArr = this.f22700472;
        if (bArr.length <= 4) {
            return 0;
        }
        return bArr[4] & 255;
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐѐ0450045004500450ѐ */
    public short mo17340450045004500450() {
        return this.f226904720472;
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐѐ0450ѐ04500450ѐ */
    public byte mo1735045004500450() {
        return this.f22700472[0];
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐѐѐ045004500450ѐ */
    public byte mo1736045004500450() {
        return this.f22700472[1];
    }

    @Override // p000.InterfaceC0464
    /* JADX INFO: renamed from: ѐѐѐѐѐѐ0450 */
    public byte mo17370450() {
        return this.f22700472[3];
    }
}
