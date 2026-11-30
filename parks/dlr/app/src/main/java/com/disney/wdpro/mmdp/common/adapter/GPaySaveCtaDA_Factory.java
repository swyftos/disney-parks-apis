package com.disney.wdpro.mmdp.common.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class GPaySaveCtaDA_Factory implements e<GPaySaveCtaDA> {
    private final j<GPaySaveCtaDA.ActionListener> actionListenerProvider;

    private GPaySaveCtaDA_Factory(j<GPaySaveCtaDA.ActionListener> jVar) {
        this.actionListenerProvider = jVar;
    }

    public static GPaySaveCtaDA_Factory create(j<GPaySaveCtaDA.ActionListener> jVar) {
        return new GPaySaveCtaDA_Factory(jVar);
    }

    public static GPaySaveCtaDA newInstance(GPaySaveCtaDA.ActionListener actionListener) {
        return new GPaySaveCtaDA(actionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GPaySaveCtaDA m41get() {
        return newInstance((GPaySaveCtaDA.ActionListener) this.actionListenerProvider.get());
    }
}
