package com.disney.wdpro.mmdp.manage.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class GuestDigitalPassDelegateAdapter_Factory implements e<GuestDigitalPassDelegateAdapter> {

    private static final class InstanceHolder {
        static final GuestDigitalPassDelegateAdapter_Factory INSTANCE = new GuestDigitalPassDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static GuestDigitalPassDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GuestDigitalPassDelegateAdapter newInstance() {
        return new GuestDigitalPassDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestDigitalPassDelegateAdapter m222get() {
        return newInstance();
    }
}
