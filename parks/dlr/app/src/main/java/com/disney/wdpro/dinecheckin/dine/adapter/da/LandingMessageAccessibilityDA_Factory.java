package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class LandingMessageAccessibilityDA_Factory implements e<LandingMessageAccessibilityDA> {

    private static final class InstanceHolder {
        static final LandingMessageAccessibilityDA_Factory INSTANCE = new LandingMessageAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static LandingMessageAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LandingMessageAccessibilityDA newInstance() {
        return new LandingMessageAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LandingMessageAccessibilityDA m119get() {
        return newInstance();
    }
}
