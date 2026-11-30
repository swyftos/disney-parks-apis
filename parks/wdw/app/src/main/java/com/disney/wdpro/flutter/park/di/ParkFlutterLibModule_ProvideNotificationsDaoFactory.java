package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ParkFlutterLibModule_ProvideNotificationsDaoFactory implements e<CBNotificationsDAO> {
    private final j<w> finderDBProvider;
    private final ParkFlutterLibModule module;

    private ParkFlutterLibModule_ProvideNotificationsDaoFactory(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar) {
        this.module = parkFlutterLibModule;
        this.finderDBProvider = jVar;
    }

    public static ParkFlutterLibModule_ProvideNotificationsDaoFactory create(ParkFlutterLibModule parkFlutterLibModule, j<w> jVar) {
        return new ParkFlutterLibModule_ProvideNotificationsDaoFactory(parkFlutterLibModule, jVar);
    }

    public static CBNotificationsDAO provideNotificationsDao(ParkFlutterLibModule parkFlutterLibModule, w wVar) {
        return (CBNotificationsDAO) i.e(parkFlutterLibModule.provideNotificationsDao(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CBNotificationsDAO m163get() {
        return provideNotificationsDao(this.module, (w) this.finderDBProvider.get());
    }
}
