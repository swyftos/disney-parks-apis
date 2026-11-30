package com.disney.wdpro.dine.mvvm.common.binder;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class SimpleTextViewBinder_Factory implements e<SimpleTextViewBinder> {

    private static final class InstanceHolder {
        static final SimpleTextViewBinder_Factory INSTANCE = new SimpleTextViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleTextViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleTextViewBinder newInstance() {
        return new SimpleTextViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleTextViewBinder m311get() {
        return newInstance();
    }
}
