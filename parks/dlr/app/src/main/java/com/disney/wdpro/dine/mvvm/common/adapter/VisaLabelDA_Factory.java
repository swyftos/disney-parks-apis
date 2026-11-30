package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class VisaLabelDA_Factory implements e<VisaLabelDA> {

    private static final class InstanceHolder {
        static final VisaLabelDA_Factory INSTANCE = new VisaLabelDA_Factory();

        private InstanceHolder() {
        }
    }

    public static VisaLabelDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VisaLabelDA newInstance() {
        return new VisaLabelDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VisaLabelDA m217get() {
        return newInstance();
    }
}
