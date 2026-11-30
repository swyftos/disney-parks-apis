package com.disney.wdpro.magicble.di;

import com.disney.wdpro.geofence.handler.GeofenceHandler;
import com.disney.wdpro.magicble.geofence.MbleGenericGeofenceHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleModule_ProvideMbleGenericGeofenceHandlerFactory implements e<GeofenceHandler> {
    private final j<MbleGenericGeofenceHandler> handlerProvider;
    private final MbleModule module;

    private MbleModule_ProvideMbleGenericGeofenceHandlerFactory(MbleModule mbleModule, j<MbleGenericGeofenceHandler> jVar) {
        this.module = mbleModule;
        this.handlerProvider = jVar;
    }

    public static MbleModule_ProvideMbleGenericGeofenceHandlerFactory create(MbleModule mbleModule, j<MbleGenericGeofenceHandler> jVar) {
        return new MbleModule_ProvideMbleGenericGeofenceHandlerFactory(mbleModule, jVar);
    }

    public static GeofenceHandler provideMbleGenericGeofenceHandler(MbleModule mbleModule, MbleGenericGeofenceHandler mbleGenericGeofenceHandler) {
        return (GeofenceHandler) i.e(mbleModule.provideMbleGenericGeofenceHandler(mbleGenericGeofenceHandler));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeofenceHandler m25get() {
        return provideMbleGenericGeofenceHandler(this.module, (MbleGenericGeofenceHandler) this.handlerProvider.get());
    }
}
