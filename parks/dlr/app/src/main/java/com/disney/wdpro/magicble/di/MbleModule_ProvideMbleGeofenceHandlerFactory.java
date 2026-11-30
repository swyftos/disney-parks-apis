package com.disney.wdpro.magicble.di;

import com.disney.wdpro.geofence.handler.GeofenceHandler;
import com.disney.wdpro.magicble.geofence.MbleGeofenceHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvideMbleGeofenceHandlerFactory implements e<GeofenceHandler> {
    private final j<MbleGeofenceHandler> handlerProvider;
    private final MbleModule module;

    private MbleModule_ProvideMbleGeofenceHandlerFactory(MbleModule mbleModule, j<MbleGeofenceHandler> jVar) {
        this.module = mbleModule;
        this.handlerProvider = jVar;
    }

    public static MbleModule_ProvideMbleGeofenceHandlerFactory create(MbleModule mbleModule, j<MbleGeofenceHandler> jVar) {
        return new MbleModule_ProvideMbleGeofenceHandlerFactory(mbleModule, jVar);
    }

    public static GeofenceHandler provideMbleGeofenceHandler(MbleModule mbleModule, MbleGeofenceHandler mbleGeofenceHandler) {
        return (GeofenceHandler) i.e(mbleModule.provideMbleGeofenceHandler(mbleGeofenceHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceHandler m26get() {
        return provideMbleGeofenceHandler(this.module, (MbleGeofenceHandler) this.handlerProvider.get());
    }
}
