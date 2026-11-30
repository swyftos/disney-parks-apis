package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.flutter.park.models.NotificationDTO;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory implements e<i<NotificationDTO>> {
    private final j<d> cbAuthStorageProvider;
    private final j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final j<m> dbManagerProvider;
    private final ParkFlutterLibModule module;
    private final j<w> publicDBProvider;

    private ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        this.module = parkFlutterLibModule;
        this.publicDBProvider = jVar;
        this.dbManagerProvider = jVar2;
        this.dashSecureConfigProvider = jVar3;
        this.cbAuthStorageProvider = jVar4;
    }

    public static ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory create(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        return new ParkFlutterLibModule_ProvidePrivateNotificationDaoFactory(parkFlutterLibModule, jVar, jVar2, jVar3, jVar4);
    }

    public static i<NotificationDTO> providePrivateNotificationDao(ParkFlutterLibModule parkFlutterLibModule, w wVar, m mVar, com.disney.wdpro.dash.dash_secure.e eVar, d dVar) {
        return (i) tk0.i.e(parkFlutterLibModule.providePrivateNotificationDao(wVar, mVar, eVar, dVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public i<NotificationDTO> m164get() {
        return providePrivateNotificationDao(this.module, (w) this.publicDBProvider.get(), (m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (d) this.cbAuthStorageProvider.get());
    }
}
