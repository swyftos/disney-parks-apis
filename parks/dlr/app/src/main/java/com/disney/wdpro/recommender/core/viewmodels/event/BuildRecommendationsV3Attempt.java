package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.IItinerary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJB\u0010\u0010\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R!\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u0006\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildRecommendationsV3Attempt;", "", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", RecommenderConstants.ITINERARY_DOCUMENT, "", QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE, "", "error", "<init>", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/String;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "component3", "()Ljava/lang/String;", "copy", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildRecommendationsV3Attempt;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getItinerary", "Ljava/lang/String;", "getError", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuildRecommendationsV3Attempt {
    public static final int $stable = 8;

    @Nullable
    private final String error;

    @NotNull
    private final m0<Boolean> isParkHopEligible;

    @Nullable
    private final m0<IItinerary> itinerary;

    public BuildRecommendationsV3Attempt(@Nullable m0<IItinerary> m0Var, @NotNull m0<Boolean> m0Var2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(m0Var2, QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE);
        this.itinerary = m0Var;
        this.isParkHopEligible = m0Var2;
        this.error = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BuildRecommendationsV3Attempt copy$default(BuildRecommendationsV3Attempt buildRecommendationsV3Attempt, m0 m0Var, m0 m0Var2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = buildRecommendationsV3Attempt.itinerary;
        }
        if ((i & 2) != 0) {
            m0Var2 = buildRecommendationsV3Attempt.isParkHopEligible;
        }
        if ((i & 4) != 0) {
            str = buildRecommendationsV3Attempt.error;
        }
        return buildRecommendationsV3Attempt.copy(m0Var, m0Var2, str);
    }

    @Nullable
    public final m0<IItinerary> component1() {
        return this.itinerary;
    }

    @NotNull
    public final m0<Boolean> component2() {
        return this.isParkHopEligible;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final BuildRecommendationsV3Attempt copy(@Nullable m0<IItinerary> itinerary, @NotNull m0<Boolean> isParkHopEligible, @Nullable String error) {
        Intrinsics.checkNotNullParameter(isParkHopEligible, QueryParametersConstants.QP_IS_PARK_HOP_ELIGIBLE);
        return new BuildRecommendationsV3Attempt(itinerary, isParkHopEligible, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildRecommendationsV3Attempt)) {
            return false;
        }
        BuildRecommendationsV3Attempt buildRecommendationsV3Attempt = (BuildRecommendationsV3Attempt) other;
        return Intrinsics.areEqual(this.itinerary, buildRecommendationsV3Attempt.itinerary) && Intrinsics.areEqual(this.isParkHopEligible, buildRecommendationsV3Attempt.isParkHopEligible) && Intrinsics.areEqual(this.error, buildRecommendationsV3Attempt.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final m0<IItinerary> getItinerary() {
        return this.itinerary;
    }

    public int hashCode() {
        m0<IItinerary> m0Var = this.itinerary;
        int iHashCode = (((m0Var == null ? 0 : m0Var.hashCode()) * 31) + this.isParkHopEligible.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final m0<Boolean> isParkHopEligible() {
        return this.isParkHopEligible;
    }

    @NotNull
    public String toString() {
        return "BuildRecommendationsV3Attempt(itinerary=" + this.itinerary + ", isParkHopEligible=" + this.isParkHopEligible + ", error=" + this.error + ")";
    }

    public /* synthetic */ BuildRecommendationsV3Attempt(m0 m0Var, m0 m0Var2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0Var, m0Var2, (i & 4) != 0 ? null : str);
    }
}
