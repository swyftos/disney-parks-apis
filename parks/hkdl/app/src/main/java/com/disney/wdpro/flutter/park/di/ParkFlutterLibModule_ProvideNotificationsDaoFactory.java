package com.disney.wdpro.flutter.park.di;

import com.disney.wdpro.flutter.park.dao.CBNotificationsDAO;
import dl0.e;
import dl0.i;
import dl0.j;
import ln0.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
    public CBNotificationsDAO m270get() {
        return provideNotificationsDao(this.module, (w) this.finderDBProvider.get());
    }
}
