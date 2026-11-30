package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.content.Context;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSummaryResourceWrapperImpl;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryResourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getAddOnConfirmationHeaderTitle", "", "numItems", "", "getAddOnHeaderTitle", "getConfirmAddOnHeaderSubtitle", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryResourceWrapperImpl implements AddOnSummaryResourceWrapper {

    @NotNull
    private final Context context;

    @Inject
    public AddOnSummaryResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper
    @NotNull
    public String getAddOnConfirmationHeaderTitle(int numItems) {
        String string = this.context.getString(R.string.dine_confirmed_add_ons, Integer.valueOf(numItems));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper
    @NotNull
    public String getAddOnHeaderTitle(int numItems) {
        String string = this.context.getString(R.string.dine_selected_add_ons, Integer.valueOf(numItems));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper
    @NotNull
    public String getConfirmAddOnHeaderSubtitle() {
        String string = this.context.getString(R.string.dine_add_on_confirm_header_subtitle);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }
}
