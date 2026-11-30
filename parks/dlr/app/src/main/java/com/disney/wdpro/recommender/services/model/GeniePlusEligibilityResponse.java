package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\nH\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0016\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003Jl\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001f¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityResponse;", "", "showGeniePlusUpsell", "", "geniePlusPrice", "", "nextAvailEAExperiences", "", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "nextAvailEAUnavailable", "", "geniePlusStopSales", "geniePlusSalesStartTime", "geniePlusBannerState", "<init>", "(ZLjava/lang/Float;[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getShowGeniePlusUpsell", "()Z", "getGeniePlusPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getNextAvailEAExperiences", "()[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "getNextAvailEAUnavailable", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getGeniePlusStopSales", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGeniePlusSalesStartTime", "()Ljava/lang/String;", "getGeniePlusBannerState", "equals", "other", "hashCode", "", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ZLjava/lang/Float;[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityResponse;", "GuestType", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GeniePlusEligibilityResponse {

    @Nullable
    private final String geniePlusBannerState;

    @Nullable
    private final Float geniePlusPrice;

    @Nullable
    private final String geniePlusSalesStartTime;

    @Nullable
    private final Boolean geniePlusStopSales;

    @Nullable
    private final NextAvailEAExperience[] nextAvailEAExperiences;

    @Nullable
    private final String[] nextAvailEAUnavailable;
    private final boolean showGeniePlusUpsell;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityResponse$GuestType;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TICKET", "PACKAGE", "PACKAGE_THIRD_PARTY", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum GuestType {
        TICKET("TICKET"),
        PACKAGE("PACKAGE"),
        PACKAGE_THIRD_PARTY("PACKAGE_THIRD_PARTY");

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

    public GeniePlusEligibilityResponse(boolean z, @Nullable Float f, @Nullable NextAvailEAExperience[] nextAvailEAExperienceArr, @Nullable String[] strArr, @Nullable Boolean bool, @Nullable String str, @Nullable String str2) {
        this.showGeniePlusUpsell = z;
        this.geniePlusPrice = f;
        this.nextAvailEAExperiences = nextAvailEAExperienceArr;
        this.nextAvailEAUnavailable = strArr;
        this.geniePlusStopSales = bool;
        this.geniePlusSalesStartTime = str;
        this.geniePlusBannerState = str2;
    }

    public static /* synthetic */ GeniePlusEligibilityResponse copy$default(GeniePlusEligibilityResponse geniePlusEligibilityResponse, boolean z, Float f, NextAvailEAExperience[] nextAvailEAExperienceArr, String[] strArr, Boolean bool, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = geniePlusEligibilityResponse.showGeniePlusUpsell;
        }
        if ((i & 2) != 0) {
            f = geniePlusEligibilityResponse.geniePlusPrice;
        }
        if ((i & 4) != 0) {
            nextAvailEAExperienceArr = geniePlusEligibilityResponse.nextAvailEAExperiences;
        }
        if ((i & 8) != 0) {
            strArr = geniePlusEligibilityResponse.nextAvailEAUnavailable;
        }
        if ((i & 16) != 0) {
            bool = geniePlusEligibilityResponse.geniePlusStopSales;
        }
        if ((i & 32) != 0) {
            str = geniePlusEligibilityResponse.geniePlusSalesStartTime;
        }
        if ((i & 64) != 0) {
            str2 = geniePlusEligibilityResponse.geniePlusBannerState;
        }
        String str3 = str;
        String str4 = str2;
        Boolean bool2 = bool;
        NextAvailEAExperience[] nextAvailEAExperienceArr2 = nextAvailEAExperienceArr;
        return geniePlusEligibilityResponse.copy(z, f, nextAvailEAExperienceArr2, strArr, bool2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowGeniePlusUpsell() {
        return this.showGeniePlusUpsell;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NextAvailEAExperience[] getNextAvailEAExperiences() {
        return this.nextAvailEAExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String[] getNextAvailEAUnavailable() {
        return this.nextAvailEAUnavailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getGeniePlusStopSales() {
        return this.geniePlusStopSales;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @NotNull
    public final GeniePlusEligibilityResponse copy(boolean showGeniePlusUpsell, @Nullable Float geniePlusPrice, @Nullable NextAvailEAExperience[] nextAvailEAExperiences, @Nullable String[] nextAvailEAUnavailable, @Nullable Boolean geniePlusStopSales, @Nullable String geniePlusSalesStartTime, @Nullable String geniePlusBannerState) {
        return new GeniePlusEligibilityResponse(showGeniePlusUpsell, geniePlusPrice, nextAvailEAExperiences, nextAvailEAUnavailable, geniePlusStopSales, geniePlusSalesStartTime, geniePlusBannerState);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GeniePlusEligibilityResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GeniePlusEligibilityResponse");
            GeniePlusEligibilityResponse geniePlusEligibilityResponse = (GeniePlusEligibilityResponse) other;
            if (Intrinsics.areEqual(this.geniePlusPrice, geniePlusEligibilityResponse.geniePlusPrice) && this.showGeniePlusUpsell == geniePlusEligibilityResponse.showGeniePlusUpsell && Intrinsics.areEqual(this.geniePlusStopSales, geniePlusEligibilityResponse.geniePlusStopSales) && Intrinsics.areEqual(this.geniePlusBannerState, geniePlusEligibilityResponse.geniePlusBannerState) && Intrinsics.areEqual(this.geniePlusSalesStartTime, geniePlusEligibilityResponse.geniePlusSalesStartTime) && Arrays.equals(this.nextAvailEAExperiences, geniePlusEligibilityResponse.nextAvailEAExperiences) && Arrays.equals(this.nextAvailEAUnavailable, geniePlusEligibilityResponse.nextAvailEAUnavailable)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    @Nullable
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @Nullable
    public final Boolean getGeniePlusStopSales() {
        return this.geniePlusStopSales;
    }

    @Nullable
    public final NextAvailEAExperience[] getNextAvailEAExperiences() {
        return this.nextAvailEAExperiences;
    }

    @Nullable
    public final String[] getNextAvailEAUnavailable() {
        return this.nextAvailEAUnavailable;
    }

    public final boolean getShowGeniePlusUpsell() {
        return this.showGeniePlusUpsell;
    }

    public int hashCode() {
        return o.b(new Object[]{Boolean.valueOf(this.showGeniePlusUpsell), this.geniePlusPrice, this.nextAvailEAExperiences, this.nextAvailEAUnavailable, this.geniePlusStopSales, this.geniePlusSalesStartTime, this.geniePlusBannerState});
    }

    @NotNull
    public String toString() {
        return "{showGeniePlusUpsellL " + this.showGeniePlusUpsell + ", geniePlusPrice: " + this.geniePlusPrice + ", nextAvailEAExperiences: " + this.nextAvailEAExperiences + ", nextAvailEAUnavailable: " + this.nextAvailEAUnavailable + ", geniePlusStopSales: " + this.geniePlusStopSales + "}";
    }

    public /* synthetic */ GeniePlusEligibilityResponse(boolean z, Float f, NextAvailEAExperience[] nextAvailEAExperienceArr, String[] strArr, Boolean bool, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : f, (i & 4) != 0 ? null : nextAvailEAExperienceArr, (i & 8) != 0 ? null : strArr, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : str2);
    }
}
