package com.disney.wdpro.virtualqueue.core.interfaces;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PeekViewActionsImpl_Factory implements e<PeekViewActionsImpl> {

    private static final class InstanceHolder {
        static final PeekViewActionsImpl_Factory INSTANCE = new PeekViewActionsImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PeekViewActionsImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PeekViewActionsImpl newInstance() {
        return new PeekViewActionsImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PeekViewActionsImpl m164get() {
        return newInstance();
    }
}
