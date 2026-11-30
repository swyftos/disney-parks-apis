package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.services.model.GuestType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/OnboardingFlowV3Attempt;", "", "Landroidx/lifecycle/m0;", "", "hasOnboarded", "Lcom/disney/wdpro/recommender/services/model/GuestType;", "primaryGuestType", "", "error", "<init>", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/String;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "component3", "()Ljava/lang/String;", "copy", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/viewmodels/event/OnboardingFlowV3Attempt;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getHasOnboarded", "getPrimaryGuestType", "Ljava/lang/String;", "getError", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnboardingFlowV3Attempt {
    public static final int $stable = 8;

    @Nullable
    private final String error;

    @NotNull
    private final m0<Boolean> hasOnboarded;

    @NotNull
    private final m0<GuestType> primaryGuestType;

    public OnboardingFlowV3Attempt(@NotNull m0<Boolean> m0Var, @NotNull m0<GuestType> m0Var2, @Nullable String str) {
        Intrinsics.checkNotNullParameter(m0Var, "hasOnboarded");
        Intrinsics.checkNotNullParameter(m0Var2, "primaryGuestType");
        this.hasOnboarded = m0Var;
        this.primaryGuestType = m0Var2;
        this.error = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnboardingFlowV3Attempt copy$default(OnboardingFlowV3Attempt onboardingFlowV3Attempt, m0 m0Var, m0 m0Var2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = onboardingFlowV3Attempt.hasOnboarded;
        }
        if ((i & 2) != 0) {
            m0Var2 = onboardingFlowV3Attempt.primaryGuestType;
        }
        if ((i & 4) != 0) {
            str = onboardingFlowV3Attempt.error;
        }
        return onboardingFlowV3Attempt.copy(m0Var, m0Var2, str);
    }

    @NotNull
    public final m0<Boolean> component1() {
        return this.hasOnboarded;
    }

    @NotNull
    public final m0<GuestType> component2() {
        return this.primaryGuestType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final OnboardingFlowV3Attempt copy(@NotNull m0<Boolean> hasOnboarded, @NotNull m0<GuestType> primaryGuestType, @Nullable String error) {
        Intrinsics.checkNotNullParameter(hasOnboarded, "hasOnboarded");
        Intrinsics.checkNotNullParameter(primaryGuestType, "primaryGuestType");
        return new OnboardingFlowV3Attempt(hasOnboarded, primaryGuestType, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingFlowV3Attempt)) {
            return false;
        }
        OnboardingFlowV3Attempt onboardingFlowV3Attempt = (OnboardingFlowV3Attempt) other;
        return Intrinsics.areEqual(this.hasOnboarded, onboardingFlowV3Attempt.hasOnboarded) && Intrinsics.areEqual(this.primaryGuestType, onboardingFlowV3Attempt.primaryGuestType) && Intrinsics.areEqual(this.error, onboardingFlowV3Attempt.error);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final m0<Boolean> getHasOnboarded() {
        return this.hasOnboarded;
    }

    @NotNull
    public final m0<GuestType> getPrimaryGuestType() {
        return this.primaryGuestType;
    }

    public int hashCode() {
        int iHashCode = ((this.hasOnboarded.hashCode() * 31) + this.primaryGuestType.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OnboardingFlowV3Attempt(hasOnboarded=" + this.hasOnboarded + ", primaryGuestType=" + this.primaryGuestType + ", error=" + this.error + ")";
    }

    public /* synthetic */ OnboardingFlowV3Attempt(m0 m0Var, m0 m0Var2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0Var, m0Var2, (i & 4) != 0 ? null : str);
    }
}
