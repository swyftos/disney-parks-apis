package com.disney.wdpro.mmdp.common.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPassUiModelToDigitalPassInformationMapper_Factory implements e<MmdpPassUiModelToDigitalPassInformationMapper> {

    private static final class InstanceHolder {
        static final MmdpPassUiModelToDigitalPassInformationMapper_Factory INSTANCE = new MmdpPassUiModelToDigitalPassInformationMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpPassUiModelToDigitalPassInformationMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpPassUiModelToDigitalPassInformationMapper newInstance() {
        return new MmdpPassUiModelToDigitalPassInformationMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPassUiModelToDigitalPassInformationMapper m61get() {
        return newInstance();
    }
}
