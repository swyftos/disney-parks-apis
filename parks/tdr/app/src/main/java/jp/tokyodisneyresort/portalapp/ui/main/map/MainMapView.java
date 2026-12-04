package jp.tokyodisneyresort.portalapp.ui.main.map;

import O7.N;
import U7.C1908E0;
import U7.D0;
import U7.M;
import U7.P0;
import android.content.Context;
import android.util.AttributeSet;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.common.map.t;
import jp.tokyodisneyresort.portalapp.ui.details.map.I;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.q;

/* JADX INFO: compiled from: MainMapView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 z2\u00020\u0001:\u0001{B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\u0012J\u0017\u0010(\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010\u0012J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\fJ\u0017\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\fJ\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u0012J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\fJ\u0017\u0010/\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\fJ\u0017\u00100\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\u0012J\u0017\u00102\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\fJ\u0017\u00103\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\fJ\u0017\u00104\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u0012J+\u0010:\u001a\u000208*\u00020\b2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;R6\u0010C\u001a\b\u0012\u0004\u0012\u00020<0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00178\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010BR$\u0010K\u001a\u0004\u0018\u00010D8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR.\u0010R\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QRN\u0010\\\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0\u0017\u0012\u0004\u0012\u00020U0S2\u0018\u0010=\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0\u0017\u0012\u0004\u0012\u00020U0S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R6\u0010a\u001a\b\u0012\u0004\u0012\u00020]0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020]0\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010?\u001a\u0004\b_\u0010\u001a\"\u0004\b`\u0010BR6\u0010f\u001a\b\u0012\u0004\u0012\u00020b0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020b0\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010?\u001a\u0004\bd\u0010\u001a\"\u0004\be\u0010BR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010?R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010?R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010?R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010?R(\u0010w\u001a\b\u0012\u0004\u0012\u00020\n0p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0016\u0010y\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010x¨\u0006|"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/MainMapView;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/google/android/gms/maps/c;", "googleMap", "Lza/G;", "d", "(Lcom/google/android/gms/maps/c;)V", "Lcom/google/android/gms/maps/model/LatLng;", "myLocation", "d0", "(Lcom/google/android/gms/maps/model/LatLng;)V", "Q", "()V", "P", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "getRender", "()Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "", "Lcom/google/android/gms/maps/model/f;", "getRestRoomMarkers", "()Ljava/util/List;", "LO7/N;", "parkType", "V", "(LO7/N;)V", "Lcom/google/android/gms/maps/model/CameraPosition;", "cameraPosition", "setCameraPosition", "(Lcom/google/android/gms/maps/model/CameraPosition;)V", "Lg8/a;", "openState", "X", "(Lg8/a;)V", "onDetachedFromWindow", "setUpClusterer", "t", "f0", "N", "h0", "S", "e0", "M", "c0", "R", "g0", "O", "i0", "T", "topLeft", "center", "", "bearing", "U", "(Lcom/google/android/gms/maps/c;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;F)F", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "value", "i", "Ljava/util/List;", "getClusterItems", "setClusterItems", "(Ljava/util/List;)V", "clusterItems", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "j", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "getClusterManager", "()Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "setClusterManager", "(Ljp/tokyodisneyresort/portalapp/ui/details/map/I;)V", "clusterManager", "k", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "setSelectedItem", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "Lza/q;", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "", "l", "Lza/q;", "getRestroomDate", "()Lza/q;", "setRestroomDate", "(Lza/q;)V", "restroomDate", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "m", "getHotels", "setHotels", "hotels", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "n", "getStations", "setStations", "stations", "", "o", "restroomMarkers", "p", "hotelMarkers", "q", "stationMarkers", "r", "entranceLimitMarkers", "Lkotlin/Function0;", "s", "LKa/a;", "getOnMapInitializedListener", "()LKa/a;", "setOnMapInitializedListener", "(LKa/a;)V", "onMapInitializedListener", "F", "initialZoomLevel", "u", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class MainMapView extends t {
    private static final LatLng v = new LatLng(35.632376d, 139.88065d);
    private static final LatLng w = new LatLng(35.625778d, 139.884777d);
    private static final LatLng x = new LatLng(35.62452581961897d, 139.8832917585969d);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private I clusterManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private q<? extends List<? extends ServiceSpot>, Boolean> restroomDate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private List<? extends HotelSpot> hotels;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private List<? extends Station> stations;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List<com.google.android.gms.maps.model.f> restroomMarkers;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final List<com.google.android.gms.maps.model.f> hotelMarkers;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final List<com.google.android.gms.maps.model.f> stationMarkers;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List<com.google.android.gms.maps.model.f> entranceLimitMarkers;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Ka.a<G> onMapInitializedListener;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private float initialZoomLevel;

    /* JADX INFO: compiled from: MainMapView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: RemoteConfigWrapper.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<TResult> implements X4.e {
        public c() {
        }

        public final void a(X4.j<Boolean> it) {
            C1346t.f(it, "it");
            String strN = v8.b.a.n();
            v7.f fVar = v7.f.a;
            if (C1346t.a(fVar.s(), strN)) {
                return;
            }
            MainMapView mainMapView = MainMapView.this;
            mainMapView.e(mainMapView.new d());
            fVar.L0(strN);
        }
    }

    /* JADX INFO: compiled from: MainMapView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class d implements com.google.android.gms.maps.f {
        d() {
        }

        public final void d(com.google.android.gms.maps.c it) {
            C1346t.f(it, "it");
            it.m(0);
            MainMapView.this.getTileOverlay().a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainMapView(Context context, AttributeSet attrs) {
        super(context, attrs, 0, 4, null);
        C1346t.f(context, "context");
        C1346t.f(attrs, "attrs");
        this.clusterItems = C1321q.k();
        this.restroomDate = new q<>(C1321q.k(), Boolean.FALSE);
        this.hotels = C1321q.k();
        this.stations = C1321q.k();
        this.restroomMarkers = new ArrayList();
        this.hotelMarkers = new ArrayList();
        this.stationMarkers = new ArrayList();
        this.entranceLimitMarkers = new ArrayList();
        this.onMapInitializedListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.i
            @Override // Ka.a
            public final Object invoke() {
                return MainMapView.Z();
            }
        };
        this.initialZoomLevel = 18.0f;
        e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        mainMapView.e0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        mainMapView.f0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        mainMapView.g0(it);
    }

    private final void M(com.google.android.gms.maps.c googleMap) {
        if (googleMap.e().b >= 18.0f) {
            c0(googleMap);
        } else {
            R();
        }
    }

    private final void N(com.google.android.gms.maps.c googleMap) {
        if (!this.restroomDate.d().booleanValue() || googleMap.e().b < 18.0f) {
            S();
        } else {
            h0(googleMap);
        }
    }

    private final void O(com.google.android.gms.maps.c googleMap) {
        if (googleMap.e().b >= 18.0f) {
            i0(googleMap);
        } else {
            T();
        }
    }

    private final void R() {
        if (this.hotelMarkers.isEmpty()) {
            return;
        }
        Iterator<T> it = this.hotelMarkers.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.maps.model.f) it.next()).e();
        }
        this.hotelMarkers.clear();
    }

    private final void S() {
        if (this.restroomMarkers.isEmpty()) {
            return;
        }
        Iterator<T> it = this.restroomMarkers.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.maps.model.f) it.next()).e();
        }
        this.restroomMarkers.clear();
    }

    private final void T() {
        if (this.stationMarkers.isEmpty()) {
            return;
        }
        Iterator<T> it = this.stationMarkers.iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.maps.model.f) it.next()).e();
        }
        this.stationMarkers.clear();
    }

    private final float U(com.google.android.gms.maps.c cVar, LatLng latLng, LatLng latLng2, float f) {
        float f2 = 18.0f;
        D0.r(cVar, latLng2, f, 18.0f);
        while (!D0.p(cVar, latLng) && f2 > 15.0f) {
            D0.r(cVar, latLng2, f, f2);
            f2 -= 0.001f;
        }
        this.onMapInitializedListener.invoke();
        if (f2 >= 15.0f) {
            return f2;
        }
        return 15.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void W(N n, MainMapView mainMapView, com.google.android.gms.maps.c map) {
        LatLng latLng;
        C1346t.f(map, "map");
        map.m(0);
        int i = b.a[n.ordinal()];
        float f = 155.0f;
        if (i == 1 || i != 2) {
            latLng = v;
            mainMapView.setParkDisplayed(N.b);
        } else {
            latLng = w;
            mainMapView.setParkDisplayed(N.c);
            f = 255.0f;
        }
        D0.r(map, latLng, f, mainMapView.initialZoomLevel);
        int i2 = R.dimen.google_logo_padding_bottom;
        Context context = mainMapView.getContext();
        C1346t.e(context, "getContext(...)");
        map.w(0, 0, 0, P0.c(i2, context) + M.n(mainMapView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(MainMapView mainMapView, com.google.android.gms.maps.c it) throws IOException {
        C1346t.f(it, "it");
        it.m(0);
        mainMapView.z(it);
        mainMapView.N(it);
        mainMapView.M(it);
        mainMapView.O(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a0(CameraPosition cameraPosition, MainMapView mainMapView, com.google.android.gms.maps.c map) {
        C1346t.f(map, "map");
        map.m(0);
        LatLng target = cameraPosition.a;
        C1346t.e(target, "target");
        D0.r(map, target, cameraPosition.d, cameraPosition.b);
        int i = R.dimen.google_logo_padding_bottom;
        Context context = mainMapView.getContext();
        C1346t.e(context, "getContext(...)");
        map.w(0, 0, 0, P0.c(i, context) + M.n(mainMapView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(MainMapView mainMapView) {
        mainMapView.t();
        return G.a;
    }

    private final void c0(com.google.android.gms.maps.c googleMap) {
        if (this.hotelMarkers.isEmpty()) {
            List<? extends HotelSpot> list = this.hotels;
            ArrayList<HotelSpot> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((HotelSpot) obj).ne() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (HotelSpot hotelSpot : arrayList) {
                com.google.android.gms.maps.model.f fVarA = googleMap.a(new com.google.android.gms.maps.model.g().k0(C1908E0.f(hotelSpot)).g0(com.google.android.gms.maps.model.b.b(hotelSpot.ne())).n0(l.HOTEL.getZIndex()));
                if (fVarA != null) {
                    arrayList2.add(fVarA);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.hotelMarkers.add((com.google.android.gms.maps.model.f) it.next());
            }
        }
    }

    private final void e0(com.google.android.gms.maps.c googleMap) {
        R();
        if (googleMap.e().b >= 18.0f) {
            c0(googleMap);
        }
    }

    private final void f0(com.google.android.gms.maps.c googleMap) {
        S();
        if (!this.restroomDate.d().booleanValue() || googleMap.e().b < 18.0f) {
            return;
        }
        h0(googleMap);
    }

    private final void g0(com.google.android.gms.maps.c googleMap) {
        T();
        if (googleMap.e().b >= 18.0f) {
            i0(googleMap);
        }
    }

    private final void h0(com.google.android.gms.maps.c googleMap) {
        if (this.restroomMarkers.isEmpty()) {
            List<? extends ServiceSpot> listC = this.restroomDate.c();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                com.google.android.gms.maps.model.f fVarA = googleMap.a(new com.google.android.gms.maps.model.g().k0(C1908E0.f((ServiceSpot) it.next())).g0(com.google.android.gms.maps.model.b.b(R.drawable.mappin_toilet)).n0(l.RESTROOM.getZIndex()));
                if (fVarA != null) {
                    arrayList.add(fVarA);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.restroomMarkers.add((com.google.android.gms.maps.model.f) it2.next());
            }
        }
    }

    private final void i0(com.google.android.gms.maps.c googleMap) {
        if (this.stationMarkers.isEmpty()) {
            List<? extends Station> list = this.stations;
            ArrayList<Station> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Station) obj).ne() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Station station : arrayList) {
                com.google.android.gms.maps.model.f fVarA = googleMap.a(new com.google.android.gms.maps.model.g().k0(C1908E0.f(station)).g0(com.google.android.gms.maps.model.b.b(station.ne())).n0(l.STATION.getZIndex()));
                if (fVarA != null) {
                    arrayList2.add(fVarA);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.stationMarkers.add((com.google.android.gms.maps.model.f) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P() {
        v8.b bVar = v8.b.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        a8.e eVarG = bVar.g(context);
        v7.f fVar = v7.f.a;
        if (fVar.a() != eVarG) {
            fVar.s0(eVarG);
            getTileOverlay().a();
        }
    }

    public final void Q() {
        v8.b bVar = v8.b.a;
        com.google.firebase.remoteconfig.a.k().i().b(new c());
    }

    public final void V(final N parkType) {
        C1346t.f(parkType, "parkType");
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.k
            public final void d(com.google.android.gms.maps.c cVar) {
                MainMapView.W(parkType, this, cVar);
            }
        });
    }

    public final void X(g8.a openState) {
        C1346t.f(openState, "openState");
        TdrClusterItem tdrClusterItem = (TdrClusterItem) C1321q.n0(getClusterItems());
        if (C1346t.a(tdrClusterItem != null ? tdrClusterItem.getOpenState() : null, openState)) {
            return;
        }
        List<TdrClusterItem> clusterItems = getClusterItems();
        ArrayList arrayList = new ArrayList(C1321q.v(clusterItems, 10));
        Iterator<T> it = clusterItems.iterator();
        while (it.hasNext()) {
            g8.a aVar = openState;
            arrayList.add(TdrClusterItem.d((TdrClusterItem) it.next(), null, null, aVar, 3, null));
            openState = aVar;
        }
        setClusterItems(arrayList);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void d(com.google.android.gms.maps.c googleMap) {
        C1346t.f(googleMap, "googleMap");
        super.d(googleMap);
        this.initialZoomLevel = U(googleMap, x, w, 255.0f);
    }

    public final void d0(LatLng myLocation) {
        C1346t.f(myLocation, "myLocation");
        if (!getIsRotating() && v7.a.a.a.a().X(myLocation)) {
            D0.d(this, myLocation, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public List<TdrClusterItem> getClusterItems() {
        return this.clusterItems;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected I getClusterManager() {
        return this.clusterManager;
    }

    public final List<HotelSpot> getHotels() {
        return this.hotels;
    }

    public final Ka.a<G> getOnMapInitializedListener() {
        return this.onMapInitializedListener;
    }

    public final jp.tokyodisneyresort.portalapp.ui.main.map.c getRender() {
        I clusterManager = getClusterManager();
        C1346t.d(clusterManager, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.map.MainMapClusterManager");
        return ((jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager).getMainMapClusterRenderer();
    }

    public final List<com.google.android.gms.maps.model.f> getRestRoomMarkers() {
        return this.restroomMarkers;
    }

    public final q<List<ServiceSpot>, Boolean> getRestroomDate() {
        return this.restroomDate;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public TdrClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    public final List<Station> getStations() {
        return this.stations;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        I clusterManager = getClusterManager();
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = clusterManager instanceof jp.tokyodisneyresort.portalapp.ui.main.map.b ? (jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager : null;
        if (bVar != null) {
            bVar.finalize();
        }
    }

    public final void setCameraPosition(final CameraPosition cameraPosition) {
        C1346t.f(cameraPosition, "cameraPosition");
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.e
            public final void d(com.google.android.gms.maps.c cVar) {
                MainMapView.a0(cameraPosition, this, cVar);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void setClusterItems(List<TdrClusterItem> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.clusterItems, value)) {
            return;
        }
        this.clusterItems = value;
        I clusterManager = getClusterManager();
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = clusterManager instanceof jp.tokyodisneyresort.portalapp.ui.main.map.b ? (jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager : null;
        if (bVar != null) {
            bVar.u(this.clusterItems);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected void setClusterManager(I i) {
        this.clusterManager = i;
    }

    public final void setHotels(List<? extends HotelSpot> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.hotels, value)) {
            return;
        }
        this.hotels = value;
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.d
            public final void d(com.google.android.gms.maps.c cVar) {
                MainMapView.I(this.a, cVar);
            }
        });
    }

    public final void setOnMapInitializedListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onMapInitializedListener = aVar;
    }

    public final void setRestroomDate(q<? extends List<? extends ServiceSpot>, Boolean> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.restroomDate, value)) {
            return;
        }
        this.restroomDate = value;
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.h
            public final void d(com.google.android.gms.maps.c cVar) {
                MainMapView.J(this.a, cVar);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void setSelectedItem(TdrClusterItem tdrClusterItem) {
        if (C1346t.a(this.selectedItem, tdrClusterItem)) {
            return;
        }
        this.selectedItem = tdrClusterItem;
        if (tdrClusterItem != null && C1908E0.c(tdrClusterItem.getMapItem())) {
            D0.d(this, tdrClusterItem.getLatLng(), true);
        }
        I clusterManager = getClusterManager();
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = clusterManager instanceof jp.tokyodisneyresort.portalapp.ui.main.map.b ? (jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager : null;
        if (bVar != null) {
            bVar.x(tdrClusterItem);
        }
    }

    public final void setStations(List<? extends Station> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.stations, value)) {
            return;
        }
        this.stations = value;
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.f
            public final void d(com.google.android.gms.maps.c cVar) {
                MainMapView.K(this.a, cVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected void setUpClusterer(com.google.android.gms.maps.c googleMap) {
        C1346t.f(googleMap, "googleMap");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = new jp.tokyodisneyresort.portalapp.ui.main.map.b(context, googleMap, getClusterItems());
        bVar.p(this);
        bVar.o(this);
        bVar.w(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.g
            @Override // Ka.a
            public final Object invoke() {
                return MainMapView.b0(this.a);
            }
        });
        setClusterManager(bVar);
        googleMap.q(getClusterManager());
        googleMap.u(getClusterManager());
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected void t() {
        if (getIsRotating()) {
            return;
        }
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.j
            public final void d(com.google.android.gms.maps.c cVar) throws IOException {
                MainMapView.Y(this.a, cVar);
            }
        });
    }
}
