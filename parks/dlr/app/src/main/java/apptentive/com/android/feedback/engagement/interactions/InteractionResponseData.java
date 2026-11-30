package apptentive.com.android.feedback.engagement.interactions;

import apptentive.com.android.feedback.model.EngagementRecord;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/engagement/interactions/InteractionResponseData;", "", "responses", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "currentResponses", "record", "Lapptentive/com/android/feedback/model/EngagementRecord;", "(Ljava/util/Set;Ljava/util/Set;Lapptentive/com/android/feedback/model/EngagementRecord;)V", "getCurrentResponses", "()Ljava/util/Set;", "getRecord", "()Lapptentive/com/android/feedback/model/EngagementRecord;", "getResponses", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InteractionResponseData {

    @NotNull
    private final Set<InteractionResponse> currentResponses;

    @NotNull
    private final EngagementRecord record;

    @NotNull
    private final Set<InteractionResponse> responses;

    public InteractionResponseData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InteractionResponseData copy$default(InteractionResponseData interactionResponseData, Set set, Set set2, EngagementRecord engagementRecord, int i, Object obj) {
        if ((i & 1) != 0) {
            set = interactionResponseData.responses;
        }
        if ((i & 2) != 0) {
            set2 = interactionResponseData.currentResponses;
        }
        if ((i & 4) != 0) {
            engagementRecord = interactionResponseData.record;
        }
        return interactionResponseData.copy(set, set2, engagementRecord);
    }

    @NotNull
    public final Set<InteractionResponse> component1() {
        return this.responses;
    }

    @NotNull
    public final Set<InteractionResponse> component2() {
        return this.currentResponses;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EngagementRecord getRecord() {
        return this.record;
    }

    @NotNull
    public final InteractionResponseData copy(@NotNull Set<? extends InteractionResponse> responses, @NotNull Set<? extends InteractionResponse> currentResponses, @NotNull EngagementRecord record) {
        Intrinsics.checkNotNullParameter(responses, "responses");
        Intrinsics.checkNotNullParameter(currentResponses, "currentResponses");
        Intrinsics.checkNotNullParameter(record, "record");
        return new InteractionResponseData(responses, currentResponses, record);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractionResponseData)) {
            return false;
        }
        InteractionResponseData interactionResponseData = (InteractionResponseData) other;
        return Intrinsics.areEqual(this.responses, interactionResponseData.responses) && Intrinsics.areEqual(this.currentResponses, interactionResponseData.currentResponses) && Intrinsics.areEqual(this.record, interactionResponseData.record);
    }

    @NotNull
    public final Set<InteractionResponse> getCurrentResponses() {
        return this.currentResponses;
    }

    @NotNull
    public final EngagementRecord getRecord() {
        return this.record;
    }

    @NotNull
    public final Set<InteractionResponse> getResponses() {
        return this.responses;
    }

    public int hashCode() {
        return (((this.responses.hashCode() * 31) + this.currentResponses.hashCode()) * 31) + this.record.hashCode();
    }

    @NotNull
    public String toString() {
        return "InteractionResponseData(responses=" + this.responses + ", currentResponses=" + this.currentResponses + ", record=" + this.record + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InteractionResponseData(@NotNull Set<? extends InteractionResponse> set, @NotNull Set<? extends InteractionResponse> set2, @NotNull EngagementRecord engagementRecord) {
        Intrinsics.checkNotNullParameter(set, "responses");
        Intrinsics.checkNotNullParameter(set2, "currentResponses");
        Intrinsics.checkNotNullParameter(engagementRecord, "record");
        this.responses = set;
        this.currentResponses = set2;
        this.record = engagementRecord;
    }

    public /* synthetic */ InteractionResponseData(Set set, Set set2, EngagementRecord engagementRecord, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt.emptySet() : set2, (i & 4) != 0 ? new EngagementRecord(0L, null, null, null, 15, null) : engagementRecord);
    }
}
