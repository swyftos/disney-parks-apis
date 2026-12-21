package jp.tokyodisneyresort.portalapp.ui.main.list;

import C8.C0758q;
import L7.N;
import X8.ShowDialogEvent;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$array;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.di.modules.C3864w2;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.ListModeStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.behaviors.ScrollOutTabBehavior;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.U;
import p256t7.R1;
import p296w8.V0;
import p337za.G;

/* JADX INFO: compiled from: ListModeView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u0010;\u001a\b\u0012\u0004\u0012\u000203028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b4\u00105\u0012\u0004\b:\u0010\u0016\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010S\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010V\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010V\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010V\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010V\u001a\u0004\bp\u0010qR(\u0010z\u001a\b\u0012\u0004\u0012\u00020T0s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0011\u0010}\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/ListModeView;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroidx/lifecycle/l;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LL7/N;", "parkType", "Lza/G;", "y0", "(LL7/N;)V", "Lsa/h;", "selectedTab", "A0", "(Lsa/h;)V", "w0", "onResume", "()V", "onPause", "z0", "tab", "x0", "(Lsa/h;)LL7/N;", "T0", "(Lsa/h;LL7/N;)V", "Lic/b;", "z", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "A", "Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "getStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/ListModeStoreWrapper;)V", "storeWrapper", "Lw8/V0;", "B", "Lw8/V0;", "getActionCreator", "()Lw8/V0;", "setActionCreator", "(Lw8/V0;)V", "actionCreator", "Lv8/r;", "LC8/q;", "C", "Lv8/r;", "getAsyncDispatcher", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "D", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "E", "Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "getFilterStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;", "setFilterStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/FilterStoreWrapper;)V", "filterStoreWrapper", "Ls7/U;", "F", "Ls7/U;", "getGaTracker", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Landroid/widget/FrameLayout;", "G", "Lza/k;", "getContainer", "()Landroid/widget/FrameLayout;", "container", "Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "H", "getTabLayout", "()Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "tabLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "I", "getTabContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "tabContent", "Ljp/tokyodisneyresort/portalapp/ui/main/list/FacilityRecyclerView;", "J", "getFacilityRecyclerView", "()Ljp/tokyodisneyresort/portalapp/ui/main/list/FacilityRecyclerView;", "facilityRecyclerView", "Landroid/widget/ImageButton;", "V", "getSortMenuButton", "()Landroid/widget/ImageButton;", "sortMenuButton", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "W", "getRefresh", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "refresh", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "i0", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "getScrollOutTabBehavior", "()Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;", "setScrollOutTabBehavior", "(Ljp/tokyodisneyresort/portalapp/ui/behaviors/ScrollOutTabBehavior;)V", "scrollOutTabBehavior", "getCurrentPark", "()LL7/N;", "currentPark", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListModeView extends CoordinatorLayout implements InterfaceC2339l {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public ListModeStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public V0 actionCreator;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.r<C0758q> asyncDispatcher;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public FilterStoreWrapper filterStoreWrapper;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final p337za.k container;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final p337za.k tabLayout;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final p337za.k tabContent;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final p337za.k facilityRecyclerView;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final p337za.k sortMenuButton;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final p337za.k refresh;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private ScrollOutTabBehavior<FrameLayout> scrollOutTabBehavior;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: compiled from: ListModeView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Ka.l<p246sa.g, G> {
        a() {
        }

        public final void a(p246sa.g sortType) {
            C4448t.f(sortType, "sortType");
            p283v8.r.g(ListModeView.this.getAsyncDispatcher(), new Ka.a[]{ListModeView.this.getActionCreator().x(ListModeView.this.getStoreWrapper().getStore().b().getSelectedTab(), sortType), ListModeView.this.getActionCreator().i()}, null, null, 6, null);
        }

        @Override // Ka.l
        public /* bridge */ /* synthetic */ G invoke(p246sa.g gVar) {
            a(gVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: ListModeView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44556b;

        static {
            int[] iArr = new int[p217q7.a.values().length];
            try {
                iArr[p217q7.a.SUCCEEDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f44555a = iArr;
            int[] iArr2 = new int[p246sa.h.values().length];
            try {
                iArr2[p246sa.h.f51669f.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[p246sa.h.f51668e.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[p246sa.h.f51670g.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p246sa.h.f51666c.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p246sa.h.f51667d.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            f44556b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/list/ListModeView$c", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements TabLayout.d {
        public c() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            p283v8.r.g(ListModeView.this.getAsyncDispatcher(), new Ka.a[]{ListModeView.this.getActionCreator().n(N.values()[tab.g()]), ListModeView.this.getActionCreator().i()}, null, null, 6, null);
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

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C cA = C.INSTANCE.a((int) ListModeView.this.getTabContent().getY(), ListModeView.this.getStoreWrapper().getStore().b().c(), ListModeView.this.getStoreWrapper().getStore().b().getSelectedSortTypes().c(ListModeView.this.getStoreWrapper().getStore().b().getSelectedTab()));
            cA.f0(ListModeView.this.new a());
            W8.a.f12775a.b(new ShowDialogEvent(cA, "SortMenuDialogFragment"));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListModeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(ListModeView listModeView, p246sa.h hVar) {
        if (listModeView.getFacilityRecyclerView().getInlineAdapter().getTab() != hVar) {
            int i10 = hVar == null ? -1 : b.f44556b[hVar.ordinal()];
            int i11 = (i10 == 1 || i10 == 2 || i10 == 3) ? R$array.tab_all_location : R$array.tab_location;
            LocationTabLayoutView tabLayout = listModeView.getTabLayout();
            C4448t.c(hVar);
            tabLayout.T(i11, listModeView.x0(hVar).ordinal());
            listModeView.getFacilityRecyclerView().getInlineAdapter().x(listModeView.getStoreWrapper().getStore().b().getSelectedSortTypes().c(hVar));
            listModeView.getFacilityRecyclerView().getInlineAdapter().y(hVar);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(ListModeView listModeView, PerTabSortTypes perTabSortTypes) {
        listModeView.getFacilityRecyclerView().getInlineAdapter().x(perTabSortTypes.c(listModeView.getStoreWrapper().getStore().b().getSelectedTab()));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(ListModeView listModeView, List list) {
        listModeView.getFacilityRecyclerView().getInlineAdapter().v(list);
        listModeView.getFacilityRecyclerView().getDecor().h();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(ListModeView listModeView, OpenState openState) {
        listModeView.getFacilityRecyclerView().getInlineAdapter().w(openState);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean J0(ListModeView listModeView, N n10) {
        return Boolean.valueOf((n10 == null || n10 == N.TDR || listModeView.getStoreWrapper().getStore().b().getLocationPark() == n10) ? false : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K0(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(ListModeView listModeView, N n10) {
        C4448t.c(n10);
        listModeView.z0(n10);
        p283v8.r.g(listModeView.getAsyncDispatcher(), new Ka.a[]{listModeView.getActionCreator().t(n10)}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N0(ListModeView listModeView, p217q7.a aVar) {
        if ((aVar == null ? -1 : b.f44555a[aVar.ordinal()]) == 1) {
            listModeView.getRefresh().setRefreshing(false);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P0(ListModeView listModeView, N n10) {
        return Boolean.valueOf(listModeView.x0(listModeView.getStoreWrapper().getStore().b().getSelectedTab()) != n10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q0(Ka.l lVar, Object obj) {
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R0(ListModeView listModeView, N n10) {
        p246sa.h selectedTab = listModeView.getStoreWrapper().getStore().b().getSelectedTab();
        C4448t.c(n10);
        listModeView.T0(selectedTab, n10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void T0(p246sa.h tab, N parkType) {
        int i10 = b.f44556b[tab.ordinal()];
        if (i10 == 1) {
            p230r7.g.f51057a.U0(parkType);
            return;
        }
        if (i10 == 2) {
            p230r7.g.f51057a.V0(parkType);
            return;
        }
        if (i10 == 3) {
            p230r7.g.f51057a.W0(parkType);
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            p230r7.g.f51057a.Y0(parkType);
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
    public static final void u0(ListModeView listModeView) {
        boolean isInPark = listModeView.getLocationStoreWrapper().getStore().b().getIsInPark();
        OpenState openState = listModeView.getLocationStoreWrapper().getStore().b().getOpenState();
        p246sa.h selectedTab = listModeView.getStoreWrapper().getStore().b().getSelectedTab();
        p283v8.r.g(listModeView.getAsyncDispatcher(), new Ka.a[]{listModeView.getActionCreator().l(listModeView.getLocationStoreWrapper().getStore().b().getLatlng(), p246sa.g.INSTANCE.a(selectedTab, isInPark, openState)), listModeView.getActionCreator().i()}, null, null, 6, null);
    }

    private final N x0(p246sa.h tab) {
        int i10 = b.f44556b[tab.ordinal()];
        if (i10 == 1) {
            return p230r7.g.f51057a.A();
        }
        if (i10 == 2) {
            return p230r7.g.f51057a.B();
        }
        if (i10 == 3) {
            return p230r7.g.f51057a.C();
        }
        if (i10 == 4 || i10 == 5) {
            return p230r7.g.f51057a.E();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void z0(N parkType) {
        p230r7.g gVar = p230r7.g.f51057a;
        gVar.Y0(parkType);
        gVar.V0(parkType);
        gVar.U0(parkType);
        gVar.W0(parkType);
        gVar.X0(parkType);
        TabLayout.g gVarX = getTabLayout().x(parkType.ordinal());
        if (gVarX != null) {
            gVarX.l();
        }
    }

    public final void A0(p246sa.h selectedTab) {
        C4448t.f(selectedTab, "selectedTab");
        boolean isInPark = getLocationStoreWrapper().getStore().b().getIsInPark();
        OpenState openState = getLocationStoreWrapper().getStore().b().getOpenState();
        p283v8.r.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().v(x0(selectedTab), selectedTab, p246sa.g.INSTANCE.a(selectedTab, isInPark, openState), getLocationStoreWrapper().getStore().b().getLatlng()), getActionCreator().r(getFilterStoreWrapper().getStore().b().getFilterPredicators().c(selectedTab)), getActionCreator().p(), getActionCreator().i()}, null, null, 6, null);
        getGaTracker().y0(selectedTab);
        C4877d c4877d = C4877d.f51552a;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        c4877d.n(context, selectedTab);
    }

    public final V0 getActionCreator() {
        V0 v10 = this.actionCreator;
        if (v10 != null) {
            return v10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final p283v8.r<C0758q> getAsyncDispatcher() {
        p283v8.r<C0758q> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final N getCurrentPark() {
        N selectedPark = getStoreWrapper().getStore().b().getSelectedPark();
        return selectedPark == null ? N.TDL : selectedPark;
    }

    public final FilterStoreWrapper getFilterStoreWrapper() {
        FilterStoreWrapper filterStoreWrapper = this.filterStoreWrapper;
        if (filterStoreWrapper != null) {
            return filterStoreWrapper;
        }
        C4448t.w("filterStoreWrapper");
        return null;
    }

    public final U getGaTracker() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper getLocationStoreWrapper() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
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
        C4448t.w("storeWrapper");
        return null;
    }

    @androidx.p013lifecycle.v(AbstractC2335h.a.ON_PAUSE)
    public final void onPause() {
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        super.onDetachedFromWindow();
    }

    @androidx.p013lifecycle.v(AbstractC2335h.a.ON_RESUME)
    public final void onResume() {
        ic.b bVar = new ic.b();
        this.compositeSubscription = bVar;
        Tb.c<R> cVarF = getStoreWrapper().getStore().f1322b.f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.N0(this.f44591a, (p217q7.a) obj);
            }
        };
        Tb.h hVarV = cVarF.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.c
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.O0(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.compositeSubscription;
        ic.b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("compositeSubscription");
            bVar2 = null;
        }
        hc.a<N> aVar = getStoreWrapper().getStore().f1325e;
        final Ka.l lVar2 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.P0(this.f44583a, (N) obj);
            }
        };
        Tb.c<R> cVarF2 = aVar.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.e
            @Override // Xb.d
            public final Object a(Object obj) {
                return ListModeView.Q0(lVar2, obj);
            }
        }).f(new E0());
        final Ka.l lVar3 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.R0(this.f44585a, (N) obj);
            }
        };
        Tb.h hVarV2 = cVarF2.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.g
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.S0(lVar3, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        ic.b bVar4 = this.compositeSubscription;
        if (bVar4 == null) {
            C4448t.w("compositeSubscription");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = getStoreWrapper().getStore().f1326f.f(new E0());
        final Ka.l lVar4 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.B0(this.f44587a, (p246sa.h) obj);
            }
        };
        Tb.h hVarV3 = cVarF3.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.i
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.C0(lVar4, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        ic.b bVar5 = this.compositeSubscription;
        if (bVar5 == null) {
            C4448t.w("compositeSubscription");
            bVar5 = null;
        }
        Tb.c<R> cVarF4 = getStoreWrapper().getStore().f1327g.f(new E0());
        final Ka.l lVar5 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.D0(this.f44589a, (PerTabSortTypes) obj);
            }
        };
        Tb.h hVarV4 = cVarF4.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.k
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.E0(lVar5, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        ic.b bVar6 = this.compositeSubscription;
        if (bVar6 == null) {
            C4448t.w("compositeSubscription");
            bVar6 = null;
        }
        Tb.c<R> cVarF5 = getStoreWrapper().getStore().f1329i.f(new E0());
        final Ka.l lVar6 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.F0(this.f44592a, (List) obj);
            }
        };
        Tb.h hVarV5 = cVarF5.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.n
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.G0(lVar6, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar6, hVarV5);
        ic.b bVar7 = this.compositeSubscription;
        if (bVar7 == null) {
            C4448t.w("compositeSubscription");
            bVar7 = null;
        }
        Tb.c<R> cVarF6 = getLocationStoreWrapper().getStore().f1365g.f(new E0());
        final Ka.l lVar7 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.H0(this.f44594a, (OpenState) obj);
            }
        };
        Tb.h hVarV6 = cVarF6.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.p
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.I0(lVar7, obj);
            }
        });
        C4448t.e(hVarV6, "subscribe(...)");
        dc.b.a(bVar7, hVarV6);
        ic.b bVar8 = this.compositeSubscription;
        if (bVar8 == null) {
            C4448t.w("compositeSubscription");
        } else {
            bVar3 = bVar8;
        }
        hc.a<N> aVar2 = getLocationStoreWrapper().getStore().f1363e;
        final Ka.l lVar8 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.J0(this.f44596a, (N) obj);
            }
        };
        Tb.c<R> cVarF7 = aVar2.k(new Xb.d() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.r
            @Override // Xb.d
            public final Object a(Object obj) {
                return ListModeView.K0(lVar8, obj);
            }
        }).f(new E0());
        final Ka.l lVar9 = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ListModeView.L0(this.f44598a, (N) obj);
            }
        };
        Tb.h hVarV7 = cVarF7.v(new Xb.b() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.t
            @Override // Xb.b
            public final void a(Object obj) {
                ListModeView.M0(lVar9, obj);
            }
        });
        C4448t.e(hVarV7, "subscribe(...)");
        dc.b.a(bVar3, hVarV7);
    }

    public final void setActionCreator(V0 v10) {
        C4448t.f(v10, "<set-?>");
        this.actionCreator = v10;
    }

    public final void setAsyncDispatcher(p283v8.r<C0758q> rVar) {
        C4448t.f(rVar, "<set-?>");
        this.asyncDispatcher = rVar;
    }

    public final void setFilterStoreWrapper(FilterStoreWrapper filterStoreWrapper) {
        C4448t.f(filterStoreWrapper, "<set-?>");
        this.filterStoreWrapper = filterStoreWrapper;
    }

    public final void setGaTracker(U u10) {
        C4448t.f(u10, "<set-?>");
        this.gaTracker = u10;
    }

    public final void setLocationStoreWrapper(LocationStoreWrapper locationStoreWrapper) {
        C4448t.f(locationStoreWrapper, "<set-?>");
        this.locationStoreWrapper = locationStoreWrapper;
    }

    public final void setScrollOutTabBehavior(ScrollOutTabBehavior<FrameLayout> scrollOutTabBehavior) {
        C4448t.f(scrollOutTabBehavior, "<set-?>");
        this.scrollOutTabBehavior = scrollOutTabBehavior;
    }

    public final void setStoreWrapper(ListModeStoreWrapper listModeStoreWrapper) {
        C4448t.f(listModeStoreWrapper, "<set-?>");
        this.storeWrapper = listModeStoreWrapper;
    }

    public final void w0(p246sa.h selectedTab) {
        C4448t.f(selectedTab, "selectedTab");
        if (getStoreWrapper().getStore().b().getSelectedTab() == selectedTab) {
            return;
        }
        boolean isInPark = getLocationStoreWrapper().getStore().b().getIsInPark();
        OpenState openState = getLocationStoreWrapper().getStore().b().getOpenState();
        p283v8.r.g(getAsyncDispatcher(), new Ka.a[]{getActionCreator().v(x0(selectedTab), selectedTab, p246sa.g.INSTANCE.a(selectedTab, isInPark, openState), getLocationStoreWrapper().getStore().b().getLatlng()), getActionCreator().r(getFilterStoreWrapper().getStore().b().getFilterPredicators().c(selectedTab))}, null, null, 6, null);
        if (getVisibility() == 0) {
            getGaTracker().y0(selectedTab);
            C4877d c4877d = C4877d.f51552a;
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            c4877d.n(context, selectedTab);
        }
    }

    public final void y0(N parkType) {
        C4448t.f(parkType, "parkType");
        z0(parkType);
        getTabLayout().d(new c());
    }

    public /* synthetic */ ListModeView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListModeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.container = C4382l.e(this, R$id.container);
        this.tabLayout = C4382l.e(this, R$id.tab_layout);
        this.tabContent = C4382l.e(this, R$id.tab_content_layout);
        this.facilityRecyclerView = C4382l.e(this, R$id.facility_recycler_view);
        this.sortMenuButton = C4382l.e(this, R$id.button_sort_menu);
        this.refresh = C4382l.e(this, R$id.refresh);
        p269u7.a.INSTANCE.a(context).l(new C3864w2()).a(this);
        R1.D(LayoutInflater.from(context), this, true);
        getSortMenuButton().setOnClickListener(new d());
        getRefresh().setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.b
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void onRefresh() {
                ListModeView.u0(this.f44581a);
            }
        });
        this.scrollOutTabBehavior = ScrollOutTabBehavior.INSTANCE.a(getContainer());
    }

    public static /* synthetic */ void getAsyncDispatcher$annotations() {
    }
}
