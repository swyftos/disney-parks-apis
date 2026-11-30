package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory implements e<c0> {
    private final ParkFlutterLibModule module;
    private final j<ParkFlutterLibDeeplinkProvider> providerProvider;

    private ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory(ParkFlutterLibModule parkFlutterLibModule, j<ParkFlutterLibDeeplinkProvider> jVar) {
        this.module = parkFlutterLibModule;
        this.providerProvider = jVar;
    }

    public static ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory create(ParkFlutterLibModule parkFlutterLibModule, j<ParkFlutterLibDeeplinkProvider> jVar) {
        return new ParkFlutterLibModule_ProvideFlutterEntryPointDeeplinksFactory(parkFlutterLibModule, jVar);
    }

    public static c0 provideFlutterEntryPointDeeplinks(ParkFlutterLibModule parkFlutterLibModule, ParkFlutterLibDeeplinkProvider parkFlutterLibDeeplinkProvider) {
        return (c0) i.e(parkFlutterLibModule.provideFlutterEntryPointDeeplinks(parkFlutterLibDeeplinkProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m158get() {
        return provideFlutterEntryPointDeeplinks(this.module, (ParkFlutterLibDeeplinkProvider) this.providerProvider.get());
    }
}
