package com.disney.wdpro.opp.dine.launcher;

import com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/launcher/BuyFlowLauncherEventRecorders;", "", "listRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "locationDetailsRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;", "menuRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "chooseArrivalWindowRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder;", "vnEventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder;Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;)V", "getListRecorder", "()Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "getLocationDetailsRecorder", "()Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;", "getMenuRecorder", "()Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "getChooseArrivalWindowRecorder", "()Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder;", "getVnEventRecorder", "()Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuyFlowLauncherEventRecorders {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderChooseArrivalWindowEventRecorder chooseArrivalWindowRecorder;

    @NotNull
    private final MobileOrderHomeListEventRecorder listRecorder;

    @NotNull
    private final MobileOrderLocationDetailsEventRecorder locationDetailsRecorder;

    @NotNull
    private final MobileOrderMenuEventRecorder menuRecorder;

    @NotNull
    private final MobileOrderVnEventRecorder vnEventRecorder;

    public BuyFlowLauncherEventRecorders(@NotNull MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder, @NotNull MobileOrderLocationDetailsEventRecorder mobileOrderLocationDetailsEventRecorder, @NotNull MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, @NotNull MobileOrderChooseArrivalWindowEventRecorder mobileOrderChooseArrivalWindowEventRecorder, @NotNull MobileOrderVnEventRecorder mobileOrderVnEventRecorder) {
        Intrinsics.checkNotNullParameter(mobileOrderHomeListEventRecorder, "listRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderLocationDetailsEventRecorder, "locationDetailsRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderMenuEventRecorder, "menuRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderChooseArrivalWindowEventRecorder, "chooseArrivalWindowRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderVnEventRecorder, "vnEventRecorder");
        this.listRecorder = mobileOrderHomeListEventRecorder;
        this.locationDetailsRecorder = mobileOrderLocationDetailsEventRecorder;
        this.menuRecorder = mobileOrderMenuEventRecorder;
        this.chooseArrivalWindowRecorder = mobileOrderChooseArrivalWindowEventRecorder;
        this.vnEventRecorder = mobileOrderVnEventRecorder;
    }

    public static /* synthetic */ BuyFlowLauncherEventRecorders copy$default(BuyFlowLauncherEventRecorders buyFlowLauncherEventRecorders, MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder, MobileOrderLocationDetailsEventRecorder mobileOrderLocationDetailsEventRecorder, MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, MobileOrderChooseArrivalWindowEventRecorder mobileOrderChooseArrivalWindowEventRecorder, MobileOrderVnEventRecorder mobileOrderVnEventRecorder, int i, Object obj) {
        if ((i & 1) != 0) {
            mobileOrderHomeListEventRecorder = buyFlowLauncherEventRecorders.listRecorder;
        }
        if ((i & 2) != 0) {
            mobileOrderLocationDetailsEventRecorder = buyFlowLauncherEventRecorders.locationDetailsRecorder;
        }
        if ((i & 4) != 0) {
            mobileOrderMenuEventRecorder = buyFlowLauncherEventRecorders.menuRecorder;
        }
        if ((i & 8) != 0) {
            mobileOrderChooseArrivalWindowEventRecorder = buyFlowLauncherEventRecorders.chooseArrivalWindowRecorder;
        }
        if ((i & 16) != 0) {
            mobileOrderVnEventRecorder = buyFlowLauncherEventRecorders.vnEventRecorder;
        }
        MobileOrderVnEventRecorder mobileOrderVnEventRecorder2 = mobileOrderVnEventRecorder;
        MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder2 = mobileOrderMenuEventRecorder;
        return buyFlowLauncherEventRecorders.copy(mobileOrderHomeListEventRecorder, mobileOrderLocationDetailsEventRecorder, mobileOrderMenuEventRecorder2, mobileOrderChooseArrivalWindowEventRecorder, mobileOrderVnEventRecorder2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MobileOrderHomeListEventRecorder getListRecorder() {
        return this.listRecorder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileOrderLocationDetailsEventRecorder getLocationDetailsRecorder() {
        return this.locationDetailsRecorder;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MobileOrderMenuEventRecorder getMenuRecorder() {
        return this.menuRecorder;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MobileOrderChooseArrivalWindowEventRecorder getChooseArrivalWindowRecorder() {
        return this.chooseArrivalWindowRecorder;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MobileOrderVnEventRecorder getVnEventRecorder() {
        return this.vnEventRecorder;
    }

    @NotNull
    public final BuyFlowLauncherEventRecorders copy(@NotNull MobileOrderHomeListEventRecorder listRecorder, @NotNull MobileOrderLocationDetailsEventRecorder locationDetailsRecorder, @NotNull MobileOrderMenuEventRecorder menuRecorder, @NotNull MobileOrderChooseArrivalWindowEventRecorder chooseArrivalWindowRecorder, @NotNull MobileOrderVnEventRecorder vnEventRecorder) {
        Intrinsics.checkNotNullParameter(listRecorder, "listRecorder");
        Intrinsics.checkNotNullParameter(locationDetailsRecorder, "locationDetailsRecorder");
        Intrinsics.checkNotNullParameter(menuRecorder, "menuRecorder");
        Intrinsics.checkNotNullParameter(chooseArrivalWindowRecorder, "chooseArrivalWindowRecorder");
        Intrinsics.checkNotNullParameter(vnEventRecorder, "vnEventRecorder");
        return new BuyFlowLauncherEventRecorders(listRecorder, locationDetailsRecorder, menuRecorder, chooseArrivalWindowRecorder, vnEventRecorder);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuyFlowLauncherEventRecorders)) {
            return false;
        }
        BuyFlowLauncherEventRecorders buyFlowLauncherEventRecorders = (BuyFlowLauncherEventRecorders) other;
        return Intrinsics.areEqual(this.listRecorder, buyFlowLauncherEventRecorders.listRecorder) && Intrinsics.areEqual(this.locationDetailsRecorder, buyFlowLauncherEventRecorders.locationDetailsRecorder) && Intrinsics.areEqual(this.menuRecorder, buyFlowLauncherEventRecorders.menuRecorder) && Intrinsics.areEqual(this.chooseArrivalWindowRecorder, buyFlowLauncherEventRecorders.chooseArrivalWindowRecorder) && Intrinsics.areEqual(this.vnEventRecorder, buyFlowLauncherEventRecorders.vnEventRecorder);
    }

    @NotNull
    public final MobileOrderChooseArrivalWindowEventRecorder getChooseArrivalWindowRecorder() {
        return this.chooseArrivalWindowRecorder;
    }

    @NotNull
    public final MobileOrderHomeListEventRecorder getListRecorder() {
        return this.listRecorder;
    }

    @NotNull
    public final MobileOrderLocationDetailsEventRecorder getLocationDetailsRecorder() {
        return this.locationDetailsRecorder;
    }

    @NotNull
    public final MobileOrderMenuEventRecorder getMenuRecorder() {
        return this.menuRecorder;
    }

    @NotNull
    public final MobileOrderVnEventRecorder getVnEventRecorder() {
        return this.vnEventRecorder;
    }

    public int hashCode() {
        return (((((((this.listRecorder.hashCode() * 31) + this.locationDetailsRecorder.hashCode()) * 31) + this.menuRecorder.hashCode()) * 31) + this.chooseArrivalWindowRecorder.hashCode()) * 31) + this.vnEventRecorder.hashCode();
    }

    @NotNull
    public String toString() {
        return "BuyFlowLauncherEventRecorders(listRecorder=" + this.listRecorder + ", locationDetailsRecorder=" + this.locationDetailsRecorder + ", menuRecorder=" + this.menuRecorder + ", chooseArrivalWindowRecorder=" + this.chooseArrivalWindowRecorder + ", vnEventRecorder=" + this.vnEventRecorder + ")";
    }
}
