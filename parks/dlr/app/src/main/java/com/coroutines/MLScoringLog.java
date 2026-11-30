package com.coroutines;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/inmobile/MLScoringLog;", "", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/MLScoring;", "(Ljava/lang/String;Lcom/inmobile/MLScoring;)V", "getData", "()Lcom/inmobile/MLScoring;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MLScoringLog {

    /* JADX INFO: renamed from: т04420442т04420442т, reason: contains not printable characters */
    public static int f440442044204420442 = 2;

    /* JADX INFO: renamed from: т0442т044204420442т, reason: contains not printable characters */
    public static int f450442044204420442 = 0;

    /* JADX INFO: renamed from: т0442тт04420442т, reason: contains not printable characters */
    public static int f46044204420442 = 45;

    /* JADX INFO: renamed from: тт0442т04420442т, reason: contains not printable characters */
    public static int f47044204420442 = 1;

    @NotNull
    private final MLScoring data;

    @NotNull
    private final String type;

    public MLScoringLog(@NotNull String str, @NotNull MLScoring mLScoring) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(mLScoring, "data");
        this.type = str;
        this.data = mLScoring;
    }

    public static /* synthetic */ MLScoringLog copy$default(MLScoringLog mLScoringLog, String str, MLScoring mLScoring, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mLScoringLog.type;
        }
        int i2 = f46044204420442;
        int i3 = f47044204420442;
        int i4 = f440442044204420442;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = f450442044204420442;
        if ((i2 * (i3 + i2)) % i4 != 0) {
            f46044204420442 = 28;
            f450442044204420442 = m385044204420442();
        }
        if (i5 != i6) {
            f46044204420442 = m385044204420442();
            f450442044204420442 = 84;
        }
        if ((i & 2) != 0) {
            mLScoring = mLScoringLog.data;
        }
        return mLScoringLog.copy(str, mLScoring);
    }

    /* JADX INFO: renamed from: т04420442044204420442т, reason: contains not printable characters */
    public static int m38304420442044204420442() {
        return 0;
    }

    /* JADX INFO: renamed from: тт0442044204420442т, reason: contains not printable characters */
    public static int m3840442044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: ттт044204420442т, reason: contains not printable characters */
    public static int m385044204420442() {
        return 27;
    }

    /* JADX INFO: renamed from: тттттт0442, reason: contains not printable characters */
    public static int m3860442() {
        return 1;
    }

    @NotNull
    public final String component1() {
        String str = this.type;
        int i = f46044204420442;
        if (((f47044204420442 + i) * i) % f440442044204420442 != m38304420442044204420442()) {
            f46044204420442 = m385044204420442();
            int iM385044204420442 = m385044204420442();
            int i2 = f46044204420442;
            if ((i2 * (f47044204420442 + i2)) % f440442044204420442 != 0) {
                f46044204420442 = m385044204420442();
                f450442044204420442 = m385044204420442();
            }
            f450442044204420442 = iM385044204420442;
        }
        return str;
    }

    @NotNull
    public final MLScoring component2() {
        MLScoring mLScoring = this.data;
        int i = f46044204420442;
        int i2 = f47044204420442;
        int i3 = i + i2;
        int i4 = f440442044204420442;
        if (((i2 + i) * i) % i4 != f450442044204420442) {
            f46044204420442 = 53;
            f450442044204420442 = 24;
        }
        if ((i3 * i) % i4 != f450442044204420442) {
            f46044204420442 = 64;
            f450442044204420442 = m385044204420442();
        }
        return mLScoring;
    }

    @NotNull
    public final MLScoringLog copy(@NotNull String type, @NotNull MLScoring data) {
        int i = f46044204420442;
        if ((i * (f47044204420442 + i)) % f440442044204420442 != 0) {
            f46044204420442 = m385044204420442();
            f450442044204420442 = 56;
        }
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(data, "data");
        return new MLScoringLog(type, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MLScoringLog)) {
            return false;
        }
        MLScoringLog mLScoringLog = (MLScoringLog) other;
        boolean zAreEqual = Intrinsics.areEqual(this.type, mLScoringLog.type);
        int iM385044204420442 = m385044204420442();
        if ((iM385044204420442 * (f47044204420442 + iM385044204420442)) % f440442044204420442 != 0) {
            f46044204420442 = 7;
            f450442044204420442 = m385044204420442();
        }
        if (!zAreEqual || !Intrinsics.areEqual(this.data, mLScoringLog.data)) {
            return false;
        }
        int i = f46044204420442;
        if (((f47044204420442 + i) * i) % f440442044204420442 != f450442044204420442) {
            f46044204420442 = m385044204420442();
            f450442044204420442 = 81;
        }
        return true;
    }

    @NotNull
    public final MLScoring getData() {
        MLScoring mLScoring = this.data;
        int i = f46044204420442;
        if ((i * (f47044204420442 + i)) % f440442044204420442 != 0) {
            int iM385044204420442 = m385044204420442();
            f46044204420442 = iM385044204420442;
            f47044204420442 = 87;
            if (((iM385044204420442 + 87) * iM385044204420442) % m3840442044204420442() != f450442044204420442) {
                f46044204420442 = 85;
                f450442044204420442 = 31;
            }
        }
        return mLScoring;
    }

    @NotNull
    public final String getType() {
        int i = f46044204420442;
        if ((i * (f47044204420442 + i)) % f440442044204420442 != 0) {
            f46044204420442 = m385044204420442();
            f47044204420442 = m385044204420442();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        int iHashCode2 = this.data.hashCode();
        int i = f46044204420442;
        if ((i * (f47044204420442 + i)) % f440442044204420442 != 0) {
            f46044204420442 = m385044204420442();
            f450442044204420442 = m385044204420442();
        }
        int i2 = iHashCode + iHashCode2;
        int i3 = f46044204420442;
        if (((f47044204420442 + i3) * i3) % f440442044204420442 != f450442044204420442) {
            f46044204420442 = 39;
            f450442044204420442 = 99;
        }
        return i2;
    }

    @NotNull
    public String toString() {
        String str = this.type;
        if (((f46044204420442 + m3860442()) * f46044204420442) % f440442044204420442 != f450442044204420442) {
            f46044204420442 = 50;
            int iM385044204420442 = m385044204420442();
            f450442044204420442 = iM385044204420442;
            int i = f46044204420442;
            if (((f47044204420442 + i) * i) % f440442044204420442 != iM385044204420442) {
                f46044204420442 = 72;
                f450442044204420442 = 73;
            }
        }
        return "MLScoringLog(type=" + str + ", data=" + this.data + ")";
    }
}
