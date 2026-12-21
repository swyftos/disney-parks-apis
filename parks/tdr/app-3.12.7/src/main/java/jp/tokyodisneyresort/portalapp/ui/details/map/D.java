package jp.tokyodisneyresort.portalapp.ui.details.map;

import android.content.Context;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.E0;

/* JADX INFO: compiled from: DetailMapClusterManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/D;", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "map", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "initialClusterItems", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;Ljava/util/List;)V", "Lza/G;", "b", "()V", "Ljp/tokyodisneyresort/portalapp/ui/details/map/E;", "m", "Ljp/tokyodisneyresort/portalapp/ui/details/map/E;", "clusterRender", "value", "n", "Ljava/util/List;", "getClusterItems", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "clusterItems", "o", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final E clusterRender;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(Context context, com.google.android.gms.maps.c map, List<TdrClusterItem> initialClusterItems) {
        super(context, map);
        C4448t.f(context, "context");
        C4448t.f(map, "map");
        C4448t.f(initialClusterItems, "initialClusterItems");
        E e10 = new E(context, map, this);
        this.clusterRender = e10;
        this.clusterItems = initialClusterItems;
        m(new jp.tokyodisneyresort.portalapp.ui.common.map.o());
        q(e10);
        l().c(false);
    }

    @Override // p242s6.c, com.google.android.gms.maps.c.InterfaceC0290c
    public void b() {
        super.b();
        s().invoke();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.map.I
    public void u(List<TdrClusterItem> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.clusterItems, value)) {
            return;
        }
        this.clusterItems = value;
        E0.u(this, value);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.map.I
    public void x(TdrClusterItem tdrClusterItem) {
        if (C4448t.a(this.selectedItem, tdrClusterItem)) {
            return;
        }
        this.selectedItem = tdrClusterItem;
        this.clusterRender.g0(tdrClusterItem);
    }
}
