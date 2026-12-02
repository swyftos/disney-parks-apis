package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetailMapScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/S0;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "LT7/f;", "facilityLogic", "Ln8/e;", "reservationLogic", "La8/c;", "clusterItemCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "locationStoreWrapper", "Lx8/y;", "a", "(LT7/f;Ln8/e;La8/c;Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)Lx8/y;", "Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/DetailMapScreenStore;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class S0 {
    public final x8.y a(T7.f facilityLogic, n8.e reservationLogic, a8.c clusterItemCreator, LocationStoreWrapper locationStoreWrapper) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(reservationLogic, "reservationLogic");
        kotlin.jvm.internal.t.f(clusterItemCreator, "clusterItemCreator");
        kotlin.jvm.internal.t.f(locationStoreWrapper, "locationStoreWrapper");
        return new x8.y(facilityLogic, reservationLogic, clusterItemCreator, locationStoreWrapper);
    }

    public final DetailMapScreenStore b(DetailMapActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(DetailMapScreenStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new DetailMapScreenStore(dispatcher);
    }
}
