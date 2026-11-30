package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.core.model.ParkExperiencesData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/GetExperiencesAttempt;", "", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/recommender/core/model/ParkExperiencesData;", "parkExperiences", "<init>", "(Landroidx/lifecycle/m0;)V", "component1", "()Landroidx/lifecycle/m0;", "copy", "(Landroidx/lifecycle/m0;)Lcom/disney/wdpro/recommender/core/viewmodels/event/GetExperiencesAttempt;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getParkExperiences", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetExperiencesAttempt {
    public static final int $stable = 8;

    @NotNull
    private final m0<ParkExperiencesData> parkExperiences;

    public GetExperiencesAttempt(@NotNull m0<ParkExperiencesData> m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "parkExperiences");
        this.parkExperiences = m0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetExperiencesAttempt copy$default(GetExperiencesAttempt getExperiencesAttempt, m0 m0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = getExperiencesAttempt.parkExperiences;
        }
        return getExperiencesAttempt.copy(m0Var);
    }

    @NotNull
    public final m0<ParkExperiencesData> component1() {
        return this.parkExperiences;
    }

    @NotNull
    public final GetExperiencesAttempt copy(@NotNull m0<ParkExperiencesData> parkExperiences) {
        Intrinsics.checkNotNullParameter(parkExperiences, "parkExperiences");
        return new GetExperiencesAttempt(parkExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetExperiencesAttempt) && Intrinsics.areEqual(this.parkExperiences, ((GetExperiencesAttempt) other).parkExperiences);
    }

    @NotNull
    public final m0<ParkExperiencesData> getParkExperiences() {
        return this.parkExperiences;
    }

    public int hashCode() {
        return this.parkExperiences.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetExperiencesAttempt(parkExperiences=" + this.parkExperiences + ")";
    }
}
