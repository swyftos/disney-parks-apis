package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionCommerceConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class d9 implements tk0.e<OrionCommerceConfiguration> {
    private final c9 module;

    private d9(c9 c9Var) {
        this.module = c9Var;
    }

    public static d9 a(c9 c9Var) {
        return new d9(c9Var);
    }

    public static OrionCommerceConfiguration c(c9 c9Var) {
        return (OrionCommerceConfiguration) tk0.i.e(c9Var.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OrionCommerceConfiguration get() {
        return c(this.module);
    }
}
