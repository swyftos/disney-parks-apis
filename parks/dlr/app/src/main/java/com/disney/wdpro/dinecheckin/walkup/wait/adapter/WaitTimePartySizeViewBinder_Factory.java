package com.disney.wdpro.dinecheckin.walkup.wait.adapter;

import com.disney.wdpro.dinecheckin.checkin.view.WaitTimeStepperNumberPicker;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimePartySizeViewBinder_Factory implements tk0.e<WaitTimePartySizeViewBinder> {
    private final j<WaitTimeStepperNumberPicker.Listener> actionsProvider;

    private WaitTimePartySizeViewBinder_Factory(j<WaitTimeStepperNumberPicker.Listener> jVar) {
        this.actionsProvider = jVar;
    }

    public static WaitTimePartySizeViewBinder_Factory create(j<WaitTimeStepperNumberPicker.Listener> jVar) {
        return new WaitTimePartySizeViewBinder_Factory(jVar);
    }

    public static WaitTimePartySizeViewBinder newInstance(WaitTimeStepperNumberPicker.Listener listener) {
        return new WaitTimePartySizeViewBinder(listener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimePartySizeViewBinder m234get() {
        return newInstance((WaitTimeStepperNumberPicker.Listener) this.actionsProvider.get());
    }
}
