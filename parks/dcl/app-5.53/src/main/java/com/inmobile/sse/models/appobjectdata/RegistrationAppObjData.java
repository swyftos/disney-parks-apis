package com.inmobile.sse.models.appobjectdata;

import com.google.gson.annotations.SerializedName;
import com.inmobile.sse.models.IAppObjectData;
import com.inmobile.sse.models.NameValuePair;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.twilio.voice.EventGroupType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0002\u0010\u0013J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0016\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010 J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¨\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R(\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017¨\u0006K"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/RegistrationAppObjData;", "Lcom/inmobile/sse/models/IAppObjectData;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "publicSigningKey", "publicEncryptionKey", "accountGUID", "status", "broadcastSupported", "", "supportsRegResponse", "sdkVersion", "wifiMacAddress", "iaId3", "platform", "requireSiglist", "pid", "", "Lcom/inmobile/sse/models/NameValuePair;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/inmobile/sse/models/NameValuePair;)V", "getAccountGUID", "()Ljava/lang/String;", "setAccountGUID", "(Ljava/lang/String;)V", "getBroadcastSupported", "()Ljava/lang/Boolean;", "setBroadcastSupported", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getIaId3", "setIaId3", "getPid", "()[Lcom/inmobile/sse/models/NameValuePair;", "setPid", "([Lcom/inmobile/sse/models/NameValuePair;)V", "[Lcom/inmobile/sse/models/NameValuePair;", "getPlatform", "setPlatform", "getPublicEncryptionKey", "setPublicEncryptionKey", "getPublicSigningKey", "setPublicSigningKey", "getRequireSiglist", "setRequireSiglist", "getSdkVersion", "setSdkVersion", "getStatus", "setStatus", "getSupportsRegResponse", "setSupportsRegResponse", "getType", "setType", "getWifiMacAddress", "setWifiMacAddress", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/inmobile/sse/models/NameValuePair;)Lcom/inmobile/sse/models/appobjectdata/RegistrationAppObjData;", "equals", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RegistrationAppObjData implements IAppObjectData {

    /* JADX INFO: renamed from: Ѱ04700470Ѱ04700470Ѱ, reason: contains not printable characters */
    public static int f8670470047004700470 = 2;

    /* JADX INFO: renamed from: Ѱ0470Ѱ047004700470Ѱ, reason: contains not printable characters */
    public static int f8680470047004700470 = 0;

    /* JADX INFO: renamed from: Ѱ0470ѰѰ04700470Ѱ, reason: contains not printable characters */
    public static int f869047004700470 = 67;

    /* JADX INFO: renamed from: ѰѰ0470Ѱ04700470Ѱ, reason: contains not printable characters */
    public static int f870047004700470 = 1;

    @SerializedName("accountGUID")
    private String accountGUID;

    @SerializedName("broadcastSupported")
    private Boolean broadcastSupported;

    @SerializedName("ia_id_3")
    private String iaId3;

    @SerializedName("pid")
    private NameValuePair[] pid;

    @SerializedName("platform")
    private String platform;

    @SerializedName("publicEncryptionKey")
    private String publicEncryptionKey;

    @SerializedName("publicSigningKey")
    private String publicSigningKey;

    @SerializedName("requireSiglist")
    private Boolean requireSiglist;

    @SerializedName("sdkVersion")
    private String sdkVersion;

    @SerializedName("status")
    private String status;

    @SerializedName("supportsRegResponse")
    private Boolean supportsRegResponse;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    private String type;

    @SerializedName("wifiMacAddress")
    private String wifiMacAddress;

    public RegistrationAppObjData(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, Boolean bool3, NameValuePair[] nameValuePairArr) {
        Intrinsics.checkNotNullParameter(str2, "publicSigningKey");
        Intrinsics.checkNotNullParameter(str3, "publicEncryptionKey");
        Intrinsics.checkNotNullParameter(str6, "sdkVersion");
        Intrinsics.checkNotNullParameter(str9, "platform");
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

    public /* synthetic */ RegistrationAppObjData(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, Boolean bool3, NameValuePair[] nameValuePairArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? EventGroupType.REGISTRATION_EVENT_GROUP : str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "new" : str5, (i & 32) != 0 ? Boolean.FALSE : bool, (i & 64) != 0 ? Boolean.FALSE : bool2, str6, (i & 256) != 0 ? "02:00:00:00:00:00" : str7, (i & 512) != 0 ? null : str8, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? "Android" : str9, (i & 2048) != 0 ? Boolean.FALSE : bool3, (i & 4096) != 0 ? null : nameValuePairArr);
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
        int i3 = f869047004700470;
        if (((f870047004700470 + i3) * i3) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        String str14 = i2 != 0 ? registrationAppObjData.status : str5;
        Boolean bool4 = (i & 32) != 0 ? registrationAppObjData.broadcastSupported : bool;
        Boolean bool5 = (i & 64) != 0 ? registrationAppObjData.supportsRegResponse : bool2;
        if ((i & 128) != 0) {
            str10 = registrationAppObjData.sdkVersion;
            int i4 = f869047004700470;
            if (((f870047004700470 + i4) * i4) % m9690470047004700470() != f8680470047004700470) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = 75;
            }
        } else {
            str10 = str6;
        }
        return registrationAppObjData.copy(str, str11, str12, str13, str14, bool4, bool5, str10, (i & 256) != 0 ? registrationAppObjData.wifiMacAddress : str7, (i & 512) != 0 ? registrationAppObjData.iaId3 : str8, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? registrationAppObjData.platform : str9, (i & 2048) != 0 ? registrationAppObjData.requireSiglist : bool3, (i & 4096) != 0 ? registrationAppObjData.pid : nameValuePairArr);
    }

    /* JADX INFO: renamed from: Ѱ04700470047004700470Ѱ, reason: contains not printable characters */
    public static int m96804700470047004700470() {
        return 0;
    }

    /* JADX INFO: renamed from: ѰѰ0470047004700470Ѱ, reason: contains not printable characters */
    public static int m9690470047004700470() {
        return 2;
    }

    /* JADX INFO: renamed from: ѰѰѰ047004700470Ѱ, reason: contains not printable characters */
    public static int m970047004700470() {
        return 25;
    }

    /* JADX INFO: renamed from: ѰѰѰѰѰѰ0470, reason: contains not printable characters */
    public static int m9710470() {
        return 1;
    }

    public final String component1() {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 89;
            f8680470047004700470 = m970047004700470();
        }
        int i2 = f869047004700470;
        if ((i2 * (f870047004700470 + i2)) % m9690470047004700470() != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        return getType();
    }

    public final String component10() {
        String str = this.iaId3;
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            int iM970047004700470 = m970047004700470();
            f869047004700470 = iM970047004700470;
            f8680470047004700470 = 96;
            if ((iM970047004700470 * (f870047004700470 + iM970047004700470)) % f8670470047004700470 != 0) {
                f869047004700470 = 88;
                f8680470047004700470 = 38;
            }
        }
        return str;
    }

    public final String component11() {
        String str = this.platform;
        int iM9710470 = f869047004700470 + m9710470();
        int i = f869047004700470;
        int i2 = f8670470047004700470;
        if ((iM9710470 * i) % i2 != f8680470047004700470) {
            if ((i * (f870047004700470 + i)) % i2 != 0) {
                f869047004700470 = 24;
                f8680470047004700470 = 59;
            }
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 52;
        }
        return str;
    }

    public final Boolean component12() {
        int i = f869047004700470;
        if (((m970047004700470() + f870047004700470) * m970047004700470()) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 10;
            f8680470047004700470 = m970047004700470();
        }
        if (((i + f870047004700470) * f869047004700470) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 9;
        }
        return this.requireSiglist;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final NameValuePair[] getPid() {
        return this.pid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPublicSigningKey() {
        return this.publicSigningKey;
    }

    public final String component3() {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % m9690470047004700470() != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        String str = this.publicEncryptionKey;
        int i2 = f869047004700470;
        if ((i2 * (f870047004700470 + i2)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        return str;
    }

    public final String component4() {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 82;
            f8680470047004700470 = 19;
        }
        return this.accountGUID;
    }

    public final String component5() {
        String str = this.status;
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = i + i2;
        if (((i2 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 73;
            f8680470047004700470 = m970047004700470();
        }
        if ((i3 * f869047004700470) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 48;
        }
        return str;
    }

    public final Boolean component6() {
        Boolean bool = this.broadcastSupported;
        int iM9710470 = f869047004700470 + m9710470();
        int i = f869047004700470;
        int i2 = f8670470047004700470;
        if ((iM9710470 * i) % i2 != f8680470047004700470) {
            if ((i * (f870047004700470 + i)) % i2 != 0) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = m970047004700470();
            }
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 6;
        }
        return bool;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSupportsRegResponse() {
        return this.supportsRegResponse;
    }

    public final String component8() {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            int iM970047004700470 = m970047004700470();
            f869047004700470 = iM970047004700470;
            f8680470047004700470 = 35;
            if ((iM970047004700470 * (f870047004700470 + iM970047004700470)) % f8670470047004700470 != 0) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = m970047004700470();
            }
        }
        return this.sdkVersion;
    }

    public final String component9() {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = 29;
            f8680470047004700470 = 3;
        }
        return this.wifiMacAddress;
    }

    public final RegistrationAppObjData copy(String type, String publicSigningKey, String publicEncryptionKey, String accountGUID, String status, Boolean broadcastSupported, Boolean supportsRegResponse, String sdkVersion, String wifiMacAddress, String iaId3, String platform, Boolean requireSiglist, NameValuePair[] pid) {
        Intrinsics.checkNotNullParameter(publicSigningKey, "publicSigningKey");
        Intrinsics.checkNotNullParameter(publicEncryptionKey, "publicEncryptionKey");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = f8670470047004700470;
        if (((i + i2) * i) % i3 != f8680470047004700470) {
            if ((i * (i2 + i)) % i3 != 0) {
                f869047004700470 = 13;
                f8680470047004700470 = 36;
            }
            f869047004700470 = 76;
            f8680470047004700470 = 25;
        }
        return new RegistrationAppObjData(type, publicSigningKey, publicEncryptionKey, accountGUID, status, broadcastSupported, supportsRegResponse, sdkVersion, wifiMacAddress, iaId3, platform, requireSiglist, pid);
    }

    public boolean equals(Object other) {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 12;
            f8680470047004700470 = m970047004700470();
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
        int i2 = f869047004700470;
        if ((i2 * (f870047004700470 + i2)) % m9690470047004700470() != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 95;
        }
        return Intrinsics.areEqual(str, registrationAppObjData.iaId3) && Intrinsics.areEqual(this.platform, registrationAppObjData.platform) && Intrinsics.areEqual(this.requireSiglist, registrationAppObjData.requireSiglist) && Intrinsics.areEqual(this.pid, registrationAppObjData.pid);
    }

    public final String getAccountGUID() {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 46;
        }
        String str = this.accountGUID;
        if (((f869047004700470 + m9710470()) * f869047004700470) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 55;
        }
        return str;
    }

    public final Boolean getBroadcastSupported() {
        if (((m970047004700470() + f870047004700470) * m970047004700470()) % f8670470047004700470 != m96804700470047004700470()) {
            int iM970047004700470 = m970047004700470();
            f869047004700470 = iM970047004700470;
            f8680470047004700470 = 46;
            if (((iM970047004700470 + m9710470()) * f869047004700470) % f8670470047004700470 != f8680470047004700470) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = 62;
            }
        }
        return this.broadcastSupported;
    }

    public final String getIaId3() {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        return this.iaId3;
    }

    public final NameValuePair[] getPid() {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 2;
            f8680470047004700470 = m970047004700470();
        }
        if (((m970047004700470() + m9710470()) * m970047004700470()) % f8670470047004700470 != m96804700470047004700470()) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        return this.pid;
    }

    public final String getPlatform() {
        String str = this.platform;
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            if (((m970047004700470() + m9710470()) * m970047004700470()) % f8670470047004700470 != f8680470047004700470) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = m970047004700470();
            }
            f8680470047004700470 = 95;
        }
        return str;
    }

    public final String getPublicEncryptionKey() {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 20;
        }
        String str = this.publicEncryptionKey;
        int i2 = f869047004700470;
        if ((i2 * (f870047004700470 + i2)) % f8670470047004700470 != 0) {
            f869047004700470 = 14;
            f8680470047004700470 = m970047004700470();
        }
        return str;
    }

    public final String getPublicSigningKey() {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = 52;
            f8680470047004700470 = m970047004700470();
        }
        String str = this.publicSigningKey;
        int i2 = f869047004700470;
        if (((f870047004700470 + i2) * i2) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 5;
            f8680470047004700470 = 92;
        }
        return str;
    }

    public final Boolean getRequireSiglist() {
        Boolean bool = this.requireSiglist;
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        return bool;
    }

    public final String getSdkVersion() {
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = f8670470047004700470;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f8680470047004700470) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = m970047004700470();
            }
            f869047004700470 = 53;
            f8680470047004700470 = m970047004700470();
        }
        return this.sdkVersion;
    }

    public final String getStatus() {
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = i * (i + i2);
        int i4 = f8670470047004700470;
        if (i3 % i4 != 0) {
            f869047004700470 = 97;
            f8680470047004700470 = 35;
        }
        String str = this.status;
        int i5 = f869047004700470;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f869047004700470 = 98;
            f8680470047004700470 = m970047004700470();
        }
        return str;
    }

    public final Boolean getSupportsRegResponse() {
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = (i + i2) * i;
        int i4 = f8670470047004700470;
        if (i3 % i4 != f8680470047004700470) {
            f869047004700470 = 34;
            f8680470047004700470 = 5;
            if (((i2 + 34) * 34) % i4 != 5) {
                f869047004700470 = 94;
                f8680470047004700470 = 79;
            }
        }
        return this.supportsRegResponse;
    }

    @Override // com.inmobile.sse.models.IAppObjectData
    public String getType() {
        String str = this.type;
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = f8670470047004700470;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != f8680470047004700470) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = 88;
            }
            f869047004700470 = 71;
            f870047004700470 = m970047004700470();
        }
        return str;
    }

    public final String getWifiMacAddress() {
        String str = this.wifiMacAddress;
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = 14;
            f8680470047004700470 = 41;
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
            int i = f869047004700470;
            if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
                f869047004700470 = m970047004700470();
                f8680470047004700470 = 74;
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
            int i3 = f869047004700470;
            if (((f870047004700470 + i3) * i3) % m9690470047004700470() != f8680470047004700470) {
                f869047004700470 = 79;
                f8680470047004700470 = m970047004700470();
            }
            iHashCode2 = 0;
        } else {
            iHashCode2 = bool3.hashCode();
        }
        int i4 = (iHashCode8 + iHashCode2) * 31;
        NameValuePair[] nameValuePairArr = this.pid;
        return i4 + (nameValuePairArr != null ? Arrays.hashCode(nameValuePairArr) : 0);
    }

    public final void setAccountGUID(String str) {
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = f8670470047004700470;
        if (((i + i2) * i) % i3 != f8680470047004700470) {
            if ((i * (i2 + i)) % i3 != 0) {
                f869047004700470 = 79;
                f8680470047004700470 = 49;
            }
            f869047004700470 = 46;
            f8680470047004700470 = 0;
        }
        this.accountGUID = str;
    }

    public final void setBroadcastSupported(Boolean bool) {
        if (((f869047004700470 + m9710470()) * f869047004700470) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            int iM970047004700470 = m970047004700470();
            int i = f869047004700470;
            if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
                f869047004700470 = 58;
                f8680470047004700470 = m970047004700470();
            }
            f8680470047004700470 = iM970047004700470;
        }
        this.broadcastSupported = bool;
    }

    public final void setIaId3(String str) {
        if (((m970047004700470() + f870047004700470) * m970047004700470()) % m9690470047004700470() != f8680470047004700470) {
            f869047004700470 = 23;
            f8680470047004700470 = m970047004700470();
        }
        this.iaId3 = str;
    }

    public final void setPid(NameValuePair[] nameValuePairArr) {
        int i = f869047004700470;
        int iM9710470 = i * (m9710470() + i);
        int i2 = f8670470047004700470;
        if (iM9710470 % i2 != 0) {
            f869047004700470 = 2;
            f8680470047004700470 = 32;
        }
        int i3 = f869047004700470;
        if ((i3 * (f870047004700470 + i3)) % i2 != 0) {
            f869047004700470 = 77;
            f8680470047004700470 = m970047004700470();
        }
        this.pid = nameValuePairArr;
    }

    public final void setPlatform(String str) {
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = i + i2;
        if (((i2 + i) * i) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        if ((i3 * i) % m9690470047004700470() != f8680470047004700470) {
            f869047004700470 = 88;
            f8680470047004700470 = m970047004700470();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform = str;
    }

    public final void setPublicEncryptionKey(String str) {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = 10;
            f8680470047004700470 = m970047004700470();
            int i2 = f869047004700470;
            if (((f870047004700470 + i2) * i2) % m9690470047004700470() != f8680470047004700470) {
                f869047004700470 = 63;
                f8680470047004700470 = 86;
            }
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publicEncryptionKey = str;
    }

    public final void setPublicSigningKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % m9690470047004700470() != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        int i2 = f869047004700470;
        if (((f870047004700470 + i2) * i2) % f8670470047004700470 != m96804700470047004700470()) {
            f869047004700470 = 45;
            f8680470047004700470 = m970047004700470();
        }
        this.publicSigningKey = str;
    }

    public final void setRequireSiglist(Boolean bool) {
        int i = f869047004700470;
        int i2 = f870047004700470;
        int i3 = f8670470047004700470;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f8680470047004700470;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f869047004700470 = 39;
                f8680470047004700470 = m970047004700470();
            }
            f869047004700470 = 71;
            f8680470047004700470 = m970047004700470();
        }
        this.requireSiglist = bool;
    }

    public final void setSdkVersion(String str) {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != f8680470047004700470) {
            f869047004700470 = 12;
            f8680470047004700470 = m970047004700470();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i2 = f869047004700470;
        if ((i2 * (f870047004700470 + i2)) % f8670470047004700470 != 0) {
            f869047004700470 = 93;
            f8680470047004700470 = m970047004700470();
        }
        this.sdkVersion = str;
    }

    public final void setStatus(String str) {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % m9690470047004700470() != f8680470047004700470) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 43;
        }
        int i2 = f869047004700470;
        if ((i2 * (f870047004700470 + i2)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = m970047004700470();
        }
        this.status = str;
    }

    public final void setSupportsRegResponse(Boolean bool) {
        int i = f869047004700470;
        if (((f870047004700470 + i) * i) % f8670470047004700470 != m96804700470047004700470()) {
            f869047004700470 = 35;
            f8680470047004700470 = 73;
        }
        this.supportsRegResponse = bool;
    }

    @Override // com.inmobile.sse.models.IAppObjectData
    public void setType(String str) {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = m970047004700470();
            f8680470047004700470 = 55;
        }
        if (((m970047004700470() + f870047004700470) * m970047004700470()) % m9690470047004700470() != f8680470047004700470) {
            f869047004700470 = 31;
            f8680470047004700470 = m970047004700470();
        }
        this.type = str;
    }

    public final void setWifiMacAddress(String str) {
        int i = f869047004700470;
        if ((i * (f870047004700470 + i)) % f8670470047004700470 != 0) {
            f869047004700470 = 64;
            f8680470047004700470 = m970047004700470();
            int i2 = f869047004700470;
            if (((f870047004700470 + i2) * i2) % f8670470047004700470 != m96804700470047004700470()) {
                f869047004700470 = 29;
                f8680470047004700470 = m970047004700470();
            }
        }
        this.wifiMacAddress = str;
    }

    public String toString() {
        String type = getType();
        int iM970047004700470 = (m970047004700470() + f870047004700470) * m970047004700470();
        int i = f8670470047004700470;
        if (iM970047004700470 % i != f8680470047004700470) {
            f869047004700470 = 17;
            f8680470047004700470 = 89;
            if ((17 * (f870047004700470 + 17)) % i != 0) {
                f869047004700470 = 49;
                f8680470047004700470 = m970047004700470();
            }
        }
        return "RegistrationAppObjData(type=" + type + ", publicSigningKey=" + this.publicSigningKey + ", publicEncryptionKey=" + this.publicEncryptionKey + ", accountGUID=" + this.accountGUID + ", status=" + this.status + ", broadcastSupported=" + this.broadcastSupported + ", supportsRegResponse=" + this.supportsRegResponse + ", sdkVersion=" + this.sdkVersion + ", wifiMacAddress=" + this.wifiMacAddress + ", iaId3=" + this.iaId3 + ", platform=" + this.platform + ", requireSiglist=" + this.requireSiglist + ", pid=" + Arrays.toString(this.pid) + ")";
    }
}
