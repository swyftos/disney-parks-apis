package com.disney.wdpro.itinerary_cache.model.entity;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0011R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryResponseEntity;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", "Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", "loggedInGuestId", "destinationId", "isOnBoardingPartyToday", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "friends", "profiles", "<init>", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;ZLcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)V", "getId", "()Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;", "getLoggedInGuestId", "getDestinationId", "setDestinationId", "(Lcom/disney/wdpro/itinerary_cache/security/SecurityStringWrapper;)V", "()Z", "setOnBoardingPartyToday", "(Z)V", "getFriends", "setFriends", "getProfiles", "setProfiles", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ItineraryResponseEntity {

    @Nullable
    private SecurityStringWrapper destinationId;

    @Nullable
    private SecurityStringWrapper friends;

    @NotNull
    private final SecurityStringWrapper id;
    private boolean isOnBoardingPartyToday;

    @NotNull
    private final SecurityStringWrapper loggedInGuestId;

    @Nullable
    private SecurityStringWrapper profiles;

    public ItineraryResponseEntity(@NotNull SecurityStringWrapper securityStringWrapper, @NotNull SecurityStringWrapper securityStringWrapper2, @Nullable SecurityStringWrapper securityStringWrapper3, boolean z, @Nullable SecurityStringWrapper securityStringWrapper4, @Nullable SecurityStringWrapper securityStringWrapper5) {
        Intrinsics.checkNotNullParameter(securityStringWrapper, "id");
        Intrinsics.checkNotNullParameter(securityStringWrapper2, "loggedInGuestId");
        this.id = securityStringWrapper;
        this.loggedInGuestId = securityStringWrapper2;
        this.destinationId = securityStringWrapper3;
        this.isOnBoardingPartyToday = z;
        this.friends = securityStringWrapper4;
        this.profiles = securityStringWrapper5;
    }

    public static /* synthetic */ ItineraryResponseEntity copy$default(ItineraryResponseEntity itineraryResponseEntity, SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, SecurityStringWrapper securityStringWrapper3, boolean z, SecurityStringWrapper securityStringWrapper4, SecurityStringWrapper securityStringWrapper5, int i, Object obj) {
        if ((i & 1) != 0) {
            securityStringWrapper = itineraryResponseEntity.id;
        }
        if ((i & 2) != 0) {
            securityStringWrapper2 = itineraryResponseEntity.loggedInGuestId;
        }
        if ((i & 4) != 0) {
            securityStringWrapper3 = itineraryResponseEntity.destinationId;
        }
        if ((i & 8) != 0) {
            z = itineraryResponseEntity.isOnBoardingPartyToday;
        }
        if ((i & 16) != 0) {
            securityStringWrapper4 = itineraryResponseEntity.friends;
        }
        if ((i & 32) != 0) {
            securityStringWrapper5 = itineraryResponseEntity.profiles;
        }
        SecurityStringWrapper securityStringWrapper6 = securityStringWrapper4;
        SecurityStringWrapper securityStringWrapper7 = securityStringWrapper5;
        return itineraryResponseEntity.copy(securityStringWrapper, securityStringWrapper2, securityStringWrapper3, z, securityStringWrapper6, securityStringWrapper7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SecurityStringWrapper getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SecurityStringWrapper getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SecurityStringWrapper getDestinationId() {
        return this.destinationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsOnBoardingPartyToday() {
        return this.isOnBoardingPartyToday;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SecurityStringWrapper getFriends() {
        return this.friends;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SecurityStringWrapper getProfiles() {
        return this.profiles;
    }

    @NotNull
    public final ItineraryResponseEntity copy(@NotNull SecurityStringWrapper id, @NotNull SecurityStringWrapper loggedInGuestId, @Nullable SecurityStringWrapper destinationId, boolean isOnBoardingPartyToday, @Nullable SecurityStringWrapper friends, @Nullable SecurityStringWrapper profiles) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(loggedInGuestId, "loggedInGuestId");
        return new ItineraryResponseEntity(id, loggedInGuestId, destinationId, isOnBoardingPartyToday, friends, profiles);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryResponseEntity)) {
            return false;
        }
        ItineraryResponseEntity itineraryResponseEntity = (ItineraryResponseEntity) other;
        return Intrinsics.areEqual(this.id, itineraryResponseEntity.id) && Intrinsics.areEqual(this.loggedInGuestId, itineraryResponseEntity.loggedInGuestId) && Intrinsics.areEqual(this.destinationId, itineraryResponseEntity.destinationId) && this.isOnBoardingPartyToday == itineraryResponseEntity.isOnBoardingPartyToday && Intrinsics.areEqual(this.friends, itineraryResponseEntity.friends) && Intrinsics.areEqual(this.profiles, itineraryResponseEntity.profiles);
    }

    @Nullable
    public final SecurityStringWrapper getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final SecurityStringWrapper getFriends() {
        return this.friends;
    }

    @NotNull
    public final SecurityStringWrapper getId() {
        return this.id;
    }

    @NotNull
    public final SecurityStringWrapper getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    @Nullable
    public final SecurityStringWrapper getProfiles() {
        return this.profiles;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.loggedInGuestId.hashCode()) * 31;
        SecurityStringWrapper securityStringWrapper = this.destinationId;
        int iHashCode2 = (((iHashCode + (securityStringWrapper == null ? 0 : securityStringWrapper.hashCode())) * 31) + Boolean.hashCode(this.isOnBoardingPartyToday)) * 31;
        SecurityStringWrapper securityStringWrapper2 = this.friends;
        int iHashCode3 = (iHashCode2 + (securityStringWrapper2 == null ? 0 : securityStringWrapper2.hashCode())) * 31;
        SecurityStringWrapper securityStringWrapper3 = this.profiles;
        return iHashCode3 + (securityStringWrapper3 != null ? securityStringWrapper3.hashCode() : 0);
    }

    public final boolean isOnBoardingPartyToday() {
        return this.isOnBoardingPartyToday;
    }

    public final void setDestinationId(@Nullable SecurityStringWrapper securityStringWrapper) {
        this.destinationId = securityStringWrapper;
    }

    public final void setFriends(@Nullable SecurityStringWrapper securityStringWrapper) {
        this.friends = securityStringWrapper;
    }

    public final void setOnBoardingPartyToday(boolean z) {
        this.isOnBoardingPartyToday = z;
    }

    public final void setProfiles(@Nullable SecurityStringWrapper securityStringWrapper) {
        this.profiles = securityStringWrapper;
    }

    @NotNull
    public String toString() {
        return "ItineraryResponseEntity(id=" + this.id + ", loggedInGuestId=" + this.loggedInGuestId + ", destinationId=" + this.destinationId + ", isOnBoardingPartyToday=" + this.isOnBoardingPartyToday + ", friends=" + this.friends + ", profiles=" + this.profiles + ")";
    }

    public /* synthetic */ ItineraryResponseEntity(SecurityStringWrapper securityStringWrapper, SecurityStringWrapper securityStringWrapper2, SecurityStringWrapper securityStringWrapper3, boolean z, SecurityStringWrapper securityStringWrapper4, SecurityStringWrapper securityStringWrapper5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(securityStringWrapper, securityStringWrapper2, (i & 4) != 0 ? null : securityStringWrapper3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : securityStringWrapper4, (i & 32) != 0 ? null : securityStringWrapper5);
    }
}
