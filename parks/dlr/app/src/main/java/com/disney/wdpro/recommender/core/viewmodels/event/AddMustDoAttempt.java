package com.disney.wdpro.recommender.core.viewmodels.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/AddMustDoAttempt;", "", "itineraryItemId", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getItineraryItemId", "()Ljava/lang/String;", "getError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AddMustDoAttempt {
    public static final int $stable = 0;

    @Nullable
    private final String error;

    @Nullable
    private final String itineraryItemId;

    public AddMustDoAttempt(@Nullable String str, @Nullable String str2) {
        this.itineraryItemId = str;
        this.error = str2;
    }

    public static /* synthetic */ AddMustDoAttempt copy$default(AddMustDoAttempt addMustDoAttempt, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addMustDoAttempt.itineraryItemId;
        }
        if ((i & 2) != 0) {
            str2 = addMustDoAttempt.error;
        }
        return addMustDoAttempt.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItineraryItemId() {
        return this.itineraryItemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final AddMustDoAttempt copy(@Nullable String itineraryItemId, @Nullable String error) {
        return new AddMustDoAttempt(itineraryItemId, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddMustDoAttempt)) {
            return false;
        }
        AddMustDoAttempt addMustDoAttempt = (AddMustDoAttempt) other;
        return Intrinsics.areEqual(this.itineraryItemId, addMustDoAttempt.itineraryItemId) && Intrinsics.areEqual(this.error, addMustDoAttempt.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final String getItineraryItemId() {
        return this.itineraryItemId;
    }

    public int hashCode() {
        String str = this.itineraryItemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.error;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AddMustDoAttempt(itineraryItemId=" + this.itineraryItemId + ", error=" + this.error + ")";
    }

    public /* synthetic */ AddMustDoAttempt(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
