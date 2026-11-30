package com.disney.wdpro.flutter.park.channels;

import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DpepFdsMethodChannel_Factory implements e<DpepFdsMethodChannel> {
    private final j<DasEligibilityProvider> eligibilityProvider;

    private DpepFdsMethodChannel_Factory(j<DasEligibilityProvider> jVar) {
        this.eligibilityProvider = jVar;
    }

    public static DpepFdsMethodChannel_Factory create(j<DasEligibilityProvider> jVar) {
        return new DpepFdsMethodChannel_Factory(jVar);
    }

    public static DpepFdsMethodChannel newInstance(DasEligibilityProvider dasEligibilityProvider) {
        return new DpepFdsMethodChannel(dasEligibilityProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DpepFdsMethodChannel m262get() {
        return newInstance((DasEligibilityProvider) this.eligibilityProvider.get());
    }
}
