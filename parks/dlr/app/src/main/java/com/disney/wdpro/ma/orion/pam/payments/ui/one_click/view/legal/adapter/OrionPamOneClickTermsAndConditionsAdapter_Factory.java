package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickTermsAndConditionsAdapter_Factory implements e<OrionPamOneClickTermsAndConditionsAdapter> {

    private static final class InstanceHolder {
        static final OrionPamOneClickTermsAndConditionsAdapter_Factory INSTANCE = new OrionPamOneClickTermsAndConditionsAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPamOneClickTermsAndConditionsAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPamOneClickTermsAndConditionsAdapter newInstance() {
        return new OrionPamOneClickTermsAndConditionsAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickTermsAndConditionsAdapter m175get() {
        return newInstance();
    }
}
