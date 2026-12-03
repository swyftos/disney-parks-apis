package jp.tokyodisneyresort.portalapp.ui.details.map;

import android.content.Context;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TdrMapClusterManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u000b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0010\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\"\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "Lw6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "googleMap", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;)V", "Lw6/c$f;", "onClusterItemClickListener", "Lw6/c$c;", "onClusterClickListener", "Lkotlin/Function0;", "Lza/G;", "onCameraIdleListener", "v", "(Lw6/c$f;Lw6/c$c;LKa/a;)V", "l", "LKa/a;", "s", "()LKa/a;", "w", "(LKa/a;)V", "", "getClusterItems", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "clusterItems", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class I extends w6.c<TdrClusterItem> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Ka.a<p079za.G> onCameraIdleListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Context context, com.google.android.gms.maps.c googleMap) {
        super(context, googleMap);
        C1346t.f(context, "context");
        C1346t.f(googleMap, "googleMap");
        this.onCameraIdleListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.H
            @Override // Ka.a
            public final Object invoke() {
                return I.t();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G t() {
        return p079za.G.a;
    }

    public final Ka.a<p079za.G> s() {
        return this.onCameraIdleListener;
    }

    public abstract void u(List<TdrClusterItem> list);

    public final void v(w6.c.f<TdrClusterItem> onClusterItemClickListener, w6.c.c<TdrClusterItem> onClusterClickListener, Ka.a<p079za.G> onCameraIdleListener) {
        C1346t.f(onClusterItemClickListener, "onClusterItemClickListener");
        C1346t.f(onClusterClickListener, "onClusterClickListener");
        C1346t.f(onCameraIdleListener, "onCameraIdleListener");
        p(onClusterItemClickListener);
        o(onClusterClickListener);
        this.onCameraIdleListener = onCameraIdleListener;
    }

    public final void w(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCameraIdleListener = aVar;
    }

    public abstract void x(TdrClusterItem tdrClusterItem);
}
