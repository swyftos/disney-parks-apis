package com.disney.wdpro.opp.dine.mvvm.wasabi.domain;

import jm0.e;

/* JADX INFO: loaded from: classes15.dex */
public final class WasabiPickupQrEncoder_Factory implements e<WasabiPickupQrEncoder> {

    private static final class InstanceHolder {
        static final WasabiPickupQrEncoder_Factory INSTANCE = new WasabiPickupQrEncoder_Factory();

        private InstanceHolder() {
        }
    }

    public static WasabiPickupQrEncoder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WasabiPickupQrEncoder newInstance() {
        return new WasabiPickupQrEncoder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiPickupQrEncoder m341get() {
        return newInstance();
    }
}
