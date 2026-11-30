package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.services.model.Conflict;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010Jn\u0010\u0015\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b!\u0010\u0010R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b\"\u0010\u0010R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b#\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/ValidatePartyAttempt;", "", "Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "conflicts", "", "showParkHopperToggle", "", "parkId", "initialParkId", "Lcom/disney/wdpro/recommender/core/model/PreferenceCategory;", "priorityExperiences", "<init>", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "component3", "component4", "component5", "copy", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;)Lcom/disney/wdpro/recommender/core/viewmodels/event/ValidatePartyAttempt;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getConflicts", "getShowParkHopperToggle", "getParkId", "getInitialParkId", "getPriorityExperiences", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ValidatePartyAttempt {
    public static final int $stable = 8;

    @NotNull
    private final m0<Conflict[]> conflicts;

    @NotNull
    private final m0<String> initialParkId;

    @NotNull
    private final m0<String> parkId;

    @NotNull
    private final m0<PreferenceCategory> priorityExperiences;

    @NotNull
    private final m0<Boolean> showParkHopperToggle;

    public ValidatePartyAttempt(@NotNull m0<Conflict[]> m0Var, @NotNull m0<Boolean> m0Var2, @NotNull m0<String> m0Var3, @NotNull m0<String> m0Var4, @NotNull m0<PreferenceCategory> m0Var5) {
        Intrinsics.checkNotNullParameter(m0Var, "conflicts");
        Intrinsics.checkNotNullParameter(m0Var2, "showParkHopperToggle");
        Intrinsics.checkNotNullParameter(m0Var3, "parkId");
        Intrinsics.checkNotNullParameter(m0Var4, "initialParkId");
        Intrinsics.checkNotNullParameter(m0Var5, "priorityExperiences");
        this.conflicts = m0Var;
        this.showParkHopperToggle = m0Var2;
        this.parkId = m0Var3;
        this.initialParkId = m0Var4;
        this.priorityExperiences = m0Var5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ValidatePartyAttempt copy$default(ValidatePartyAttempt validatePartyAttempt, m0 m0Var, m0 m0Var2, m0 m0Var3, m0 m0Var4, m0 m0Var5, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = validatePartyAttempt.conflicts;
        }
        if ((i & 2) != 0) {
            m0Var2 = validatePartyAttempt.showParkHopperToggle;
        }
        if ((i & 4) != 0) {
            m0Var3 = validatePartyAttempt.parkId;
        }
        if ((i & 8) != 0) {
            m0Var4 = validatePartyAttempt.initialParkId;
        }
        if ((i & 16) != 0) {
            m0Var5 = validatePartyAttempt.priorityExperiences;
        }
        m0 m0Var6 = m0Var5;
        m0 m0Var7 = m0Var3;
        return validatePartyAttempt.copy(m0Var, m0Var2, m0Var7, m0Var4, m0Var6);
    }

    @NotNull
    public final m0<Conflict[]> component1() {
        return this.conflicts;
    }

    @NotNull
    public final m0<Boolean> component2() {
        return this.showParkHopperToggle;
    }

    @NotNull
    public final m0<String> component3() {
        return this.parkId;
    }

    @NotNull
    public final m0<String> component4() {
        return this.initialParkId;
    }

    @NotNull
    public final m0<PreferenceCategory> component5() {
        return this.priorityExperiences;
    }

    @NotNull
    public final ValidatePartyAttempt copy(@NotNull m0<Conflict[]> conflicts, @NotNull m0<Boolean> showParkHopperToggle, @NotNull m0<String> parkId, @NotNull m0<String> initialParkId, @NotNull m0<PreferenceCategory> priorityExperiences) {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(showParkHopperToggle, "showParkHopperToggle");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(initialParkId, "initialParkId");
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        return new ValidatePartyAttempt(conflicts, showParkHopperToggle, parkId, initialParkId, priorityExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidatePartyAttempt)) {
            return false;
        }
        ValidatePartyAttempt validatePartyAttempt = (ValidatePartyAttempt) other;
        return Intrinsics.areEqual(this.conflicts, validatePartyAttempt.conflicts) && Intrinsics.areEqual(this.showParkHopperToggle, validatePartyAttempt.showParkHopperToggle) && Intrinsics.areEqual(this.parkId, validatePartyAttempt.parkId) && Intrinsics.areEqual(this.initialParkId, validatePartyAttempt.initialParkId) && Intrinsics.areEqual(this.priorityExperiences, validatePartyAttempt.priorityExperiences);
    }

    @NotNull
    public final m0<Conflict[]> getConflicts() {
        return this.conflicts;
    }

    @NotNull
    public final m0<String> getInitialParkId() {
        return this.initialParkId;
    }

    @NotNull
    public final m0<String> getParkId() {
        return this.parkId;
    }

    @NotNull
    public final m0<PreferenceCategory> getPriorityExperiences() {
        return this.priorityExperiences;
    }

    @NotNull
    public final m0<Boolean> getShowParkHopperToggle() {
        return this.showParkHopperToggle;
    }

    public int hashCode() {
        return (((((((this.conflicts.hashCode() * 31) + this.showParkHopperToggle.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.initialParkId.hashCode()) * 31) + this.priorityExperiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "ValidatePartyAttempt(conflicts=" + this.conflicts + ", showParkHopperToggle=" + this.showParkHopperToggle + ", parkId=" + this.parkId + ", initialParkId=" + this.initialParkId + ", priorityExperiences=" + this.priorityExperiences + ")";
    }
}
