package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.ticketcommerce.mvp.views.BaseView;
import com.google.common.base.s;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public abstract class BasePresenter<BV extends BaseView> {
    private final Bus bus;
    private boolean isBusRegistered;
    protected BV view;

    protected BasePresenter(Bus bus) {
        this.bus = bus;
    }

    public void attachView(BV bv) {
        s.t(bv, "view to be attached must not be null");
        if (!this.isBusRegistered) {
            this.bus.register(this);
            this.isBusRegistered = true;
        }
        this.view = bv;
    }

    public void detachView() {
        if (this.isBusRegistered) {
            this.bus.unregister(this);
            this.isBusRegistered = false;
        }
        this.view = null;
    }

    protected boolean isViewAttached() {
        return this.view != null;
    }
}
