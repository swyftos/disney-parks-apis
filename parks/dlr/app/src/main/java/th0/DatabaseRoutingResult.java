package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.EstimatedWaitTime;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: th0.l, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b\u0018\u0010%R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b#\u0010\u0010¨\u0006&"}, d2 = {"Lth0/l;", "", "", "id", "recordId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "failureType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "routingType", "failureReason", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;", "estimatedWaitTime", "parentEntryId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "f", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/RoutingFailureType;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "g", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/RoutingType;", "e", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/routing/EstimatedWaitTime;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseRoutingResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String recordId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final RoutingFailureType failureType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final RoutingType routingType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final String failureReason;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final EstimatedWaitTime estimatedWaitTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentEntryId;

    public DatabaseRoutingResult(@NotNull String str, @NotNull String str2, @NotNull RoutingFailureType routingFailureType, @NotNull RoutingType routingType, @NotNull String str3, @Nullable EstimatedWaitTime estimatedWaitTime, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "recordId");
        Intrinsics.checkNotNullParameter(routingFailureType, "failureType");
        Intrinsics.checkNotNullParameter(routingType, "routingType");
        Intrinsics.checkNotNullParameter(str3, "failureReason");
        Intrinsics.checkNotNullParameter(str4, "parentEntryId");
        this.id = str;
        this.recordId = str2;
        this.failureType = routingFailureType;
        this.routingType = routingType;
        this.failureReason = str3;
        this.estimatedWaitTime = estimatedWaitTime;
        this.parentEntryId = str4;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final EstimatedWaitTime getEstimatedWaitTime() {
        return this.estimatedWaitTime;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final RoutingFailureType getFailureType() {
        return this.failureType;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getParentEntryId() {
        return this.parentEntryId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseRoutingResult)) {
            return false;
        }
        DatabaseRoutingResult databaseRoutingResult = (DatabaseRoutingResult) other;
        return Intrinsics.areEqual(this.id, databaseRoutingResult.id) && Intrinsics.areEqual(this.recordId, databaseRoutingResult.recordId) && this.failureType == databaseRoutingResult.failureType && this.routingType == databaseRoutingResult.routingType && Intrinsics.areEqual(this.failureReason, databaseRoutingResult.failureReason) && Intrinsics.areEqual(this.estimatedWaitTime, databaseRoutingResult.estimatedWaitTime) && Intrinsics.areEqual(this.parentEntryId, databaseRoutingResult.parentEntryId);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final RoutingType getRoutingType() {
        return this.routingType;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.recordId.hashCode()) * 31) + this.failureType.hashCode()) * 31) + this.routingType.hashCode()) * 31) + this.failureReason.hashCode()) * 31;
        EstimatedWaitTime estimatedWaitTime = this.estimatedWaitTime;
        return ((iHashCode + (estimatedWaitTime == null ? 0 : estimatedWaitTime.hashCode())) * 31) + this.parentEntryId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseRoutingResult(id=" + this.id + ", recordId=" + this.recordId + ", failureType=" + this.failureType + ", routingType=" + this.routingType + ", failureReason=" + this.failureReason + ", estimatedWaitTime=" + this.estimatedWaitTime + ", parentEntryId=" + this.parentEntryId + ")";
    }
}
