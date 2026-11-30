package com.disney.wdpro.apcommerce.ui.adapters.guestselection;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.ButtonAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.PassAndGuestsInfoAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.SectionAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.ButtonAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.PassAndGuestsInfoDelegateAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.SectionAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.StickyHeaderShadowAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.ButtonItem;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.ui.model.PassAndGuestsInfoTextItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestWithAgeItem;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.AgeGroup;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesGuestSelectionAdapter extends BaseGuestSelectionAdapter {
    private static final int HEADER_TEXT_POSITION = 0;
    private APCommerceResourceProvider apCommerceResourceProvider;
    private OnSalesGuestItemClickedListener onSalesGuestItemClickedListener;
    private final SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener;
    private OnUpdateAgeListener onUpdateAgeListener;
    private Map<AgeGroup, Integer> partyMixMap;
    private PassAndGuestsInfoTextItem passAndGuestsInfoTextItem;
    private final PassesResourceManager passesResourceManager;
    private final SelectableGuestDelegateAdapter.OnUpdateAgeListener updateAgeListener;

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.adapters.guestselection.APSalesGuestSelectionAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCheckedChanged$0(boolean z, int i) {
            APSalesGuestSelectionAdapter.this.setGuestSelected(z, i);
        }

        @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener
        public void onCheckedChanged(final boolean z, final int i) {
            if (APSalesGuestSelectionAdapter.this.onSalesGuestItemClickedListener.getRecyclerView().isComputingLayout()) {
                APSalesGuestSelectionAdapter.this.onSalesGuestItemClickedListener.getRecyclerView().post(new Runnable() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onCheckedChanged$0(z, i);
                    }
                });
            } else {
                APSalesGuestSelectionAdapter.this.setGuestSelected(z, i);
            }
        }
    }

    public interface OnSalesGuestItemClickedListener {
        RecyclerView getRecyclerView();

        void onSalesGuestItemClicked(Guest guest, AgeGroup ageGroup, boolean z);
    }

    public interface OnUpdateAgeListener {
        void onUpdateAge(Guest guest);
    }

    public APSalesGuestSelectionAdapter(ButtonAdapter.ButtonAdapterListener buttonAdapterListener, BaseGuestSelectionAdapter.OnSelectedPassholdersSectionListener onSelectedPassholdersSectionListener, OnUpdateAgeListener onUpdateAgeListener, OnSalesGuestItemClickedListener onSalesGuestItemClickedListener, APCommerceResourceProvider aPCommerceResourceProvider, PassesResourceManager passesResourceManager, Map<AgeGroup, Integer> map) {
        super(aPCommerceResourceProvider.providePassesPurchaseTitle(), passesResourceManager.getSalesAssignGuests("selectGuests"), passesResourceManager.getSalesAssignGuests(PassesResourceConstants.SalesAssignGuestsConstants.OTHER_GUESTS), passesResourceManager.getSalesAssignGuests(PassesResourceConstants.SalesAssignGuestsConstants.OTHER_GUESTS));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.onSelectableGuestItemCheckedListener = anonymousClass1;
        SelectableGuestDelegateAdapter.OnUpdateAgeListener onUpdateAgeListener2 = new SelectableGuestDelegateAdapter.OnUpdateAgeListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.APSalesGuestSelectionAdapter.2
            @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.OnUpdateAgeListener
            public void onUpdateAgeListener(int i) {
                if (APSalesGuestSelectionAdapter.this.onUpdateAgeListener != null) {
                    APSalesGuestSelectionAdapter.this.onUpdateAgeListener.onUpdateAge(((SelectableGuestWithAgeItem) ((e) APSalesGuestSelectionAdapter.this).items.get(i)).getGuest());
                }
            }
        };
        this.updateAgeListener = onUpdateAgeListener2;
        this.selectedPassholdersSectionListener = onSelectedPassholdersSectionListener;
        this.onUpdateAgeListener = onUpdateAgeListener;
        this.onSalesGuestItemClickedListener = onSalesGuestItemClickedListener;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.passesResourceManager = passesResourceManager;
        this.partyMixMap = map;
        initSections();
        initGenericViewItems(buttonAdapterListener);
        SelectableGuestDelegateAdapter selectableGuestDelegateAdapter = new SelectableGuestDelegateAdapter(passesResourceManager);
        selectableGuestDelegateAdapter.setOnSelectableGuestItemCheckedListener(anonymousClass1);
        selectableGuestDelegateAdapter.setOnUpdateAgeListener(onUpdateAgeListener2);
        ((e) this).delegateAdapters.k(RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM, selectableGuestDelegateAdapter);
        initAccessibilityDelegates();
    }

    private Map<AgeGroup, String> generateAgeGroupToStringMap(Map<AgeGroup, Integer> map) {
        HashMap mapT = q1.t();
        for (Map.Entry<AgeGroup, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getValue().intValue();
            if (iIntValue == 0) {
                mapT.put(entry.getKey(), null);
            } else {
                mapT.put(entry.getKey(), this.passesResourceManager.getSalesAssignGuests(iIntValue == 1 ? PassesResourceConstants.SalesAssignGuestsConstants.ASSIGN_TOTAL_PER_AGE_GROUP : PassesResourceConstants.SalesAssignGuestsConstants.ASSIGN_TOTAL_PER_AGE_GROUP_MULTIPLE).replace("[total]", String.valueOf(iIntValue)).replace("[ageGroup]", this.passesResourceManager.getCommon(entry.getKey().getKey() + "Label")));
            }
        }
        return mapT;
    }

    private void initGenericViewItems(ButtonAdapter.ButtonAdapterListener buttonAdapterListener) {
        this.passAndGuestsInfoTextItem = new PassAndGuestsInfoTextItem();
        this.addItemViewItem = new ButtonItem(RecyclerViewConstants.BUTTON_ITEM, this.passesResourceManager.getSalesAssignGuests(PassesResourceConstants.SalesAssignGuestsConstants.ADD_GUEST));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.PASS_AND_GUESTS_INFO_ITEM, new PassAndGuestsInfoDelegateAdapter(n1.j(this.partyMixMap.keySet()), this.passesResourceManager));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.BUTTON_ITEM, new ButtonAdapter(R.layout.item_add_item_ap_commerce, R.id.add_item_button, buttonAdapterListener));
    }

    private void initSections() {
        createSections();
        ((e) this).delegateAdapters.k(this.selectedPassholdersSection.getViewType(), new SectionAdapter(R.layout.item_section_no_header_title, this.passesResourceManager));
        ((e) this).delegateAdapters.k(this.unselectedPassholdersSection.getViewType(), new StickyHeaderShadowAdapter(R.layout.item_generic_section_with_top_bar_and_shadow));
        ((e) this).delegateAdapters.k(this.unavailablePassholderSection.getViewType(), new UnavailableSectionDelegateAdapter(R.layout.item_unavailable_section, null, "", this.passesResourceManager));
    }

    private void moveSectionItems(Section section, Section section2, AgeGroup ageGroup, boolean z) {
        if (section == null || section2 == null || section.isEmpty()) {
            return;
        }
        ArrayList arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        for (SelectableGuestWithAgeItem selectableGuestWithAgeItem : section.getItems()) {
            if (selectableGuestWithAgeItem.getAgeGroup() == ageGroup) {
                updateGuest(z, selectableGuestWithAgeItem);
                arrayListI.add(selectableGuestWithAgeItem);
                arrayListI2.add(selectableGuestWithAgeItem);
            }
        }
        if (arrayListI.size() == section.size()) {
            arrayListI.clear();
            List list = ((e) this).items;
            arrayListI.addAll(list.subList(list.indexOf(section), ((e) this).items.indexOf(section) + section.size() + 1));
        }
        section.removeItemsAndNotify(arrayListI);
        notifyDataSetChanged();
        section2.addAllAndNotify(arrayListI2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGuestSelected(boolean z, int i) {
        if (i == -1) {
            return;
        }
        SelectableGuestWithAgeItem selectableGuestWithAgeItem = (g) ((e) this).items.get(i);
        if (126 != selectableGuestWithAgeItem.getViewType()) {
            return;
        }
        SelectableGuestWithAgeItem selectableGuestWithAgeItem2 = selectableGuestWithAgeItem;
        selectableGuestWithAgeItem2.setChecked(z);
        this.onSalesGuestItemClickedListener.onSalesGuestItemClicked(selectableGuestWithAgeItem2.getGuest(), selectableGuestWithAgeItem2.getAgeGroup(), selectableGuestWithAgeItem2.isChecked());
        if (!z) {
            this.partyMixMap.put(selectableGuestWithAgeItem2.getAgeGroup(), Integer.valueOf(this.partyMixMap.get(selectableGuestWithAgeItem2.getAgeGroup()).intValue() + 1));
            this.selectedPassholdersSection.removeAndNotify(selectableGuestWithAgeItem2);
            this.unselectedPassholdersSection.addAndNotify(selectableGuestWithAgeItem2);
            moveSectionItems(this.unavailablePassholderSection, this.unselectedPassholdersSection, selectableGuestWithAgeItem2.getAgeGroup(), true);
            updateGuestsAssignedInfo(this.partyMixMap);
            this.selectedPassholdersSectionListener.onVisibilityChange(false);
            return;
        }
        this.partyMixMap.put(selectableGuestWithAgeItem2.getAgeGroup(), Integer.valueOf(this.partyMixMap.get(selectableGuestWithAgeItem2.getAgeGroup()).intValue() - 1));
        this.unselectedPassholdersSection.removeAndNotify(selectableGuestWithAgeItem2);
        this.selectedPassholdersSection.addAndNotify(selectableGuestWithAgeItem2);
        if (this.partyMixMap.get(selectableGuestWithAgeItem2.getAgeGroup()).intValue() == 0) {
            moveSectionItems(this.unselectedPassholdersSection, this.unavailablePassholderSection, selectableGuestWithAgeItem2.getAgeGroup(), false);
        }
        updateGuestsAssignedInfo(this.partyMixMap);
        Iterator<Map.Entry<AgeGroup, Integer>> it = this.partyMixMap.entrySet().iterator();
        while (true) {
            boolean z2 = true;
            while (true) {
                if (!it.hasNext()) {
                    this.selectedPassholdersSectionListener.onVisibilityChange(z2);
                    return;
                }
                Map.Entry<AgeGroup, Integer> next = it.next();
                if (!z2 || next.getValue().intValue() != 0) {
                    z2 = false;
                }
            }
        }
    }

    private void updateGuest(boolean z, SelectableGuestWithAgeItem selectableGuestWithAgeItem) {
        selectableGuestWithAgeItem.setEnabled(z);
        selectableGuestWithAgeItem.setShowUpdateAge(!z);
        selectableGuestWithAgeItem.setChecked(false);
    }

    public void emptyScreen() {
        removeItemsAfterAndNotify(-1);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected boolean enableContinueButton() {
        Iterator<Map.Entry<AgeGroup, Integer>> it = this.partyMixMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().intValue() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected int getPositionOffset() {
        return 0;
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter
    protected void initOtherAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(this.unavailablePassholderSection.getViewType(), new SectionAccessibilityAdapter(R.plurals.ap_guest_selection_blank_section_accessibility, R.plurals.ap_guest_selection_other_tickets_accessibility));
        ((b) this).accessibilityDelegateAdapters.k(this.passAndGuestsInfoTextItem.getViewType(), new PassAndGuestsInfoAccessibilityAdapter());
        new ButtonAccessibilityAdapter(this.passesResourceManager.getSalesAssignGuests(PassesResourceConstants.SalesAssignGuestsConstants.ADD_GUEST), R.id.add_item_button_layout);
    }

    public void resetUnselectedSectionHeaderTitle() {
        this.unselectedPassholdersSection.setText(this.passesResourceManager.getSalesAssignGuests("selectGuests"));
    }

    public void showAddGuestButton() {
        addViewTypeOnceAndNotify(this.addItemViewItem);
    }

    public void showTextHeader(String str) {
        int iIndexOf = ((e) this).items.indexOf(this.passAndGuestsInfoTextItem);
        this.passAndGuestsInfoTextItem.setPassName(str);
        this.passAndGuestsInfoTextItem.setGuestsAssignedInfo(generateAgeGroupToStringMap(this.partyMixMap));
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        } else {
            addViewTypeOnceAndNotify(0, this.passAndGuestsInfoTextItem);
        }
    }

    public void updateGuestsAssignedInfo(Map<AgeGroup, Integer> map) {
        this.passAndGuestsInfoTextItem.setGuestsAssignedInfo(generateAgeGroupToStringMap(map));
        notifyItemChanged(((e) this).items.indexOf(this.passAndGuestsInfoTextItem));
    }
}
