package com.disney.wdpro.sag.common.components;

import androidx.compose.ui.graphics.i0;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J>\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0013R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonModel;", "", "Landroidx/compose/ui/graphics/i0;", "colorIcon", "", "bagIconPeptasia", "", "numberOfItems", "Lkotlin/Function0;", "", "onClick", "<init>", "(JLjava/lang/String;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "()Lkotlin/jvm/functions/Function0;", "copy-Iv8Zu3U", "(JLjava/lang/String;ILkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonModel;", "copy", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getColorIcon-0d7_KjU", "Ljava/lang/String;", "getBagIconPeptasia", "I", "getNumberOfItems", "Lkotlin/jvm/functions/Function0;", "getOnClick", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MobileCheckoutCartBubbleButtonModel {
    public static final int $stable = 0;

    @NotNull
    private final String bagIconPeptasia;
    private final long colorIcon;
    private final int numberOfItems;

    @NotNull
    private final Function0<Unit> onClick;

    public /* synthetic */ MobileCheckoutCartBubbleButtonModel(long j, String str, int i, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, i, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-Iv8Zu3U$default, reason: not valid java name */
    public static /* synthetic */ MobileCheckoutCartBubbleButtonModel m148copyIv8Zu3U$default(MobileCheckoutCartBubbleButtonModel mobileCheckoutCartBubbleButtonModel, long j, String str, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = mobileCheckoutCartBubbleButtonModel.colorIcon;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = mobileCheckoutCartBubbleButtonModel.bagIconPeptasia;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            i = mobileCheckoutCartBubbleButtonModel.numberOfItems;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            function0 = mobileCheckoutCartBubbleButtonModel.onClick;
        }
        return mobileCheckoutCartBubbleButtonModel.m150copyIv8Zu3U(j2, str2, i3, function0);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getColorIcon() {
        return this.colorIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBagIconPeptasia() {
        return this.bagIconPeptasia;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumberOfItems() {
        return this.numberOfItems;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.onClick;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-Iv8Zu3U, reason: not valid java name */
    public final MobileCheckoutCartBubbleButtonModel m150copyIv8Zu3U(long colorIcon, @NotNull String bagIconPeptasia, int numberOfItems, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(bagIconPeptasia, "bagIconPeptasia");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new MobileCheckoutCartBubbleButtonModel(colorIcon, bagIconPeptasia, numberOfItems, onClick, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCheckoutCartBubbleButtonModel)) {
            return false;
        }
        MobileCheckoutCartBubbleButtonModel mobileCheckoutCartBubbleButtonModel = (MobileCheckoutCartBubbleButtonModel) other;
        return i0.s(this.colorIcon, mobileCheckoutCartBubbleButtonModel.colorIcon) && Intrinsics.areEqual(this.bagIconPeptasia, mobileCheckoutCartBubbleButtonModel.bagIconPeptasia) && this.numberOfItems == mobileCheckoutCartBubbleButtonModel.numberOfItems && Intrinsics.areEqual(this.onClick, mobileCheckoutCartBubbleButtonModel.onClick);
    }

    @NotNull
    public final String getBagIconPeptasia() {
        return this.bagIconPeptasia;
    }

    /* JADX INFO: renamed from: getColorIcon-0d7_KjU, reason: not valid java name */
    public final long m151getColorIcon0d7_KjU() {
        return this.colorIcon;
    }

    public final int getNumberOfItems() {
        return this.numberOfItems;
    }

    @NotNull
    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public int hashCode() {
        return (((((i0.y(this.colorIcon) * 31) + this.bagIconPeptasia.hashCode()) * 31) + Integer.hashCode(this.numberOfItems)) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileCheckoutCartBubbleButtonModel(colorIcon=" + i0.z(this.colorIcon) + ", bagIconPeptasia=" + this.bagIconPeptasia + ", numberOfItems=" + this.numberOfItems + ", onClick=" + this.onClick + ")";
    }

    private MobileCheckoutCartBubbleButtonModel(long j, String str, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "bagIconPeptasia");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.colorIcon = j;
        this.bagIconPeptasia = str;
        this.numberOfItems = i;
        this.onClick = function0;
    }

    public /* synthetic */ MobileCheckoutCartBubbleButtonModel(long j, String str, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? i0.b.k() : j, (i2 & 2) != 0 ? PeptasiaIconsKt.SHOPPING_BAG : str, i, function0, null);
    }
}
