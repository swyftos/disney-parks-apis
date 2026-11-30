package com.disney.wdpro.ma.support.colorpicker.adapter.delegates;

import com.disney.wdpro.ma.support.colorpicker.view.MAColorCustomizeView;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MACustomizeColorDelegateAdapter_Factory implements e<MACustomizeColorDelegateAdapter> {
    private final j<MAColorCustomizeView.Listener> listenerProvider;

    private MACustomizeColorDelegateAdapter_Factory(j<MAColorCustomizeView.Listener> jVar) {
        this.listenerProvider = jVar;
    }

    public static MACustomizeColorDelegateAdapter_Factory create(j<MAColorCustomizeView.Listener> jVar) {
        return new MACustomizeColorDelegateAdapter_Factory(jVar);
    }

    public static MACustomizeColorDelegateAdapter newInstance(MAColorCustomizeView.Listener listener) {
        return new MACustomizeColorDelegateAdapter(listener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MACustomizeColorDelegateAdapter m9get() {
        return newInstance((MAColorCustomizeView.Listener) this.listenerProvider.get());
    }
}
