package p40;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.ui.tab.TabMenuView;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.squareup.otto.Subscribe;
import i50.V3LinkedGuest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import l60.TabMenuModel;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000É\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t*\u0001i\b\u0007\u0018\u0000 z2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0002:\u0001{B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\bJ\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010\bJ\u001f\u0010/\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\r2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b6\u0010\u0015J\r\u00107\u001a\u00020\r¢\u0006\u0004\b7\u0010\bJ\u0019\u00108\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b8\u0010\u0015R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010Q\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001c\u0010c\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u001c\u0010e\u001a\b\u0012\u0004\u0012\u00020d0_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010bR\u001c\u0010f\u001a\u00020\n8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bf\u0010X\u001a\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lp40/g1;", "Li40/b;", "", "Lu50/g;", "Lj60/c$c;", "Lj60/c$d;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "<init>", "()V", "Lx40/e;", "", "I2", "(Lx40/e;)Ljava/lang/String;", "", "M2", "", "selectedTabPosition", "J2", "(I)Ljava/lang/String;", "categoryName", "P2", "(Ljava/lang/String;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "categoryTabPosition", "a1", "(I)V", "T", "prevCategoryTabPosition", "newCategoryTabPosition", "Z1", "(II)V", "Lt40/v;", "event", "onPriorityExperiencesSelectionV3Event", "(Lt40/v;)V", "tag", "onErrorBannerDismiss", "L2", "onErrorBannerRetry", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Lb50/p;", "binding$delegate", "Ly40/d;", "E2", "()Lb50/p;", "binding", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "tabsMenu", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "K2", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;", "setTabsMenu", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuView;)V", "currentAnalyticsCategoryName", "Ljava/lang/String;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "isFirstAdded", "Z", "", "Li50/m;", "selectedGuests", "Ljava/util/List;", "unselectedGuests", "Li50/g0;", "ineligibleGuests", VirtualQueueConstants.PARK_ID_PARAM, "H2", "()Ljava/lang/String;", "p40/g1$c", "menuRevealHideListener", "Lp40/g1$c;", "Ll40/c;", "experiencesAnalytics", "Ll40/c;", "F2", "()Ll40/c;", "setExperiencesAnalytics", "(Ll40/c;)V", "Lm60/e;", "linkedGuestUtils", "Lm60/e;", "G2", "()Lm60/e;", "setLinkedGuestUtils", "(Lm60/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMustDoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MustDoFragment.kt\ncom/disney/wdpro/recommender/core/fragments/MustDoFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,755:1\n1#2:756\n1563#3:757\n1634#3,3:758\n1869#3,2:761\n1869#3,2:763\n1563#3:765\n1634#3,3:766\n1869#3:769\n295#3,2:770\n1870#3:772\n1563#3:773\n1634#3,3:774\n1563#3:777\n1634#3,3:778\n1563#3:781\n1634#3,3:782\n1563#3:785\n1634#3,3:786\n774#3:789\n865#3,2:790\n774#3:792\n865#3,2:793\n*S KotlinDebug\n*F\n+ 1 MustDoFragment.kt\ncom/disney/wdpro/recommender/core/fragments/MustDoFragment\n*L\n331#1:757\n331#1:758,3\n338#1:761,2\n387#1:763,2\n462#1:765\n462#1:766,3\n492#1:769\n493#1:770,2\n492#1:772\n508#1:773\n508#1:774,3\n637#1:777\n637#1:778,3\n666#1:781\n666#1:782,3\n263#1:785\n263#1:786,3\n569#1:789\n569#1:790,2\n570#1:792\n570#1:793,2\n*E\n"})
public final class g1 extends i40.b implements u50.g, j60.c.InterfaceC0031c, j60.c.d, ErrorBannerFragment.d {
    private String currentAnalyticsCategoryName;
    private VistaRadialLoader inlineLoader;
    private TabMenuView tabsMenu;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(g1.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentMustDosBinding;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private boolean isFirstAdded = true;
    private List<? extends i50.m> selectedGuests = CollectionsKt.emptyList();
    private List<? extends i50.m> unselectedGuests = CollectionsKt.emptyList();
    private List<V3LinkedGuest> ineligibleGuests = CollectionsKt.emptyList();
    private String parkId = "";
    private final c menuRevealHideListener = new c();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.p> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.p.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentMustDosBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.p invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.p.a(view);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"p40/g1$c", "Lj60/d;", "", "b", "()V", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements j60.d {
        c() {
        }

        @Override // j60.d
        public void a() {
            g1.D2(g1.this);
        }

        @Override // j60.d
        public void b() {
            g1.D2(g1.this);
        }
    }

    public static final /* synthetic */ r50.a D2(g1 g1Var) {
        g1Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b50.p E2() {
        return (b50.p) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final String H2() {
        androidx.lifecycle.r0<String> r0VarB1;
        String str = this.parkId;
        String str2 = null;
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarB1 = aVar.B1()) != null) {
            str2 = (String) r0VarB1.getValue();
        }
        return str2 == null ? "" : str2;
    }

    private final String I2(x40.e eVar) {
        throw null;
    }

    private final String J2(int selectedTabPosition) {
        List<TabMenuModel> listEmptyList;
        com.disney.wdpro.recommender.ui.tab.a tabsMenuViewAdapter;
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView == null || (tabsMenuViewAdapter = tabMenuView.getTabsMenuViewAdapter()) == null || (listEmptyList = tabsMenuViewAdapter.J()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (selectedTabPosition < 0 || selectedTabPosition >= listEmptyList.size()) {
            return null;
        }
        return StringsKt.replace$default(listEmptyList.get(selectedTabPosition).getName(), "\n", " ", false, 4, (Object) null);
    }

    private final void M2() {
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarY0;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarY0 = aVar.Y0()) != null) {
            r0VarY0.observe(getViewLifecycleOwner(), new h1(new Function1() { // from class: p40.e1
                public final Object invoke(Object obj) {
                    return g1.N2(this.a, (List) obj);
                }
            }));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 == null || (r0VarF1 = aVar2.f1()) == null) {
            return;
        }
        r0VarF1.observe(getViewLifecycleOwner(), new h1(new Function1() { // from class: p40.f1
            public final Object invoke(Object obj) {
                return g1.O2(this.a, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(g1 g1Var, List list) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            g1Var.ineligibleGuests = list;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(g1 g1Var, List list) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            List list3 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                if (((i50.m) obj).getSelected()) {
                    arrayList.add(obj);
                }
            }
            g1Var.selectedGuests = arrayList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!((i50.m) obj2).getSelected()) {
                    arrayList2.add(obj2);
                }
            }
            g1Var.unselectedGuests = arrayList2;
        }
        return Unit.INSTANCE;
    }

    private final void P2(String categoryName) {
        if (Intrinsics.areEqual(categoryName, this.currentAnalyticsCategoryName)) {
            return;
        }
        this.currentAnalyticsCategoryName = categoryName;
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            List list = (List) aVar.U0().getValue();
            if (list == null) {
                v2();
                I2(null);
                F2();
                s9.b.d(getTime(), (Long) aVar.y1().getValue());
                CollectionsKt.emptyList();
                throw null;
            }
            List list2 = list;
            new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                r2();
                throw null;
            }
            G2();
            throw null;
        }
    }

    public final l40.c F2() {
        Intrinsics.throwUninitializedPropertyAccessException("experiencesAnalytics");
        return null;
    }

    public final m60.e G2() {
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    /* JADX INFO: renamed from: K2, reason: from getter */
    public final TabMenuView getTabsMenu() {
        return this.tabsMenu;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void L2() throws NoWhenBranchMatchedException {
        E2().continueButton.setAlpha(0.0f);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // j60.c.d
    public void T() throws NoWhenBranchMatchedException {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.q2(-1);
        }
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // j60.c.InterfaceC0031c
    public void Z1(int prevCategoryTabPosition, int newCategoryTabPosition) throws NoWhenBranchMatchedException {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.j2(newCategoryTabPosition);
        }
        String strJ2 = J2(newCategoryTabPosition);
        if (strJ2 != null) {
            P2(strJ2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // j60.c.d
    public void a1(int categoryTabPosition) throws NoWhenBranchMatchedException {
        TabMenuView tabMenuView = this.tabsMenu;
        if (tabMenuView != null) {
            tabMenuView.j2(categoryTabPosition);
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
        return inflater.inflate(b40.h.fragment_must_dos, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) throws NoWhenBranchMatchedException {
        L2();
    }

    @Subscribe
    public final void onPriorityExperiencesSelectionV3Event(t40.v event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        E2().tabMenuList.setVisibility(4);
        E2().rvContent.T1(0);
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        M2();
        v2();
        throw null;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
