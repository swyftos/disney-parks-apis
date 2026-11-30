package com.coroutines.sse.models;

import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0012J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0010HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010)\u001a\u00020\u0004HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010+\u001a\u00020\u0004HÆ\u0003J\t\u0010,\u001a\u00020\u0004HÆ\u0003J\t\u0010-\u001a\u00020\u0004HÆ\u0003J\t\u0010.\u001a\u00020\u0004HÆ\u0003J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\t\u00100\u001a\u00020\u0004HÆ\u0003J\u009a\u0001\u00101\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u00102\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0016\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0016\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014¨\u00068"}, d2 = {"Lcom/inmobile/sse/models/HeaderDataCrypto;", "", "peerEncPubkey", "", "", "signingPubkey", "wrappedSymEnckey", "iv", "bodyMd", "antiTamperMd", "antiTamperMode", "asym", "sym", "encode", "wrappedSymIntegKey", "broadcastMessage", "", "broadcastKey", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAntiTamperMd", "()Ljava/lang/String;", "getAntiTamperMode", "getAsym", "getBodyMd", "getBroadcastKey", "getBroadcastMessage", "()Z", "getEncode", "getIv", "getPeerEncPubkey", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getSigningPubkey", "getSym", "getWrappedSymEnckey", "getWrappedSymIntegKey", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/inmobile/sse/models/HeaderDataCrypto;", "equals", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HeaderDataCrypto {

    /* JADX INFO: renamed from: Ѡ046004600460Ѡ04600460, reason: contains not printable characters */
    public static int f73304600460046004600460 = 1;

    /* JADX INFO: renamed from: Ѡ04600460ѠѠ04600460, reason: contains not printable characters */
    public static int f7340460046004600460 = 0;

    /* JADX INFO: renamed from: Ѡ0460Ѡ0460Ѡ04600460, reason: contains not printable characters */
    public static int f7350460046004600460 = 2;

    /* JADX INFO: renamed from: ѠѠ0460ѠѠ04600460, reason: contains not printable characters */
    public static int f736046004600460 = 93;

    @SerializedName("antiTamper-md")
    @NotNull
    private final String antiTamperMd;

    @SerializedName("antiTamperMode")
    @NotNull
    private final String antiTamperMode;

    @SerializedName("asym")
    @NotNull
    private final String asym;

    @SerializedName("body-md")
    @NotNull
    private final String bodyMd;

    @Nullable
    private final String broadcastKey;
    private final boolean broadcastMessage;

    @SerializedName("encode")
    @NotNull
    private final String encode;

    @SerializedName("iv")
    @NotNull
    private final String iv;

    @SerializedName("peerEncPubkey")
    @NotNull
    private final String[] peerEncPubkey;

    @SerializedName("signingPubkey")
    @NotNull
    private final String signingPubkey;

    @SerializedName("sym")
    @NotNull
    private final String sym;

    @SerializedName("wrappedSymEnckey")
    @Nullable
    private final String wrappedSymEnckey;

    @SerializedName("wrappedSymIntegKey")
    @NotNull
    private final String wrappedSymIntegKey;

    public HeaderDataCrypto(@NotNull String[] strArr, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, boolean z, @Nullable String str11) {
        Intrinsics.checkNotNullParameter(strArr, "peerEncPubkey");
        Intrinsics.checkNotNullParameter(str, "signingPubkey");
        Intrinsics.checkNotNullParameter(str3, "iv");
        Intrinsics.checkNotNullParameter(str4, "bodyMd");
        Intrinsics.checkNotNullParameter(str5, "antiTamperMd");
        Intrinsics.checkNotNullParameter(str6, "antiTamperMode");
        Intrinsics.checkNotNullParameter(str7, "asym");
        Intrinsics.checkNotNullParameter(str8, "sym");
        Intrinsics.checkNotNullParameter(str9, "encode");
        Intrinsics.checkNotNullParameter(str10, "wrappedSymIntegKey");
        this.peerEncPubkey = strArr;
        this.signingPubkey = str;
        this.wrappedSymEnckey = str2;
        this.iv = str3;
        this.bodyMd = str4;
        this.antiTamperMd = str5;
        this.antiTamperMode = str6;
        this.asym = str7;
        this.sym = str8;
        this.encode = str9;
        this.wrappedSymIntegKey = str10;
        this.broadcastMessage = z;
        this.broadcastKey = str11;
    }

    public static /* synthetic */ HeaderDataCrypto copy$default(HeaderDataCrypto headerDataCrypto, String[] strArr, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, int i, Object obj) {
        String str12;
        if ((i & 1) != 0) {
            strArr = headerDataCrypto.peerEncPubkey;
        }
        String str13 = (i & 2) != 0 ? headerDataCrypto.signingPubkey : str;
        String str14 = (i & 4) != 0 ? headerDataCrypto.wrappedSymEnckey : str2;
        String str15 = (i & 8) != 0 ? headerDataCrypto.iv : str3;
        String str16 = (i & 16) != 0 ? headerDataCrypto.bodyMd : str4;
        String str17 = (i & 32) != 0 ? headerDataCrypto.antiTamperMd : str5;
        if ((i & 64) != 0) {
            str12 = headerDataCrypto.antiTamperMode;
            int i2 = f736046004600460;
            int i3 = f73304600460046004600460;
            if (((i2 + i3) * i2) % f7350460046004600460 != 0) {
                f736046004600460 = 40;
                f7340460046004600460 = 26;
            }
            if (((i2 + i3) * f736046004600460) % m1138046004600460() != f7340460046004600460) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = 43;
            }
        } else {
            str12 = str6;
        }
        return headerDataCrypto.copy(strArr, str13, str14, str15, str16, str17, str12, (i & Gestures.TYPE_LONG_PRESS) != 0 ? headerDataCrypto.asym : str7, (i & 256) != 0 ? headerDataCrypto.sym : str8, (i & 512) != 0 ? headerDataCrypto.encode : str9, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? headerDataCrypto.wrappedSymIntegKey : str10, (i & 2048) != 0 ? headerDataCrypto.broadcastMessage : z, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? headerDataCrypto.broadcastKey : str11);
    }

    /* JADX INFO: renamed from: Ѡ0460ѠѠ046004600460, reason: contains not printable characters */
    public static int m11350460046004600460() {
        return 0;
    }

    /* JADX INFO: renamed from: ѠѠ04600460Ѡ04600460, reason: contains not printable characters */
    public static int m11360460046004600460() {
        return 74;
    }

    /* JADX INFO: renamed from: ѠѠѠ0460Ѡ04600460, reason: contains not printable characters */
    public static int m1137046004600460() {
        return 1;
    }

    /* JADX INFO: renamed from: ѠѠѠѠ046004600460, reason: contains not printable characters */
    public static int m1138046004600460() {
        return 2;
    }

    @NotNull
    public final String[] component1() {
        String[] strArr = this.peerEncPubkey;
        int i = f736046004600460;
        int iM11360460046004600460 = m11360460046004600460();
        if ((iM11360460046004600460 * (m1137046004600460() + iM11360460046004600460)) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        if ((i * (m1137046004600460() + i)) % f7350460046004600460 != 0) {
            f736046004600460 = 79;
            f7340460046004600460 = 90;
        }
        return strArr;
    }

    @NotNull
    public final String component10() {
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        int i3 = i + i2;
        if (((i2 + i) * i) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        if ((i * i3) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 39;
        }
        return this.encode;
    }

    @NotNull
    public final String component11() {
        String str = this.wrappedSymIntegKey;
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        if (((i + i2) * i) % f7350460046004600460 != f7340460046004600460) {
            if (((i2 + i) * i) % m1138046004600460() != f7340460046004600460) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = m11360460046004600460();
            }
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 42;
        }
        return str;
    }

    public final boolean component12() {
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        int i3 = i + i2;
        if (((i2 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        if ((i3 * i) % m1138046004600460() != f7340460046004600460) {
            f736046004600460 = 69;
            f7340460046004600460 = m11360460046004600460();
        }
        return this.broadcastMessage;
    }

    @Nullable
    public final String component13() {
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            int iM11360460046004600460 = m11360460046004600460();
            int iM11360460046004600461 = m11360460046004600460();
            if ((iM11360460046004600461 * (f73304600460046004600460 + iM11360460046004600461)) % f7350460046004600460 != 0) {
                f736046004600460 = 20;
                f7340460046004600460 = 10;
            }
            f7340460046004600460 = iM11360460046004600460;
        }
        return this.broadcastKey;
    }

    @NotNull
    public final String component2() {
        String str = this.signingPubkey;
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        if (((i + i2) * i) % f7350460046004600460 != f7340460046004600460) {
            if ((i * (i2 + i)) % m1138046004600460() != 0) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = m11360460046004600460();
            }
            f736046004600460 = 18;
            f7340460046004600460 = m11360460046004600460();
        }
        return str;
    }

    @Nullable
    public final String component3() {
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % m1138046004600460() != f7340460046004600460) {
            f736046004600460 = 96;
            f7340460046004600460 = m11360460046004600460();
        }
        return this.wrappedSymEnckey;
    }

    @NotNull
    public final String component4() {
        int iM11360460046004600460 = (m11360460046004600460() + f73304600460046004600460) * m11360460046004600460();
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 87;
        }
        if (iM11360460046004600460 % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 11;
        }
        return this.iv;
    }

    @NotNull
    public final String component5() {
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            int iM11360460046004600460 = m11360460046004600460();
            f7340460046004600460 = iM11360460046004600460;
            int i2 = f736046004600460;
            if (((f73304600460046004600460 + i2) * i2) % f7350460046004600460 != iM11360460046004600460) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = 23;
            }
        }
        return this.bodyMd;
    }

    @NotNull
    public final String component6() {
        int i = f736046004600460;
        int i2 = i * (f73304600460046004600460 + i);
        if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % m1138046004600460() != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        if (i2 % f7350460046004600460 != 0) {
            f736046004600460 = 42;
            f7340460046004600460 = 19;
        }
        return this.antiTamperMd;
    }

    @NotNull
    public final String component7() {
        String str = this.antiTamperMode;
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        int i3 = ((i + i2) * i) % f7350460046004600460;
        if ((i * (i2 + i)) % m1138046004600460() != 0) {
            f736046004600460 = 92;
            f7340460046004600460 = m11360460046004600460();
        }
        if (i3 != 0) {
            f736046004600460 = 16;
            f7340460046004600460 = m11360460046004600460();
        }
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAsym() {
        return this.asym;
    }

    @NotNull
    public final String component9() {
        int i = f736046004600460;
        if ((i * (f73304600460046004600460 + i)) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        String str = this.sym;
        if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 81;
        }
        return str;
    }

    @NotNull
    public final HeaderDataCrypto copy(@NotNull String[] peerEncPubkey, @NotNull String signingPubkey, @Nullable String wrappedSymEnckey, @NotNull String iv, @NotNull String bodyMd, @NotNull String antiTamperMd, @NotNull String antiTamperMode, @NotNull String asym, @NotNull String sym, @NotNull String encode, @NotNull String wrappedSymIntegKey, boolean broadcastMessage, @Nullable String broadcastKey) {
        Intrinsics.checkNotNullParameter(peerEncPubkey, "peerEncPubkey");
        Intrinsics.checkNotNullParameter(signingPubkey, "signingPubkey");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(bodyMd, "bodyMd");
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = 54;
            f7340460046004600460 = m11360460046004600460();
        }
        Intrinsics.checkNotNullParameter(antiTamperMd, "antiTamperMd");
        Intrinsics.checkNotNullParameter(antiTamperMode, "antiTamperMode");
        Intrinsics.checkNotNullParameter(asym, "asym");
        Intrinsics.checkNotNullParameter(sym, "sym");
        Intrinsics.checkNotNullParameter(encode, "encode");
        int i2 = f736046004600460;
        if (((f73304600460046004600460 + i2) * i2) % m1138046004600460() != f7340460046004600460) {
            f736046004600460 = 0;
            f7340460046004600460 = m11360460046004600460();
        }
        Intrinsics.checkNotNullParameter(wrappedSymIntegKey, "wrappedSymIntegKey");
        return new HeaderDataCrypto(peerEncPubkey, signingPubkey, wrappedSymEnckey, iv, bodyMd, antiTamperMd, antiTamperMode, asym, sym, encode, wrappedSymIntegKey, broadcastMessage, broadcastKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderDataCrypto)) {
            return false;
        }
        HeaderDataCrypto headerDataCrypto = (HeaderDataCrypto) other;
        if (!Intrinsics.areEqual(this.peerEncPubkey, headerDataCrypto.peerEncPubkey) || !Intrinsics.areEqual(this.signingPubkey, headerDataCrypto.signingPubkey) || !Intrinsics.areEqual(this.wrappedSymEnckey, headerDataCrypto.wrappedSymEnckey) || !Intrinsics.areEqual(this.iv, headerDataCrypto.iv) || !Intrinsics.areEqual(this.bodyMd, headerDataCrypto.bodyMd) || !Intrinsics.areEqual(this.antiTamperMd, headerDataCrypto.antiTamperMd)) {
            return false;
        }
        String str = this.antiTamperMode;
        int i = f736046004600460;
        if ((i * (f73304600460046004600460 + i)) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 38;
        }
        if (!Intrinsics.areEqual(str, headerDataCrypto.antiTamperMode) || !Intrinsics.areEqual(this.asym, headerDataCrypto.asym)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.sym, headerDataCrypto.sym);
        int i2 = f736046004600460;
        if ((i2 * (f73304600460046004600460 + i2)) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        return zAreEqual && Intrinsics.areEqual(this.encode, headerDataCrypto.encode) && Intrinsics.areEqual(this.wrappedSymIntegKey, headerDataCrypto.wrappedSymIntegKey) && this.broadcastMessage == headerDataCrypto.broadcastMessage && Intrinsics.areEqual(this.broadcastKey, headerDataCrypto.broadcastKey);
    }

    @NotNull
    public final String getAntiTamperMd() {
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        if (((i + i2) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        if (((i + i2) * f736046004600460) % m1138046004600460() != m11350460046004600460()) {
            f736046004600460 = 9;
            f7340460046004600460 = 72;
        }
        return this.antiTamperMd;
    }

    @NotNull
    public final String getAntiTamperMode() {
        String str = this.antiTamperMode;
        if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % f7350460046004600460 != f7340460046004600460) {
            if (((f736046004600460 + m1137046004600460()) * f736046004600460) % f7350460046004600460 != f7340460046004600460) {
                f736046004600460 = 91;
                f7340460046004600460 = m11360460046004600460();
            }
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 6;
        }
        return str;
    }

    @NotNull
    public final String getAsym() {
        String str = this.asym;
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        return str;
    }

    @NotNull
    public final String getBodyMd() {
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = 21;
            f7340460046004600460 = m11360460046004600460();
        }
        return this.bodyMd;
    }

    @Nullable
    public final String getBroadcastKey() {
        int iM1137046004600460 = f736046004600460 + m1137046004600460();
        int i = f736046004600460;
        int i2 = f7350460046004600460;
        int i3 = (iM1137046004600460 * i) % i2;
        int i4 = f7340460046004600460;
        if (i3 != i4) {
            if (((f73304600460046004600460 + i) * i) % i2 != i4) {
                f736046004600460 = 83;
                f7340460046004600460 = m11360460046004600460();
            }
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        return this.broadcastKey;
    }

    public final boolean getBroadcastMessage() {
        int i = f736046004600460;
        if ((i * (f73304600460046004600460 + i)) % f7350460046004600460 != 0) {
            f736046004600460 = 56;
            f7340460046004600460 = 27;
        }
        boolean z = this.broadcastMessage;
        if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        return z;
    }

    @NotNull
    public final String getEncode() {
        String str = this.encode;
        int i = f736046004600460;
        if ((i * (f73304600460046004600460 + i)) % f7350460046004600460 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
            int i2 = f736046004600460;
            if ((i2 * (f73304600460046004600460 + i2)) % f7350460046004600460 != 0) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = 77;
            }
        }
        return str;
    }

    @NotNull
    public final String getIv() {
        String str = this.iv;
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = 61;
            f7340460046004600460 = m11360460046004600460();
        }
        if ((i * (i2 + i)) % f7350460046004600460 != 0) {
            f736046004600460 = 80;
            f7340460046004600460 = m11360460046004600460();
        }
        return str;
    }

    @NotNull
    public final String[] getPeerEncPubkey() {
        int iM1137046004600460 = f736046004600460 + m1137046004600460();
        int i = f736046004600460;
        if ((iM1137046004600460 * i) % f7350460046004600460 != f7340460046004600460) {
            if ((i * (m1137046004600460() + i)) % f7350460046004600460 != 0) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = 77;
            }
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 73;
        }
        return this.peerEncPubkey;
    }

    @NotNull
    public final String getSigningPubkey() {
        int i = f736046004600460;
        if (((f73304600460046004600460 + i) * i) % m1138046004600460() != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 5;
        }
        int i2 = f736046004600460;
        if (((f73304600460046004600460 + i2) * i2) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = 70;
            f7340460046004600460 = 3;
        }
        return this.signingPubkey;
    }

    @NotNull
    public final String getSym() {
        String str = this.sym;
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        int i3 = i * (i + i2);
        int i4 = f7350460046004600460;
        if (i3 % i4 != 0) {
            f736046004600460 = 2;
            f7340460046004600460 = 31;
        }
        int i5 = f736046004600460;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        return str;
    }

    @Nullable
    public final String getWrappedSymEnckey() {
        String str = this.wrappedSymEnckey;
        int i = f736046004600460;
        int i2 = f73304600460046004600460;
        int i3 = f7350460046004600460;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != m11350460046004600460()) {
                f736046004600460 = 88;
                f7340460046004600460 = 80;
            }
            f736046004600460 = 52;
            f7340460046004600460 = m11360460046004600460();
        }
        return str;
    }

    @NotNull
    public final String getWrappedSymIntegKey() {
        if (((f736046004600460 + m1137046004600460()) * f736046004600460) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
            int iM11360460046004600460 = m11360460046004600460();
            if ((iM11360460046004600460 * (f73304600460046004600460 + iM11360460046004600460)) % f7350460046004600460 != 0) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = 47;
            }
        }
        return this.wrappedSymIntegKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26, types: [int] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v36 */
    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.peerEncPubkey) * 31) + this.signingPubkey.hashCode()) * 31;
        String str = this.wrappedSymEnckey;
        int iHashCode2 = ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.iv.hashCode()) * 31) + this.bodyMd.hashCode()) * 31) + this.antiTamperMd.hashCode()) * 31) + this.antiTamperMode.hashCode()) * 31) + this.asym.hashCode()) * 31) + this.sym.hashCode()) * 31) + this.encode.hashCode();
        if (((f736046004600460 + m1137046004600460()) * f736046004600460) % m1138046004600460() != m11350460046004600460()) {
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = m11360460046004600460();
        }
        int iHashCode3 = ((iHashCode2 * 31) + this.wrappedSymIntegKey.hashCode()) * 31;
        boolean z = this.broadcastMessage;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode3 + r1) * 31;
        String str2 = this.broadcastKey;
        int i2 = f736046004600460;
        if (((f73304600460046004600460 + i2) * i2) % f7350460046004600460 != f7340460046004600460) {
            f736046004600460 = 20;
            f7340460046004600460 = 38;
        }
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String string = Arrays.toString(this.peerEncPubkey);
        String str = this.signingPubkey;
        String str2 = this.wrappedSymEnckey;
        String str3 = this.iv;
        String str4 = this.bodyMd;
        String str5 = this.antiTamperMd;
        String str6 = this.antiTamperMode;
        if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % f7350460046004600460 != f7340460046004600460) {
            if (((m11360460046004600460() + f73304600460046004600460) * m11360460046004600460()) % f7350460046004600460 != f7340460046004600460) {
                f736046004600460 = m11360460046004600460();
                f7340460046004600460 = 66;
            }
            f736046004600460 = m11360460046004600460();
            f7340460046004600460 = 68;
        }
        return "HeaderDataCrypto(peerEncPubkey=" + string + ", signingPubkey=" + str + ", wrappedSymEnckey=" + str2 + ", iv=" + str3 + ", bodyMd=" + str4 + ", antiTamperMd=" + str5 + ", antiTamperMode=" + str6 + ", asym=" + this.asym + ", sym=" + this.sym + ", encode=" + this.encode + ", wrappedSymIntegKey=" + this.wrappedSymIntegKey + ", broadcastMessage=" + this.broadcastMessage + ", broadcastKey=" + this.broadcastKey + ")";
    }

    public /* synthetic */ HeaderDataCrypto(String[] strArr, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr, str, (i & 4) != 0 ? null : str2, str3, str4, (i & 32) != 0 ? "N/A" : str5, (i & 64) != 0 ? "N/A" : str6, (i & Gestures.TYPE_LONG_PRESS) != 0 ? "RSAES-OAEP" : str7, (i & 256) != 0 ? "AES-256-GCM" : str8, (i & 512) != 0 ? "BASE64" : str9, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? "N/A" : str10, (i & 2048) != 0 ? false : z, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? null : str11);
    }
}
