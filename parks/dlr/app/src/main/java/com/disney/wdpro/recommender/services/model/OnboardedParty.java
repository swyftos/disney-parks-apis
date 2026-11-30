package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/OnboardedParty;", "", RecommenderServiceConstants.PARK_ID, "", "guests", "", "Lcom/disney/wdpro/recommender/services/model/Guest;", "<init>", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Guest;)V", "getParkId", "()Ljava/lang/String;", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/Guest;", "[Lcom/disney/wdpro/recommender/services/model/Guest;", "component1", "component2", "copy", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/Guest;)Lcom/disney/wdpro/recommender/services/model/OnboardedParty;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class OnboardedParty {

    @Nullable
    private final Guest[] guests;

    @Nullable
    private final String parkId;

    /* JADX WARN: Multi-variable type inference failed */
    public OnboardedParty() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ OnboardedParty copy$default(OnboardedParty onboardedParty, String str, Guest[] guestArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onboardedParty.parkId;
        }
        if ((i & 2) != 0) {
            guestArr = onboardedParty.guests;
        }
        return onboardedParty.copy(str, guestArr);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Guest[] getGuests() {
        return this.guests;
    }

    @NotNull
    public final OnboardedParty copy(@Nullable String parkId, @Nullable Guest[] guests) {
        return new OnboardedParty(parkId, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardedParty)) {
            return false;
        }
        OnboardedParty onboardedParty = (OnboardedParty) other;
        return Intrinsics.areEqual(this.parkId, onboardedParty.parkId) && Intrinsics.areEqual(this.guests, onboardedParty.guests);
    }

    @Nullable
    public final Guest[] getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        String str = this.parkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Guest[] guestArr = this.guests;
        return iHashCode + (guestArr != null ? Arrays.hashCode(guestArr) : 0);
    }

    @NotNull
    public String toString() {
        return "OnboardedParty(parkId=" + this.parkId + ", guests=" + Arrays.toString(this.guests) + ")";
    }

    public OnboardedParty(@Nullable String str, @Nullable Guest[] guestArr) {
        this.parkId = str;
        this.guests = guestArr;
    }

    public /* synthetic */ OnboardedParty(String str, Guest[] guestArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : guestArr);
    }
}
