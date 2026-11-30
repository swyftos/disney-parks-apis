package com.disney.wdpro.mmdp.data.repositories.content.selectdesign.mappers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpSelectYourDesignDynamicContentToScreenContentModelMapper_Factory implements e<MmdpSelectYourDesignDynamicContentToScreenContentModelMapper> {

    private static final class InstanceHolder {
        static final MmdpSelectYourDesignDynamicContentToScreenContentModelMapper_Factory INSTANCE = new MmdpSelectYourDesignDynamicContentToScreenContentModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpSelectYourDesignDynamicContentToScreenContentModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpSelectYourDesignDynamicContentToScreenContentModelMapper newInstance() {
        return new MmdpSelectYourDesignDynamicContentToScreenContentModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpSelectYourDesignDynamicContentToScreenContentModelMapper m99get() {
        return newInstance();
    }
}
