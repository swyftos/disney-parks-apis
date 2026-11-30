package com.disney.wdpro.mmdp.data.repositories.content.landing.mappers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingDynamicContentToScreenContentModelMapper_Factory implements e<MmdpLandingDynamicContentToScreenContentModelMapper> {

    private static final class InstanceHolder {
        static final MmdpLandingDynamicContentToScreenContentModelMapper_Factory INSTANCE = new MmdpLandingDynamicContentToScreenContentModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpLandingDynamicContentToScreenContentModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpLandingDynamicContentToScreenContentModelMapper newInstance() {
        return new MmdpLandingDynamicContentToScreenContentModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLandingDynamicContentToScreenContentModelMapper m91get() {
        return newInstance();
    }
}
