package apptentive.com.android.feedback.model;

import apptentive.com.android.core.DefaultTimeSource;
import apptentive.com.android.core.TimeSource;
import apptentive.com.android.feedback.engagement.criteria.DateTime;
import apptentive.com.android.util.ListExtensionsKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VersionHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\t\u0010\f\u001a\u00020\u0006HÂ\u0003J#\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0013J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0006\u0010\u001d\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u000fJ\t\u0010\u001f\u001a\u00020\u0019HÖ\u0001J&\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u00162\n\u0010\u0018\u001a\u00060\u0019j\u0002`#R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lapptentive/com/android/feedback/model/VersionHistory;", "", "items", "", "Lapptentive/com/android/feedback/model/VersionHistoryItem;", "timeSource", "Lapptentive/com/android/core/TimeSource;", "(Ljava/util/List;Lapptentive/com/android/core/TimeSource;)V", "getItems$apptentive_feedback_release", "()Ljava/util/List;", "component1", "component1$apptentive_feedback_release", "component2", "copy", "equals", "", "other", "getLastVersionSeen", "getTimeAtInstallForVersionCode", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "getTimeAtInstallForVersionName", "versionName", "", "getTimeAtInstallTotal", "hashCode", "", "isUpdateForVersionCode", "isUpdateForVersionName", "toString", "updateVersionHistory", AssuranceConstants.AssuranceEventKeys.TIMESTAMP, "", "Lapptentive/com/android/feedback/utils/VersionName;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VersionHistory {
    private final List<VersionHistoryItem> items;
    private final TimeSource timeSource;

    /* JADX WARN: Illegal instructions before constructor call */
    public VersionHistory() {
        List list = null;
        this(list, list, 3, list);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final TimeSource getTimeSource() {
        return this.timeSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VersionHistory copy$default(VersionHistory versionHistory, List list, TimeSource timeSource, int i, Object obj) {
        if ((i & 1) != 0) {
            list = versionHistory.items;
        }
        if ((i & 2) != 0) {
            timeSource = versionHistory.timeSource;
        }
        return versionHistory.copy(list, timeSource);
    }

    public final List<VersionHistoryItem> component1$apptentive_feedback_release() {
        return this.items;
    }

    public final VersionHistory copy(List<VersionHistoryItem> items, TimeSource timeSource) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        return new VersionHistory(items, timeSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionHistory)) {
            return false;
        }
        VersionHistory versionHistory = (VersionHistory) other;
        return Intrinsics.areEqual(this.items, versionHistory.items) && Intrinsics.areEqual(this.timeSource, versionHistory.timeSource);
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.timeSource.hashCode();
    }

    public String toString() {
        return "VersionHistory(items=" + this.items + ", timeSource=" + this.timeSource + ')';
    }

    public VersionHistory(List<VersionHistoryItem> list, TimeSource timeSource) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        this.items = list;
        this.timeSource = timeSource;
    }

    public /* synthetic */ VersionHistory(List list, TimeSource timeSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? DefaultTimeSource.INSTANCE : timeSource);
    }

    public final List<VersionHistoryItem> getItems$apptentive_feedback_release() {
        return this.items;
    }

    public final VersionHistory updateVersionHistory(double timestamp, long versionCode, String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        VersionHistoryItem versionHistoryItem = new VersionHistoryItem(timestamp, versionCode, versionName);
        return this.items.indexOf(versionHistoryItem) != -1 ? this : copy$default(this, ListExtensionsKt.copyAndAdd(this.items, versionHistoryItem), null, 2, null);
    }

    public final DateTime getTimeAtInstallTotal() {
        VersionHistoryItem versionHistoryItem = (VersionHistoryItem) CollectionsKt.firstOrNull(this.items);
        return new DateTime(versionHistoryItem != null ? versionHistoryItem.getTimestamp() : this.timeSource.getTimeSeconds());
    }

    public final DateTime getTimeAtInstallForVersionCode(long versionCode) {
        for (VersionHistoryItem versionHistoryItem : this.items) {
            if (versionHistoryItem.getVersionCode() == versionCode) {
                return new DateTime(versionHistoryItem.getTimestamp());
            }
        }
        return new DateTime(this.timeSource.getTimeSeconds());
    }

    public final DateTime getTimeAtInstallForVersionName(String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        for (VersionHistoryItem versionHistoryItem : this.items) {
            if (Intrinsics.areEqual(versionHistoryItem.getVersionName(), versionName)) {
                return new DateTime(versionHistoryItem.getTimestamp());
            }
        }
        return new DateTime(this.timeSource.getTimeSeconds());
    }

    public final boolean isUpdateForVersionCode() {
        List<VersionHistoryItem> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((VersionHistoryItem) it.next()).getVersionCode()));
        }
        return CollectionsKt.toSet(arrayList).size() > 1;
    }

    public final boolean isUpdateForVersionName() {
        List<VersionHistoryItem> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((VersionHistoryItem) it.next()).getVersionName());
        }
        return CollectionsKt.toSet(arrayList).size() > 1;
    }

    public final VersionHistoryItem getLastVersionSeen() {
        return (VersionHistoryItem) CollectionsKt.lastOrNull(this.items);
    }
}
