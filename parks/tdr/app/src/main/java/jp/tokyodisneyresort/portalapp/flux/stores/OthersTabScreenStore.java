package jp.tokyodisneyresort.portalapp.flux.stores;

import androidx.lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OthersTabScreenStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/flux/stores/OthersTabScreenStore;", "Lw8/g;", "Lw8/d;", "dispatcher", "<init>", "(Lw8/d;)V", "Landroidx/lifecycle/LiveData;", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "h", "Landroidx/lifecycle/LiveData;", "getAllServiceSpots", "()Landroidx/lifecycle/LiveData;", "allServiceSpots", "i", "getServiceSpots", "serviceSpots", "", "j", "isShowFooter", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OthersTabScreenStore extends p066w8.g {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LiveData<ServiceSpot> allServiceSpots;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LiveData<ServiceSpot> serviceSpots;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final LiveData<Boolean> isShowFooter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OthersTabScreenStore(p066w8.d dispatcher) {
        super(dispatcher);
        C1346t.f(dispatcher, "dispatcher");
        this.allServiceSpots = new androidx.lifecycle.t();
        this.serviceSpots = new androidx.lifecycle.t();
        this.isShowFooter = new androidx.lifecycle.t();
    }
}
