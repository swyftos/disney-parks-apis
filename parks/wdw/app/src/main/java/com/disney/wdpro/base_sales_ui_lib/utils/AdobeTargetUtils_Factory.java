package com.disney.wdpro.base_sales_ui_lib.utils;

import jm0.e;

/* JADX INFO: loaded from: classes34.dex */
public final class AdobeTargetUtils_Factory implements e<AdobeTargetUtils> {

    private static final class InstanceHolder {
        static final AdobeTargetUtils_Factory INSTANCE = new AdobeTargetUtils_Factory();

        private InstanceHolder() {
        }
    }

    public static AdobeTargetUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AdobeTargetUtils newInstance() {
        return new AdobeTargetUtils();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdobeTargetUtils m24get() {
        return newInstance();
    }
}
