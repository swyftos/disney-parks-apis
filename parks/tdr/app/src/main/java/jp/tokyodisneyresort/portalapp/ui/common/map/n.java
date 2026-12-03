package jp.tokyodisneyresort.portalapp.ui.common.map;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TdrClusterRender.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8$X¤\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/n;", "Ly6/f;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "map", "Lw6/c;", "clusterManager", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;Lw6/c;)V", "clusterItem", "", "selected", "Lza/G;", "d0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Z)V", "c0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "Z", "u", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "v", "Lcom/google/android/gms/maps/c;", "a0", "()Lcom/google/android/gms/maps/c;", "w", "Lw6/c;", "getClusterManager", "()Lw6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "b0", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "markerIconCreator", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class n extends y6.f<TdrClusterItem> {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final com.google.android.gms.maps.c map;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final w6.c<TdrClusterItem> clusterManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, com.google.android.gms.maps.c map, w6.c<TdrClusterItem> clusterManager) {
        super(context, map, clusterManager);
        C1346t.f(context, "context");
        C1346t.f(map, "map");
        C1346t.f(clusterManager, "clusterManager");
        this.context = context;
        this.map = map;
        this.clusterManager = clusterManager;
    }

    private final void d0(TdrClusterItem clusterItem, boolean selected) {
        Object next;
        com.google.android.gms.maps.model.f fVarM;
        com.google.android.gms.maps.model.f fVarN = N(clusterItem);
        if (fVarN != null) {
            fVarN.f(com.google.android.gms.maps.model.b.a(getMarkerIconCreator().n(clusterItem, selected).getIcon()));
            return;
        }
        Set setF = this.clusterManager.h().f(this.map.e().b);
        C1346t.e(setF, "getClusters(...)");
        Iterator it = setF.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((w6.a) next).a().contains(clusterItem));
        w6.a<TdrClusterItem> aVar = (w6.a) next;
        if (aVar == null || (fVarM = M(aVar)) == null) {
            return;
        }
        fVarM.f(com.google.android.gms.maps.model.b.a(getMarkerIconCreator().m(aVar, clusterItem.getParkType(), selected).getIcon()));
    }

    public final void Z(TdrClusterItem clusterItem) {
        C1346t.f(clusterItem, "clusterItem");
        d0(clusterItem, false);
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final com.google.android.gms.maps.c getMap() {
        return this.map;
    }

    /* JADX INFO: renamed from: b0 */
    protected abstract F getMarkerIconCreator();

    public final void c0(TdrClusterItem clusterItem) {
        C1346t.f(clusterItem, "clusterItem");
        d0(clusterItem, true);
    }
}
