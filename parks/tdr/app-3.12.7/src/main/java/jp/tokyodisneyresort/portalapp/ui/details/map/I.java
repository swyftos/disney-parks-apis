package jp.tokyodisneyresort.portalapp.ui.details.map;

import android.content.Context;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TdrMapClusterManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u000b\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0010\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\"\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "Ls6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "googleMap", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;)V", "Ls6/c$f;", "onClusterItemClickListener", "Ls6/c$c;", "onClusterClickListener", "Lkotlin/Function0;", "Lza/G;", "onCameraIdleListener", "v", "(Ls6/c$f;Ls6/c$c;LKa/a;)V", "l", "LKa/a;", "s", "()LKa/a;", "w", "(LKa/a;)V", "", "getClusterItems", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "clusterItems", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class I extends p242s6.c<TdrClusterItem> {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onCameraIdleListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Context context, com.google.android.gms.maps.c googleMap) {
        super(context, googleMap);
        C4448t.f(context, "context");
        C4448t.f(googleMap, "googleMap");
        this.onCameraIdleListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.H
            @Override // Ka.a
            public final Object invoke() {
                return I.t();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G t() {
        return p337za.G.f62060a;
    }

    public final Ka.a<p337za.G> s() {
        return this.onCameraIdleListener;
    }

    public abstract void u(List<TdrClusterItem> list);

    public final void v(s6.c.f<TdrClusterItem> onClusterItemClickListener, p242s6.c.InterfaceC0489c<TdrClusterItem> onClusterClickListener, Ka.a<p337za.G> onCameraIdleListener) {
        C4448t.f(onClusterItemClickListener, "onClusterItemClickListener");
        C4448t.f(onClusterClickListener, "onClusterClickListener");
        C4448t.f(onCameraIdleListener, "onCameraIdleListener");
        p(onClusterItemClickListener);
        o(onClusterClickListener);
        this.onCameraIdleListener = onCameraIdleListener;
    }

    public final void w(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCameraIdleListener = aVar;
    }

    public abstract void x(TdrClusterItem tdrClusterItem);
}
