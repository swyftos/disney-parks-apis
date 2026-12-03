package jp.tokyodisneyresort.portalapp.ui.common.map;

import O7.N;
import U7.D0;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.details.map.I;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TdrMapView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0012\u0004\u0012\u00020\u00050\u0006:\u0001\u001eB#\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH$¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u0011H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b#\u0010\u0013R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\"\u0010.\u001a\u00020'8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00106\u001a\u00020/2\u0006\u00100\u001a\u00020/8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R.\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010K\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00198\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\"\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00050L8&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001e\u0010V\u001a\u0004\u0018\u00010\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001e\u0010\\\u001a\u0004\u0018\u00010W8$@$X¤\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006^"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/t;", "Lcom/google/android/gms/maps/d;", "Lcom/google/android/gms/maps/f;", "Lcom/google/android/gms/maps/c$f;", "Lw6/c$f;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "Lw6/c$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/google/android/gms/maps/c;", "googleMap", "Lza/G;", "d", "(Lcom/google/android/gms/maps/c;)V", "Lcom/google/android/gms/maps/model/LatLng;", "point", "b", "(Lcom/google/android/gms/maps/model/LatLng;)V", "item", "", "w", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)Z", "Lw6/a;", "cluster", "a", "(Lw6/a;)Z", "setUpClusterer", "t", "()V", "z", "Ljp/tokyodisneyresort/portalapp/ui/common/map/G;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/G;", "tileProvider", "Lcom/google/android/gms/maps/model/o;", "c", "Lcom/google/android/gms/maps/model/o;", "getTileOverlay", "()Lcom/google/android/gms/maps/model/o;", "setTileOverlay", "(Lcom/google/android/gms/maps/model/o;)V", "tileOverlay", "LO7/N;", "value", "LO7/N;", "getParkDisplayed", "()LO7/N;", "setParkDisplayed", "(LO7/N;)V", "parkDisplayed", "Lkotlin/Function1;", "e", "LKa/l;", "getOnClusterItemFocusListener", "()LKa/l;", "setOnClusterItemFocusListener", "(LKa/l;)V", "onClusterItemFocusListener", "Lkotlin/Function0;", "f", "LKa/a;", "getOnClusterItemFocusClearListener", "()LKa/a;", "setOnClusterItemFocusClearListener", "(LKa/a;)V", "onClusterItemFocusClearListener", "g", "Z", "s", "()Z", "isRotating", "", "getClusterItems", "()Ljava/util/List;", "setClusterItems", "(Ljava/util/List;)V", "clusterItems", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "setSelectedItem", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "getClusterManager", "()Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "setClusterManager", "(Ljp/tokyodisneyresort/portalapp/ui/details/map/I;)V", "clusterManager", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class t extends com.google.android.gms.maps.d implements com.google.android.gms.maps.f, com.google.android.gms.maps.c.f, w6.c.f<TdrClusterItem>, w6.c.c<TdrClusterItem> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final G tileProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    protected com.google.android.gms.maps.model.o tileOverlay;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private N parkDisplayed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Ka.l<? super TdrClusterItem, p079za.G> onClusterItemFocusListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClusterItemFocusClearListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isRotating;

    /* JADX INFO: compiled from: MapExt.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/map/t$b", "Lcom/google/android/gms/maps/c$a;", "Lza/G;", "a", "()V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements com.google.android.gms.maps.c.a {
        final /* synthetic */ com.google.android.gms.maps.c a;
        final /* synthetic */ t b;

        public b(com.google.android.gms.maps.c cVar, t tVar) {
            this.a = cVar;
            this.b = tVar;
        }

        public void a() {
            com.google.android.gms.maps.j jVarG = this.a.g();
            jVarG.e(true);
            jVarG.g(true);
            this.b.isRotating = false;
        }

        public void b() {
            com.google.android.gms.maps.j jVarG = this.a.g();
            jVarG.e(true);
            jVarG.g(true);
            this.b.isRotating = false;
        }
    }

    /* JADX INFO: compiled from: MapExt.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/map/t$c", "Lcom/google/android/gms/maps/c$a;", "Lza/G;", "a", "()V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements com.google.android.gms.maps.c.a {
        final /* synthetic */ com.google.android.gms.maps.c a;
        final /* synthetic */ t b;

        public c(com.google.android.gms.maps.c cVar, t tVar) {
            this.a = cVar;
            this.b = tVar;
        }

        public void a() {
            com.google.android.gms.maps.j jVarG = this.a.g();
            jVarG.e(true);
            jVarG.g(true);
            this.b.isRotating = false;
        }

        public void b() {
            com.google.android.gms.maps.j jVarG = this.a.g();
            jVarG.e(true);
            jVarG.g(true);
            this.b.isRotating = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 4, null);
        C1346t.f(context, "context");
        C1346t.f(attrs, "attrs");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(t tVar, com.google.android.gms.maps.c it) throws IOException {
        C1346t.f(it, "it");
        it.m(0);
        tVar.z(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(w6.a aVar, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        it.c(com.google.android.gms.maps.b.c(aVar.getPosition(), it.e().b + 1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G x() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G y(TdrClusterItem it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public boolean a(final w6.a<TdrClusterItem> cluster) {
        C1346t.f(cluster, "cluster");
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.s
            public final void d(com.google.android.gms.maps.c cVar) {
                t.v(cluster, cVar);
            }
        });
        return true;
    }

    public void b(LatLng point) {
        C1346t.f(point, "point");
        this.onClusterItemFocusClearListener.invoke();
    }

    public void d(com.google.android.gms.maps.c googleMap) {
        C1346t.f(googleMap, "googleMap");
        googleMap.m(0);
        com.google.android.gms.maps.model.o oVarB = googleMap.b(new com.google.android.gms.maps.model.p().a0(this.tileProvider));
        if (oVarB != null) {
            setTileOverlay(oVarB);
        }
        googleMap.o(15.0f);
        googleMap.n(20.0f);
        googleMap.l(v7.a.a.a.a());
        googleMap.i(false);
        com.google.android.gms.maps.j jVarG = googleMap.g();
        jVarG.d(false);
        jVarG.f(false);
        jVarG.c(false);
        jVarG.a(false);
        googleMap.j(false);
        jVarG.b(false);
        googleMap.t(this);
        setUpClusterer(googleMap);
    }

    public abstract List<TdrClusterItem> getClusterItems();

    protected abstract I getClusterManager();

    public final Ka.a<p079za.G> getOnClusterItemFocusClearListener() {
        return this.onClusterItemFocusClearListener;
    }

    public final Ka.l<TdrClusterItem, p079za.G> getOnClusterItemFocusListener() {
        return this.onClusterItemFocusListener;
    }

    public final N getParkDisplayed() {
        return this.parkDisplayed;
    }

    public abstract TdrClusterItem getSelectedItem();

    protected final com.google.android.gms.maps.model.o getTileOverlay() {
        com.google.android.gms.maps.model.o oVar = this.tileOverlay;
        if (oVar != null) {
            return oVar;
        }
        C1346t.w("tileOverlay");
        return null;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    protected final boolean getIsRotating() {
        return this.isRotating;
    }

    public abstract void setClusterItems(List<TdrClusterItem> list);

    protected abstract void setClusterManager(I i);

    public final void setOnClusterItemFocusClearListener(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClusterItemFocusClearListener = aVar;
    }

    public final void setOnClusterItemFocusListener(Ka.l<? super TdrClusterItem, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClusterItemFocusListener = lVar;
    }

    protected final void setParkDisplayed(N n) {
        C1346t.f(n, "<set-?>");
        this.parkDisplayed = n;
    }

    public abstract void setSelectedItem(TdrClusterItem tdrClusterItem);

    protected final void setTileOverlay(com.google.android.gms.maps.model.o oVar) {
        C1346t.f(oVar, "<set-?>");
        this.tileOverlay = oVar;
    }

    protected abstract void setUpClusterer(com.google.android.gms.maps.c googleMap);

    protected void t() {
        if (this.isRotating) {
            return;
        }
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.r
            public final void d(com.google.android.gms.maps.c cVar) throws IOException {
                t.u(this.a, cVar);
            }
        });
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean c(TdrClusterItem item) {
        C1346t.f(item, "item");
        this.onClusterItemFocusListener.invoke(item);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void z(com.google.android.gms.maps.c googleMap) throws IOException {
        C1346t.f(googleMap, "googleMap");
        LatLng latLngA = googleMap.f().a(new Point(getWidth() / 2, getHeight() / 2));
        C1346t.e(latLngA, "fromScreenLocation(...)");
        LatLng latLngA2 = googleMap.f().a(new Point(0, 0));
        C1346t.e(latLngA2, "fromScreenLocation(...)");
        LatLng latLngA3 = googleMap.f().a(new Point(getWidth(), 0));
        C1346t.e(latLngA3, "fromScreenLocation(...)");
        LatLng latLngA4 = googleMap.f().a(new Point(0, getHeight()));
        C1346t.e(latLngA4, "fromScreenLocation(...)");
        LatLng latLngA5 = googleMap.f().a(new Point(getWidth(), getHeight()));
        C1346t.e(latLngA5, "fromScreenLocation(...)");
        N nK = D0.k(latLngA);
        List listN = C1321q.n(D0.k(latLngA2), D0.k(latLngA3), D0.k(latLngA4), D0.k(latLngA5));
        N n = this.parkDisplayed;
        N n2 = N.b;
        if (n != n2 && nK == n2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listN) {
                if (((N) obj) == N.c) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() <= 2) {
                this.isRotating = true;
                this.parkDisplayed = N.b;
                CameraPosition.a aVarA = new CameraPosition.a(googleMap.e()).a(155.0f);
                C1346t.e(aVarA, "bearing(...)");
                com.google.android.gms.maps.a aVarA2 = com.google.android.gms.maps.b.a(aVarA.b());
                C1346t.e(aVarA2, "newCameraPosition(...)");
                com.google.android.gms.maps.j jVarG = googleMap.g();
                jVarG.e(false);
                jVarG.g(false);
                googleMap.d(aVarA2, new b(googleMap, this));
                return;
            }
        }
        N n3 = this.parkDisplayed;
        N n4 = N.c;
        if (n3 == n4 || nK != n4) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listN) {
            if (((N) obj2) == N.b) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() <= 2) {
            this.isRotating = true;
            this.parkDisplayed = N.c;
            CameraPosition.a aVarA3 = new CameraPosition.a(googleMap.e()).a(255.0f);
            C1346t.e(aVarA3, "bearing(...)");
            com.google.android.gms.maps.a aVarA4 = com.google.android.gms.maps.b.a(aVarA3.b());
            C1346t.e(aVarA4, "newCameraPosition(...)");
            com.google.android.gms.maps.j jVarG2 = googleMap.g();
            jVarG2.e(false);
            jVarG2.g(false);
            googleMap.d(aVarA4, new c(googleMap, this));
        }
    }

    public /* synthetic */ t(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, AttributeSet attrs, int i) {
        super(context, attrs, i);
        C1346t.f(context, "context");
        C1346t.f(attrs, "attrs");
        this.tileProvider = new G(context);
        this.parkDisplayed = N.b;
        this.onClusterItemFocusListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.y((TdrClusterItem) obj);
            }
        };
        this.onClusterItemFocusClearListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.common.map.q
            @Override // Ka.a
            public final Object invoke() {
                return t.x();
            }
        };
    }
}
