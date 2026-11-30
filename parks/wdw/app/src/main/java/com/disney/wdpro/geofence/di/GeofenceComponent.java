package com.disney.wdpro.geofence.di;

import com.disney.wdpro.geofence.broadcast.BootCompleteReceiver;
import com.disney.wdpro.geofence.service.GeofenceHandlerIntentService;
import com.disney.wdpro.geofence.service.GeofenceIntentService;

/* JADX INFO: loaded from: classes13.dex */
public interface GeofenceComponent {
    void inject(BootCompleteReceiver bootCompleteReceiver);

    void inject(GeofenceHandlerIntentService geofenceHandlerIntentService);

    void inject(GeofenceIntentService geofenceIntentService);
}
