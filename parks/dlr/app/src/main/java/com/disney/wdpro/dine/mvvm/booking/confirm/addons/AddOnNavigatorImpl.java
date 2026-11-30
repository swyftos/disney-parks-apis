package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigatorImpl;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnNavigator;", "navigatorProvider", "Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/navigation/NavigatorProvider;)V", "toConfirm", "", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "isFromSeatingArea", "", "toPartyMix", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnNavigatorImpl implements AddOnNavigator {

    @NotNull
    private final NavigatorProvider navigatorProvider;

    @Inject
    public AddOnNavigatorImpl(@NotNull NavigatorProvider navigatorProvider) {
        Intrinsics.checkNotNullParameter(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnNavigator
    public void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(BookingConfirmFragment.INSTANCE.createNavigationEntry(true, false));
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnNavigator
    public void toPartyMix(@NotNull DineConfirmModel dineConfirmModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
        com.disney.wdpro.aligator.c navigator = this.navigatorProvider.getNavigator();
        if (navigator != null) {
            navigator.o(PartyMixFragment.Companion.createNavigationEntry$default(PartyMixFragment.INSTANCE, true, false, false, 4, null));
        }
    }
}
