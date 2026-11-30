package com.disney.wdpro.ma.orion.ui.legal;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsViewItemsFactory_Factory implements e<OrionLegalDetailsViewItemsFactory> {

    private static final class InstanceHolder {
        static final OrionLegalDetailsViewItemsFactory_Factory INSTANCE = new OrionLegalDetailsViewItemsFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionLegalDetailsViewItemsFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionLegalDetailsViewItemsFactory newInstance() {
        return new OrionLegalDetailsViewItemsFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsViewItemsFactory m458get() {
        return newInstance();
    }
}
