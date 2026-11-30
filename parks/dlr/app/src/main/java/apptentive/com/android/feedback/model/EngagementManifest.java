package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\b\u0012\f\b\u0002\u0010\n\u001a\u00060\u000bj\u0002`\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u001b\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\bHÆ\u0003J\r\u0010\u001c\u001a\u00060\u000bj\u0002`\fHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0003J]\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\b2\f\b\u0002\u0010\n\u001a\u00060\u000bj\u0002`\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\n\u001a\u00060\u000bj\u0002`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lapptentive/com/android/feedback/model/EngagementManifest;", "", "applicationId", "", "interactions", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "targets", "", "Lapptentive/com/android/feedback/model/InvocationData;", "expiry", "", "Lapptentive/com/android/core/TimeInterval;", "prefetch", "Ljava/net/URL;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;DLjava/util/List;)V", "getApplicationId", "()Ljava/lang/String;", "getExpiry", "()D", "getInteractions", "()Ljava/util/List;", "getPrefetch", "getTargets", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EngagementManifest {

    @NotNull
    private final String applicationId;
    private final double expiry;

    @NotNull
    private final List<InteractionData> interactions;

    @NotNull
    private final List<URL> prefetch;

    @NotNull
    private final Map<String, List<InvocationData>> targets;

    public EngagementManifest() {
        this(null, null, null, 0.0d, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EngagementManifest copy$default(EngagementManifest engagementManifest, String str, List list, Map map, double d, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = engagementManifest.applicationId;
        }
        if ((i & 2) != 0) {
            list = engagementManifest.interactions;
        }
        if ((i & 4) != 0) {
            map = engagementManifest.targets;
        }
        if ((i & 8) != 0) {
            d = engagementManifest.expiry;
        }
        if ((i & 16) != 0) {
            list2 = engagementManifest.prefetch;
        }
        List list3 = list2;
        Map map2 = map;
        return engagementManifest.copy(str, list, map2, d, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final List<InteractionData> component2() {
        return this.interactions;
    }

    @NotNull
    public final Map<String, List<InvocationData>> component3() {
        return this.targets;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getExpiry() {
        return this.expiry;
    }

    @NotNull
    public final List<URL> component5() {
        return this.prefetch;
    }

    @NotNull
    public final EngagementManifest copy(@NotNull String applicationId, @NotNull List<InteractionData> interactions, @NotNull Map<String, ? extends List<InvocationData>> targets, double expiry, @NotNull List<URL> prefetch) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(prefetch, "prefetch");
        return new EngagementManifest(applicationId, interactions, targets, expiry, prefetch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngagementManifest)) {
            return false;
        }
        EngagementManifest engagementManifest = (EngagementManifest) other;
        return Intrinsics.areEqual(this.applicationId, engagementManifest.applicationId) && Intrinsics.areEqual(this.interactions, engagementManifest.interactions) && Intrinsics.areEqual(this.targets, engagementManifest.targets) && Double.compare(this.expiry, engagementManifest.expiry) == 0 && Intrinsics.areEqual(this.prefetch, engagementManifest.prefetch);
    }

    @NotNull
    public final String getApplicationId() {
        return this.applicationId;
    }

    public final double getExpiry() {
        return this.expiry;
    }

    @NotNull
    public final List<InteractionData> getInteractions() {
        return this.interactions;
    }

    @NotNull
    public final List<URL> getPrefetch() {
        return this.prefetch;
    }

    @NotNull
    public final Map<String, List<InvocationData>> getTargets() {
        return this.targets;
    }

    public int hashCode() {
        return (((((((this.applicationId.hashCode() * 31) + this.interactions.hashCode()) * 31) + this.targets.hashCode()) * 31) + Double.hashCode(this.expiry)) * 31) + this.prefetch.hashCode();
    }

    @NotNull
    public String toString() {
        return "EngagementManifest(applicationId=" + this.applicationId + ", interactions=" + this.interactions + ", targets=" + this.targets + ", expiry=" + this.expiry + ", prefetch=" + this.prefetch + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EngagementManifest(@NotNull String str, @NotNull List<InteractionData> list, @NotNull Map<String, ? extends List<InvocationData>> map, double d, @NotNull List<URL> list2) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Intrinsics.checkNotNullParameter(list, "interactions");
        Intrinsics.checkNotNullParameter(map, "targets");
        Intrinsics.checkNotNullParameter(list2, "prefetch");
        this.applicationId = str;
        this.interactions = list;
        this.targets = map;
        this.expiry = d;
        this.prefetch = list2;
    }

    public /* synthetic */ EngagementManifest(String str, List list, Map map, double d, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
