package jp.tokyodisneyresort.portalapp.ui.details.map;

import L7.N;
import android.content.Context;
import android.util.AttributeSet;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.utils.C4390t;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.E0;
import p311xa.F0;
import p311xa.R0;

/* JADX INFO: compiled from: DetailMapView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR6\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u001f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00103\u001a\u0002002\u0006\u0010\u0011\u001a\u0002008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010:\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\"\u0010<\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00102\u001a\u0004\b<\u00104\"\u0004\b=\u00106¨\u0006>"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/DetailMapView;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "C", "()V", "Lcom/google/android/gms/maps/c;", "googleMap", "setUpClusterer", "(Lcom/google/android/gms/maps/c;)V", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "value", "i", "Ljava/util/List;", "getClusterItems", "()Ljava/util/List;", "setClusterItems", "(Ljava/util/List;)V", "clusterItems", "j", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "setSelectedItem", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "k", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "getClusterManager", "()Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "setClusterManager", "(Ljp/tokyodisneyresort/portalapp/ui/details/map/I;)V", "clusterManager", "Lcom/google/android/gms/maps/model/LatLng;", "l", "Lcom/google/android/gms/maps/model/LatLng;", "getMyLocation", "()Lcom/google/android/gms/maps/model/LatLng;", "setMyLocation", "(Lcom/google/android/gms/maps/model/LatLng;)V", "myLocation", "", "m", "Z", "isInPark", "()Z", "setInPark", "(Z)V", "n", "getShouldShowCards", "setShouldShowCards", "shouldShowCards", "o", "isInitialSelectedFacility", "setInitialSelectedFacility", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DetailMapView extends jp.tokyodisneyresort.portalapp.ui.common.map.t {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private I clusterManager;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private LatLng myLocation;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean isInPark;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowCards;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean isInitialSelectedFacility;

    /* JADX INFO: compiled from: DetailMapView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43702a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43702a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailMapView(Context context, AttributeSet attrs) {
        super(context, attrs, 0, 4, null);
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        this.clusterItems = C4423q.k();
        this.myLocation = new LatLng(0.0d, 0.0d);
        this.isInitialSelectedFacility = true;
        e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    public static final void D(DetailMapView detailMapView, com.google.android.gms.maps.c map) {
        N parkType;
        LatLng latLngY;
        LatLng latLng;
        C4448t.f(map, "map");
        map.m(0);
        if (detailMapView.shouldShowCards) {
            int i10 = R$dimen.google_logo_padding_bottom;
            Context context = detailMapView.getContext();
            C4448t.e(context, "getContext(...)");
            map.w(0, 0, 0, R0.c(i10, context) + p311xa.N.n(detailMapView));
        }
        if (detailMapView.shouldShowCards) {
            TdrClusterItem selectedItem = detailMapView.getSelectedItem();
            if (selectedItem != null) {
                parkType = selectedItem.getParkType();
            } else {
                parkType = null;
            }
        } else {
            TdrClusterItem tdrClusterItem = (TdrClusterItem) C4423q.n0(detailMapView.getClusterItems());
            if (tdrClusterItem != null) {
                parkType = tdrClusterItem.getParkType();
            } else {
                parkType = null;
            }
        }
        if (parkType == null) {
            parkType = N.TDL;
        }
        int i11 = a.f43702a[parkType.ordinal()];
        float f10 = 155.0f;
        if (i11 == 1) {
            detailMapView.setParkDisplayed(N.TDL);
        } else if (i11 != 2) {
            detailMapView.setParkDisplayed(N.TDR);
        } else {
            detailMapView.setParkDisplayed(N.TDS);
            f10 = 255.0f;
        }
        List<TdrClusterItem> clusterItems = detailMapView.getClusterItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : clusterItems) {
            if (F0.c(((TdrClusterItem) obj).getMapItem())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((TdrClusterItem) it.next()).getLatLng());
        }
        List listE1 = C4423q.e1(arrayList2);
        if (detailMapView.isInPark) {
            if (detailMapView.shouldShowCards) {
                listE1.clear();
                TdrClusterItem selectedItem2 = detailMapView.getSelectedItem();
                if (selectedItem2 != null) {
                    TdrClusterItem tdrClusterItem2 = F0.c(selectedItem2.getMapItem()) ? selectedItem2 : null;
                    if (tdrClusterItem2 != null && (latLng = tdrClusterItem2.getLatLng()) != null) {
                        listE1.add(latLng);
                    }
                }
            }
            listE1.add(detailMapView.myLocation);
        }
        float fM = 18.0f;
        if (listE1.isEmpty()) {
            latLngY = p230r7.a.f51045a.a();
        } else if (listE1.size() == 1) {
            latLngY = (LatLng) listE1.get(0);
        } else {
            LatLngBounds latLngBoundsF = E0.f(listE1);
            fM = E0.m(map, latLngBoundsF, f10);
            latLngY = latLngBoundsF.Y();
        }
        CameraPosition.a aVarA = new CameraPosition.a().c(latLngY).e(fM).a(f10);
        C4448t.e(aVarA, "bearing(...)");
        com.google.android.gms.maps.a aVarA2 = com.google.android.gms.maps.b.a(aVarA.b());
        C4448t.e(aVarA2, "newCameraPosition(...)");
        map.h(aVarA2);
        if (detailMapView.shouldShowCards) {
            Context context2 = detailMapView.getContext();
            C4448t.e(context2, "getContext(...)");
            E0.t(map, 0.0f, -C4390t.c(context2, 100), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G E(DetailMapView detailMapView) {
        detailMapView.t();
        return p337za.G.f62060a;
    }

    public final void C() {
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.F
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                DetailMapView.D(this.f43705a, cVar);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public List<TdrClusterItem> getClusterItems() {
        return this.clusterItems;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected I getClusterManager() {
        return this.clusterManager;
    }

    public final LatLng getMyLocation() {
        return this.myLocation;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public TdrClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    public final boolean getShouldShowCards() {
        return this.shouldShowCards;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void setClusterItems(List<TdrClusterItem> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.clusterItems, value)) {
            return;
        }
        this.clusterItems = value;
        I clusterManager = getClusterManager();
        if (clusterManager != null) {
            clusterManager.u(value);
        }
        C();
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected void setClusterManager(I i10) {
        this.clusterManager = i10;
    }

    public final void setInPark(boolean z10) {
        if (this.isInPark == z10) {
            return;
        }
        this.isInPark = z10;
        C();
    }

    public final void setInitialSelectedFacility(boolean z10) {
        this.isInitialSelectedFacility = z10;
    }

    public final void setMyLocation(LatLng latLng) {
        C4448t.f(latLng, "<set-?>");
        this.myLocation = latLng;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void setSelectedItem(TdrClusterItem tdrClusterItem) {
        M7.c mapItem;
        if (C4448t.a(this.selectedItem, tdrClusterItem)) {
            return;
        }
        this.selectedItem = tdrClusterItem;
        if (this.isInitialSelectedFacility) {
            this.isInitialSelectedFacility = false;
        } else if (tdrClusterItem != null && (mapItem = tdrClusterItem.getMapItem()) != null && F0.c(mapItem)) {
            E0.d(this, tdrClusterItem.getLatLng(), true);
        }
        I clusterManager = getClusterManager();
        if (clusterManager != null) {
            clusterManager.x(tdrClusterItem);
        }
    }

    public final void setShouldShowCards(boolean z10) {
        this.shouldShowCards = z10;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected void setUpClusterer(com.google.android.gms.maps.c googleMap) {
        I d10;
        C4448t.f(googleMap, "googleMap");
        if (this.shouldShowCards) {
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            d10 = new jp.tokyodisneyresort.portalapp.ui.main.map.b(context, googleMap, getClusterItems());
        } else {
            Context context2 = getContext();
            C4448t.e(context2, "getContext(...)");
            d10 = new D(context2, googleMap, getClusterItems());
        }
        setClusterManager(d10);
        I clusterManager = getClusterManager();
        if (clusterManager != null) {
            clusterManager.v(this, this, new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.details.map.G
                @Override // Ka.a
                public final Object invoke() {
                    return DetailMapView.E(this.f43706a);
                }
            });
        }
        googleMap.q(getClusterManager());
        googleMap.u(getClusterManager());
    }
}
