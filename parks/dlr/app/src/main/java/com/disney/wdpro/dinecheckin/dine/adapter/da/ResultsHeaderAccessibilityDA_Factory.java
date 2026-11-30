package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ResultsHeaderAccessibilityDA_Factory implements e<ResultsHeaderAccessibilityDA> {

    private static final class InstanceHolder {
        static final ResultsHeaderAccessibilityDA_Factory INSTANCE = new ResultsHeaderAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ResultsHeaderAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ResultsHeaderAccessibilityDA newInstance() {
        return new ResultsHeaderAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResultsHeaderAccessibilityDA m128get() {
        return newInstance();
    }
}
