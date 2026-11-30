package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/inmobile/sse/models/PayloadIntegrity;", "", "signature", "", "messageAuthenticationCode", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageAuthenticationCode", "()Ljava/lang/String;", "getSignature", "setSignature", "(Ljava/lang/String;)V", "getType", "setType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PayloadIntegrity {

    /* JADX INFO: renamed from: ѳ04730473ѳѳ0473ѳ, reason: contains not printable characters */
    public static int f808047304730473 = 0;

    /* JADX INFO: renamed from: ѳ0473ѳ0473ѳ0473ѳ, reason: contains not printable characters */
    public static int f809047304730473 = 2;

    /* JADX INFO: renamed from: ѳѳ0473ѳѳ0473ѳ, reason: contains not printable characters */
    public static int f81004730473 = 85;

    /* JADX INFO: renamed from: ѳѳѳ0473ѳ0473ѳ, reason: contains not printable characters */
    public static int f81104730473 = 1;

    @SerializedName("messageAuthenticationCode")
    @NotNull
    private final String messageAuthenticationCode;

    @SerializedName("signature")
    @NotNull
    private String signature;

    @SerializedName("type")
    @NotNull
    private String type;

    public PayloadIntegrity(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "signature");
        Intrinsics.checkNotNullParameter(str2, "messageAuthenticationCode");
        Intrinsics.checkNotNullParameter(str3, "type");
        this.signature = str;
        this.messageAuthenticationCode = str2;
        this.type = str3;
    }

    public static /* synthetic */ PayloadIntegrity copy$default(PayloadIntegrity payloadIntegrity, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f81004730473;
            if (((f81104730473 + i2) * i2) % f809047304730473 != f808047304730473) {
                f81004730473 = 29;
                f808047304730473 = m1287047304730473();
            }
            str = payloadIntegrity.signature;
        }
        if ((i & 2) != 0) {
            str2 = payloadIntegrity.messageAuthenticationCode;
        }
        if ((i & 4) != 0) {
            str3 = payloadIntegrity.type;
        }
        return payloadIntegrity.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: ѳ047304730473ѳ0473ѳ, reason: contains not printable characters */
    public static int m12850473047304730473() {
        return 2;
    }

    /* JADX INFO: renamed from: ѳ0473ѳѳ04730473ѳ, reason: contains not printable characters */
    public static int m1286047304730473() {
        return 0;
    }

    /* JADX INFO: renamed from: ѳѳ04730473ѳ0473ѳ, reason: contains not printable characters */
    public static int m1287047304730473() {
        return 5;
    }

    /* JADX INFO: renamed from: ѳѳѳѳ04730473ѳ, reason: contains not printable characters */
    public static int m128804730473() {
        return 1;
    }

    @NotNull
    public final String component1() {
        String str = this.signature;
        int i = f81004730473;
        if (((f81104730473 + i) * i) % f809047304730473 != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = m1287047304730473();
        }
        int i2 = f81004730473;
        if ((i2 * (f81104730473 + i2)) % f809047304730473 != 0) {
            f81004730473 = 92;
            f808047304730473 = m1287047304730473();
        }
        return str;
    }

    @NotNull
    public final String component2() {
        int i = f81004730473;
        if (((f81104730473 + i) * i) % f809047304730473 != f808047304730473) {
            f81004730473 = 8;
            f808047304730473 = m1287047304730473();
            int i2 = f81004730473;
            if ((i2 * (f81104730473 + i2)) % f809047304730473 != 0) {
                f81004730473 = 92;
                f808047304730473 = 75;
            }
        }
        return this.messageAuthenticationCode;
    }

    @NotNull
    public final String component3() {
        int i = f81004730473;
        if (((f81104730473 + i) * i) % f809047304730473 != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = m1287047304730473();
        }
        return this.type;
    }

    @NotNull
    public final PayloadIntegrity copy(@NotNull String signature, @NotNull String messageAuthenticationCode, @NotNull String type) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        int i = f81004730473;
        if (((f81104730473 + i) * i) % m12850473047304730473() != f808047304730473) {
            f81004730473 = 48;
            f808047304730473 = 24;
        }
        Intrinsics.checkNotNullParameter(messageAuthenticationCode, "messageAuthenticationCode");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PayloadIntegrity(signature, messageAuthenticationCode, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayloadIntegrity)) {
            return false;
        }
        int i = f81004730473;
        if (((f81104730473 + i) * i) % f809047304730473 != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = 34;
        }
        PayloadIntegrity payloadIntegrity = (PayloadIntegrity) other;
        String str = this.signature;
        if (((m1287047304730473() + f81104730473) * m1287047304730473()) % f809047304730473 != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = m1287047304730473();
        }
        return Intrinsics.areEqual(str, payloadIntegrity.signature) && Intrinsics.areEqual(this.messageAuthenticationCode, payloadIntegrity.messageAuthenticationCode) && Intrinsics.areEqual(this.type, payloadIntegrity.type);
    }

    @NotNull
    public final String getMessageAuthenticationCode() {
        if (((m1287047304730473() + m128804730473()) * m1287047304730473()) % f809047304730473 != f808047304730473) {
            f81004730473 = 65;
            int iM1287047304730473 = m1287047304730473();
            int i = f81004730473;
            if ((i * (m128804730473() + i)) % f809047304730473 != 0) {
                f81004730473 = m1287047304730473();
                f808047304730473 = m1287047304730473();
            }
            f808047304730473 = iM1287047304730473;
        }
        return this.messageAuthenticationCode;
    }

    @NotNull
    public final String getSignature() {
        int i = f81004730473;
        if ((i * (f81104730473 + i)) % f809047304730473 != 0) {
            f81004730473 = 47;
            f808047304730473 = m1287047304730473();
        }
        int i2 = f81004730473;
        if (((f81104730473 + i2) * i2) % f809047304730473 != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = 96;
        }
        return this.signature;
    }

    @NotNull
    public final String getType() {
        int i = f81004730473;
        if ((i * (f81104730473 + i)) % f809047304730473 != 0) {
            f81004730473 = m1287047304730473();
            int iM1287047304730473 = m1287047304730473();
            if ((iM1287047304730473 * (f81104730473 + iM1287047304730473)) % f809047304730473 != 0) {
                f81004730473 = m1287047304730473();
                f808047304730473 = 35;
            }
            f808047304730473 = m1287047304730473();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.signature.hashCode();
        int i = f81004730473;
        if ((i * (f81104730473 + i)) % f809047304730473 != 0) {
            f81004730473 = m1287047304730473();
            f808047304730473 = m1287047304730473();
        }
        int iHashCode2 = ((iHashCode * 31) + this.messageAuthenticationCode.hashCode()) * 31;
        String str = this.type;
        if (((f81004730473 + m128804730473()) * f81004730473) % f809047304730473 != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = 0;
        }
        return iHashCode2 + str.hashCode();
    }

    public final void setSignature(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f81004730473;
        if (((f81104730473 + i) * i) % m12850473047304730473() != f808047304730473) {
            f81004730473 = m1287047304730473();
            f808047304730473 = 59;
        }
        this.signature = str;
    }

    public final void setType(@NotNull String str) {
        int i = f81004730473;
        int i2 = f81104730473;
        int i3 = f809047304730473;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f808047304730473;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f81004730473 = 47;
                f808047304730473 = 98;
            }
            f81004730473 = m1287047304730473();
            f808047304730473 = 60;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public String toString() {
        String str = this.signature;
        int i = f81004730473;
        int i2 = f81104730473;
        int i3 = i + i2;
        if (((i2 + i) * i) % f809047304730473 != 0) {
            f81004730473 = m1287047304730473();
            f808047304730473 = m1287047304730473();
        }
        if ((i * i3) % f809047304730473 != 0) {
            f81004730473 = 10;
            f808047304730473 = m1287047304730473();
        }
        return "PayloadIntegrity(signature=" + str + ", messageAuthenticationCode=" + this.messageAuthenticationCode + ", type=" + this.type + ")";
    }

    public /* synthetic */ PayloadIntegrity(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "N/A" : str2, (i & 4) != 0 ? "signature" : str3);
    }
}
