package com.disney.wdpro.ma.support.list_ui.adapter.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MAStickySectionTitleViewTypeFactory_Factory implements e<MAStickySectionTitleViewTypeFactory> {

    private static final class InstanceHolder {
        static final MAStickySectionTitleViewTypeFactory_Factory INSTANCE = new MAStickySectionTitleViewTypeFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static MAStickySectionTitleViewTypeFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAStickySectionTitleViewTypeFactory newInstance() {
        return new MAStickySectionTitleViewTypeFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAStickySectionTitleViewTypeFactory m18get() {
        return newInstance();
    }
}
