package com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.copies;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J?\u0010\u0012\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/copies/DinePlanBalanceItemModelCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "issue", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "redeemed", "available", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "getIssue", "()Lkotlin/jvm/functions/Function1;", "getRedeemed", "getAvailable", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DinePlanBalanceItemModelCopy {
    public static final int $stable = 0;

    @NotNull
    private final String available;

    @NotNull
    private final Function1<Integer, String> issue;

    @NotNull
    private final Function1<Integer, String> redeemed;

    /* JADX WARN: Multi-variable type inference failed */
    public DinePlanBalanceItemModelCopy(@NotNull Function1<? super Integer, String> function1, @NotNull Function1<? super Integer, String> function2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(function1, "issue");
        Intrinsics.checkNotNullParameter(function2, "redeemed");
        Intrinsics.checkNotNullParameter(str, "available");
        this.issue = function1;
        this.redeemed = function2;
        this.available = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinePlanBalanceItemModelCopy copy$default(DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy, Function1 function1, Function1 function2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = dinePlanBalanceItemModelCopy.issue;
        }
        if ((i & 2) != 0) {
            function2 = dinePlanBalanceItemModelCopy.redeemed;
        }
        if ((i & 4) != 0) {
            str = dinePlanBalanceItemModelCopy.available;
        }
        return dinePlanBalanceItemModelCopy.copy(function1, function2, str);
    }

    @NotNull
    public final Function1<Integer, String> component1() {
        return this.issue;
    }

    @NotNull
    public final Function1<Integer, String> component2() {
        return this.redeemed;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvailable() {
        return this.available;
    }

    @NotNull
    public final DinePlanBalanceItemModelCopy copy(@NotNull Function1<? super Integer, String> issue, @NotNull Function1<? super Integer, String> redeemed, @NotNull String available) {
        Intrinsics.checkNotNullParameter(issue, "issue");
        Intrinsics.checkNotNullParameter(redeemed, "redeemed");
        Intrinsics.checkNotNullParameter(available, "available");
        return new DinePlanBalanceItemModelCopy(issue, redeemed, available);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlanBalanceItemModelCopy)) {
            return false;
        }
        DinePlanBalanceItemModelCopy dinePlanBalanceItemModelCopy = (DinePlanBalanceItemModelCopy) other;
        return Intrinsics.areEqual(this.issue, dinePlanBalanceItemModelCopy.issue) && Intrinsics.areEqual(this.redeemed, dinePlanBalanceItemModelCopy.redeemed) && Intrinsics.areEqual(this.available, dinePlanBalanceItemModelCopy.available);
    }

    @NotNull
    public final String getAvailable() {
        return this.available;
    }

    @NotNull
    public final Function1<Integer, String> getIssue() {
        return this.issue;
    }

    @NotNull
    public final Function1<Integer, String> getRedeemed() {
        return this.redeemed;
    }

    public int hashCode() {
        return (((this.issue.hashCode() * 31) + this.redeemed.hashCode()) * 31) + this.available.hashCode();
    }

    @NotNull
    public String toString() {
        return "DinePlanBalanceItemModelCopy(issue=" + this.issue + ", redeemed=" + this.redeemed + ", available=" + this.available + ")";
    }
}
