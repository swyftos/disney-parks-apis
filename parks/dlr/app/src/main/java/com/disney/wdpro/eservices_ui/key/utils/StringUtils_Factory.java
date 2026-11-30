package com.disney.wdpro.eservices_ui.key.utils;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class StringUtils_Factory implements e<StringUtils> {

    private static final class InstanceHolder {
        static final StringUtils_Factory INSTANCE = new StringUtils_Factory();

        private InstanceHolder() {
        }
    }

    public static StringUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StringUtils newInstance() {
        return new StringUtils();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StringUtils m96get() {
        return newInstance();
    }
}
