package com.disney.wdpro.sag;

import jm0.e;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoSession_Factory implements e<ScanAndGoSession> {

    private static final class InstanceHolder {
        static final ScanAndGoSession_Factory INSTANCE = new ScanAndGoSession_Factory();

        private InstanceHolder() {
        }
    }

    public static ScanAndGoSession_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScanAndGoSession newInstance() {
        return new ScanAndGoSession();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoSession m0get() {
        return newInstance();
    }
}
