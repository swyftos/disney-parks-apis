package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015JB\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "", RecommenderServiceConstants.START_DATE_TIME, "", RecommenderServiceConstants.END_DATE_TIME, RecommenderServiceConstants.GUEST_IDS, "", "guests", "Lcom/disney/wdpro/recommender/services/model/Guest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Guest;)V", "getStartDateTime", "()Ljava/lang/String;", "setStartDateTime", "(Ljava/lang/String;)V", "getEndDateTime", "setEndDateTime", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/Guest;", "[Lcom/disney/wdpro/recommender/services/model/Guest;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Guest;)Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OnboardPartyRequest {

    @NotNull
    private String endDateTime;

    @NotNull
    private final String[] guestIds;

    @NotNull
    private final Guest[] guests;

    @NotNull
    private String startDateTime;

    public OnboardPartyRequest(@NotNull String str, @NotNull String str2, @NotNull String[] strArr, @NotNull Guest[] guestArr) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.END_DATE_TIME);
        Intrinsics.checkNotNullParameter(strArr, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(guestArr, "guests");
        this.startDateTime = str;
        this.endDateTime = str2;
        this.guestIds = strArr;
        this.guests = guestArr;
    }

    public static /* synthetic */ OnboardPartyRequest copy$default(OnboardPartyRequest onboardPartyRequest, String str, String str2, String[] strArr, Guest[] guestArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onboardPartyRequest.startDateTime;
        }
        if ((i & 2) != 0) {
            str2 = onboardPartyRequest.endDateTime;
        }
        if ((i & 4) != 0) {
            strArr = onboardPartyRequest.guestIds;
        }
        if ((i & 8) != 0) {
            guestArr = onboardPartyRequest.guests;
        }
        return onboardPartyRequest.copy(str, str2, strArr, guestArr);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Guest[] getGuests() {
        return this.guests;
    }

    @NotNull
    public final OnboardPartyRequest copy(@NotNull String startDateTime, @NotNull String endDateTime, @NotNull String[] guestIds, @NotNull Guest[] guests) {
        Intrinsics.checkNotNullParameter(startDateTime, RecommenderServiceConstants.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(endDateTime, RecommenderServiceConstants.END_DATE_TIME);
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new OnboardPartyRequest(startDateTime, endDateTime, guestIds, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardPartyRequest)) {
            return false;
        }
        OnboardPartyRequest onboardPartyRequest = (OnboardPartyRequest) other;
        return Intrinsics.areEqual(this.startDateTime, onboardPartyRequest.startDateTime) && Intrinsics.areEqual(this.endDateTime, onboardPartyRequest.endDateTime) && Intrinsics.areEqual(this.guestIds, onboardPartyRequest.guestIds) && Intrinsics.areEqual(this.guests, onboardPartyRequest.guests);
    }

    @NotNull
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final Guest[] getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        return (((((this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode()) * 31) + Arrays.hashCode(this.guestIds)) * 31) + Arrays.hashCode(this.guests);
    }

    public final void setEndDateTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDateTime = str;
    }

    public final void setStartDateTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startDateTime = str;
    }

    @NotNull
    public String toString() {
        return "OnboardPartyRequest(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", guestIds=" + Arrays.toString(this.guestIds) + ", guests=" + Arrays.toString(this.guests) + ")";
    }
}
