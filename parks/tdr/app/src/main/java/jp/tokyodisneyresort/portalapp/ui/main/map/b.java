package jp.tokyodisneyresort.portalapp.ui.main.map;

import U7.D0;
import android.content.Context;
import io.realm.F;
import io.realm.G;
import io.realm.M;
import io.realm.f0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.AvatarImageRealmObject;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.common.map.o;
import jp.tokyodisneyresort.portalapp.ui.details.map.I;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MainMapClusterManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010(\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/b;", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "map", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "initialClusterItems", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;Ljava/util/List;)V", "Lza/G;", "B", "()V", "finalize", "b", "m", "Lcom/google/android/gms/maps/c;", "getMap", "()Lcom/google/android/gms/maps/c;", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "n", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "A", "()Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "mainMapClusterRenderer", "value", "o", "Ljava/util/List;", "z", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "clusterItems", "p", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "Lio/realm/M;", "q", "Lio/realm/M;", "realm", "Lio/realm/f0;", "Ljp/tokyodisneyresort/portalapp/domain/realm/AvatarImageRealmObject;", "r", "Lio/realm/f0;", "avatarImageRealmResult", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends I {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final com.google.android.gms.maps.c map;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final c mainMapClusterRenderer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private M realm;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private f0<AvatarImageRealmObject> avatarImageRealmResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, com.google.android.gms.maps.c map, List<TdrClusterItem> initialClusterItems) {
        super(context, map);
        C1346t.f(context, "context");
        C1346t.f(map, "map");
        C1346t.f(initialClusterItems, "initialClusterItems");
        this.map = map;
        c cVar = new c(context, map, this);
        this.mainMapClusterRenderer = cVar;
        this.clusterItems = initialClusterItems;
        m(new o());
        q(cVar);
        l().b(false);
        M mC = z0.a.c();
        this.realm = mC;
        f0<AvatarImageRealmObject> f0VarW = mC.x1(AvatarImageRealmObject.class).w();
        f0VarW.g(new G() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.a
            public final void a(Object obj, F f) {
                b.y(this.a, (f0) obj, f);
            }
        });
        this.avatarImageRealmResult = f0VarW;
    }

    public static void y(b bVar, f0 f0Var, F f) {
        bVar.B();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final c getMainMapClusterRenderer() {
        return this.mainMapClusterRenderer;
    }

    public final void B() {
        this.mainMapClusterRenderer.i0();
        D0.u(this, z());
    }

    public void b() {
        super.b();
        s().invoke();
    }

    public final void finalize() {
        this.avatarImageRealmResult.k();
        this.realm.close();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.map.I
    public void u(List<TdrClusterItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.clusterItems, value)) {
            return;
        }
        this.clusterItems = value;
        B();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.details.map.I
    public void x(TdrClusterItem tdrClusterItem) {
        if (C1346t.a(this.selectedItem, tdrClusterItem)) {
            return;
        }
        this.selectedItem = tdrClusterItem;
        this.mainMapClusterRenderer.j0(tdrClusterItem);
    }

    public List<TdrClusterItem> z() {
        return this.clusterItems;
    }
}
