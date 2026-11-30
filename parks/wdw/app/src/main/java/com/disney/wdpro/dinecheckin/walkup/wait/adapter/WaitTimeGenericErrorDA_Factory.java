package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WaitTimeGenericErrorDA_Factory implements jm0.e<WaitTimeGenericErrorDA> {
    private final j<WaitTimeGenericErrorDA.Actions> actionsProvider;

    private WaitTimeGenericErrorDA_Factory(j<WaitTimeGenericErrorDA.Actions> jVar) {
        this.actionsProvider = jVar;
    }

    public static WaitTimeGenericErrorDA_Factory create(j<WaitTimeGenericErrorDA.Actions> jVar) {
        return new WaitTimeGenericErrorDA_Factory(jVar);
    }

    public static WaitTimeGenericErrorDA newInstance(WaitTimeGenericErrorDA.Actions actions) {
        return new WaitTimeGenericErrorDA(actions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeGenericErrorDA m231get() {
        return newInstance((WaitTimeGenericErrorDA.Actions) this.actionsProvider.get());
    }
}
