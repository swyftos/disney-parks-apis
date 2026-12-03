package jp.tokyodisneyresort.portalapp.ui.photomap.list;

import D8.LocationState;
import Ka.l;
import O7.N;
import Tb.h;
import U7.C1960z0;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import g8.a;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.main.list.C;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFragment;
import jp.tokyodisneyresort.portalapp.utils.C0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p042o9.N1;
import p058ta.g;
import p066w8.ActionCreate;
import p070x8.C1736g3;
import p079za.G;
import p079za.q;
import v7.f;
import w7.U;
import x7.Z5;

/* JADX INFO: compiled from: PhotoMapListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006O"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/list/PhotoMapListFragment;", "Le7/b;", "<init>", "()V", "", "isInPark", "Lg8/a;", "openState", "", "Lta/g;", "L", "(ZLg8/a;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onStart", "onStop", "Lx7/Z5;", "b", "Lx7/Z5;", "D", "()Lx7/Z5;", "X", "(Lx7/Z5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "F", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;)V", "sharedStore", "Lx8/g3;", "e", "Lx8/g3;", "J", "()Lx8/g3;", "setSharedActionCreator", "(Lx8/g3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "G", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lic/b;", "g", "Lic/b;", "subscriptions", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "h", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PhotoMapListFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Z5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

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
    private ic.b subscriptions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int y = ((int) PhotoMapListFragment.this.D().y.getY()) + PhotoMapListFragment.this.getResources().getDimensionPixelSize(R.dimen.common_tool_bar_height) + PhotoMapListFragment.this.D().y.getHeight();
            PhotoMapListFragment photoMapListFragment = PhotoMapListFragment.this;
            List<? extends g> listL = photoMapListFragment.L(((LocationState) photoMapListFragment.H().getStore().b()).getIsInPark(), ((LocationState) PhotoMapListFragment.this.H().getStore().b()).getOpenState());
            g gVar = (g) PhotoMapListFragment.this.K().S().e();
            if (gVar == null) {
                gVar = g.f;
            }
            C cA = C.INSTANCE.a(y, listL, gVar);
            cA.f0(PhotoMapListFragment.this.new c());
            X8.a.a.b(new ShowDialogEvent(cA, "SortMenuDialogFragment"));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/list/PhotoMapListFragment$b", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements TabLayout.d {
        public b() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            p066w8.d dVarF = PhotoMapListFragment.this.F();
            C1736g3 c1736g3J = PhotoMapListFragment.this.J();
            List<? extends P7.a> listK = (List) PhotoMapListFragment.this.K().L().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            N n = N.values()[tab.g()];
            g gVar = (g) PhotoMapListFragment.this.K().S().e();
            if (gVar == null) {
                gVar = g.f;
            }
            p066w8.d.c(dVarF, new ActionCreate[]{c1736g3J.e(listK, n, gVar, ((LocationState) PhotoMapListFragment.this.H().getStore().b()).getLatlng()), PhotoMapListFragment.this.J().h(N.values()[tab.g()])}, null, null, 6, null);
            f.a.X0(N.values()[tab.g()]);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: PhotoMapListFragment.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class c implements l<g, G> {
        c() {
        }

        public final void a(g sortType) {
            C1346t.f(sortType, "sortType");
            p066w8.d.c(PhotoMapListFragment.this.F(), new ActionCreate[]{PhotoMapListFragment.this.J().i(sortType)}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(g gVar) {
            a(gVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: PhotoMapListFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/list/PhotoMapListFragment$d", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Lza/G;", "b", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends RecyclerView.u {
        d() {
        }

        public void b(RecyclerView recyclerView, int dx, int dy) {
            C1346t.f(recyclerView, "recyclerView");
            super.b(recyclerView, dx, dy);
            q qVar = (q) PhotoMapListFragment.this.K().Q().e();
            if (qVar != null) {
                PhotoMapListFragment photoMapListFragment = PhotoMapListFragment.this;
                if (((Boolean) qVar.b()).booleanValue()) {
                    ScrollOutTabBehavior.Companion companion = ScrollOutTabBehavior.INSTANCE;
                    FrameLayout container = photoMapListFragment.D().x;
                    C1346t.e(container, "container");
                    companion.a(container).O();
                } else {
                    ScrollOutTabBehavior.Companion companion2 = ScrollOutTabBehavior.INSTANCE;
                    FrameLayout container2 = photoMapListFragment.D().x;
                    C1346t.e(container2, "container");
                    companion2.a(container2).R();
                }
                p066w8.d.c(photoMapListFragment.F(), new ActionCreate[]{photoMapListFragment.J().j(null)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<g> L(boolean isInPark, g8.a openState) {
        g[] gVarArrValues = g.values();
        ArrayList arrayList = new ArrayList();
        for (g gVar : gVarArrValues) {
            if ((!gVar.getInParkOnly() || isInPark) && (!gVar.getParkOpenOnly() || openState.c())) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(PhotoMapListFragment photoMapListFragment, List snapPhotoFacilities) {
        C1346t.f(snapPhotoFacilities, "snapPhotoFacilities");
        photoMapListFragment.D().A.setRefreshing(false);
        p066w8.d dVarF = photoMapListFragment.F();
        C1736g3 c1736g3J = photoMapListFragment.J();
        N n = N.values()[photoMapListFragment.D().y.getSelectedTabPosition()];
        g gVar = (g) photoMapListFragment.K().S().e();
        if (gVar == null) {
            gVar = g.f;
        }
        p066w8.d.c(dVarF, new ActionCreate[]{c1736g3J.e(snapPhotoFacilities, n, gVar, ((LocationState) photoMapListFragment.H().getStore().b()).getLatlng())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(PhotoMapListFragment photoMapListFragment, List snapPhotoListData) {
        C1346t.f(snapPhotoListData, "snapPhotoListData");
        photoMapListFragment.D().z.getPhotoMapListAdapter().u(snapPhotoListData);
        jp.tokyodisneyresort.portalapp.ui.photomap.list.a photoMapListAdapter = photoMapListFragment.D().z.getPhotoMapListAdapter();
        g gVar = (g) photoMapListFragment.K().S().e();
        if (gVar == null) {
            gVar = g.f;
        }
        photoMapListAdapter.w(gVar);
        photoMapListFragment.D().z.getDecor().h();
        photoMapListFragment.D().z.invalidate();
        q qVar = (q) photoMapListFragment.K().Q().e();
        if (qVar != null) {
            int iIntValue = ((Number) qVar.a()).intValue();
            LinearLayoutManager layoutManager = photoMapListFragment.D().z.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.G1(iIntValue);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(PhotoMapListFragment photoMapListFragment, g sortType) {
        C1346t.f(sortType, "sortType");
        p066w8.d dVarF = photoMapListFragment.F();
        C1736g3 c1736g3J = photoMapListFragment.J();
        List<? extends P7.a> listK = (List) photoMapListFragment.K().L().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        N n = (N) photoMapListFragment.K().O().e();
        if (n == null) {
            n = N.b;
        }
        p066w8.d.c(dVarF, new ActionCreate[]{c1736g3J.e(listK, n, sortType, ((LocationState) photoMapListFragment.H().getStore().b()).getLatlng())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(PhotoMapListFragment photoMapListFragment, N1 mapMode) {
        C1346t.f(mapMode, "mapMode");
        if (mapMode != N1.LIST) {
            P1.d.a(photoMapListFragment).R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(PhotoMapListFragment photoMapListFragment) {
        p066w8.d.c(photoMapListFragment.F(), new ActionCreate[]{photoMapListFragment.J().c(N1.FULL_MAP)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(PhotoMapListFragment photoMapListFragment) {
        p066w8.d.c(photoMapListFragment.F(), new ActionCreate[]{photoMapListFragment.J().d()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(PhotoMapListFragment photoMapListFragment, g8.a aVar) {
        photoMapListFragment.D().z.getPhotoMapListAdapter().v(aVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final Z5 D() {
        Z5 z5 = this.binding;
        if (z5 != null) {
            return z5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d F() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U G() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper H() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final C1736g3 J() {
        C1736g3 c1736g3 = this.sharedActionCreator;
        if (c1736g3 != null) {
            return c1736g3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoMapScreenStore K() {
        PhotoMapScreenStore photoMapScreenStore = this.sharedStore;
        if (photoMapScreenStore != null) {
            return photoMapScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public final void X(Z5 z5) {
        C1346t.f(z5, "<set-?>");
        this.binding = z5;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<List<P7.a>> liveDataL = K().L();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataL, viewLifecycleOwner, new l() { // from class: fa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.M(this.a, (List) obj);
            }
        });
        LiveData<List<P7.a>> liveDataR = K().R();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataR, viewLifecycleOwner2, new l() { // from class: fa.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.N(this.a, (List) obj);
            }
        });
        LiveData<g> liveDataS = K().S();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataS, viewLifecycleOwner3, new l() { // from class: fa.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.O(this.a, (g) obj);
            }
        });
        LiveData<N1> liveDataN = K().N();
        m viewLifecycleOwner4 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataN, viewLifecycleOwner4, new l() { // from class: fa.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.P(this.a, (N1) obj);
            }
        });
        U7.G.a(this, new Ka.a() { // from class: fa.e
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapListFragment.Q(this.a);
            }
        });
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        p066w8.d.c(F(), new ActionCreate[]{J().d()}, null, null, 6, null);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        X((Z5) androidx.databinding.f.e(inflater, R.layout.fragment_photo_map_list, container, false));
        ImageButton buttonSortMenu = D().w;
        C1346t.e(buttonSortMenu, "buttonSortMenu");
        buttonSortMenu.setOnClickListener(new a());
        LocationTabLayoutView layoutTab = D().y;
        C1346t.e(layoutTab, "layoutTab");
        layoutTab.d(new b());
        D().A.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: fa.h
            public final void onRefresh() {
                PhotoMapListFragment.R(this.a);
            }
        });
        LocationTabLayoutView locationTabLayoutView = D().y;
        Enum r3 = (N) K().O().e();
        if (r3 == null) {
            r3 = N.b;
        }
        TabLayout.g gVarX = locationTabLayoutView.x(r3.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
        D().z.r(new d());
        G().w1("Onlinephoto_PhotoSpotList");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.A1);
        return D().o();
    }

    public void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = H().getStore().g.f(new C0());
        final l lVar = new l() { // from class: fa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.S(this.a, (a) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: fa.g
            @Override // Xb.b
            public final void a(Object obj) {
                PhotoMapListFragment.V(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }

    public void onStop() {
        super/*androidx.fragment.app.Fragment*/.onStop();
        LinearLayoutManager layoutManager = D().z.getLayoutManager();
        ic.b bVar = null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        int iE2 = linearLayoutManager != null ? linearLayoutManager.e2() : 0;
        ScrollOutTabBehavior.Companion companion = ScrollOutTabBehavior.INSTANCE;
        FrameLayout container = D().x;
        C1346t.e(container, "container");
        p066w8.d.c(F(), new ActionCreate[]{J().j(new q<>(Integer.valueOf(iE2), Boolean.valueOf(companion.a(container).getIsTabVisible())))}, null, null, 6, null);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar = bVar2;
        }
        bVar.d();
    }
}
