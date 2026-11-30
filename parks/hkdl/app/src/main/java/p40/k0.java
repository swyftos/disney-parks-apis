package p40;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import l60.TabMenuModel;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000Ã\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001^\b\u0007\u0018\u0000 h2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001iB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u001f\u0010#\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010(R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010O\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006j"}, d2 = {"Lp40/k0;", "Li40/b;", "", "Lu50/g;", "Lj60/c$c;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lr40/d;", "<init>", "()V", "", "L2", "H2", "M2", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "prevCategoryTabPosition", "newCategoryTabPosition", "Z1", "(II)V", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lb50/k;", "binding$delegate", "Ly40/d;", "E2", "()Lb50/k;", "binding", "Lt50/a;", "interestsAdapter", "Lt50/a;", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "tabsMenu", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "G2", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "setTabsMenu", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;)V", "Landroidx/recyclerview/widget/GridLayoutManager;", "mLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "Lj60/a;", "linearSmoothScroller", "Lj60/a;", "getLinearSmoothScroller", "()Lj60/a;", "K2", "(Lj60/a;)V", "Lj60/c;", "thresholdDetectionListener", "Lj60/c;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "isV1", "Z", "p40/k0$c", "menuRevealHideListener", "Lp40/k0$c;", "Ll40/e;", "interestsAnalytics", "Ll40/e;", "F2", "()Ll40/e;", "setInterestsAnalytics", "(Ll40/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterestsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestsFragment.kt\ncom/disney/wdpro/recommender/core/fragments/InterestsFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,560:1\n10468#2:561\n10890#2,2:562\n10892#2,3:571\n13216#2,3:592\n774#3:564\n865#3,2:565\n1563#3:567\n1634#3,3:568\n1869#3,2:574\n1563#3:576\n1634#3,3:577\n1869#3,2:580\n1563#3:582\n1634#3,3:583\n1869#3,2:586\n1563#3:588\n1634#3,3:589\n1374#3:595\n1460#3,5:596\n1573#3:601\n1604#3,4:602\n1563#3:606\n1634#3,3:607\n1563#3:610\n1634#3,3:611\n1563#3:614\n1634#3,3:615\n1374#3:618\n1460#3,5:619\n1878#3,3:624\n1#4:627\n*S KotlinDebug\n*F\n+ 1 InterestsFragment.kt\ncom/disney/wdpro/recommender/core/fragments/InterestsFragment\n*L\n286#1:561\n286#1:562,2\n286#1:571,3\n500#1:592,3\n288#1:564\n288#1:565,2\n290#1:567\n290#1:568,3\n328#1:574,2\n389#1:576\n389#1:577,3\n413#1:580,2\n448#1:582\n448#1:583,3\n463#1:586,2\n487#1:588\n487#1:589,3\n506#1:595\n506#1:596,5\n507#1:601\n507#1:602,4\n215#1:606\n215#1:607,3\n225#1:610\n225#1:611,3\n228#1:614\n228#1:615,3\n243#1:618\n243#1:619,5\n244#1:624,3\n*E\n"})
public final class k0 extends i40.b implements u50.g, j60.c.InterfaceC0031c, ErrorBannerFragment.d, r40.d {
    private VistaRadialLoader inlineLoader;
    private t50.a interestsAdapter;
    private boolean isV1;
    private j60.a linearSmoothScroller;
    private GridLayoutManager mLayoutManager;
    private TabMenuView tabsMenu;
    private j60.c thresholdDetectionListener;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(k0.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentInterestsBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private final c menuRevealHideListener = new c();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.k> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.k.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentInterestsBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.k invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.k.a(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"p40/k0$c", "Lj60/d;", "", "b", "()V", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements j60.d {
        c() {
        }

        @Override // j60.d
        public void a() {
            List<c40.b> listJ;
            t50.a aVar = k0.this.interestsAdapter;
            if (((aVar == null || (listJ = aVar.J()) == null) ? 0 : listJ.size()) > 1) {
                TabMenuView tabsMenu = k0.this.getTabsMenu();
                if (tabsMenu != null) {
                    tabsMenu.m2();
                }
                k0.this.E2().tabMenuGradient.setVisibility(4);
            }
        }

        @Override // j60.d
        public void b() {
            List<c40.b> listJ;
            t50.a aVar = k0.this.interestsAdapter;
            if (((aVar == null || (listJ = aVar.J()) == null) ? 0 : listJ.size()) > 1) {
                TabMenuView tabsMenu = k0.this.getTabsMenu();
                if (tabsMenu != null) {
                    tabsMenu.setTabGridWidth(0);
                }
                TabMenuView tabsMenu2 = k0.this.getTabsMenu();
                if (tabsMenu2 != null) {
                    tabsMenu2.p2();
                }
                TabMenuView tabsMenu3 = k0.this.getTabsMenu();
                if (tabsMenu3 != null) {
                    tabsMenu3.requestLayout();
                }
                k0.this.E2().tabMenuGradient.setVisibility(0);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"p40/k0$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        d() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver;
            RecyclerView tabsMenu = k0.this.getTabsMenu();
            Intrinsics.checkNotNull(tabsMenu);
            if (tabsMenu.getMeasuredHeight() > 0) {
                RecyclerView tabsMenu2 = k0.this.getTabsMenu();
                if (tabsMenu2 != null && (viewTreeObserver = tabsMenu2.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                k0 k0Var = k0.this;
                RecyclerView tabsMenu3 = k0.this.getTabsMenu();
                Intrinsics.checkNotNull(tabsMenu3);
                int measuredHeight = tabsMenu3.getMeasuredHeight();
                Context contextRequireContext = k0.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                k0Var.K2(new j60.a(measuredHeight, contextRequireContext));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"p40/k0$e", "Lu50/e;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements u50.e {
        e() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"p40/k0$f", "Lj60/f;", "", "a", "()I", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements j60.f {
        f() {
        }

        @Override // j60.f
        public int a() {
            t50.a aVar = k0.this.interestsAdapter;
            if (aVar != null) {
                return aVar.getTabsMenuAdapterPosition();
            }
            return -1;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"p40/k0$g", "Landroidx/recyclerview/widget/GridLayoutManager$d;", "", "position", "f", "(I)I", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends GridLayoutManager.d {
        g() {
        }

        public int f(int position) {
            t50.a aVar = k0.this.interestsAdapter;
            if (aVar == null) {
                return 1;
            }
            int itemViewType = aVar.getItemViewType(position);
            return (itemViewType == 1005 || itemViewType == 10001 || itemViewType == 10091) ? 2 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b50.k E2() {
        return (b50.k) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void H2() throws NoWhenBranchMatchedException {
        Collection collectionEmptyList;
        androidx.lifecycle.r0<w40.d[]> r0VarM1;
        w40.d[] dVarArr;
        androidx.lifecycle.r0<Set<String>> r0VarZ1;
        int size = 0;
        E2().selectionGroup.setVisibility(0);
        E2().continueButton.setAlpha(1.0f);
        E2().continueButton.setEnabled(true);
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        E2().spinnerAnimationView.setVisibility(8);
        ConstraintLayout constraintLayout = this.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarZ1 = aVar.z1()) == null || (collectionEmptyList = (Set) r0VarZ1.getValue()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        Collection collection = collectionEmptyList;
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (r0VarM1 = aVar2.m1()) != null && (dVarArr = (w40.d[]) r0VarM1.getValue()) != null) {
            Iterator it = ArraysKt.filterNotNull(dVarArr).iterator();
            while (it.hasNext()) {
                size += ((w40.d) it.next()).b().size();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("numInterests", Integer.valueOf(size));
        s9.g gVar = s9.g.INSTANCE;
        qm.n nVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
        RecyclerView recyclerView = E2().rvContent;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvContent");
        gVar.b(nVar, "InterestsScreen", recyclerView, linkedHashMap);
        t50.a aVar3 = this.interestsAdapter;
        if (aVar3 != null) {
            aVar3.N(CollectionsKt.toList(collection));
        }
        M2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void I2(k0 k0Var, View view) throws NoWhenBranchMatchedException {
        Set<String> set;
        Collection collectionEmptyList;
        androidx.lifecycle.r0<Long> r0VarY1;
        List listFilterNotNull;
        List<Object> listL;
        z40.a aVar;
        List<Object> listL2;
        t50.a aVar2 = k0Var.interestsAdapter;
        if (aVar2 == null || (listL2 = aVar2.L()) == null) {
            set = null;
        } else {
            List<Object> list = listL2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.PreferenceInterest");
                arrayList.add(((w40.i) obj).getOptionId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        if (set != null && (aVar = k0Var.viewModel) != null) {
            aVar.n1(set);
        }
        t50.a aVar3 = k0Var.interestsAdapter;
        if (aVar3 == null || (listL = aVar3.L()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            List<Object> list2 = listL;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (Object obj2 : list2) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.PreferenceInterest");
                collectionEmptyList.add((w40.i) obj2);
            }
        }
        Collection collection = collectionEmptyList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((w40.i) it.next()).getOptionId());
        }
        if (collectionEmptyList.isEmpty()) {
            k0Var.E2().selectionGroup.setVisibility(8);
            k0Var.F2();
            com.disney.wdpro.commons.x time = k0Var.getTime();
            z40.a aVar4 = k0Var.viewModel;
            s9.b.d(time, (aVar4 == null || (r0VarY1 = aVar4.y1()) == null) ? null : (Long) r0VarY1.getValue());
            throw null;
        }
        z40.a aVar5 = k0Var.viewModel;
        int i = 0;
        if (aVar5 == null) {
            k0Var.E2().continueButton.setAlpha(0.0f);
            k0Var.E2().continueButton.setEnabled(false);
            k0Var.E2().spinnerAnimationView.setVisibility(0);
            ConstraintLayout constraintLayout = k0Var.inlineLoader;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            VistaRadialLoader vistaRadialLoader = k0Var.inlineLoader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.B();
            }
            TextView textView = k0Var.E2().continueLoaderText;
            k0Var.v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        String str = (String) aVar5.B1().getValue();
        if (str != null) {
            k0Var.v2();
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        w40.d[] dVarArr = (w40.d[]) aVar5.m1().getValue();
        if (dVarArr != null && (listFilterNotNull = ArraysKt.filterNotNull(dVarArr)) != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = listFilterNotNull.iterator();
            while (it2.hasNext()) {
                CollectionsKt.addAll(arrayList4, ((w40.d) it2.next()).b());
            }
            for (Object obj3 : arrayList4) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                w40.i iVar = (w40.i) obj3;
                if (arrayList2.contains(iVar.getOptionId())) {
                    arrayList3.add(new w40.l.a().e(Integer.valueOf(i)).g(iVar.getDisplayName()).f(iVar.getCategoryName()).b());
                }
                i = i2;
            }
        }
        CollectionsKt.joinToString$default(arrayList3, VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: p40.j0
            public final Object invoke(Object obj4) {
                return k0.J2((w40.l) obj4);
            }
        }, 30, (Object) null);
        k0Var.F2();
        s9.b.d(k0Var.getTime(), (Long) aVar5.y1().getValue());
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence J2(w40.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "sList1");
        return lVar.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void L2() throws NoWhenBranchMatchedException {
        TabMenuView tabMenuView;
        com.disney.wdpro.recommender.ui.tab.a tabsMenuViewAdapter;
        List<c40.b> listJ;
        ArrayList arrayList = new ArrayList();
        t50.a aVar = this.interestsAdapter;
        if (aVar != null && (listJ = aVar.J()) != null) {
            for (c40.b bVar : listJ) {
                arrayList.add(new TabMenuModel(bVar.getTabTitle(), bVar.getIcon().getSrc(), null, false, false, 28, null));
            }
        }
        TabMenuView tabMenuView2 = this.tabsMenu;
        if (tabMenuView2 != null && (tabsMenuViewAdapter = tabMenuView2.getTabsMenuViewAdapter()) != null) {
            v2();
            tabsMenuViewAdapter.O(null);
        }
        TabMenuView tabMenuView3 = this.tabsMenu;
        if (tabMenuView3 != null) {
            tabMenuView3.setItems(arrayList);
        }
        TabMenuView tabMenuView4 = this.tabsMenu;
        if (tabMenuView4 != null) {
            tabMenuView4.q2(0);
        }
        RecyclerView recyclerView = this.tabsMenu;
        if (recyclerView == null || recyclerView.getVisibility() != 0 || (tabMenuView = this.tabsMenu) == null) {
            return;
        }
        tabMenuView.setTabGridWidth(0);
    }

    private final void M2() {
        t50.a aVar;
        List<Object> listL;
        List<Object> listL2;
        t50.a aVar2 = this.interestsAdapter;
        if (aVar2 == null || (listL2 = aVar2.L()) == null || !listL2.isEmpty()) {
            E2().continueButton.setBackgroundResource(b40.d.btn_gradient_selector);
            E2().continueButton.setTextColor(-1);
            E2().continueButton.setEnabled(true);
        } else {
            E2().continueButton.setBackgroundResource(b40.d.btn_recommender_blue_selector);
            E2().continueButton.setTextColor(h4.h.d(getResources(), b40.b.recommender_btn_blue, (Resources.Theme) null));
        }
        Button button = E2().continueButton;
        t50.a aVar3 = this.interestsAdapter;
        if ((aVar3 != null ? aVar3.L() : null) == null || (aVar = this.interestsAdapter) == null || (listL = aVar.L()) == null || !(!listL.isEmpty())) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        v2();
        x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final l40.e F2() {
        Intrinsics.throwUninitializedPropertyAccessException("interestsAnalytics");
        return null;
    }

    /* JADX INFO: renamed from: G2, reason: from getter */
    public final TabMenuView getTabsMenu() {
        return this.tabsMenu;
    }

    public final void K2(j60.a aVar) {
        this.linearSmoothScroller = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // j60.c.InterfaceC0031c
    public void Z1(int prevCategoryTabPosition, int newCategoryTabPosition) throws NoWhenBranchMatchedException {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.j2(newCategoryTabPosition);
        }
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(b40.h.fragment_interests, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) throws NoWhenBranchMatchedException {
        E2().continueButton.setAlpha(0.0f);
        E2().continueButton.setEnabled(false);
        E2().spinnerAnimationView.setVisibility(0);
        ConstraintLayout constraintLayout = this.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        TextView textView = E2().continueLoaderText;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        E2().tabMenuList.setVisibility(4);
        E2().rvContent.T1(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Collection collectionEmptyList;
        androidx.lifecycle.r0<w40.d[]> r0VarM1;
        w40.d[] dVarArr;
        Collection collectionEmptyList2;
        List<w40.i> listB;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m40.c cVarT2 = t2(this.viewModel);
        w40.f fVar = w40.f.INTERESTS;
        this.isV1 = false;
        TabMenuView tabMenuView = E2().tabMenuList;
        this.tabsMenu = tabMenuView;
        if (tabMenuView != null) {
            tabMenuView.setTabsMenuListener(this);
        }
        RecyclerView recyclerView = this.tabsMenu;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new d());
        }
        Context context = getContext();
        if (context != null && cVarT2 == m40.c.Preferences) {
            ViewGroup.LayoutParams layoutParams = E2().interestsCardview.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) (45 * context.getResources().getDisplayMetrics().density);
            E2().interestsCardview.setLayoutParams(marginLayoutParams);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        v2();
        z40.a aVar = this.viewModel;
        Intrinsics.checkNotNull(aVar);
        this.interestsAdapter = new t50.a(contextRequireContext, fVar, this, null, aVar, new e(), this);
        this.mLayoutManager = new GridLayoutManager(getActivity(), 2, 1, false);
        g gVar = new g();
        GridLayoutManager gridLayoutManager = this.mLayoutManager;
        if (gridLayoutManager != null) {
            gridLayoutManager.J(gVar);
        }
        E2().rvContent.setLayoutManager(this.mLayoutManager);
        t50.a aVar2 = this.interestsAdapter;
        Intrinsics.checkNotNull(aVar2);
        this.thresholdDetectionListener = new j60.c(aVar2, this, 2, null, 8, null);
        RecyclerView recyclerView2 = E2().rvContent;
        GridLayoutManager gridLayoutManager2 = this.mLayoutManager;
        Intrinsics.checkNotNull(gridLayoutManager2);
        j60.c cVar = this.thresholdDetectionListener;
        Intrinsics.checkNotNull(cVar);
        recyclerView2.w(new j60.b(gridLayoutManager2, cVar));
        E2().rvContent.w(new j60.e(new f(), this.menuRevealHideListener));
        E2().rvContent.setAdapter(this.interestsAdapter);
        E2().rvContent.s(new v50.a(getResources().getDimensionPixelSize(b40.c.margin_small)));
        E2().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader = E2().loader;
        this.inlineLoader = vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.q(new VistaRadialLoaderModel("genie_loader.json", new VistaRadialLoaderTextModel("", "", null, 4, null), r80.h.SMALL, r80.f.STACKED, r80.d.LOTTIE, null, null, 96, null), new LoaderReportModel("RecommenderInterestsLoader", Reflection.getOrCreateKotlinClass(k0.class).getSimpleName(), qm.r.c.MA, qm.r.b.PARTIAL, MapsKt.emptyMap()));
        }
        ConstraintLayout constraintLayout = this.inlineLoader;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        E2().continueButton.setOnClickListener(new View.OnClickListener() { // from class: p40.i0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                k0.I2(this.a, view2);
            }
        });
        z40.a aVar3 = this.viewModel;
        if (aVar3 == null || (r0VarM1 = aVar3.m1()) == null || (dVarArr = (w40.d[]) r0VarM1.getValue()) == null) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            collectionEmptyList = new ArrayList();
            for (w40.d dVar : dVarArr) {
                if (dVar == null || (listB = dVar.b()) == null) {
                    collectionEmptyList2 = CollectionsKt.emptyList();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listB) {
                        if (((w40.i) obj).getSelected()) {
                            arrayList.add(obj);
                        }
                    }
                    collectionEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        collectionEmptyList2.add(((w40.i) it.next()).getOptionId());
                    }
                }
                CollectionsKt.addAll(collectionEmptyList, collectionEmptyList2);
            }
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 != null) {
            aVar4.n1(CollectionsKt.toSet(collectionEmptyList));
        }
        H2();
        L2();
        M2();
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
