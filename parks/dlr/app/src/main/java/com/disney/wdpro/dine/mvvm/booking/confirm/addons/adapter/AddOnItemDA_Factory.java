package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnItemDA_Factory implements e<AddOnItemDA> {
    private final j<AddOnItemDA.ActionsListener> actionsListenerProvider;

    private AddOnItemDA_Factory(j<AddOnItemDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static AddOnItemDA_Factory create(j<AddOnItemDA.ActionsListener> jVar) {
        return new AddOnItemDA_Factory(jVar);
    }

    public static AddOnItemDA newInstance(AddOnItemDA.ActionsListener actionsListener) {
        return new AddOnItemDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnItemDA m107get() {
        return newInstance((AddOnItemDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
