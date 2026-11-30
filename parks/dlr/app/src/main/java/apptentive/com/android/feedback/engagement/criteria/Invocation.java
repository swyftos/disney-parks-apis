package apptentive.com.android.feedback.engagement.criteria;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "", "interactionId", "", "criteria", "Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "(Ljava/lang/String;Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;)V", "getCriteria", "()Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "getInteractionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Invocation {

    @NotNull
    private final InteractionCriteria criteria;

    @NotNull
    private final String interactionId;

    public Invocation(@NotNull String str, @NotNull InteractionCriteria interactionCriteria) {
        Intrinsics.checkNotNullParameter(str, "interactionId");
        Intrinsics.checkNotNullParameter(interactionCriteria, "criteria");
        this.interactionId = str;
        this.criteria = interactionCriteria;
    }

    public static /* synthetic */ Invocation copy$default(Invocation invocation, String str, InteractionCriteria interactionCriteria, int i, Object obj) {
        if ((i & 1) != 0) {
            str = invocation.interactionId;
        }
        if ((i & 2) != 0) {
            interactionCriteria = invocation.criteria;
        }
        return invocation.copy(str, interactionCriteria);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInteractionId() {
        return this.interactionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InteractionCriteria getCriteria() {
        return this.criteria;
    }

    @NotNull
    public final Invocation copy(@NotNull String interactionId, @NotNull InteractionCriteria criteria) {
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        return new Invocation(interactionId, criteria);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Invocation)) {
            return false;
        }
        Invocation invocation = (Invocation) other;
        return Intrinsics.areEqual(this.interactionId, invocation.interactionId) && Intrinsics.areEqual(this.criteria, invocation.criteria);
    }

    @NotNull
    public final InteractionCriteria getCriteria() {
        return this.criteria;
    }

    @NotNull
    public final String getInteractionId() {
        return this.interactionId;
    }

    public int hashCode() {
        return (this.interactionId.hashCode() * 31) + this.criteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "Invocation(interactionId=" + this.interactionId + ", criteria=" + this.criteria + ')';
    }
}
