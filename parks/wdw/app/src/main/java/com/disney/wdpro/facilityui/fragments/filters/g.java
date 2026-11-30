package com.disney.wdpro.facilityui.fragments.filters;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.model.finderfilter.DynamicLocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.d0;
import com.disney.wdpro.support.filter.FilterCategoryView;
import com.disney.wdpro.support.filter.t;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.collect.o;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001X\b\u0016\u0018\u0000 [2\u00020\u0001:\u0002\\]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J'\u0010+\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u001fH\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0003J\u000f\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u0010\u0003J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u000eH\u0014¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0014¢\u0006\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001d\u0010W\u001a\u0004\u0018\u00010R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006^"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/filters/g;", "Lcom/disney/wdpro/support/filter/b;", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", g.FILTER_STATE, "", "closeFilters", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "observeLiveData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "applyFilter", "clearFilters", "onResume", "", "Lcom/disney/wdpro/support/filter/FilterCategoryView;", "createFilterItems", "()Ljava/util/List;", "Lcom/disney/wdpro/support/filter/a;", "getFilter", "()Lcom/disney/wdpro/support/filter/a;", "Lcom/disney/wdpro/support/filter/u;", "group", "Lcom/disney/wdpro/support/filter/w;", "filterItem", "", "checked", "updateFilterItemSelection", "(Lcom/disney/wdpro/support/filter/u;Lcom/disney/wdpro/support/filter/w;Z)V", "filterGroup", "groupView", "setItemsToGroupView", "(Lcom/disney/wdpro/support/filter/u;Lcom/disney/wdpro/support/filter/FilterCategoryView;)V", "initAccessibility", "updateFilterTitle", "size", "setFilterTitle", "(I)V", "Lcom/disney/wdpro/support/filter/FilterCategoryView$c;", "getOnFilterCategoryViewListener", "()Lcom/disney/wdpro/support/filter/FilterCategoryView$c;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Landroid/widget/TextView;", "filterClose", "Landroid/widget/TextView;", "filterTitle", "tvNoFilters", "selectionsStatusTextView", "Landroid/widget/LinearLayout;", "headerView", "Landroid/widget/LinearLayout;", "counterInHeaderEnabled", "Z", "Lcom/disney/wdpro/facilityui/viewmodels/d0;", "filterViewModel$delegate", "Lkotlin/Lazy;", "getFilterViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/d0;", "filterViewModel", "com/disney/wdpro/facilityui/fragments/filters/g$c", "filterCategoryViewListener", "Lcom/disney/wdpro/facilityui/fragments/filters/g$c;", "Companion", "b", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaymaxFilterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaymaxFilterFragment.kt\ncom/disney/wdpro/facilityui/fragments/filters/BaymaxFilterFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,331:1\n777#2:332\n873#2,2:333\n*S KotlinDebug\n*F\n+ 1 BaymaxFilterFragment.kt\ncom/disney/wdpro/facilityui/fragments/filters/BaymaxFilterFragment\n*L\n253#1:332\n253#1:333,2\n*E\n"})
public class g extends com.disney.wdpro.support.filter.b {

    @NotNull
    private static final String COUNTER_IN_HEADER = "counterInHeader";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FILTER_STATE = "filterState";

    @Nullable
    private TextView filterClose;

    @Nullable
    private TextView filterTitle;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @Nullable
    private LinearLayout headerView;

    @Nullable
    private TextView selectionsStatusTextView;

    @Nullable
    private TextView tvNoFilters;

    @Inject
    public u1.c viewModelFactory;
    private boolean counterInHeaderEnabled = true;

    /* JADX INFO: renamed from: filterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy filterViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.filters.f
        public final Object invoke() {
            return g.filterViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final c filterCategoryViewListener = new c();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/filters/g$a;", "Lcom/disney/wdpro/support/filter/t$b;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", g.FILTER_STATE, "", "onFiltersClose", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a extends t.b {
        void onFiltersClose(@Nullable FilterState filterState);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.filters.g$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/filters/g$b;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", g.FILTER_STATE, "", "usePillStyle", "showCounterInHeader", "Lcom/disney/wdpro/facilityui/fragments/filters/g;", "a", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;ZZ)Lcom/disney/wdpro/facilityui/fragments/filters/g;", "", "FILTER_STATE", "Ljava/lang/String;", "COUNTER_IN_HEADER", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g b(Companion companion, FilterState fVar, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = true;
            }
            return companion.a(fVar, z, z2);
        }

        @NotNull
        public final g a(@NotNull FilterState filterState, boolean usePillStyle, boolean showCounterInHeader) {
            Intrinsics.checkNotNullParameter(filterState, g.FILTER_STATE);
            Bundle bundle = new Bundle();
            bundle.putSerializable("USE_PILL_STYLE_KEY", Boolean.valueOf(usePillStyle));
            bundle.putSerializable(g.FILTER_STATE, filterState);
            bundle.putSerializable(g.COUNTER_IN_HEADER, Boolean.valueOf(showCounterInHeader));
            g gVar = new g();
            gVar.setArguments(bundle);
            return gVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/facilityui/fragments/filters/g$c", "Lcom/disney/wdpro/support/filter/FilterCategoryView$c;", "Lcom/disney/wdpro/support/filter/FilterCategoryView$f;", "state", "", "a", "(Lcom/disney/wdpro/support/filter/FilterCategoryView$f;)V", "Lcom/disney/wdpro/support/filter/w;", "filterItem", "", "isChecked", "b", "(Lcom/disney/wdpro/support/filter/w;Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements FilterCategoryView.c {
        c() {
        }

        public void a(FilterCategoryView.f state) {
            d0 filterViewModel;
            if (state != FilterCategoryView.f.EXPANDED || (filterViewModel = g.this.getFilterViewModel()) == null) {
                return;
            }
            filterViewModel.Q("Filter_ShowMore");
        }

        public void b(w filterItem, boolean isChecked) {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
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

    private final void closeFilters(FilterState filterState) {
        t.b filterActionsListener = getFilterActionsListener(getActivity());
        a aVar = filterActionsListener instanceof a ? (a) filterActionsListener : null;
        if (aVar != null) {
            aVar.onFiltersClose(filterState);
        }
    }

    static /* synthetic */ void closeFilters$default(g gVar, FilterState fVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeFilters");
        }
        if ((i & 1) != 0) {
            fVar = null;
        }
        gVar.closeFilters(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 filterViewModel_delegate$lambda$0(g gVar) {
        r activity = gVar.getActivity();
        if (activity != null) {
            return (d0) v1.f(activity, gVar.getViewModelFactory()).a(d0.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d0 getFilterViewModel() {
        return (d0) this.filterViewModel.getValue();
    }

    private final void observeLiveData() {
        com.disney.wdpro.commons.livedata.b<FilterState> bVarY;
        m0<Boolean> m0VarV;
        m0<List<u>> m0VarI0;
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel != null && (m0VarI0 = filterViewModel.i0()) != null) {
            m0VarI0.observe(this, new d(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.filters.c
                public final Object invoke(Object obj) {
                    return g.observeLiveData$lambda$0(this.a, (List) obj);
                }
            }));
        }
        d0 filterViewModel2 = getFilterViewModel();
        if (filterViewModel2 != null && (m0VarV = filterViewModel2.V()) != null) {
            m0VarV.observe(this, new d(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.filters.d
                public final Object invoke(Object obj) {
                    return g.observeLiveData$lambda$1(this.a, (Boolean) obj);
                }
            }));
        }
        d0 filterViewModel3 = getFilterViewModel();
        if (filterViewModel3 == null || (bVarY = filterViewModel3.Y()) == null) {
            return;
        }
        bVarY.observe(this, new d(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.filters.e
            public final Object invoke(Object obj) {
                return g.observeLiveData$lambda$2(this.a, (FilterState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(g gVar, List list) {
        boolean zO;
        com.disney.wdpro.commons.livedata.b<String> bVarL0;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            gVar.getListUncollapsibleFilters().clear();
            d0 filterViewModel = gVar.getFilterViewModel();
            com.google.common.collect.u1<u, w> u1VarJ0 = filterViewModel != null ? filterViewModel.j0() : null;
            if (u1VarJ0 != null) {
                super.setSelectedFilterItems(o.L(u1VarJ0));
            }
            d0 filterViewModel2 = gVar.getFilterViewModel();
            String str = (filterViewModel2 == null || (bVarL0 = filterViewModel2.l0()) == null) ? null : (String) bVarL0.getValue();
            if (com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.b(str)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    u uVar = (u) obj;
                    d0 filterViewModel3 = gVar.getFilterViewModel();
                    if (filterViewModel3 != null) {
                        Intrinsics.checkNotNull(str);
                        zO = d0.O(filterViewModel3, str, uVar, null, 4, null);
                    } else {
                        zO = false;
                    }
                    if (zO) {
                        arrayList.add(obj);
                    }
                }
                d0 filterViewModel4 = gVar.getFilterViewModel();
                gVar.populateFilterGroupList(arrayList, filterViewModel4 != null ? filterViewModel4.getMaxContractedRows() : null);
            } else {
                d0 filterViewModel5 = gVar.getFilterViewModel();
                gVar.populateFilterGroupList(list, filterViewModel5 != null ? filterViewModel5.getMaxContractedRows() : null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(g gVar, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i = zBooleanValue ? 0 : 8;
            gVar.getClearTextView().setVisibility(i);
            gVar.getApplyTextView().setVisibility(i);
            TextView textView = gVar.tvNoFilters;
            if (textView != null) {
                textView.setVisibility(zBooleanValue ? 8 : 0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(g gVar, FilterState fVar) {
        Intrinsics.checkNotNullParameter(fVar, "it");
        gVar.closeFilters(fVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(g gVar, View view) {
        closeFilters$default(gVar, null, 1, null);
        d0 filterViewModel = gVar.getFilterViewModel();
        if (filterViewModel != null) {
            filterViewModel.I(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1(g gVar, View view, int i, KeyEvent keyEvent) {
        if (4 == i && keyEvent.getAction() == 1) {
            closeFilters$default(gVar, null, 1, null);
            d0 filterViewModel = gVar.getFilterViewModel();
            if (filterViewModel != null) {
                com.google.common.collect.u1<u, w> selectedFilterItems = super.getSelectedFilterItems();
                Intrinsics.checkNotNullExpressionValue(selectedFilterItems, "getSelectedFilterItems(...)");
                filterViewModel.F(selectedFilterItems);
            }
            d0 filterViewModel2 = gVar.getFilterViewModel();
            if (filterViewModel2 != null) {
                d0.J(filterViewModel2, false, 1, null);
            }
        }
        return true;
    }

    protected void applyFilter() {
        super/*com.disney.wdpro.support.filter.t*/.applyFilter();
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel != null) {
            com.google.common.collect.u1<u, w> selectedFilterItems = super.getSelectedFilterItems();
            Intrinsics.checkNotNullExpressionValue(selectedFilterItems, "getSelectedFilterItems(...)");
            filterViewModel.F(selectedFilterItems);
        }
        d0 filterViewModel2 = getFilterViewModel();
        if (filterViewModel2 != null) {
            d0.J(filterViewModel2, false, 1, null);
        }
    }

    protected void clearFilters() {
        com.disney.wdpro.commons.livedata.b<String> bVarL0;
        d0 filterViewModel = getFilterViewModel();
        String str = (filterViewModel == null || (bVarL0 = filterViewModel.l0()) == null) ? null : (String) bVarL0.getValue();
        if (com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.b(str)) {
            com.google.common.collect.u1<u, w> selectedFilterItems = super.getSelectedFilterItems();
            d0 filterViewModel2 = getFilterViewModel();
            if (filterViewModel2 != null) {
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(selectedFilterItems);
                filterViewModel2.C0(str, selectedFilterItems);
            }
            d0 filterViewModel3 = getFilterViewModel();
            if (filterViewModel3 != null) {
                Intrinsics.checkNotNull(selectedFilterItems);
                filterViewModel3.F(selectedFilterItems);
            }
        } else {
            super/*com.disney.wdpro.support.filter.t*/.clearFilters();
        }
        d0 filterViewModel4 = getFilterViewModel();
        if (filterViewModel4 != null) {
            filterViewModel4.Q("Filter_Reset");
        }
    }

    @NotNull
    protected List<FilterCategoryView> createFilterItems() {
        List<String> listO0;
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel != null && (listO0 = filterViewModel.o0()) != null && !listO0.isEmpty()) {
            getListUncollapsibleFilters().addAll(filterViewModel.o0());
        }
        List<FilterCategoryView> listCreateFilterItems = super/*com.disney.wdpro.support.filter.t*/.createFilterItems();
        for (FilterCategoryView filterCategoryView : listCreateFilterItems) {
            com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
            String string = getString(o2.cb_contract_options);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strC = glueTextUtil.c(string);
            com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
            String string2 = getString(o2.cb_contract_options_icon);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strC2 = glueTextUtil2.c(string2);
            com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
            String string3 = getString(o2.cb_expand_options);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String strC3 = glueTextUtil3.c(string3);
            com.disney.wdpro.commons.utils.l glueTextUtil4 = getGlueTextUtil();
            String string4 = getString(o2.cb_expand_options_icon);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            filterCategoryView.z(strC, strC2, strC3, glueTextUtil4.c(string4));
        }
        Intrinsics.checkNotNull(listCreateFilterItems);
        return listCreateFilterItems;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    protected int getLayoutResourceId() {
        return m2.finder_filter_fragment;
    }

    @NotNull
    protected FilterCategoryView.c getOnFilterCategoryViewListener() {
        return this.filterCategoryViewListener;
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

    public void initAccessibility() {
        com.disney.wdpro.support.util.b.u(getContext()).B(this.filterClose);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Serializable serializable;
        Serializable serializable2;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable2 = arguments.getSerializable(FILTER_STATE)) != null) {
            FilterState fVar = (FilterState) serializable2;
            if (savedInstanceState != null) {
                d0 filterViewModel = getFilterViewModel();
                if (filterViewModel != null) {
                    com.google.common.collect.u1<u, w> selectedFilterItems = getSelectedFilterItems();
                    Intrinsics.checkNotNullExpressionValue(selectedFilterItems, "getSelectedFilterItems(...)");
                    filterViewModel.I0(fVar, selectedFilterItems);
                }
            } else {
                d0 filterViewModel2 = getFilterViewModel();
                if (filterViewModel2 != null) {
                    filterViewModel2.r0(fVar);
                }
            }
            observeLiveData();
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (serializable = arguments2.getSerializable(COUNTER_IN_HEADER)) == null) {
            return;
        }
        this.counterInHeaderEnabled = ((Boolean) serializable).booleanValue();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super/*com.disney.wdpro.support.filter.t*/.onCreateView(inflater, container, savedInstanceState);
        this.filterClose = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(k2.filter_close) : null;
        this.tvNoFilters = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(k2.tv_no_filters) : null;
        this.filterTitle = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(k2.filter_title) : null;
        this.selectionsStatusTextView = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(k2.selections_status_text_view) : null;
        this.headerView = viewOnCreateView != null ? (LinearLayout) viewOnCreateView.findViewById(k2.filters_text_container) : null;
        return viewOnCreateView;
    }

    public void onResume() {
        d0 filterViewModel;
        super/*com.disney.wdpro.support.filter.t*/.onResume();
        d0 filterViewModel2 = getFilterViewModel();
        if (filterViewModel2 != null) {
            filterViewModel2.y0();
        }
        if (!((t) this).filterGroupList.isEmpty() || (filterViewModel = getFilterViewModel()) == null) {
            return;
        }
        filterViewModel.F0();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String strC;
        com.disney.wdpro.commons.livedata.b<String> bVarL0;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.disney.wdpro.support.filter.t*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.facilityui.model.finderfilter.e eVar = com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE;
        d0 filterViewModel = getFilterViewModel();
        if (eVar.b((filterViewModel == null || (bVarL0 = filterViewModel.l0()) == null) ? null : (String) bVarL0.getValue())) {
            LinearLayout linearLayout = this.headerView;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
            String string = getString(o2.cb_reset);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strC = glueTextUtil.c(string);
        } else {
            LinearLayout linearLayout2 = this.headerView;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
            String string2 = getString(o2.cb_reset_all);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            strC = glueTextUtil2.c(string2);
        }
        getClearTextView().setText(strC);
        TextView applyTextView = getApplyTextView();
        com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
        String string3 = getString(o2.cb_apply);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        applyTextView.setText(glueTextUtil3.c(string3));
        TextView textView = this.filterClose;
        if (textView != null) {
            com.disney.wdpro.commons.utils.l glueTextUtil4 = getGlueTextUtil();
            String string4 = getString(o2.cb_cancel);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            textView.setText(glueTextUtil4.c(string4));
        }
        TextView textView2 = this.tvNoFilters;
        if (textView2 != null) {
            com.disney.wdpro.commons.utils.l glueTextUtil5 = getGlueTextUtil();
            String string5 = getString(o2.cb_finder_no_filters_found);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            textView2.setText(glueTextUtil5.c(string5));
        }
        TextView textView3 = ((t) this).titleScreenTextView;
        com.disney.wdpro.commons.utils.l glueTextUtil6 = getGlueTextUtil();
        String string6 = getString(o2.cb_filter_title);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        textView3.setText(glueTextUtil6.c(string6));
        TextView clearTextView = getClearTextView();
        com.disney.wdpro.commons.utils.l glueTextUtil7 = getGlueTextUtil();
        String string7 = getString(o2.cb_accessibility_label_separator);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String strC2 = glueTextUtil7.c(string7);
        com.disney.wdpro.commons.utils.l glueTextUtil8 = getGlueTextUtil();
        String string8 = getString(o2.cb_accessibility_button_suffix);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String strC3 = glueTextUtil8.c(string8);
        com.disney.wdpro.commons.utils.l glueTextUtil9 = getGlueTextUtil();
        String string9 = getString(o2.cb_accessibility_hint_separator);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String strC4 = glueTextUtil9.c(string9);
        com.disney.wdpro.commons.utils.l glueTextUtil10 = getGlueTextUtil();
        String string10 = getString(o2.cb_accessibility_reset_hint);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        com.disney.wdpro.support.util.b.C(clearTextView, new String[]{strC, strC2, strC3, strC4, glueTextUtil10.c(string10)});
        TextView textView4 = this.filterTitle;
        com.disney.wdpro.commons.utils.l glueTextUtil11 = getGlueTextUtil();
        String string11 = getString(o2.cb_filter_title);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        String strC5 = glueTextUtil11.c(string11);
        com.disney.wdpro.commons.utils.l glueTextUtil12 = getGlueTextUtil();
        String string12 = getString(o2.cb_accessibility_label_separator);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        String strC6 = glueTextUtil12.c(string12);
        com.disney.wdpro.commons.utils.l glueTextUtil13 = getGlueTextUtil();
        String string13 = getString(o2.cb_accessibility_heading_suffix);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        com.disney.wdpro.support.util.b.C(textView4, new String[]{strC5, strC6, glueTextUtil13.c(string13)});
        TextView textView5 = this.filterClose;
        if (textView5 != null) {
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.filters.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    g.onViewCreated$lambda$0(this.a, view2);
                }
            });
        }
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.facilityui.fragments.filters.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return g.onViewCreated$lambda$1(this.a, view2, i, keyEvent);
            }
        });
    }

    protected void setFilterTitle(int size) {
        if (!this.counterInHeaderEnabled) {
            TextView textView = ((t) this).titleScreenTextView;
            com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
            String string = getString(o2.cb_filters_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(glueTextUtil.c(string));
            return;
        }
        if (size <= 0) {
            TextView textView2 = ((t) this).titleScreenTextView;
            com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
            String string2 = getString(o2.cb_filter_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textView2.setText(glueTextUtil2.c(string2));
            return;
        }
        com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
        String string3 = getString(o2.cb_filter_title_with_counter);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strC = glueTextUtil3.c(string3);
        TextView textView3 = ((t) this).titleScreenTextView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(strC, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView3.setText(str);
    }

    public final void setGlueTextUtil(@NotNull com.disney.wdpro.commons.utils.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.glueTextUtil = lVar;
    }

    protected void setItemsToGroupView(@NotNull u filterGroup, @NotNull FilterCategoryView groupView) {
        Intrinsics.checkNotNullParameter(filterGroup, "filterGroup");
        Intrinsics.checkNotNullParameter(groupView, "groupView");
        List<w> listK1 = filterGroup.K1();
        if (!(filterGroup instanceof com.disney.wdpro.support.filter.c) || ((com.disney.wdpro.support.filter.c) filterGroup).getCategory() != gp.j.a.LOCATION || listK1 == null) {
            super.setItemsToGroupView(filterGroup, groupView);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (w wVar : listK1) {
            if (wVar instanceof DynamicLocationFilterItem) {
                String subGroup = ((DynamicLocationFilterItem) wVar).getSubGroup();
                if (linkedHashMap.containsKey(subGroup)) {
                    List list = (List) linkedHashMap.get(subGroup);
                    List listPlus = list != null ? CollectionsKt.plus(list, wVar) : null;
                    Intrinsics.checkNotNull(listPlus);
                    linkedHashMap.put(subGroup, listPlus);
                } else {
                    linkedHashMap.put(subGroup, q1.l(new w[]{wVar}));
                }
            }
        }
        groupView.setItemsByGroup(linkedHashMap);
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    protected void updateFilterItemSelection(@NotNull u group, @NotNull w filterItem, boolean checked) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(filterItem, "filterItem");
        super.updateFilterItemSelection(group, filterItem, checked);
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel != null) {
            filterViewModel.Q0(getSelectedFilterItems());
        }
    }

    protected void updateFilterTitle() {
        int size = super.getSelectedFilterItems().size();
        if (size == 0) {
            TextView textView = this.selectionsStatusTextView;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
            String string = getString(o2.cb_num_selected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strC = glueTextUtil.c(string);
            TextView textView2 = this.selectionsStatusTextView;
            if (textView2 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(strC, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            TextView textView3 = this.selectionsStatusTextView;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        setFilterTitle(size);
    }

    @Nullable
    /* JADX INFO: renamed from: getFilter, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.filter.a m403getFilter() {
        d0 filterViewModel = getFilterViewModel();
        if (filterViewModel != null) {
            return filterViewModel.X();
        }
        return null;
    }
}
