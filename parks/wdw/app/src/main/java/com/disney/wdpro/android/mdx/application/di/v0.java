package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.key.domain.DigitalKeyConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class v0 implements jm0.e<DigitalKeyConfiguration> {
    private final m0 module;

    private v0(m0 m0Var) {
        this.module = m0Var;
    }

    public static v0 a(m0 m0Var) {
        return new v0(m0Var);
    }

    public static DigitalKeyConfiguration c(m0 m0Var) {
        return (DigitalKeyConfiguration) jm0.i.e(m0Var.m());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DigitalKeyConfiguration get() {
        return c(this.module);
    }
}
