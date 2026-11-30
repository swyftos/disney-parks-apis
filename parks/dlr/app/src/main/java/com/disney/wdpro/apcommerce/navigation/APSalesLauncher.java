package com.disney.wdpro.apcommerce.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.apcommerce.ui.activities.APSalesActivity;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesLauncher extends SalesLauncher {
    private Bundle responseBundle;

    public APSalesLauncher(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.SalesLauncher
    public Intent getIntent() {
        Intent intent = super.getIntent();
        Bundle bundle = this.responseBundle;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.SalesLauncher
    protected Class<? extends SalesActivity> getSalesClass(GuestGroup guestGroup) {
        return APSalesActivity.class;
    }
}
