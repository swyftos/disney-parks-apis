package com.disney.wdpro.mmdp.data.endpoints.mappers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDigitalPassInformationToPassBodyRequestMapper_Factory implements e<MmdpDigitalPassInformationToPassBodyRequestMapper> {

    private static final class InstanceHolder {
        static final MmdpDigitalPassInformationToPassBodyRequestMapper_Factory INSTANCE = new MmdpDigitalPassInformationToPassBodyRequestMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpDigitalPassInformationToPassBodyRequestMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpDigitalPassInformationToPassBodyRequestMapper newInstance() {
        return new MmdpDigitalPassInformationToPassBodyRequestMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpDigitalPassInformationToPassBodyRequestMapper m84get() {
        return newInstance();
    }
}
