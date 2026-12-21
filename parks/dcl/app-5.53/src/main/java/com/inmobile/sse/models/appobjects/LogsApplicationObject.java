package com.inmobile.sse.models.appobjects;

import com.google.gson.annotations.SerializedName;
import com.inmobile.MLScoringLog;
import com.inmobile.sse.models.IApplicationObject;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\u0085\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010&¨\u00069"}, d2 = {"Lcom/inmobile/sse/models/appobjects/LogsApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", EventKeys.DATA, "", "", "permId", "devicePid", "transactionId", "checkedAt", "sdkVersion", "iaId3", "logCollectionTime", "", "mobileRiskResults", "Lcom/inmobile/MLScoringLog;", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLcom/inmobile/MLScoringLog;)V", "getCheckedAt", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getDevicePid$annotations", "()V", "getDevicePid", "getIaId3", "getLogCollectionTime", "()F", "getMobileRiskResults", "()Lcom/inmobile/MLScoringLog;", "setMobileRiskResults", "(Lcom/inmobile/MLScoringLog;)V", "getPermId$annotations", "getPermId", "getSdkVersion", "getTransactionId", "getType", "setType", "(Ljava/lang/String;)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class LogsApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё04510451045104510451ё, reason: contains not printable characters */
    public static int f90304510451045104510451 = 59;

    /* JADX INFO: renamed from: ё0451ёёёё0451, reason: contains not printable characters */
    public static int f90404510451 = 1;

    /* JADX INFO: renamed from: ёё0451ёёё0451, reason: contains not printable characters */
    public static int f90504510451 = 2;

    /* JADX INFO: renamed from: ёёёёёё0451, reason: contains not printable characters */
    public static int f9060451;

    @SerializedName("checked_at")
    private final String checkedAt;
    private final Map<String, List<?>> data;

    @SerializedName("device_pid")
    private final String devicePid;

    @SerializedName("ia_id_3")
    private final String iaId3;

    @SerializedName("log_collection_time_seconds")
    private final float logCollectionTime;

    @SerializedName("mobile_risk_model_result")
    private MLScoringLog mobileRiskResults;

    @SerializedName("perm_id")
    private final String permId;

    @SerializedName(EventKeys.SDK_VERSION_KEY)
    private final String sdkVersion;

    @SerializedName("transaction_id")
    private final String transactionId;
    private String type;

    /* JADX WARN: Multi-variable type inference failed */
    public LogsApplicationObject(String str, Map<String, ? extends List<?>> map, String str2, String str3, String str4, String str5, String str6, String str7, float f, MLScoringLog mLScoringLog) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(map, EventKeys.DATA);
        Intrinsics.checkNotNullParameter(str2, "permId");
        Intrinsics.checkNotNullParameter(str3, "devicePid");
        Intrinsics.checkNotNullParameter(str6, "sdkVersion");
        this.type = str;
        this.data = map;
        this.permId = str2;
        this.devicePid = str3;
        this.transactionId = str4;
        this.checkedAt = str5;
        this.sdkVersion = str6;
        this.iaId3 = str7;
        this.logCollectionTime = f;
        this.mobileRiskResults = mLScoringLog;
    }

    public /* synthetic */ LogsApplicationObject(String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, float f, MLScoringLog mLScoringLog, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "aggregate_log" : str, map, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, str6, (i & 128) != 0 ? null : str7, f, (i & 512) != 0 ? null : mLScoringLog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LogsApplicationObject copy$default(LogsApplicationObject logsApplicationObject, String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, float f, MLScoringLog mLScoringLog, int i, Object obj) {
        int i2 = f90304510451045104510451;
        if (((f90404510451 + i2) * i2) % f90504510451 != f9060451) {
            f90304510451045104510451 = 41;
            f9060451 = 28;
        }
        if ((i & 1) != 0) {
            str = logsApplicationObject.getType();
        }
        if ((i & 2) != 0) {
            map = logsApplicationObject.data;
        }
        if ((i & 4) != 0) {
            str2 = logsApplicationObject.permId;
        }
        if ((i & 8) != 0) {
            str3 = logsApplicationObject.devicePid;
        }
        if ((i & 16) != 0) {
            str4 = logsApplicationObject.transactionId;
        }
        if ((i & 32) != 0) {
            str5 = logsApplicationObject.checkedAt;
        }
        if ((i & 64) != 0) {
            str6 = logsApplicationObject.sdkVersion;
        }
        if ((i & 128) != 0) {
            str7 = logsApplicationObject.iaId3;
        }
        if ((i & 256) != 0) {
            int i3 = f90304510451045104510451;
            if (((f90404510451 + i3) * i3) % f90504510451 != f9060451) {
                f90304510451045104510451 = 12;
                f9060451 = 4;
            }
            f = logsApplicationObject.logCollectionTime;
        }
        if ((i & 512) != 0) {
            mLScoringLog = logsApplicationObject.mobileRiskResults;
        }
        float f2 = f;
        MLScoringLog mLScoringLog2 = mLScoringLog;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return logsApplicationObject.copy(str, map, str2, str3, str10, str11, str8, str9, f2, mLScoringLog2);
    }

    @Deprecated(message = "We hardcode this to empty string, server does not require it so we should remove it")
    public static /* synthetic */ void getDevicePid$annotations() {
    }

    @Deprecated(message = "We hardcode this to empty string, server does not require it so we should remove it")
    public static /* synthetic */ void getPermId$annotations() {
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
    }

    /* JADX INFO: renamed from: ё04510451ёёё0451, reason: contains not printable characters */
    public static int m1000045104510451() {
        return 28;
    }

    /* JADX INFO: renamed from: ё0451ё0451ёё0451, reason: contains not printable characters */
    public static int m1001045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёё04510451ёё0451, reason: contains not printable characters */
    public static int m1002045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёёё0451ёё0451, reason: contains not printable characters */
    public static int m100304510451() {
        return 0;
    }

    public final String component1() {
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        int i2 = f90304510451045104510451;
        if (((f90404510451 + i2) * i2) % f90504510451 != f9060451) {
            f90304510451045104510451 = 63;
            f9060451 = m1000045104510451();
        }
        return getType();
    }

    public final MLScoringLog component10() {
        int iM1000045104510451 = (m1000045104510451() + f90404510451) * m1000045104510451();
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        if (iM1000045104510451 % m1002045104510451() != f9060451) {
            f90304510451045104510451 = 65;
            f9060451 = 53;
        }
        return this.mobileRiskResults;
    }

    public final Map<String, List<?>> component2() {
        Map<String, List<?>> map = this.data;
        int i = f90304510451045104510451;
        int i2 = f90404510451;
        int i3 = f90504510451;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f90304510451045104510451 = 87;
                f9060451 = m1000045104510451();
            }
            f90304510451045104510451 = 82;
            f9060451 = 83;
        }
        return map;
    }

    public final String component3() {
        String str = this.permId;
        if (((m1000045104510451() + f90404510451) * m1000045104510451()) % f90504510451 != m100304510451()) {
            f90304510451045104510451 = 14;
            f9060451 = 43;
        }
        return str;
    }

    public final String component4() {
        String str = this.devicePid;
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = 48;
            f9060451 = m1000045104510451();
            int iM1000045104510451 = m1000045104510451();
            if ((iM1000045104510451 * (f90404510451 + iM1000045104510451)) % f90504510451 != 0) {
                f90304510451045104510451 = m1000045104510451();
                f9060451 = m1000045104510451();
            }
        }
        return str;
    }

    public final String component5() {
        String str = this.transactionId;
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            if (((m1000045104510451() + f90404510451) * m1000045104510451()) % f90504510451 != f9060451) {
                f90304510451045104510451 = 16;
                f9060451 = 35;
            }
            f90304510451045104510451 = 63;
            f9060451 = 55;
        }
        return str;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCheckedAt() {
        return this.checkedAt;
    }

    public final String component7() {
        int i = f90304510451045104510451;
        int i2 = f90404510451;
        int i3 = f90504510451;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f9060451;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f90304510451045104510451 = 77;
                f9060451 = 52;
            }
            f90304510451045104510451 = 91;
            f9060451 = m1000045104510451();
        }
        return this.sdkVersion;
    }

    public final String component8() {
        int iM1000045104510451 = m1000045104510451();
        int i = f90404510451;
        int i2 = iM1000045104510451 + i;
        int i3 = f90304510451045104510451;
        if (((i + i3) * i3) % f90504510451 != f9060451) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        if ((i2 * m1000045104510451()) % f90504510451 != f9060451) {
            f90304510451045104510451 = 49;
            f9060451 = m1000045104510451();
        }
        return this.iaId3;
    }

    public final float component9() {
        float f = this.logCollectionTime;
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            f90304510451045104510451 = 38;
            f9060451 = m1000045104510451();
        }
        return f;
    }

    public final LogsApplicationObject copy(String type, Map<String, ? extends List<?>> data, String permId, String devicePid, String transactionId, String checkedAt, String sdkVersion, String iaId3, float logCollectionTime, MLScoringLog mobileRiskResults) {
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = 23;
        }
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, EventKeys.DATA);
        Intrinsics.checkNotNullParameter(permId, "permId");
        Intrinsics.checkNotNullParameter(devicePid, "devicePid");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        LogsApplicationObject logsApplicationObject = new LogsApplicationObject(type, data, permId, devicePid, transactionId, checkedAt, sdkVersion, iaId3, logCollectionTime, mobileRiskResults);
        int i2 = f90304510451045104510451;
        if ((i2 * (m1001045104510451() + i2)) % f90504510451 != 0) {
            f90304510451045104510451 = 50;
            f9060451 = m1000045104510451();
        }
        return logsApplicationObject;
    }

    public boolean equals(Object other) {
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = 65;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogsApplicationObject)) {
            return false;
        }
        LogsApplicationObject logsApplicationObject = (LogsApplicationObject) other;
        if (!Intrinsics.areEqual(getType(), logsApplicationObject.getType())) {
            return false;
        }
        if (Intrinsics.areEqual(this.data, logsApplicationObject.data)) {
            return Intrinsics.areEqual(this.permId, logsApplicationObject.permId) && Intrinsics.areEqual(this.devicePid, logsApplicationObject.devicePid) && Intrinsics.areEqual(this.transactionId, logsApplicationObject.transactionId) && Intrinsics.areEqual(this.checkedAt, logsApplicationObject.checkedAt) && Intrinsics.areEqual(this.sdkVersion, logsApplicationObject.sdkVersion) && Intrinsics.areEqual(this.iaId3, logsApplicationObject.iaId3) && Float.compare(this.logCollectionTime, logsApplicationObject.logCollectionTime) == 0 && Intrinsics.areEqual(this.mobileRiskResults, logsApplicationObject.mobileRiskResults);
        }
        int i2 = f90304510451045104510451;
        if ((i2 * (f90404510451 + i2)) % m1002045104510451() != 0) {
            f90304510451045104510451 = 37;
            f9060451 = m1000045104510451();
        }
        return false;
    }

    public final String getCheckedAt() {
        return this.checkedAt;
    }

    public final Map<String, List<?>> getData() {
        Map<String, List<?>> map = this.data;
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            f90304510451045104510451 = 11;
            int iM1000045104510451 = m1000045104510451();
            f9060451 = iM1000045104510451;
            int i2 = f90304510451045104510451;
            if (((f90404510451 + i2) * i2) % f90504510451 != iM1000045104510451) {
                f90304510451045104510451 = 39;
                f9060451 = m1000045104510451();
            }
        }
        return map;
    }

    public final String getDevicePid() {
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            int iM1000045104510451 = m1000045104510451();
            f90304510451045104510451 = iM1000045104510451;
            f9060451 = 62;
            if (((f90404510451 + iM1000045104510451) * iM1000045104510451) % f90504510451 != 62) {
                f90304510451045104510451 = m1000045104510451();
                f9060451 = m1000045104510451();
            }
        }
        return this.devicePid;
    }

    public final String getIaId3() {
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % m1002045104510451() != 0) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        String str = this.iaId3;
        int i2 = f90304510451045104510451;
        if ((i2 * (f90404510451 + i2)) % m1002045104510451() != 0) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        return str;
    }

    public final float getLogCollectionTime() {
        float f = this.logCollectionTime;
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % m1002045104510451() != 0) {
            int i2 = f90304510451045104510451;
            if ((i2 * (f90404510451 + i2)) % m1002045104510451() != 0) {
                f90304510451045104510451 = 86;
                f9060451 = 80;
            }
            f90304510451045104510451 = 16;
            f9060451 = 5;
        }
        return f;
    }

    public final MLScoringLog getMobileRiskResults() {
        int i = f90304510451045104510451;
        if ((i * (f90404510451 + i)) % f90504510451 != 0) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        int i2 = f90304510451045104510451;
        if (((f90404510451 + i2) * i2) % f90504510451 != f9060451) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        return this.mobileRiskResults;
    }

    public final String getPermId() {
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = 84;
            f9060451 = m1000045104510451();
        }
        String str = this.permId;
        int i2 = f90304510451045104510451;
        if (((f90404510451 + i2) * i2) % f90504510451 != m100304510451()) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = 96;
        }
        return str;
    }

    public final String getSdkVersion() {
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        String str = this.sdkVersion;
        int i2 = f90304510451045104510451;
        if (((f90404510451 + i2) * i2) % f90504510451 != f9060451) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = m1000045104510451();
        }
        return str;
    }

    public final String getTransactionId() {
        if (((f90304510451045104510451 + m1001045104510451()) * f90304510451045104510451) % f90504510451 != m100304510451()) {
            f90304510451045104510451 = m1000045104510451();
            f9060451 = 7;
        }
        return this.transactionId;
    }

    @Override // com.inmobile.sse.models.IApplicationObject
    public String getType() {
        int i = f90304510451045104510451;
        int i2 = f90404510451;
        int i3 = i + i2;
        if (((i2 + i) * i) % f90504510451 != m100304510451()) {
            f90304510451045104510451 = 43;
            f9060451 = m1000045104510451();
        }
        if ((i3 * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = 19;
            f9060451 = m1000045104510451();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = ((((((getType().hashCode() * 31) + this.data.hashCode()) * 31) + this.permId.hashCode()) * 31) + this.devicePid.hashCode()) * 31;
        String str = this.transactionId;
        int iHashCode3 = 0;
        int iHashCode4 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.checkedAt;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sdkVersion.hashCode()) * 31;
        String str3 = this.iaId3;
        if (str3 == null) {
            int i = f90304510451045104510451;
            if ((i * (m1001045104510451() + i)) % f90504510451 != 0) {
                f90304510451045104510451 = m1000045104510451();
                f9060451 = m1000045104510451();
            }
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        int iHashCode6 = (((iHashCode5 + iHashCode) * 31) + Float.hashCode(this.logCollectionTime)) * 31;
        MLScoringLog mLScoringLog = this.mobileRiskResults;
        if (mLScoringLog == null) {
            int i2 = f90304510451045104510451;
            if (((f90404510451 + i2) * i2) % f90504510451 != f9060451) {
                f90304510451045104510451 = 39;
                f9060451 = 7;
            }
        } else {
            iHashCode3 = mLScoringLog.hashCode();
        }
        return iHashCode6 + iHashCode3;
    }

    public final void setMobileRiskResults(MLScoringLog mLScoringLog) {
        int i = f90304510451045104510451;
        if (((f90404510451 + i) * i) % f90504510451 != f9060451) {
            f90304510451045104510451 = 26;
            f9060451 = m1000045104510451();
            if (((m1000045104510451() + f90404510451) * m1000045104510451()) % f90504510451 != m100304510451()) {
                f90304510451045104510451 = m1000045104510451();
                f9060451 = m1000045104510451();
            }
        }
        this.mobileRiskResults = mLScoringLog;
    }

    @Override // com.inmobile.sse.models.IApplicationObject
    public void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f90304510451045104510451;
        int i2 = f90404510451;
        int i3 = f90504510451;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f9060451;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f90304510451045104510451 = m1000045104510451();
                f9060451 = m1000045104510451();
            }
            f90304510451045104510451 = m1000045104510451();
            f9060451 = 66;
        }
        this.type = str;
    }

    public String toString() {
        String type = getType();
        Map<String, List<?>> map = this.data;
        String str = this.permId;
        String str2 = this.devicePid;
        String str3 = this.transactionId;
        int i = f90304510451045104510451;
        if ((i * (m1001045104510451() + i)) % f90504510451 != 0) {
            f90304510451045104510451 = 76;
            f9060451 = m1000045104510451();
        }
        String str4 = this.checkedAt;
        String str5 = this.sdkVersion;
        int i2 = f90304510451045104510451;
        if (((f90404510451 + i2) * i2) % m1002045104510451() != f9060451) {
            f90304510451045104510451 = 35;
            f9060451 = 24;
        }
        return "LogsApplicationObject(type=" + type + ", data=" + map + ", permId=" + str + ", devicePid=" + str2 + ", transactionId=" + str3 + ", checkedAt=" + str4 + ", sdkVersion=" + str5 + ", iaId3=" + this.iaId3 + ", logCollectionTime=" + this.logCollectionTime + ", mobileRiskResults=" + this.mobileRiskResults + ")";
    }
}
