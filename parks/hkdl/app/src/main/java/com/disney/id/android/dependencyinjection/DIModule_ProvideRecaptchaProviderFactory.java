package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.telemetry.Telemetry;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideRecaptchaProviderFactory implements e<RecaptchaProvider> {
    private final j<Context> appContextProvider;
    private final DIModule module;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private DIModule_ProvideRecaptchaProviderFactory(DIModule dIModule, j<Context> jVar, j<Stumper> jVar2, j<Telemetry> jVar3) {
        this.module = dIModule;
        this.appContextProvider = jVar;
        this.stumperProvider = jVar2;
        this.telemetryProvider = jVar3;
    }

    public static DIModule_ProvideRecaptchaProviderFactory create(DIModule dIModule, j<Context> jVar, j<Stumper> jVar2, j<Telemetry> jVar3) {
        return new DIModule_ProvideRecaptchaProviderFactory(dIModule, jVar, jVar2, jVar3);
    }

    public static RecaptchaProvider provideRecaptchaProvider(DIModule dIModule, Context context, Stumper stumper, Telemetry telemetry) {
        return (RecaptchaProvider) i.e(dIModule.provideRecaptchaProvider(context, stumper, telemetry));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecaptchaProvider m191get() {
        return provideRecaptchaProvider(this.module, (Context) this.appContextProvider.get(), (Stumper) this.stumperProvider.get(), (Telemetry) this.telemetryProvider.get());
    }
}
