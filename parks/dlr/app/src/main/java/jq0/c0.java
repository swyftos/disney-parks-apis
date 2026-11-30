package jq0;

import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "", "Ljava/security/PublicKey;", "publicKey", "Ljava/security/PrivateKey;", "privateKey", "<init>", "(Ljava/security/PublicKey;Ljava/security/PrivateKey;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "()Ljava/security/PublicKey;", "component2", "()Ljava/security/PrivateKey;", "copy", "(Ljava/security/PublicKey;Ljava/security/PrivateKey;)Lcom/inmobile/sse/core/crypto/RsaKeyPair;", "Ljava/security/PrivateKey;", "getPrivateKey", "Ljava/security/PublicKey;", "getPublicKey", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class c0 {
    public static int c = 82;
    public static int d = 0;
    public static int e = 1;
    public static int f = 2;

    @NotNull
    private final PublicKey a;

    @NotNull
    private final PrivateKey b;

    public c0(@NotNull PublicKey publicKey, @NotNull PrivateKey privateKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        this.a = publicKey;
        this.b = privateKey;
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 0;
    }

    public static int d() {
        return 52;
    }

    @NotNull
    public final PublicKey e() {
        int i = c;
        if ((i * (e + i)) % f != 0) {
            c = d();
            d = 26;
        }
        PublicKey publicKey = this.a;
        int i2 = c;
        int i3 = (e + i2) * i2;
        int iB = b();
        if (((d() + a()) * d()) % f != d) {
            c = 22;
            d = d();
        }
        if (i3 % iB != d) {
            c = d();
            d = d();
        }
        return publicKey;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof c0) {
            c0 c0Var = (c0) other;
            if (!Intrinsics.areEqual(this.a, c0Var.a)) {
                return false;
            }
            PrivateKey privateKey = this.b;
            int i = c;
            if (((e + i) * i) % f != d) {
                c = d();
                d = 76;
            }
            return Intrinsics.areEqual(privateKey, c0Var.b);
        }
        int iD = d();
        if ((iD * (e + iD)) % f != 0) {
            c = d();
            d = d();
        }
        int i2 = c;
        if ((i2 * (e + i2)) % f != 0) {
            c = d();
            d = d();
        }
        return false;
    }

    @NotNull
    public final PrivateKey f() {
        int iD = ((d() + e) * d()) % f;
        int iD2 = (d() + e) * d();
        int i = f;
        if (iD2 % i != d) {
            c = 88;
            d = 10;
            if ((88 * (e + 88)) % i != 0) {
                c = d();
                d = 85;
            }
        }
        if (iD != d) {
            c = 81;
            d = 99;
        }
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode();
        int i = c;
        if (((e + i) * i) % f != c()) {
            c = d();
            d = d();
        }
        int i2 = c;
        if ((i2 * (e + i2)) % f != 0) {
            c = d();
            d = 91;
        }
        int i3 = iHashCode * 31;
        int iHashCode2 = this.b.hashCode();
        int i4 = c;
        if (((e + i4) * i4) % f != d) {
            c = d();
            d = 67;
        }
        return i3 + iHashCode2;
    }

    @NotNull
    public String toString() {
        PublicKey publicKey = this.a;
        if (((c + a()) * c) % f != d) {
            c = d();
            d = 58;
        }
        return "RsaKeyPair(publicKey=" + publicKey + ", privateKey=" + this.b + ")";
    }
}
