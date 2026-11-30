package com.disney.id.android.core.deviceregistration;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.Telemetry;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DeviceRegistrationHandler_Factory implements e<DeviceRegistrationHandler> {
    private final j<Session> sessionProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private DeviceRegistrationHandler_Factory(j<Session> jVar, j<Stumper> jVar2, j<Telemetry> jVar3) {
        this.sessionProvider = jVar;
        this.stumperProvider = jVar2;
        this.telemetryProvider = jVar3;
    }

    public static DeviceRegistrationHandler_Factory create(j<Session> jVar, j<Stumper> jVar2, j<Telemetry> jVar3) {
        return new DeviceRegistrationHandler_Factory(jVar, jVar2, jVar3);
    }

    public static DeviceRegistrationHandler newInstance(Session session, Stumper stumper, Telemetry telemetry) {
        return new DeviceRegistrationHandler(session, stumper, telemetry);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceRegistrationHandler m126get() {
        return newInstance((Session) this.sessionProvider.get(), (Stumper) this.stumperProvider.get(), (Telemetry) this.telemetryProvider.get());
    }
}
