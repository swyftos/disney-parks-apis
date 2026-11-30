package com.disney.wdpro.ma.das.ui.detail.factory;

import jm0.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DasMapDeeplinkBuilder_Factory implements e<DasMapDeeplinkBuilder> {

    private static final class InstanceHolder {
        static final DasMapDeeplinkBuilder_Factory INSTANCE = new DasMapDeeplinkBuilder_Factory();

        private InstanceHolder() {
        }
    }

    public static DasMapDeeplinkBuilder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasMapDeeplinkBuilder newInstance() {
        return new DasMapDeeplinkBuilder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasMapDeeplinkBuilder m155get() {
        return newInstance();
    }
}
