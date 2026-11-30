package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public final class id implements jm0.e<ScanAndGoConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<ScanAndGoEnvironment> environmentProvider;
    private final hd module;

    private id(hd hdVar, jm0.j<Context> jVar, jm0.j<ScanAndGoEnvironment> jVar2) {
        this.module = hdVar;
        this.contextProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static id a(hd hdVar, jm0.j<Context> jVar, jm0.j<ScanAndGoEnvironment> jVar2) {
        return new id(hdVar, jVar, jVar2);
    }

    public static ScanAndGoConfiguration c(hd hdVar, Context context, ScanAndGoEnvironment scanAndGoEnvironment) {
        return (ScanAndGoConfiguration) jm0.i.e(hdVar.a(context, scanAndGoEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScanAndGoConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (ScanAndGoEnvironment) this.environmentProvider.get());
    }
}
