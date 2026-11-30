package rrdmyaixwdidvtq;

import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπππ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "", "publicKey", "Ljava/security/PublicKey;", "privateKey", "Ljava/security/PrivateKey;", "(Ljava/security/PublicKey;Ljava/security/PrivateKey;)V", "getPrivateKey", "()Ljava/security/PrivateKey;", "getPublicKey", "()Ljava/security/PublicKey;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class C0511 {

    /* JADX INFO: renamed from: Л041B041BЛ041BЛ041B, reason: contains not printable characters */
    public static int f3736041B041B041B041B = 0;

    /* JADX INFO: renamed from: ЛЛ041BЛ041BЛ041B, reason: contains not printable characters */
    public static int f3737041B041B041B = 82;

    /* JADX INFO: renamed from: ЛЛЛ041B041BЛ041B, reason: contains not printable characters */
    public static int f3738041B041B041B = 1;

    /* JADX INFO: renamed from: ЛЛЛЛЛ041B041B, reason: contains not printable characters */
    public static int f3739041B041B = 2;

    /* JADX INFO: renamed from: Ы042B042B042B042BЫЫ, reason: contains not printable characters */
    private final PrivateKey f3740042B042B042B042B;

    /* JADX INFO: renamed from: ЫЫ042B042B042BЫЫ, reason: contains not printable characters */
    private final PublicKey f3741042B042B042B;

    public C0511(PublicKey publicKey, PrivateKey privateKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        this.f3741042B042B042B = publicKey;
        this.f3740042B042B042B042B = privateKey;
    }

    /* JADX INFO: renamed from: Л041B041B041B041BЛ041B, reason: contains not printable characters */
    public static int m10261041B041B041B041B041B() {
        return 1;
    }

    /* JADX INFO: renamed from: Л041BЛ041B041BЛ041B, reason: contains not printable characters */
    public static int m10262041B041B041B041B() {
        return 2;
    }

    /* JADX INFO: renamed from: Л041BЛЛЛ041B041B, reason: contains not printable characters */
    public static int m10263041B041B041B() {
        return 0;
    }

    /* JADX INFO: renamed from: ЛЛ041B041B041BЛ041B, reason: contains not printable characters */
    public static int m10264041B041B041B041B() {
        return 52;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C0511) {
            C0511 c0511 = (C0511) other;
            if (!Intrinsics.areEqual(this.f3741042B042B042B, c0511.f3741042B042B042B)) {
                return false;
            }
            PrivateKey privateKey = this.f3740042B042B042B042B;
            int i = f3737041B041B041B;
            if (((f3738041B041B041B + i) * i) % f3739041B041B != f3736041B041B041B041B) {
                f3737041B041B041B = m10264041B041B041B041B();
                f3736041B041B041B041B = 76;
            }
            return Intrinsics.areEqual(privateKey, c0511.f3740042B042B042B042B);
        }
        int iM10264041B041B041B041B = m10264041B041B041B041B();
        if ((iM10264041B041B041B041B * (f3738041B041B041B + iM10264041B041B041B041B)) % f3739041B041B != 0) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = m10264041B041B041B041B();
        }
        int i2 = f3737041B041B041B;
        if ((i2 * (f3738041B041B041B + i2)) % f3739041B041B != 0) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = m10264041B041B041B041B();
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f3741042B042B042B.hashCode();
        int i = f3737041B041B041B;
        if (((f3738041B041B041B + i) * i) % f3739041B041B != m10263041B041B041B()) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = m10264041B041B041B041B();
        }
        int i2 = f3737041B041B041B;
        if ((i2 * (f3738041B041B041B + i2)) % f3739041B041B != 0) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = 91;
        }
        int i3 = iHashCode * 31;
        int iHashCode2 = this.f3740042B042B042B042B.hashCode();
        int i4 = f3737041B041B041B;
        if (((f3738041B041B041B + i4) * i4) % f3739041B041B != f3736041B041B041B041B) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = 67;
        }
        return i3 + iHashCode2;
    }

    public String toString() {
        PublicKey publicKey = this.f3741042B042B042B;
        if (((f3737041B041B041B + m10261041B041B041B041B041B()) * f3737041B041B041B) % f3739041B041B != f3736041B041B041B041B) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = 58;
        }
        return "RsaKeyPair(publicKey=" + publicKey + ", privateKey=" + this.f3740042B042B042B042B + ")";
    }

    /* JADX INFO: renamed from: Ѥ0464ѤѤѤѤѤ, reason: contains not printable characters */
    public final PublicKey m102650464() {
        int i = f3737041B041B041B;
        if ((i * (f3738041B041B041B + i)) % f3739041B041B != 0) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = 26;
        }
        PublicKey publicKey = this.f3741042B042B042B;
        int i2 = f3737041B041B041B;
        int i3 = (f3738041B041B041B + i2) * i2;
        int iM10262041B041B041B041B = m10262041B041B041B041B();
        if (((m10264041B041B041B041B() + m10261041B041B041B041B041B()) * m10264041B041B041B041B()) % f3739041B041B != f3736041B041B041B041B) {
            f3737041B041B041B = 22;
            f3736041B041B041B041B = m10264041B041B041B041B();
        }
        if (i3 % iM10262041B041B041B041B != f3736041B041B041B041B) {
            f3737041B041B041B = m10264041B041B041B041B();
            f3736041B041B041B041B = m10264041B041B041B041B();
        }
        return publicKey;
    }

    /* JADX INFO: renamed from: ѫѫ046B046B046B046B046B, reason: contains not printable characters */
    public final PrivateKey m10266046B046B046B046B046B() {
        int iM10264041B041B041B041B = ((m10264041B041B041B041B() + f3738041B041B041B) * m10264041B041B041B041B()) % f3739041B041B;
        int iM10264041B041B041B041B2 = (m10264041B041B041B041B() + f3738041B041B041B) * m10264041B041B041B041B();
        int i = f3739041B041B;
        if (iM10264041B041B041B041B2 % i != f3736041B041B041B041B) {
            f3737041B041B041B = 88;
            f3736041B041B041B041B = 10;
            if ((88 * (f3738041B041B041B + 88)) % i != 0) {
                f3737041B041B041B = m10264041B041B041B041B();
                f3736041B041B041B041B = 85;
            }
        }
        if (iM10264041B041B041B041B != f3736041B041B041B041B) {
            f3737041B041B041B = 81;
            f3736041B041B041B041B = 99;
        }
        return this.f3740042B042B042B042B;
    }
}
