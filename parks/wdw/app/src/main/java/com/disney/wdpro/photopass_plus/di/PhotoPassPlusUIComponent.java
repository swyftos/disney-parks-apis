package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponent;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassDownFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderSummaryFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment;
import com.disney.wdpro.photopass_plus.host_app.PhotoPassPlusHostContext;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;

/* JADX INFO: loaded from: classes22.dex */
public interface PhotoPassPlusUIComponent extends TicketSalesUIComponent {
    PhotoPassPlusEnvironment getPhotoPassPlusEnvironment();

    PhotoPassPlusHostContext getPhotoPassPlusHostContext();

    void inject(PhotoPassDownFragment photoPassDownFragment);

    void inject(PhotoPassOrderSummaryFragment photoPassOrderSummaryFragment);

    void inject(PhotoPassPaywallFragment photoPassPaywallFragment);
}
