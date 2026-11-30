package com.disney.wdpro.sag.data.datasource.database.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class BagItemMapperImpl_Factory implements e<BagItemMapperImpl> {

    private static final class InstanceHolder {
        static final BagItemMapperImpl_Factory INSTANCE = new BagItemMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static BagItemMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BagItemMapperImpl newInstance() {
        return new BagItemMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BagItemMapperImpl m167get() {
        return newInstance();
    }
}
