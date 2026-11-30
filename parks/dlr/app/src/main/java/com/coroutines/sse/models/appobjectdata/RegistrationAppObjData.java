package com.coroutines.sse.models.appobjectdata;

import com.coroutines.sse.models.IAppObjectData;
import com.coroutines.sse.models.NameValuePair;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\u0010\u0013J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0016\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010 J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¨\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R(\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017¨\u0006K"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/RegistrationAppObjData;", "Lcom/inmobile/sse/models/IAppObjectData;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "publicSigningKey", "publicEncryptionKey", "accountGUID", "status", "broadcastSupported", "", "supportsRegResponse", "sdkVersion", "wifiMacAddress", "iaId3", AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE, "requireSiglist", "pid", "", "Lcom/inmobile/sse/models/NameValuePair;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/inmobile/sse/models/NameValuePair;)V", "getAccountGUID", "()Ljava/lang/String;", "setAccountGUID", "(Ljava/lang/String;)V", "getBroadcastSupported", "()Ljava/lang/Boolean;", "setBroadcastSupported", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getIaId3", "setIaId3", "getPid", "()[Lcom/inmobile/sse/models/NameValuePair;", "setPid", "([Lcom/inmobile/sse/models/NameValuePair;)V", "[Lcom/inmobile/sse/models/NameValuePair;", "getPlatform", "setPlatform", "getPublicEncryptionKey", "setPublicEncryptionKey", "getPublicSigningKey", "setPublicSigningKey", "getRequireSiglist", "setRequireSiglist", "getSdkVersion", "setSdkVersion", "getStatus", "setStatus", "getSupportsRegResponse", "setSupportsRegResponse", "getType", "setType", "getWifiMacAddress", "setWifiMacAddress", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/inmobile/sse/models/NameValuePair;)Lcom/inmobile/sse/models/appobjectdata/RegistrationAppObjData;", "equals", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RegistrationAppObjData implements IAppObjectData {

    /* JADX INFO: renamed from: Ѱ04700470Ѱ04700470Ѱ, reason: contains not printable characters */
    public static int f8770470047004700470 = 2;

    /* JADX INFO: renamed from: Ѱ0470Ѱ047004700470Ѱ, reason: contains not printable characters */
    public static int f8780470047004700470 = 0;

    /* JADX INFO: renamed from: Ѱ0470ѰѰ04700470Ѱ, reason: contains not printable characters */
    public static int f879047004700470 = 67;

    /* JADX INFO: renamed from: ѰѰ0470Ѱ04700470Ѱ, reason: contains not printable characters */
    public static int f880047004700470 = 1;

    @SerializedName("accountGUID")
    @Nullable
    private String accountGUID;

    @SerializedName("broadcastSupported")
    @Nullable
    private Boolean broadcastSupported;

    @SerializedName("ia_id_3")
    @Nullable
    private String iaId3;

    @SerializedName("pid")
    @Nullable
    private NameValuePair[] pid;

    @SerializedName(AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE)
    @NotNull
    private String platform;

    @SerializedName("publicEncryptionKey")
    @NotNull
    private String publicEncryptionKey;

    @SerializedName("publicSigningKey")
    @NotNull
    private String publicSigningKey;

    @SerializedName("requireSiglist")
    @Nullable
    private Boolean requireSiglist;

    @SerializedName("sdkVersion")
    @NotNull
    private String sdkVersion;

    @SerializedName("status")
    @Nullable
    private String status;

    @SerializedName("supportsRegResponse")
    @Nullable
    private Boolean supportsRegResponse;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    @Nullable
    private String type;

    @SerializedName("wifiMacAddress")
    @Nullable
    private String wifiMacAddress;

    public RegistrationAppObjData(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull String str6, @Nullable String str7, @Nullable String str8, @NotNull String str9, @Nullable Boolean bool3, @Nullable NameValuePair[] nameValuePairArr) {
        Intrinsics.checkNotNullParameter(str2, "publicSigningKey");
        Intrinsics.checkNotNullParameter(str3, "publicEncryptionKey");
        Intrinsics.checkNotNullParameter(str6, "sdkVersion");
        Intrinsics.checkNotNullParameter(str9, AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE);
        this.type = str;
        this.publicSigningKey = str2;
        this.publicEncryptionKey = str3;
        this.accountGUID = str4;
        this.status = str5;
        this.broadcastSupported = bool;
        this.supportsRegResponse = bool2;
        this.sdkVersion = str6;
        this.wifiMacAddress = str7;
        this.iaId3 = str8;
        this.platform = str9;
        this.requireSiglist = bool3;
        this.pid = nameValuePairArr;
    }

    public static /* synthetic */ RegistrationAppObjData copy$default(RegistrationAppObjData registrationAppObjData, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, Boolean bool3, NameValuePair[] nameValuePairArr, int i, Object obj) {
        String str10;
        if ((i & 1) != 0) {
            str = registrationAppObjData.getType();
        }
        String str11 = (i & 2) != 0 ? registrationAppObjData.publicSigningKey : str2;
        String str12 = (i & 4) != 0 ? registrationAppObjData.publicEncryptionKey : str3;
        String str13 = (i & 8) != 0 ? registrationAppObjData.accountGUID : str4;
        int i2 = i & 16;
        int i3 = f879047004700470;
        if (((f880047004700470 + i3) * i3) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        String str14 = i2 != 0 ? registrationAppObjData.status : str5;
        Boolean bool4 = (i & 32) != 0 ? registrationAppObjData.broadcastSupported : bool;
        Boolean bool5 = (i & 64) != 0 ? registrationAppObjData.supportsRegResponse : bool2;
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str10 = registrationAppObjData.sdkVersion;
            int i4 = f879047004700470;
            if (((f880047004700470 + i4) * i4) % m12780470047004700470() != f8780470047004700470) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = 75;
            }
        } else {
            str10 = str6;
        }
        return registrationAppObjData.copy(str, str11, str12, str13, str14, bool4, bool5, str10, (i & 256) != 0 ? registrationAppObjData.wifiMacAddress : str7, (i & 512) != 0 ? registrationAppObjData.iaId3 : str8, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? registrationAppObjData.platform : str9, (i & 2048) != 0 ? registrationAppObjData.requireSiglist : bool3, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? registrationAppObjData.pid : nameValuePairArr);
    }

    /* JADX INFO: renamed from: Ѱ04700470047004700470Ѱ, reason: contains not printable characters */
    public static int m127704700470047004700470() {
        return 0;
    }

    /* JADX INFO: renamed from: ѰѰ0470047004700470Ѱ, reason: contains not printable characters */
    public static int m12780470047004700470() {
        return 2;
    }

    /* JADX INFO: renamed from: ѰѰѰ047004700470Ѱ, reason: contains not printable characters */
    public static int m1279047004700470() {
        return 25;
    }

    /* JADX INFO: renamed from: ѰѰѰѰѰѰ0470, reason: contains not printable characters */
    public static int m12800470() {
        return 1;
    }

    @Nullable
    public final String component1() {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 89;
            f8780470047004700470 = m1279047004700470();
        }
        int i2 = f879047004700470;
        if ((i2 * (f880047004700470 + i2)) % m12780470047004700470() != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        return getType();
    }

    @Nullable
    public final String component10() {
        String str = this.iaId3;
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            int iM1279047004700470 = m1279047004700470();
            f879047004700470 = iM1279047004700470;
            f8780470047004700470 = 96;
            if ((iM1279047004700470 * (f880047004700470 + iM1279047004700470)) % f8770470047004700470 != 0) {
                f879047004700470 = 88;
                f8780470047004700470 = 38;
            }
        }
        return str;
    }

    @NotNull
    public final String component11() {
        String str = this.platform;
        int iM12800470 = f879047004700470 + m12800470();
        int i = f879047004700470;
        int i2 = f8770470047004700470;
        if ((iM12800470 * i) % i2 != f8780470047004700470) {
            if ((i * (f880047004700470 + i)) % i2 != 0) {
                f879047004700470 = 24;
                f8780470047004700470 = 59;
            }
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 52;
        }
        return str;
    }

    @Nullable
    public final Boolean component12() {
        int i = f879047004700470;
        if (((m1279047004700470() + f880047004700470) * m1279047004700470()) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 10;
            f8780470047004700470 = m1279047004700470();
        }
        if (((i + f880047004700470) * f879047004700470) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 9;
        }
        return this.requireSiglist;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final NameValuePair[] getPid() {
        return this.pid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPublicSigningKey() {
        return this.publicSigningKey;
    }

    @NotNull
    public final String component3() {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % m12780470047004700470() != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        String str = this.publicEncryptionKey;
        int i2 = f879047004700470;
        if ((i2 * (f880047004700470 + i2)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        return str;
    }

    @Nullable
    public final String component4() {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 82;
            f8780470047004700470 = 19;
        }
        return this.accountGUID;
    }

    @Nullable
    public final String component5() {
        String str = this.status;
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = i + i2;
        if (((i2 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 73;
            f8780470047004700470 = m1279047004700470();
        }
        if ((i3 * f879047004700470) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 48;
        }
        return str;
    }

    @Nullable
    public final Boolean component6() {
        Boolean bool = this.broadcastSupported;
        int iM12800470 = f879047004700470 + m12800470();
        int i = f879047004700470;
        int i2 = f8770470047004700470;
        if ((iM12800470 * i) % i2 != f8780470047004700470) {
            if ((i * (f880047004700470 + i)) % i2 != 0) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = m1279047004700470();
            }
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 6;
        }
        return bool;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSupportsRegResponse() {
        return this.supportsRegResponse;
    }

    @NotNull
    public final String component8() {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            int iM1279047004700470 = m1279047004700470();
            f879047004700470 = iM1279047004700470;
            f8780470047004700470 = 35;
            if ((iM1279047004700470 * (f880047004700470 + iM1279047004700470)) % f8770470047004700470 != 0) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = m1279047004700470();
            }
        }
        return this.sdkVersion;
    }

    @Nullable
    public final String component9() {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = 29;
            f8780470047004700470 = 3;
        }
        return this.wifiMacAddress;
    }

    @NotNull
    public final RegistrationAppObjData copy(@Nullable String type, @NotNull String publicSigningKey, @NotNull String publicEncryptionKey, @Nullable String accountGUID, @Nullable String status, @Nullable Boolean broadcastSupported, @Nullable Boolean supportsRegResponse, @NotNull String sdkVersion, @Nullable String wifiMacAddress, @Nullable String iaId3, @NotNull String platform, @Nullable Boolean requireSiglist, @Nullable NameValuePair[] pid) {
        Intrinsics.checkNotNullParameter(publicSigningKey, "publicSigningKey");
        Intrinsics.checkNotNullParameter(publicEncryptionKey, "publicEncryptionKey");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(platform, AnalyticsAttribute.APPLICATION_PLATFORM_ATTRIBUTE);
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = f8770470047004700470;
        if (((i + i2) * i) % i3 != f8780470047004700470) {
            if ((i * (i2 + i)) % i3 != 0) {
                f879047004700470 = 13;
                f8780470047004700470 = 36;
            }
            f879047004700470 = 76;
            f8780470047004700470 = 25;
        }
        return new RegistrationAppObjData(type, publicSigningKey, publicEncryptionKey, accountGUID, status, broadcastSupported, supportsRegResponse, sdkVersion, wifiMacAddress, iaId3, platform, requireSiglist, pid);
    }

    public boolean equals(@Nullable Object other) {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 12;
            f8780470047004700470 = m1279047004700470();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegistrationAppObjData)) {
            return false;
        }
        RegistrationAppObjData registrationAppObjData = (RegistrationAppObjData) other;
        if (!Intrinsics.areEqual(getType(), registrationAppObjData.getType()) || !Intrinsics.areEqual(this.publicSigningKey, registrationAppObjData.publicSigningKey) || !Intrinsics.areEqual(this.publicEncryptionKey, registrationAppObjData.publicEncryptionKey) || !Intrinsics.areEqual(this.accountGUID, registrationAppObjData.accountGUID) || !Intrinsics.areEqual(this.status, registrationAppObjData.status) || !Intrinsics.areEqual(this.broadcastSupported, registrationAppObjData.broadcastSupported) || !Intrinsics.areEqual(this.supportsRegResponse, registrationAppObjData.supportsRegResponse) || !Intrinsics.areEqual(this.sdkVersion, registrationAppObjData.sdkVersion) || !Intrinsics.areEqual(this.wifiMacAddress, registrationAppObjData.wifiMacAddress)) {
            return false;
        }
        String str = this.iaId3;
        int i2 = f879047004700470;
        if ((i2 * (f880047004700470 + i2)) % m12780470047004700470() != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 95;
        }
        return Intrinsics.areEqual(str, registrationAppObjData.iaId3) && Intrinsics.areEqual(this.platform, registrationAppObjData.platform) && Intrinsics.areEqual(this.requireSiglist, registrationAppObjData.requireSiglist) && Intrinsics.areEqual(this.pid, registrationAppObjData.pid);
    }

    @Nullable
    public final String getAccountGUID() {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 46;
        }
        String str = this.accountGUID;
        if (((f879047004700470 + m12800470()) * f879047004700470) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 55;
        }
        return str;
    }

    @Nullable
    public final Boolean getBroadcastSupported() {
        if (((m1279047004700470() + f880047004700470) * m1279047004700470()) % f8770470047004700470 != m127704700470047004700470()) {
            int iM1279047004700470 = m1279047004700470();
            f879047004700470 = iM1279047004700470;
            f8780470047004700470 = 46;
            if (((iM1279047004700470 + m12800470()) * f879047004700470) % f8770470047004700470 != f8780470047004700470) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = 62;
            }
        }
        return this.broadcastSupported;
    }

    @Nullable
    public final String getIaId3() {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        return this.iaId3;
    }

    @Nullable
    public final NameValuePair[] getPid() {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 2;
            f8780470047004700470 = m1279047004700470();
        }
        if (((m1279047004700470() + m12800470()) * m1279047004700470()) % f8770470047004700470 != m127704700470047004700470()) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        return this.pid;
    }

    @NotNull
    public final String getPlatform() {
        String str = this.platform;
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            if (((m1279047004700470() + m12800470()) * m1279047004700470()) % f8770470047004700470 != f8780470047004700470) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = m1279047004700470();
            }
            f8780470047004700470 = 95;
        }
        return str;
    }

    @NotNull
    public final String getPublicEncryptionKey() {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 20;
        }
        String str = this.publicEncryptionKey;
        int i2 = f879047004700470;
        if ((i2 * (f880047004700470 + i2)) % f8770470047004700470 != 0) {
            f879047004700470 = 14;
            f8780470047004700470 = m1279047004700470();
        }
        return str;
    }

    @NotNull
    public final String getPublicSigningKey() {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = 52;
            f8780470047004700470 = m1279047004700470();
        }
        String str = this.publicSigningKey;
        int i2 = f879047004700470;
        if (((f880047004700470 + i2) * i2) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 5;
            f8780470047004700470 = 92;
        }
        return str;
    }

    @Nullable
    public final Boolean getRequireSiglist() {
        Boolean bool = this.requireSiglist;
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        return bool;
    }

    @NotNull
    public final String getSdkVersion() {
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = f8770470047004700470;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f8780470047004700470) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = m1279047004700470();
            }
            f879047004700470 = 53;
            f8780470047004700470 = m1279047004700470();
        }
        return this.sdkVersion;
    }

    @Nullable
    public final String getStatus() {
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = i * (i + i2);
        int i4 = f8770470047004700470;
        if (i3 % i4 != 0) {
            f879047004700470 = 97;
            f8780470047004700470 = 35;
        }
        String str = this.status;
        int i5 = f879047004700470;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f879047004700470 = 98;
            f8780470047004700470 = m1279047004700470();
        }
        return str;
    }

    @Nullable
    public final Boolean getSupportsRegResponse() {
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = (i + i2) * i;
        int i4 = f8770470047004700470;
        if (i3 % i4 != f8780470047004700470) {
            f879047004700470 = 34;
            f8780470047004700470 = 5;
            if (((i2 + 34) * 34) % i4 != 5) {
                f879047004700470 = 94;
                f8780470047004700470 = 79;
            }
        }
        return this.supportsRegResponse;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    @Nullable
    public String getType() {
        String str = this.type;
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = f8770470047004700470;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f8780470047004700470) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = 88;
            }
            f879047004700470 = 71;
            f880047004700470 = m1279047004700470();
        }
        return str;
    }

    @Nullable
    public final String getWifiMacAddress() {
        String str = this.wifiMacAddress;
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = 14;
            f8780470047004700470 = 41;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = (((((getType() == null ? 0 : getType().hashCode()) * 31) + this.publicSigningKey.hashCode()) * 31) + this.publicEncryptionKey.hashCode()) * 31;
        String str = this.accountGUID;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.broadcastSupported;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.supportsRegResponse;
        int iHashCode7 = (((iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.sdkVersion.hashCode()) * 31;
        String str3 = this.wifiMacAddress;
        if (str3 == null) {
            int i = f879047004700470;
            if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
                f879047004700470 = m1279047004700470();
                f8780470047004700470 = 74;
            }
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        int i2 = (iHashCode7 + iHashCode) * 31;
        String str4 = this.iaId3;
        int iHashCode8 = (((i2 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.platform.hashCode()) * 31;
        Boolean bool3 = this.requireSiglist;
        if (bool3 == null) {
            int i3 = f879047004700470;
            if (((f880047004700470 + i3) * i3) % m12780470047004700470() != f8780470047004700470) {
                f879047004700470 = 79;
                f8780470047004700470 = m1279047004700470();
            }
            iHashCode2 = 0;
        } else {
            iHashCode2 = bool3.hashCode();
        }
        int i4 = (iHashCode8 + iHashCode2) * 31;
        NameValuePair[] nameValuePairArr = this.pid;
        return i4 + (nameValuePairArr != null ? Arrays.hashCode(nameValuePairArr) : 0);
    }

    public final void setAccountGUID(@Nullable String str) {
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = f8770470047004700470;
        if (((i + i2) * i) % i3 != f8780470047004700470) {
            if ((i * (i2 + i)) % i3 != 0) {
                f879047004700470 = 79;
                f8780470047004700470 = 49;
            }
            f879047004700470 = 46;
            f8780470047004700470 = 0;
        }
        this.accountGUID = str;
    }

    public final void setBroadcastSupported(@Nullable Boolean bool) {
        if (((f879047004700470 + m12800470()) * f879047004700470) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            int iM1279047004700470 = m1279047004700470();
            int i = f879047004700470;
            if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
                f879047004700470 = 58;
                f8780470047004700470 = m1279047004700470();
            }
            f8780470047004700470 = iM1279047004700470;
        }
        this.broadcastSupported = bool;
    }

    public final void setIaId3(@Nullable String str) {
        if (((m1279047004700470() + f880047004700470) * m1279047004700470()) % m12780470047004700470() != f8780470047004700470) {
            f879047004700470 = 23;
            f8780470047004700470 = m1279047004700470();
        }
        this.iaId3 = str;
    }

    public final void setPid(@Nullable NameValuePair[] nameValuePairArr) {
        int i = f879047004700470;
        int iM12800470 = i * (m12800470() + i);
        int i2 = f8770470047004700470;
        if (iM12800470 % i2 != 0) {
            f879047004700470 = 2;
            f8780470047004700470 = 32;
        }
        int i3 = f879047004700470;
        if ((i3 * (f880047004700470 + i3)) % i2 != 0) {
            f879047004700470 = 77;
            f8780470047004700470 = m1279047004700470();
        }
        this.pid = nameValuePairArr;
    }

    public final void setPlatform(@NotNull String str) {
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = i + i2;
        if (((i2 + i) * i) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        if ((i3 * i) % m12780470047004700470() != f8780470047004700470) {
            f879047004700470 = 88;
            f8780470047004700470 = m1279047004700470();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform = str;
    }

    public final void setPublicEncryptionKey(@NotNull String str) {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = 10;
            f8780470047004700470 = m1279047004700470();
            int i2 = f879047004700470;
            if (((f880047004700470 + i2) * i2) % m12780470047004700470() != f8780470047004700470) {
                f879047004700470 = 63;
                f8780470047004700470 = 86;
            }
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publicEncryptionKey = str;
    }

    public final void setPublicSigningKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % m12780470047004700470() != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        int i2 = f879047004700470;
        if (((f880047004700470 + i2) * i2) % f8770470047004700470 != m127704700470047004700470()) {
            f879047004700470 = 45;
            f8780470047004700470 = m1279047004700470();
        }
        this.publicSigningKey = str;
    }

    public final void setRequireSiglist(@Nullable Boolean bool) {
        int i = f879047004700470;
        int i2 = f880047004700470;
        int i3 = f8770470047004700470;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f8780470047004700470;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f879047004700470 = 39;
                f8780470047004700470 = m1279047004700470();
            }
            f879047004700470 = 71;
            f8780470047004700470 = m1279047004700470();
        }
        this.requireSiglist = bool;
    }

    public final void setSdkVersion(@NotNull String str) {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != f8780470047004700470) {
            f879047004700470 = 12;
            f8780470047004700470 = m1279047004700470();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i2 = f879047004700470;
        if ((i2 * (f880047004700470 + i2)) % f8770470047004700470 != 0) {
            f879047004700470 = 93;
            f8780470047004700470 = m1279047004700470();
        }
        this.sdkVersion = str;
    }

    public final void setStatus(@Nullable String str) {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % m12780470047004700470() != f8780470047004700470) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 43;
        }
        int i2 = f879047004700470;
        if ((i2 * (f880047004700470 + i2)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = m1279047004700470();
        }
        this.status = str;
    }

    public final void setSupportsRegResponse(@Nullable Boolean bool) {
        int i = f879047004700470;
        if (((f880047004700470 + i) * i) % f8770470047004700470 != m127704700470047004700470()) {
            f879047004700470 = 35;
            f8780470047004700470 = 73;
        }
        this.supportsRegResponse = bool;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    public void setType(@Nullable String str) {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = m1279047004700470();
            f8780470047004700470 = 55;
        }
        if (((m1279047004700470() + f880047004700470) * m1279047004700470()) % m12780470047004700470() != f8780470047004700470) {
            f879047004700470 = 31;
            f8780470047004700470 = m1279047004700470();
        }
        this.type = str;
    }

    public final void setWifiMacAddress(@Nullable String str) {
        int i = f879047004700470;
        if ((i * (f880047004700470 + i)) % f8770470047004700470 != 0) {
            f879047004700470 = 64;
            f8780470047004700470 = m1279047004700470();
            int i2 = f879047004700470;
            if (((f880047004700470 + i2) * i2) % f8770470047004700470 != m127704700470047004700470()) {
                f879047004700470 = 29;
                f8780470047004700470 = m1279047004700470();
            }
        }
        this.wifiMacAddress = str;
    }

    @NotNull
    public String toString() {
        String type = getType();
        int iM1279047004700470 = (m1279047004700470() + f880047004700470) * m1279047004700470();
        int i = f8770470047004700470;
        if (iM1279047004700470 % i != f8780470047004700470) {
            f879047004700470 = 17;
            f8780470047004700470 = 89;
            if ((17 * (f880047004700470 + 17)) % i != 0) {
                f879047004700470 = 49;
                f8780470047004700470 = m1279047004700470();
            }
        }
        return "RegistrationAppObjData(type=" + type + ", publicSigningKey=" + this.publicSigningKey + ", publicEncryptionKey=" + this.publicEncryptionKey + ", accountGUID=" + this.accountGUID + ", status=" + this.status + ", broadcastSupported=" + this.broadcastSupported + ", supportsRegResponse=" + this.supportsRegResponse + ", sdkVersion=" + this.sdkVersion + ", wifiMacAddress=" + this.wifiMacAddress + ", iaId3=" + this.iaId3 + ", platform=" + this.platform + ", requireSiglist=" + this.requireSiglist + ", pid=" + Arrays.toString(this.pid) + ")";
    }

    public /* synthetic */ RegistrationAppObjData(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, Boolean bool3, NameValuePair[] nameValuePairArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "registration" : str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "new" : str5, (i & 32) != 0 ? Boolean.FALSE : bool, (i & 64) != 0 ? Boolean.FALSE : bool2, str6, (i & 256) != 0 ? "02:00:00:00:00:00" : str7, (i & 512) != 0 ? null : str8, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? "Android" : str9, (i & 2048) != 0 ? Boolean.FALSE : bool3, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? null : nameValuePairArr);
    }
}
