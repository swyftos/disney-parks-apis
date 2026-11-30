package com.disney.wdpro.dine.mvvm.common.adapter;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class FacilityDetailsDA_Factory implements e<FacilityDetailsDA> {

    private static final class InstanceHolder {
        static final FacilityDetailsDA_Factory INSTANCE = new FacilityDetailsDA_Factory();

        private InstanceHolder() {
        }
    }

    public static FacilityDetailsDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FacilityDetailsDA newInstance() {
        return new FacilityDetailsDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityDetailsDA m255get() {
        return newInstance();
    }
}
