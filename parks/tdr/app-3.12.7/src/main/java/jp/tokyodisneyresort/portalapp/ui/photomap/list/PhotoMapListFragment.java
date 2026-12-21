package jp.tokyodisneyresort.portalapp.ui.photomap.list;

import Ka.l;
import L7.N;
import Tb.h;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.main.list.C;
import jp.tokyodisneyresort.portalapp.ui.photomap.list.PhotoMapListFragment;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p180n9.O1;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p246sa.g;
import p256t7.X5;
import p283v8.ActionCreate;
import p296w8.G3;
import p311xa.A0;
import p311xa.H;
import p337za.G;
import p337za.q;

/* JADX INFO: compiled from: PhotoMapListFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006O"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photomap/list/PhotoMapListFragment;", "La7/b;", "<init>", "()V", "", "isInPark", "Lf8/a;", "openState", "", "Lsa/g;", "J", "(ZLf8/a;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "onStart", "onStop", "Lt7/X5;", "b", "Lt7/X5;", "D", "()Lt7/X5;", "V", "(Lt7/X5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "E", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "I", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoMapScreenStore;)V", "sharedStore", "Lw8/G3;", "e", "Lw8/G3;", "H", "()Lw8/G3;", "setSharedActionCreator", "(Lw8/G3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "F", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lic/b;", "g", "Lic/b;", "subscriptions", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "h", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "G", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoMapListFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public X5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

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
    private ic.b subscriptions;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int y10 = ((int) PhotoMapListFragment.this.D().f53043y.getY()) + PhotoMapListFragment.this.getResources().getDimensionPixelSize(R$dimen.common_tool_bar_height) + PhotoMapListFragment.this.D().f53043y.getHeight();
            PhotoMapListFragment photoMapListFragment = PhotoMapListFragment.this;
            List<? extends g> listJ = photoMapListFragment.J(photoMapListFragment.G().getStore().b().getIsInPark(), PhotoMapListFragment.this.G().getStore().b().getOpenState());
            g gVarE = PhotoMapListFragment.this.I().S().e();
            if (gVarE == null) {
                gVarE = g.f51656f;
            }
            C cA = C.INSTANCE.a(y10, listJ, gVarE);
            cA.f0(PhotoMapListFragment.this.new c());
            W8.a.f12775a.b(new ShowDialogEvent(cA, "SortMenuDialogFragment"));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/list/PhotoMapListFragment$b", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements TabLayout.d {
        public b() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            p283v8.d dVarE = PhotoMapListFragment.this.E();
            G3 g3H = PhotoMapListFragment.this.H();
            List<M7.a> listE = PhotoMapListFragment.this.I().L().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            N n10 = N.values()[tab.g()];
            g gVarE = PhotoMapListFragment.this.I().S().e();
            if (gVarE == null) {
                gVarE = g.f51656f;
            }
            p283v8.d.c(dVarE, new ActionCreate[]{g3H.e(listE, n10, gVarE, PhotoMapListFragment.this.G().getStore().b().getLatlng()), PhotoMapListFragment.this.H().h(N.values()[tab.g()])}, null, null, 6, null);
            p230r7.g.f51057a.X0(N.values()[tab.g()]);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: PhotoMapListFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements l<g, G> {
        c() {
        }

        public final void a(g sortType) {
            C4448t.f(sortType, "sortType");
            p283v8.d.c(PhotoMapListFragment.this.E(), new ActionCreate[]{PhotoMapListFragment.this.H().i(sortType)}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(g gVar) {
            a(gVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: PhotoMapListFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photomap/list/PhotoMapListFragment$d", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "Lza/G;", "b", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends RecyclerView.u {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int dx, int dy) {
            C4448t.f(recyclerView, "recyclerView");
            super.b(recyclerView, dx, dy);
            q<Integer, Boolean> qVarE = PhotoMapListFragment.this.I().Q().e();
            if (qVarE != null) {
                PhotoMapListFragment photoMapListFragment = PhotoMapListFragment.this;
                if (qVarE.b().booleanValue()) {
                    ScrollOutTabBehavior.Companion companion = ScrollOutTabBehavior.INSTANCE;
                    FrameLayout container = photoMapListFragment.D().f53042x;
                    C4448t.e(container, "container");
                    companion.a(container).O();
                } else {
                    ScrollOutTabBehavior.Companion companion2 = ScrollOutTabBehavior.INSTANCE;
                    FrameLayout container2 = photoMapListFragment.D().f53042x;
                    C4448t.e(container2, "container");
                    companion2.a(container2).R();
                }
                p283v8.d.c(photoMapListFragment.E(), new ActionCreate[]{photoMapListFragment.H().j(null)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<g> J(boolean isInPark, OpenState openState) {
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
    public static final G K(PhotoMapListFragment photoMapListFragment, List snapPhotoFacilities) {
        C4448t.f(snapPhotoFacilities, "snapPhotoFacilities");
        photoMapListFragment.D().f53040A.setRefreshing(false);
        p283v8.d dVarE = photoMapListFragment.E();
        G3 g3H = photoMapListFragment.H();
        N n10 = N.values()[photoMapListFragment.D().f53043y.getSelectedTabPosition()];
        g gVarE = photoMapListFragment.I().S().e();
        if (gVarE == null) {
            gVarE = g.f51656f;
        }
        p283v8.d.c(dVarE, new ActionCreate[]{g3H.e(snapPhotoFacilities, n10, gVarE, photoMapListFragment.G().getStore().b().getLatlng())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(PhotoMapListFragment photoMapListFragment, List snapPhotoListData) {
        C4448t.f(snapPhotoListData, "snapPhotoListData");
        photoMapListFragment.D().f53044z.getPhotoMapListAdapter().u(snapPhotoListData);
        jp.tokyodisneyresort.portalapp.ui.photomap.list.a photoMapListAdapter = photoMapListFragment.D().f53044z.getPhotoMapListAdapter();
        g gVarE = photoMapListFragment.I().S().e();
        if (gVarE == null) {
            gVarE = g.f51656f;
        }
        photoMapListAdapter.w(gVarE);
        photoMapListFragment.D().f53044z.getDecor().h();
        photoMapListFragment.D().f53044z.invalidate();
        q<Integer, Boolean> qVarE = photoMapListFragment.I().Q().e();
        if (qVarE != null) {
            int iIntValue = qVarE.a().intValue();
            RecyclerView.p layoutManager = photoMapListFragment.D().f53044z.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.G1(iIntValue);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(PhotoMapListFragment photoMapListFragment, g sortType) {
        C4448t.f(sortType, "sortType");
        p283v8.d dVarE = photoMapListFragment.E();
        G3 g3H = photoMapListFragment.H();
        List<M7.a> listE = photoMapListFragment.I().L().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        N nE = photoMapListFragment.I().O().e();
        if (nE == null) {
            nE = N.TDL;
        }
        p283v8.d.c(dVarE, new ActionCreate[]{g3H.e(listE, nE, sortType, photoMapListFragment.G().getStore().b().getLatlng())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(PhotoMapListFragment photoMapListFragment, O1 mapMode) {
        C4448t.f(mapMode, "mapMode");
        if (mapMode != O1.LIST) {
            O1.d.a(photoMapListFragment).R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(PhotoMapListFragment photoMapListFragment) {
        p283v8.d.c(photoMapListFragment.E(), new ActionCreate[]{photoMapListFragment.H().c(O1.FULL_MAP)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(PhotoMapListFragment photoMapListFragment) {
        p283v8.d.c(photoMapListFragment.E(), new ActionCreate[]{photoMapListFragment.H().d()}, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(PhotoMapListFragment photoMapListFragment, OpenState openState) {
        photoMapListFragment.D().f53044z.getPhotoMapListAdapter().v(openState);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final X5 D() {
        X5 x10 = this.binding;
        if (x10 != null) {
            return x10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d E() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U F() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper G() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final G3 H() {
        G3 g10 = this.sharedActionCreator;
        if (g10 != null) {
            return g10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoMapScreenStore I() {
        PhotoMapScreenStore photoMapScreenStore = this.sharedStore;
        if (photoMapScreenStore != null) {
            return photoMapScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void V(X5 x10) {
        C4448t.f(x10, "<set-?>");
        this.binding = x10;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<List<M7.a>> liveDataL = I().L();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataL, viewLifecycleOwner, new l() { // from class: ea.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.K(this.f33149a, (List) obj);
            }
        });
        LiveData<List<M7.a>> liveDataR = I().R();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataR, viewLifecycleOwner2, new l() { // from class: ea.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.L(this.f33150a, (List) obj);
            }
        });
        LiveData<g> liveDataS = I().S();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataS, viewLifecycleOwner3, new l() { // from class: ea.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.M(this.f33151a, (g) obj);
            }
        });
        LiveData<O1> liveDataN = I().N();
        InterfaceC2340m viewLifecycleOwner4 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        A0.z(liveDataN, viewLifecycleOwner4, new l() { // from class: ea.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.N(this.f33152a, (O1) obj);
            }
        });
        H.a(this, new Ka.a() { // from class: ea.e
            @Override // Ka.a
            public final Object invoke() {
                return PhotoMapListFragment.O(this.f33153a);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p283v8.d.c(E(), new ActionCreate[]{H().d()}, null, null, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        V((X5) f.e(inflater, R$layout.fragment_photo_map_list, container, false));
        ImageButton buttonSortMenu = D().f53041w;
        C4448t.e(buttonSortMenu, "buttonSortMenu");
        buttonSortMenu.setOnClickListener(new a());
        LocationTabLayoutView layoutTab = D().f53043y;
        C4448t.e(layoutTab, "layoutTab");
        layoutTab.d(new b());
        D().f53040A.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: ea.h
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                PhotoMapListFragment.Q(this.f33156a);
            }
        });
        LocationTabLayoutView locationTabLayoutView = D().f53043y;
        N nE = I().O().e();
        if (nE == null) {
            nE = N.TDL;
        }
        TabLayout.g gVarX = locationTabLayoutView.x(nE.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
        D().f53044z.s(new d());
        U.x1(F(), "Onlinephoto_PhotoSpotList", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_MAP_LIST);
        return D().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = G().getStore().f1365g.f(new E0());
        final l lVar = new l() { // from class: ea.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PhotoMapListFragment.R(this.f33154a, (OpenState) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: ea.g
            @Override // Xb.b
            public final void a(Object obj) {
                PhotoMapListFragment.T(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        RecyclerView.p layoutManager = D().f53044z.getLayoutManager();
        ic.b bVar = null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iE2 = linearLayoutManager != null ? linearLayoutManager.e2() : 0;
        ScrollOutTabBehavior.Companion companion = ScrollOutTabBehavior.INSTANCE;
        FrameLayout container = D().f53042x;
        C4448t.e(container, "container");
        p283v8.d.c(E(), new ActionCreate[]{H().j(new q<>(Integer.valueOf(iE2), Boolean.valueOf(companion.a(container).getIsTabVisible())))}, null, null, 6, null);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar = bVar2;
        }
        bVar.d();
    }
}
