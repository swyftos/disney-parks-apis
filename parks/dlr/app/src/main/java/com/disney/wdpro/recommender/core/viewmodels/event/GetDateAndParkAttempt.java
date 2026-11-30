package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.DateParkEntitlement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ@\u0010\u000e\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/GetDateAndParkAttempt;", "", "Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "dateParkEntitlements", "<init>", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "copy", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;)Lcom/disney/wdpro/recommender/core/viewmodels/event/GetDateAndParkAttempt;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getConflicts", "getDateParkEntitlements", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetDateAndParkAttempt {
    public static final int $stable = 8;

    @NotNull
    private final m0<Conflict[]> conflicts;

    @NotNull
    private final m0<List<DateParkEntitlement>> dateParkEntitlements;

    public GetDateAndParkAttempt(@NotNull m0<Conflict[]> m0Var, @NotNull m0<List<DateParkEntitlement>> m0Var2) {
        Intrinsics.checkNotNullParameter(m0Var, "conflicts");
        Intrinsics.checkNotNullParameter(m0Var2, "dateParkEntitlements");
        this.conflicts = m0Var;
        this.dateParkEntitlements = m0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetDateAndParkAttempt copy$default(GetDateAndParkAttempt getDateAndParkAttempt, m0 m0Var, m0 m0Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = getDateAndParkAttempt.conflicts;
        }
        if ((i & 2) != 0) {
            m0Var2 = getDateAndParkAttempt.dateParkEntitlements;
        }
        return getDateAndParkAttempt.copy(m0Var, m0Var2);
    }

    @NotNull
    public final m0<Conflict[]> component1() {
        return this.conflicts;
    }

    @NotNull
    public final m0<List<DateParkEntitlement>> component2() {
        return this.dateParkEntitlements;
    }

    @NotNull
    public final GetDateAndParkAttempt copy(@NotNull m0<Conflict[]> conflicts, @NotNull m0<List<DateParkEntitlement>> dateParkEntitlements) {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        Intrinsics.checkNotNullParameter(dateParkEntitlements, "dateParkEntitlements");
        return new GetDateAndParkAttempt(conflicts, dateParkEntitlements);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetDateAndParkAttempt)) {
            return false;
        }
        GetDateAndParkAttempt getDateAndParkAttempt = (GetDateAndParkAttempt) other;
        return Intrinsics.areEqual(this.conflicts, getDateAndParkAttempt.conflicts) && Intrinsics.areEqual(this.dateParkEntitlements, getDateAndParkAttempt.dateParkEntitlements);
    }

    @NotNull
    public final m0<Conflict[]> getConflicts() {
        return this.conflicts;
    }

    @NotNull
    public final m0<List<DateParkEntitlement>> getDateParkEntitlements() {
        return this.dateParkEntitlements;
    }

    public int hashCode() {
        return (this.conflicts.hashCode() * 31) + this.dateParkEntitlements.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetDateAndParkAttempt(conflicts=" + this.conflicts + ", dateParkEntitlements=" + this.dateParkEntitlements + ")";
    }
}
