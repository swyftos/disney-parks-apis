package com.disney.wdpro.park.linking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.LinkToAccountModule;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/park/linking/x;", "Lcom/disney/wdpro/commons/f;", "", "<init>", "()V", "Lcom/disney/wdpro/facility/model/LinkToAccountModule;", "linkModule", "", "Z", "(Lcom/disney/wdpro/facility/model/LinkToAccountModule;)V", "", "key", "linkToAccountModule", "b0", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/LinkToAccountModule;)Ljava/lang/String;", "Ly70/c;", com.disney.wdpro.park.r.DLR_ENTITY_TYPE_KEY, "h0", "(Ly70/c;)V", "g0", "X", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/park/linking/o;", "linkingHubFactory", "Lcom/disney/wdpro/park/linking/o;", "a0", "()Lcom/disney/wdpro/park/linking/o;", "setLinkingHubFactory", "(Lcom/disney/wdpro/park/linking/o;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/park/linking/b0;", "linkingViewModel", "Lcom/disney/wdpro/park/linking/b0;", "Ls30/n;", "binding", "Ls30/n;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkingHubTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkingHubTabFragment.kt\ncom/disney/wdpro/park/linking/LinkingHubTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1573#2:171\n1604#2,4:172\n774#2:176\n865#2,2:177\n1878#2,3:179\n1878#2,3:182\n*S KotlinDebug\n*F\n+ 1 LinkingHubTabFragment.kt\ncom/disney/wdpro/park/linking/LinkingHubTabFragment\n*L\n103#1:171\n103#1:172,4\n104#1:176\n104#1:177,2\n107#1:179,3\n139#1:182,3\n*E\n"})
public final class x extends com.disney.wdpro.commons.f {
    public static final int $stable = 8;

    @Nullable
    private s30.n binding;

    @Inject
    public o linkingHubFactory;
    private b0 linkingViewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LinkingHubTabFragment.kt\ncom/disney/wdpro/park/linking/LinkingHubTabFragment\n*L\n1#1,328:1\n105#2,2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        final /* synthetic */ LinkToAccountModule $linkModule$inlined;
        final /* synthetic */ Map $orderingMap$inlined;

        public a(Map map, LinkToAccountModule linkToAccountModule) {
            this.$orderingMap$inlined = map;
            this.$linkModule$inlined = linkToAccountModule;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Integer num;
            z zVar = (z) t;
            Map map = this.$orderingMap$inlined;
            Integer num2 = null;
            if (map != null) {
                Object objValueOf = map.get(zVar.getType().getKey());
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(this.$linkModule$inlined.getTabs().size());
                }
                num = (Integer) objValueOf;
            } else {
                num = null;
            }
            z zVar2 = (z) t2;
            Map map2 = this.$orderingMap$inlined;
            if (map2 != null) {
                Object objValueOf2 = map2.get(zVar2.getType().getKey());
                if (objValueOf2 == null) {
                    objValueOf2 = Integer.valueOf(this.$linkModule$inlined.getTabs().size());
                }
                num2 = (Integer) objValueOf2;
            }
            return ComparisonsKt.compareValues(num, num2);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/park/linking/x$b", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabReselected", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements TabLayout.d {
        b() {
        }

        public void onTabReselected(TabLayout.f tab) {
            b0 b0Var = null;
            Object objI = tab != null ? tab.i() : null;
            y70.c cVar = objI instanceof y70.c ? (y70.c) objI : null;
            if (cVar != null) {
                x xVar = x.this;
                if (cVar == y70.c.SCAN_VIEW) {
                    b0 b0Var2 = xVar.linkingViewModel;
                    if (b0Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
                    } else {
                        b0Var = b0Var2;
                    }
                    if (b0Var.F() != null) {
                        xVar.g0(cVar);
                    }
                }
            }
        }

        public void onTabSelected(TabLayout.f tab) {
            Object objI = tab != null ? tab.i() : null;
            y70.c cVar = objI instanceof y70.c ? (y70.c) objI : null;
            if (cVar != null) {
                x.this.g0(cVar);
            }
        }

        public void onTabUnselected(TabLayout.f tab) {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final void X() {
        b0 b0Var = this.linkingViewModel;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.S(null);
        b0 b0Var2 = this.linkingViewModel;
        if (b0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var2 = null;
        }
        b0Var2.R(null);
    }

    private final void Z(LinkToAccountModule linkModule) {
        Map map;
        SnowballHeader toolbar;
        TabLayout tabLayout;
        TabLayout.f fVarNewTab;
        TabLayout.f fVarU;
        TabLayout tabLayout2;
        TabLayout tabLayout3;
        s30.n nVar = this.binding;
        if (nVar != null && (tabLayout3 = nVar.tabLayoutLinkingHub) != null) {
            tabLayout3.removeAllTabs();
        }
        List tabs = linkModule.getTabs();
        int i = 0;
        if (tabs != null) {
            List list = tabs;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(TuplesKt.to((String) obj, Integer.valueOf(i2)));
                i2 = i3;
            }
            map = MapsKt.toMap(arrayList);
        } else {
            map = null;
        }
        List<z> sources = a0().getSources();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : sources) {
            if ((map != null ? (Integer) map.get(((z) obj2).getType().getKey()) : null) != null) {
                arrayList2.add(obj2);
            }
        }
        for (Object obj3 : CollectionsKt.sortedWith(arrayList2, new a(map, linkModule))) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            z zVar = (z) obj3;
            s30.n nVar2 = this.binding;
            if (nVar2 != null && (tabLayout = nVar2.tabLayoutLinkingHub) != null && (fVarNewTab = tabLayout.newTab()) != null && (fVarU = fVarNewTab.u(b0(zVar.getType().getKey(), linkModule))) != null) {
                fVarU.t(zVar.getType());
                s30.n nVar3 = this.binding;
                if (nVar3 != null && (tabLayout2 = nVar3.tabLayoutLinkingHub) != null) {
                    tabLayout2.addTab(fVarU);
                }
                b0 b0Var = this.linkingViewModel;
                if (b0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
                    b0Var = null;
                }
                y70.c cVar = (y70.c) b0Var.G().getValue();
                if (cVar != null && Intrinsics.areEqual(cVar.getKey(), zVar.getType().getKey())) {
                    fVarU.m();
                    X();
                }
            }
            i = i4;
        }
        androidx.fragment.app.r activity = getActivity();
        LinkingHubActivity linkingHubActivity = activity instanceof LinkingHubActivity ? (LinkingHubActivity) activity : null;
        if (linkingHubActivity == null || (toolbar = linkingHubActivity.getToolbar()) == null) {
            return;
        }
        toolbar.setHeaderTitle(linkModule.getTitle());
        toolbar.setTitleContentDescription(linkModule.getTitle());
        toolbar.enable();
    }

    private final String b0(String key, LinkToAccountModule linkToAccountModule) {
        int iHashCode = key.hashCode();
        if (iHashCode == -1367751899) {
            if (key.equals("camera")) {
                return linkToAccountModule.getCamera().getTitle().getText();
            }
            return null;
        }
        if (iHashCode == -1049434439) {
            if (key.equals("manual_entry")) {
                return linkToAccountModule.getManualEntry().getTitle().getText();
            }
            return null;
        }
        if (iHashCode == 3524221 && key.equals("scan")) {
            return linkToAccountModule.getScan().getTitle().getText();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(x xVar, y70.c cVar) {
        xVar.h0(cVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(x xVar, LinkToAccountModule linkToAccountModule) {
        Intrinsics.checkNotNull(linkToAccountModule);
        xVar.Z(linkToAccountModule);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(x xVar, NavigationEntry navigationEntry) {
        ((com.disney.wdpro.commons.f) xVar).childNavigator.o(navigationEntry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(y70.c type) {
        s30.n nVar = this.binding;
        if (nVar != null) {
            o oVarA0 = a0();
            b0 b0Var = this.linkingViewModel;
            if (b0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
                b0Var = null;
            }
            Fragment fragmentA = oVarA0.a(type, b0Var.F());
            if (fragmentA != null) {
                getChildFragmentManager().r().w(nVar.fragmentContainer.getId(), fragmentA, type.getKey()).q().k();
            }
        }
    }

    private final void h0(y70.c type) {
        List tabs;
        TabLayout tabLayout;
        if (type != null) {
            b0 b0Var = this.linkingViewModel;
            TabLayout.f tabAt = null;
            if (b0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
                b0Var = null;
            }
            LinkToAccountModule linkToAccountModule = (LinkToAccountModule) b0Var.K().getValue();
            if (linkToAccountModule == null || (tabs = linkToAccountModule.getTabs()) == null) {
                return;
            }
            int i = 0;
            for (Object obj : tabs) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(type.getKey(), (String) obj)) {
                    s30.n nVar = this.binding;
                    if (nVar != null && (tabLayout = nVar.tabLayoutLinkingHub) != null) {
                        tabAt = tabLayout.getTabAt(i);
                    }
                    if (tabAt != null) {
                        tabAt.m();
                        X();
                        return;
                    }
                    return;
                }
                i = i2;
            }
        }
    }

    @NotNull
    public final o a0() {
        o oVar = this.linkingHubFactory;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkingHubFactory");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "";
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.linkingViewModel = (b0) v1.f(requireActivity(), getViewModelFactory()).a(b0.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ConstraintLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        s30.n nVarC = s30.n.c(inflater, container, false);
        this.binding = nVarC;
        return (nVarC == null || (root = nVarC.getRoot()) == null) ? inflater.inflate(y6.fragment_linking_hub_tab, container, false) : root;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        TabLayout tabLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        b0 b0Var = this.linkingViewModel;
        b0 b0Var2 = null;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.G().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.park.linking.u
            public final Object invoke(Object obj) {
                return x.c0(this.a, (y70.c) obj);
            }
        }));
        b0 b0Var3 = this.linkingViewModel;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var3 = null;
        }
        b0Var3.K().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.park.linking.v
            public final Object invoke(Object obj) {
                return x.e0(this.a, (LinkToAccountModule) obj);
            }
        }));
        b0 b0Var4 = this.linkingViewModel;
        if (b0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
        } else {
            b0Var2 = b0Var4;
        }
        b0Var2.getNavigation().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.park.linking.w
            public final Object invoke(Object obj) {
                return x.f0(this.a, (NavigationEntry) obj);
            }
        }));
        s30.n nVar = this.binding;
        if (nVar == null || (tabLayout = nVar.tabLayoutLinkingHub) == null) {
            return;
        }
        tabLayout.addOnTabSelectedListener(new b());
    }
}
