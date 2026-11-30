package com.disney.wdpro.eservices_ui.key.utils;

import jm0.e;

/* JADX INFO: loaded from: classes37.dex */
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
    public StringUtils m100get() {
        return newInstance();
    }
}
