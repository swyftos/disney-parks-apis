package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class BaseConfirmationPresenter {
    protected final Bus bus;
    private boolean isBusRegistered;

    protected BaseConfirmationPresenter(Bus bus) {
        this.bus = bus;
    }

    public abstract ConfirmationBaseView getView();

    public void onViewInflated() {
    }

    public void registerBus() {
        if (this.isBusRegistered) {
            return;
        }
        this.bus.register(this);
        this.isBusRegistered = true;
    }

    public void unregisterBus() {
        if (this.isBusRegistered) {
            this.bus.unregister(this);
            this.isBusRegistered = false;
        }
    }
}
