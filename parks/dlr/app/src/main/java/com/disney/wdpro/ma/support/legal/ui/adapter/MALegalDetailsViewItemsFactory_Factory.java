package com.disney.wdpro.ma.support.legal.ui.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MALegalDetailsViewItemsFactory_Factory implements e<MALegalDetailsViewItemsFactory> {

    private static final class InstanceHolder {
        static final MALegalDetailsViewItemsFactory_Factory INSTANCE = new MALegalDetailsViewItemsFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static MALegalDetailsViewItemsFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MALegalDetailsViewItemsFactory newInstance() {
        return new MALegalDetailsViewItemsFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALegalDetailsViewItemsFactory m24get() {
        return newInstance();
    }
}
