package com.disney.wdpro.transportation.car_finder_ui.di;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.DecryptionHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CarFinderModule_ProvideDecryptionHandlerFactory implements e<DecryptionHandler> {
    private final j<AESDecryptionHandler> aesDecryptionHandlerProvider;
    private final CarFinderModule module;

    private CarFinderModule_ProvideDecryptionHandlerFactory(CarFinderModule carFinderModule, j<AESDecryptionHandler> jVar) {
        this.module = carFinderModule;
        this.aesDecryptionHandlerProvider = jVar;
    }

    public static CarFinderModule_ProvideDecryptionHandlerFactory create(CarFinderModule carFinderModule, j<AESDecryptionHandler> jVar) {
        return new CarFinderModule_ProvideDecryptionHandlerFactory(carFinderModule, jVar);
    }

    public static DecryptionHandler provideDecryptionHandler(CarFinderModule carFinderModule, AESDecryptionHandler aESDecryptionHandler) {
        return (DecryptionHandler) i.e(carFinderModule.provideDecryptionHandler(aESDecryptionHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DecryptionHandler m83get() {
        return provideDecryptionHandler(this.module, (AESDecryptionHandler) this.aesDecryptionHandlerProvider.get());
    }
}
