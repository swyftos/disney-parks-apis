package com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory;

import jm0.e;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionConfirmPartyErrorBannerStateFactory_Factory implements e<OrionConfirmPartyErrorBannerStateFactory> {

    private static final class InstanceHolder {
        static final OrionConfirmPartyErrorBannerStateFactory_Factory INSTANCE = new OrionConfirmPartyErrorBannerStateFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionConfirmPartyErrorBannerStateFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionConfirmPartyErrorBannerStateFactory newInstance() {
        return new OrionConfirmPartyErrorBannerStateFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionConfirmPartyErrorBannerStateFactory m700get() {
        return newInstance();
    }
}
