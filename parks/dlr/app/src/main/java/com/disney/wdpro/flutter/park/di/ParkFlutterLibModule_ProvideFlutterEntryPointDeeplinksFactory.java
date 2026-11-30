package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory implements e<a0> {
    private final ParkFlutterLibModule module;
    private final j<ParkFlutterLibDeeplinkProvider> providerProvider;

    private ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory(ParkFlutterLibModule parkFlutterLibModule, j<ParkFlutterLibDeeplinkProvider> jVar) {
        this.module = parkFlutterLibModule;
        this.providerProvider = jVar;
    }

    public static ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory create(ParkFlutterLibModule parkFlutterLibModule, j<ParkFlutterLibDeeplinkProvider> jVar) {
        return new ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory(parkFlutterLibModule, jVar);
    }

    public static a0 provideFlutterEntryPointDeeplinks(ParkFlutterLibModule parkFlutterLibModule, ParkFlutterLibDeeplinkProvider parkFlutterLibDeeplinkProvider) {
        return (a0) i.e(parkFlutterLibModule.provideFlutterEntryPointDeeplinks(parkFlutterLibDeeplinkProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m158get() {
        return provideFlutterEntryPointDeeplinks(this.module, (ParkFlutterLibDeeplinkProvider) this.providerProvider.get());
    }
}
