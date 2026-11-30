package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.service.utils.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/SelectedAddOnBottomSheetDetailModel;", "", f0.NAME_PROPERTY, "", AnalyticsContextData.KEY_PRICE, "Lcom/disney/wdpro/service/utils/Currency;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/utils/Currency;)V", "getName", "()Ljava/lang/String;", "getPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectedAddOnBottomSheetDetailModel {

    @NotNull
    private final String name;

    @NotNull
    private final Currency price;

    public SelectedAddOnBottomSheetDetailModel(@NotNull String str, @NotNull Currency currency) {
        Intrinsics.checkNotNullParameter(str, f0.NAME_PROPERTY);
        Intrinsics.checkNotNullParameter(currency, AnalyticsContextData.KEY_PRICE);
        this.name = str;
        this.price = currency;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final Currency getPrice() {
        return this.price;
    }
}
