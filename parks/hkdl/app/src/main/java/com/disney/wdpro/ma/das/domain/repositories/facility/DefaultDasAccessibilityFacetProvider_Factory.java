package com.disney.wdpro.ma.das.domain.repositories.facility;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DefaultDasAccessibilityFacetProvider_Factory implements e<DefaultDasAccessibilityFacetProvider> {

    private static final class InstanceHolder {
        static final DefaultDasAccessibilityFacetProvider_Factory INSTANCE = new DefaultDasAccessibilityFacetProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultDasAccessibilityFacetProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultDasAccessibilityFacetProvider newInstance() {
        return new DefaultDasAccessibilityFacetProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultDasAccessibilityFacetProvider m23get() {
        return newInstance();
    }
}
