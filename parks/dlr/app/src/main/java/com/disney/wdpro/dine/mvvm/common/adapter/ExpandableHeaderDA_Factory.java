package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ExpandableHeaderDA_Factory implements e<ExpandableHeaderDA> {
    private final j<ExpandableHeaderDA.ActionsListener> actionsListenerProvider;

    private ExpandableHeaderDA_Factory(j<ExpandableHeaderDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static ExpandableHeaderDA_Factory create(j<ExpandableHeaderDA.ActionsListener> jVar) {
        return new ExpandableHeaderDA_Factory(jVar);
    }

    public static ExpandableHeaderDA newInstance(ExpandableHeaderDA.ActionsListener actionsListener) {
        return new ExpandableHeaderDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExpandableHeaderDA m206get() {
        return newInstance((ExpandableHeaderDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
