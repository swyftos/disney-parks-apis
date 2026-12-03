package jp.tokyodisneyresort.portalapp.ui.main.list;

import D8.C0313o;
import D8.C0315q;
import D8.LocationState;
import O7.N;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.di.modules.u2;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p070x8.R0;
import p079za.G;
import w7.U;
import x7.T1;

/* JADX INFO: compiled from: ListModeView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u0010;\u001a\b\u0012\u0004\u0012\u000203028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b4\u00105\u0012\u0004\b:\u0010\u0016\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010V\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010V\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010V\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010V\u001a\u0004\bp\u0010qR(\u0010z\u001a\b\u0012\u0004\u0012\u00020T0s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0011\u0010}\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/ListModeView;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroidx/lifecycle/l;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LO7/N;", "parkType", "Lza/G;", "x0", "(LO7/N;)V", "Lta/h;", "selectedTab", "z0", "(Lta/h;)V", "v0", "onResume", "()V", "onPause", "y0", "tab", "w0", "(Lta/h;)LO7/N;", "T0", "(Lta/h;LO7/N;)V", "Lic/b;", "z", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "A", "Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "getStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;)V", "storeWrapper", "Lx8/R0;", "B", "Lx8/R0;", "getActionCreator", "()Lx8/R0;", "setActionCreator", "(Lx8/R0;)V", "actionCreator", "Lw8/q;", "LD8/q;", "C", "Lw8/q;", "getAsyncDispatcher", "()Lw8/q;", "setAsyncDispatcher", "(Lw8/q;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "D", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "E", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "getFilterStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "setFilterStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)V", "filterStoreWrapper", "Lw7/U;", "F", "Lw7/U;", "getGaTracker", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Landroid/widget/FrameLayout;", "G", "Lza/k;", "getContainer", "()Landroid/widget/FrameLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "H", "getTabLayout", "()Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "tabLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "I", "getTabContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "tabContent", "Ljp/tokyodisneyresort/portalapp/ui/main/list/FacilityRecyclerView;", "J", "getFacilityRecyclerView", "()Ljp/tokyodisneyresort/portalapp/ui/main/list/FacilityRecyclerView;", "facilityRecyclerView", "Landroid/widget/ImageButton;", "V", "getSortMenuButton", "()Landroid/widget/ImageButton;", "sortMenuButton", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "W", "getRefresh", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "refresh", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "i0", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "getScrollOutTabBehavior", "()Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "setScrollOutTabBehavior", "(Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;)V", "scrollOutTabBehavior", "getCurrentPark", "()LO7/N;", "currentPark", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ListModeView extends CoordinatorLayout implements androidx.lifecycle.l {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @o7.a
    public ListModeStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @o7.a
    public R0 actionCreator;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @o7.a
    public p066w8.q<C0315q> asyncDispatcher;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @o7.a
    public FilterStoreWrapper filterStoreWrapper;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final p079za.k container;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final p079za.k tabLayout;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final p079za.k tabContent;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final p079za.k facilityRecyclerView;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final p079za.k sortMenuButton;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final p079za.k refresh;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private ScrollOutTabBehavior<FrameLayout> scrollOutTabBehavior;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: compiled from: ListModeView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a implements Ka.l<p058ta.g, G> {
        a() {
        }

        public final void a(p058ta.g sortType) {
            C1346t.f(sortType, "sortType");
            p066w8.q.g(ListModeView.this.getAsyncDispatcher(), new Ka.a[]{ListModeView.this.getActionCreator().x(((C0315q) ListModeView.this.getStoreWrapper().getStore().b()).getSelectedTab(), sortType), ListModeView.this.getActionCreator().i()}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(p058ta.g gVar) {
            a(gVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: ListModeView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[u7.a.values().length];
            try {
                iArr[u7.a.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
            int[] iArr2 = new int[p058ta.h.values().length];
            try {
                iArr2[p058ta.h.f.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[p058ta.h.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[p058ta.h.g.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p058ta.h.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p058ta.h.d.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/list/ListModeView$c", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements TabLayout.d {
        public c() {
        }

        public void a(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            p066w8.q.g(ListModeView.this.getAsyncDispatcher(), new Ka.a[]{ListModeView.this.getActionCreator().n(N.values()[tab.g()]), ListModeView.this.getActionCreator().i()}, null, null, 6, null);
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C cA = C.INSTANCE.a((int) ListModeView.this.getTabContent().getY(), ((C0315q) ListModeView.this.getStoreWrapper().getStore().b()).c(), ((C0315q) ListModeView.this.getStoreWrapper().getStore().b()).getSelectedSortTypes().c(((C0315q) ListModeView.this.getStoreWrapper().getStore().b()).getSelectedTab()));
            cA.f0(ListModeView.this.new a());
            X8.a.a.b(new ShowDialogEvent(cA, "SortMenuDialogFragment"));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListModeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(ListModeView listModeView, p058ta.h hVar) {
        if (listModeView.getFacilityRecyclerView().getInlineAdapter().getTab() != hVar) {
            int i = hVar == null ? -1 : b.b[hVar.ordinal()];
            int i2 = (i == 1 || i == 2 || i == 3) ? R.array.tab_all_location : R.array.tab_location;
            LocationTabLayoutView tabLayout = listModeView.getTabLayout();
            C1346t.c(hVar);
            tabLayout.T(i2, listModeView.w0(hVar).ordinal());
            listModeView.getFacilityRecyclerView().getInlineAdapter().x(((C0315q) listModeView.getStoreWrapper().getStore().b()).getSelectedSortTypes().c(hVar));
            listModeView.getFacilityRecyclerView().getInlineAdapter().y(hVar);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(ListModeView listModeView, PerTabSortTypes perTabSortTypes) {
        listModeView.getFacilityRecyclerView().getInlineAdapter().x(perTabSortTypes.c(((C0315q) listModeView.getStoreWrapper().getStore().b()).getSelectedTab()));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(ListModeView listModeView, List list) {
        listModeView.getFacilityRecyclerView().getInlineAdapter().v(list);
        listModeView.getFacilityRecyclerView().getDecor().h();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(ListModeView listModeView, g8.a aVar) {
        listModeView.getFacilityRecyclerView().getInlineAdapter().w(aVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean J0(ListModeView listModeView, N n) {
        return Boolean.valueOf((n == null || n == N.d || ((C0315q) listModeView.getStoreWrapper().getStore().b()).getLocationPark() == n) ? false : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K0(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(ListModeView listModeView, N n) {
        C1346t.c(n);
        listModeView.y0(n);
        p066w8.q.g(listModeView.getAsyncDispatcher(), new Ka.a[]{listModeView.getActionCreator().t(n)}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(ListModeView listModeView, u7.a aVar) {
        if ((aVar == null ? -1 : b.a[aVar.ordinal()]) == 1) {
            listModeView.getRefresh().setRefreshing(false);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P0(ListModeView listModeView, N n) {
        return Boolean.valueOf(listModeView.w0(((C0315q) listModeView.getStoreWrapper().getStore().b()).getSelectedTab()) != n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q0(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(ListModeView listModeView, N n) {
        p058ta.h selectedTab = ((C0315q) listModeView.getStoreWrapper().getStore().b()).getSelectedTab();
        C1346t.c(n);
        listModeView.T0(selectedTab, n);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void T0(p058ta.h tab, N parkType) {
        int i = b.b[tab.ordinal()];
        if (i == 1) {
            v7.f.a.U0(parkType);
            return;
        }
        if (i == 2) {
            v7.f.a.V0(parkType);
            return;
        }
        if (i == 3) {
            v7.f.a.W0(parkType);
        } else {
            if (i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            v7.f.a.Y0(parkType);
        }
    }

    private final FrameLayout getContainer() {
        return (FrameLayout) this.container.getValue();
    }

    private final FacilityRecyclerView getFacilityRecyclerView() {
        return (FacilityRecyclerView) this.facilityRecyclerView.getValue();
    }

    private final SwipeRefreshLayout getRefresh() {
        return (SwipeRefreshLayout) this.refresh.getValue();
    }

    private final ImageButton getSortMenuButton() {
        return (ImageButton) this.sortMenuButton.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConstraintLayout getTabContent() {
        return (ConstraintLayout) this.tabContent.getValue();
    }

    private final LocationTabLayoutView getTabLayout() {
        return (LocationTabLayoutView) this.tabLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(ListModeView listModeView) {
        boolean isInPark = ((LocationState) listModeView.getLocationStoreWrapper().getStore().b()).getIsInPark();
        g8.a openState = ((LocationState) listModeView.getLocationStoreWrapper().getStore().b()).getOpenState();
        p058ta.h selectedTab = ((C0315q) listModeView.getStoreWrapper().getStore().b()).getSelectedTab();
        p066w8.q.g(listModeView.getAsyncDispatcher(), new Ka.a[]{listModeView.getActionCreator().l(((LocationState) listModeView.getLocationStoreWrapper().getStore().b()).getLatlng(), p058ta.g.INSTANCE.a(selectedTab, isInPark, openState)), listModeView.getActionCreator().i()}, null, null, 6, null);
    }

    private final N w0(p058ta.h tab) {
        int i = b.b[tab.ordinal()];
        if (i == 1) {
            return v7.f.a.A();
        }
        if (i == 2) {
            return v7.f.a.B();
        }
        if (i == 3) {
            return v7.f.a.C();
        }
        if (i == 4 || i == 5) {
            return v7.f.a.E();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void y0(N parkType) {
        v7.f fVar = v7.f.a;
        fVar.Y0(parkType);
        fVar.V0(parkType);
        fVar.U0(parkType);
        fVar.W0(parkType);
        fVar.X0(parkType);
        TabLayout.g gVarX = getTabLayout().x(parkType.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
    }

    public final R0 getActionCreator() {
        R0 r0 = this.actionCreator;
        if (r0 != null) {
            return r0;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final p066w8.q<C0315q> getAsyncDispatcher() {
        p066w8.q<C0315q> qVar = this.asyncDispatcher;
        if (qVar != null) {
            return qVar;
        }
        C1346t.w("asyncDispatcher");
        return null;
    }

    public final N getCurrentPark() {
        N selectedPark = ((C0315q) getStoreWrapper().getStore().b()).getSelectedPark();
        return selectedPark == null ? N.b : selectedPark;
    }

    public final FilterStoreWrapper getFilterStoreWrapper() {
        FilterStoreWrapper filterStoreWrapper = this.filterStoreWrapper;
        if (filterStoreWrapper != null) {
            return filterStoreWrapper;
        }
        C1346t.w("filterStoreWrapper");
        return null;
    }

    public final U getGaTracker() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper getLocationStoreWrapper() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final ScrollOutTabBehavior<FrameLayout> getScrollOutTabBehavior() {
        return this.scrollOutTabBehavior;
    }

    public final ListModeStoreWrapper getStoreWrapper() {
        ListModeStoreWrapper listModeStoreWrapper = this.storeWrapper;
        if (listModeStoreWrapper != null) {
            return listModeStoreWrapper;
        }
        C1346t.w("storeWrapper");
        return null;
    }

    @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_PAUSE)
    public final void onPause() {
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        super.onDetachedFromWindow();
    }

    @androidx.lifecycle.v(androidx.lifecycle.h.a.ON_RESUME)
    public final void onResume() {
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = getStoreWrapper().getStore().b.f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.N0(this.a, (u7.a) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.c
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.O0(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("compositeSubscription");
            bVar2 = null;
        }
        hc.a<N> aVar = getStoreWrapper().getStore().e;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.P0(this.a, (N) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.e
            @Override // Xb.d
            public final Object a(Object obj) {
                return ListModeView.Q0(lVar2, obj);
            }
        }).f(new C0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.R0(this.a, (N) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.g
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.S0(lVar3, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C1346t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = getStoreWrapper().getStore().f.f(new C0());
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.B0(this.a, (p058ta.h) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.i
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.C0(lVar4, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C1346t.w("compositeSubscription");
            bVar5 = null;
        }
        Tb.c<R> cVarF4 = getStoreWrapper().getStore().g.f(new C0());
        final Ka.l lVar5 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.D0(this.a, (PerTabSortTypes) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.k
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.E0(lVar5, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C1346t.w("compositeSubscription");
            bVar6 = null;
        }
        Tb.c<R> cVarF5 = getStoreWrapper().getStore().i.f(new C0());
        final Ka.l lVar6 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.F0(this.a, (List) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.n
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.G0(lVar6, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.compositeSubscription;
        if (bVar7 == null) {
            C1346t.w("compositeSubscription");
            bVar7 = null;
        }
        Tb.c<R> cVarF6 = getLocationStoreWrapper().getStore().g.f(new C0());
        final Ka.l lVar7 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.H0(this.a, (g8.a) obj);
            }
        };
        Tb.h hVarV6 = cVarF6.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.p
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.I0(lVar7, obj);
            }
        });
        C1346t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar7, hVarV6);
        ic.b bVar8 = this.compositeSubscription;
        if (bVar8 == null) {
            C1346t.w("compositeSubscription");
        } else {
            bVar3 = bVar8;
        }
        hc.a<N> aVar2 = getLocationStoreWrapper().getStore().e;
        final Ka.l lVar8 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.J0(this.a, (N) obj);
            }
        };
        Tb.c<R> cVarF7 = aVar2.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.r
            @Override // Xb.d
            public final Object a(Object obj) {
                return ListModeView.K0(lVar8, obj);
            }
        }).f(new C0());
        final Ka.l lVar9 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.L0(this.a, (N) obj);
            }
        };
        Tb.h hVarV7 = cVarF7.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.t
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.M0(lVar9, obj);
            }
        });
        C1346t.e(hVarV7, "subscribe(...)");
        dc.b.a(bVar3, hVarV7);
    }

    public final void setActionCreator(R0 r0) {
        C1346t.f(r0, "<set-?>");
        this.actionCreator = r0;
    }

    public final void setAsyncDispatcher(p066w8.q<C0315q> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.asyncDispatcher = qVar;
    }

    public final void setFilterStoreWrapper(FilterStoreWrapper filterStoreWrapper) {
        C1346t.f(filterStoreWrapper, "<set-?>");
        this.filterStoreWrapper = filterStoreWrapper;
    }

    public final void setGaTracker(U u) {
        C1346t.f(u, "<set-?>");
        this.gaTracker = u;
    }

    public final void setLocationStoreWrapper(LocationStoreWrapper locationStoreWrapper) {
        C1346t.f(locationStoreWrapper, "<set-?>");
        this.locationStoreWrapper = locationStoreWrapper;
    }

    public final void setScrollOutTabBehavior(ScrollOutTabBehavior<FrameLayout> scrollOutTabBehavior) {
        C1346t.f(scrollOutTabBehavior, "<set-?>");
        this.scrollOutTabBehavior = scrollOutTabBehavior;
    }

    public final void setStoreWrapper(ListModeStoreWrapper listModeStoreWrapper) {
        C1346t.f(listModeStoreWrapper, "<set-?>");
        this.storeWrapper = listModeStoreWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(p058ta.h selectedTab) {
        C1346t.f(selectedTab, "selectedTab");
        if (((C0315q) getStoreWrapper().getStore().b()).getSelectedTab() == selectedTab) {
            return;
        }
        boolean isInPark = ((LocationState) getLocationStoreWrapper().getStore().b()).getIsInPark();
        g8.a openState = ((LocationState) getLocationStoreWrapper().getStore().b()).getOpenState();
        p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().v(w0(selectedTab), selectedTab, p058ta.g.INSTANCE.a(selectedTab, isInPark, openState), ((LocationState) getLocationStoreWrapper().getStore().b()).getLatlng()), getActionCreator().r(((C0313o) getFilterStoreWrapper().getStore().b()).getFilterPredicators().c(selectedTab))}, null, null, 6, null);
        if (getVisibility() == 0) {
            getGaTracker().y0(selectedTab);
            w7.d dVar = w7.d.a;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            dVar.n(context, selectedTab);
        }
    }

    public final void x0(N parkType) {
        C1346t.f(parkType, "parkType");
        y0(parkType);
        getTabLayout().d(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(p058ta.h selectedTab) {
        C1346t.f(selectedTab, "selectedTab");
        boolean isInPark = ((LocationState) getLocationStoreWrapper().getStore().b()).getIsInPark();
        g8.a openState = ((LocationState) getLocationStoreWrapper().getStore().b()).getOpenState();
        p066w8.q.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().v(w0(selectedTab), selectedTab, p058ta.g.INSTANCE.a(selectedTab, isInPark, openState), ((LocationState) getLocationStoreWrapper().getStore().b()).getLatlng()), getActionCreator().r(((C0313o) getFilterStoreWrapper().getStore().b()).getFilterPredicators().c(selectedTab)), getActionCreator().p(), getActionCreator().i()}, null, null, 6, null);
        getGaTracker().y0(selectedTab);
        w7.d dVar = w7.d.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        dVar.n(context, selectedTab);
    }

    public /* synthetic */ ListModeView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListModeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.container = C1287j.e(this, R.id.container);
        this.tabLayout = C1287j.e(this, R.id.tab_layout);
        this.tabContent = C1287j.e(this, R.id.tab_content_layout);
        this.facilityRecyclerView = C1287j.e(this, R.id.facility_recycler_view);
        this.sortMenuButton = C1287j.e(this, R.id.button_sort_menu);
        this.refresh = C1287j.e(this, R.id.refresh);
        y7.a.a.a(context).m(new u2()).a(this);
        T1.D(LayoutInflater.from(context), this, true);
        getSortMenuButton().setOnClickListener(new d());
        getRefresh().setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.b
            public final void onRefresh() {
                ListModeView.t0(this.a);
            }
        });
        this.scrollOutTabBehavior = ScrollOutTabBehavior.INSTANCE.a(getContainer());
    }

    public static /* synthetic */ void getAsyncDispatcher$annotations() {
    }
}
