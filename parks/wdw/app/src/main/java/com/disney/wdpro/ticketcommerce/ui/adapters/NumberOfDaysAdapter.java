package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.ui.delegates.ChangeNumOfDaysDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class NumberOfDaysAdapter extends BaseCommerceRecyclerViewAdapter implements DayDelegateAdapter.DayDelegateListener, ChangeNumOfDaysDelegateAdapter.ModsDayDelegateListener {
    private CouchbaseResourceManager couchbaseResourceManager;
    private DayDelegateAdapter dayDelegateAdapter;
    private NumberOfDaysAdapterListener listener;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;

    public interface NumberOfDaysAdapterListener {
        void onDaySelected(DayItem dayItem, int i);
    }

    public NumberOfDaysAdapter(NumberOfDaysAdapterListener numberOfDaysAdapterListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, CouchbaseResourceManager couchbaseResourceManager) {
        this.listener = numberOfDaysAdapterListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.couchbaseResourceManager = couchbaseResourceManager;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = new m1();
        initDelegateAdapters();
    }

    private void initDelegateAdapters() {
        DayDelegateAdapter dayDelegateAdapter = new DayDelegateAdapter(this, this.ticketCommerceResourceProvider, this.couchbaseResourceManager);
        this.dayDelegateAdapter = dayDelegateAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.DAY_ITEM, dayDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.MODS_DAY_ITEM, new ChangeNumOfDaysDelegateAdapter(this));
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.DAY_ITEM, this.dayDelegateAdapter);
    }

    public void addDays(List<DayItem> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.DayDelegateAdapter.DayDelegateListener, com.disney.wdpro.ticketcommerce.ui.delegates.ChangeNumOfDaysDelegateAdapter.ModsDayDelegateListener
    public void onDaySelected(int i) {
        DayItem dayItem = (DayItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
        if (dayItem.isSelected()) {
            return;
        }
        for (com.disney.wdpro.commons.adapter.g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar instanceof DayItem) {
                DayItem dayItem2 = (DayItem) gVar;
                if (dayItem2.isSelected()) {
                    dayItem2.setSelected(false);
                    notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(dayItem2));
                    break;
                }
            }
        }
        dayItem.setSelected(true);
        notifyItemChanged(i);
        NumberOfDaysAdapterListener numberOfDaysAdapterListener = this.listener;
        if (numberOfDaysAdapterListener != null) {
            numberOfDaysAdapterListener.onDaySelected(dayItem, i);
        }
    }

    public void removeAll() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
    }

    public void setAgeGroup(AgeGroup ageGroup) {
        this.dayDelegateAdapter.setAgeGroup(ageGroup);
    }
}
