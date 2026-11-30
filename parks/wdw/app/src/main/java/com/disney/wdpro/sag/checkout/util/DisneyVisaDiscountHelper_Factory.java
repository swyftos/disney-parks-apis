package com.disney.wdpro.sag.checkout.util;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class DisneyVisaDiscountHelper_Factory implements e<DisneyVisaDiscountHelper> {
    private final j<ScanAndGoCopyProvider> copyProvider;

    private DisneyVisaDiscountHelper_Factory(j<ScanAndGoCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static DisneyVisaDiscountHelper_Factory create(j<ScanAndGoCopyProvider> jVar) {
        return new DisneyVisaDiscountHelper_Factory(jVar);
    }

    public static DisneyVisaDiscountHelper newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new DisneyVisaDiscountHelper(scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyVisaDiscountHelper m44get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
