package com.disney.wdpro.recommender.core.viewmodels.event;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/GetPersonalScheduleItemAttempt;", "", "personalScheduleItem", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "error", "", "<init>", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;Ljava/lang/String;)V", "getPersonalScheduleItem", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetPersonalScheduleItemAttempt {
    public static final int $stable = 8;

    @Nullable
    private final String error;

    @Nullable
    private final ItineraryItem personalScheduleItem;

    public GetPersonalScheduleItemAttempt(@Nullable ItineraryItem itineraryItem, @Nullable String str) {
        this.personalScheduleItem = itineraryItem;
        this.error = str;
    }

    public static /* synthetic */ GetPersonalScheduleItemAttempt copy$default(GetPersonalScheduleItemAttempt getPersonalScheduleItemAttempt, ItineraryItem itineraryItem, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            itineraryItem = getPersonalScheduleItemAttempt.personalScheduleItem;
        }
        if ((i & 2) != 0) {
            str = getPersonalScheduleItemAttempt.error;
        }
        return getPersonalScheduleItemAttempt.copy(itineraryItem, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryItem getPersonalScheduleItem() {
        return this.personalScheduleItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final GetPersonalScheduleItemAttempt copy(@Nullable ItineraryItem personalScheduleItem, @Nullable String error) {
        return new GetPersonalScheduleItemAttempt(personalScheduleItem, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPersonalScheduleItemAttempt)) {
            return false;
        }
        GetPersonalScheduleItemAttempt getPersonalScheduleItemAttempt = (GetPersonalScheduleItemAttempt) other;
        return Intrinsics.areEqual(this.personalScheduleItem, getPersonalScheduleItemAttempt.personalScheduleItem) && Intrinsics.areEqual(this.error, getPersonalScheduleItemAttempt.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final ItineraryItem getPersonalScheduleItem() {
        return this.personalScheduleItem;
    }

    public int hashCode() {
        ItineraryItem itineraryItem = this.personalScheduleItem;
        int iHashCode = (itineraryItem == null ? 0 : itineraryItem.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetPersonalScheduleItemAttempt(personalScheduleItem=" + this.personalScheduleItem + ", error=" + this.error + ")";
    }

    public /* synthetic */ GetPersonalScheduleItemAttempt(ItineraryItem itineraryItem, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(itineraryItem, (i & 2) != 0 ? null : str);
    }
}
