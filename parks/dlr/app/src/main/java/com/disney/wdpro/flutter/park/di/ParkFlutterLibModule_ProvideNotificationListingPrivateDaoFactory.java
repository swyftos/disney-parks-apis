package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.flutter.park.models.NotificationListingDTO;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ParkFlutterLibModule_ProvideNotificationListingPrivateDaoFactory implements e<i<NotificationListingDTO>> {
    private final j<d> cbAuthStorageProvider;
    private final j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final j<m> dbManagerProvider;
    private final ParkFlutterLibModule module;
    private final j<w> publicDBProvider;

    private ParkFlutterLibModule_ProvideNotificationListingPrivateDaoFactory(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        this.module = parkFlutterLibModule;
        this.publicDBProvider = jVar;
        this.dbManagerProvider = jVar2;
        this.dashSecureConfigProvider = jVar3;
        this.cbAuthStorageProvider = jVar4;
    }

    public static ParkFlutterLibModule_ProvideNotificationListingPrivateDaoFactory create(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar, j<m> jVar2, j<com.disney.wdpro.dash.dash_secure.e> jVar3, j<d> jVar4) {
        return new ParkFlutterLibModule_ProvideNotificationListingPrivateDaoFactory(parkFlutterLibModule, jVar, jVar2, jVar3, jVar4);
    }

    public static i<NotificationListingDTO> provideNotificationListingPrivateDao(ParkFlutterLibModule parkFlutterLibModule, w wVar, m mVar, com.disney.wdpro.dash.dash_secure.e eVar, d dVar) {
        return (i) tk0.i.e(parkFlutterLibModule.provideNotificationListingPrivateDao(wVar, mVar, eVar, dVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public i<NotificationListingDTO> m162get() {
        return provideNotificationListingPrivateDao(this.module, (w) this.publicDBProvider.get(), (m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (d) this.cbAuthStorageProvider.get());
    }
}
