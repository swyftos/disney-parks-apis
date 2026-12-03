package jp.tokyodisneyresort.portalapp.ui.photomap.map;

import D8.LocationState;
import Ka.l;
import O7.N;
import Tb.h;
import U7.C1960z0;
import U7.D0;
import U7.q1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.databinding.f;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.model.CameraPosition;
import g8.a;
import io.realm.F;
import io.realm.M;
import io.realm.f0;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import jp.tokyodisneyresort.portalapp.ui.photomap.map.PhotoMapFragment;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.I0;
import jp.tokyodisneyresort.portalapp.utils.Z;
import jp.tokyodisneyresort.portalapp.utils.r;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p018ga.PhotoMapTdrClusterItem;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p042o9.N1;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.q;
import p070x8.C1736g3;
import p070x8.C1830s1;
import p079za.G;
import w7.U;
import x7.X5;

/* JADX INFO: compiled from: PhotoMapFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010P\u001a\b\u0012\u0004\u0012\u00020H0G8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0003\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u001c\u0010m\u001a\b\u0012\u0004\u0012\u00020j0i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/map/PhotoMapFragment;", "Le7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "Lza/G;", "g0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "f0", "R", "S", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onStart", "onResume", "onPause", "onStop", "onDestroyView", "onDestroy", "onLowMemory", "Lx7/X5;", "b", "Lx7/X5;", "J", "()Lx7/X5;", "n0", "(Lx7/X5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "K", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "Q", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;)V", "sharedStore", "Lx8/g3;", "e", "Lx8/g3;", "P", "()Lx8/g3;", "setSharedActionCreator", "(Lx8/g3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "L", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lw8/q;", "LD8/u;", "g", "Lw8/q;", "N", "()Lw8/q;", "setLocationDispatcher", "(Lw8/q;)V", "getLocationDispatcher$annotations", "locationDispatcher", "Lic/b;", "h", "Lic/b;", "subscriptions", "Lx8/s1;", "i", "Lx8/s1;", "M", "()Lx8/s1;", "setLocationActionCreator", "(Lx8/s1;)V", "locationActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "j", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "O", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Lio/realm/M;", "k", "Lio/realm/M;", "realm", "Lio/realm/f0;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "l", "Lio/realm/f0;", "facilitiesRealmResult", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoMapFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public X5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PhotoMapScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1736g3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public q<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public C1830s1 locationActionCreator;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private M realm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private f0<FacilitiesResponseV4> facilitiesRealmResult;

    /* JADX INFO: compiled from: PhotoMapFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N1.values().length];
            try {
                iArr[N1.FULL_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ PhotoMapFragment b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public b(View view, PhotoMapFragment photoMapFragment) {
            this.a = view;
            this.b = photoMapFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.J().x.d0(((LocationState) this.b.O().getStore().b()).getLatlng());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R() {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        I0.b(r.c(contextRequireContext, 128), J().y, J().w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void S() {
        I0.b(0.0f, J().y, J().w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PhotoMapFragment photoMapFragment, PhotoMapTdrClusterItem clusterItems) {
        C1346t.f(clusterItems, "clusterItems");
        photoMapFragment.J().x.setClusterItems(C1321q.k());
        photoMapFragment.J().x.setClusterItems(clusterItems.c());
        photoMapFragment.J().x.setHotels(clusterItems.a());
        photoMapFragment.J().x.setStations(clusterItems.b());
        photoMapFragment.J().y.setAllClusterItems(clusterItems.c());
        ViewPager viewpagerFacilityCard = photoMapFragment.J().y;
        C1346t.e(viewpagerFacilityCard, "viewpagerFacilityCard");
        viewpagerFacilityCard.setVisibility(0);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(PhotoMapFragment photoMapFragment, TdrClusterItem tdrClusterItem) {
        photoMapFragment.J().x.setSelectedItem(tdrClusterItem);
        if (tdrClusterItem != null) {
            Object objE = photoMapFragment.Q().N().e();
            N1 n1 = N1.CARD;
            if (objE != n1) {
                photoMapFragment.J().y.R(tdrClusterItem, false);
                d.c(photoMapFragment.K(), new ActionCreate[]{photoMapFragment.P().c(n1)}, null, null, 6, null);
            } else {
                photoMapFragment.J().y.R(tdrClusterItem, true);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(PhotoMapFragment photoMapFragment, N1 mapMode) throws IllegalAccessException {
        C1346t.f(mapMode, "mapMode");
        int i = a.a[mapMode.ordinal()];
        if (i == 1) {
            photoMapFragment.R();
        } else if (i == 2) {
            PhotoMapTdrClusterItem photoMapTdrClusterItem = (PhotoMapTdrClusterItem) photoMapFragment.Q().P().e();
            List<TdrClusterItem> listC = photoMapTdrClusterItem != null ? photoMapTdrClusterItem.c() : null;
            if (listC == null || listC.isEmpty()) {
                photoMapFragment.R();
            } else {
                photoMapFragment.S();
            }
        } else {
            if (i != 3) {
                throw new IllegalAccessException();
            }
            P1.d.a(photoMapFragment).L(R.id.action_photoMapFragment_to_photoMapListFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(PhotoMapFragment photoMapFragment) {
        photoMapFragment.requireActivity().finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(PhotoMapFragment photoMapFragment, f0 f0Var, F f) {
        d.c(photoMapFragment.K(), new ActionCreate[]{photoMapFragment.P().f(photoMapFragment.J().x.getParkDisplayed(), ((LocationState) photoMapFragment.O().getStore().b()).getOpenState())}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(PhotoMapFragment photoMapFragment, MainMapView mainMapView) {
        d.c(photoMapFragment.K(), new ActionCreate[]{photoMapFragment.P().f(mainMapView.getParkDisplayed(), ((LocationState) photoMapFragment.O().getStore().b()).getOpenState())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PhotoMapFragment photoMapFragment, TdrClusterItem it) {
        C1346t.f(it, "it");
        photoMapFragment.g0(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PhotoMapFragment photoMapFragment) {
        photoMapFragment.f0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(PhotoMapFragment photoMapFragment, MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C1346t.f(it, "it");
        it.m(0);
        q<LocationState> qVarN = photoMapFragment.N();
        C1830s1 c1830s1M = photoMapFragment.M();
        CameraPosition cameraPositionE = it.e();
        C1346t.e(cameraPositionE, "getCameraPosition(...)");
        q.g(qVarN, new Ka.a[]{c1830s1M.p(cameraPositionE)}, null, null, 6, null);
        mainMapView.g();
    }

    private final void f0() {
        d.c(K(), new ActionCreate[]{P().g(null), P().c(N1.FULL_MAP)}, null, null, 6, null);
    }

    private final void g0(TdrClusterItem clusterItem) {
        d.c(K(), new ActionCreate[]{P().g(clusterItem)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(PhotoMapFragment photoMapFragment, g8.a aVar) {
        photoMapFragment.J().y.setOpenState(aVar);
        MainMapView mainMapView = photoMapFragment.J().x;
        C1346t.c(aVar);
        mainMapView.X(aVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(PhotoMapFragment photoMapFragment, Boolean bool) {
        ImageButton buttonMyLocation = photoMapFragment.J().w;
        C1346t.e(buttonMyLocation, "buttonMyLocation");
        buttonMyLocation.setVisibility(bool.booleanValue() ? 0 : 8);
        if (bool.booleanValue()) {
            MainMapView mapView = photoMapFragment.J().x;
            C1346t.e(mapView, "mapView");
            D0.i(mapView);
        } else {
            MainMapView mapView2 = photoMapFragment.J().x;
            C1346t.e(mapView2, "mapView");
            D0.g(mapView2);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final X5 J() {
        X5 x5 = this.binding;
        if (x5 != null) {
            return x5;
        }
        C1346t.w("binding");
        return null;
    }

    public final d K() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U L() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1830s1 M() {
        C1830s1 c1830s1 = this.locationActionCreator;
        if (c1830s1 != null) {
            return c1830s1;
        }
        C1346t.w("locationActionCreator");
        return null;
    }

    public final q<LocationState> N() {
        q<LocationState> qVar = this.locationDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("locationDispatcher");
        return null;
    }

    public final LocationStoreWrapper O() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final C1736g3 P() {
        C1736g3 c1736g3 = this.sharedActionCreator;
        if (c1736g3 != null) {
            return c1736g3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoMapScreenStore Q() {
        PhotoMapScreenStore photoMapScreenStore = this.sharedStore;
        if (photoMapScreenStore != null) {
            return photoMapScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void n0(X5 x5) {
        C1346t.f(x5, "<set-?>");
        this.binding = x5;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<PhotoMapTdrClusterItem> liveDataP = Q().P();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataP, viewLifecycleOwner, new l() { // from class: ga.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.V(this.a, (PhotoMapTdrClusterItem) obj);
            }
        });
        LiveData<TdrClusterItem> liveDataM = Q().M();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.B(liveDataM, viewLifecycleOwner2, new l() { // from class: ga.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.X(this.a, (TdrClusterItem) obj);
            }
        });
        LiveData<N1> liveDataN = Q().N();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN, viewLifecycleOwner3, new l() { // from class: ga.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.Y(this.a, (N1) obj);
            }
        });
        U7.G.a(this, new Ka.a() { // from class: ga.g
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapFragment.Z(this.a);
            }
        });
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        M mC = z0.a.c();
        this.realm = mC;
        if (mC == null) {
            C1346t.w("realm");
            mC = null;
        }
        f0<FacilitiesResponseV4> f0VarW = mC.x1(FacilitiesResponseV4.class).w();
        f0VarW.g(new io.realm.G() { // from class: ga.m
            public final void a(Object obj, F f) {
                PhotoMapFragment.a0(this.a, (f0) obj, f);
            }
        });
        this.facilitiesRealmResult = f0VarW;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        n0((X5) f.e(inflater, R.layout.fragment_photo_map, container, false));
        ImageButton buttonMyLocation = J().w;
        C1346t.e(buttonMyLocation, "buttonMyLocation");
        buttonMyLocation.setOnClickListener(new b(buttonMyLocation, this));
        final MainMapView mainMapView = J().x;
        mainMapView.f(savedInstanceState);
        mainMapView.setOnMapInitializedListener(new Ka.a() { // from class: ga.b
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapFragment.b0(this.a, mainMapView);
            }
        });
        mainMapView.setOnClusterItemFocusListener(new l() { // from class: ga.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.c0(this.a, (TdrClusterItem) obj);
            }
        });
        mainMapView.setOnClusterItemFocusClearListener(new Ka.a() { // from class: ga.d
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapFragment.d0(this.a);
            }
        });
        CameraPosition cameraPosition = ((LocationState) O().getStore().b()).getCameraPosition();
        if (cameraPosition != null) {
            mainMapView.setCameraPosition(cameraPosition);
        } else {
            mainMapView.V(N.b);
        }
        FacilityCardListViewPager facilityCardListViewPager = J().y;
        facilityCardListViewPager.setParkFilterEnabled(true);
        C1346t.c(facilityCardListViewPager);
        facilityCardListViewPager.c(new c(facilityCardListViewPager));
        L().w1("Onlinephoto_PhotoMap");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.f1);
        return J().o();
    }

    public void onDestroy() {
        f0<FacilitiesResponseV4> f0Var = this.facilitiesRealmResult;
        M m = null;
        if (f0Var == null) {
            C1346t.w("facilitiesRealmResult");
            f0Var = null;
        }
        f0Var.k();
        M m2 = this.realm;
        if (m2 == null) {
            C1346t.w("realm");
        } else {
            m = m2;
        }
        m.close();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        final MainMapView mainMapView = J().x;
        mainMapView.e(new com.google.android.gms.maps.f() { // from class: ga.h
            public final void d(c cVar) {
                PhotoMapFragment.e0(this.a, mainMapView, cVar);
            }
        });
    }

    public void onLowMemory() {
        super/*androidx.fragment.app.Fragment*/.onLowMemory();
        J().x.h();
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        J().x.i();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        J().x.j();
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        J().x.l();
        J().x.Q();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = O().getStore().g.f(new C0());
        final l lVar = new l() { // from class: ga.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.h0(this.a, (a) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: ga.j
            @Override // Xb.b
            public final void a(Object obj) {
                PhotoMapFragment.i0(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = O().getStore().c.f(new C0());
        final l lVar2 = new l() { // from class: ga.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.j0(this.a, (Boolean) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: ga.l
            @Override // Xb.b
            public final void a(Object obj) {
                PhotoMapFragment.m0(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    public void onStop() {
        super/*androidx.fragment.app.Fragment*/.onStop();
        J().x.m();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/map/PhotoMapFragment$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements ViewPager.j {
        final /* synthetic */ FacilityCardListViewPager b;

        public c(FacilityCardListViewPager facilityCardListViewPager) {
            this.b = facilityCardListViewPager;
        }

        public void f(int position) {
            d.c(PhotoMapFragment.this.K(), new ActionCreate[]{PhotoMapFragment.this.P().g(this.b.getClusterItems().get(position))}, null, null, 6, null);
            PhotoMapFragment.this.L().h1(this.b.getClusterItems().get(position).getMapItem().Ok());
        }

        public void e(int state) {
        }

        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
