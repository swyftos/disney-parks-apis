package com.disney.wdpro.sag.di;

import android.content.Context;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoDatabase;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoModule_ProvideDatabase$scan_and_go_lib_releaseFactory implements jm0.e<ScanAndGoDatabase> {
    private final j<Context> contextProvider;
    private final ScanAndGoModule module;

    private ScanAndGoModule_ProvideDatabase$scan_and_go_lib_releaseFactory(ScanAndGoModule scanAndGoModule, j<Context> jVar) {
        this.module = scanAndGoModule;
        this.contextProvider = jVar;
    }

    public static ScanAndGoModule_ProvideDatabase$scan_and_go_lib_releaseFactory create(ScanAndGoModule scanAndGoModule, j<Context> jVar) {
        return new ScanAndGoModule_ProvideDatabase$scan_and_go_lib_releaseFactory(scanAndGoModule, jVar);
    }

    public static ScanAndGoDatabase provideDatabase$scan_and_go_lib_release(ScanAndGoModule scanAndGoModule, Context context) {
        return (ScanAndGoDatabase) i.e(scanAndGoModule.provideDatabase$scan_and_go_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoDatabase m133get() {
        return provideDatabase$scan_and_go_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
