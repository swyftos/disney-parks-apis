package com.disney.wdpro.apcommerce.ui.adapters.guestselection;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.ButtonAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.SelectPassUpgradesSectionAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.StickyHeaderShadowAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.VistaLoaderAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.ButtonItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ApUpgradeGuestSelectionAdapter extends BaseGuestSelectionAdapter {
    private APCommerceResourceProvider apCommerceResourceProvider;
    private String defaultUpgradeProductInstanceName;
    private ItemPositionChangeListener itemPositionChangeListener;
    private final SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener;
    private final PassesResourceManager passesResourceManager;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface ItemPositionChangeListener {
        void itemAddedAtPosition(int i);
    }

    public ApUpgradeGuestSelectionAdapter(ButtonAdapter.ButtonAdapterListener buttonAdapterListener, BaseGuestSelectionAdapter.OnSelectedPassholdersSectionListener onSelectedPassholdersSectionListener, BaseGuestSelectionAdapter.OnCheckSelectableGuestItemListener onCheckSelectableGuestItemListener, BaseGuestSelectionAdapter.OnChangePassListener onChangePassListener, APCommerceResourceProvider aPCommerceResourceProvider, String str, ItemPositionChangeListener itemPositionChangeListener, PassesResourceManager passesResourceManager) {
        super(passesResourceManager.getUpgradesPassesToUpgrade(PassesResourceConstants.UpgradesPassesToUpgradeConstants.SELECT_HEADER_TITLE), passesResourceManager.getUpgradesPassesToUpgrade(PassesResourceConstants.UpgradesPassesToUpgradeConstants.ANYONE_ELSE), passesResourceManager.getUpgradesLanding("helpInfoTitle"), passesResourceManager.getUpgradesPassesToUpgrade(PassesResourceConstants.UpgradesPassesToUpgradeConstants.ANYONE_ELSE));
        SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener = new SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.ApUpgradeGuestSelectionAdapter.1
            @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener
            public void onCheckedChanged(boolean z, int i) {
                ApUpgradeGuestSelectionAdapter.this.setTicketChecked(z, i);
            }
        };
        this.onSelectableGuestItemCheckedListener = onSelectableGuestItemCheckedListener;
        this.selectedPassholdersSectionListener = onSelectedPassholdersSectionListener;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.onCheckSelectableGuestItemListener = onCheckSelectableGuestItemListener;
        this.onChangePassListener = onChangePassListener;
        this.itemPositionChangeListener = itemPositionChangeListener;
        this.passesResourceManager = passesResourceManager;
        initSections();
        initGenericViewItems(str, buttonAdapterListener);
        SelectableGuestDelegateAdapter selectableGuestDelegateAdapter = new SelectableGuestDelegateAdapter(passesResourceManager);
        selectableGuestDelegateAdapter.setOnSelectableGuestItemCheckedListener(onSelectableGuestItemCheckedListener);
        selectableGuestDelegateAdapter.setOnChangePassListener(this.changePassListener);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM, selectableGuestDelegateAdapter);
        initAccessibilityDelegates();
    }

    private void initGenericViewItems(String str, ButtonAdapter.ButtonAdapterListener buttonAdapterListener) {
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader_ap_commerce, "", getClass().getSimpleName());
        this.addItemViewItem = new ButtonItem(RecyclerViewConstants.BUTTON_ITEM, this.passesResourceManager.getUpgradesLanding("linkPass"));
        this.loaderViewItem = new d(RecyclerViewConstants.LOADER_ITEM);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.BUTTON_ITEM, new ButtonAdapter(R.layout.item_add_item_ap_commerce, R.id.add_item_button, buttonAdapterListener));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.LOADER_ITEM, this.vistaLoaderAdapter);
    }

    private void initSections() {
        createSections();
        ((e) this).delegateAdapters.k(this.selectedPassholdersSection.getViewType(), new StickyHeaderShadowAdapter(R.layout.item_generic_section_with_top_bar_and_shadow));
        ((e) this).delegateAdapters.k(this.unselectedPassholdersSection.getViewType(), new StickyHeaderShadowAdapter(R.layout.item_generic_section_with_top_bar_and_shadow));
        ((e) this).delegateAdapters.k(this.unavailablePassholderSection.getViewType(), new UnavailableSectionDelegateAdapter(R.layout.item_unavailable_section, null, this.passesResourceManager.getUpgradesLanding("helpInfoFullText"), this.passesResourceManager));
    }

    private void notifyItemAddedAtPosition(Section<SelectableGuestItem> section, SelectableGuestItem selectableGuestItem) {
        this.itemPositionChangeListener.itemAddedAtPosition(getSectionPosition(section) + section.indexOf(selectableGuestItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTicketChecked(boolean z, int i) {
        if (i != -1) {
            g gVar = (g) ((e) this).items.get(i);
            if (126 == gVar.getViewType()) {
                SelectableGuestItem selectableGuestItem = (SelectableGuestItem) gVar;
                String strOnCheckSelectableGuestItem = this.onCheckSelectableGuestItemListener.onCheckSelectableGuestItem(selectableGuestItem.getVisualId());
                if (!z) {
                    selectableGuestItem.setChecked(z);
                    selectableGuestItem.setShowChangePass(z);
                    selectableGuestItem.setProductInstanceName(null);
                    this.selectedPassholdersSection.removeAndNotify(selectableGuestItem);
                    this.unselectedPassholdersSection.addAndNotify(selectableGuestItem);
                    notifyItemAddedAtPosition(this.unselectedPassholdersSection, selectableGuestItem);
                } else if (y.b(strOnCheckSelectableGuestItem)) {
                    this.onChangePassListener.onChangePass(selectableGuestItem.getVisualId());
                } else {
                    selectableGuestItem.setChecked(z);
                    selectableGuestItem.setShowChangePass(z);
                    selectableGuestItem.setProductInstanceName(strOnCheckSelectableGuestItem);
                    this.unselectedPassholdersSection.removeAndNotify(selectableGuestItem);
                    this.selectedPassholdersSection.addAndNotify(selectableGuestItem);
                    notifyItemAddedAtPosition(this.selectedPassholdersSection, selectableGuestItem);
                }
            }
            updateSelectedGuestItemsSectionCount();
            updateUnselectedGuestItemsText();
        }
    }

    public void emptyScreen() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        removeItemsAfterAndNotify(0);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected void initOtherAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(this.unavailablePassholderSection.getViewType(), new SelectPassUpgradesSectionAccessibilityAdapter(R.plurals.ap_guest_selection_blank_section_accessibility, R.plurals.ap_guest_selection_other_tickets_accessibility));
        ((b) this).accessibilityDelegateAdapters.k(this.addItemViewItem.getViewType(), new ButtonAccessibilityAdapter(this.passesResourceManager.getRenewalsLanding("linkPass"), R.id.add_item_button_layout));
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    public void initSelectableGuestItemsSection(List<SelectableGuestItem> list, List<SelectableGuestItem> list2, List<SelectableGuestItem> list3) {
        ((e) this).items.clear();
        super.initSelectableGuestItemsSection(list, list2, list3);
    }

    public void setDefaultUpgradeProductInstanceName(String str) {
        this.defaultUpgradeProductInstanceName = str;
    }

    public void showLinkTicketButton() {
        addViewTypeOnceAndNotify(this.addItemViewItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected List<SelectableGuestItem> updateItems(boolean z, boolean z2, List<SelectableGuestItem> list) {
        for (SelectableGuestItem selectableGuestItem : list) {
            selectableGuestItem.setShowChangePass(z);
            selectableGuestItem.setProductInstanceName(z ? this.defaultUpgradeProductInstanceName : null);
            selectableGuestItem.setChecked(z2);
        }
        return list;
    }
}
