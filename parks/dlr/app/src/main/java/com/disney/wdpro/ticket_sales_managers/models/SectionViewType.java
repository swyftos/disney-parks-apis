package com.disney.wdpro.ticket_sales_managers.models;

import com.disney.wdpro.ticket_sales_managers.R;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import java.util.TreeSet;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface SectionViewType<T extends ViewType> extends ViewType {

    public enum SectionType {
        SELECTED_PARTY_MEMBERS(R.string.ticket_sales_party_member_buy_for),
        UNSELECTED_MEMBERS(R.string.ticket_sales_party_member_do_not_buy_for),
        ALL_SET_MEMBERS(R.string.ticket_sales_party_member_has_entitlement);

        private final int sectionHeaderTextResource;

        SectionType(int i) {
            this.sectionHeaderTextResource = i;
        }

        public int getSectionHeaderTextResource() {
            return this.sectionHeaderTextResource;
        }
    }

    public interface SectionUpdateListener<S extends SectionViewType, T extends ViewType> {
        void onSectionItemInserted(S s, T t, boolean z);

        void onSectionItemRemoved(S s, T t, boolean z);
    }

    void addSectionItem(T t, boolean z);

    CharSequence getSectionHeaderText();

    int getSectionItemCount();

    TreeSet<T> getSectionItemViews();

    SectionType getSectionType();

    boolean isEmpty();

    void removeSectionItem(T t, boolean z);
}
