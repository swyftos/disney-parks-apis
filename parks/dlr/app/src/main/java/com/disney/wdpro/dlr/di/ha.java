package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ha implements tk0.e<ScanAndGoConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<ScanAndGoEnvironment> environmentProvider;
    private final ga module;

    private ha(ga gaVar, tk0.j<Context> jVar, tk0.j<ScanAndGoEnvironment> jVar2) {
        this.module = gaVar;
        this.contextProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static ha a(ga gaVar, tk0.j<Context> jVar, tk0.j<ScanAndGoEnvironment> jVar2) {
        return new ha(gaVar, jVar, jVar2);
    }

    public static ScanAndGoConfiguration c(ga gaVar, Context context, ScanAndGoEnvironment scanAndGoEnvironment) {
        return (ScanAndGoConfiguration) tk0.i.e(gaVar.a(context, scanAndGoEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScanAndGoConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (ScanAndGoEnvironment) this.environmentProvider.get());
    }
}
