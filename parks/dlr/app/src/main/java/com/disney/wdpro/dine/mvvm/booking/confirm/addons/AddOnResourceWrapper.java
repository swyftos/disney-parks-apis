package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapper;", "", "getHeaderText", "", "getFooterDisclaimer", "getHorizontalLineTopBottomMargin", "", "getAddButtonText", "isGroupInCart", "", "numNewAddOns", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AddOnResourceWrapper {
    @NotNull
    String getAddButtonText(boolean isGroupInCart, int numNewAddOns);

    @NotNull
    String getFooterDisclaimer();

    @NotNull
    String getHeaderText();

    int getHorizontalLineTopBottomMargin();
}
