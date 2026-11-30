package com.coroutines.sse.models;

import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b%\b\u0010\u0018\u00002\u00020\u0001B§\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012¢\u0006\u0002\u0010\u0014R&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001dR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001dR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R&\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b1\u0010\u001f\"\u0004\b2\u0010!R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001dR \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001d¨\u00067"}, d2 = {"Lcom/inmobile/sse/models/Metadata;", "", AnalyticsAttribute.APP_ID_ATTRIBUTE, "", "build_protection", "emulator_score", "", "emulator_name", "sdk_version", "inauthenticate_sdk_version", "pid", "", "Lcom/inmobile/sse/models/NameValuePair;", "device_info", "transactionId", "instructionSetImpact", "Lcom/inmobile/sse/models/DisabledLogs;", "localLogConfig", "", "apiStats", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/inmobile/sse/models/NameValuePair;[Lcom/inmobile/sse/models/NameValuePair;Ljava/lang/String;Lcom/inmobile/sse/models/DisabledLogs;Ljava/util/List;Ljava/util/List;)V", "getApiStats", "()Ljava/util/List;", "setApiStats", "(Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "getBuild_protection", "setBuild_protection", "(Ljava/lang/String;)V", "getDevice_info", "()[Lcom/inmobile/sse/models/NameValuePair;", "setDevice_info", "([Lcom/inmobile/sse/models/NameValuePair;)V", "[Lcom/inmobile/sse/models/NameValuePair;", "getEmulator_name", "setEmulator_name", "getEmulator_score", "()I", "setEmulator_score", "(I)V", "getInauthenticate_sdk_version", "setInauthenticate_sdk_version", "getInstructionSetImpact", "()Lcom/inmobile/sse/models/DisabledLogs;", "setInstructionSetImpact", "(Lcom/inmobile/sse/models/DisabledLogs;)V", "getLocalLogConfig", "setLocalLogConfig", "getPid", "setPid", "getSdk_version", "setSdk_version", "getTransactionId", "setTransactionId", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Metadata {

    /* JADX INFO: renamed from: ѝ045Dѝѝѝ045Dѝ, reason: contains not printable characters */
    public static int f745045D045D = 0;

    /* JADX INFO: renamed from: ѝѝ045D045Dѝ045Dѝ, reason: contains not printable characters */
    public static int f746045D045D045D = 2;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝ045Dѝ, reason: contains not printable characters */
    public static int f747045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝѝѝ045Dѝ, reason: contains not printable characters */
    public static int f748045D = 24;

    @SerializedName("api_stats")
    @Nullable
    private List<NameValuePair> apiStats;

    @SerializedName("app_sku")
    @Nullable
    private final String appId;

    @SerializedName("build_protection")
    @Nullable
    private String build_protection;

    @SerializedName("device_info")
    @Nullable
    private NameValuePair[] device_info;

    @SerializedName("emulator_name")
    @Nullable
    private String emulator_name;

    @SerializedName("emulator_score")
    private int emulator_score;

    @SerializedName("inauthenticate_sdk_version")
    @Nullable
    private String inauthenticate_sdk_version;

    @SerializedName("instruction_set_impact")
    @Nullable
    private DisabledLogs instructionSetImpact;

    @SerializedName("local_log_config")
    @Nullable
    private List<String> localLogConfig;

    @SerializedName("pid")
    @Nullable
    private NameValuePair[] pid;

    @SerializedName("sdk_version")
    @NotNull
    private String sdk_version;

    @SerializedName("transaction_id")
    @Nullable
    private String transactionId;

    public Metadata(@Nullable String str, @Nullable String str2, int i, @Nullable String str3, @NotNull String str4, @Nullable String str5, @Nullable NameValuePair[] nameValuePairArr, @Nullable NameValuePair[] nameValuePairArr2, @Nullable String str6, @Nullable DisabledLogs disabledLogs, @Nullable List<String> list, @Nullable List<NameValuePair> list2) {
        Intrinsics.checkNotNullParameter(str4, "sdk_version");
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

    /* JADX INFO: renamed from: ѝ045D045D045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m1151045D045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝѝ045Dѝ, reason: contains not printable characters */
    public static int m1152045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m1153045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝѝ045Dѝ045Dѝ, reason: contains not printable characters */
    public static int m1154045D045D() {
        return 33;
    }

    @Nullable
    public final List<NameValuePair> getApiStats() {
        int i = f748045D;
        if (((f747045D045D + i) * i) % m1152045D045D045D() != f745045D045D) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        return this.apiStats;
    }

    @Nullable
    public final String getAppId() {
        int i = f748045D;
        if (((f747045D045D + i) * i) % m1152045D045D045D() != f745045D045D) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        return this.appId;
    }

    @Nullable
    public final String getBuild_protection() {
        int i = f748045D;
        if ((i * (m1151045D045D045D045D() + i)) % f746045D045D045D != 0) {
            f748045D = m1154045D045D();
            f745045D045D = 16;
        }
        return this.build_protection;
    }

    @Nullable
    public final NameValuePair[] getDevice_info() {
        int i = f748045D;
        if (((f747045D045D + i) * i) % f746045D045D045D != f745045D045D) {
            f748045D = 19;
            f745045D045D = 46;
        }
        return this.device_info;
    }

    @Nullable
    public final String getEmulator_name() {
        String str = this.emulator_name;
        int iM1154045D045D = m1154045D045D();
        int i = f747045D045D;
        int i2 = iM1154045D045D + i;
        int i3 = f748045D;
        if ((i3 * (i + i3)) % f746045D045D045D != 0) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        if ((i2 * m1154045D045D()) % f746045D045D045D != m1153045D045D045D()) {
            f748045D = 35;
            f745045D045D = 43;
        }
        return str;
    }

    public final int getEmulator_score() {
        return this.emulator_score;
    }

    @Nullable
    public final String getInauthenticate_sdk_version() {
        int i = f748045D;
        if ((i * (f747045D045D + i)) % f746045D045D045D != 0) {
            f748045D = 95;
            f745045D045D = m1154045D045D();
        }
        String str = this.inauthenticate_sdk_version;
        int i2 = f748045D;
        if (((f747045D045D + i2) * i2) % f746045D045D045D != m1153045D045D045D()) {
            f748045D = 4;
            f745045D045D = m1154045D045D();
        }
        return str;
    }

    @Nullable
    public final DisabledLogs getInstructionSetImpact() {
        DisabledLogs disabledLogs = this.instructionSetImpact;
        if (((m1154045D045D() + f747045D045D) * m1154045D045D()) % f746045D045D045D != f745045D045D) {
            f748045D = 2;
            f745045D045D = 47;
        }
        return disabledLogs;
    }

    @Nullable
    public final List<String> getLocalLogConfig() {
        if (((f748045D + m1151045D045D045D045D()) * f748045D) % f746045D045D045D != f745045D045D) {
            f748045D = 31;
            f745045D045D = m1154045D045D();
        }
        return this.localLogConfig;
    }

    @Nullable
    public final NameValuePair[] getPid() {
        int i = f748045D;
        int i2 = f747045D045D;
        int i3 = f746045D045D045D;
        int i4 = ((i + i2) * i) % i3;
        if (((i2 + i) * i) % i3 != m1153045D045D045D()) {
            f748045D = 80;
            f745045D045D = m1154045D045D();
        }
        if (i4 != f745045D045D) {
            f748045D = m1154045D045D();
            f745045D045D = 63;
        }
        return this.pid;
    }

    @NotNull
    public final String getSdk_version() {
        return this.sdk_version;
    }

    @Nullable
    public final String getTransactionId() {
        int i = f748045D;
        if ((i * (f747045D045D + i)) % f746045D045D045D != 0) {
            f748045D = 50;
            f745045D045D = m1154045D045D();
        }
        int i2 = f748045D;
        if ((i2 * (m1151045D045D045D045D() + i2)) % m1152045D045D045D() != 0) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        return this.transactionId;
    }

    public final void setApiStats(@Nullable List<NameValuePair> list) {
        int i = f748045D;
        int i2 = f747045D045D;
        int i3 = i * (i + i2);
        int i4 = f746045D045D045D;
        if (i3 % i4 != 0) {
            f748045D = 24;
            f745045D045D = 19;
        }
        int i5 = f748045D;
        if (((i2 + i5) * i5) % i4 != f745045D045D) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        this.apiStats = list;
    }

    public final void setBuild_protection(@Nullable String str) {
        this.build_protection = str;
    }

    public final void setDevice_info(@Nullable NameValuePair[] nameValuePairArr) {
        int i = f748045D;
        if (((f747045D045D + i) * i) % f746045D045D045D != f745045D045D) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        this.device_info = nameValuePairArr;
    }

    public final void setEmulator_name(@Nullable String str) {
        int i = f748045D;
        int i2 = i * (f747045D045D + i);
        int iM1152045D045D045D = m1152045D045D045D();
        if (((f748045D + m1151045D045D045D045D()) * f748045D) % f746045D045D045D != f745045D045D) {
            f748045D = 57;
            f745045D045D = 43;
        }
        if (i2 % iM1152045D045D045D != 0) {
            f748045D = 60;
            f745045D045D = 67;
        }
        this.emulator_name = str;
    }

    public final void setEmulator_score(int i) {
        this.emulator_score = i;
    }

    public final void setInauthenticate_sdk_version(@Nullable String str) {
        int i = f748045D;
        if (((f747045D045D + i) * i) % f746045D045D045D != f745045D045D) {
            int iM1154045D045D = m1154045D045D();
            f748045D = iM1154045D045D;
            f745045D045D = 65;
            if ((iM1154045D045D * (f747045D045D + iM1154045D045D)) % m1152045D045D045D() != 0) {
                f748045D = m1154045D045D();
                f745045D045D = m1154045D045D();
            }
        }
        this.inauthenticate_sdk_version = str;
    }

    public final void setInstructionSetImpact(@Nullable DisabledLogs disabledLogs) {
        int i = f748045D;
        if (((f747045D045D + i) * i) % m1152045D045D045D() != f745045D045D) {
            f748045D = 99;
            f745045D045D = 26;
        }
        int i2 = f748045D;
        if (((f747045D045D + i2) * i2) % f746045D045D045D != f745045D045D) {
            f748045D = m1154045D045D();
            f745045D045D = m1154045D045D();
        }
        this.instructionSetImpact = disabledLogs;
    }

    public final void setLocalLogConfig(@Nullable List<String> list) {
        if (((f748045D + m1151045D045D045D045D()) * f748045D) % f746045D045D045D != f745045D045D) {
            f748045D = 76;
            f745045D045D = m1154045D045D();
        }
        this.localLogConfig = list;
    }

    public final void setPid(@Nullable NameValuePair[] nameValuePairArr) {
        this.pid = nameValuePairArr;
        int i = f748045D;
        if (((f747045D045D + i) * i) % f746045D045D045D != f745045D045D) {
            f748045D = 8;
            f745045D045D = m1154045D045D();
        }
    }

    public final void setSdk_version(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdk_version = str;
        int i = f748045D;
        if (((f747045D045D + i) * i) % f746045D045D045D != f745045D045D) {
            f748045D = m1154045D045D();
            int iM1154045D045D = m1154045D045D();
            int i2 = f748045D;
            if ((i2 * (f747045D045D + i2)) % f746045D045D045D != 0) {
                f748045D = m1154045D045D();
                f745045D045D = m1154045D045D();
            }
            f745045D045D = iM1154045D045D;
        }
    }

    public final void setTransactionId(@Nullable String str) {
        int i = f748045D;
        if ((i * (f747045D045D + i)) % f746045D045D045D != 0) {
            f748045D = m1154045D045D();
            f745045D045D = 88;
        }
        int i2 = f748045D;
        if ((i2 * (f747045D045D + i2)) % f746045D045D045D != 0) {
            f748045D = 19;
            f745045D045D = 42;
        }
        this.transactionId = str;
    }

    public /* synthetic */ Metadata(String str, String str2, int i, String str3, String str4, String str5, NameValuePair[] nameValuePairArr, NameValuePair[] nameValuePairArr2, String str6, DisabledLogs disabledLogs, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str3, str4, (i2 & 32) != 0 ? MMEConstants.INAUTHENTICATE_SDK_VERSION : str5, (i2 & 64) != 0 ? null : nameValuePairArr, (i2 & Gestures.TYPE_LONG_PRESS) != 0 ? null : nameValuePairArr2, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : disabledLogs, (i2 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? null : list, (i2 & 2048) != 0 ? null : list2);
    }
}
