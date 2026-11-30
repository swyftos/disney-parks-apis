package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.utils.Currency;
import hy.c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionSingleOptionViewBinder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder;", "selectionListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;)V", "Model", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSelectionSingleOptionViewBinder extends AddOnSelectionViewBinder {
    public static final int VIEW_TYPE = 820;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AddOnSelectionSingleOptionViewBinder(@NotNull AddOnSelectionViewBinder.AddOnSelectionOptionListener addOnSelectionOptionListener) {
        super(addOnSelectionOptionListener, R.layout.dine_ui_add_on_selection_single_option_item_view);
        Intrinsics.checkNotNullParameter(addOnSelectionOptionListener, "selectionListener");
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001b\u001a\u00020\u0006H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionSingleOptionViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionModel;", c.PRODUCT_ID, "", "groupId", "quantity", "", "maxQuantity", AnalyticsContextData.KEY_PRICE, "Lcom/disney/wdpro/service/utils/Currency;", "isMultiplePricePoints", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILcom/disney/wdpro/service/utils/Currency;ZLjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getGroupId", "getQuantity", "()I", "setQuantity", "(I)V", "getMaxQuantity", "getPrice", "()Lcom/disney/wdpro/service/utils/Currency;", "()Z", "getDescription", "getViewType", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements AddOnSelectionViewBinder.AddOnSelectionOptionModel {

        @Nullable
        private final String description;

        @NotNull
        private final String groupId;
        private final boolean isMultiplePricePoints;
        private final int maxQuantity;

        @NotNull
        private final Currency price;

        @NotNull
        private final String productId;
        private int quantity;

        public Model(@NotNull String str, @NotNull String str2, int i, int i2, @NotNull Currency currency, boolean z, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, c.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(str2, "groupId");
            Intrinsics.checkNotNullParameter(currency, AnalyticsContextData.KEY_PRICE);
            this.productId = str;
            this.groupId = str2;
            this.quantity = i;
            this.maxQuantity = i2;
            this.price = currency;
            this.isMultiplePricePoints = z;
            this.description = str3;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        @Nullable
        public String getDescription() {
            return this.description;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        @NotNull
        public String getGroupId() {
            return this.groupId;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        public int getMaxQuantity() {
            return this.maxQuantity;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        @NotNull
        public Currency getPrice() {
            return this.price;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        @NotNull
        public String getProductId() {
            return this.productId;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        public int getQuantity() {
            return this.quantity;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel, com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 820;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        /* JADX INFO: renamed from: isMultiplePricePoints, reason: from getter */
        public boolean getIsMultiplePricePoints() {
            return this.isMultiplePricePoints;
        }

        @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder.AddOnSelectionOptionModel
        public void setQuantity(int i) {
            this.quantity = i;
        }

        public /* synthetic */ Model(String str, String str2, int i, int i2, Currency currency, boolean z, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i3 & 4) != 0 ? 0 : i, i2, currency, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? null : str3);
        }
    }
}
