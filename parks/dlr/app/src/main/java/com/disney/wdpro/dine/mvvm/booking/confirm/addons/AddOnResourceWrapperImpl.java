package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.content.Context;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getHeaderText", "", "getFooterDisclaimer", "getHorizontalLineTopBottomMargin", "", "getAddButtonText", "isGroupInCart", "", "numNewAddOns", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnResourceWrapperImpl implements AddOnResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public AddOnResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapper
    @NotNull
    public String getAddButtonText(boolean isGroupInCart, int numNewAddOns) {
        if (isGroupInCart) {
            String string = this.context.getString(R.string.dine_add_on_update);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (numNewAddOns == 0) {
            String string2 = this.context.getString(R.string.dine_add_on_add);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String quantityString = this.context.getResources().getQuantityString(R.plurals.dine_add_on_add_non_zero, numNewAddOns, Integer.valueOf(numNewAddOns));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapper
    @NotNull
    public String getFooterDisclaimer() {
        String string = this.context.getString(R.string.dine_add_on_footer_disclaimer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapper
    @NotNull
    public String getHeaderText() {
        String string = this.context.getString(R.string.dine_add_on_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapper
    public int getHorizontalLineTopBottomMargin() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.margin_xlarge);
    }
}
