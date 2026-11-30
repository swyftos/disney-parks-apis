package com.disney.wdpro.eservices_ui.commons.manager.impl;

import jm0.e;

/* JADX INFO: loaded from: classes36.dex */
public final class ReservationManagerImpl_Factory implements e<ReservationManagerImpl> {

    private static final class InstanceHolder {
        static final ReservationManagerImpl_Factory INSTANCE = new ReservationManagerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ReservationManagerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReservationManagerImpl newInstance() {
        return new ReservationManagerImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReservationManagerImpl m297get() {
        return newInstance();
    }
}
