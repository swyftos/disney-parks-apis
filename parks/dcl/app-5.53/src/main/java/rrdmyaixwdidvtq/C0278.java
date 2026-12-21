package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλλπππ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "", "publicKey", "Ljava/security/PublicKey;", "privateKey", "Ljava/security/PrivateKey;", "(Ljava/security/PublicKey;Ljava/security/PrivateKey;)V", "getPrivateKey", "()Ljava/security/PrivateKey;", "getPublicKey", "()Ljava/security/PublicKey;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class C0278 {

    /* JADX INFO: renamed from: Л041B041BЛ041BЛ041B, reason: contains not printable characters */
    public static int f1073041B041B041B041B = 0;

    /* JADX INFO: renamed from: ЛЛ041BЛ041BЛ041B, reason: contains not printable characters */
    public static int f1074041B041B041B = 82;

    /* JADX INFO: renamed from: ЛЛЛ041B041BЛ041B, reason: contains not printable characters */
    public static int f1075041B041B041B = 1;

    /* JADX INFO: renamed from: ЛЛЛЛЛ041B041B, reason: contains not printable characters */
    public static int f1076041B041B = 2;

    /* JADX INFO: renamed from: Ы042B042B042B042BЫЫ, reason: contains not printable characters */
    private final PrivateKey f1077042B042B042B042B;

    /* JADX INFO: renamed from: ЫЫ042B042B042BЫЫ, reason: contains not printable characters */
    private final PublicKey f1078042B042B042B;

    public C0278(PublicKey publicKey, PrivateKey privateKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        this.f1078042B042B042B = publicKey;
        this.f1077042B042B042B042B = privateKey;
    }

    /* JADX INFO: renamed from: Л041B041B041B041BЛ041B, reason: contains not printable characters */
    public static int m2931041B041B041B041B041B() {
        return 1;
    }

    /* JADX INFO: renamed from: Л041BЛ041B041BЛ041B, reason: contains not printable characters */
    public static int m2932041B041B041B041B() {
        return 2;
    }

    /* JADX INFO: renamed from: Л041BЛЛЛ041B041B, reason: contains not printable characters */
    public static int m2933041B041B041B() {
        return 0;
    }

    /* JADX INFO: renamed from: ЛЛ041B041B041BЛ041B, reason: contains not printable characters */
    public static int m2934041B041B041B041B() {
        return 52;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof C0278) {
            C0278 c0278 = (C0278) other;
            if (!Intrinsics.areEqual(this.f1078042B042B042B, c0278.f1078042B042B042B)) {
                return false;
            }
            PrivateKey privateKey = this.f1077042B042B042B042B;
            int i = f1074041B041B041B;
            if (((f1075041B041B041B + i) * i) % f1076041B041B != f1073041B041B041B041B) {
                f1074041B041B041B = m2934041B041B041B041B();
                f1073041B041B041B041B = 76;
            }
            return Intrinsics.areEqual(privateKey, c0278.f1077042B042B042B042B);
        }
        int iM2934041B041B041B041B = m2934041B041B041B041B();
        if ((iM2934041B041B041B041B * (f1075041B041B041B + iM2934041B041B041B041B)) % f1076041B041B != 0) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = m2934041B041B041B041B();
        }
        int i2 = f1074041B041B041B;
        if ((i2 * (f1075041B041B041B + i2)) % f1076041B041B != 0) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = m2934041B041B041B041B();
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f1078042B042B042B.hashCode();
        int i = f1074041B041B041B;
        if (((f1075041B041B041B + i) * i) % f1076041B041B != m2933041B041B041B()) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = m2934041B041B041B041B();
        }
        int i2 = f1074041B041B041B;
        if ((i2 * (f1075041B041B041B + i2)) % f1076041B041B != 0) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = 91;
        }
        int i3 = iHashCode * 31;
        int iHashCode2 = this.f1077042B042B042B042B.hashCode();
        int i4 = f1074041B041B041B;
        if (((f1075041B041B041B + i4) * i4) % f1076041B041B != f1073041B041B041B041B) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = 67;
        }
        return i3 + iHashCode2;
    }

    public String toString() {
        PublicKey publicKey = this.f1078042B042B042B;
        if (((f1074041B041B041B + m2931041B041B041B041B041B()) * f1074041B041B041B) % f1076041B041B != f1073041B041B041B041B) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = 58;
        }
        return "RsaKeyPair(publicKey=" + publicKey + ", privateKey=" + this.f1077042B042B042B042B + ")";
    }

    /* JADX INFO: renamed from: Ѥ0464ѤѤѤѤѤ, reason: contains not printable characters */
    public final PublicKey m29350464() {
        int i = f1074041B041B041B;
        if ((i * (f1075041B041B041B + i)) % f1076041B041B != 0) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = 26;
        }
        PublicKey publicKey = this.f1078042B042B042B;
        int i2 = f1074041B041B041B;
        int i3 = (f1075041B041B041B + i2) * i2;
        int iM2932041B041B041B041B = m2932041B041B041B041B();
        if (((m2934041B041B041B041B() + m2931041B041B041B041B041B()) * m2934041B041B041B041B()) % f1076041B041B != f1073041B041B041B041B) {
            f1074041B041B041B = 22;
            f1073041B041B041B041B = m2934041B041B041B041B();
        }
        if (i3 % iM2932041B041B041B041B != f1073041B041B041B041B) {
            f1074041B041B041B = m2934041B041B041B041B();
            f1073041B041B041B041B = m2934041B041B041B041B();
        }
        return publicKey;
    }

    /* JADX INFO: renamed from: ѫѫ046B046B046B046B046B, reason: contains not printable characters */
    public final PrivateKey m2936046B046B046B046B046B() {
        int iM2934041B041B041B041B = ((m2934041B041B041B041B() + f1075041B041B041B) * m2934041B041B041B041B()) % f1076041B041B;
        int iM2934041B041B041B041B2 = (m2934041B041B041B041B() + f1075041B041B041B) * m2934041B041B041B041B();
        int i = f1076041B041B;
        if (iM2934041B041B041B041B2 % i != f1073041B041B041B041B) {
            f1074041B041B041B = 88;
            f1073041B041B041B041B = 10;
            if ((88 * (f1075041B041B041B + 88)) % i != 0) {
                f1074041B041B041B = m2934041B041B041B041B();
                f1073041B041B041B041B = 85;
            }
        }
        if (iM2934041B041B041B041B != f1073041B041B041B041B) {
            f1074041B041B041B = 81;
            f1073041B041B041B041B = 99;
        }
        return this.f1077042B042B042B042B;
    }
}
