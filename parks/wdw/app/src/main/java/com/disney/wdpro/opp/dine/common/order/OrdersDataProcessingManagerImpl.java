package com.disney.wdpro.opp.dine.common.order;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.WasabiFoodPodDebugLog;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import com.google.common.collect.q1;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes14.dex */
public class OrdersDataProcessingManagerImpl implements OrdersDataProcessingManager {
    private final AuthenticationManager authenticationManager;
    private final StickyEventBus eventBus;
    private OppOrderWrapper latestOppOrderWrapper;
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    private final OppDataStorageManager oppDataStorageManager;
    private boolean shouldRefreshOrdersList = true;
    private final VnManager vnManager;

    @Inject
    public OrdersDataProcessingManagerImpl(StickyEventBus stickyEventBus, VnManager vnManager, OppDataStorageManager oppDataStorageManager, AuthenticationManager authenticationManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        this.eventBus = stickyEventBus;
        this.vnManager = vnManager;
        this.oppDataStorageManager = oppDataStorageManager;
        this.authenticationManager = authenticationManager;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        stickyEventBus.register(this);
    }

    private void checkAndUpdateOppCache(OppOrder oppOrder) {
        OppOrderWrapper oppOrderWrapper = this.latestOppOrderWrapper;
        if (oppOrderWrapper != null && oppOrderWrapper.isDataValid() && this.latestOppOrderWrapper.getId().equals(oppOrder.getId())) {
            if (OppOrderUtils.isOrderNeedsToBeDisplayed(oppOrder) && OppOrderUtils.getOrderGroupType(oppOrder.getOrderState()) == 0) {
                this.latestOppOrderWrapper = OppOrderUtils.buildOppOrderWrapper(oppOrder);
            } else {
                this.latestOppOrderWrapper = null;
                this.shouldRefreshOrdersList = true;
                if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                    WasabiFoodPodDebugLog.cancelTrace("ordersCache.fetchTriggered", "orderLeftUpcoming state=" + oppOrder.getOrderState());
                }
                fetchOrders();
            }
            this.oppDataStorageManager.writeLatestOrder(this.latestOppOrderWrapper);
        }
    }

    private void fetchOrders() {
        onOrderListFetched(this.vnManager.fetchOrdersSynchronously());
    }

    private boolean isValidOrder(OppOrder oppOrder) {
        String strA = a.a(this.authenticationManager);
        if (this.mobileOrderLiveConfigurations.isMobileOrderJwtTokenEnabled()) {
            return true;
        }
        return strA != null && strA.equals(oppOrder.getUserId());
    }

    private void processOrderList(List<OppOrder> list) {
        OppOrder oppOrder = null;
        for (OppOrder oppOrder2 : list) {
            if (OppOrderUtils.isOrderNeedsToBeDisplayed(oppOrder2) && OppOrderUtils.getOrderGroupType(oppOrder2.getOrderState()) == 0 && (oppOrder == null || oppOrder.getDateCreated().after(oppOrder2.getDateCreated()))) {
                oppOrder = oppOrder2;
            }
        }
        OppOrderWrapper oppOrderWrapperBuildOppOrderWrapper = OppOrderUtils.buildOppOrderWrapper(oppOrder);
        this.latestOppOrderWrapper = oppOrderWrapperBuildOppOrderWrapper;
        this.oppDataStorageManager.writeLatestOrder(oppOrderWrapperBuildOppOrderWrapper);
    }

    @Override // com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager
    public void checkAndStoreOldestActiveOrder() {
        this.latestOppOrderWrapper = this.oppDataStorageManager.readLatestOrderSynchronously();
        fetchOrders();
    }

    @Override // com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager
    public void newOrderAdded(OppOrder oppOrder) {
        if (isValidOrder(oppOrder)) {
            if (this.shouldRefreshOrdersList) {
                fetchOrders();
                return;
            }
            OppOrderWrapper oppOrderWrapper = this.latestOppOrderWrapper;
            if (oppOrderWrapper == null || !oppOrderWrapper.isDataValid()) {
                processOrderList(q1.l(new OppOrder[]{oppOrder}));
            }
        }
    }

    @Subscribe
    public void onOrderListFetched(VnManager.FetchOrdersEvent fetchOrdersEvent) {
        if (!fetchOrdersEvent.isSuccess()) {
            this.shouldRefreshOrdersList = true;
            return;
        }
        List<OppOrder> list = (List) fetchOrdersEvent.getPayload();
        if (CollectionUtils.isNullOrEmpty(list)) {
            this.shouldRefreshOrdersList = true;
            processOrderList(q1.i());
            return;
        }
        if (WasabiFoodPodDebugLog.isCancelTraceActive()) {
            for (OppOrder oppOrder : list) {
                if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
                    WasabiFoodPodDebugLog.cancelTrace("ordersCache.fetchResult", oppOrder, "");
                    break;
                }
            }
        }
        this.shouldRefreshOrdersList = false;
        processOrderList(list);
    }

    @Override // com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager
    public void orderListUpdated() {
        if (this.shouldRefreshOrdersList) {
            this.shouldRefreshOrdersList = false;
            fetchOrders();
        }
    }

    @Override // com.disney.wdpro.opp.dine.common.order.OrdersDataProcessingManager
    public void orderUpdated(OppOrder oppOrder) {
        if (WasabiFoodPodDebugLog.isCancelTraceForOrder(oppOrder.getId())) {
            WasabiFoodPodDebugLog.cancelTrace("ordersCache.wsUpdate", oppOrder, "");
        }
        if (isValidOrder(oppOrder)) {
            checkAndUpdateOppCache(oppOrder);
        }
    }
}
