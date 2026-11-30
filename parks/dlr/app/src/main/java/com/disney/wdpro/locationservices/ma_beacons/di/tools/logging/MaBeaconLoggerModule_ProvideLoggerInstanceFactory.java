package com.disney.wdpro.locationservices.ma_beacons.di.tools.logging;

import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger;
import com.disney.wdpro.locationservices.ma_beacons.manager.tools.MaBeaconBaseLoggerImpl;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconLogProvider;
import java.util.Optional;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MaBeaconLoggerModule_ProvideLoggerInstanceFactory implements e<MaBeaconLogger> {
    private final j<MaBeaconBaseLoggerImpl> fallbackLoggerProvider;
    private final j<Optional<MaBeaconLogProvider.MaBeaconLoggerProvider>> maBeaconLoggerProvider;
    private final MaBeaconLoggerModule module;

    private MaBeaconLoggerModule_ProvideLoggerInstanceFactory(MaBeaconLoggerModule maBeaconLoggerModule, j<MaBeaconBaseLoggerImpl> jVar, j<Optional<MaBeaconLogProvider.MaBeaconLoggerProvider>> jVar2) {
        this.module = maBeaconLoggerModule;
        this.fallbackLoggerProvider = jVar;
        this.maBeaconLoggerProvider = jVar2;
    }

    public static MaBeaconLoggerModule_ProvideLoggerInstanceFactory create(MaBeaconLoggerModule maBeaconLoggerModule, j<MaBeaconBaseLoggerImpl> jVar, j<Optional<MaBeaconLogProvider.MaBeaconLoggerProvider>> jVar2) {
        return new MaBeaconLoggerModule_ProvideLoggerInstanceFactory(maBeaconLoggerModule, jVar, jVar2);
    }

    public static MaBeaconLogger provideLoggerInstance(MaBeaconLoggerModule maBeaconLoggerModule, MaBeaconBaseLoggerImpl maBeaconBaseLoggerImpl, Optional<MaBeaconLogProvider.MaBeaconLoggerProvider> optional) {
        return (MaBeaconLogger) i.e(maBeaconLoggerModule.provideLoggerInstance(maBeaconBaseLoggerImpl, optional));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconLogger m199get() {
        return provideLoggerInstance(this.module, (MaBeaconBaseLoggerImpl) this.fallbackLoggerProvider.get(), (Optional) this.maBeaconLoggerProvider.get());
    }
}
