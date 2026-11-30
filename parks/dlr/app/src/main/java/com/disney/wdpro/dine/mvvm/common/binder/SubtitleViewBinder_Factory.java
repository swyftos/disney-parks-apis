package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SubtitleViewBinder_Factory implements e<SubtitleViewBinder> {

    private static final class InstanceHolder {
        static final SubtitleViewBinder_Factory INSTANCE = new SubtitleViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static SubtitleViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SubtitleViewBinder newInstance() {
        return new SubtitleViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SubtitleViewBinder m251get() {
        return newInstance();
    }
}
