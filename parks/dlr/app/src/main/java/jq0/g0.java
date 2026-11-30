package jq0;

import java.util.Arrays;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001e\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "", "", "iv", "Ljavax/crypto/SecretKey;", "aesKey", "encryptedData", "<init>", "([BLjavax/crypto/SecretKey;[B)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "()[B", "component2", "()Ljavax/crypto/SecretKey;", "component3", "copy", "([BLjavax/crypto/SecretKey;[B)Lcom/inmobile/sse/core/crypto/AesEncryptionResult;", "Ljavax/crypto/SecretKey;", "getAesKey", "[B", "getEncryptedData", "getIv", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class g0 {
    public static int d = 83;
    public static int e = 1;
    public static int f = 2;
    public static int g;

    @NotNull
    private final byte[] a;

    @NotNull
    private final SecretKey b;

    @NotNull
    private final byte[] c;

    public g0(@NotNull byte[] bArr, @NotNull SecretKey secretKey, @NotNull byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "iv");
        Intrinsics.checkNotNullParameter(secretKey, "aesKey");
        Intrinsics.checkNotNullParameter(bArr2, "encryptedData");
        this.a = bArr;
        this.b = secretKey;
        this.c = bArr2;
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 41;
    }

    public static int c() {
        return 1;
    }

    @NotNull
    public final SecretKey d() {
        SecretKey secretKey = this.b;
        int i = d;
        if ((i * (e + i)) % f != 0) {
            d = b();
            g = 64;
        }
        return secretKey;
    }

    @NotNull
    public final byte[] e() {
        int i = d;
        if (((c() + i) * i) % a() != 0) {
            d = b();
            e = b();
        }
        int i2 = d;
        int i3 = i2 * (e + i2);
        int i4 = f;
        if (i3 % i4 != 0) {
            d = 42;
            e = 5;
        }
        if ((i * (e + i)) % i4 != 0) {
            d = b();
            e = b();
        }
        return this.a;
    }

    public boolean equals(@Nullable Object other) {
        int i = d;
        if ((i * (e + i)) % f != 0) {
            d = 92;
            g = b();
            int i2 = d;
            if ((i2 * (e + i2)) % f != 0) {
                d = 47;
                g = b();
            }
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) other;
        boolean zAreEqual = Intrinsics.areEqual(this.a, g0Var.a);
        int i3 = d;
        if (((e + i3) * i3) % f != g) {
            d = b();
            g = 93;
        }
        return zAreEqual && Intrinsics.areEqual(this.b, g0Var.b) && Intrinsics.areEqual(this.c, g0Var.c);
    }

    @NotNull
    public final byte[] f() {
        byte[] bArr = this.c;
        int i = d;
        if (((e + i) * i) % f != g) {
            int iB = b();
            d = iB;
            g = 87;
            if (((e + iB) * iB) % f != 87) {
                d = b();
                g = b();
            }
        }
        int i2 = d;
        if ((i2 * (e + i2)) % a() != 0) {
            d = 21;
            g = 0;
        }
        return bArr;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.a);
        int iB = b();
        if ((iB * (e + iB)) % f != 0) {
            d = 99;
            g = b();
        }
        int i = iHashCode * 31;
        int i2 = d;
        if ((i2 * (e + i2)) % f != 0) {
            d = 15;
            g = 96;
        }
        int iHashCode2 = ((i + this.b.hashCode()) * 31) + Arrays.hashCode(this.c);
        int i3 = d;
        if ((i3 * (e + i3)) % a() != 0) {
            d = b();
            g = b();
        }
        return iHashCode2;
    }

    @NotNull
    public String toString() {
        String string = Arrays.toString(this.a);
        int iB = b();
        if ((iB * (c() + iB)) % f != 0) {
            d = b();
            g = 47;
        }
        int i = d;
        if (((e + i) * i) % f != g) {
            int iB2 = b();
            d = iB2;
            g = 49;
            if ((iB2 * (e + iB2)) % f != 0) {
                d = b();
                g = b();
            }
        }
        return "AesEncryptionResult(iv=" + string + ", aesKey=" + this.b + ", encryptedData=" + Arrays.toString(this.c) + ")";
    }
}
