package com.disney.wdpro.dine.model;

import com.disney.wdpro.dine.util.DineCrashHelper;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/model/DineCalendarDaysResponse;", "Ljava/io/Serializable;", DineCrashHelper.DINE_SEARCH_DATE, "Lcom/disney/wdpro/dine/model/SearchDate;", "<init>", "(Lcom/disney/wdpro/dine/model/SearchDate;)V", "getSearchDate", "()Lcom/disney/wdpro/dine/model/SearchDate;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DineCalendarDaysResponse implements Serializable {

    @Nullable
    private final SearchDate searchDate;

    /* JADX WARN: Illegal instructions before constructor call */
    public DineCalendarDaysResponse() {
        SearchDate searchDate = null;
        this(searchDate, 1, searchDate);
    }

    public static /* synthetic */ DineCalendarDaysResponse copy$default(DineCalendarDaysResponse dineCalendarDaysResponse, SearchDate searchDate, int i, Object obj) {
        if ((i & 1) != 0) {
            searchDate = dineCalendarDaysResponse.searchDate;
        }
        return dineCalendarDaysResponse.copy(searchDate);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SearchDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final DineCalendarDaysResponse copy(@Nullable SearchDate searchDate) {
        return new DineCalendarDaysResponse(searchDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DineCalendarDaysResponse) && Intrinsics.areEqual(this.searchDate, ((DineCalendarDaysResponse) other).searchDate);
    }

    @Nullable
    public final SearchDate getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        SearchDate searchDate = this.searchDate;
        if (searchDate == null) {
            return 0;
        }
        return searchDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "DineCalendarDaysResponse(searchDate=" + this.searchDate + ")";
    }

    public DineCalendarDaysResponse(@Nullable SearchDate searchDate) {
        this.searchDate = searchDate;
    }

    public /* synthetic */ DineCalendarDaysResponse(SearchDate searchDate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : searchDate);
    }
}
