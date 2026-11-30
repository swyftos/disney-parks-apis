package com.disney.wdpro.mmdp.partyselection.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpScreenVariationMapper_Factory implements e<MmdpScreenVariationMapper> {

    private static final class InstanceHolder {
        static final MmdpScreenVariationMapper_Factory INSTANCE = new MmdpScreenVariationMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpScreenVariationMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpScreenVariationMapper newInstance() {
        return new MmdpScreenVariationMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpScreenVariationMapper m285get() {
        return newInstance();
    }
}
