package apptentive.com.android.feedback.model;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VersionHistoryItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0007\u001a\u00060\bj\u0002`\t¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\r\u0010\u0012\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J\r\u0010\u0013\u001a\u00060\bj\u0002`\tHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\f\b\u0002\u0010\u0007\u001a\u00060\bj\u0002`\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u00060\bj\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/model/VersionHistoryItem;", "", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "versionName", "", "Lapptentive/com/android/feedback/utils/VersionName;", "(DJLjava/lang/String;)V", "getTimestamp", "()D", "getVersionCode", "()J", "getVersionName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VersionHistoryItem {
    private final double timestamp;
    private final long versionCode;
    private final String versionName;

    public static /* synthetic */ VersionHistoryItem copy$default(VersionHistoryItem versionHistoryItem, double d, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            d = versionHistoryItem.timestamp;
        }
        double d2 = d;
        if ((i & 2) != 0) {
            j = versionHistoryItem.versionCode;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str = versionHistoryItem.versionName;
        }
        return versionHistoryItem.copy(d2, j2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getVersionCode() {
        return this.versionCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    public final VersionHistoryItem copy(double timestamp, long versionCode, String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return new VersionHistoryItem(timestamp, versionCode, versionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionHistoryItem)) {
            return false;
        }
        VersionHistoryItem versionHistoryItem = (VersionHistoryItem) other;
        return Double.compare(this.timestamp, versionHistoryItem.timestamp) == 0 && this.versionCode == versionHistoryItem.versionCode && Intrinsics.areEqual(this.versionName, versionHistoryItem.versionName);
    }

    public int hashCode() {
        return (((Double.hashCode(this.timestamp) * 31) + Long.hashCode(this.versionCode)) * 31) + this.versionName.hashCode();
    }

    public String toString() {
        return "VersionHistoryItem(timestamp=" + this.timestamp + ", versionCode=" + this.versionCode + ", versionName=" + this.versionName + ')';
    }

    public VersionHistoryItem(double d, long j, String str) {
        Intrinsics.checkNotNullParameter(str, "versionName");
        this.timestamp = d;
        this.versionCode = j;
        this.versionName = str;
    }

    public final double getTimestamp() {
        return this.timestamp;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }
}
