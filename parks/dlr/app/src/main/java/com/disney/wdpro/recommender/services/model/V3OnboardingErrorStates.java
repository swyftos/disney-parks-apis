package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "", "failureToSavePreferences", "", "failureToSaveParty", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getFailureToSavePreferences", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFailureToSaveParty", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "equals", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3OnboardingErrorStates {

    @Nullable
    private final Boolean failureToSaveParty;

    @Nullable
    private final Boolean failureToSavePreferences;

    /* JADX WARN: Illegal instructions before constructor call */
    public V3OnboardingErrorStates() {
        Boolean bool = null;
        this(bool, bool, 3, bool);
    }

    public static /* synthetic */ V3OnboardingErrorStates copy$default(V3OnboardingErrorStates v3OnboardingErrorStates, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = v3OnboardingErrorStates.failureToSavePreferences;
        }
        if ((i & 2) != 0) {
            bool2 = v3OnboardingErrorStates.failureToSaveParty;
        }
        return v3OnboardingErrorStates.copy(bool, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getFailureToSavePreferences() {
        return this.failureToSavePreferences;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getFailureToSaveParty() {
        return this.failureToSaveParty;
    }

    @NotNull
    public final V3OnboardingErrorStates copy(@Nullable Boolean failureToSavePreferences, @Nullable Boolean failureToSaveParty) {
        return new V3OnboardingErrorStates(failureToSavePreferences, failureToSaveParty);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3OnboardingErrorStates)) {
            return false;
        }
        V3OnboardingErrorStates v3OnboardingErrorStates = (V3OnboardingErrorStates) other;
        return Intrinsics.areEqual(this.failureToSavePreferences, v3OnboardingErrorStates.failureToSavePreferences) && Intrinsics.areEqual(this.failureToSaveParty, v3OnboardingErrorStates.failureToSaveParty);
    }

    @Nullable
    public final Boolean getFailureToSaveParty() {
        return this.failureToSaveParty;
    }

    @Nullable
    public final Boolean getFailureToSavePreferences() {
        return this.failureToSavePreferences;
    }

    public int hashCode() {
        Boolean bool = this.failureToSavePreferences;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.failureToSaveParty;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3OnboardingErrorStates(failureToSavePreferences=" + this.failureToSavePreferences + ", failureToSaveParty=" + this.failureToSaveParty + ")";
    }

    public V3OnboardingErrorStates(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.failureToSavePreferences = bool;
        this.failureToSaveParty = bool2;
    }

    public /* synthetic */ V3OnboardingErrorStates(Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2);
    }
}
