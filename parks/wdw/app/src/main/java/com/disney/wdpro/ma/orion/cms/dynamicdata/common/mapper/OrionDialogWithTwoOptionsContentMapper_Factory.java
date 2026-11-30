package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionDialogWithTwoOptionsContentMapper_Factory implements e<OrionDialogWithTwoOptionsContentMapper> {

    private static final class InstanceHolder {
        static final OrionDialogWithTwoOptionsContentMapper_Factory INSTANCE = new OrionDialogWithTwoOptionsContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionDialogWithTwoOptionsContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionDialogWithTwoOptionsContentMapper newInstance() {
        return new OrionDialogWithTwoOptionsContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDialogWithTwoOptionsContentMapper m19get() {
        return newInstance();
    }
}
