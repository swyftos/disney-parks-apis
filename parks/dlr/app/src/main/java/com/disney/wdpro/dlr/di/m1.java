package com.disney.wdpro.dlr.di;

import com.disney.wdpro.park.model.ContactUsValidator;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class m1 implements tk0.e<ContactUsValidator> {
    private final a1 module;

    private m1(a1 a1Var) {
        this.module = a1Var;
    }

    public static m1 a(a1 a1Var) {
        return new m1(a1Var);
    }

    public static ContactUsValidator c(a1 a1Var) {
        return (ContactUsValidator) tk0.i.e(a1Var.n());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContactUsValidator get() {
        return c(this.module);
    }
}
