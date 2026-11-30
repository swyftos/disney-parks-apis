package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import com.disney.wdpro.apcommerce.ui.model.TextItem;
import com.disney.wdpro.commons.adapter.e;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SelectedGuestsWithPaymentOptionAdapter extends BasePaymentOptionAdapter {
    public SelectedGuestsWithPaymentOptionAdapter(BasePaymentOptionAdapter.PaymentOptionAdapterListener paymentOptionAdapterListener, PassesResourceManager passesResourceManager, AnalyticsCommerceFlow analyticsCommerceFlow) {
        super(paymentOptionAdapterListener, passesResourceManager, analyticsCommerceFlow);
        initDelegates();
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.BasePaymentOptionAdapter
    protected int getDelegatesInitialSize() {
        return ((e) this).delegateAdapters.o();
    }

    protected void initDelegates() {
        ((e) this).delegateAdapters.k(300, new SelectedPassAdapter(R.layout.item_select_payment_annual_pass, this.passesResourceManager));
    }

    public void initSavingsDisclaimer(TextItem textItem) {
        ((e) this).items.add(textItem);
    }

    public void initSelectedPassItems(List<SelectedPassItem> list) {
        ((e) this).items.addAll(list);
    }
}
