package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.resort.self_encode.data.local.SelfEncodeConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class dd implements jm0.e<SelfEncodeConfiguration> {
    private final bd module;

    private dd(bd bdVar) {
        this.module = bdVar;
    }

    public static dd a(bd bdVar) {
        return new dd(bdVar);
    }

    public static SelfEncodeConfiguration c(bd bdVar) {
        return (SelfEncodeConfiguration) jm0.i.e(bdVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SelfEncodeConfiguration get() {
        return c(this.module);
    }
}
