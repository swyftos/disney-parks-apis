package apptentive.com.android.feedback.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J)\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/model/InvocationData;", "", "interactionId", "", "criteria", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getCriteria", "()Ljava/util/Map;", "getInteractionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InvocationData {

    @NotNull
    private final Map<String, Object> criteria;

    @NotNull
    private final String interactionId;

    public InvocationData(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "interactionId");
        Intrinsics.checkNotNullParameter(map, "criteria");
        this.interactionId = str;
        this.criteria = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvocationData copy$default(InvocationData invocationData, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = invocationData.interactionId;
        }
        if ((i & 2) != 0) {
            map = invocationData.criteria;
        }
        return invocationData.copy(str, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInteractionId() {
        return this.interactionId;
    }

    @NotNull
    public final Map<String, Object> component2() {
        return this.criteria;
    }

    @NotNull
    public final InvocationData copy(@NotNull String interactionId, @NotNull Map<String, ? extends Object> criteria) {
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        return new InvocationData(interactionId, criteria);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvocationData)) {
            return false;
        }
        InvocationData invocationData = (InvocationData) other;
        return Intrinsics.areEqual(this.interactionId, invocationData.interactionId) && Intrinsics.areEqual(this.criteria, invocationData.criteria);
    }

    @NotNull
    public final Map<String, Object> getCriteria() {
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
        return "InvocationData(interactionId=" + this.interactionId + ", criteria=" + this.criteria + ')';
    }

    public /* synthetic */ InvocationData(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? MapsKt.emptyMap() : map);
    }
}
