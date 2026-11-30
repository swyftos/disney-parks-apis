package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.adapters.accessibility.SelectableGuestAccessibilityAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class PartySelectAdapter extends BaseCommerceRecyclerViewAdapter implements com.disney.wdpro.support.section.e.b<com.disney.wdpro.commons.adapter.g>, com.disney.wdpro.support.sticky_header.l, com.disney.wdpro.support.accessibility.e<SelectableGuestItem> {
    protected OnGuestSectionListener guestSectionListener;
    private HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem;
    private final String loadingMessage;
    private int maxPartySize;
    private final SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener;
    protected List<com.disney.wdpro.support.section.e<SelectableGuestItem>> sections;
    protected com.disney.wdpro.support.section.e<SelectableGuestItem> selectedPassholdersSection;
    private HeaderTitleAndDescriptionItem titleAndDescriptionItem;
    protected com.disney.wdpro.support.section.e<SelectableGuestItem> unselectedPassholdersSection;
    private final String unselectedSectionText;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface OnGuestSectionListener {
        void onGuestSelected(boolean z);

        void persistGuestSelectionState(SelectableGuestItem selectableGuestItem);
    }

    public PartySelectAdapter(OnGuestSectionListener onGuestSectionListener, String str, int i, CouchbaseResourceManager couchbaseResourceManager, boolean z, String str2) {
        SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener onSelectableGuestItemCheckedListener = new SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.u
            @Override // com.disney.wdpro.ticketcommerce.ui.adapters.SelectableGuestDelegateAdapter.OnSelectableGuestItemCheckedListener
            public final void onCheckedChanged(boolean z2, int i2) {
                this.a.lambda$new$0(z2, i2);
            }
        };
        this.onSelectableGuestItemCheckedListener = onSelectableGuestItemCheckedListener;
        this.guestSectionListener = onGuestSectionListener;
        this.unselectedSectionText = str;
        this.maxPartySize = i;
        this.loadingMessage = str2;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = new m1();
        initSections();
        initDelegateAdapter();
        SelectableGuestDelegateAdapter selectableGuestDelegateAdapter = new SelectableGuestDelegateAdapter(couchbaseResourceManager, z);
        selectableGuestDelegateAdapter.setOnSelectableGuestItemCheckedListener(onSelectableGuestItemCheckedListener);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM, selectableGuestDelegateAdapter);
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        this.headerTitleAndDescriptionItem = headerTitleAndDescriptionItem;
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM);
    }

    private void checkMaxPartyExceeded() {
        if (this.selectedPassholdersSection.size() >= this.maxPartySize) {
            this.guestSectionListener.onGuestSelected(true);
            enablePassholderSection(this.unselectedPassholdersSection, true);
        } else if (this.selectedPassholdersSection.isEmpty()) {
            this.guestSectionListener.onGuestSelected(false);
            enablePassholderSection(this.unselectedPassholdersSection, false);
        } else {
            this.guestSectionListener.onGuestSelected(true);
            enablePassholderSection(this.unselectedPassholdersSection, false);
        }
    }

    private void clear() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    private void enablePassholderSection(com.disney.wdpro.support.section.e<SelectableGuestItem> eVar, boolean z) {
        int sectionPosition = getSectionPosition(eVar);
        Iterator it = eVar.getItems().iterator();
        while (it.hasNext()) {
            ((SelectableGuestItem) it.next()).setShowFade(z);
            notifyItemChanged(sectionPosition);
            sectionPosition++;
        }
    }

    private com.disney.wdpro.commons.adapter.g getSectionByViewType(int i) {
        if (i == this.selectedPassholdersSection.getViewType()) {
            return this.selectedPassholdersSection;
        }
        if (i == this.unselectedPassholdersSection.getViewType()) {
            return this.unselectedPassholdersSection;
        }
        return null;
    }

    private int getSectionOffset(com.disney.wdpro.support.section.e eVar) {
        int iIndexOf = indexOf(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM) + 1;
        return (!eVar.equals(this.unselectedPassholdersSection) || ((com.disney.wdpro.commons.adapter.e) this).items.contains(eVar)) ? iIndexOf : iIndexOf + this.selectedPassholdersSection.sizeIncludingSection();
    }

    private void initDelegateAdapter() {
        this.vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader, this.loadingMessage, getClass().getSimpleName());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM, new SelectableGuestAccessibilityAdapter(this));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PARTY_SELECT_TICKET_NAME_AND_VALID_DATE, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_header_text_and_description_all_accessible));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, new HeaderTitleAndDescriptionDelegateAdapter(R.layout.item_header_text_and_description));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(10, this.vistaLoaderAdapter);
    }

    private void initSections() {
        createSections();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(this.selectedPassholdersSection.getViewType(), new com.disney.wdpro.support.section.f(R.layout.item_section_no_header_title));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(this.unselectedPassholdersSection.getViewType(), new UnselectedSectionAdapter(this.unselectedSectionText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setGuestChecked, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0(boolean z, int i) {
        if (i != -1) {
            com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
            if (125 == gVar.getViewType()) {
                SelectableGuestItem selectableGuestItem = (SelectableGuestItem) gVar;
                selectableGuestItem.setChecked(z);
                this.guestSectionListener.persistGuestSelectionState(selectableGuestItem);
                if (z) {
                    this.unselectedPassholdersSection.removeAndNotify(selectableGuestItem);
                    this.selectedPassholdersSection.addAndNotify(selectableGuestItem);
                    checkMaxPartyExceeded();
                } else {
                    this.selectedPassholdersSection.removeAndNotify(selectableGuestItem);
                    checkMaxPartyExceeded();
                    this.unselectedPassholdersSection.addAndNotify(selectableGuestItem);
                }
            }
        }
    }

    protected void addSectionAndItems(com.disney.wdpro.support.section.e eVar) {
        if (eVar.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(eVar);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(eVar.getItems());
    }

    protected void createSections() {
        Comparator<SelectableGuestItem> guestItemComparator = SelectableGuestItem.getGuestItemComparator();
        com.disney.wdpro.support.section.e.a aVarN = new com.disney.wdpro.support.section.e.a().p(RecyclerViewConstants.SELECTED_PASSES_SECTION).l(false).o(false).k(guestItemComparator).n(this);
        this.selectedPassholdersSection = aVarN.j();
        aVarN.p(RecyclerViewConstants.UNSELECTED_PASSES_SECTION).l(false).o(false).k(guestItemComparator).n(this);
        this.unselectedPassholdersSection = aVarN.j();
        ArrayList arrayListI = q1.i();
        this.sections = arrayListI;
        arrayListI.add(this.selectedPassholdersSection);
        this.sections.add(this.unselectedPassholdersSection);
    }

    public int getHeaderType(int i) {
        com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
        if (!(gVar instanceof SelectableGuestItem)) {
            if (gVar instanceof com.disney.wdpro.support.section.e) {
                return gVar.getViewType();
            }
            return -1;
        }
        SelectableGuestItem selectableGuestItem = (SelectableGuestItem) gVar;
        if (this.selectedPassholdersSection.contains(selectableGuestItem) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.selectedPassholdersSection)) {
            return this.selectedPassholdersSection.getViewType();
        }
        if (this.unselectedPassholdersSection.contains(selectableGuestItem) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.unselectedPassholdersSection)) {
            return this.unselectedPassholdersSection.getViewType();
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return 0;
    }

    protected int getSectionPosition(com.disney.wdpro.support.section.e eVar) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(eVar);
        return iIndexOf == -1 ? getSectionOffset(eVar) : iIndexOf + 1;
    }

    public void hideLoader() {
        this.vistaLoaderAdapter.stopVistaSpinner();
        clear();
    }

    public void initSelectableGuestItemsSection(List<SelectableGuestItem> list, List<SelectableGuestItem> list2) {
        int size;
        int size2 = ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1;
        if (!this.selectedPassholdersSection.isEmpty() || !this.unselectedPassholdersSection.isEmpty()) {
            createSections();
        }
        if (list.isEmpty()) {
            size = 0;
        } else {
            this.selectedPassholdersSection.addAll(list);
            addSectionAndItems(this.selectedPassholdersSection);
            size = this.selectedPassholdersSection.size();
            this.guestSectionListener.onGuestSelected(true);
        }
        if (!list2.isEmpty()) {
            this.unselectedPassholdersSection.addAll(list2);
            addSectionAndItems(this.unselectedPassholdersSection);
            size += this.unselectedPassholdersSection.size();
        }
        notifyItemRangeInserted(size2, size);
    }

    public boolean isHeader(int i) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.get(i) instanceof com.disney.wdpro.support.section.e;
    }

    public void notifyItemAndHeaderInserted(com.disney.wdpro.support.section.e eVar, com.disney.wdpro.commons.adapter.g gVar) {
        addViewTypeOnceAndNotify(getSectionPosition(eVar), eVar);
        notifyItemInserted(eVar, gVar);
    }

    public void notifyItemAndHeaderRemoved(com.disney.wdpro.support.section.e eVar, com.disney.wdpro.commons.adapter.g gVar) {
        removeViewTypeAndNotify(eVar);
        removeViewTypeAndNotify(gVar);
    }

    public void notifyItemInserted(com.disney.wdpro.support.section.e eVar, com.disney.wdpro.commons.adapter.g gVar) {
        addViewTypeOnceAndNotify(getSectionPosition(eVar) + eVar.indexOf(gVar), gVar);
    }

    public void notifyItemRemoved(com.disney.wdpro.support.section.e eVar, com.disney.wdpro.commons.adapter.g gVar) {
        removeViewTypeAndNotify(gVar);
    }

    public void notifyItemsAndHeaderInserted(com.disney.wdpro.support.section.e eVar, List<com.disney.wdpro.commons.adapter.g> list) {
        int sectionPosition = getSectionPosition(eVar);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(sectionPosition, eVar);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(sectionPosition + 1, list);
        notifyItemRangeInserted(sectionPosition, eVar.sizeIncludingSection());
    }

    public void notifyItemsAndHeaderRemoved(com.disney.wdpro.support.section.e eVar, List<com.disney.wdpro.commons.adapter.g> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.removeAll(list);
        eVar.clear();
    }

    public void notifyItemsInserted(com.disney.wdpro.support.section.e eVar, List<com.disney.wdpro.commons.adapter.g> list) {
        Iterator<com.disney.wdpro.commons.adapter.g> it = list.iterator();
        while (it.hasNext()) {
            notifyItemInserted(eVar, it.next());
        }
    }

    public void notifyItemsRemoved(com.disney.wdpro.support.section.e eVar, List<com.disney.wdpro.commons.adapter.g> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.removeAll(list);
    }

    public void onBindHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindViewHolder(g0Var, sectionByViewType);
        }
    }

    public void onBindStickyHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.support.sticky_header.f) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(g0Var, sectionByViewType);
        }
    }

    public void setHeaderTitleAndDescriptionItem(String str, String str2) {
        this.headerTitleAndDescriptionItem.setTitle(str);
        this.headerTitleAndDescriptionItem.setDescription(str2);
        int iIndexOf = indexOf(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM);
        if (iIndexOf == -1) {
            addViewTypeOnceAndNotify(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.titleAndDescriptionItem) + 1, this.headerTitleAndDescriptionItem);
        } else {
            notifyItemChanged(iIndexOf);
        }
    }

    public void setPartySelectTicketNameAndDescription(HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem) {
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.PARTY_SELECT_TICKET_NAME_AND_VALID_DATE);
        this.titleAndDescriptionItem = headerTitleAndDescriptionItem;
        addViewTypeOnceAndNotify(headerTitleAndDescriptionItem);
    }

    public void showLoader() {
        clear();
        addViewTypeOnceAndNotify(new com.disney.wdpro.commons.adapter.d(10));
    }

    public int positionInGroup(SelectableGuestItem selectableGuestItem) {
        com.google.common.base.p pVarFindSectionContaining = com.disney.wdpro.support.section.e.findSectionContaining(this.sections, selectableGuestItem);
        if (pVarFindSectionContaining.d()) {
            return ((com.disney.wdpro.support.section.e) pVarFindSectionContaining.c()).indexOf(selectableGuestItem) + 1;
        }
        return 0;
    }

    public int size(SelectableGuestItem selectableGuestItem) {
        com.google.common.base.p pVarFindSectionContaining = com.disney.wdpro.support.section.e.findSectionContaining(this.sections, selectableGuestItem);
        if (pVarFindSectionContaining.d()) {
            return ((com.disney.wdpro.support.section.e) pVarFindSectionContaining.c()).size();
        }
        return 0;
    }
}
