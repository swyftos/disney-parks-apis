package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LearnMoreDA_Factory implements tk0.e<LearnMoreDA> {
    private final j<LearnMoreDA.ActionsListener> actionsListenerProvider;

    private LearnMoreDA_Factory(j<LearnMoreDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static LearnMoreDA_Factory create(j<LearnMoreDA.ActionsListener> jVar) {
        return new LearnMoreDA_Factory(jVar);
    }

    public static LearnMoreDA newInstance(LearnMoreDA.ActionsListener actionsListener) {
        return new LearnMoreDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LearnMoreDA m449get() {
        return newInstance((LearnMoreDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
