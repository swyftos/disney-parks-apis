package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixNavigator;", "", "toConfirm", "", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "isFromSeatingArea", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PartyMixNavigator {
    void toConfirm(@NotNull DineConfirmModel dineConfirmModel, boolean isFromSeatingArea);
}
