package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import dl0.e;
import dl0.i;
import dl0.j;
import hp.h;
import kp.d;
import ln0.m;
import ln0.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory implements e<h<NotificationDTO>> {
    private final j<d> cbAuthStorageProvider;
    private final j<DashSecureConfig> dashSecureConfigProvider;
    private final j<m> dbManagerProvider;
    private final ParkFlutterLibModule module;
    private final j<w> publicDBProvider;

    private ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar, j<m> jVar2, j<DashSecureConfig> jVar3, j<d> jVar4) {
        this.module = parkFlutterLibModule;
        this.publicDBProvider = jVar;
        this.dbManagerProvider = jVar2;
        this.dashSecureConfigProvider = jVar3;
        this.cbAuthStorageProvider = jVar4;
    }

    public static ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory create(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar, j<m> jVar2, j<DashSecureConfig> jVar3, j<d> jVar4) {
        return new ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory(parkFlutterLibModule, jVar, jVar2, jVar3, jVar4);
    }

    public static h<NotificationDTO> providePrivateNotificationDao(ParkFlutterLibModule parkFlutterLibModule, w wVar, m mVar, DashSecureConfig dashSecureConfig, d dVar) {
        return (h) i.e(parkFlutterLibModule.providePrivateNotificationDao(wVar, mVar, dashSecureConfig, dVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public h<NotificationDTO> m271get() {
        return providePrivateNotificationDao(this.module, (w) this.publicDBProvider.get(), (m) this.dbManagerProvider.get(), (DashSecureConfig) this.dashSecureConfigProvider.get(), (d) this.cbAuthStorageProvider.get());
    }
}
