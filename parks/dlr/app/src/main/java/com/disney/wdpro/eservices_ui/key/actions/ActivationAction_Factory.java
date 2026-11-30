package com.disney.wdpro.eservices_ui.key.actions;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ActivationAction_Factory implements e<ActivationAction> {

    private static final class InstanceHolder {
        static final ActivationAction_Factory INSTANCE = new ActivationAction_Factory();

        private InstanceHolder() {
        }
    }

    public static ActivationAction_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ActivationAction newInstance() {
        return new ActivationAction();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActivationAction m49get() {
        return newInstance();
    }
}
