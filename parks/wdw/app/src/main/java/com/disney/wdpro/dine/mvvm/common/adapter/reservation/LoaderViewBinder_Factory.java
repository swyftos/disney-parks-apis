package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class LoaderViewBinder_Factory implements e<LoaderViewBinder> {

    private static final class InstanceHolder {
        static final LoaderViewBinder_Factory INSTANCE = new LoaderViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static LoaderViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LoaderViewBinder newInstance() {
        return new LoaderViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoaderViewBinder m294get() {
        return newInstance();
    }
}
