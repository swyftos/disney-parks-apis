package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/inmobile/sse/models/ServerKeys;", "", "encryptionPubKey", "", "encryptionPubKeyType", "signature", "signatureType", "signingPubKey", "signingPubKeyType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEncryptionPubKey", "()Ljava/lang/String;", "getEncryptionPubKeyType", "getSignature", "getSignatureType", "getSigningPubKey", "getSigningPubKeyType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ServerKeys {

    /* JADX INFO: renamed from: р044004400440р04400440, reason: contains not printable characters */
    public static int f82904400440044004400440 = 38;

    /* JADX INFO: renamed from: р0440р0440044004400440, reason: contains not printable characters */
    public static int f83004400440044004400440 = 0;

    /* JADX INFO: renamed from: р0440рр044004400440, reason: contains not printable characters */
    public static int f8310440044004400440 = 1;

    /* JADX INFO: renamed from: ррр0440044004400440, reason: contains not printable characters */
    public static int f8320440044004400440 = 2;

    @SerializedName("encryptionPubKey")
    @NotNull
    private final String encryptionPubKey;

    @SerializedName("encryptionPubKeyType")
    @NotNull
    private final String encryptionPubKeyType;

    @SerializedName("signature")
    @NotNull
    private final String signature;

    @SerializedName("signatureType")
    @NotNull
    private final String signatureType;

    @SerializedName("signingPubKey")
    @NotNull
    private final String signingPubKey;

    @SerializedName("signingPubKeyType")
    @NotNull
    private final String signingPubKeyType;

    public ServerKeys(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "encryptionPubKey");
        Intrinsics.checkNotNullParameter(str2, "encryptionPubKeyType");
        Intrinsics.checkNotNullParameter(str3, "signature");
        Intrinsics.checkNotNullParameter(str4, "signatureType");
        Intrinsics.checkNotNullParameter(str5, "signingPubKey");
        Intrinsics.checkNotNullParameter(str6, "signingPubKeyType");
        this.encryptionPubKey = str;
        this.encryptionPubKeyType = str2;
        this.signature = str3;
        this.signatureType = str4;
        this.signingPubKey = str5;
        this.signingPubKeyType = str6;
    }

    public static /* synthetic */ ServerKeys copy$default(ServerKeys serverKeys, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serverKeys.encryptionPubKey;
        }
        if ((i & 2) != 0) {
            str2 = serverKeys.encryptionPubKeyType;
        }
        if ((i & 4) != 0) {
            str3 = serverKeys.signature;
            int i2 = f82904400440044004400440;
            if (((f8310440044004400440 + i2) * i2) % f8320440044004400440 != f83004400440044004400440) {
                f82904400440044004400440 = m123104400440044004400440();
                f83004400440044004400440 = 57;
            }
        }
        if ((i & 8) != 0) {
            str4 = serverKeys.signatureType;
        }
        if ((i & 16) != 0) {
            str5 = serverKeys.signingPubKey;
        }
        if ((i & 32) != 0) {
            str6 = serverKeys.signingPubKeyType;
        }
        String str7 = str6;
        if (((f82904400440044004400440 + m123204400440044004400440()) * f82904400440044004400440) % f8320440044004400440 != m1234044004400440()) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = 50;
        }
        String str8 = str5;
        String str9 = str3;
        return serverKeys.copy(str, str2, str9, str4, str8, str7);
    }

    /* JADX INFO: renamed from: р04400440р044004400440, reason: contains not printable characters */
    public static int m123104400440044004400440() {
        return 96;
    }

    /* JADX INFO: renamed from: рр04400440044004400440, reason: contains not printable characters */
    public static int m123204400440044004400440() {
        return 1;
    }

    /* JADX INFO: renamed from: рр0440р044004400440, reason: contains not printable characters */
    public static int m12330440044004400440() {
        return 2;
    }

    /* JADX INFO: renamed from: рррр044004400440, reason: contains not printable characters */
    public static int m1234044004400440() {
        return 0;
    }

    @NotNull
    public final String component1() {
        String str = this.encryptionPubKey;
        int i = f82904400440044004400440;
        int i2 = f8310440044004400440;
        int i3 = i * (i + i2);
        int i4 = f8320440044004400440;
        if (i3 % i4 != 0) {
            f82904400440044004400440 = 11;
            f83004400440044004400440 = 94;
            if ((11 * (i2 + 11)) % i4 != 0) {
                f82904400440044004400440 = m123104400440044004400440();
                f83004400440044004400440 = 80;
            }
        }
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncryptionPubKeyType() {
        return this.encryptionPubKeyType;
    }

    @NotNull
    public final String component3() {
        int i = f82904400440044004400440;
        if (((f8310440044004400440 + i) * i) % f8320440044004400440 != f83004400440044004400440) {
            f82904400440044004400440 = 15;
            f83004400440044004400440 = m123104400440044004400440();
        }
        int i2 = f82904400440044004400440;
        if ((i2 * (f8310440044004400440 + i2)) % f8320440044004400440 != 0) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = 58;
        }
        return this.signature;
    }

    @NotNull
    public final String component4() {
        int i = f82904400440044004400440;
        int i2 = f8310440044004400440;
        int i3 = i * (i + i2);
        int i4 = f8320440044004400440;
        if (i3 % i4 != 0) {
            f82904400440044004400440 = 91;
            f83004400440044004400440 = 40;
        }
        String str = this.signatureType;
        int i5 = f82904400440044004400440;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = 2;
        }
        return str;
    }

    @NotNull
    public final String component5() {
        String str = this.signingPubKey;
        if (((m123104400440044004400440() + f8310440044004400440) * m123104400440044004400440()) % m12330440044004400440() != m1234044004400440()) {
            f82904400440044004400440 = 80;
            f83004400440044004400440 = m123104400440044004400440();
        }
        return str;
    }

    @NotNull
    public final String component6() {
        int i = f82904400440044004400440;
        if (((f8310440044004400440 + i) * i) % f8320440044004400440 != f83004400440044004400440) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = m123104400440044004400440();
            int i2 = f82904400440044004400440;
            if ((i2 * (f8310440044004400440 + i2)) % f8320440044004400440 != 0) {
                f82904400440044004400440 = m123104400440044004400440();
                f83004400440044004400440 = m123104400440044004400440();
            }
        }
        return this.signingPubKeyType;
    }

    @NotNull
    public final ServerKeys copy(@NotNull String encryptionPubKey, @NotNull String encryptionPubKeyType, @NotNull String signature, @NotNull String signatureType, @NotNull String signingPubKey, @NotNull String signingPubKeyType) {
        Intrinsics.checkNotNullParameter(encryptionPubKey, "encryptionPubKey");
        Intrinsics.checkNotNullParameter(encryptionPubKeyType, "encryptionPubKeyType");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(signatureType, "signatureType");
        Intrinsics.checkNotNullParameter(signingPubKey, "signingPubKey");
        Intrinsics.checkNotNullParameter(signingPubKeyType, "signingPubKeyType");
        return new ServerKeys(encryptionPubKey, encryptionPubKeyType, signature, signatureType, signingPubKey, signingPubKeyType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerKeys)) {
            return false;
        }
        ServerKeys serverKeys = (ServerKeys) other;
        if (!Intrinsics.areEqual(this.encryptionPubKey, serverKeys.encryptionPubKey) || !Intrinsics.areEqual(this.encryptionPubKeyType, serverKeys.encryptionPubKeyType)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.signature, serverKeys.signature)) {
            int i = f82904400440044004400440;
            if (((f8310440044004400440 + i) * i) % f8320440044004400440 != f83004400440044004400440) {
                f82904400440044004400440 = 95;
                f83004400440044004400440 = m123104400440044004400440();
            }
            return false;
        }
        String str = this.signatureType;
        int i2 = f82904400440044004400440;
        if ((i2 * (f8310440044004400440 + i2)) % f8320440044004400440 != 0) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = m123104400440044004400440();
        }
        return Intrinsics.areEqual(str, serverKeys.signatureType) && Intrinsics.areEqual(this.signingPubKey, serverKeys.signingPubKey) && Intrinsics.areEqual(this.signingPubKeyType, serverKeys.signingPubKeyType);
    }

    @NotNull
    public final String getEncryptionPubKey() {
        String str = this.encryptionPubKey;
        int i = f82904400440044004400440;
        if (((f8310440044004400440 + i) * i) % m12330440044004400440() != m1234044004400440()) {
            f82904400440044004400440 = m123104400440044004400440();
            f8310440044004400440 = 7;
        }
        return str;
    }

    @NotNull
    public final String getEncryptionPubKeyType() {
        int i = f82904400440044004400440;
        if ((i * (f8310440044004400440 + i)) % f8320440044004400440 != 0) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = 4;
        }
        String str = this.encryptionPubKeyType;
        int i2 = f82904400440044004400440;
        if (((f8310440044004400440 + i2) * i2) % f8320440044004400440 != f83004400440044004400440) {
            f82904400440044004400440 = 66;
            f83004400440044004400440 = 43;
        }
        return str;
    }

    @NotNull
    public final String getSignature() {
        int i = f82904400440044004400440;
        int i2 = f8310440044004400440;
        int i3 = i * (i + i2);
        int i4 = f8320440044004400440;
        if (i3 % i4 != 0) {
            f82904400440044004400440 = 29;
            f83004400440044004400440 = 49;
        }
        String str = this.signature;
        int i5 = f82904400440044004400440;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f82904400440044004400440 = 96;
            f83004400440044004400440 = m123104400440044004400440();
        }
        return str;
    }

    @NotNull
    public final String getSignatureType() {
        String str = this.signatureType;
        int i = f82904400440044004400440;
        if (((f8310440044004400440 + i) * i) % f8320440044004400440 != f83004400440044004400440) {
            f82904400440044004400440 = 71;
            f83004400440044004400440 = m123104400440044004400440();
        }
        return str;
    }

    @NotNull
    public final String getSigningPubKey() {
        if (((m123104400440044004400440() + f8310440044004400440) * m123104400440044004400440()) % f8320440044004400440 != f83004400440044004400440) {
            int iM123104400440044004400440 = m123104400440044004400440();
            f82904400440044004400440 = iM123104400440044004400440;
            if ((iM123104400440044004400440 * (f8310440044004400440 + iM123104400440044004400440)) % f8320440044004400440 != 0) {
                f82904400440044004400440 = 39;
                f83004400440044004400440 = m123104400440044004400440();
            }
            f83004400440044004400440 = 87;
        }
        return this.signingPubKey;
    }

    @NotNull
    public final String getSigningPubKeyType() {
        String str = this.signingPubKeyType;
        int i = f82904400440044004400440;
        int i2 = f8310440044004400440;
        int i3 = f8320440044004400440;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f83004400440044004400440;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f82904400440044004400440 = 11;
                f83004400440044004400440 = 19;
            }
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = 94;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = (((((this.encryptionPubKey.hashCode() * 31) + this.encryptionPubKeyType.hashCode()) * 31) + this.signature.hashCode()) * 31) + this.signatureType.hashCode();
        int i = f82904400440044004400440;
        if (((f8310440044004400440 + i) * i) % f8320440044004400440 != f83004400440044004400440) {
            int iM123104400440044004400440 = m123104400440044004400440();
            if ((iM123104400440044004400440 * (f8310440044004400440 + iM123104400440044004400440)) % f8320440044004400440 != 0) {
                f82904400440044004400440 = 1;
                f83004400440044004400440 = m123104400440044004400440();
            }
            f82904400440044004400440 = 57;
            f83004400440044004400440 = 79;
        }
        return (((iHashCode * 31) + this.signingPubKey.hashCode()) * 31) + this.signingPubKeyType.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.encryptionPubKey;
        String str2 = this.encryptionPubKeyType;
        String str3 = this.signature;
        int i = f82904400440044004400440;
        if ((i * (f8310440044004400440 + i)) % f8320440044004400440 != 0) {
            f82904400440044004400440 = m123104400440044004400440();
            f83004400440044004400440 = 83;
        }
        int i2 = f82904400440044004400440;
        if ((i2 * (f8310440044004400440 + i2)) % f8320440044004400440 != 0) {
            f82904400440044004400440 = 55;
            f83004400440044004400440 = m123104400440044004400440();
        }
        return "ServerKeys(encryptionPubKey=" + str + ", encryptionPubKeyType=" + str2 + ", signature=" + str3 + ", signatureType=" + this.signatureType + ", signingPubKey=" + this.signingPubKey + ", signingPubKeyType=" + this.signingPubKeyType + ")";
    }
}
