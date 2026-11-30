package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.commons.deeplink.x;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory implements e<x> {
    private final ParkFlutterLibModule module;
    private final j<ParkFlutterLibDeeplinkProvider> providerProvider;

    private ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory(ParkFlutterLibModule parkFlutterLibModule, j<ParkFlutterLibDeeplinkProvider> jVar) {
        this.module = parkFlutterLibModule;
        this.providerProvider = jVar;
    }

    public static ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory create(ParkFlutterLibModule parkFlutterLibModule, j<ParkFlutterLibDeeplinkProvider> jVar) {
        return new ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory(parkFlutterLibModule, jVar);
    }

    public static x provideFlutterEntryPointDeeplinks(ParkFlutterLibModule parkFlutterLibModule, ParkFlutterLibDeeplinkProvider parkFlutterLibDeeplinkProvider) {
        return (x) i.e(parkFlutterLibModule.provideFlutterEntryPointDeeplinks(parkFlutterLibDeeplinkProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public x m265get() {
        return provideFlutterEntryPointDeeplinks(this.module, (ParkFlutterLibDeeplinkProvider) this.providerProvider.get());
    }
}
