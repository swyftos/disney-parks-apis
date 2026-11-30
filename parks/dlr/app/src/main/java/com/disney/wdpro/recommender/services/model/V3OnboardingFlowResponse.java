package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse;", "", "hasOnboarded", "", "guestType", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse$GuestType;", "hasEnteredPark", "<init>", "(ZLcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse$GuestType;Z)V", "getHasOnboarded", "()Z", "getGuestType", "()Lcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse$GuestType;", "getHasEnteredPark", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "GuestType", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3OnboardingFlowResponse {

    @Nullable
    private final GuestType guestType;
    private final boolean hasEnteredPark;
    private final boolean hasOnboarded;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3OnboardingFlowResponse$GuestType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DAY_GUEST", "RESORT_GUEST", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum GuestType {
        DAY_GUEST("DAY_GUEST"),
        RESORT_GUEST("RESORT_GUEST");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        GuestType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<GuestType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public V3OnboardingFlowResponse(boolean z, @Nullable GuestType guestType, boolean z2) {
        this.hasOnboarded = z;
        this.guestType = guestType;
        this.hasEnteredPark = z2;
    }

    public static /* synthetic */ V3OnboardingFlowResponse copy$default(V3OnboardingFlowResponse v3OnboardingFlowResponse, boolean z, GuestType guestType, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = v3OnboardingFlowResponse.hasOnboarded;
        }
        if ((i & 2) != 0) {
            guestType = v3OnboardingFlowResponse.guestType;
        }
        if ((i & 4) != 0) {
            z2 = v3OnboardingFlowResponse.hasEnteredPark;
        }
        return v3OnboardingFlowResponse.copy(z, guestType, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestType getGuestType() {
        return this.guestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasEnteredPark() {
        return this.hasEnteredPark;
    }

    @NotNull
    public final V3OnboardingFlowResponse copy(boolean hasOnboarded, @Nullable GuestType guestType, boolean hasEnteredPark) {
        return new V3OnboardingFlowResponse(hasOnboarded, guestType, hasEnteredPark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3OnboardingFlowResponse)) {
            return false;
        }
        V3OnboardingFlowResponse v3OnboardingFlowResponse = (V3OnboardingFlowResponse) other;
        return this.hasOnboarded == v3OnboardingFlowResponse.hasOnboarded && this.guestType == v3OnboardingFlowResponse.guestType && this.hasEnteredPark == v3OnboardingFlowResponse.hasEnteredPark;
    }

    @Nullable
    public final GuestType getGuestType() {
        return this.guestType;
    }

    public final boolean getHasEnteredPark() {
        return this.hasEnteredPark;
    }

    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasOnboarded) * 31;
        GuestType guestType = this.guestType;
        return ((iHashCode + (guestType == null ? 0 : guestType.hashCode())) * 31) + Boolean.hashCode(this.hasEnteredPark);
    }

    @NotNull
    public String toString() {
        return "V3OnboardingFlowResponse(hasOnboarded=" + this.hasOnboarded + ", guestType=" + this.guestType + ", hasEnteredPark=" + this.hasEnteredPark + ")";
    }

    public /* synthetic */ V3OnboardingFlowResponse(boolean z, GuestType guestType, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : guestType, z2);
    }
}
