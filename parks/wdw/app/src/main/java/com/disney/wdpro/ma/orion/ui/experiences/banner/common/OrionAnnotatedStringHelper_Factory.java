package com.disney.wdpro.ma.orion.ui.experiences.banner.common;

import jm0.e;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionAnnotatedStringHelper_Factory implements e<OrionAnnotatedStringHelper> {

    private static final class InstanceHolder {
        static final OrionAnnotatedStringHelper_Factory INSTANCE = new OrionAnnotatedStringHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionAnnotatedStringHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionAnnotatedStringHelper newInstance() {
        return new OrionAnnotatedStringHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionAnnotatedStringHelper m260get() {
        return newInstance();
    }
}
