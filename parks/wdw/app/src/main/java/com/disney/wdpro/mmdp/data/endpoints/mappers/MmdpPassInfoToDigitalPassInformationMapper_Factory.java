package com.disney.wdpro.mmdp.data.endpoints.mappers;

import jm0.e;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpPassInfoToDigitalPassInformationMapper_Factory implements e<MmdpPassInfoToDigitalPassInformationMapper> {

    private static final class InstanceHolder {
        static final MmdpPassInfoToDigitalPassInformationMapper_Factory INSTANCE = new MmdpPassInfoToDigitalPassInformationMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpPassInfoToDigitalPassInformationMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpPassInfoToDigitalPassInformationMapper newInstance() {
        return new MmdpPassInfoToDigitalPassInformationMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPassInfoToDigitalPassInformationMapper m85get() {
        return newInstance();
    }
}
