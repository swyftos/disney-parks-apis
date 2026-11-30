package com.disney.wdpro.eservices_ui.key.actions;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class DeactivationAction_Factory implements e<DeactivationAction> {

    private static final class InstanceHolder {
        static final DeactivationAction_Factory INSTANCE = new DeactivationAction_Factory();

        private InstanceHolder() {
        }
    }

    public static DeactivationAction_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DeactivationAction newInstance() {
        return new DeactivationAction();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeactivationAction m50get() {
        return newInstance();
    }
}
