package jp.tokyodisneyresort.portalapp.ui.main.map;

import L7.N;
import android.content.Context;
import android.util.AttributeSet;
import com.google.android.gms.maps.model.C3097b;
import com.google.android.gms.maps.model.C3101f;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.common.map.t;
import jp.tokyodisneyresort.portalapp.ui.details.map.I;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.E0;
import p311xa.F0;
import p311xa.R0;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: MainMapView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 z2\u00020\u0001:\u0001{B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0014¢\u0006\u0004\b'\u0010\u0012J\u0017\u0010(\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b(\u0010\fJ\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010\u0012J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\fJ\u0017\u0010+\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\fJ\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u0012J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\fJ\u0017\u0010/\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\fJ\u0017\u00100\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\u0012J\u0017\u00102\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\fJ\u0017\u00103\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\fJ\u0017\u00104\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\u0012J+\u0010:\u001a\u000208*\u00020\b2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;R6\u0010C\u001a\b\u0012\u0004\u0012\u00020<0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00178\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010BR$\u0010K\u001a\u0004\u0018\u00010D8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR.\u0010R\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QRN\u0010\\\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0\u0017\u0012\u0004\u0012\u00020U0S2\u0018\u0010=\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0\u0017\u0012\u0004\u0012\u00020U0S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R6\u0010a\u001a\b\u0012\u0004\u0012\u00020]0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020]0\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010?\u001a\u0004\b_\u0010\u001a\"\u0004\b`\u0010BR6\u0010f\u001a\b\u0012\u0004\u0012\u00020b0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u00020b0\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010?\u001a\u0004\bd\u0010\u001a\"\u0004\be\u0010BR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010?R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010?R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010?R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010?R(\u0010w\u001a\b\u0012\u0004\u0012\u00020\n0p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0016\u0010y\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010x¨\u0006|"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/MainMapView;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/t;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/google/android/gms/maps/c;", "googleMap", "Lza/G;", "c", "(Lcom/google/android/gms/maps/c;)V", "Lcom/google/android/gms/maps/model/LatLng;", "myLocation", "e0", "(Lcom/google/android/gms/maps/model/LatLng;)V", "Q", "()V", "P", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "getRender", "()Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "", "Lcom/google/android/gms/maps/model/f;", "getRestRoomMarkers", "()Ljava/util/List;", "LL7/N;", "parkType", "W", "(LL7/N;)V", "Lcom/google/android/gms/maps/model/CameraPosition;", "cameraPosition", "setCameraPosition", "(Lcom/google/android/gms/maps/model/CameraPosition;)V", "Lf8/a;", "openState", "Y", "(Lf8/a;)V", "onDetachedFromWindow", "setUpClusterer", "t", "g0", "N", "i0", "T", "f0", "M", "d0", "S", "h0", "O", "j0", "U", "topLeft", "center", "", "bearing", "V", "(Lcom/google/android/gms/maps/c;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLng;F)F", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "value", "i", "Ljava/util/List;", "getClusterItems", "setClusterItems", "(Ljava/util/List;)V", "clusterItems", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "j", "Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "getClusterManager", "()Ljp/tokyodisneyresort/portalapp/ui/details/map/I;", "setClusterManager", "(Ljp/tokyodisneyresort/portalapp/ui/details/map/I;)V", "clusterManager", "k", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "getSelectedItem", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "setSelectedItem", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "Lza/q;", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "", "l", "Lza/q;", "getRestroomDate", "()Lza/q;", "setRestroomDate", "(Lza/q;)V", "restroomDate", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "m", "getHotels", "setHotels", "hotels", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "n", "getStations", "setStations", "stations", "", "o", "restroomMarkers", "p", "hotelMarkers", "q", "stationMarkers", "r", "entranceLimitMarkers", "Lkotlin/Function0;", "s", "LKa/a;", "getOnMapInitializedListener", "()LKa/a;", "setOnMapInitializedListener", "(LKa/a;)V", "onMapInitializedListener", "F", "initialZoomLevel", "u", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainMapView extends t {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final LatLng f44649v = new LatLng(35.632376d, 139.88065d);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final LatLng f44650w = new LatLng(35.625778d, 139.884777d);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final LatLng f44651x = new LatLng(35.62452581961897d, 139.8832917585969d);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<TdrClusterItem> clusterItems;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private I clusterManager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private q<? extends List<? extends ServiceSpot>, Boolean> restroomDate;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private List<? extends HotelSpot> hotels;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private List<? extends Station> stations;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<C3101f> restroomMarkers;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<C3101f> hotelMarkers;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<C3101f> stationMarkers;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final List<C3101f> entranceLimitMarkers;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onMapInitializedListener;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private float initialZoomLevel;

    /* JADX INFO: compiled from: MainMapView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44664a;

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
            f44664a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainMapView(Context context, AttributeSet attrs) {
        super(context, attrs, 0, 4, null);
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        this.clusterItems = C4423q.k();
        this.restroomDate = new q<>(C4423q.k(), Boolean.FALSE);
        this.hotels = C4423q.k();
        this.stations = C4423q.k();
        this.restroomMarkers = new ArrayList();
        this.hotelMarkers = new ArrayList();
        this.stationMarkers = new ArrayList();
        this.entranceLimitMarkers = new ArrayList();
        this.onMapInitializedListener = new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.i
            @Override // Ka.a
            public final Object invoke() {
                return MainMapView.a0();
            }
        };
        this.initialZoomLevel = 18.0f;
        e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        mainMapView.f0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        mainMapView.g0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        mainMapView.h0(it);
    }

    private final void M(com.google.android.gms.maps.c googleMap) {
        if (googleMap.e().f29382b >= 18.0f) {
            d0(googleMap);
        } else {
            S();
        }
    }

    private final void N(com.google.android.gms.maps.c googleMap) {
        if (!this.restroomDate.d().booleanValue() || googleMap.e().f29382b < 18.0f) {
            T();
        } else {
            i0(googleMap);
        }
    }

    private final void O(com.google.android.gms.maps.c googleMap) {
        if (googleMap.e().f29382b >= 18.0f) {
            j0(googleMap);
        } else {
            U();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        mainMapView.getTileOverlay().a();
    }

    private final void S() {
        if (this.hotelMarkers.isEmpty()) {
            return;
        }
        Iterator<T> it = this.hotelMarkers.iterator();
        while (it.hasNext()) {
            ((C3101f) it.next()).e();
        }
        this.hotelMarkers.clear();
    }

    private final void T() {
        if (this.restroomMarkers.isEmpty()) {
            return;
        }
        Iterator<T> it = this.restroomMarkers.iterator();
        while (it.hasNext()) {
            ((C3101f) it.next()).e();
        }
        this.restroomMarkers.clear();
    }

    private final void U() {
        if (this.stationMarkers.isEmpty()) {
            return;
        }
        Iterator<T> it = this.stationMarkers.iterator();
        while (it.hasNext()) {
            ((C3101f) it.next()).e();
        }
        this.stationMarkers.clear();
    }

    private final float V(com.google.android.gms.maps.c cVar, LatLng latLng, LatLng latLng2, float f10) {
        float f11 = 18.0f;
        E0.r(cVar, latLng2, f10, 18.0f);
        while (!E0.p(cVar, latLng) && f11 > 15.0f) {
            E0.r(cVar, latLng2, f10, f11);
            f11 -= 0.001f;
        }
        this.onMapInitializedListener.invoke();
        if (f11 >= 15.0f) {
            return f11;
        }
        return 15.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(N n10, MainMapView mainMapView, com.google.android.gms.maps.c map) {
        LatLng latLng;
        C4448t.f(map, "map");
        map.m(0);
        int i10 = b.f44664a[n10.ordinal()];
        float f10 = 155.0f;
        if (i10 == 1 || i10 != 2) {
            latLng = f44649v;
            mainMapView.setParkDisplayed(N.TDL);
        } else {
            latLng = f44650w;
            mainMapView.setParkDisplayed(N.TDS);
            f10 = 255.0f;
        }
        E0.r(map, latLng, f10, mainMapView.initialZoomLevel);
        int i11 = R$dimen.google_logo_padding_bottom;
        Context context = mainMapView.getContext();
        C4448t.e(context, "getContext(...)");
        map.w(0, 0, 0, R0.c(i11, context) + p311xa.N.n(mainMapView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        mainMapView.z(it);
        mainMapView.N(it);
        mainMapView.M(it);
        mainMapView.O(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(CameraPosition cameraPosition, MainMapView mainMapView, com.google.android.gms.maps.c map) {
        C4448t.f(map, "map");
        map.m(0);
        LatLng target = cameraPosition.f29381a;
        C4448t.e(target, "target");
        E0.r(map, target, cameraPosition.f29384d, cameraPosition.f29382b);
        int i10 = R$dimen.google_logo_padding_bottom;
        Context context = mainMapView.getContext();
        C4448t.e(context, "getContext(...)");
        map.w(0, 0, 0, R0.c(i10, context) + p311xa.N.n(mainMapView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(MainMapView mainMapView) {
        mainMapView.t();
        return G.f62060a;
    }

    private final void d0(com.google.android.gms.maps.c googleMap) {
        if (this.hotelMarkers.isEmpty()) {
            List<? extends HotelSpot> list = this.hotels;
            ArrayList<HotelSpot> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((HotelSpot) obj).getIconRes() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (HotelSpot hotelSpot : arrayList) {
                C3101f c3101fA = googleMap.a(new com.google.android.gms.maps.model.g().k0(F0.f(hotelSpot)).g0(C3097b.b(hotelSpot.getIconRes())).n0(m.HOTEL.getZIndex()));
                if (c3101fA != null) {
                    arrayList2.add(c3101fA);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.hotelMarkers.add((C3101f) it.next());
            }
        }
    }

    private final void f0(com.google.android.gms.maps.c googleMap) {
        S();
        if (googleMap.e().f29382b >= 18.0f) {
            d0(googleMap);
        }
    }

    private final void g0(com.google.android.gms.maps.c googleMap) {
        T();
        if (!this.restroomDate.d().booleanValue() || googleMap.e().f29382b < 18.0f) {
            return;
        }
        i0(googleMap);
    }

    private final void h0(com.google.android.gms.maps.c googleMap) {
        U();
        if (googleMap.e().f29382b >= 18.0f) {
            j0(googleMap);
        }
    }

    private final void i0(com.google.android.gms.maps.c googleMap) {
        if (this.restroomMarkers.isEmpty()) {
            List<? extends ServiceSpot> listC = this.restroomDate.c();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                C3101f c3101fA = googleMap.a(new com.google.android.gms.maps.model.g().k0(F0.f((ServiceSpot) it.next())).g0(C3097b.b(R$drawable.mappin_toilet)).n0(m.RESTROOM.getZIndex()));
                if (c3101fA != null) {
                    arrayList.add(c3101fA);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.restroomMarkers.add((C3101f) it2.next());
            }
        }
    }

    private final void j0(com.google.android.gms.maps.c googleMap) {
        if (this.stationMarkers.isEmpty()) {
            List<? extends Station> list = this.stations;
            ArrayList<Station> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Station) obj).getIconRes() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Station station : arrayList) {
                C3101f c3101fA = googleMap.a(new com.google.android.gms.maps.model.g().k0(F0.f(station)).g0(C3097b.b(station.getIconRes())).n0(m.STATION.getZIndex()));
                if (c3101fA != null) {
                    arrayList2.add(c3101fA);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                this.stationMarkers.add((C3101f) it.next());
            }
        }
    }

    public final void P() {
        p230r7.c cVar = p230r7.c.f51053a;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        Z7.e eVarC = cVar.c(context);
        p230r7.g gVar = p230r7.g.f51057a;
        if (gVar.a() != eVarC) {
            gVar.s0(eVarC);
            getTileOverlay().a();
        }
    }

    public final void Q() {
        String strI = p230r7.c.f51053a.i();
        p230r7.g gVar = p230r7.g.f51057a;
        if (C4448t.a(gVar.s(), strI)) {
            return;
        }
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.j
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.R(this.f44703a, cVar);
            }
        });
        gVar.L0(strI);
    }

    public final void W(final N parkType) {
        C4448t.f(parkType, "parkType");
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.l
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.X(parkType, this, cVar);
            }
        });
    }

    public final void Y(OpenState openState) {
        C4448t.f(openState, "openState");
        TdrClusterItem tdrClusterItem = (TdrClusterItem) C4423q.n0(getClusterItems());
        if (C4448t.a(tdrClusterItem != null ? tdrClusterItem.getOpenState() : null, openState)) {
            return;
        }
        List<TdrClusterItem> clusterItems = getClusterItems();
        ArrayList arrayList = new ArrayList(C4423q.v(clusterItems, 10));
        Iterator<T> it = clusterItems.iterator();
        while (it.hasNext()) {
            OpenState openState2 = openState;
            arrayList.add(TdrClusterItem.d((TdrClusterItem) it.next(), null, null, openState2, 3, null));
            openState = openState2;
        }
        setClusterItems(arrayList);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t, com.google.android.gms.maps.f
    public void c(com.google.android.gms.maps.c googleMap) {
        C4448t.f(googleMap, "googleMap");
        super.c(googleMap);
        this.initialZoomLevel = V(googleMap, f44651x, f44650w, 255.0f);
    }

    public final void e0(LatLng myLocation) {
        C4448t.f(myLocation, "myLocation");
        if (!getIsRotating() && p230r7.a.C0481a.f51048a.a().X(myLocation)) {
            E0.d(this, myLocation, true);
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

    public final c getRender() {
        I clusterManager = getClusterManager();
        C4448t.d(clusterManager, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.ui.main.map.MainMapClusterManager");
        return ((jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager).getMainMapClusterRenderer();
    }

    public final List<C3101f> getRestRoomMarkers() {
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        I clusterManager = getClusterManager();
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = clusterManager instanceof jp.tokyodisneyresort.portalapp.ui.main.map.b ? (jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager : null;
        if (bVar != null) {
            bVar.finalize();
        }
    }

    public final void setCameraPosition(final CameraPosition cameraPosition) {
        C4448t.f(cameraPosition, "cameraPosition");
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.e
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.b0(cameraPosition, this, cVar);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void setClusterItems(List<TdrClusterItem> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.clusterItems, value)) {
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
    protected void setClusterManager(I i10) {
        this.clusterManager = i10;
    }

    public final void setHotels(List<? extends HotelSpot> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.hotels, value)) {
            return;
        }
        this.hotels = value;
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.d
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.J(this.f44697a, cVar);
            }
        });
    }

    public final void setOnMapInitializedListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onMapInitializedListener = aVar;
    }

    public final void setRestroomDate(q<? extends List<? extends ServiceSpot>, Boolean> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.restroomDate, value)) {
            return;
        }
        this.restroomDate = value;
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.h
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.K(this.f44702a, cVar);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    public void setSelectedItem(TdrClusterItem tdrClusterItem) {
        if (C4448t.a(this.selectedItem, tdrClusterItem)) {
            return;
        }
        this.selectedItem = tdrClusterItem;
        if (tdrClusterItem != null && F0.c(tdrClusterItem.getMapItem())) {
            E0.d(this, tdrClusterItem.getLatLng(), true);
        }
        I clusterManager = getClusterManager();
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = clusterManager instanceof jp.tokyodisneyresort.portalapp.ui.main.map.b ? (jp.tokyodisneyresort.portalapp.ui.main.map.b) clusterManager : null;
        if (bVar != null) {
            bVar.x(tdrClusterItem);
        }
    }

    public final void setStations(List<? extends Station> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.stations, value)) {
            return;
        }
        this.stations = value;
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.f
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.L(this.f44700a, cVar);
            }
        });
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.t
    protected void setUpClusterer(com.google.android.gms.maps.c googleMap) {
        C4448t.f(googleMap, "googleMap");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        jp.tokyodisneyresort.portalapp.ui.main.map.b bVar = new jp.tokyodisneyresort.portalapp.ui.main.map.b(context, googleMap, getClusterItems());
        bVar.p(this);
        bVar.o(this);
        bVar.w(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.g
            @Override // Ka.a
            public final Object invoke() {
                return MainMapView.c0(this.f44701a);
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
        e(new com.google.android.gms.maps.f() { // from class: jp.tokyodisneyresort.portalapp.ui.main.map.k
            @Override // com.google.android.gms.maps.f
            public final void c(com.google.android.gms.maps.c cVar) {
                MainMapView.Z(this.f44704a, cVar);
            }
        });
    }
}
