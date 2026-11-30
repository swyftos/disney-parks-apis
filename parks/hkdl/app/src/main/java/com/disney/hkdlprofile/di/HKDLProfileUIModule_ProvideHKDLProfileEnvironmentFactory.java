package com.disney.hkdlprofile.di;

import android.content.Context;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvideHKDLProfileEnvironmentFactory implements e<HKDLProfileEnvironment> {
    private final j<Context> contextProvider;
    private final HKDLProfileUIModule module;

    private HKDLProfileUIModule_ProvideHKDLProfileEnvironmentFactory(HKDLProfileUIModule hKDLProfileUIModule, j<Context> jVar) {
        this.module = hKDLProfileUIModule;
        this.contextProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvideHKDLProfileEnvironmentFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<Context> jVar) {
        return new HKDLProfileUIModule_ProvideHKDLProfileEnvironmentFactory(hKDLProfileUIModule, jVar);
    }

    public static HKDLProfileEnvironment provideHKDLProfileEnvironment(HKDLProfileUIModule hKDLProfileUIModule, Context context) {
        return (HKDLProfileEnvironment) i.e(hKDLProfileUIModule.provideHKDLProfileEnvironment(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLProfileEnvironment m29get() {
        return provideHKDLProfileEnvironment(this.module, (Context) this.contextProvider.get());
    }
}
