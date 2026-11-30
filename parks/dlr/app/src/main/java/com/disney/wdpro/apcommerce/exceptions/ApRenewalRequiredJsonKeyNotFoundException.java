package com.disney.wdpro.apcommerce.exceptions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ApRenewalRequiredJsonKeyNotFoundException extends ApRequiredJsonKeyNotFoundException {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ApRenewalRequiredJsonKeys {
    }

    ApRenewalRequiredJsonKeyNotFoundException(String str) {
        super("Required key: " + str + "was not found in the web api response.");
    }
}
