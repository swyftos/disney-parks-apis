package com.disney.wdpro.opp.dine.common;

import android.os.Bundle;
import com.disney.wdpro.opp.dine.common.MvpView;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes14.dex */
public abstract class MvpPresenterImpl<T extends MvpView> implements MvpPresenter<T>, StickyEventListener {
    private static final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";
    protected StickyEventBus bus;
    private String stickyListenerId = getClass().getName();
    protected T view;

    public MvpPresenterImpl(StickyEventBus stickyEventBus) {
        this.bus = stickyEventBus;
    }

    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    protected T getView() {
        return this.view;
    }

    protected boolean isViewAttached() {
        return this.view != null;
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onAttachView() {
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onDestroy() {
        this.view = null;
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onPause() {
        this.bus.unregister(this);
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onRestore(Bundle bundle) {
        this.stickyListenerId = bundle.getString(STICKY_LISTENER_ID);
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onResume() {
        this.bus.register(this);
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString(STICKY_LISTENER_ID, this.stickyListenerId);
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onStart() {
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void onStop() {
    }

    @Override // com.disney.wdpro.opp.dine.common.MvpPresenter
    public void setView(T t) {
        this.view = t;
    }
}
