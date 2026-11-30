package com.inmobile.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/inmobile/sse/models/ServerKeys;", "", "encryptionPubKey", "", "encryptionPubKeyType", "signature", "signatureType", "signingPubKey", "signingPubKeyType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEncryptionPubKey", "()Ljava/lang/String;", "getEncryptionPubKeyType", "getSignature", "getSignatureType", "getSigningPubKey", "getSigningPubKeyType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ServerKeys {

    /* JADX INFO: renamed from: р044004400440р04400440, reason: contains not printable characters */
    public static int f86004400440044004400440 = 38;

    /* JADX INFO: renamed from: р0440р0440044004400440, reason: contains not printable characters */
    public static int f86104400440044004400440 = 0;

    /* JADX INFO: renamed from: р0440рр044004400440, reason: contains not printable characters */
    public static int f8620440044004400440 = 1;

    /* JADX INFO: renamed from: ррр0440044004400440, reason: contains not printable characters */
    public static int f8630440044004400440 = 2;

    @SerializedName("encryptionPubKey")
    private final String encryptionPubKey;

    @SerializedName("encryptionPubKeyType")
    private final String encryptionPubKeyType;

    @SerializedName("signature")
    private final String signature;

    @SerializedName("signatureType")
    private final String signatureType;

    @SerializedName("signingPubKey")
    private final String signingPubKey;

    @SerializedName("signingPubKeyType")
    private final String signingPubKeyType;

    public ServerKeys(String encryptionPubKey, String encryptionPubKeyType, String signature, String signatureType, String signingPubKey, String signingPubKeyType) {
        Intrinsics.checkNotNullParameter(encryptionPubKey, "encryptionPubKey");
        Intrinsics.checkNotNullParameter(encryptionPubKeyType, "encryptionPubKeyType");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(signatureType, "signatureType");
        Intrinsics.checkNotNullParameter(signingPubKey, "signingPubKey");
        Intrinsics.checkNotNullParameter(signingPubKeyType, "signingPubKeyType");
        this.encryptionPubKey = encryptionPubKey;
        this.encryptionPubKeyType = encryptionPubKeyType;
        this.signature = signature;
        this.signatureType = signatureType;
        this.signingPubKey = signingPubKey;
        this.signingPubKeyType = signingPubKeyType;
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
            int i2 = f86004400440044004400440;
            if (((f8620440044004400440 + i2) * i2) % f8630440044004400440 != f86104400440044004400440) {
                f86004400440044004400440 = m572804400440044004400440();
                f86104400440044004400440 = 57;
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
        if (((f86004400440044004400440 + m572904400440044004400440()) * f86004400440044004400440) % f8630440044004400440 != m5731044004400440()) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = 50;
        }
        String str8 = str5;
        String str9 = str3;
        return serverKeys.copy(str, str2, str9, str4, str8, str7);
    }

    /* JADX INFO: renamed from: р04400440р044004400440, reason: contains not printable characters */
    public static int m572804400440044004400440() {
        return 96;
    }

    /* JADX INFO: renamed from: рр04400440044004400440, reason: contains not printable characters */
    public static int m572904400440044004400440() {
        return 1;
    }

    /* JADX INFO: renamed from: рр0440р044004400440, reason: contains not printable characters */
    public static int m57300440044004400440() {
        return 2;
    }

    /* JADX INFO: renamed from: рррр044004400440, reason: contains not printable characters */
    public static int m5731044004400440() {
        return 0;
    }

    public final String component1() {
        String str = this.encryptionPubKey;
        int i = f86004400440044004400440;
        int i2 = f8620440044004400440;
        int i3 = i * (i + i2);
        int i4 = f8630440044004400440;
        if (i3 % i4 != 0) {
            f86004400440044004400440 = 11;
            f86104400440044004400440 = 94;
            if ((11 * (i2 + 11)) % i4 != 0) {
                f86004400440044004400440 = m572804400440044004400440();
                f86104400440044004400440 = 80;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncryptionPubKeyType() {
        return this.encryptionPubKeyType;
    }

    public final String component3() {
        int i = f86004400440044004400440;
        if (((f8620440044004400440 + i) * i) % f8630440044004400440 != f86104400440044004400440) {
            f86004400440044004400440 = 15;
            f86104400440044004400440 = m572804400440044004400440();
        }
        int i2 = f86004400440044004400440;
        if ((i2 * (f8620440044004400440 + i2)) % f8630440044004400440 != 0) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = 58;
        }
        return this.signature;
    }

    public final String component4() {
        int i = f86004400440044004400440;
        int i2 = f8620440044004400440;
        int i3 = i * (i + i2);
        int i4 = f8630440044004400440;
        if (i3 % i4 != 0) {
            f86004400440044004400440 = 91;
            f86104400440044004400440 = 40;
        }
        String str = this.signatureType;
        int i5 = f86004400440044004400440;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = 2;
        }
        return str;
    }

    public final String component5() {
        String str = this.signingPubKey;
        if (((m572804400440044004400440() + f8620440044004400440) * m572804400440044004400440()) % m57300440044004400440() != m5731044004400440()) {
            f86004400440044004400440 = 80;
            f86104400440044004400440 = m572804400440044004400440();
        }
        return str;
    }

    public final String component6() {
        int i = f86004400440044004400440;
        if (((f8620440044004400440 + i) * i) % f8630440044004400440 != f86104400440044004400440) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = m572804400440044004400440();
            int i2 = f86004400440044004400440;
            if ((i2 * (f8620440044004400440 + i2)) % f8630440044004400440 != 0) {
                f86004400440044004400440 = m572804400440044004400440();
                f86104400440044004400440 = m572804400440044004400440();
            }
        }
        return this.signingPubKeyType;
    }

    public final ServerKeys copy(String encryptionPubKey, String encryptionPubKeyType, String signature, String signatureType, String signingPubKey, String signingPubKeyType) {
        Intrinsics.checkNotNullParameter(encryptionPubKey, "encryptionPubKey");
        Intrinsics.checkNotNullParameter(encryptionPubKeyType, "encryptionPubKeyType");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(signatureType, "signatureType");
        Intrinsics.checkNotNullParameter(signingPubKey, "signingPubKey");
        Intrinsics.checkNotNullParameter(signingPubKeyType, "signingPubKeyType");
        return new ServerKeys(encryptionPubKey, encryptionPubKeyType, signature, signatureType, signingPubKey, signingPubKeyType);
    }

    public boolean equals(Object other) {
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
            int i = f86004400440044004400440;
            if (((f8620440044004400440 + i) * i) % f8630440044004400440 != f86104400440044004400440) {
                f86004400440044004400440 = 95;
                f86104400440044004400440 = m572804400440044004400440();
            }
            return false;
        }
        String str = this.signatureType;
        int i2 = f86004400440044004400440;
        if ((i2 * (f8620440044004400440 + i2)) % f8630440044004400440 != 0) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = m572804400440044004400440();
        }
        return Intrinsics.areEqual(str, serverKeys.signatureType) && Intrinsics.areEqual(this.signingPubKey, serverKeys.signingPubKey) && Intrinsics.areEqual(this.signingPubKeyType, serverKeys.signingPubKeyType);
    }

    public final String getEncryptionPubKey() {
        String str = this.encryptionPubKey;
        int i = f86004400440044004400440;
        if (((f8620440044004400440 + i) * i) % m57300440044004400440() != m5731044004400440()) {
            f86004400440044004400440 = m572804400440044004400440();
            f8620440044004400440 = 7;
        }
        return str;
    }

    public final String getEncryptionPubKeyType() {
        int i = f86004400440044004400440;
        if ((i * (f8620440044004400440 + i)) % f8630440044004400440 != 0) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = 4;
        }
        String str = this.encryptionPubKeyType;
        int i2 = f86004400440044004400440;
        if (((f8620440044004400440 + i2) * i2) % f8630440044004400440 != f86104400440044004400440) {
            f86004400440044004400440 = 66;
            f86104400440044004400440 = 43;
        }
        return str;
    }

    public final String getSignature() {
        int i = f86004400440044004400440;
        int i2 = f8620440044004400440;
        int i3 = i * (i + i2);
        int i4 = f8630440044004400440;
        if (i3 % i4 != 0) {
            f86004400440044004400440 = 29;
            f86104400440044004400440 = 49;
        }
        String str = this.signature;
        int i5 = f86004400440044004400440;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f86004400440044004400440 = 96;
            f86104400440044004400440 = m572804400440044004400440();
        }
        return str;
    }

    public final String getSignatureType() {
        String str = this.signatureType;
        int i = f86004400440044004400440;
        if (((f8620440044004400440 + i) * i) % f8630440044004400440 != f86104400440044004400440) {
            f86004400440044004400440 = 71;
            f86104400440044004400440 = m572804400440044004400440();
        }
        return str;
    }

    public final String getSigningPubKey() {
        if (((m572804400440044004400440() + f8620440044004400440) * m572804400440044004400440()) % f8630440044004400440 != f86104400440044004400440) {
            int iM572804400440044004400440 = m572804400440044004400440();
            f86004400440044004400440 = iM572804400440044004400440;
            if ((iM572804400440044004400440 * (f8620440044004400440 + iM572804400440044004400440)) % f8630440044004400440 != 0) {
                f86004400440044004400440 = 39;
                f86104400440044004400440 = m572804400440044004400440();
            }
            f86104400440044004400440 = 87;
        }
        return this.signingPubKey;
    }

    public final String getSigningPubKeyType() {
        String str = this.signingPubKeyType;
        int i = f86004400440044004400440;
        int i2 = f8620440044004400440;
        int i3 = f8630440044004400440;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f86104400440044004400440;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f86004400440044004400440 = 11;
                f86104400440044004400440 = 19;
            }
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = 94;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = (((((this.encryptionPubKey.hashCode() * 31) + this.encryptionPubKeyType.hashCode()) * 31) + this.signature.hashCode()) * 31) + this.signatureType.hashCode();
        int i = f86004400440044004400440;
        if (((f8620440044004400440 + i) * i) % f8630440044004400440 != f86104400440044004400440) {
            int iM572804400440044004400440 = m572804400440044004400440();
            if ((iM572804400440044004400440 * (f8620440044004400440 + iM572804400440044004400440)) % f8630440044004400440 != 0) {
                f86004400440044004400440 = 1;
                f86104400440044004400440 = m572804400440044004400440();
            }
            f86004400440044004400440 = 57;
            f86104400440044004400440 = 79;
        }
        return (((iHashCode * 31) + this.signingPubKey.hashCode()) * 31) + this.signingPubKeyType.hashCode();
    }

    public String toString() {
        String str = this.encryptionPubKey;
        String str2 = this.encryptionPubKeyType;
        String str3 = this.signature;
        int i = f86004400440044004400440;
        if ((i * (f8620440044004400440 + i)) % f8630440044004400440 != 0) {
            f86004400440044004400440 = m572804400440044004400440();
            f86104400440044004400440 = 83;
        }
        int i2 = f86004400440044004400440;
        if ((i2 * (f8620440044004400440 + i2)) % f8630440044004400440 != 0) {
            f86004400440044004400440 = 55;
            f86104400440044004400440 = m572804400440044004400440();
        }
        return "ServerKeys(encryptionPubKey=" + str + ", encryptionPubKeyType=" + str2 + ", signature=" + str3 + ", signatureType=" + this.signatureType + ", signingPubKey=" + this.signingPubKey + ", signingPubKeyType=" + this.signingPubKeyType + ")";
    }
}
