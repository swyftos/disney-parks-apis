package com.disney.wdpro.secommerce.ui.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import c80.e;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.ui.delegates.AuthenticationCTADelegateAdapter;
import com.disney.wdpro.secommerce.ui.delegates.TicketItemDelegateAdapter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.GeneralLoaderItem;
import com.disney.wdpro.secommerce.ui.model.TextItem;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.support.sticky_header.l;
import com.google.common.collect.q1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsListingAdapter extends BaseSpecialEventCommerceRecyclerViewAdapter implements l, TicketItemDelegateAdapter.TicketBrickListener, AuthenticationCTADelegateAdapter.AuthenticationListener {
    private CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private Map<Integer, e<BrickItem>> sectionList;
    private SpecialEventCommerceConfiguration specialEventCommerceConfiguration;
    private SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;
    private SpecialEventListingListener specialEventListingListener;
    private TicketItemDelegateAdapter ticketItemDelegateAdapter;
    private List<String> userAffiliationList;
    private VistaLoaderAdapter vistaLoaderAdapter;

    public interface SpecialEventListingListener {
        void onAuthenticationCTASelected();

        void onBrickPositionClicked(BrickItem brickItem, int i);
    }

    public SpecialEventsListingAdapter(SpecialEventListingListener specialEventListingListener, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, List<String> list) {
        this.specialEventListingListener = specialEventListingListener;
        this.specialEventCommerceConfiguration = specialEventCommerceConfiguration;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
        this.specialEventCommerceResourceProvider = specialEventCommerceResourceProvider;
        this.userAffiliationList = list;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        this.accessibilityDelegateAdapters = new m1<>();
        initDelegateAdapters();
        this.sectionList = q1.t();
    }

    private g getSectionByViewType(int i) {
        return this.sectionList.get(Integer.valueOf(i));
    }

    private void initDelegateAdapters() {
        this.ticketItemDelegateAdapter = new TicketItemDelegateAdapter(this, this.specialEventCommerceConfiguration, this.specialEventCommerceResourceProvider, this.userAffiliationList);
        VistaLoaderAdapter vistaLoaderAdapter = new VistaLoaderAdapter(R.layout.item_vista_loader_se_commerce, this.cbCommerceSpecialEventsManager.getLoadingString(CBSpecialEventsConstants.LOADING_SPECIAL_EVENTS), SpecialEventsListingAdapter.class.getSimpleName());
        this.vistaLoaderAdapter = vistaLoaderAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, vistaLoaderAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(3, new GeneralLoaderItemAdapter(R.layout.se_item_general_loader, R.id.general_loader_message));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(5, new f(R.layout.divider));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(14, new AuthenticationCTADelegateAdapter(this));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(1, this.ticketItemDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(18, new FooterItemAdapter(R.layout.se_generic_footer_item, R.id.footer_message));
    }

    private int sectionHeaderViewTypeByBrickItem(BrickItem brickItem) {
        for (Map.Entry<Integer, e<BrickItem>> entry : this.sectionList.entrySet()) {
            Iterator it = entry.getValue().getItems().iterator();
            while (it.hasNext()) {
                if (((BrickItem) it.next()).equals(brickItem)) {
                    return entry.getValue().getViewType();
                }
            }
        }
        return -1;
    }

    public void addBrickItemList(List<BrickItem> list, boolean z, List<String> list2) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        this.ticketItemDelegateAdapter.setTicketBrickItemCount(list.size(), z, list2);
        notifyDataSetChanged();
    }

    public void addDividingLine() {
        addViewTypeOnceAndNotify(new d(5));
    }

    public void addErrorLoader(String str) {
        addViewTypeOnceAndNotify(new GeneralLoaderItem(str));
    }

    public void addFooter(String str) {
        addViewTypeOnceAndNotify(new TextItem(str, 18));
    }

    public void displayAuthenticationCTA(AuthenticationCTAItem authenticationCTAItem) {
        addViewTypeOnceAndNotify(authenticationCTAItem);
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public int getHeaderType(int i) {
        g gVar = (g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
        if (gVar instanceof BrickItem) {
            return sectionHeaderViewTypeByBrickItem((BrickItem) gVar);
        }
        if (gVar instanceof e) {
            return gVar.getViewType();
        }
        return -1;
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public int getNextHeaderOffset() {
        return 0;
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public boolean isHeader(int i) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.get(i) instanceof e;
    }

    @Override // com.disney.wdpro.secommerce.ui.delegates.AuthenticationCTADelegateAdapter.AuthenticationListener
    public void navigateToAuthentication() {
        this.specialEventListingListener.onAuthenticationCTASelected();
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public void onBindHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindViewHolder(g0Var, sectionByViewType);
        }
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public void onBindStickyHeaderViewHolder(RecyclerView.g0 g0Var, int i) {
        g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.support.sticky_header.f) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(g0Var, sectionByViewType);
        }
    }

    @Override // com.disney.wdpro.secommerce.ui.delegates.TicketItemDelegateAdapter.TicketBrickListener
    public void onBrickPositionClicked(int i, int i2) {
        SpecialEventListingListener specialEventListingListener = this.specialEventListingListener;
        if (specialEventListingListener != null) {
            specialEventListingListener.onBrickPositionClicked((BrickItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i), i2);
        }
    }

    public void removeErrorLoader() {
        removeItemViewPosition(indexOf(3));
    }

    public void removeProductTypeList() {
        VistaLoaderAdapter vistaLoaderAdapter = this.vistaLoaderAdapter;
        if (vistaLoaderAdapter != null) {
            vistaLoaderAdapter.stopVistaSpinner();
        }
        Iterator it = ((com.disney.wdpro.commons.adapter.e) this).items.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
        notifyDataSetChanged();
    }
}
