package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGateErrorContentMapper_Factory implements e<OrionGateErrorContentMapper> {

    private static final class InstanceHolder {
        static final OrionGateErrorContentMapper_Factory INSTANCE = new OrionGateErrorContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGateErrorContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGateErrorContentMapper newInstance() {
        return new OrionGateErrorContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGateErrorContentMapper m21get() {
        return newInstance();
    }
}
