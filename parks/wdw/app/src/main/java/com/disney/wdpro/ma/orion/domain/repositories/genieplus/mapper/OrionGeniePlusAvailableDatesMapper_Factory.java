package com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGeniePlusAvailableDatesMapper_Factory implements e<OrionGeniePlusAvailableDatesMapper> {

    private static final class InstanceHolder {
        static final OrionGeniePlusAvailableDatesMapper_Factory INSTANCE = new OrionGeniePlusAvailableDatesMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGeniePlusAvailableDatesMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGeniePlusAvailableDatesMapper newInstance() {
        return new OrionGeniePlusAvailableDatesMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailableDatesMapper m40get() {
        return newInstance();
    }
}
