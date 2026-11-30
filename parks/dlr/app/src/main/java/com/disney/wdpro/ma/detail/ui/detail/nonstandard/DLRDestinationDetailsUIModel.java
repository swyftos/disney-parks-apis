package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "", "isRedeemable", "", "redeemCtaListener", "Lkotlin/Function0;", "", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "()Z", "getRedeemCtaListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class DLRDestinationDetailsUIModel {
    private final boolean isRedeemable;

    @Nullable
    private final Function0<Unit> redeemCtaListener;

    public DLRDestinationDetailsUIModel(boolean z, @Nullable Function0<Unit> function0) {
        this.isRedeemable = z;
        this.redeemCtaListener = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DLRDestinationDetailsUIModel copy$default(DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dLRDestinationDetailsUIModel.isRedeemable;
        }
        if ((i & 2) != 0) {
            function0 = dLRDestinationDetailsUIModel.redeemCtaListener;
        }
        return dLRDestinationDetailsUIModel.copy(z, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRedeemable() {
        return this.isRedeemable;
    }

    @Nullable
    public final Function0<Unit> component2() {
        return this.redeemCtaListener;
    }

    @NotNull
    public final DLRDestinationDetailsUIModel copy(boolean isRedeemable, @Nullable Function0<Unit> redeemCtaListener) {
        return new DLRDestinationDetailsUIModel(isRedeemable, redeemCtaListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DLRDestinationDetailsUIModel)) {
            return false;
        }
        DLRDestinationDetailsUIModel dLRDestinationDetailsUIModel = (DLRDestinationDetailsUIModel) other;
        return this.isRedeemable == dLRDestinationDetailsUIModel.isRedeemable && Intrinsics.areEqual(this.redeemCtaListener, dLRDestinationDetailsUIModel.redeemCtaListener);
    }

    @Nullable
    public final Function0<Unit> getRedeemCtaListener() {
        return this.redeemCtaListener;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isRedeemable) * 31;
        Function0<Unit> function0 = this.redeemCtaListener;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final boolean isRedeemable() {
        return this.isRedeemable;
    }

    @NotNull
    public String toString() {
        return "DLRDestinationDetailsUIModel(isRedeemable=" + this.isRedeemable + ", redeemCtaListener=" + this.redeemCtaListener + ")";
    }
}
