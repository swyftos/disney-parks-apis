package jp.tokyodisneyresort.portalapp.ui.photomap.map;

import C8.LocationState;
import Ka.l;
import L7.N;
import Tb.h;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.model.CameraPosition;
import io.realm.C3483f0;
import io.realm.F;
import io.realm.M;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.main.map.MainMapView;
import jp.tokyodisneyresort.portalapp.ui.main.map.card.FacilityCardListViewPager;
import jp.tokyodisneyresort.portalapp.ui.photomap.map.PhotoMapFragment;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.C4390t;
import jp.tokyodisneyresort.portalapp.utils.K0;
import p075f8.OpenState;
import p077fa.PhotoMapTdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p180n9.O1;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.V5;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.r;
import p296w8.C5615x1;
import p296w8.G3;
import p311xa.A0;
import p311xa.E0;
import p311xa.H;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: PhotoMapFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010P\u001a\b\u0012\u0004\u0012\u00020H0G8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u0010\u0003\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u001c\u0010m\u001a\b\u0012\u0004\u0012\u00020j0i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/map/PhotoMapFragment;", "La7/b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "Lza/G;", "g0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "f0", "Q", "R", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onStart", "onResume", "onPause", "onStop", "onDestroyView", "onDestroy", "onLowMemory", "Lt7/V5;", "b", "Lt7/V5;", "H", "()Lt7/V5;", "n0", "(Lt7/V5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "I", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "O", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;)V", "sharedStore", "Lw8/G3;", "e", "Lw8/G3;", "N", "()Lw8/G3;", "setSharedActionCreator", "(Lw8/G3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "J", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lv8/r;", "LC8/u;", "g", "Lv8/r;", "L", "()Lv8/r;", "setLocationDispatcher", "(Lv8/r;)V", "getLocationDispatcher$annotations", "locationDispatcher", "Lic/b;", "h", "Lic/b;", "subscriptions", "Lw8/x1;", "i", "Lw8/x1;", "K", "()Lw8/x1;", "setLocationActionCreator", "(Lw8/x1;)V", "locationActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "j", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "M", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Lio/realm/M;", "k", "Lio/realm/M;", "realm", "Lio/realm/f0;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "l", "Lio/realm/f0;", "facilitiesRealmResult", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoMapFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public V5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoMapScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public G3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<LocationState> locationDispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5615x1 locationActionCreator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private M realm;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private C3483f0<FacilitiesResponseV4> facilitiesRealmResult;

    /* JADX INFO: compiled from: PhotoMapFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46079a;

        static {
            int[] iArr = new int[O1.values().length];
            try {
                iArr[O1.FULL_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O1.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O1.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46079a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f46080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoMapFragment f46081b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f46082a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f46083b;

            public a(View view, b bVar) {
                this.f46082a = view;
                this.f46083b = bVar;
            }

            public final void a(Long l10) {
                this.f46082a.setOnClickListener(this.f46083b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, PhotoMapFragment photoMapFragment) {
            this.f46080a = view;
            this.f46081b = photoMapFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f46080a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f46080a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f46080a, this)));
            this.f46081b.H().f52951x.e0(this.f46081b.M().getStore().b().getLatlng());
        }
    }

    private final void Q() {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        K0.b(C4390t.c(contextRequireContext, 128), H().f52952y, H().f52950w);
    }

    private final void R() {
        K0.b(0.0f, H().f52952y, H().f52950w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(PhotoMapFragment photoMapFragment, PhotoMapTdrClusterItem clusterItems) {
        C4448t.f(clusterItems, "clusterItems");
        photoMapFragment.H().f52951x.setClusterItems(C4423q.k());
        photoMapFragment.H().f52951x.setClusterItems(clusterItems.c());
        photoMapFragment.H().f52951x.setHotels(clusterItems.a());
        photoMapFragment.H().f52951x.setStations(clusterItems.b());
        photoMapFragment.H().f52952y.setAllClusterItems(clusterItems.c());
        FacilityCardListViewPager viewpagerFacilityCard = photoMapFragment.H().f52952y;
        C4448t.e(viewpagerFacilityCard, "viewpagerFacilityCard");
        viewpagerFacilityCard.setVisibility(0);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(PhotoMapFragment photoMapFragment, TdrClusterItem tdrClusterItem) {
        photoMapFragment.H().f52951x.setSelectedItem(tdrClusterItem);
        if (tdrClusterItem != null) {
            O1 o1E = photoMapFragment.O().N().e();
            O1 o10 = O1.CARD;
            if (o1E != o10) {
                photoMapFragment.H().f52952y.R(tdrClusterItem, false);
                d.c(photoMapFragment.I(), new ActionCreate[]{photoMapFragment.N().c(o10)}, null, null, 6, null);
            } else {
                photoMapFragment.H().f52952y.R(tdrClusterItem, true);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W(PhotoMapFragment photoMapFragment, O1 mapMode) throws IllegalAccessException {
        C4448t.f(mapMode, "mapMode");
        int i10 = a.f46079a[mapMode.ordinal()];
        if (i10 == 1) {
            photoMapFragment.Q();
        } else if (i10 == 2) {
            PhotoMapTdrClusterItem photoMapTdrClusterItemE = photoMapFragment.O().P().e();
            List<TdrClusterItem> listC = photoMapTdrClusterItemE != null ? photoMapTdrClusterItemE.c() : null;
            if (listC == null || listC.isEmpty()) {
                photoMapFragment.Q();
            } else {
                photoMapFragment.R();
            }
        } else {
            if (i10 != 3) {
                throw new IllegalAccessException();
            }
            O1.d.a(photoMapFragment).L(R$id.action_photoMapFragment_to_photoMapListFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y(PhotoMapFragment photoMapFragment) {
        photoMapFragment.requireActivity().finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(PhotoMapFragment photoMapFragment, C3483f0 c3483f0, F f10) {
        d.c(photoMapFragment.I(), new ActionCreate[]{photoMapFragment.N().f(photoMapFragment.H().f52951x.getParkDisplayed(), photoMapFragment.M().getStore().b().getOpenState())}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b0(PhotoMapFragment photoMapFragment, MainMapView mainMapView) {
        d.c(photoMapFragment.I(), new ActionCreate[]{photoMapFragment.N().f(mainMapView.getParkDisplayed(), photoMapFragment.M().getStore().b().getOpenState())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(PhotoMapFragment photoMapFragment, TdrClusterItem it) {
        C4448t.f(it, "it");
        photoMapFragment.g0(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(PhotoMapFragment photoMapFragment) {
        photoMapFragment.f0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(PhotoMapFragment photoMapFragment, MainMapView mainMapView, com.google.android.gms.maps.c it) {
        C4448t.f(it, "it");
        it.m(0);
        r<LocationState> rVarL = photoMapFragment.L();
        C5615x1 c5615x1K = photoMapFragment.K();
        CameraPosition cameraPositionE = it.e();
        C4448t.e(cameraPositionE, "getCameraPosition(...)");
        r.g(rVarL, new Ka.a[]{c5615x1K.p(cameraPositionE)}, null, null, 6, null);
        mainMapView.g();
    }

    private final void f0() {
        d.c(I(), new ActionCreate[]{N().g(null), N().c(O1.FULL_MAP)}, null, null, 6, null);
    }

    private final void g0(TdrClusterItem clusterItem) {
        d.c(I(), new ActionCreate[]{N().g(clusterItem)}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(PhotoMapFragment photoMapFragment, OpenState openState) {
        photoMapFragment.H().f52952y.setOpenState(openState);
        MainMapView mainMapView = photoMapFragment.H().f52951x;
        C4448t.c(openState);
        mainMapView.Y(openState);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(PhotoMapFragment photoMapFragment, Boolean bool) {
        ImageButton buttonMyLocation = photoMapFragment.H().f52950w;
        C4448t.e(buttonMyLocation, "buttonMyLocation");
        buttonMyLocation.setVisibility(bool.booleanValue() ? 0 : 8);
        if (bool.booleanValue()) {
            MainMapView mapView = photoMapFragment.H().f52951x;
            C4448t.e(mapView, "mapView");
            E0.i(mapView);
        } else {
            MainMapView mapView2 = photoMapFragment.H().f52951x;
            C4448t.e(mapView2, "mapView");
            E0.g(mapView2);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final V5 H() {
        V5 v10 = this.binding;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("binding");
        return null;
    }

    public final d I() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U J() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final C5615x1 K() {
        C5615x1 c5615x1 = this.locationActionCreator;
        if (c5615x1 != null) {
            return c5615x1;
        }
        C4448t.w("locationActionCreator");
        return null;
    }

    public final r<LocationState> L() {
        r<LocationState> rVar = this.locationDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("locationDispatcher");
        return null;
    }

    public final LocationStoreWrapper M() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final G3 N() {
        G3 g10 = this.sharedActionCreator;
        if (g10 != null) {
            return g10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoMapScreenStore O() {
        PhotoMapScreenStore photoMapScreenStore = this.sharedStore;
        if (photoMapScreenStore != null) {
            return photoMapScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void n0(V5 v10) {
        C4448t.f(v10, "<set-?>");
        this.binding = v10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<PhotoMapTdrClusterItem> liveDataP = O().P();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataP, viewLifecycleOwner, new l() { // from class: fa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.T(this.f33394a, (PhotoMapTdrClusterItem) obj);
            }
        });
        LiveData<TdrClusterItem> liveDataM = O().M();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.B(liveDataM, viewLifecycleOwner2, new l() { // from class: fa.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.V(this.f33399a, (TdrClusterItem) obj);
            }
        });
        LiveData<O1> liveDataN = O().N();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataN, viewLifecycleOwner3, new l() { // from class: fa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.W(this.f33400a, (O1) obj);
            }
        });
        H.a(this, new Ka.a() { // from class: fa.g
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapFragment.Y(this.f33401a);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        M mC = B0.f46809a.c();
        this.realm = mC;
        if (mC == null) {
            C4448t.w("realm");
            mC = null;
        }
        C3483f0<FacilitiesResponseV4> c3483f0W = mC.x1(FacilitiesResponseV4.class).w();
        c3483f0W.g(new io.realm.G() { // from class: fa.m
            @Override // io.realm.G
            public final void a(Object obj, F f10) {
                PhotoMapFragment.Z(this.f33408a, (C3483f0) obj, f10);
            }
        });
        this.facilitiesRealmResult = c3483f0W;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        n0((V5) f.e(inflater, R$layout.fragment_photo_map, container, false));
        ImageButton buttonMyLocation = H().f52950w;
        C4448t.e(buttonMyLocation, "buttonMyLocation");
        buttonMyLocation.setOnClickListener(new b(buttonMyLocation, this));
        final MainMapView mainMapView = H().f52951x;
        mainMapView.f(savedInstanceState);
        mainMapView.setOnMapInitializedListener(new Ka.a() { // from class: fa.b
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapFragment.b0(this.f33395a, mainMapView);
            }
        });
        mainMapView.setOnClusterItemFocusListener(new l() { // from class: fa.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.c0(this.f33397a, (TdrClusterItem) obj);
            }
        });
        mainMapView.setOnClusterItemFocusClearListener(new Ka.a() { // from class: fa.d
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapFragment.d0(this.f33398a);
            }
        });
        CameraPosition cameraPosition = M().getStore().b().getCameraPosition();
        if (cameraPosition != null) {
            mainMapView.setCameraPosition(cameraPosition);
        } else {
            mainMapView.W(N.TDL);
        }
        FacilityCardListViewPager facilityCardListViewPager = H().f52952y;
        facilityCardListViewPager.setParkFilterEnabled(true);
        C4448t.c(facilityCardListViewPager);
        facilityCardListViewPager.c(new c(facilityCardListViewPager));
        U.x1(J(), "Onlinephoto_PhotoMap", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_MAP);
        return H().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C3483f0<FacilitiesResponseV4> c3483f0 = this.facilitiesRealmResult;
        M m10 = null;
        if (c3483f0 == null) {
            C4448t.w("facilitiesRealmResult");
            c3483f0 = null;
        }
        c3483f0.k();
        M m11 = this.realm;
        if (m11 == null) {
            C4448t.w("realm");
        } else {
            m10 = m11;
        }
        m10.close();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        final MainMapView mainMapView = H().f52951x;
        mainMapView.e(new com.google.android.gms.maps.f() { // from class: fa.h
            @Override // com.google.android.gms.maps.f
            public final void c(c cVar) {
                PhotoMapFragment.e0(this.f33402a, mainMapView, cVar);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        H().f52951x.h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        H().f52951x.i();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        H().f52951x.j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        H().f52951x.l();
        H().f52951x.Q();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = M().getStore().f1365g.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar = new l() { // from class: fa.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.h0(this.f33404a, (OpenState) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: fa.j
            @Override // Xb.b
            public final void a(Object obj) {
                PhotoMapFragment.i0(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        Tb.c<R> cVarF2 = M().getStore().f1361c.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar2 = new l() { // from class: fa.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapFragment.l0(this.f33406a, (Boolean) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: fa.l
            @Override // Xb.b
            public final void a(Object obj) {
                PhotoMapFragment.m0(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        H().f52951x.m();
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.d();
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/map/PhotoMapFragment$c", "Landroidx/viewpager/widget/ViewPager$j;", "", "state", "Lza/G;", "e", "(I)V", "position", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements ViewPager.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FacilityCardListViewPager f46085b;

        public c(FacilityCardListViewPager facilityCardListViewPager) {
            this.f46085b = facilityCardListViewPager;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void f(int position) {
            d.c(PhotoMapFragment.this.I(), new ActionCreate[]{PhotoMapFragment.this.N().g(this.f46085b.getClusterItems().get(position))}, null, null, 6, null);
            PhotoMapFragment.this.J().h1(this.f46085b.getClusterItems().get(position).getMapItem().getMapId());
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void e(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int position, float positionOffset, int positionOffsetPixels) {
        }
    }
}
