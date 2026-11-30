package com.disney.wdpro.ma.orion.payments.ui.one_click.timer;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickTimer_Factory implements e<OrionOneClickTimer> {
    private final j<x> timeProvider;

    private OrionOneClickTimer_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static OrionOneClickTimer_Factory create(j<x> jVar) {
        return new OrionOneClickTimer_Factory(jVar);
    }

    public static OrionOneClickTimer newInstance(x xVar) {
        return new OrionOneClickTimer(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickTimer m52get() {
        return newInstance((x) this.timeProvider.get());
    }
}
