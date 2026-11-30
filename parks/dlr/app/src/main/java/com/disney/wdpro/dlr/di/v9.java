package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class v9 implements tk0.e<DigitalKeyConfiguration> {
    private final t9 module;

    private v9(t9 t9Var) {
        this.module = t9Var;
    }

    public static v9 a(t9 t9Var) {
        return new v9(t9Var);
    }

    public static DigitalKeyConfiguration c(t9 t9Var) {
        return (DigitalKeyConfiguration) tk0.i.e(t9Var.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DigitalKeyConfiguration get() {
        return c(this.module);
    }
}
