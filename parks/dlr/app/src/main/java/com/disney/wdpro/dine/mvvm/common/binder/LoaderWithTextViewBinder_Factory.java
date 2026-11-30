package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class LoaderWithTextViewBinder_Factory implements e<LoaderWithTextViewBinder> {

    private static final class InstanceHolder {
        static final LoaderWithTextViewBinder_Factory INSTANCE = new LoaderWithTextViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static LoaderWithTextViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoaderWithTextViewBinder newInstance() {
        return new LoaderWithTextViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoaderWithTextViewBinder m246get() {
        return newInstance();
    }
}
