package com.disney.wdpro.apcommerce.ui.adapters.guestselection;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.ButtonAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.SectionAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.TitleAndTextAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.CheckboxDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.HeaderImageDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.StickyHeaderShadowAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.VistaLoaderAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.TextAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.ButtonItem;
import com.disney.wdpro.apcommerce.ui.model.HeaderImageItem;
import com.disney.wdpro.apcommerce.ui.model.LinkWithIconAndDescriptionSectionItem;
import com.disney.wdpro.apcommerce.ui.model.SelectAllViewItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.model.TextItem;
import com.disney.wdpro.apcommerce.ui.model.TitleAndDescriptionTextItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APRenewalGuestSelectionAdapter extends BaseGuestSelectionAdapter implements LinkWithIconAndDescriptionDelegateAdapter.OnLinkClickedListener {
    private static final int INITIAL_HEADER_TEXT_POSITION = 1;
    private static final int UPDATED_HEADER_TEXT_POSITION = 0;
    private APCommerceResourceProvider apCommerceResourceProvider;
    private HeaderImageItem headerImageItem;
    private String helpDeskPhoneNumber;
    private final SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener;
    private final PassesResourceManager passesResourceManager;
    private int themeParkHeaderImageResource;
    private TitleAndDescriptionTextItem titleAndDescriptionHeaderItem;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public APRenewalGuestSelectionAdapter(ButtonAdapter.ButtonAdapterListener buttonAdapterListener, BaseGuestSelectionAdapter.OnSelectedPassholdersSectionListener onSelectedPassholdersSectionListener, BaseGuestSelectionAdapter.OnChangePassListener onChangePassListener, String str, String str2, BaseGuestSelectionAdapter.OnCheckSelectableGuestItemListener onCheckSelectableGuestItemListener, int i, APCommerceResourceProvider aPCommerceResourceProvider, PassesResourceManager passesResourceManager) {
        super(passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.PASSHOLDER_SELECTED_HEADER_TITLE), passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.PASSHOLDER_SELECTED_HEADER_TITLE), passesResourceManager.getRenewalsLanding("helpInfoTitle"), passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.ANYONE_ELSE_HEADER_TITLE));
        SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener = new SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.APRenewalGuestSelectionAdapter.1
            @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener
            public void onCheckedChanged(boolean z, int i2) {
                APRenewalGuestSelectionAdapter.this.setAnnualPassChecked(z, i2);
            }
        };
        this.onSelectableGuestItemCheckedListener = onSelectableGuestItemCheckedListener;
        this.themeParkHeaderImageResource = i;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.passesResourceManager = passesResourceManager;
        this.onChangePassListener = onChangePassListener;
        this.helpDeskPhoneNumber = str2;
        initSections();
        initGenericViewItems(buttonAdapterListener, str);
        SelectableGuestDelegateAdapter selectableGuestDelegateAdapter = new SelectableGuestDelegateAdapter(passesResourceManager);
        selectableGuestDelegateAdapter.setOnSelectableGuestItemCheckedListener(onSelectableGuestItemCheckedListener);
        selectableGuestDelegateAdapter.setOnChangePassListener(this.changePassListener);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM, selectableGuestDelegateAdapter);
        ((e) this).items.add(this.headerImageItem);
        this.selectedPassholdersSectionListener = onSelectedPassholdersSectionListener;
        this.onCheckSelectableGuestItemListener = onCheckSelectableGuestItemListener;
        initAccessibilityDelegates();
    }

    private void initGenericViewItems(ButtonAdapter.ButtonAdapterListener buttonAdapterListener, String str) {
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader_ap_commerce, this.passesResourceManager.getRenewalsLanding("loadingMessage"), getClass().getSimpleName());
        SelectAllViewItem selectAllViewItem = new SelectAllViewItem();
        this.selectAllViewItem = selectAllViewItem;
        selectAllViewItem.setText(str);
        this.addItemViewItem = new ButtonItem(RecyclerViewConstants.BUTTON_ITEM, this.passesResourceManager.getRenewalsLanding("linkPass"));
        this.titleAndDescriptionHeaderItem = new TitleAndDescriptionTextItem();
        this.headerImageItem = new HeaderImageItem(RecyclerViewConstants.IMAGE_ITEM);
        this.loaderViewItem = new d(RecyclerViewConstants.LOADER_ITEM);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderDelegateAdapter());
        ((e) this).delegateAdapters.k(RecyclerViewConstants.IMAGE_ITEM, new HeaderImageDelegateAdapter(this.themeParkHeaderImageResource));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM, new LinkWithIconAndDescriptionDelegateAdapter(this));
        ((e) this).delegateAdapters.k(128, new CheckboxDelegateAdapter(new CheckboxDelegateAdapter.OnSelectCheckboxListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.APRenewalGuestSelectionAdapter.2
            @Override // com.disney.wdpro.apcommerce.ui.adapters.CheckboxDelegateAdapter.OnSelectCheckboxListener
            public void onCheckBoxChange(boolean z) {
                APRenewalGuestSelectionAdapter.this.setAllItemsSelected(z);
            }
        }));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.BUTTON_ITEM, new ButtonAdapter(R.layout.item_add_item_ap_commerce, R.id.add_item_button, buttonAdapterListener));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.LOADER_ITEM, this.vistaLoaderAdapter);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderDelegateAdapter());
        ((e) this).delegateAdapters.k(1000, new TextAdapter(R.layout.item_disclaimer, R.id.disclaimer, true));
    }

    private void initSections() {
        createSections();
        ((e) this).delegateAdapters.k(this.selectedPassholdersSection.getViewType(), new StickyHeaderShadowAdapter(R.layout.item_generic_section_with_top_bar_and_shadow));
        ((e) this).delegateAdapters.k(this.unselectedPassholdersSection.getViewType(), new StickyHeaderShadowAdapter(R.layout.item_generic_section_with_top_bar_and_shadow));
        ((e) this).delegateAdapters.k(this.unavailablePassholderSection.getViewType(), new UnavailableSectionDelegateAdapter(R.layout.item_unavailable_section, this.helpDeskPhoneNumber, this.passesResourceManager.getRenewalsLanding("helpInfoFullText"), this.passesResourceManager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnnualPassChecked(boolean z, int i) {
        if (i != -1) {
            SelectableGuestItem selectableGuestItem = (g) ((e) this).items.get(i);
            if (126 == selectableGuestItem.getViewType()) {
                SelectableGuestItem selectableGuestItem2 = selectableGuestItem;
                String strOnCheckSelectableGuestItem = this.onCheckSelectableGuestItemListener.onCheckSelectableGuestItem(selectableGuestItem2.getVisualId());
                selectableGuestItem2.setChecked(z);
                selectableGuestItem2.setShowChangePass(z);
                if (!z) {
                    selectableGuestItem2.setProductInstanceName(strOnCheckSelectableGuestItem);
                    this.selectedPassholdersSection.removeAndNotify(selectableGuestItem2);
                    this.unselectedPassholdersSection.addAndNotify(selectableGuestItem2);
                } else if (!selectableGuestItem2.isRenewableToCurrentProduct() || selectableGuestItem2.hasAddOns()) {
                    this.onChangePassListener.onChangePass(selectableGuestItem2.getVisualId());
                } else {
                    this.unselectedPassholdersSection.removeAndNotify(selectableGuestItem2);
                    this.selectedPassholdersSection.addAndNotify(selectableGuestItem2);
                }
                updateSelectedGuestItemsSectionCount();
                updateUnselectedGuestItemsText();
                int iIndexOf = indexOf(128);
                if (!this.selectedPassholdersSection.isEmpty() && this.unselectedPassholdersSection.isEmpty()) {
                    this.selectAllViewItem.setChecked(true);
                    notifyItemChanged(iIndexOf);
                } else if (this.selectAllViewItem.isChecked()) {
                    this.selectAllViewItem.setChecked(false);
                    notifyItemChanged(iIndexOf);
                }
            }
        }
    }

    public void addDisclaimer(String str, String str2) {
        TextItem textItem = new TextItem(str, 1000);
        textItem.setWebBaseUrl(str2);
        ((e) this).items.add(textItem);
    }

    public void addViewLinkWithIconAndDescriptionSectionItem(LinkWithIconAndDescriptionSectionItem linkWithIconAndDescriptionSectionItem) {
        addViewTypeOnceAndNotify(linkWithIconAndDescriptionSectionItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected int getPositionOffset() {
        return ((e) this).items.indexOf(this.headerImageItem) != -1 ? 1 : 0;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected void initOtherAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(this.unavailablePassholderSection.getViewType(), new SectionAccessibilityAdapter(R.plurals.ap_guest_selection_blank_section_accessibility, R.plurals.ap_guest_selection_renew_latter_passes_accessibility, this.passesResourceManager.getRenewalsLanding("helpInfoFullText")));
        ((b) this).accessibilityDelegateAdapters.k(this.titleAndDescriptionHeaderItem.getViewType(), new TitleAndTextAccessibilityAdapter());
        ((b) this).accessibilityDelegateAdapters.k(this.addItemViewItem.getViewType(), new ButtonAccessibilityAdapter(this.passesResourceManager.getRenewalsLanding("linkPass"), R.id.add_item_button_layout));
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.LinkWithIconAndDescriptionDelegateAdapter.OnLinkClickedListener
    public void onLinkWithIconClicked(String str) {
        if (APCommerceConstants.KEY_BLOCKOUT_CALENDAR_URL.equals(str)) {
            this.onChangePassListener.onCardCalendarClicked(0);
        } else {
            this.onChangePassListener.onLinkClicked(str);
        }
    }

    public void removeItemsBelowImageHeader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        removeItemsAfterAndNotify(this.headerImageItem);
    }

    public void showAddPassHolder() {
        addViewTypeOnceAndNotify(this.addItemViewItem);
    }

    public void showEmptyScreen(String str) {
        this.vistaLoaderAdapter.stopVistaSpinner();
        removeItemsAfterAndNotify(this.titleAndDescriptionHeaderItem);
        showTextHeader(null, str);
        addViewTypeOnceAndNotify(this.addItemViewItem);
        this.selectedPassholdersSectionListener.onVisibilityChange(false);
    }

    public void showLoadingScreen(String str, String str2) {
        removeItemsAfterAndNotify(this.headerImageItem);
        showTextHeader(str, str2);
        addViewTypeOnceAndNotify(this.loaderViewItem);
        this.selectedPassholdersSectionListener.onVisibilityChange(false);
    }

    public void showSelectAllCheckBox(boolean z) {
        int iIndexOf = ((e) this).items.indexOf(this.titleAndDescriptionHeaderItem);
        int iIndexOf2 = indexOf(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM);
        int iIndexOf3 = indexOf(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM);
        if (iIndexOf2 != -1) {
            iIndexOf++;
        }
        if (iIndexOf3 != -1) {
            iIndexOf++;
        }
        this.selectAllViewItem.setChecked(z);
        if (((e) this).items.contains(this.selectAllViewItem) || iIndexOf == -1) {
            return;
        }
        addViewTypeOnceAndNotify(iIndexOf + 1, this.selectAllViewItem);
    }

    public void showTextHeader(String str, String str2) {
        int iIndexOf = ((e) this).items.indexOf(this.headerImageItem);
        int iIndexOf2 = ((e) this).items.indexOf(this.titleAndDescriptionHeaderItem);
        this.titleAndDescriptionHeaderItem.setTitle(str);
        this.titleAndDescriptionHeaderItem.setDescription(str2);
        this.headerImageItem.setImageURL(this.passesResourceManager.getRenewalHeaderHeroImageUrl("heroImageURL"));
        if (iIndexOf2 != -1) {
            notifyItemChanged(iIndexOf2);
        } else {
            addViewTypeOnceAndNotify(iIndexOf != -1 ? 1 : 0, this.titleAndDescriptionHeaderItem);
        }
    }
}
