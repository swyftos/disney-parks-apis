package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics;

import com.disney.wdpro.commons.x;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class GeniePlusV2ReviewDetailMultiProductStringHelper_Factory implements jm0.e<GeniePlusV2ReviewDetailMultiProductStringHelper> {
    private final j<x> timeProvider;

    private GeniePlusV2ReviewDetailMultiProductStringHelper_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static GeniePlusV2ReviewDetailMultiProductStringHelper_Factory create(j<x> jVar) {
        return new GeniePlusV2ReviewDetailMultiProductStringHelper_Factory(jVar);
    }

    public static GeniePlusV2ReviewDetailMultiProductStringHelper newInstance(x xVar) {
        return new GeniePlusV2ReviewDetailMultiProductStringHelper(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2ReviewDetailMultiProductStringHelper m854get() {
        return newInstance((x) this.timeProvider.get());
    }
}
