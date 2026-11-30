package rrdmyaixwdidvtq;

import java.util.Arrays;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλπλπππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "", "iv", "", "aesKey", "Ljavax/crypto/SecretKey;", "encryptedData", "([BLjavax/crypto/SecretKey;[B)V", "getAesKey", "()Ljavax/crypto/SecretKey;", "getEncryptedData", "()[B", "getIv", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class C0533 {

    /* JADX INFO: renamed from: Л041B041BЛЛЛ041B, reason: contains not printable characters */
    public static int f3836041B041B041B = 1;

    /* JADX INFO: renamed from: ЛЛ041BЛЛЛ041B, reason: contains not printable characters */
    public static int f3837041B041B = 83;

    /* JADX INFO: renamed from: ЛЛЛ041BЛЛ041B, reason: contains not printable characters */
    public static int f3838041B041B = 2;

    /* JADX INFO: renamed from: ЛЛЛЛ041BЛ041B, reason: contains not printable characters */
    public static int f3839041B041B;

    /* JADX INFO: renamed from: Ы042B042BЫ042BЫЫ, reason: contains not printable characters */
    private final byte[] f3840042B042B042B;

    /* JADX INFO: renamed from: Ы042BЫ042B042BЫЫ, reason: contains not printable characters */
    private final byte[] f3841042B042B042B;

    /* JADX INFO: renamed from: ЫЫЫ042B042BЫЫ, reason: contains not printable characters */
    private final SecretKey f3842042B042B;

    public C0533(byte[] iv, SecretKey aesKey, byte[] encryptedData) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(aesKey, "aesKey");
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        this.f3840042B042B042B = iv;
        this.f3842042B042B = aesKey;
        this.f3841042B042B042B = encryptedData;
    }

    /* JADX INFO: renamed from: Л041B041B041BЛЛ041B, reason: contains not printable characters */
    public static int m10374041B041B041B041B() {
        return 2;
    }

    /* JADX INFO: renamed from: Л041BЛ041BЛЛ041B, reason: contains not printable characters */
    public static int m10375041B041B041B() {
        return 41;
    }

    /* JADX INFO: renamed from: ЛЛ041B041BЛЛ041B, reason: contains not printable characters */
    public static int m10376041B041B041B() {
        return 1;
    }

    public boolean equals(Object other) {
        int i = f3837041B041B;
        if ((i * (f3836041B041B041B + i)) % f3838041B041B != 0) {
            f3837041B041B = 92;
            f3839041B041B = m10375041B041B041B();
            int i2 = f3837041B041B;
            if ((i2 * (f3836041B041B041B + i2)) % f3838041B041B != 0) {
                f3837041B041B = 47;
                f3839041B041B = m10375041B041B041B();
            }
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0533)) {
            return false;
        }
        C0533 c0533 = (C0533) other;
        boolean zAreEqual = Intrinsics.areEqual(this.f3840042B042B042B, c0533.f3840042B042B042B);
        int i3 = f3837041B041B;
        if (((f3836041B041B041B + i3) * i3) % f3838041B041B != f3839041B041B) {
            f3837041B041B = m10375041B041B041B();
            f3839041B041B = 93;
        }
        return zAreEqual && Intrinsics.areEqual(this.f3842042B042B, c0533.f3842042B042B) && Intrinsics.areEqual(this.f3841042B042B042B, c0533.f3841042B042B042B);
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f3840042B042B042B);
        int iM10375041B041B041B = m10375041B041B041B();
        if ((iM10375041B041B041B * (f3836041B041B041B + iM10375041B041B041B)) % f3838041B041B != 0) {
            f3837041B041B = 99;
            f3839041B041B = m10375041B041B041B();
        }
        int i = iHashCode * 31;
        int i2 = f3837041B041B;
        if ((i2 * (f3836041B041B041B + i2)) % f3838041B041B != 0) {
            f3837041B041B = 15;
            f3839041B041B = 96;
        }
        int iHashCode2 = ((i + this.f3842042B042B.hashCode()) * 31) + Arrays.hashCode(this.f3841042B042B042B);
        int i3 = f3837041B041B;
        if ((i3 * (f3836041B041B041B + i3)) % m10374041B041B041B041B() != 0) {
            f3837041B041B = m10375041B041B041B();
            f3839041B041B = m10375041B041B041B();
        }
        return iHashCode2;
    }

    public String toString() {
        String string = Arrays.toString(this.f3840042B042B042B);
        int iM10375041B041B041B = m10375041B041B041B();
        if ((iM10375041B041B041B * (m10376041B041B041B() + iM10375041B041B041B)) % f3838041B041B != 0) {
            f3837041B041B = m10375041B041B041B();
            f3839041B041B = 47;
        }
        int i = f3837041B041B;
        if (((f3836041B041B041B + i) * i) % f3838041B041B != f3839041B041B) {
            int iM10375041B041B041B2 = m10375041B041B041B();
            f3837041B041B = iM10375041B041B041B2;
            f3839041B041B = 49;
            if ((iM10375041B041B041B2 * (f3836041B041B041B + iM10375041B041B041B2)) % f3838041B041B != 0) {
                f3837041B041B = m10375041B041B041B();
                f3839041B041B = m10375041B041B041B();
            }
        }
        return "AesEncryptionResult(iv=" + string + ", aesKey=" + this.f3842042B042B + ", encryptedData=" + Arrays.toString(this.f3841042B042B042B) + ")";
    }

    /* JADX INFO: renamed from: ѫ046B046B046Bѫѫ046B, reason: contains not printable characters */
    public final SecretKey m10377046B046B046B046B() {
        SecretKey secretKey = this.f3842042B042B;
        int i = f3837041B041B;
        if ((i * (f3836041B041B041B + i)) % f3838041B041B != 0) {
            f3837041B041B = m10375041B041B041B();
            f3839041B041B = 64;
        }
        return secretKey;
    }

    /* JADX INFO: renamed from: ѫ046Bѫѫ046Bѫ046B, reason: contains not printable characters */
    public final byte[] m10378046B046B046B() {
        int i = f3837041B041B;
        if (((m10376041B041B041B() + i) * i) % m10374041B041B041B041B() != 0) {
            f3837041B041B = m10375041B041B041B();
            f3836041B041B041B = m10375041B041B041B();
        }
        int i2 = f3837041B041B;
        int i3 = i2 * (f3836041B041B041B + i2);
        int i4 = f3838041B041B;
        if (i3 % i4 != 0) {
            f3837041B041B = 42;
            f3836041B041B041B = 5;
        }
        if ((i * (f3836041B041B041B + i)) % i4 != 0) {
            f3837041B041B = m10375041B041B041B();
            f3836041B041B041B = m10375041B041B041B();
        }
        return this.f3840042B042B042B;
    }

    /* JADX INFO: renamed from: ѫѫѫѫ046Bѫ046B, reason: contains not printable characters */
    public final byte[] m10379046B046B() {
        byte[] bArr = this.f3841042B042B042B;
        int i = f3837041B041B;
        if (((f3836041B041B041B + i) * i) % f3838041B041B != f3839041B041B) {
            int iM10375041B041B041B = m10375041B041B041B();
            f3837041B041B = iM10375041B041B041B;
            f3839041B041B = 87;
            if (((f3836041B041B041B + iM10375041B041B041B) * iM10375041B041B041B) % f3838041B041B != 87) {
                f3837041B041B = m10375041B041B041B();
                f3839041B041B = m10375041B041B041B();
            }
        }
        int i2 = f3837041B041B;
        if ((i2 * (f3836041B041B041B + i2)) % m10374041B041B041B041B() != 0) {
            f3837041B041B = 21;
            f3839041B041B = 0;
        }
        return bArr;
    }
}
