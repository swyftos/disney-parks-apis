package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J,\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetDateAndParkResponse;", "", "dateParkEntitlements", "", "Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "conflict", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;Lcom/disney/wdpro/recommender/services/model/Conflict;)V", "getDateParkEntitlements", "()[Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "[Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;", "getConflict", "()Lcom/disney/wdpro/recommender/services/model/Conflict;", "equals", "", "other", "hashCode", "", "toString", "", "component1", "component2", "copy", "([Lcom/disney/wdpro/recommender/services/model/DateParkEntitlement;Lcom/disney/wdpro/recommender/services/model/Conflict;)Lcom/disney/wdpro/recommender/services/model/GetDateAndParkResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetDateAndParkResponse {

    @Nullable
    private final Conflict conflict;

    @Nullable
    private final DateParkEntitlement[] dateParkEntitlements;

    /* JADX WARN: Multi-variable type inference failed */
    public GetDateAndParkResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetDateAndParkResponse copy$default(GetDateAndParkResponse getDateAndParkResponse, DateParkEntitlement[] dateParkEntitlementArr, Conflict conflict, int i, Object obj) {
        if ((i & 1) != 0) {
            dateParkEntitlementArr = getDateAndParkResponse.dateParkEntitlements;
        }
        if ((i & 2) != 0) {
            conflict = getDateAndParkResponse.conflict;
        }
        return getDateAndParkResponse.copy(dateParkEntitlementArr, conflict);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DateParkEntitlement[] getDateParkEntitlements() {
        return this.dateParkEntitlements;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Conflict getConflict() {
        return this.conflict;
    }

    @NotNull
    public final GetDateAndParkResponse copy(@Nullable DateParkEntitlement[] dateParkEntitlements, @Nullable Conflict conflict) {
        return new GetDateAndParkResponse(dateParkEntitlements, conflict);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetDateAndParkResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetDateAndParkResponse");
            GetDateAndParkResponse getDateAndParkResponse = (GetDateAndParkResponse) other;
            if (Arrays.equals(this.dateParkEntitlements, getDateAndParkResponse.dateParkEntitlements) && Intrinsics.areEqual(this.conflict, getDateAndParkResponse.conflict)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Conflict getConflict() {
        return this.conflict;
    }

    @Nullable
    public final DateParkEntitlement[] getDateParkEntitlements() {
        return this.dateParkEntitlements;
    }

    public int hashCode() {
        return o.b(new Object[]{this.dateParkEntitlements, this.conflict});
    }

    @NotNull
    public String toString() {
        return "{dataParkEntitlements: " + this.dateParkEntitlements + ", conflct: " + this.conflict + "}";
    }

    public GetDateAndParkResponse(@Nullable DateParkEntitlement[] dateParkEntitlementArr, @Nullable Conflict conflict) {
        this.dateParkEntitlements = dateParkEntitlementArr;
        this.conflict = conflict;
    }

    public /* synthetic */ GetDateAndParkResponse(DateParkEntitlement[] dateParkEntitlementArr, Conflict conflict, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dateParkEntitlementArr, (i & 2) != 0 ? null : conflict);
    }
}
