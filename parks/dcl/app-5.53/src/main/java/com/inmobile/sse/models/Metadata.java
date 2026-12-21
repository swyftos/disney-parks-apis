package com.inmobile.sse.models;

import com.google.gson.annotations.SerializedName;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.twilio.voice.EventKeys;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b%\b\u0010\u0018\u00002\u00020\u0001B§\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012¢\u0006\u0002\u0010\u0014R&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001dR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001dR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R&\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u0010!R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001dR \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001d¨\u00067"}, d2 = {"Lcom/inmobile/sse/models/Metadata;", "", AnalyticsAttribute.APP_ID_ATTRIBUTE, "", "build_protection", "emulator_score", "", "emulator_name", EventKeys.SDK_VERSION_KEY, "inauthenticate_sdk_version", "pid", "", "Lcom/inmobile/sse/models/NameValuePair;", "device_info", "transactionId", "instructionSetImpact", "Lcom/inmobile/sse/models/DisabledLogs;", "localLogConfig", "", "apiStats", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/inmobile/sse/models/NameValuePair;[Lcom/inmobile/sse/models/NameValuePair;Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Ljava/util/List;Ljava/util/List;)V", "getApiStats", "()Ljava/util/List;", "setApiStats", "(Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "getBuild_protection", "setBuild_protection", "(Ljava/lang/String;)V", "getDevice_info", "()[Lcom/inmobile/sse/models/NameValuePair;", "setDevice_info", "([Lcom/inmobile/sse/models/NameValuePair;)V", "[Lcom/inmobile/sse/models/NameValuePair;", "getEmulator_name", "setEmulator_name", "getEmulator_score", "()I", "setEmulator_score", "(I)V", "getInauthenticate_sdk_version", "setInauthenticate_sdk_version", "getInstructionSetImpact", "()Lcom/inmobile/sse/models/DisabledLogs;", "setInstructionSetImpact", "(Lcom/inmobile/sse/models/DisabledLogs;)V", "getLocalLogConfig", "setLocalLogConfig", "getPid", "setPid", "getSdk_version", "setSdk_version", "getTransactionId", "setTransactionId", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Metadata {

    /* JADX INFO: renamed from: ѝ045Dѝѝѝ045Dѝ, reason: contains not printable characters */
    public static int f735045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045D045Dѝ045Dѝ, reason: contains not printable characters */
    public static int f736045D045D045D = 2;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝ045Dѝ, reason: contains not printable characters */
    public static int f737045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝѝ045Dѝ, reason: contains not printable characters */
    public static int f738045D = 24;

    @SerializedName("api_stats")
    private List<NameValuePair> apiStats;

    @SerializedName("app_sku")
    private final String appId;

    @SerializedName("build_protection")
    private String build_protection;

    @SerializedName("device_info")
    private NameValuePair[] device_info;

    @SerializedName("emulator_name")
    private String emulator_name;

    @SerializedName("emulator_score")
    private int emulator_score;

    @SerializedName("inauthenticate_sdk_version")
    private String inauthenticate_sdk_version;

    @SerializedName("instruction_set_impact")
    private DisabledLogs instructionSetImpact;

    @SerializedName("local_log_config")
    private List<String> localLogConfig;

    @SerializedName("pid")
    private NameValuePair[] pid;

    @SerializedName(EventKeys.SDK_VERSION_KEY)
    private String sdk_version;

    @SerializedName("transaction_id")
    private String transactionId;

    public Metadata(String str, String str2, int i, String str3, String str4, String str5, NameValuePair[] nameValuePairArr, NameValuePair[] nameValuePairArr2, String str6, DisabledLogs disabledLogs, List<String> list, List<NameValuePair> list2) {
        Intrinsics.checkNotNullParameter(str4, EventKeys.SDK_VERSION_KEY);
        this.appId = str;
        this.build_protection = str2;
        this.emulator_score = i;
        this.emulator_name = str3;
        this.sdk_version = str4;
        this.inauthenticate_sdk_version = str5;
        this.pid = nameValuePairArr;
        this.device_info = nameValuePairArr2;
        this.transactionId = str6;
        this.instructionSetImpact = disabledLogs;
        this.localLogConfig = list;
        this.apiStats = list2;
    }

    public /* synthetic */ Metadata(String str, String str2, int i, String str3, String str4, String str5, NameValuePair[] nameValuePairArr, NameValuePair[] nameValuePairArr2, String str6, DisabledLogs disabledLogs, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str3, str4, (i2 & 32) != 0 ? MMEConstants.INAUTHENTICATE_SDK_VERSION : str5, (i2 & 64) != 0 ? null : nameValuePairArr, (i2 & 128) != 0 ? null : nameValuePairArr2, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : disabledLogs, (i2 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : list, (i2 & 2048) != 0 ? null : list2);
    }

    /* JADX INFO: renamed from: ѝ045D045D045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m842045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝѝ045Dѝ, reason: contains not printable characters */
    public static int m843045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m844045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m845045D045D() {
        return 33;
    }

    public final List<NameValuePair> getApiStats() {
        int i = f738045D;
        if (((f737045D045D + i) * i) % m843045D045D045D() != f735045D045D) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        return this.apiStats;
    }

    public final String getAppId() {
        int i = f738045D;
        if (((f737045D045D + i) * i) % m843045D045D045D() != f735045D045D) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        return this.appId;
    }

    public final String getBuild_protection() {
        int i = f738045D;
        if ((i * (m842045D045D045D045D() + i)) % f736045D045D045D != 0) {
            f738045D = m845045D045D();
            f735045D045D = 16;
        }
        return this.build_protection;
    }

    public final NameValuePair[] getDevice_info() {
        int i = f738045D;
        if (((f737045D045D + i) * i) % f736045D045D045D != f735045D045D) {
            f738045D = 19;
            f735045D045D = 46;
        }
        return this.device_info;
    }

    public final String getEmulator_name() {
        String str = this.emulator_name;
        int iM845045D045D = m845045D045D();
        int i = f737045D045D;
        int i2 = iM845045D045D + i;
        int i3 = f738045D;
        if ((i3 * (i + i3)) % f736045D045D045D != 0) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        if ((i2 * m845045D045D()) % f736045D045D045D != m844045D045D045D()) {
            f738045D = 35;
            f735045D045D = 43;
        }
        return str;
    }

    public final int getEmulator_score() {
        return this.emulator_score;
    }

    public final String getInauthenticate_sdk_version() {
        int i = f738045D;
        if ((i * (f737045D045D + i)) % f736045D045D045D != 0) {
            f738045D = 95;
            f735045D045D = m845045D045D();
        }
        String str = this.inauthenticate_sdk_version;
        int i2 = f738045D;
        if (((f737045D045D + i2) * i2) % f736045D045D045D != m844045D045D045D()) {
            f738045D = 4;
            f735045D045D = m845045D045D();
        }
        return str;
    }

    public final DisabledLogs getInstructionSetImpact() {
        DisabledLogs disabledLogs = this.instructionSetImpact;
        if (((m845045D045D() + f737045D045D) * m845045D045D()) % f736045D045D045D != f735045D045D) {
            f738045D = 2;
            f735045D045D = 47;
        }
        return disabledLogs;
    }

    public final List<String> getLocalLogConfig() {
        if (((f738045D + m842045D045D045D045D()) * f738045D) % f736045D045D045D != f735045D045D) {
            f738045D = 31;
            f735045D045D = m845045D045D();
        }
        return this.localLogConfig;
    }

    public final NameValuePair[] getPid() {
        int i = f738045D;
        int i2 = f737045D045D;
        int i3 = f736045D045D045D;
        int i4 = ((i + i2) * i) % i3;
        if (((i2 + i) * i) % i3 != m844045D045D045D()) {
            f738045D = 80;
            f735045D045D = m845045D045D();
        }
        if (i4 != f735045D045D) {
            f738045D = m845045D045D();
            f735045D045D = 63;
        }
        return this.pid;
    }

    public final String getSdk_version() {
        return this.sdk_version;
    }

    public final String getTransactionId() {
        int i = f738045D;
        if ((i * (f737045D045D + i)) % f736045D045D045D != 0) {
            f738045D = 50;
            f735045D045D = m845045D045D();
        }
        int i2 = f738045D;
        if ((i2 * (m842045D045D045D045D() + i2)) % m843045D045D045D() != 0) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        return this.transactionId;
    }

    public final void setApiStats(List<NameValuePair> list) {
        int i = f738045D;
        int i2 = f737045D045D;
        int i3 = i * (i + i2);
        int i4 = f736045D045D045D;
        if (i3 % i4 != 0) {
            f738045D = 24;
            f735045D045D = 19;
        }
        int i5 = f738045D;
        if (((i2 + i5) * i5) % i4 != f735045D045D) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        this.apiStats = list;
    }

    public final void setBuild_protection(String str) {
        this.build_protection = str;
    }

    public final void setDevice_info(NameValuePair[] nameValuePairArr) {
        int i = f738045D;
        if (((f737045D045D + i) * i) % f736045D045D045D != f735045D045D) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        this.device_info = nameValuePairArr;
    }

    public final void setEmulator_name(String str) {
        int i = f738045D;
        int i2 = i * (f737045D045D + i);
        int iM843045D045D045D = m843045D045D045D();
        if (((f738045D + m842045D045D045D045D()) * f738045D) % f736045D045D045D != f735045D045D) {
            f738045D = 57;
            f735045D045D = 43;
        }
        if (i2 % iM843045D045D045D != 0) {
            f738045D = 60;
            f735045D045D = 67;
        }
        this.emulator_name = str;
    }

    public final void setEmulator_score(int i) {
        this.emulator_score = i;
    }

    public final void setInauthenticate_sdk_version(String str) {
        int i = f738045D;
        if (((f737045D045D + i) * i) % f736045D045D045D != f735045D045D) {
            int iM845045D045D = m845045D045D();
            f738045D = iM845045D045D;
            f735045D045D = 65;
            if ((iM845045D045D * (f737045D045D + iM845045D045D)) % m843045D045D045D() != 0) {
                f738045D = m845045D045D();
                f735045D045D = m845045D045D();
            }
        }
        this.inauthenticate_sdk_version = str;
    }

    public final void setInstructionSetImpact(DisabledLogs disabledLogs) {
        int i = f738045D;
        if (((f737045D045D + i) * i) % m843045D045D045D() != f735045D045D) {
            f738045D = 99;
            f735045D045D = 26;
        }
        int i2 = f738045D;
        if (((f737045D045D + i2) * i2) % f736045D045D045D != f735045D045D) {
            f738045D = m845045D045D();
            f735045D045D = m845045D045D();
        }
        this.instructionSetImpact = disabledLogs;
    }

    public final void setLocalLogConfig(List<String> list) {
        if (((f738045D + m842045D045D045D045D()) * f738045D) % f736045D045D045D != f735045D045D) {
            f738045D = 76;
            f735045D045D = m845045D045D();
        }
        this.localLogConfig = list;
    }

    public final void setPid(NameValuePair[] nameValuePairArr) {
        this.pid = nameValuePairArr;
        int i = f738045D;
        if (((f737045D045D + i) * i) % f736045D045D045D != f735045D045D) {
            f738045D = 8;
            f735045D045D = m845045D045D();
        }
    }

    public final void setSdk_version(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdk_version = str;
        int i = f738045D;
        if (((f737045D045D + i) * i) % f736045D045D045D != f735045D045D) {
            f738045D = m845045D045D();
            int iM845045D045D = m845045D045D();
            int i2 = f738045D;
            if ((i2 * (f737045D045D + i2)) % f736045D045D045D != 0) {
                f738045D = m845045D045D();
                f735045D045D = m845045D045D();
            }
            f735045D045D = iM845045D045D;
        }
    }

    public final void setTransactionId(String str) {
        int i = f738045D;
        if ((i * (f737045D045D + i)) % f736045D045D045D != 0) {
            f738045D = m845045D045D();
            f735045D045D = 88;
        }
        int i2 = f738045D;
        if ((i2 * (f737045D045D + i2)) % f736045D045D045D != 0) {
            f738045D = 19;
            f735045D045D = 42;
        }
        this.transactionId = str;
    }
}
