package com.disney.wdpro.sag.bag.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/bag/components/MobileCheckoutSwipeableBagItemAnalytics;", "", "onClickSwipeableRemove", "Lkotlin/Function0;", "", "onRemoveDialogConfirm", "onRemoveDialogCancel", "onRemoveDialogDismiss", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnClickSwipeableRemove", "()Lkotlin/jvm/functions/Function0;", "getOnRemoveDialogConfirm", "getOnRemoveDialogCancel", "getOnRemoveDialogDismiss", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MobileCheckoutSwipeableBagItemAnalytics {
    public static final int $stable = 0;

    @NotNull
    private final Function0<Unit> onClickSwipeableRemove;

    @NotNull
    private final Function0<Unit> onRemoveDialogCancel;

    @NotNull
    private final Function0<Unit> onRemoveDialogConfirm;

    @Nullable
    private final Function0<Unit> onRemoveDialogDismiss;

    public MobileCheckoutSwipeableBagItemAnalytics(@NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @Nullable Function0<Unit> function3) {
        Intrinsics.checkNotNullParameter(function0, "onClickSwipeableRemove");
        Intrinsics.checkNotNullParameter(function1, "onRemoveDialogConfirm");
        Intrinsics.checkNotNullParameter(function2, "onRemoveDialogCancel");
        this.onClickSwipeableRemove = function0;
        this.onRemoveDialogConfirm = function1;
        this.onRemoveDialogCancel = function2;
        this.onRemoveDialogDismiss = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileCheckoutSwipeableBagItemAnalytics copy$default(MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = mobileCheckoutSwipeableBagItemAnalytics.onClickSwipeableRemove;
        }
        if ((i & 2) != 0) {
            function1 = mobileCheckoutSwipeableBagItemAnalytics.onRemoveDialogConfirm;
        }
        if ((i & 4) != 0) {
            function2 = mobileCheckoutSwipeableBagItemAnalytics.onRemoveDialogCancel;
        }
        if ((i & 8) != 0) {
            function3 = mobileCheckoutSwipeableBagItemAnalytics.onRemoveDialogDismiss;
        }
        return mobileCheckoutSwipeableBagItemAnalytics.copy(function0, function1, function2, function3);
    }

    @NotNull
    public final Function0<Unit> component1() {
        return this.onClickSwipeableRemove;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.onRemoveDialogConfirm;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.onRemoveDialogCancel;
    }

    @Nullable
    public final Function0<Unit> component4() {
        return this.onRemoveDialogDismiss;
    }

    @NotNull
    public final MobileCheckoutSwipeableBagItemAnalytics copy(@NotNull Function0<Unit> onClickSwipeableRemove, @NotNull Function0<Unit> onRemoveDialogConfirm, @NotNull Function0<Unit> onRemoveDialogCancel, @Nullable Function0<Unit> onRemoveDialogDismiss) {
        Intrinsics.checkNotNullParameter(onClickSwipeableRemove, "onClickSwipeableRemove");
        Intrinsics.checkNotNullParameter(onRemoveDialogConfirm, "onRemoveDialogConfirm");
        Intrinsics.checkNotNullParameter(onRemoveDialogCancel, "onRemoveDialogCancel");
        return new MobileCheckoutSwipeableBagItemAnalytics(onClickSwipeableRemove, onRemoveDialogConfirm, onRemoveDialogCancel, onRemoveDialogDismiss);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCheckoutSwipeableBagItemAnalytics)) {
            return false;
        }
        MobileCheckoutSwipeableBagItemAnalytics mobileCheckoutSwipeableBagItemAnalytics = (MobileCheckoutSwipeableBagItemAnalytics) other;
        return Intrinsics.areEqual(this.onClickSwipeableRemove, mobileCheckoutSwipeableBagItemAnalytics.onClickSwipeableRemove) && Intrinsics.areEqual(this.onRemoveDialogConfirm, mobileCheckoutSwipeableBagItemAnalytics.onRemoveDialogConfirm) && Intrinsics.areEqual(this.onRemoveDialogCancel, mobileCheckoutSwipeableBagItemAnalytics.onRemoveDialogCancel) && Intrinsics.areEqual(this.onRemoveDialogDismiss, mobileCheckoutSwipeableBagItemAnalytics.onRemoveDialogDismiss);
    }

    @NotNull
    public final Function0<Unit> getOnClickSwipeableRemove() {
        return this.onClickSwipeableRemove;
    }

    @NotNull
    public final Function0<Unit> getOnRemoveDialogCancel() {
        return this.onRemoveDialogCancel;
    }

    @NotNull
    public final Function0<Unit> getOnRemoveDialogConfirm() {
        return this.onRemoveDialogConfirm;
    }

    @Nullable
    public final Function0<Unit> getOnRemoveDialogDismiss() {
        return this.onRemoveDialogDismiss;
    }

    public int hashCode() {
        int iHashCode = ((((this.onClickSwipeableRemove.hashCode() * 31) + this.onRemoveDialogConfirm.hashCode()) * 31) + this.onRemoveDialogCancel.hashCode()) * 31;
        Function0<Unit> function0 = this.onRemoveDialogDismiss;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    @NotNull
    public String toString() {
        return "MobileCheckoutSwipeableBagItemAnalytics(onClickSwipeableRemove=" + this.onClickSwipeableRemove + ", onRemoveDialogConfirm=" + this.onRemoveDialogConfirm + ", onRemoveDialogCancel=" + this.onRemoveDialogCancel + ", onRemoveDialogDismiss=" + this.onRemoveDialogDismiss + ")";
    }

    public /* synthetic */ MobileCheckoutSwipeableBagItemAnalytics(Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, function2, (i & 8) != 0 ? null : function3);
    }
}
