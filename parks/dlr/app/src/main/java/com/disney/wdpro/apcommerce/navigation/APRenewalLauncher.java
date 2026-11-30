package com.disney.wdpro.apcommerce.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.apcommerce.ui.activities.APRenewalActivity;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APRenewalLauncher extends SalesLauncher {
    private static final String AP_RENEW_LAUNCH_BUNDLE = "apRenewLaunchBundle";
    private Bundle responseBundle;

    public APRenewalLauncher(Context context) {
        super(context);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.SalesLauncher
    public Intent getIntent() {
        Intent intent = super.getIntent();
        intent.putExtra(AP_RENEW_LAUNCH_BUNDLE, this.responseBundle);
        return intent;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.SalesLauncher
    protected Class<? extends SalesActivity> getSalesClass(GuestGroup guestGroup) {
        return APRenewalActivity.class;
    }

    public APRenewalLauncher withEntitlementResponseBundle(Bundle bundle) {
        this.responseBundle = bundle;
        return this;
    }
}
