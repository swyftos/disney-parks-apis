package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class HorizontalGrayLineDA_Factory implements e<HorizontalGrayLineDA> {

    private static final class InstanceHolder {
        static final HorizontalGrayLineDA_Factory INSTANCE = new HorizontalGrayLineDA_Factory();

        private InstanceHolder() {
        }
    }

    public static HorizontalGrayLineDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HorizontalGrayLineDA newInstance() {
        return new HorizontalGrayLineDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HorizontalGrayLineDA m210get() {
        return newInstance();
    }
}
