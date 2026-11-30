package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LoaderWithTextAccessibilityViewBinder_Factory implements e<LoaderWithTextAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final LoaderWithTextAccessibilityViewBinder_Factory INSTANCE = new LoaderWithTextAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static LoaderWithTextAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoaderWithTextAccessibilityViewBinder newInstance() {
        return new LoaderWithTextAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoaderWithTextAccessibilityViewBinder m245get() {
        return newInstance();
    }
}
