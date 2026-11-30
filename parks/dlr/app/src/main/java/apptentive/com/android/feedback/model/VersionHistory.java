package apptentive.com.android.feedback.model;

import apptentive.com.android.core.k;
import apptentive.com.android.core.v;
import apptentive.com.android.feedback.engagement.criteria.DateTime;
import fb.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0013\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00152\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÀ\u0003¢\u0006\u0004\b\"\u0010#J*\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101¨\u00062"}, d2 = {"Lapptentive/com/android/feedback/model/VersionHistory;", "", "", "Lapptentive/com/android/feedback/model/VersionHistoryItem;", "items", "Lapptentive/com/android/core/v;", "timeSource", "<init>", "(Ljava/util/List;Lapptentive/com/android/core/v;)V", "component2", "()Lapptentive/com/android/core/v;", "", "timestamp", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionName;", "versionName", "updateVersionHistory", "(DJLjava/lang/String;)Lapptentive/com/android/feedback/model/VersionHistory;", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "getTimeAtInstallTotal", "()Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "getTimeAtInstallForVersionCode", "(J)Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "getTimeAtInstallForVersionName", "(Ljava/lang/String;)Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "", "isUpdateForVersionCode", "()Z", "isUpdateForVersionName", "getLastVersionSeen", "()Lapptentive/com/android/feedback/model/VersionHistoryItem;", "component1$apptentive_feedback_release", "()Ljava/util/List;", "component1", "copy", "(Ljava/util/List;Lapptentive/com/android/core/v;)Lapptentive/com/android/feedback/model/VersionHistory;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getItems$apptentive_feedback_release", "Lapptentive/com/android/core/v;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VersionHistory {

    @NotNull
    private final List<VersionHistoryItem> items;

    @NotNull
    private final v timeSource;

    /* JADX WARN: Illegal instructions before constructor call */
    public VersionHistory() {
        List list = null;
        this(list, list, 3, list);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final v getTimeSource() {
        return this.timeSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VersionHistory copy$default(VersionHistory versionHistory, List list, v vVar, int i, Object obj) {
        if ((i & 1) != 0) {
            list = versionHistory.items;
        }
        if ((i & 2) != 0) {
            vVar = versionHistory.timeSource;
        }
        return versionHistory.copy(list, vVar);
    }

    @NotNull
    public final List<VersionHistoryItem> component1$apptentive_feedback_release() {
        return this.items;
    }

    @NotNull
    public final VersionHistory copy(@NotNull List<VersionHistoryItem> items, @NotNull v timeSource) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        return new VersionHistory(items, timeSource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionHistory)) {
            return false;
        }
        VersionHistory versionHistory = (VersionHistory) other;
        return Intrinsics.areEqual(this.items, versionHistory.items) && Intrinsics.areEqual(this.timeSource, versionHistory.timeSource);
    }

    @NotNull
    public final List<VersionHistoryItem> getItems$apptentive_feedback_release() {
        return this.items;
    }

    @Nullable
    public final VersionHistoryItem getLastVersionSeen() {
        return (VersionHistoryItem) CollectionsKt.lastOrNull(this.items);
    }

    @NotNull
    public final DateTime getTimeAtInstallForVersionCode(long versionCode) {
        for (VersionHistoryItem versionHistoryItem : this.items) {
            if (versionHistoryItem.getVersionCode() == versionCode) {
                return new DateTime(versionHistoryItem.getTimestamp());
            }
        }
        return new DateTime(this.timeSource.a());
    }

    @NotNull
    public final DateTime getTimeAtInstallForVersionName(@NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        for (VersionHistoryItem versionHistoryItem : this.items) {
            if (Intrinsics.areEqual(versionHistoryItem.getVersionName(), versionName)) {
                return new DateTime(versionHistoryItem.getTimestamp());
            }
        }
        return new DateTime(this.timeSource.a());
    }

    @NotNull
    public final DateTime getTimeAtInstallTotal() {
        VersionHistoryItem versionHistoryItem = (VersionHistoryItem) CollectionsKt.firstOrNull(this.items);
        return new DateTime(versionHistoryItem != null ? versionHistoryItem.getTimestamp() : this.timeSource.a());
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.timeSource.hashCode();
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

    @NotNull
    public String toString() {
        return "VersionHistory(items=" + this.items + ", timeSource=" + this.timeSource + ')';
    }

    @NotNull
    public final VersionHistory updateVersionHistory(double timestamp, long versionCode, @NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        VersionHistoryItem versionHistoryItem = new VersionHistoryItem(timestamp, versionCode, versionName);
        return this.items.indexOf(versionHistoryItem) != -1 ? this : copy$default(this, c.a(this.items, versionHistoryItem), null, 2, null);
    }

    public VersionHistory(@NotNull List<VersionHistoryItem> list, @NotNull v vVar) {
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(vVar, "timeSource");
        this.items = list;
        this.timeSource = vVar;
    }

    public /* synthetic */ VersionHistory(List list, v vVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? k.a : vVar);
    }
}
