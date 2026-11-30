package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EngagementManifest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0006\u0012\f\b\u0002\u0010\t\u001a\u00060\nj\u0002`\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001b\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0006HÆ\u0003J\r\u0010\u0018\u001a\u00060\nj\u0002`\u000bHÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u0003HÆ\u0003JS\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u00062\f\b\u0002\u0010\t\u001a\u00060\nj\u0002`\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0015\u0010\t\u001a\u00060\nj\u0002`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/model/EngagementManifest;", "", "interactions", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "targets", "", "", "Lapptentive/com/android/feedback/model/InvocationData;", "expiry", "", "Lapptentive/com/android/core/TimeInterval;", FileStorageUtil.PREFETCH_DIR, "Ljava/net/URL;", "(Ljava/util/List;Ljava/util/Map;DLjava/util/List;)V", "getExpiry", "()D", "getInteractions", "()Ljava/util/List;", "getPrefetch", "getTargets", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EngagementManifest {
    private final double expiry;
    private final List<InteractionData> interactions;
    private final List<URL> prefetch;
    private final Map<String, List<InvocationData>> targets;

    public EngagementManifest() {
        this(null, null, FolioConstants.AMOUNT_ZERO, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EngagementManifest copy$default(EngagementManifest engagementManifest, List list, Map map, double d, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = engagementManifest.interactions;
        }
        if ((i & 2) != 0) {
            map = engagementManifest.targets;
        }
        if ((i & 4) != 0) {
            d = engagementManifest.expiry;
        }
        if ((i & 8) != 0) {
            list2 = engagementManifest.prefetch;
        }
        List list3 = list2;
        return engagementManifest.copy(list, map, d, list3);
    }

    public final List<InteractionData> component1() {
        return this.interactions;
    }

    public final Map<String, List<InvocationData>> component2() {
        return this.targets;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getExpiry() {
        return this.expiry;
    }

    public final List<URL> component4() {
        return this.prefetch;
    }

    public final EngagementManifest copy(List<InteractionData> interactions, Map<String, ? extends List<InvocationData>> targets, double expiry, List<URL> prefetch) {
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(prefetch, "prefetch");
        return new EngagementManifest(interactions, targets, expiry, prefetch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngagementManifest)) {
            return false;
        }
        EngagementManifest engagementManifest = (EngagementManifest) other;
        return Intrinsics.areEqual(this.interactions, engagementManifest.interactions) && Intrinsics.areEqual(this.targets, engagementManifest.targets) && Double.compare(this.expiry, engagementManifest.expiry) == 0 && Intrinsics.areEqual(this.prefetch, engagementManifest.prefetch);
    }

    public int hashCode() {
        return (((((this.interactions.hashCode() * 31) + this.targets.hashCode()) * 31) + Double.hashCode(this.expiry)) * 31) + this.prefetch.hashCode();
    }

    public String toString() {
        return "EngagementManifest(interactions=" + this.interactions + ", targets=" + this.targets + ", expiry=" + this.expiry + ", prefetch=" + this.prefetch + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EngagementManifest(List<InteractionData> interactions, Map<String, ? extends List<InvocationData>> targets, double d, List<URL> prefetch) {
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        Intrinsics.checkNotNullParameter(targets, "targets");
        Intrinsics.checkNotNullParameter(prefetch, "prefetch");
        this.interactions = interactions;
        this.targets = targets;
        this.expiry = d;
        this.prefetch = prefetch;
    }

    public /* synthetic */ EngagementManifest(List list, Map map, double d, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? FolioConstants.AMOUNT_ZERO : d, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<InteractionData> getInteractions() {
        return this.interactions;
    }

    public final Map<String, List<InvocationData>> getTargets() {
        return this.targets;
    }

    public final double getExpiry() {
        return this.expiry;
    }

    public final List<URL> getPrefetch() {
        return this.prefetch;
    }
}
