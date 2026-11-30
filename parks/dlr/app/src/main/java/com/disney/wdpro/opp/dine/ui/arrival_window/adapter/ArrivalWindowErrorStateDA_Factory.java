package com.disney.wdpro.opp.dine.ui.arrival_window.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class ArrivalWindowErrorStateDA_Factory implements e<ArrivalWindowErrorStateDA> {

    private static final class InstanceHolder {
        static final ArrivalWindowErrorStateDA_Factory INSTANCE = new ArrivalWindowErrorStateDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ArrivalWindowErrorStateDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ArrivalWindowErrorStateDA newInstance() {
        return new ArrivalWindowErrorStateDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowErrorStateDA m24get() {
        return newInstance();
    }
}
