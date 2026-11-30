package com.disney.wdpro.apcommerce.ui.adapters.addoptions;

import androidx.collection.m1;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.TitleAndTextAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.BaseCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.SimpleCardDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceAddOnDetailsListener;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableAddonItem;
import com.disney.wdpro.apcommerce.ui.model.TitleAndDescriptionTextItem;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class APSalesAddonAdapter extends com.disney.wdpro.commons.adapter.e implements com.disney.wdpro.support.accessibility.e<SelectableAddonItem> {
    private final m1<com.disney.wdpro.commons.adapter.a> accessibilityDelegateAdapters = new m1<>();
    private final SelectableAddonDelegateAdapter.OnCheckSelectableAddonItemListener addonItemListener;
    private final APCommerceResourceProvider apCommerceResourceProvider;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private final BaseCardDelegateAdapter.AnnualPassCardListener cardListener;
    private final APCommerceAddOnDetailsListener openDetailsListener;
    private final PassesResourceManager passesResourceManager;
    private RemoteConfiguration remoteConfiguration;

    public APSalesAddonAdapter(BaseCardDelegateAdapter.AnnualPassCardListener annualPassCardListener, APCommerceResourceProvider aPCommerceResourceProvider, SelectableAddonDelegateAdapter.OnCheckSelectableAddonItemListener onCheckSelectableAddonItemListener, APCommerceAddOnDetailsListener aPCommerceAddOnDetailsListener, PassesResourceManager passesResourceManager, RemoteConfiguration remoteConfiguration) {
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.cardListener = annualPassCardListener;
        this.addonItemListener = onCheckSelectableAddonItemListener;
        this.openDetailsListener = aPCommerceAddOnDetailsListener;
        this.passesResourceManager = passesResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        initDelegates();
        initAccessibilityDelegates();
    }

    private void initAccessibilityDelegates() {
        this.accessibilityDelegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new TitleAndTextAccessibilityAdapter());
    }

    private void initDelegates() {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.ANNUAL_PASS_ITEM, new SimpleCardDelegateAdapter(R.layout.item_annual_pass_select_payment_card, this.cardListener, this.passesResourceManager, this.remoteConfiguration, this.appVersionUtils));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(600, new SelectableAddonDelegateAdapter(this.addonItemListener, this.openDetailsListener, this, this.apCommerceResourceProvider, this.passesResourceManager));
    }

    public void addAddonListTitle(String str) {
        TitleAndDescriptionTextItem titleAndDescriptionTextItem = new TitleAndDescriptionTextItem();
        titleAndDescriptionTextItem.setTitle(str);
        addViewTypeOnceAndNotify(titleAndDescriptionTextItem);
    }

    public void addAnnualPass(AnnualPassItem annualPassItem) {
        addViewTypeOnceAndNotify(annualPassItem);
    }

    public void initAddonItems(List<SelectableAddonItem> list) {
        if (list == null) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
    }

    public int positionInGroup(SelectableAddonItem selectableAddonItem) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(selectableAddonItem) + 1;
    }

    public int size(SelectableAddonItem selectableAddonItem) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.size();
    }
}
