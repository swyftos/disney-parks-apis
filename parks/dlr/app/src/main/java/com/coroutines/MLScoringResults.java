package com.coroutines;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lcom/inmobile/MLScoringResults;", "", AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE, "", "predictionValue", "processingTime", "", "modelId", "modelVersion", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "error", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getEventType", "getModelId", "()I", "getModelVersion", "getPredictionValue", "getProcessingTime", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MLScoringResults {

    /* JADX INFO: renamed from: т04420442ттт0442, reason: contains not printable characters */
    public static int f48044204420442 = 1;

    /* JADX INFO: renamed from: т0442тттт0442, reason: contains not printable characters */
    public static int f4904420442 = 8;

    /* JADX INFO: renamed from: тт0442ттт0442, reason: contains not printable characters */
    public static int f5004420442 = 0;

    /* JADX INFO: renamed from: ттт0442тт0442, reason: contains not printable characters */
    public static int f5104420442 = 2;

    @SerializedName("error")
    @Nullable
    private final String error;

    @SerializedName("event_type")
    @NotNull
    private final String eventType;

    @SerializedName("model_id")
    private final int modelId;

    @SerializedName("model_version")
    @NotNull
    private final String modelVersion;

    @SerializedName("prediction_value")
    @NotNull
    private final String predictionValue;

    @SerializedName("processing_time")
    private final int processingTime;

    @SerializedName("occurred_at")
    @NotNull
    private final String timestamp;

    public MLScoringResults(@NotNull String str, @NotNull String str2, int i, int i2, @NotNull String str3, @NotNull String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "predictionValue");
        Intrinsics.checkNotNullParameter(str3, "modelVersion");
        Intrinsics.checkNotNullParameter(str4, AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
        this.timestamp = str;
        this.predictionValue = str2;
        this.processingTime = i;
        this.modelId = i2;
        this.modelVersion = str3;
        this.eventType = str4;
        this.error = str5;
    }

    public static /* synthetic */ MLScoringResults copy$default(MLScoringResults mLScoringResults, String str, String str2, int i, int i2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mLScoringResults.timestamp;
            int i4 = f4904420442;
            if (((f48044204420442 + i4) * i4) % f5104420442 != f5004420442) {
                f4904420442 = m388044204420442();
                f5004420442 = m388044204420442();
                int i5 = f4904420442;
                if (((f48044204420442 + i5) * i5) % m389044204420442() != f5004420442) {
                    f4904420442 = 63;
                    f5004420442 = m388044204420442();
                }
            }
        }
        if ((i3 & 2) != 0) {
            str2 = mLScoringResults.predictionValue;
        }
        if ((i3 & 4) != 0) {
            i = mLScoringResults.processingTime;
        }
        if ((i3 & 8) != 0) {
            i2 = mLScoringResults.modelId;
        }
        if ((i3 & 16) != 0) {
            str3 = mLScoringResults.modelVersion;
        }
        if ((i3 & 32) != 0) {
            str4 = mLScoringResults.eventType;
        }
        if ((i3 & 64) != 0) {
            str5 = mLScoringResults.error;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        int i6 = i;
        return mLScoringResults.copy(str, str2, i6, i2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: т044204420442тт0442, reason: contains not printable characters */
    public static int m3870442044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: т0442т0442тт0442, reason: contains not printable characters */
    public static int m388044204420442() {
        return 66;
    }

    /* JADX INFO: renamed from: тт04420442тт0442, reason: contains not printable characters */
    public static int m389044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: тттт0442т0442, reason: contains not printable characters */
    public static int m39004420442() {
        return 1;
    }

    @NotNull
    public final String component1() {
        String str = this.timestamp;
        int i = f4904420442;
        if ((i * (m39004420442() + i)) % f5104420442 != 0) {
            f4904420442 = m388044204420442();
            f5004420442 = 55;
        }
        return str;
    }

    @NotNull
    public final String component2() {
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % f5104420442 != f5004420442) {
            f4904420442 = m388044204420442();
            f5004420442 = 6;
        }
        return this.predictionValue;
    }

    public final int component3() {
        int i = f4904420442;
        if ((i * (m39004420442() + i)) % f5104420442 != 0) {
            int iM388044204420442 = m388044204420442();
            int i2 = f4904420442;
            if ((i2 * (f48044204420442 + i2)) % f5104420442 != 0) {
                f4904420442 = 11;
                f5004420442 = m388044204420442();
            }
            f4904420442 = iM388044204420442;
            f5004420442 = 72;
        }
        return this.processingTime;
    }

    public final int component4() {
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % f5104420442 != f5004420442) {
            f4904420442 = 87;
            f5004420442 = 96;
        }
        return this.modelId;
    }

    @NotNull
    public final String component5() {
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % f5104420442 != f5004420442) {
            f4904420442 = m388044204420442();
            f5004420442 = m388044204420442();
            int i2 = f4904420442;
            if ((i2 * (f48044204420442 + i2)) % m389044204420442() != 0) {
                f4904420442 = m388044204420442();
                f5004420442 = m388044204420442();
            }
        }
        return this.modelVersion;
    }

    @NotNull
    public final String component6() {
        int i = f4904420442;
        if ((i * (f48044204420442 + i)) % f5104420442 != 0) {
            f4904420442 = m388044204420442();
            f5004420442 = 48;
        }
        int i2 = f4904420442;
        if (((f48044204420442 + i2) * i2) % f5104420442 != f5004420442) {
            f4904420442 = m388044204420442();
            f5004420442 = m388044204420442();
        }
        return this.eventType;
    }

    @Nullable
    public final String component7() {
        String str = this.error;
        int i = f4904420442;
        int i2 = f48044204420442;
        int i3 = f5104420442;
        if (((i + i2) * i) % i3 != f5004420442) {
            if ((i * (i2 + i)) % i3 != 0) {
                f4904420442 = m388044204420442();
                f5004420442 = m388044204420442();
            }
            f4904420442 = 77;
            f5004420442 = 3;
        }
        return str;
    }

    @NotNull
    public final MLScoringResults copy(@NotNull String timestamp, @NotNull String predictionValue, int processingTime, int modelId, @NotNull String modelVersion, @NotNull String eventType, @Nullable String error) {
        Intrinsics.checkNotNullParameter(timestamp, AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(predictionValue, "predictionValue");
        Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
        Intrinsics.checkNotNullParameter(eventType, AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
        MLScoringResults mLScoringResults = new MLScoringResults(timestamp, predictionValue, processingTime, modelId, modelVersion, eventType, error);
        if (((m388044204420442() + m39004420442()) * m388044204420442()) % f5104420442 != m3870442044204420442()) {
            f4904420442 = m388044204420442();
            f5004420442 = m388044204420442();
        }
        return mLScoringResults;
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            if (!(other instanceof MLScoringResults)) {
                return false;
            }
            MLScoringResults mLScoringResults = (MLScoringResults) other;
            return Intrinsics.areEqual(this.timestamp, mLScoringResults.timestamp) && Intrinsics.areEqual(this.predictionValue, mLScoringResults.predictionValue) && this.processingTime == mLScoringResults.processingTime && this.modelId == mLScoringResults.modelId && Intrinsics.areEqual(this.modelVersion, mLScoringResults.modelVersion) && Intrinsics.areEqual(this.eventType, mLScoringResults.eventType) && Intrinsics.areEqual(this.error, mLScoringResults.error);
        }
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % f5104420442 != f5004420442) {
            int iM388044204420442 = m388044204420442();
            f4904420442 = iM388044204420442;
            f5004420442 = 5;
            if (((f48044204420442 + iM388044204420442) * iM388044204420442) % f5104420442 != 5) {
                f4904420442 = 7;
                f5004420442 = m388044204420442();
            }
        }
        return true;
    }

    @Nullable
    public final String getError() {
        String str = this.error;
        int i = f4904420442;
        if (((m39004420442() + i) * f4904420442) % f5104420442 != f5004420442) {
            f4904420442 = m388044204420442();
            f5004420442 = 96;
        }
        if (((i + f48044204420442) * f4904420442) % f5104420442 != f5004420442) {
            f4904420442 = 19;
            f5004420442 = 24;
        }
        return str;
    }

    @NotNull
    public final String getEventType() {
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % f5104420442 != f5004420442) {
            int iM388044204420442 = m388044204420442();
            if ((iM388044204420442 * (m39004420442() + iM388044204420442)) % f5104420442 != 0) {
                f4904420442 = 23;
                f5004420442 = m388044204420442();
            }
            f4904420442 = m388044204420442();
            f5004420442 = m388044204420442();
        }
        return this.eventType;
    }

    public final int getModelId() {
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % f5104420442 != f5004420442) {
            if (((m388044204420442() + f48044204420442) * m388044204420442()) % f5104420442 != f5004420442) {
                f4904420442 = 52;
                f5004420442 = 54;
            }
            f4904420442 = 89;
            f5004420442 = m388044204420442();
        }
        return this.modelId;
    }

    @NotNull
    public final String getModelVersion() {
        if (((m388044204420442() + f48044204420442) * m388044204420442()) % f5104420442 != f5004420442) {
            int i = f4904420442;
            if (((f48044204420442 + i) * i) % m389044204420442() != m3870442044204420442()) {
                f4904420442 = m388044204420442();
                f5004420442 = 69;
            }
            f4904420442 = 24;
            f5004420442 = m388044204420442();
        }
        return this.modelVersion;
    }

    @NotNull
    public final String getPredictionValue() {
        return this.predictionValue;
    }

    public final int getProcessingTime() {
        int i = f4904420442;
        if (((f48044204420442 + i) * i) % m389044204420442() != f5004420442) {
            f4904420442 = 88;
            f5004420442 = 77;
        }
        return this.processingTime;
    }

    @NotNull
    public final String getTimestamp() {
        String str = this.timestamp;
        int i = f4904420442;
        int i2 = f48044204420442;
        int i3 = ((i + i2) * i) % f5104420442;
        if ((i * (i2 + i)) % m389044204420442() != 0) {
            f4904420442 = 41;
            f5004420442 = m388044204420442();
        }
        if (i3 != f5004420442) {
            f4904420442 = m388044204420442();
            f5004420442 = m388044204420442();
        }
        return str;
    }

    public int hashCode() {
        int iHashCode = ((this.timestamp.hashCode() * 31) + this.predictionValue.hashCode()) * 31;
        int i = this.processingTime;
        int i2 = f4904420442;
        if ((i2 * (f48044204420442 + i2)) % f5104420442 != 0) {
            f4904420442 = m388044204420442();
            f5004420442 = 38;
        }
        int iHashCode2 = (((((((iHashCode + Integer.hashCode(i)) * 31) + Integer.hashCode(this.modelId)) * 31) + this.modelVersion.hashCode()) * 31) + this.eventType.hashCode()) * 31;
        String str = this.error;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.timestamp;
        String str2 = this.predictionValue;
        int i = f4904420442;
        int i2 = f48044204420442;
        int i3 = i + i2;
        if (((i2 + i) * i) % m389044204420442() != 0) {
            f4904420442 = 80;
            f5004420442 = m388044204420442();
        }
        if ((i3 * i) % m389044204420442() != f5004420442) {
            f4904420442 = m388044204420442();
            f5004420442 = m388044204420442();
        }
        return "MLScoringResults(timestamp=" + str + ", predictionValue=" + str2 + ", processingTime=" + this.processingTime + ", modelId=" + this.modelId + ", modelVersion=" + this.modelVersion + ", eventType=" + this.eventType + ", error=" + this.error + ")";
    }

    public /* synthetic */ MLScoringResults(String str, String str2, int i, int i2, String str3, String str4, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, str3, str4, (i3 & 64) != 0 ? null : str5);
    }
}
