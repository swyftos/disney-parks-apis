package com.disney.wdpro.locationservices.location_regions.log;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DisneyLocationEventDebugHandler_Factory implements e<DisneyLocationEventDebugHandler> {

    private static final class InstanceHolder {
        static final DisneyLocationEventDebugHandler_Factory INSTANCE = new DisneyLocationEventDebugHandler_Factory();

        private InstanceHolder() {
        }
    }

    public static DisneyLocationEventDebugHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DisneyLocationEventDebugHandler newInstance() {
        return new DisneyLocationEventDebugHandler();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationEventDebugHandler m444get() {
        return newInstance();
    }
}
