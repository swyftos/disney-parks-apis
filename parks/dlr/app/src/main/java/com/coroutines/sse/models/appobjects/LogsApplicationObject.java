package com.coroutines.sse.models.appobjects;

import com.coroutines.MLScoringLog;
import com.coroutines.sse.models.IApplicationObject;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0019\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\u0085\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010&¨\u00069"}, d2 = {"Lcom/inmobile/sse/models/appobjects/LogsApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "", "", "permId", "devicePid", "transactionId", "checkedAt", "sdkVersion", "iaId3", "logCollectionTime", "", "mobileRiskResults", "Lcom/inmobile/MLScoringLog;", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLcom/inmobile/MLScoringLog;)V", "getCheckedAt", "()Ljava/lang/String;", "getData", "()Ljava/util/Map;", "getDevicePid$annotations", "()V", "getDevicePid", "getIaId3", "getLogCollectionTime", "()F", "getMobileRiskResults", "()Lcom/inmobile/MLScoringLog;", "setMobileRiskResults", "(Lcom/inmobile/MLScoringLog;)V", "getPermId$annotations", "getPermId", "getSdkVersion", "getTransactionId", "getType", "setType", "(Ljava/lang/String;)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class LogsApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё04510451045104510451ё, reason: contains not printable characters */
    public static int f91304510451045104510451 = 59;

    /* JADX INFO: renamed from: ё0451ёёёё0451, reason: contains not printable characters */
    public static int f91404510451 = 1;

    /* JADX INFO: renamed from: ёё0451ёёё0451, reason: contains not printable characters */
    public static int f91504510451 = 2;

    /* JADX INFO: renamed from: ёёёёёё0451, reason: contains not printable characters */
    public static int f9160451;

    @SerializedName("checked_at")
    @Nullable
    private final String checkedAt;

    @NotNull
    private final Map<String, List<?>> data;

    @SerializedName("device_pid")
    @NotNull
    private final String devicePid;

    @SerializedName("ia_id_3")
    @Nullable
    private final String iaId3;

    @SerializedName("log_collection_time_seconds")
    private final float logCollectionTime;

    @SerializedName("mobile_risk_model_result")
    @Nullable
    private MLScoringLog mobileRiskResults;

    @SerializedName("perm_id")
    @NotNull
    private final String permId;

    @SerializedName("sdk_version")
    @NotNull
    private final String sdkVersion;

    @SerializedName("transaction_id")
    @Nullable
    private final String transactionId;

    @NotNull
    private String type;

    /* JADX WARN: Multi-variable type inference failed */
    public LogsApplicationObject(@NotNull String str, @NotNull Map<String, ? extends List<?>> map, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @Nullable String str7, float f, @Nullable MLScoringLog mLScoringLog) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(map, "data");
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LogsApplicationObject copy$default(LogsApplicationObject logsApplicationObject, String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, float f, MLScoringLog mLScoringLog, int i, Object obj) {
        int i2 = f91304510451045104510451;
        if (((f91404510451 + i2) * i2) % f91504510451 != f9160451) {
            f91304510451045104510451 = 41;
            f9160451 = 28;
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
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str7 = logsApplicationObject.iaId3;
        }
        if ((i & 256) != 0) {
            int i3 = f91304510451045104510451;
            if (((f91404510451 + i3) * i3) % f91504510451 != f9160451) {
                f91304510451045104510451 = 12;
                f9160451 = 4;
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
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
    }

    /* JADX INFO: renamed from: ё04510451ёёё0451, reason: contains not printable characters */
    public static int m1309045104510451() {
        return 28;
    }

    /* JADX INFO: renamed from: ё0451ё0451ёё0451, reason: contains not printable characters */
    public static int m1310045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёё04510451ёё0451, reason: contains not printable characters */
    public static int m1311045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёёё0451ёё0451, reason: contains not printable characters */
    public static int m131204510451() {
        return 0;
    }

    @NotNull
    public final String component1() {
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        int i2 = f91304510451045104510451;
        if (((f91404510451 + i2) * i2) % f91504510451 != f9160451) {
            f91304510451045104510451 = 63;
            f9160451 = m1309045104510451();
        }
        return getType();
    }

    @Nullable
    public final MLScoringLog component10() {
        int iM1309045104510451 = (m1309045104510451() + f91404510451) * m1309045104510451();
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        if (iM1309045104510451 % m1311045104510451() != f9160451) {
            f91304510451045104510451 = 65;
            f9160451 = 53;
        }
        return this.mobileRiskResults;
    }

    @NotNull
    public final Map<String, List<?>> component2() {
        Map<String, List<?>> map = this.data;
        int i = f91304510451045104510451;
        int i2 = f91404510451;
        int i3 = f91504510451;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f91304510451045104510451 = 87;
                f9160451 = m1309045104510451();
            }
            f91304510451045104510451 = 82;
            f9160451 = 83;
        }
        return map;
    }

    @NotNull
    public final String component3() {
        String str = this.permId;
        if (((m1309045104510451() + f91404510451) * m1309045104510451()) % f91504510451 != m131204510451()) {
            f91304510451045104510451 = 14;
            f9160451 = 43;
        }
        return str;
    }

    @NotNull
    public final String component4() {
        String str = this.devicePid;
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = 48;
            f9160451 = m1309045104510451();
            int iM1309045104510451 = m1309045104510451();
            if ((iM1309045104510451 * (f91404510451 + iM1309045104510451)) % f91504510451 != 0) {
                f91304510451045104510451 = m1309045104510451();
                f9160451 = m1309045104510451();
            }
        }
        return str;
    }

    @Nullable
    public final String component5() {
        String str = this.transactionId;
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            if (((m1309045104510451() + f91404510451) * m1309045104510451()) % f91504510451 != f9160451) {
                f91304510451045104510451 = 16;
                f9160451 = 35;
            }
            f91304510451045104510451 = 63;
            f9160451 = 55;
        }
        return str;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCheckedAt() {
        return this.checkedAt;
    }

    @NotNull
    public final String component7() {
        int i = f91304510451045104510451;
        int i2 = f91404510451;
        int i3 = f91504510451;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f9160451;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f91304510451045104510451 = 77;
                f9160451 = 52;
            }
            f91304510451045104510451 = 91;
            f9160451 = m1309045104510451();
        }
        return this.sdkVersion;
    }

    @Nullable
    public final String component8() {
        int iM1309045104510451 = m1309045104510451();
        int i = f91404510451;
        int i2 = iM1309045104510451 + i;
        int i3 = f91304510451045104510451;
        if (((i + i3) * i3) % f91504510451 != f9160451) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        if ((i2 * m1309045104510451()) % f91504510451 != f9160451) {
            f91304510451045104510451 = 49;
            f9160451 = m1309045104510451();
        }
        return this.iaId3;
    }

    public final float component9() {
        float f = this.logCollectionTime;
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            f91304510451045104510451 = 38;
            f9160451 = m1309045104510451();
        }
        return f;
    }

    @NotNull
    public final LogsApplicationObject copy(@NotNull String type, @NotNull Map<String, ? extends List<?>> data, @NotNull String permId, @NotNull String devicePid, @Nullable String transactionId, @Nullable String checkedAt, @NotNull String sdkVersion, @Nullable String iaId3, float logCollectionTime, @Nullable MLScoringLog mobileRiskResults) {
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = 23;
        }
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(permId, "permId");
        Intrinsics.checkNotNullParameter(devicePid, "devicePid");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        LogsApplicationObject logsApplicationObject = new LogsApplicationObject(type, data, permId, devicePid, transactionId, checkedAt, sdkVersion, iaId3, logCollectionTime, mobileRiskResults);
        int i2 = f91304510451045104510451;
        if ((i2 * (m1310045104510451() + i2)) % f91504510451 != 0) {
            f91304510451045104510451 = 50;
            f9160451 = m1309045104510451();
        }
        return logsApplicationObject;
    }

    public boolean equals(@Nullable Object other) {
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = 65;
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
        int i2 = f91304510451045104510451;
        if ((i2 * (f91404510451 + i2)) % m1311045104510451() != 0) {
            f91304510451045104510451 = 37;
            f9160451 = m1309045104510451();
        }
        return false;
    }

    @Nullable
    public final String getCheckedAt() {
        return this.checkedAt;
    }

    @NotNull
    public final Map<String, List<?>> getData() {
        Map<String, List<?>> map = this.data;
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            f91304510451045104510451 = 11;
            int iM1309045104510451 = m1309045104510451();
            f9160451 = iM1309045104510451;
            int i2 = f91304510451045104510451;
            if (((f91404510451 + i2) * i2) % f91504510451 != iM1309045104510451) {
                f91304510451045104510451 = 39;
                f9160451 = m1309045104510451();
            }
        }
        return map;
    }

    @NotNull
    public final String getDevicePid() {
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            int iM1309045104510451 = m1309045104510451();
            f91304510451045104510451 = iM1309045104510451;
            f9160451 = 62;
            if (((f91404510451 + iM1309045104510451) * iM1309045104510451) % f91504510451 != 62) {
                f91304510451045104510451 = m1309045104510451();
                f9160451 = m1309045104510451();
            }
        }
        return this.devicePid;
    }

    @Nullable
    public final String getIaId3() {
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % m1311045104510451() != 0) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        String str = this.iaId3;
        int i2 = f91304510451045104510451;
        if ((i2 * (f91404510451 + i2)) % m1311045104510451() != 0) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        return str;
    }

    public final float getLogCollectionTime() {
        float f = this.logCollectionTime;
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % m1311045104510451() != 0) {
            int i2 = f91304510451045104510451;
            if ((i2 * (f91404510451 + i2)) % m1311045104510451() != 0) {
                f91304510451045104510451 = 86;
                f9160451 = 80;
            }
            f91304510451045104510451 = 16;
            f9160451 = 5;
        }
        return f;
    }

    @Nullable
    public final MLScoringLog getMobileRiskResults() {
        int i = f91304510451045104510451;
        if ((i * (f91404510451 + i)) % f91504510451 != 0) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        int i2 = f91304510451045104510451;
        if (((f91404510451 + i2) * i2) % f91504510451 != f9160451) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        return this.mobileRiskResults;
    }

    @NotNull
    public final String getPermId() {
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = 84;
            f9160451 = m1309045104510451();
        }
        String str = this.permId;
        int i2 = f91304510451045104510451;
        if (((f91404510451 + i2) * i2) % f91504510451 != m131204510451()) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = 96;
        }
        return str;
    }

    @NotNull
    public final String getSdkVersion() {
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        String str = this.sdkVersion;
        int i2 = f91304510451045104510451;
        if (((f91404510451 + i2) * i2) % f91504510451 != f9160451) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = m1309045104510451();
        }
        return str;
    }

    @Nullable
    public final String getTransactionId() {
        if (((f91304510451045104510451 + m1310045104510451()) * f91304510451045104510451) % f91504510451 != m131204510451()) {
            f91304510451045104510451 = m1309045104510451();
            f9160451 = 7;
        }
        return this.transactionId;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    @NotNull
    public String getType() {
        int i = f91304510451045104510451;
        int i2 = f91404510451;
        int i3 = i + i2;
        if (((i2 + i) * i) % f91504510451 != m131204510451()) {
            f91304510451045104510451 = 43;
            f9160451 = m1309045104510451();
        }
        if ((i3 * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = 19;
            f9160451 = m1309045104510451();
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
            int i = f91304510451045104510451;
            if ((i * (m1310045104510451() + i)) % f91504510451 != 0) {
                f91304510451045104510451 = m1309045104510451();
                f9160451 = m1309045104510451();
            }
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        int iHashCode6 = (((iHashCode5 + iHashCode) * 31) + Float.hashCode(this.logCollectionTime)) * 31;
        MLScoringLog mLScoringLog = this.mobileRiskResults;
        if (mLScoringLog == null) {
            int i2 = f91304510451045104510451;
            if (((f91404510451 + i2) * i2) % f91504510451 != f9160451) {
                f91304510451045104510451 = 39;
                f9160451 = 7;
            }
        } else {
            iHashCode3 = mLScoringLog.hashCode();
        }
        return iHashCode6 + iHashCode3;
    }

    public final void setMobileRiskResults(@Nullable MLScoringLog mLScoringLog) {
        int i = f91304510451045104510451;
        if (((f91404510451 + i) * i) % f91504510451 != f9160451) {
            f91304510451045104510451 = 26;
            f9160451 = m1309045104510451();
            if (((m1309045104510451() + f91404510451) * m1309045104510451()) % f91504510451 != m131204510451()) {
                f91304510451045104510451 = m1309045104510451();
                f9160451 = m1309045104510451();
            }
        }
        this.mobileRiskResults = mLScoringLog;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i = f91304510451045104510451;
        int i2 = f91404510451;
        int i3 = f91504510451;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f9160451;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f91304510451045104510451 = m1309045104510451();
                f9160451 = m1309045104510451();
            }
            f91304510451045104510451 = m1309045104510451();
            f9160451 = 66;
        }
        this.type = str;
    }

    @NotNull
    public String toString() {
        String type = getType();
        Map<String, List<?>> map = this.data;
        String str = this.permId;
        String str2 = this.devicePid;
        String str3 = this.transactionId;
        int i = f91304510451045104510451;
        if ((i * (m1310045104510451() + i)) % f91504510451 != 0) {
            f91304510451045104510451 = 76;
            f9160451 = m1309045104510451();
        }
        String str4 = this.checkedAt;
        String str5 = this.sdkVersion;
        int i2 = f91304510451045104510451;
        if (((f91404510451 + i2) * i2) % m1311045104510451() != f9160451) {
            f91304510451045104510451 = 35;
            f9160451 = 24;
        }
        return "LogsApplicationObject(type=" + type + ", data=" + map + ", permId=" + str + ", devicePid=" + str2 + ", transactionId=" + str3 + ", checkedAt=" + str4 + ", sdkVersion=" + str5 + ", iaId3=" + this.iaId3 + ", logCollectionTime=" + this.logCollectionTime + ", mobileRiskResults=" + this.mobileRiskResults + ")";
    }

    public /* synthetic */ LogsApplicationObject(String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, float f, MLScoringLog mLScoringLog, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "aggregate_log" : str, map, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, str6, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : str7, f, (i & 512) != 0 ? null : mLScoringLog);
    }
}
