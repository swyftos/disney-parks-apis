package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.services.model.GeniePlusEligibilityResponse;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0002\u0012\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u001e\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u001e\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ¦\u0001\u0010 \u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00022\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0018R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b.\u0010\u0015R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b/\u0010\u0015R%\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010)\u001a\u0004\b0\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u0010\u001dR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b3\u0010\u001dR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0011\u00101\u001a\u0004\b4\u0010\u001d¨\u00065"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/CheckGeniePlusEligibilityAttempt;", "", "Landroidx/lifecycle/m0;", "", "showGeniePlusUpsell", "", QueryParametersConstants.QP_GENIE_PLUS_PRICE, "geniePlusStopSales", "Lcom/disney/wdpro/recommender/services/model/GeniePlusEligibilityResponse$GuestType;", "geniePlusEligibilityGuestType", "", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "geniePlusNextAvailableEAExperiences", "", "geniePlusUnavailableExperienceIds", "geniePlusSalesStartTime", "geniePlusBannerState", "error", "<init>", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/Boolean;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "()Ljava/lang/String;", "component8", "component9", "copy", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/Boolean;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/viewmodels/event/CheckGeniePlusEligibilityAttempt;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getShowGeniePlusUpsell", "getGeniePlusPrice", "Ljava/lang/Boolean;", "getGeniePlusStopSales", "getGeniePlusEligibilityGuestType", "getGeniePlusNextAvailableEAExperiences", "getGeniePlusUnavailableExperienceIds", "Ljava/lang/String;", "getGeniePlusSalesStartTime", "getGeniePlusBannerState", "getError", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckGeniePlusEligibilityAttempt {
    public static final int $stable = 8;

    @Nullable
    private final String error;

    @Nullable
    private final String geniePlusBannerState;

    @NotNull
    private final m0<GeniePlusEligibilityResponse.GuestType> geniePlusEligibilityGuestType;

    @NotNull
    private final m0<NextAvailEAExperience[]> geniePlusNextAvailableEAExperiences;

    @NotNull
    private final m0<Float> geniePlusPrice;

    @Nullable
    private final String geniePlusSalesStartTime;

    @Nullable
    private final Boolean geniePlusStopSales;

    @NotNull
    private final m0<String[]> geniePlusUnavailableExperienceIds;

    @NotNull
    private final m0<Boolean> showGeniePlusUpsell;

    public CheckGeniePlusEligibilityAttempt(@NotNull m0<Boolean> m0Var, @NotNull m0<Float> m0Var2, @Nullable Boolean bool, @NotNull m0<GeniePlusEligibilityResponse.GuestType> m0Var3, @NotNull m0<NextAvailEAExperience[]> m0Var4, @NotNull m0<String[]> m0Var5, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(m0Var, "showGeniePlusUpsell");
        Intrinsics.checkNotNullParameter(m0Var2, QueryParametersConstants.QP_GENIE_PLUS_PRICE);
        Intrinsics.checkNotNullParameter(m0Var3, "geniePlusEligibilityGuestType");
        Intrinsics.checkNotNullParameter(m0Var4, "geniePlusNextAvailableEAExperiences");
        Intrinsics.checkNotNullParameter(m0Var5, "geniePlusUnavailableExperienceIds");
        this.showGeniePlusUpsell = m0Var;
        this.geniePlusPrice = m0Var2;
        this.geniePlusStopSales = bool;
        this.geniePlusEligibilityGuestType = m0Var3;
        this.geniePlusNextAvailableEAExperiences = m0Var4;
        this.geniePlusUnavailableExperienceIds = m0Var5;
        this.geniePlusSalesStartTime = str;
        this.geniePlusBannerState = str2;
        this.error = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckGeniePlusEligibilityAttempt copy$default(CheckGeniePlusEligibilityAttempt checkGeniePlusEligibilityAttempt, m0 m0Var, m0 m0Var2, Boolean bool, m0 m0Var3, m0 m0Var4, m0 m0Var5, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = checkGeniePlusEligibilityAttempt.showGeniePlusUpsell;
        }
        if ((i & 2) != 0) {
            m0Var2 = checkGeniePlusEligibilityAttempt.geniePlusPrice;
        }
        if ((i & 4) != 0) {
            bool = checkGeniePlusEligibilityAttempt.geniePlusStopSales;
        }
        if ((i & 8) != 0) {
            m0Var3 = checkGeniePlusEligibilityAttempt.geniePlusEligibilityGuestType;
        }
        if ((i & 16) != 0) {
            m0Var4 = checkGeniePlusEligibilityAttempt.geniePlusNextAvailableEAExperiences;
        }
        if ((i & 32) != 0) {
            m0Var5 = checkGeniePlusEligibilityAttempt.geniePlusUnavailableExperienceIds;
        }
        if ((i & 64) != 0) {
            str = checkGeniePlusEligibilityAttempt.geniePlusSalesStartTime;
        }
        if ((i & 128) != 0) {
            str2 = checkGeniePlusEligibilityAttempt.geniePlusBannerState;
        }
        if ((i & 256) != 0) {
            str3 = checkGeniePlusEligibilityAttempt.error;
        }
        String str4 = str2;
        String str5 = str3;
        m0 m0Var6 = m0Var5;
        String str6 = str;
        m0 m0Var7 = m0Var4;
        Boolean bool2 = bool;
        return checkGeniePlusEligibilityAttempt.copy(m0Var, m0Var2, bool2, m0Var3, m0Var7, m0Var6, str6, str4, str5);
    }

    @NotNull
    public final m0<Boolean> component1() {
        return this.showGeniePlusUpsell;
    }

    @NotNull
    public final m0<Float> component2() {
        return this.geniePlusPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getGeniePlusStopSales() {
        return this.geniePlusStopSales;
    }

    @NotNull
    public final m0<GeniePlusEligibilityResponse.GuestType> component4() {
        return this.geniePlusEligibilityGuestType;
    }

    @NotNull
    public final m0<NextAvailEAExperience[]> component5() {
        return this.geniePlusNextAvailableEAExperiences;
    }

    @NotNull
    public final m0<String[]> component6() {
        return this.geniePlusUnavailableExperienceIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final CheckGeniePlusEligibilityAttempt copy(@NotNull m0<Boolean> showGeniePlusUpsell, @NotNull m0<Float> geniePlusPrice, @Nullable Boolean geniePlusStopSales, @NotNull m0<GeniePlusEligibilityResponse.GuestType> geniePlusEligibilityGuestType, @NotNull m0<NextAvailEAExperience[]> geniePlusNextAvailableEAExperiences, @NotNull m0<String[]> geniePlusUnavailableExperienceIds, @Nullable String geniePlusSalesStartTime, @Nullable String geniePlusBannerState, @Nullable String error) {
        Intrinsics.checkNotNullParameter(showGeniePlusUpsell, "showGeniePlusUpsell");
        Intrinsics.checkNotNullParameter(geniePlusPrice, QueryParametersConstants.QP_GENIE_PLUS_PRICE);
        Intrinsics.checkNotNullParameter(geniePlusEligibilityGuestType, "geniePlusEligibilityGuestType");
        Intrinsics.checkNotNullParameter(geniePlusNextAvailableEAExperiences, "geniePlusNextAvailableEAExperiences");
        Intrinsics.checkNotNullParameter(geniePlusUnavailableExperienceIds, "geniePlusUnavailableExperienceIds");
        return new CheckGeniePlusEligibilityAttempt(showGeniePlusUpsell, geniePlusPrice, geniePlusStopSales, geniePlusEligibilityGuestType, geniePlusNextAvailableEAExperiences, geniePlusUnavailableExperienceIds, geniePlusSalesStartTime, geniePlusBannerState, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckGeniePlusEligibilityAttempt)) {
            return false;
        }
        CheckGeniePlusEligibilityAttempt checkGeniePlusEligibilityAttempt = (CheckGeniePlusEligibilityAttempt) other;
        return Intrinsics.areEqual(this.showGeniePlusUpsell, checkGeniePlusEligibilityAttempt.showGeniePlusUpsell) && Intrinsics.areEqual(this.geniePlusPrice, checkGeniePlusEligibilityAttempt.geniePlusPrice) && Intrinsics.areEqual(this.geniePlusStopSales, checkGeniePlusEligibilityAttempt.geniePlusStopSales) && Intrinsics.areEqual(this.geniePlusEligibilityGuestType, checkGeniePlusEligibilityAttempt.geniePlusEligibilityGuestType) && Intrinsics.areEqual(this.geniePlusNextAvailableEAExperiences, checkGeniePlusEligibilityAttempt.geniePlusNextAvailableEAExperiences) && Intrinsics.areEqual(this.geniePlusUnavailableExperienceIds, checkGeniePlusEligibilityAttempt.geniePlusUnavailableExperienceIds) && Intrinsics.areEqual(this.geniePlusSalesStartTime, checkGeniePlusEligibilityAttempt.geniePlusSalesStartTime) && Intrinsics.areEqual(this.geniePlusBannerState, checkGeniePlusEligibilityAttempt.geniePlusBannerState) && Intrinsics.areEqual(this.error, checkGeniePlusEligibilityAttempt.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @NotNull
    public final m0<GeniePlusEligibilityResponse.GuestType> getGeniePlusEligibilityGuestType() {
        return this.geniePlusEligibilityGuestType;
    }

    @NotNull
    public final m0<NextAvailEAExperience[]> getGeniePlusNextAvailableEAExperiences() {
        return this.geniePlusNextAvailableEAExperiences;
    }

    @NotNull
    public final m0<Float> getGeniePlusPrice() {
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

    @NotNull
    public final m0<String[]> getGeniePlusUnavailableExperienceIds() {
        return this.geniePlusUnavailableExperienceIds;
    }

    @NotNull
    public final m0<Boolean> getShowGeniePlusUpsell() {
        return this.showGeniePlusUpsell;
    }

    public int hashCode() {
        int iHashCode = ((this.showGeniePlusUpsell.hashCode() * 31) + this.geniePlusPrice.hashCode()) * 31;
        Boolean bool = this.geniePlusStopSales;
        int iHashCode2 = (((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.geniePlusEligibilityGuestType.hashCode()) * 31) + this.geniePlusNextAvailableEAExperiences.hashCode()) * 31) + this.geniePlusUnavailableExperienceIds.hashCode()) * 31;
        String str = this.geniePlusSalesStartTime;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.geniePlusBannerState;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.error;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckGeniePlusEligibilityAttempt(showGeniePlusUpsell=" + this.showGeniePlusUpsell + ", geniePlusPrice=" + this.geniePlusPrice + ", geniePlusStopSales=" + this.geniePlusStopSales + ", geniePlusEligibilityGuestType=" + this.geniePlusEligibilityGuestType + ", geniePlusNextAvailableEAExperiences=" + this.geniePlusNextAvailableEAExperiences + ", geniePlusUnavailableExperienceIds=" + this.geniePlusUnavailableExperienceIds + ", geniePlusSalesStartTime=" + this.geniePlusSalesStartTime + ", geniePlusBannerState=" + this.geniePlusBannerState + ", error=" + this.error + ")";
    }

    public /* synthetic */ CheckGeniePlusEligibilityAttempt(m0 m0Var, m0 m0Var2, Boolean bool, m0 m0Var3, m0 m0Var4, m0 m0Var5, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0Var, m0Var2, bool, m0Var3, m0Var4, m0Var5, str, str2, (i & 256) != 0 ? null : str3);
    }
}
