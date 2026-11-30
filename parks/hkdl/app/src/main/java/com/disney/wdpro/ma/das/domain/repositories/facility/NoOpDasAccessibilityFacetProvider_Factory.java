package com.disney.wdpro.ma.das.domain.repositories.facility;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class NoOpDasAccessibilityFacetProvider_Factory implements e<NoOpDasAccessibilityFacetProvider> {

    private static final class InstanceHolder {
        static final NoOpDasAccessibilityFacetProvider_Factory INSTANCE = new NoOpDasAccessibilityFacetProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static NoOpDasAccessibilityFacetProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpDasAccessibilityFacetProvider newInstance() {
        return new NoOpDasAccessibilityFacetProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NoOpDasAccessibilityFacetProvider m25get() {
        return newInstance();
    }
}
