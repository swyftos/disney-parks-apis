package com.disney.wdpro.recommender.core.di.genie_day;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class GenieDayOrderInfoRepositoryImpl_Factory implements e<GenieDayOrderInfoRepositoryImpl> {

    private static final class InstanceHolder {
        static final GenieDayOrderInfoRepositoryImpl_Factory INSTANCE = new GenieDayOrderInfoRepositoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static GenieDayOrderInfoRepositoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GenieDayOrderInfoRepositoryImpl newInstance() {
        return new GenieDayOrderInfoRepositoryImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GenieDayOrderInfoRepositoryImpl m107get() {
        return newInstance();
    }
}
