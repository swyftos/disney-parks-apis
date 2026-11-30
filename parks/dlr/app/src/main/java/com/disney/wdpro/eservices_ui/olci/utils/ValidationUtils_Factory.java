package com.disney.wdpro.eservices_ui.olci.utils;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ValidationUtils_Factory implements e<ValidationUtils> {

    private static final class InstanceHolder {
        static final ValidationUtils_Factory INSTANCE = new ValidationUtils_Factory();

        private InstanceHolder() {
        }
    }

    public static ValidationUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ValidationUtils newInstance() {
        return new ValidationUtils();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ValidationUtils m363get() {
        return newInstance();
    }
}
