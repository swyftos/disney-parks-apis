package com.disney.wdpro.recommender.core.viewmodels.event;

import androidx.lifecycle.m0;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ6\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R#\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/GetAlternateItineraryItemsAttempt;", "", "Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "options", "", "success", "<init>", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;)V", "component1", "()Landroidx/lifecycle/m0;", "component2", "copy", "(Landroidx/lifecycle/m0;Landroidx/lifecycle/m0;)Lcom/disney/wdpro/recommender/core/viewmodels/event/GetAlternateItineraryItemsAttempt;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "getOptions", "getSuccess", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetAlternateItineraryItemsAttempt {
    public static final int $stable = 8;

    @NotNull
    private final m0<ItineraryItem[]> options;

    @NotNull
    private final m0<Boolean> success;

    public GetAlternateItineraryItemsAttempt(@NotNull m0<ItineraryItem[]> m0Var, @NotNull m0<Boolean> m0Var2) {
        Intrinsics.checkNotNullParameter(m0Var, "options");
        Intrinsics.checkNotNullParameter(m0Var2, "success");
        this.options = m0Var;
        this.success = m0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetAlternateItineraryItemsAttempt copy$default(GetAlternateItineraryItemsAttempt getAlternateItineraryItemsAttempt, m0 m0Var, m0 m0Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            m0Var = getAlternateItineraryItemsAttempt.options;
        }
        if ((i & 2) != 0) {
            m0Var2 = getAlternateItineraryItemsAttempt.success;
        }
        return getAlternateItineraryItemsAttempt.copy(m0Var, m0Var2);
    }

    @NotNull
    public final m0<ItineraryItem[]> component1() {
        return this.options;
    }

    @NotNull
    public final m0<Boolean> component2() {
        return this.success;
    }

    @NotNull
    public final GetAlternateItineraryItemsAttempt copy(@NotNull m0<ItineraryItem[]> options, @NotNull m0<Boolean> success) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(success, "success");
        return new GetAlternateItineraryItemsAttempt(options, success);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetAlternateItineraryItemsAttempt)) {
            return false;
        }
        GetAlternateItineraryItemsAttempt getAlternateItineraryItemsAttempt = (GetAlternateItineraryItemsAttempt) other;
        return Intrinsics.areEqual(this.options, getAlternateItineraryItemsAttempt.options) && Intrinsics.areEqual(this.success, getAlternateItineraryItemsAttempt.success);
    }

    @NotNull
    public final m0<ItineraryItem[]> getOptions() {
        return this.options;
    }

    @NotNull
    public final m0<Boolean> getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return (this.options.hashCode() * 31) + this.success.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetAlternateItineraryItemsAttempt(options=" + this.options + ", success=" + this.success + ")";
    }
}
