package com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickTermsAndConditionsAdapter_Factory implements e<OrionOneClickTermsAndConditionsAdapter> {

    private static final class InstanceHolder {
        static final OrionOneClickTermsAndConditionsAdapter_Factory INSTANCE = new OrionOneClickTermsAndConditionsAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionOneClickTermsAndConditionsAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionOneClickTermsAndConditionsAdapter newInstance() {
        return new OrionOneClickTermsAndConditionsAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickTermsAndConditionsAdapter m53get() {
        return newInstance();
    }
}
