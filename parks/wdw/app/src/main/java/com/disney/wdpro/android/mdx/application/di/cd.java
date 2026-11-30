package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.configuration.CountdownConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class cd implements jm0.e<CountdownConfiguration> {
    private final bd module;

    private cd(bd bdVar) {
        this.module = bdVar;
    }

    public static cd a(bd bdVar) {
        return new cd(bdVar);
    }

    public static CountdownConfiguration c(bd bdVar) {
        return (CountdownConfiguration) jm0.i.e(bdVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CountdownConfiguration get() {
        return c(this.module);
    }
}
