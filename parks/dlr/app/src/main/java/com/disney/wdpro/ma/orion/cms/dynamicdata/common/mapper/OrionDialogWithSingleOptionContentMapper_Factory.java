package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDialogWithSingleOptionContentMapper_Factory implements e<OrionDialogWithSingleOptionContentMapper> {

    private static final class InstanceHolder {
        static final OrionDialogWithSingleOptionContentMapper_Factory INSTANCE = new OrionDialogWithSingleOptionContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDialogWithSingleOptionContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDialogWithSingleOptionContentMapper newInstance() {
        return new OrionDialogWithSingleOptionContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDialogWithSingleOptionContentMapper m20get() {
        return newInstance();
    }
}
