package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class HeaderWithDescriptionDA_Factory implements e<HeaderWithDescriptionDA> {

    private static final class InstanceHolder {
        static final HeaderWithDescriptionDA_Factory INSTANCE = new HeaderWithDescriptionDA_Factory();

        private InstanceHolder() {
        }
    }

    public static HeaderWithDescriptionDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HeaderWithDescriptionDA newInstance() {
        return new HeaderWithDescriptionDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderWithDescriptionDA m209get() {
        return newInstance();
    }
}
