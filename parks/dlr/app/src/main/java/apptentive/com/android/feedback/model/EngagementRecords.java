package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.engagement.criteria.DateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u001b\u0012\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J3\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u00002\n\u0010\f\u001a\u00060\rj\u0002`\u000e2\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0002\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\n\u0010\f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0002\u0010!J\t\u0010\"\u001a\u00020\rHÖ\u0001J\u0013\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0002\u0010$R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006%"}, d2 = {"Lapptentive/com/android/feedback/model/EngagementRecords;", "Key", "", "records", "", "Lapptentive/com/android/feedback/model/EngagementRecord;", "(Ljava/util/Map;)V", "getRecords", "()Ljava/util/Map;", "addInvoke", "", "key", "versionName", "", "Lapptentive/com/android/feedback/utils/VersionName;", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "lastInvoked", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "(Ljava/lang/Object;Ljava/lang/String;JLapptentive/com/android/feedback/engagement/criteria/DateTime;)V", "component1", "copy", "equals", "", "other", "hashCode", "", "invokesForVersionCode", "(Ljava/lang/Object;J)J", "invokesForVersionName", "(Ljava/lang/Object;Ljava/lang/String;)J", "lastInvoke", "(Ljava/lang/Object;)Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "toString", "totalInvokes", "(Ljava/lang/Object;)J", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EngagementRecords<Key> {

    @NotNull
    private final Map<Key, EngagementRecord> records;

    /* JADX WARN: Illegal instructions before constructor call */
    public EngagementRecords() {
        Map map = null;
        this(map, 1, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EngagementRecords copy$default(EngagementRecords engagementRecords, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = engagementRecords.records;
        }
        return engagementRecords.copy(map);
    }

    public final void addInvoke(@NotNull Key key, @NotNull String versionName, long versionCode, @NotNull DateTime lastInvoked) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(lastInvoked, "lastInvoked");
        EngagementRecord engagementRecord = this.records.get(key);
        if (engagementRecord != null) {
            engagementRecord.addInvoke(versionCode, versionName, lastInvoked);
        } else {
            this.records.put(key, new EngagementRecord(versionCode, versionName, lastInvoked));
        }
    }

    @NotNull
    public final Map<Key, EngagementRecord> component1() {
        return this.records;
    }

    @NotNull
    public final EngagementRecords<Key> copy(@NotNull Map<Key, EngagementRecord> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        return new EngagementRecords<>(records);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EngagementRecords) && Intrinsics.areEqual(this.records, ((EngagementRecords) other).records);
    }

    @NotNull
    public final Map<Key, EngagementRecord> getRecords() {
        return this.records;
    }

    public int hashCode() {
        return this.records.hashCode();
    }

    public final long invokesForVersionCode(@NotNull Key key, long versionCode) {
        Long lInvokesForVersionCode;
        Intrinsics.checkNotNullParameter(key, "key");
        EngagementRecord engagementRecord = this.records.get(key);
        if (engagementRecord == null || (lInvokesForVersionCode = engagementRecord.invokesForVersionCode(versionCode)) == null) {
            return 0L;
        }
        return lInvokesForVersionCode.longValue();
    }

    public final long invokesForVersionName(@NotNull Key key, @NotNull String versionName) {
        Long lInvokesForVersionName;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        EngagementRecord engagementRecord = this.records.get(key);
        if (engagementRecord == null || (lInvokesForVersionName = engagementRecord.invokesForVersionName(versionName)) == null) {
            return 0L;
        }
        return lInvokesForVersionName.longValue();
    }

    @Nullable
    public final DateTime lastInvoke(@NotNull Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        EngagementRecord engagementRecord = this.records.get(key);
        if (engagementRecord != null) {
            return engagementRecord.getLastInvoked();
        }
        return null;
    }

    @NotNull
    public String toString() {
        return "EngagementRecords(records=" + this.records + ')';
    }

    public final long totalInvokes(@NotNull Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        EngagementRecord engagementRecord = this.records.get(key);
        if (engagementRecord != null) {
            return engagementRecord.getTotalInvokes();
        }
        return 0L;
    }

    public EngagementRecords(@NotNull Map<Key, EngagementRecord> map) {
        Intrinsics.checkNotNullParameter(map, "records");
        this.records = map;
    }

    public /* synthetic */ EngagementRecords(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : map);
    }
}
