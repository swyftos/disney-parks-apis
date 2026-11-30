package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionCommerceConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class oc implements jm0.e<OrionCommerceConfiguration> {
    private final nc module;

    private oc(nc ncVar) {
        this.module = ncVar;
    }

    public static oc a(nc ncVar) {
        return new oc(ncVar);
    }

    public static OrionCommerceConfiguration c(nc ncVar) {
        return (OrionCommerceConfiguration) jm0.i.e(ncVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionCommerceConfiguration get() {
        return c(this.module);
    }
}
