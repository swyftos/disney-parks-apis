package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JB\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010!R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetLinkedGuestsResponse;", "", "guests", "", "Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "hasOnboarded", "", "lastOnboardedEndDateTime", "", "maxSelectionCount", "", "<init>", "([Lcom/disney/wdpro/recommender/services/model/LinkedGuest;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)V", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "[Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "getHasOnboarded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastOnboardedEndDateTime", "()Ljava/lang/String;", "getMaxSelectionCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "equals", "other", "hashCode", "toString", "component1", "component2", "component3", "component4", "copy", "([Lcom/disney/wdpro/recommender/services/model/LinkedGuest;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/GetLinkedGuestsResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetLinkedGuestsResponse {

    @NotNull
    private final LinkedGuest[] guests;

    @Nullable
    private final Boolean hasOnboarded;

    @Nullable
    private final String lastOnboardedEndDateTime;

    @Nullable
    private final Integer maxSelectionCount;

    public GetLinkedGuestsResponse(@NotNull LinkedGuest[] linkedGuestArr, @Nullable Boolean bool, @Nullable String str, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(linkedGuestArr, "guests");
        this.guests = linkedGuestArr;
        this.hasOnboarded = bool;
        this.lastOnboardedEndDateTime = str;
        this.maxSelectionCount = num;
    }

    public static /* synthetic */ GetLinkedGuestsResponse copy$default(GetLinkedGuestsResponse getLinkedGuestsResponse, LinkedGuest[] linkedGuestArr, Boolean bool, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            linkedGuestArr = getLinkedGuestsResponse.guests;
        }
        if ((i & 2) != 0) {
            bool = getLinkedGuestsResponse.hasOnboarded;
        }
        if ((i & 4) != 0) {
            str = getLinkedGuestsResponse.lastOnboardedEndDateTime;
        }
        if ((i & 8) != 0) {
            num = getLinkedGuestsResponse.maxSelectionCount;
        }
        return getLinkedGuestsResponse.copy(linkedGuestArr, bool, str, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LinkedGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastOnboardedEndDateTime() {
        return this.lastOnboardedEndDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final GetLinkedGuestsResponse copy(@NotNull LinkedGuest[] guests, @Nullable Boolean hasOnboarded, @Nullable String lastOnboardedEndDateTime, @Nullable Integer maxSelectionCount) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new GetLinkedGuestsResponse(guests, hasOnboarded, lastOnboardedEndDateTime, maxSelectionCount);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetLinkedGuestsResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetLinkedGuestsResponse");
            GetLinkedGuestsResponse getLinkedGuestsResponse = (GetLinkedGuestsResponse) other;
            if (Arrays.equals(this.guests, getLinkedGuestsResponse.guests) && Intrinsics.areEqual(this.hasOnboarded, getLinkedGuestsResponse.hasOnboarded) && Intrinsics.areEqual(this.lastOnboardedEndDateTime, getLinkedGuestsResponse.lastOnboardedEndDateTime) && Intrinsics.areEqual(this.maxSelectionCount, getLinkedGuestsResponse.maxSelectionCount)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final LinkedGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    public final String getLastOnboardedEndDateTime() {
        return this.lastOnboardedEndDateTime;
    }

    @Nullable
    public final Integer getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    public int hashCode() {
        return o.b(new Object[]{this.guests, this.hasOnboarded, this.lastOnboardedEndDateTime, this.maxSelectionCount});
    }

    @NotNull
    public String toString() {
        return "{guests: " + this.guests + ", hasOnboarded: " + this.hasOnboarded + ", lastOnboardedEndDateTime: " + this.lastOnboardedEndDateTime + ", maxSelectionCount: " + this.maxSelectionCount + "}";
    }

    public /* synthetic */ GetLinkedGuestsResponse(LinkedGuest[] linkedGuestArr, Boolean bool, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(linkedGuestArr, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num);
    }
}
