package com.disney.wdpro.apcommerce.ui.adapters.guestselection;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.SectionAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.SelectablePassHolderAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.model.ButtonItem;
import com.disney.wdpro.apcommerce.ui.model.SelectAllViewItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.views.Section;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.accessibility.e;
import com.disney.wdpro.support.sticky_header.f;
import com.disney.wdpro.support.sticky_header.l;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class BaseGuestSelectionAdapter extends b implements Section.SectionUpdateListener<g>, l, e<SelectableGuestItem> {
    protected ButtonItem addItemViewItem;
    protected final SelectableGuestDelegateAdapter.OnChangePassListener changePassListener = new SelectableGuestDelegateAdapter.OnChangePassListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.guestselection.BaseGuestSelectionAdapter.1
        @Override // com.disney.wdpro.apcommerce.ui.adapters.guestselection.SelectableGuestDelegateAdapter.OnChangePassListener
        public void onChangePassListener(int i) {
            BaseGuestSelectionAdapter baseGuestSelectionAdapter = BaseGuestSelectionAdapter.this;
            if (baseGuestSelectionAdapter.onChangePassListener != null) {
                BaseGuestSelectionAdapter.this.onChangePassListener.onChangePass(((SelectableGuestItem) ((com.disney.wdpro.commons.adapter.e) baseGuestSelectionAdapter).items.get(i)).getVisualId());
            }
        }
    };
    protected d loaderViewItem;
    protected OnChangePassListener onChangePassListener;
    protected OnCheckSelectableGuestItemListener onCheckSelectableGuestItemListener;
    private String remainingSectionText;
    protected List<Section<SelectableGuestItem>> sections;
    protected SelectAllViewItem selectAllViewItem;
    protected Section<SelectableGuestItem> selectedPassholdersSection;
    protected OnSelectedPassholdersSectionListener selectedPassholdersSectionListener;
    private String selectedSectionText;
    protected Section<SelectableGuestItem> unavailablePassholderSection;
    private String unavailableSectionText;
    protected Section<SelectableGuestItem> unselectedPassholdersSection;
    private String unselectedSectionText;

    public interface OnChangePassListener {
        void onCardCalendarClicked(int i);

        void onChangePass(String str);

        void onLinkClicked(String str);
    }

    public interface OnCheckSelectableGuestItemListener {
        void deselectAll();

        String onCheckSelectableGuestItem(String str);

        void selectAll();
    }

    public interface OnSelectedPassholdersSectionListener {
        void onVisibilityChange(boolean z);
    }

    public BaseGuestSelectionAdapter(String str, String str2, String str3, String str4) {
        this.selectedSectionText = str;
        this.unselectedSectionText = str2;
        this.unavailableSectionText = str3;
        this.remainingSectionText = str4;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        ((b) this).accessibilityDelegateAdapters = new m1();
    }

    private g getSectionByViewType(int i) {
        if (i == this.selectedPassholdersSection.getViewType()) {
            return this.selectedPassholdersSection;
        }
        if (i == this.unselectedPassholdersSection.getViewType()) {
            return this.unselectedPassholdersSection;
        }
        if (i == this.unavailablePassholderSection.getViewType()) {
            return this.unavailablePassholderSection;
        }
        return null;
    }

    private int getSectionOffset(Section section) {
        int positionOffset = getPositionOffset();
        int iIndexOf = indexOf(128);
        int iIndexOf2 = indexOf(RecyclerViewConstants.VIEW_MAGIC_KEY_DETAILS_SECTION_ITEM);
        int iIndexOf3 = indexOf(RecyclerViewConstants.VIEW_BLOCKOUT_CALENDAR_SECTION_ITEM);
        if (iIndexOf2 != -1) {
            positionOffset++;
        }
        if (iIndexOf3 != -1) {
            positionOffset++;
        }
        if (iIndexOf != -1) {
            positionOffset++;
        }
        if (section.equals(this.unselectedPassholdersSection) && !((com.disney.wdpro.commons.adapter.e) this).items.contains(section)) {
            positionOffset += this.selectedPassholdersSection.sizeIncludingSection();
        }
        if (section.equals(this.unavailablePassholderSection) && !((com.disney.wdpro.commons.adapter.e) this).items.contains(section)) {
            positionOffset += this.selectedPassholdersSection.sizeIncludingSection() + this.unselectedPassholdersSection.sizeIncludingSection();
        }
        return positionOffset + 1;
    }

    protected void addSectionAndItems(Section section) {
        if (section.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(section);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(section.getItems());
    }

    protected void createSections() {
        Comparator<SelectableGuestItem> guestItemComparator = SelectableGuestItem.getGuestItemComparator();
        Section.SectionBuilder sectionBuilderListener = new Section.SectionBuilder().viewType(RecyclerViewConstants.SELECTED_PASSES_SECTION).setText(this.selectedSectionText).countVisible(!y.b(this.selectedSectionText)).showBottomLine(false).comparator(guestItemComparator).listener(this);
        this.selectedPassholdersSection = sectionBuilderListener.build();
        sectionBuilderListener.viewType(RecyclerViewConstants.UNSELECTED_PASSES_SECTION).setText(this.unselectedSectionText).countVisible(false).showBottomLine(false).comparator(guestItemComparator).listener(this);
        this.unselectedPassholdersSection = sectionBuilderListener.build();
        sectionBuilderListener.viewType(RecyclerViewConstants.UNAVAILABLE_SECTION).setText(this.unavailableSectionText).countVisible(true).showBottomLine(false).comparator(guestItemComparator).listener(this);
        this.unavailablePassholderSection = sectionBuilderListener.build();
        ArrayList arrayListI = n1.i();
        this.sections = arrayListI;
        arrayListI.add(this.selectedPassholdersSection);
        this.sections.add(this.unselectedPassholdersSection);
        this.sections.add(this.unavailablePassholderSection);
    }

    protected boolean enableContinueButton() {
        return true;
    }

    protected void fadeItems(List<? extends c80.a> list) {
        Iterator<? extends c80.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().setFade(true);
        }
    }

    public int getHeaderType(int i) {
        SelectableGuestItem selectableGuestItem = (g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
        if (!(selectableGuestItem instanceof SelectableGuestItem)) {
            if (selectableGuestItem instanceof Section) {
                return selectableGuestItem.getViewType();
            }
            return -1;
        }
        SelectableGuestItem selectableGuestItem2 = selectableGuestItem;
        if (this.selectedPassholdersSection.contains(selectableGuestItem2) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.selectedPassholdersSection)) {
            return this.selectedPassholdersSection.getViewType();
        }
        if (this.unselectedPassholdersSection.contains(selectableGuestItem2) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.unselectedPassholdersSection)) {
            return this.unselectedPassholdersSection.getViewType();
        }
        if (this.unavailablePassholderSection.contains(selectableGuestItem2) && ((com.disney.wdpro.commons.adapter.e) this).items.contains(this.unavailablePassholderSection)) {
            return this.unavailablePassholderSection.getViewType();
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return 0;
    }

    protected int getPositionOffset() {
        return -1;
    }

    protected int getSectionPosition(Section section) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section);
        return iIndexOf == -1 ? getSectionOffset(section) : iIndexOf + 1;
    }

    public int getSelectedPassesCount() {
        return this.selectedPassholdersSection.getItems().size();
    }

    public int getUnselectableProductCount() {
        return this.unavailablePassholderSection.getItems().size();
    }

    int indexOf(int i) {
        for (int i2 = 0; i2 < ((com.disney.wdpro.commons.adapter.e) this).items.size(); i2++) {
            if (((g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i2)).getViewType() == i) {
                return i2;
            }
        }
        return -1;
    }

    protected void initAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.GUEST_PASS_SELECTION_ITEM, new SelectablePassHolderAccessibilityAdapter(this));
        ((b) this).accessibilityDelegateAdapters.k(this.selectedPassholdersSection.getViewType(), new SectionAccessibilityAdapter(R.plurals.ap_guest_selection_selected_passes_accessibility, R.plurals.ap_guest_selection_blank_section_accessibility));
        ((b) this).accessibilityDelegateAdapters.k(this.unselectedPassholdersSection.getViewType(), new SectionAccessibilityAdapter(R.plurals.ap_guest_selection_no_count_unselected_passes_accessibility, R.plurals.ap_guest_selection_count_unselected_passes_accessibility));
        initOtherAccessibilityDelegates();
    }

    protected abstract void initOtherAccessibilityDelegates();

    public void initSelectableGuestItemsSection(List<SelectableGuestItem> list, List<SelectableGuestItem> list2, List<SelectableGuestItem> list3) {
        int size;
        int size2 = ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1;
        if (!this.unavailablePassholderSection.isEmpty() || !this.selectedPassholdersSection.isEmpty() || !this.unselectedPassholdersSection.isEmpty()) {
            createSections();
        }
        if (list.isEmpty()) {
            size = 0;
        } else {
            this.selectedPassholdersSection.addAll(list);
            addSectionAndItems(this.selectedPassholdersSection);
            size = this.selectedPassholdersSection.size();
            this.unselectedPassholdersSection.setText(this.remainingSectionText);
            this.selectedPassholdersSectionListener.onVisibilityChange(enableContinueButton());
        }
        if (!list2.isEmpty()) {
            this.unselectedPassholdersSection.addAll(list2);
            addSectionAndItems(this.unselectedPassholdersSection);
            size += this.unselectedPassholdersSection.size();
        }
        if (!list3.isEmpty()) {
            fadeItems(list3);
            this.unavailablePassholderSection.addAll(list3);
            addSectionAndItems(this.unavailablePassholderSection);
            size += this.unavailablePassholderSection.size();
        }
        notifyItemRangeInserted(size2, size);
    }

    public boolean isHeader(int i) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.get(i) instanceof Section;
    }

    protected void moveOneSectionToAnotherAndNotify(Section section, Section section2) {
        if (section == null || section2 == null || section.isEmpty()) {
            return;
        }
        ArrayList arrayListJ = n1.j(section.getItems());
        ArrayList arrayListI = n1.i();
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        arrayListI.addAll(list.subList(list.indexOf(section), ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(section) + section.size() + 1));
        section.removeItemsAndNotify(arrayListI);
        notifyDataSetChanged();
        section2.addAllAndNotify(arrayListJ);
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemAndHeaderInserted(Section section, g gVar) {
        addViewTypeOnceAndNotify(getSectionPosition(section), section);
        notifyItemInserted(section, gVar);
        if (section.equals(this.selectedPassholdersSection)) {
            this.selectedPassholdersSectionListener.onVisibilityChange(!section.isEmpty());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemAndHeaderRemoved(Section section, g gVar) {
        removeViewTypeAndNotify(section);
        removeViewTypeAndNotify(gVar);
        if (section.equals(this.selectedPassholdersSection)) {
            this.selectedPassholdersSectionListener.onVisibilityChange(false);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemInserted(Section section, g gVar) {
        addViewTypeOnceAndNotify(getSectionPosition(section) + section.indexOf(gVar), gVar);
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemRemoved(Section section, g gVar) {
        removeViewTypeAndNotify(gVar);
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemsAndHeaderInserted(Section section, List<g> list) {
        int sectionPosition = getSectionPosition(section);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(sectionPosition, section);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(sectionPosition + 1, list);
        notifyItemRangeInserted(sectionPosition, section.sizeIncludingSection());
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemsAndHeaderRemoved(Section section, List<g> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.removeAll(list);
        section.clear();
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemsInserted(Section section, List<g> list) {
        Iterator<g> it = list.iterator();
        while (it.hasNext()) {
            notifyItemInserted(section, it.next());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.views.Section.SectionUpdateListener
    public void notifyItemsRemoved(Section section, List<g> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.removeAll(list);
    }

    public void onBindHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindViewHolder(g0Var, sectionByViewType);
        }
    }

    public void onBindStickyHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            if (i == this.unavailablePassholderSection.getViewType()) {
                g0Var.itemView.findViewById(R.id.unavailable_description).setVisibility(8);
            }
            ((f) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(g0Var, sectionByViewType);
        }
    }

    protected void setAllItemsSelected(boolean z) {
        if (z && !this.unselectedPassholdersSection.isEmpty()) {
            updateItems(true, true, this.unselectedPassholdersSection.getItems());
            moveOneSectionToAnotherAndNotify(this.unselectedPassholdersSection, this.selectedPassholdersSection);
            this.selectAllViewItem.setChecked(true);
            updateSelectedGuestItemsSectionCount();
            this.onCheckSelectableGuestItemListener.selectAll();
        } else if (!z && !this.selectedPassholdersSection.isEmpty()) {
            updateItems(false, false, this.selectedPassholdersSection.getItems());
            moveOneSectionToAnotherAndNotify(this.selectedPassholdersSection, this.unselectedPassholdersSection);
            this.selectAllViewItem.setChecked(false);
            updateSelectedGuestItemsSectionCount();
            updateUnselectedGuestItemsText();
            this.onCheckSelectableGuestItemListener.deselectAll();
        }
        this.selectedPassholdersSectionListener.onVisibilityChange(!this.selectedPassholdersSection.isEmpty());
    }

    protected List<SelectableGuestItem> updateItems(boolean z, boolean z2, List<SelectableGuestItem> list) {
        for (SelectableGuestItem selectableGuestItem : list) {
            selectableGuestItem.setShowChangePass(z);
            selectableGuestItem.setChecked(z2);
        }
        return list;
    }

    protected void updateSelectedGuestItemsSectionCount() {
        int iIndexOf = indexOf(this.selectedPassholdersSection.getViewType());
        if (iIndexOf == -1 || this.selectedPassholdersSection.isEmpty()) {
            return;
        }
        notifyItemChanged(iIndexOf);
    }

    protected void updateUnselectedGuestItemsText() {
        int iIndexOf = indexOf(this.unselectedPassholdersSection.getViewType());
        if (iIndexOf != -1) {
            if (this.selectedPassholdersSection.isEmpty() && !this.unselectedPassholdersSection.getText().equals(this.unselectedSectionText)) {
                this.unselectedPassholdersSection.setText(this.unselectedSectionText);
                notifyItemChanged(iIndexOf);
            } else {
                if (this.unselectedPassholdersSection.getText().equals(this.remainingSectionText)) {
                    return;
                }
                this.unselectedPassholdersSection.setText(this.remainingSectionText);
                notifyItemChanged(iIndexOf);
            }
        }
    }

    public int positionInGroup(SelectableGuestItem selectableGuestItem) {
        p pVarFindSectionContaining = Section.findSectionContaining(this.sections, selectableGuestItem);
        if (pVarFindSectionContaining.d()) {
            return ((Section) pVarFindSectionContaining.c()).indexOf(selectableGuestItem) + 1;
        }
        return 0;
    }

    public int size(SelectableGuestItem selectableGuestItem) {
        p pVarFindSectionContaining = Section.findSectionContaining(this.sections, selectableGuestItem);
        if (pVarFindSectionContaining.d()) {
            return ((Section) pVarFindSectionContaining.c()).size();
        }
        return 0;
    }
}
