package com.disney.wdpro.mmdp.common.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpUiPassToAnalyticsPassMapper_Factory implements e<MmdpUiPassToAnalyticsPassMapper> {

    private static final class InstanceHolder {
        static final MmdpUiPassToAnalyticsPassMapper_Factory INSTANCE = new MmdpUiPassToAnalyticsPassMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpUiPassToAnalyticsPassMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpUiPassToAnalyticsPassMapper newInstance() {
        return new MmdpUiPassToAnalyticsPassMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpUiPassToAnalyticsPassMapper m62get() {
        return newInstance();
    }
}
