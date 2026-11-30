package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αδαδαδα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0210 {

    /* JADX INFO: renamed from: с0441044104410441с0441, reason: contains not printable characters */
    public static final byte f73604410441044104410441 = 7;

    /* JADX INFO: renamed from: с04410441с0441с0441, reason: contains not printable characters */
    public static final byte f7370441044104410441 = 3;

    /* JADX INFO: renamed from: с0441с04410441с0441, reason: contains not printable characters */
    public static final byte f7380441044104410441 = 5;

    /* JADX INFO: renamed from: с0441сс0441с0441, reason: contains not printable characters */
    public static final byte f739044104410441 = 1;

    /* JADX INFO: renamed from: сс044104410441с0441, reason: contains not printable characters */
    public static final byte f7400441044104410441 = 6;

    /* JADX INFO: renamed from: сс0441с0441с0441, reason: contains not printable characters */
    public static final byte f741044104410441 = 2;

    /* JADX INFO: renamed from: ссс04410441с0441, reason: contains not printable characters */
    public static final byte f742044104410441 = 4;

    /* JADX INFO: renamed from: ссссс04410441, reason: contains not printable characters */
    public static final byte f74304410441 = -1;

    /* JADX INFO: renamed from: с0441ссс04410441, reason: contains not printable characters */
    private final byte f744044104410441;

    /* JADX INFO: renamed from: сс0441сс04410441, reason: contains not printable characters */
    private byte[] f745044104410441;

    public C0210(byte b) {
        this.f744044104410441 = b;
        this.f745044104410441 = null;
    }

    public C0210(byte b, byte[] bArr) {
        this.f744044104410441 = b;
        this.f745044104410441 = bArr;
    }

    public C0210(byte[] bArr) {
        this.f744044104410441 = m10250453045304530453(bArr);
        this.f745044104410441 = m1026045304530453(bArr);
    }

    /* JADX INFO: renamed from: ѓ045304530453ѓ0453ѓ, reason: contains not printable characters */
    private byte m10250453045304530453(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return (byte) -1;
        }
        return bArr[0];
    }

    /* JADX INFO: renamed from: ѓѓ04530453ѓ0453ѓ, reason: contains not printable characters */
    private byte[] m1026045304530453(byte[] bArr) {
        int i = 0;
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 1) {
            return bArr2;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length - 1];
        int i2 = 1;
        while (i2 < length) {
            bArr3[i] = bArr[i2];
            i2++;
            i++;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: ѓѓ0453ѓѓ0453ѓ, reason: contains not printable characters */
    public static C0210 m102704530453(int i) {
        return i == 36864 ? new C0210((byte) 1) : new C0210((byte) 2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0210.class != obj.getClass()) {
            return false;
        }
        C0210 c0210 = (C0210) obj;
        if (this.f744044104410441 != c0210.f744044104410441) {
            return false;
        }
        return Arrays.equals(this.f745044104410441, c0210.f745044104410441);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f745044104410441) + (this.f744044104410441 * 31);
    }

    /* JADX INFO: renamed from: ѓ04530453ѓѓ0453ѓ, reason: contains not printable characters */
    public byte[] m1028045304530453() {
        return this.f745044104410441;
    }

    /* JADX INFO: renamed from: ѓ0453ѓ0453ѓ0453ѓ, reason: contains not printable characters */
    public boolean m1029045304530453() {
        byte b = this.f744044104410441;
        return b <= 6 && b >= 4;
    }

    /* JADX INFO: renamed from: ѓѓѓ0453ѓ0453ѓ, reason: contains not printable characters */
    public byte m103004530453() {
        return this.f744044104410441;
    }

    /* JADX INFO: renamed from: ѓѓѓѓ04530453ѓ, reason: contains not printable characters */
    public void m103104530453(byte[] bArr) {
        this.f745044104410441 = bArr;
    }
}
