package com.disney.wdpro.opp.dine.common.buy_flow;

import com.disney.wdpro.opp.dine.activity.OppDineActivityPresenter;
import com.disney.wdpro.opp.dine.common.MvpPresenterImpl;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowView;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;

/* JADX INFO: loaded from: classes14.dex */
public abstract class BuyFlowPresenterImp<T extends BuyFlowView> extends MvpPresenterImpl<T> {
    private final Object busEventListener;

    public BuyFlowPresenterImp(StickyEventBus stickyEventBus) {
        super(stickyEventBus);
        this.busEventListener = new StickyEventListener() { // from class: com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowPresenterImp.1
            public String getStickyListenerId() {
                return getClass().getName();
            }

            @Subscribe
            public void subscribeIdle(OppDineActivityPresenter.IdleEvent idleEvent) {
                ((BuyFlowView) ((MvpPresenterImpl) BuyFlowPresenterImp.this).view).dismiss();
            }
        };
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenterImpl, com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onPause() {
        this.bus.unregister(this.busEventListener);
        super.onPause();
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenterImpl, com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onResume() {
        super.onResume();
        this.bus.register(this.busEventListener);
    }
}
