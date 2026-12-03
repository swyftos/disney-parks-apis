package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.facility.FacilityDetailActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: FacilityDetailScreenModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/di/modules/B1;", "", "<init>", "()V", "Lw8/d;", "dispatcher", "Landroidx/lifecycle/I;", "c", "(Lw8/d;)Landroidx/lifecycle/I;", "Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;", "activity", "Landroidx/lifecycle/K$b;", "viewModelFactory", "Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;", "b", "(Ljp/tokyodisneyresort/portalapp/ui/details/facility/FacilityDetailActivity;Landroidx/lifecycle/K$b;)Ljp/tokyodisneyresort/portalapp/flux/stores/FacilityDetailCommonScreenStore;", "LT7/f;", "facilityLogic", "LJ7/c;", "applicationLogic", "Lx8/W;", "a", "(LT7/f;LJ7/c;)Lx8/W;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B1 {
    public final x8.W a(T7.f facilityLogic, J7.c applicationLogic) {
        kotlin.jvm.internal.t.f(facilityLogic, "facilityLogic");
        kotlin.jvm.internal.t.f(applicationLogic, "applicationLogic");
        return new x8.W(facilityLogic, applicationLogic);
    }

    public final FacilityDetailCommonScreenStore b(FacilityDetailActivity activity, androidx.lifecycle.K.b viewModelFactory) {
        kotlin.jvm.internal.t.f(activity, "activity");
        kotlin.jvm.internal.t.f(viewModelFactory, "viewModelFactory");
        return new androidx.lifecycle.K(activity, viewModelFactory).a(FacilityDetailCommonScreenStore.class);
    }

    public final androidx.lifecycle.I c(w8.d dispatcher) {
        kotlin.jvm.internal.t.f(dispatcher, "dispatcher");
        return new FacilityDetailCommonScreenStore(dispatcher);
    }
}
