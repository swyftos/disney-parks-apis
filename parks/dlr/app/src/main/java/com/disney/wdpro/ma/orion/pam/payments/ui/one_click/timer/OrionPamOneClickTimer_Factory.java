package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickTimer_Factory implements e<OrionPamOneClickTimer> {
    private final j<x> timeProvider;

    private OrionPamOneClickTimer_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static OrionPamOneClickTimer_Factory create(j<x> jVar) {
        return new OrionPamOneClickTimer_Factory(jVar);
    }

    public static OrionPamOneClickTimer newInstance(x xVar) {
        return new OrionPamOneClickTimer(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickTimer m174get() {
        return newInstance((x) this.timeProvider.get());
    }
}
