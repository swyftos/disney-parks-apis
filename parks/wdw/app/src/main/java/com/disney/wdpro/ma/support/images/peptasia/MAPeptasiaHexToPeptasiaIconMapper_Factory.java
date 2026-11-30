package com.disney.wdpro.ma.support.images.peptasia;

import jm0.e;

/* JADX INFO: loaded from: classes18.dex */
public final class MAPeptasiaHexToPeptasiaIconMapper_Factory implements e<MAPeptasiaHexToPeptasiaIconMapper> {

    private static final class InstanceHolder {
        static final MAPeptasiaHexToPeptasiaIconMapper_Factory INSTANCE = new MAPeptasiaHexToPeptasiaIconMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MAPeptasiaHexToPeptasiaIconMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAPeptasiaHexToPeptasiaIconMapper newInstance() {
        return new MAPeptasiaHexToPeptasiaIconMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPeptasiaHexToPeptasiaIconMapper m10get() {
        return newInstance();
    }
}
