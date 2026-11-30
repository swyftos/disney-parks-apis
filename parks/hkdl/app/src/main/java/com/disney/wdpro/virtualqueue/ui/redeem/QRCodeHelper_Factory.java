package com.disney.wdpro.virtualqueue.ui.redeem;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class QRCodeHelper_Factory implements e<QRCodeHelper> {

    private static final class InstanceHolder {
        static final QRCodeHelper_Factory INSTANCE = new QRCodeHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static QRCodeHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static QRCodeHelper newInstance() {
        return new QRCodeHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QRCodeHelper m281get() {
        return newInstance();
    }
}
