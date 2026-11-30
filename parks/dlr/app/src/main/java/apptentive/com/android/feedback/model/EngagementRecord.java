package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.engagement.criteria.DateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0016\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nBM\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00030\r\u0012\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\u000fJ&\u0010\u0016\u001a\u00020\u00002\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\b\u001a\u00020\tJ\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\u0019\u0010\u0018\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00030\rHÂ\u0003J\u0019\u0010\u0019\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00030\rHÂ\u0003J\t\u0010\u001a\u001a\u00020\tHÂ\u0003JQ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00030\r2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u001f\u001a\u00020\tJ\u0006\u0010 \u001a\u00020\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0019\u0010#\u001a\u0004\u0018\u00010\u00032\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u00032\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0002\u0010&J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0010\u001a\u0012\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006("}, d2 = {"Lapptentive/com/android/feedback/model/EngagementRecord;", "", "versionCode", "", "Lapptentive/com/android/feedback/utils/VersionCode;", "versionName", "", "Lapptentive/com/android/feedback/utils/VersionName;", "lastInvoked", "Lapptentive/com/android/feedback/engagement/criteria/DateTime;", "(JLjava/lang/String;Lapptentive/com/android/feedback/engagement/criteria/DateTime;)V", "totalInvokes", "versionCodeLookup", "", "versionNameLookup", "(JLjava/util/Map;Ljava/util/Map;Lapptentive/com/android/feedback/engagement/criteria/DateTime;)V", "versionCodes", "", "getVersionCodes", "()Ljava/util/Map;", "versionNames", "getVersionNames", "addInvoke", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getLastInvoked", "getTotalInvokes", "hashCode", "", "invokesForVersionCode", "(J)Ljava/lang/Long;", "invokesForVersionName", "(Ljava/lang/String;)Ljava/lang/Long;", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EngagementRecord {

    @NotNull
    private DateTime lastInvoked;
    private long totalInvokes;

    @NotNull
    private final Map<Long, Long> versionCodeLookup;

    @NotNull
    private final Map<Long, Long> versionCodes;

    @NotNull
    private final Map<String, Long> versionNameLookup;

    @NotNull
    private final Map<String, Long> versionNames;

    public EngagementRecord() {
        this(0L, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final long getTotalInvokes() {
        return this.totalInvokes;
    }

    private final Map<Long, Long> component2() {
        return this.versionCodeLookup;
    }

    private final Map<String, Long> component3() {
        return this.versionNameLookup;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final DateTime getLastInvoked() {
        return this.lastInvoked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EngagementRecord copy$default(EngagementRecord engagementRecord, long j, Map map, Map map2, DateTime dateTime, int i, Object obj) {
        if ((i & 1) != 0) {
            j = engagementRecord.totalInvokes;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            map = engagementRecord.versionCodeLookup;
        }
        Map map3 = map;
        if ((i & 4) != 0) {
            map2 = engagementRecord.versionNameLookup;
        }
        Map map4 = map2;
        if ((i & 8) != 0) {
            dateTime = engagementRecord.lastInvoked;
        }
        return engagementRecord.copy(j2, map3, map4, dateTime);
    }

    @NotNull
    public final EngagementRecord addInvoke(long versionCode, @NotNull String versionName, @NotNull DateTime lastInvoked) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(lastInvoked, "lastInvoked");
        this.lastInvoked = lastInvoked;
        this.totalInvokes++;
        Map<Long, Long> map = this.versionCodeLookup;
        Long lValueOf = Long.valueOf(versionCode);
        Long l = map.get(Long.valueOf(versionCode));
        map.put(lValueOf, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
        Map<String, Long> map2 = this.versionNameLookup;
        Long l2 = map2.get(versionName);
        map2.put(versionName, Long.valueOf((l2 != null ? l2.longValue() : 0L) + 1));
        return this;
    }

    @NotNull
    public final EngagementRecord copy(long totalInvokes, @NotNull Map<Long, Long> versionCodeLookup, @NotNull Map<String, Long> versionNameLookup, @NotNull DateTime lastInvoked) {
        Intrinsics.checkNotNullParameter(versionCodeLookup, "versionCodeLookup");
        Intrinsics.checkNotNullParameter(versionNameLookup, "versionNameLookup");
        Intrinsics.checkNotNullParameter(lastInvoked, "lastInvoked");
        return new EngagementRecord(totalInvokes, versionCodeLookup, versionNameLookup, lastInvoked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngagementRecord)) {
            return false;
        }
        EngagementRecord engagementRecord = (EngagementRecord) other;
        return this.totalInvokes == engagementRecord.totalInvokes && Intrinsics.areEqual(this.versionCodeLookup, engagementRecord.versionCodeLookup) && Intrinsics.areEqual(this.versionNameLookup, engagementRecord.versionNameLookup) && Intrinsics.areEqual(this.lastInvoked, engagementRecord.lastInvoked);
    }

    @NotNull
    public final DateTime getLastInvoked() {
        return this.lastInvoked;
    }

    public final long getTotalInvokes() {
        return this.totalInvokes;
    }

    @NotNull
    public final Map<Long, Long> getVersionCodes() {
        return this.versionCodes;
    }

    @NotNull
    public final Map<String, Long> getVersionNames() {
        return this.versionNames;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.totalInvokes) * 31) + this.versionCodeLookup.hashCode()) * 31) + this.versionNameLookup.hashCode()) * 31) + this.lastInvoked.hashCode();
    }

    @Nullable
    public final Long invokesForVersionCode(long versionCode) {
        return this.versionCodeLookup.get(Long.valueOf(versionCode));
    }

    @Nullable
    public final Long invokesForVersionName(@NotNull String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return this.versionNameLookup.get(versionName);
    }

    @NotNull
    public String toString() {
        return "EngagementRecord(totalInvokes=" + this.totalInvokes + ", versionCodeLookup=" + this.versionCodeLookup + ", versionNameLookup=" + this.versionNameLookup + ", lastInvoked=" + this.lastInvoked + ')';
    }

    public EngagementRecord(long j, @NotNull Map<Long, Long> map, @NotNull Map<String, Long> map2, @NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(map, "versionCodeLookup");
        Intrinsics.checkNotNullParameter(map2, "versionNameLookup");
        Intrinsics.checkNotNullParameter(dateTime, "lastInvoked");
        this.totalInvokes = j;
        this.versionCodeLookup = map;
        this.versionNameLookup = map2;
        this.lastInvoked = dateTime;
        this.versionCodes = map;
        this.versionNames = map2;
    }

    public /* synthetic */ EngagementRecord(long j, Map map, Map map2, DateTime dateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? new LinkedHashMap() : map, (i & 4) != 0 ? new LinkedHashMap() : map2, (i & 8) != 0 ? new DateTime(0.0d) : dateTime);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EngagementRecord(long j, @NotNull String str, @NotNull DateTime dateTime) {
        this(1L, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Long.valueOf(j), 1L)}), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(str, 1L)}), dateTime);
        Intrinsics.checkNotNullParameter(str, "versionName");
        Intrinsics.checkNotNullParameter(dateTime, "lastInvoked");
    }
}
