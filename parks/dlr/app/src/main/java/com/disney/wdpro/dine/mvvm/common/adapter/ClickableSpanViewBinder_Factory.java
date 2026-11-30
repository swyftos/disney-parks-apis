package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ClickableSpanViewBinder_Factory implements e<ClickableSpanViewBinder> {

    private static final class InstanceHolder {
        static final ClickableSpanViewBinder_Factory INSTANCE = new ClickableSpanViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static ClickableSpanViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ClickableSpanViewBinder newInstance() {
        return new ClickableSpanViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ClickableSpanViewBinder m204get() {
        return newInstance();
    }
}
