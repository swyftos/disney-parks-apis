package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.IItinerary;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R!\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildExperienceSelectionAttempt;", "", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/recommender/services/model/IItinerary;", RecommenderConstants.ITINERARY_DOCUMENT, "", "error", "<init>", "(Landroidx/lifecycle/m0;Ljava/lang/String;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "()Ljava/lang/String;", "copy", "(Landroidx/lifecycle/m0;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/viewmodels/event/BuildExperienceSelectionAttempt;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getItinerary", "Ljava/lang/String;", "getError", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuildExperienceSelectionAttempt {
    public static final int $stable = 8;

    @Nullable
    private final String error;

    @Nullable
    private final m0<IItinerary> itinerary;

    public BuildExperienceSelectionAttempt(@Nullable m0<IItinerary> m0Var, @Nullable String str) {
        this.itinerary = m0Var;
        this.error = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BuildExperienceSelectionAttempt copy$default(BuildExperienceSelectionAttempt buildExperienceSelectionAttempt, m0 m0Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = buildExperienceSelectionAttempt.itinerary;
        }
        if ((i & 2) != 0) {
            str = buildExperienceSelectionAttempt.error;
        }
        return buildExperienceSelectionAttempt.copy(m0Var, str);
    }

    @Nullable
    public final m0<IItinerary> component1() {
        return this.itinerary;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final BuildExperienceSelectionAttempt copy(@Nullable m0<IItinerary> itinerary, @Nullable String error) {
        return new BuildExperienceSelectionAttempt(itinerary, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildExperienceSelectionAttempt)) {
            return false;
        }
        BuildExperienceSelectionAttempt buildExperienceSelectionAttempt = (BuildExperienceSelectionAttempt) other;
        return Intrinsics.areEqual(this.itinerary, buildExperienceSelectionAttempt.itinerary) && Intrinsics.areEqual(this.error, buildExperienceSelectionAttempt.error);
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
        int iHashCode = (m0Var == null ? 0 : m0Var.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BuildExperienceSelectionAttempt(itinerary=" + this.itinerary + ", error=" + this.error + ")";
    }

    public /* synthetic */ BuildExperienceSelectionAttempt(m0 m0Var, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0Var, (i & 2) != 0 ? null : str);
    }
}
