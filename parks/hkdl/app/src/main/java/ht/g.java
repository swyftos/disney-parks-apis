package ht;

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
import com.disney.wdpro.facilityui.model.finderfilter.DynamicLocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.support.filter.FilterCategoryView;
import com.google.common.collect.u0;
import com.google.common.collect.w0;
import e80.s;
import iu.d0;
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
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001X\b\u0016\u0018\u0000 [2\u00020\u0001:\u0002\\]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J'\u0010+\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u001fH\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0003J\u000f\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u0010\u0003J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u000eH\u0014¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0014¢\u0006\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001d\u0010W\u001a\u0004\u0018\u00010R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006^"}, d2 = {"Lht/g;", "Le80/b;", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "", "m3", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "r3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "I2", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "y2", "z2", "onResume", "", "Lcom/disney/wdpro/support/filter/FilterCategoryView;", "B2", "()Ljava/util/List;", "Le80/a;", "c3", "()Le80/a;", "Le80/r;", "group", "Le80/s;", "filterItem", "", "checked", "a3", "(Le80/r;Le80/s;Z)V", "filterGroup", "groupView", "Y2", "(Le80/r;Lcom/disney/wdpro/support/filter/FilterCategoryView;)V", "N2", "b3", "size", "X2", "(I)V", "Lcom/disney/wdpro/support/filter/FilterCategoryView$c;", "K2", "()Lcom/disney/wdpro/support/filter/FilterCategoryView$c;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lbp/l;", "glueTextUtil", "Lbp/l;", "q3", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Landroid/widget/TextView;", "filterClose", "Landroid/widget/TextView;", "filterTitle", "tvNoFilters", "selectionsStatusTextView", "Landroid/widget/LinearLayout;", "headerView", "Landroid/widget/LinearLayout;", "counterInHeaderEnabled", "Z", "Liu/d0;", "filterViewModel$delegate", "Lkotlin/Lazy;", "p3", "()Liu/d0;", "filterViewModel", "ht/g$c", "filterCategoryViewListener", "Lht/g$c;", "Companion", "b", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaymaxFilterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaymaxFilterFragment.kt\ncom/disney/wdpro/facilityui/fragments/filters/BaymaxFilterFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,331:1\n777#2:332\n873#2,2:333\n*S KotlinDebug\n*F\n+ 1 BaymaxFilterFragment.kt\ncom/disney/wdpro/facilityui/fragments/filters/BaymaxFilterFragment\n*L\n253#1:332\n253#1:333,2\n*E\n"})
public class g extends e80.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TextView filterClose;
    private TextView filterTitle;

    @Inject
    public bp.l glueTextUtil;
    private LinearLayout headerView;
    private TextView selectionsStatusTextView;
    private TextView tvNoFilters;

    @Inject
    public u1.c viewModelFactory;
    private boolean counterInHeaderEnabled = true;

    /* JADX INFO: renamed from: filterViewModel$delegate, reason: from kotlin metadata */
    private final Lazy filterViewModel = LazyKt.lazy(new Function0() { // from class: ht.f
        public final Object invoke() {
            return g.o3(this.a);
        }
    });
    private final c filterCategoryViewListener = new c();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lht/g$a;", "Lcom/disney/wdpro/support/filter/b$b;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "", "g1", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a extends com.disney.wdpro.support.filter.b.b {
        void g1(FilterState filterState);
    }

    /* JADX INFO: renamed from: ht.g$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lht/g$b;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "filterState", "", "usePillStyle", "showCounterInHeader", "Lht/g;", "a", "(Lcom/disney/wdpro/facilityui/model/finderfilter/f;ZZ)Lht/g;", "", "FILTER_STATE", "Ljava/lang/String;", "COUNTER_IN_HEADER", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g b(Companion companion, FilterState filterState, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = true;
            }
            return companion.a(filterState, z, z2);
        }

        public final g a(FilterState filterState, boolean usePillStyle, boolean showCounterInHeader) {
            Intrinsics.checkNotNullParameter(filterState, "filterState");
            Bundle bundle = new Bundle();
            bundle.putSerializable("USE_PILL_STYLE_KEY", Boolean.valueOf(usePillStyle));
            bundle.putSerializable("filterState", filterState);
            bundle.putSerializable("counterInHeader", Boolean.valueOf(showCounterInHeader));
            g gVar = new g();
            gVar.setArguments(bundle);
            return gVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ht/g$c", "Lcom/disney/wdpro/support/filter/FilterCategoryView$c;", "Lcom/disney/wdpro/support/filter/FilterCategoryView$f;", "state", "", "a", "(Lcom/disney/wdpro/support/filter/FilterCategoryView$f;)V", "Le80/s;", "filterItem", "", "isChecked", "b", "(Le80/s;Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements FilterCategoryView.c {
        c() {
        }

        public void a(FilterCategoryView.f state) {
            d0 d0VarP3;
            if (state != FilterCategoryView.f.EXPANDED || (d0VarP3 = g.this.p3()) == null) {
                return;
            }
            d0VarP3.d0("Filter_ShowMore");
        }

        public void b(s filterItem, boolean isChecked) {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    private final void m3(FilterState filterState) {
        com.disney.wdpro.support.filter.b.b bVarH2 = H2(getActivity());
        a aVar = bVarH2 instanceof a ? (a) bVarH2 : null;
        if (aVar != null) {
            aVar.g1(filterState);
        }
    }

    static /* synthetic */ void n3(g gVar, FilterState filterState, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeFilters");
        }
        if ((i & 1) != 0) {
            filterState = null;
        }
        gVar.m3(filterState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 o3(g gVar) {
        r activity = gVar.getActivity();
        if (activity != null) {
            return (d0) v1.d(activity, gVar.getViewModelFactory()).a(d0.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d0 p3() {
        return (d0) this.filterViewModel.getValue();
    }

    private final void r3() {
        to.b<FilterState> bVarL0;
        m0<Boolean> m0VarI0;
        m0<List<e80.r>> m0VarU0;
        d0 d0VarP3 = p3();
        if (d0VarP3 != null && (m0VarU0 = d0VarP3.u0()) != null) {
            m0VarU0.observe(this, new d(new Function1() { // from class: ht.c
                public final Object invoke(Object obj) {
                    return g.s3(this.a, (List) obj);
                }
            }));
        }
        d0 d0VarP4 = p3();
        if (d0VarP4 != null && (m0VarI0 = d0VarP4.i0()) != null) {
            m0VarI0.observe(this, new d(new Function1() { // from class: ht.d
                public final Object invoke(Object obj) {
                    return g.t3(this.a, (Boolean) obj);
                }
            }));
        }
        d0 d0VarP5 = p3();
        if (d0VarP5 == null || (bVarL0 = d0VarP5.l0()) == null) {
            return;
        }
        bVarL0.observe(this, new d(new Function1() { // from class: ht.e
            public final Object invoke(Object obj) {
                return g.u3(this.a, (FilterState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s3(g gVar, List list) {
        boolean zB0;
        to.b<String> bVarX0;
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            gVar.J2().clear();
            d0 d0VarP3 = gVar.p3();
            w0<e80.r, s> w0VarV0 = d0VarP3 != null ? d0VarP3.v0() : null;
            if (w0VarV0 != null) {
                super.e3(com.google.common.collect.k.M(w0VarV0));
            }
            d0 d0VarP4 = gVar.p3();
            String str = (d0VarP4 == null || (bVarX0 = d0VarP4.x0()) == null) ? null : (String) bVarX0.getValue();
            if (com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.b(str)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    e80.r rVar = (e80.r) obj;
                    d0 d0VarP5 = gVar.p3();
                    if (d0VarP5 != null) {
                        Intrinsics.checkNotNull(str);
                        zB0 = d0.b0(d0VarP5, str, rVar, null, 4, null);
                    } else {
                        zB0 = false;
                    }
                    if (zB0) {
                        arrayList.add(obj);
                    }
                }
                d0 d0VarP6 = gVar.p3();
                gVar.S2(arrayList, d0VarP6 != null ? d0VarP6.getMaxContractedRows() : null);
            } else {
                d0 d0VarP7 = gVar.p3();
                gVar.S2(list, d0VarP7 != null ? d0VarP7.getMaxContractedRows() : null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t3(g gVar, Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i = zBooleanValue ? 0 : 8;
            gVar.F2().setVisibility(i);
            gVar.E2().setVisibility(i);
            TextView textView = gVar.tvNoFilters;
            if (textView != null) {
                textView.setVisibility(zBooleanValue ? 8 : 0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u3(g gVar, FilterState filterState) {
        Intrinsics.checkNotNullParameter(filterState, "it");
        gVar.m3(filterState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v3(g gVar, View view) {
        n3(gVar, null, 1, null);
        d0 d0VarP3 = gVar.p3();
        if (d0VarP3 != null) {
            d0VarP3.V(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w3(g gVar, View view, int i, KeyEvent keyEvent) {
        if (4 == i && keyEvent.getAction() == 1) {
            n3(gVar, null, 1, null);
            d0 d0VarP3 = gVar.p3();
            if (d0VarP3 != null) {
                w0<e80.r, s> w0VarD3 = super.d3();
                Intrinsics.checkNotNullExpressionValue(w0VarD3, "getSelectedFilterItems(...)");
                d0VarP3.S(w0VarD3);
            }
            d0 d0VarP4 = gVar.p3();
            if (d0VarP4 != null) {
                d0.W(d0VarP4, false, 1, null);
            }
        }
        return true;
    }

    protected List<FilterCategoryView> B2() {
        List<String> listA0;
        d0 d0VarP3 = p3();
        if (d0VarP3 != null && (listA0 = d0VarP3.A0()) != null && !listA0.isEmpty()) {
            J2().addAll(d0VarP3.A0());
        }
        List<FilterCategoryView> listB2 = super/*com.disney.wdpro.support.filter.b*/.B2();
        for (FilterCategoryView filterCategoryView : listB2) {
            bp.l lVarQ3 = q3();
            String string = getString(n2.cb_contract_options);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strC = lVarQ3.c(string);
            bp.l lVarQ4 = q3();
            String string2 = getString(n2.cb_contract_options_icon);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strC2 = lVarQ4.c(string2);
            bp.l lVarQ5 = q3();
            String string3 = getString(n2.cb_expand_options);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String strC3 = lVarQ5.c(string3);
            bp.l lVarQ6 = q3();
            String string4 = getString(n2.cb_expand_options_icon);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            filterCategoryView.z(strC, strC2, strC3, lVarQ6.c(string4));
        }
        Intrinsics.checkNotNull(listB2);
        return listB2;
    }

    protected int I2() {
        return l2.finder_filter_fragment;
    }

    protected FilterCategoryView.c K2() {
        return this.filterCategoryViewListener;
    }

    public void N2() {
        v80.b.k(getContext()).q(this.filterClose);
    }

    protected void X2(int size) {
        if (!this.counterInHeaderEnabled) {
            TextView textView = ((com.disney.wdpro.support.filter.b) this).titleScreenTextView;
            bp.l lVarQ3 = q3();
            String string = getString(n2.cb_filters_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(lVarQ3.c(string));
            return;
        }
        if (size <= 0) {
            TextView textView2 = ((com.disney.wdpro.support.filter.b) this).titleScreenTextView;
            bp.l lVarQ4 = q3();
            String string2 = getString(n2.cb_filter_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textView2.setText(lVarQ4.c(string2));
            return;
        }
        bp.l lVarQ5 = q3();
        String string3 = getString(n2.cb_filter_title_with_counter);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strC = lVarQ5.c(string3);
        TextView textView3 = ((com.disney.wdpro.support.filter.b) this).titleScreenTextView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(strC, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView3.setText(str);
    }

    protected void Y2(e80.r filterGroup, FilterCategoryView groupView) {
        Intrinsics.checkNotNullParameter(filterGroup, "filterGroup");
        Intrinsics.checkNotNullParameter(groupView, "groupView");
        List<s> listW1 = filterGroup.W1();
        if (!(filterGroup instanceof e80.c) || ((e80.c) filterGroup).f0() != au.j.a.LOCATION || listW1 == null) {
            super.Y2(filterGroup, groupView);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (s sVar : listW1) {
            if (sVar instanceof DynamicLocationFilterItem) {
                String subGroup = ((DynamicLocationFilterItem) sVar).getSubGroup();
                if (linkedHashMap.containsKey(subGroup)) {
                    List list = (List) linkedHashMap.get(subGroup);
                    List listPlus = list != null ? CollectionsKt.plus(list, sVar) : null;
                    Intrinsics.checkNotNull(listPlus);
                    linkedHashMap.put(subGroup, listPlus);
                } else {
                    linkedHashMap.put(subGroup, u0.k(new s[]{sVar}));
                }
            }
        }
        groupView.setItemsByGroup(linkedHashMap);
    }

    protected void a3(e80.r group, s filterItem, boolean checked) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(filterItem, "filterItem");
        super.a3(group, filterItem, checked);
        d0 d0VarP3 = p3();
        if (d0VarP3 != null) {
            d0VarP3.c1(d3());
        }
    }

    protected void b3() {
        int size = super.d3().size();
        if (size == 0) {
            TextView textView = this.selectionsStatusTextView;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            bp.l lVarQ3 = q3();
            String string = getString(n2.cb_num_selected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strC = lVarQ3.c(string);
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
        X2(size);
    }

    /* JADX INFO: renamed from: c3, reason: merged with bridge method [inline-methods] */
    public e80.a G2() {
        d0 d0VarP3 = p3();
        if (d0VarP3 != null) {
            return d0VarP3.k0();
        }
        return null;
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        Serializable serializable;
        Serializable serializable2;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (serializable2 = arguments.getSerializable("filterState")) != null) {
            FilterState filterState = (FilterState) serializable2;
            if (savedInstanceState != null) {
                d0 d0VarP3 = p3();
                if (d0VarP3 != null) {
                    w0<e80.r, s> w0VarD3 = d3();
                    Intrinsics.checkNotNullExpressionValue(w0VarD3, "getSelectedFilterItems(...)");
                    d0VarP3.U0(filterState, w0VarD3);
                }
            } else {
                d0 d0VarP4 = p3();
                if (d0VarP4 != null) {
                    d0VarP4.D0(filterState);
                }
            }
            r3();
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (serializable = arguments2.getSerializable("counterInHeader")) == null) {
            return;
        }
        this.counterInHeaderEnabled = ((Boolean) serializable).booleanValue();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super/*com.disney.wdpro.support.filter.b*/.onCreateView(inflater, container, savedInstanceState);
        this.filterClose = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(j2.filter_close) : null;
        this.tvNoFilters = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(j2.tv_no_filters) : null;
        this.filterTitle = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(j2.filter_title) : null;
        this.selectionsStatusTextView = viewOnCreateView != null ? (TextView) viewOnCreateView.findViewById(j2.selections_status_text_view) : null;
        this.headerView = viewOnCreateView != null ? (LinearLayout) viewOnCreateView.findViewById(j2.filters_text_container) : null;
        return viewOnCreateView;
    }

    public void onResume() {
        d0 d0VarP3;
        super/*com.disney.wdpro.support.filter.b*/.onResume();
        d0 d0VarP4 = p3();
        if (d0VarP4 != null) {
            d0VarP4.K0();
        }
        if (!((com.disney.wdpro.support.filter.b) this).filterGroupList.isEmpty() || (d0VarP3 = p3()) == null) {
            return;
        }
        d0VarP3.S0();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strC;
        to.b<String> bVarX0;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.disney.wdpro.support.filter.b*/.onViewCreated(view, savedInstanceState);
        com.disney.wdpro.facilityui.model.finderfilter.e eVar = com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE;
        d0 d0VarP3 = p3();
        if (eVar.b((d0VarP3 == null || (bVarX0 = d0VarP3.x0()) == null) ? null : (String) bVarX0.getValue())) {
            LinearLayout linearLayout = this.headerView;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            bp.l lVarQ3 = q3();
            String string = getString(n2.cb_reset);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            strC = lVarQ3.c(string);
        } else {
            LinearLayout linearLayout2 = this.headerView;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            bp.l lVarQ4 = q3();
            String string2 = getString(n2.cb_reset_all);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            strC = lVarQ4.c(string2);
        }
        F2().setText(strC);
        TextView textViewE2 = E2();
        bp.l lVarQ5 = q3();
        String string3 = getString(n2.cb_apply);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        textViewE2.setText(lVarQ5.c(string3));
        TextView textView = this.filterClose;
        if (textView != null) {
            bp.l lVarQ6 = q3();
            String string4 = getString(n2.cb_cancel);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            textView.setText(lVarQ6.c(string4));
        }
        TextView textView2 = this.tvNoFilters;
        if (textView2 != null) {
            bp.l lVarQ7 = q3();
            String string5 = getString(n2.cb_finder_no_filters_found);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            textView2.setText(lVarQ7.c(string5));
        }
        TextView textView3 = ((com.disney.wdpro.support.filter.b) this).titleScreenTextView;
        bp.l lVarQ8 = q3();
        String string6 = getString(n2.cb_filter_title);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        textView3.setText(lVarQ8.c(string6));
        TextView textViewF2 = F2();
        bp.l lVarQ9 = q3();
        String string7 = getString(n2.cb_accessibility_label_separator);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String strC2 = lVarQ9.c(string7);
        bp.l lVarQ10 = q3();
        String string8 = getString(n2.cb_accessibility_button_suffix);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String strC3 = lVarQ10.c(string8);
        bp.l lVarQ11 = q3();
        String string9 = getString(n2.cb_accessibility_hint_separator);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String strC4 = lVarQ11.c(string9);
        bp.l lVarQ12 = q3();
        String string10 = getString(n2.cb_accessibility_reset_hint);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        v80.b.r(textViewF2, new String[]{strC, strC2, strC3, strC4, lVarQ12.c(string10)});
        TextView textView4 = this.filterTitle;
        bp.l lVarQ13 = q3();
        String string11 = getString(n2.cb_filter_title);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        String strC5 = lVarQ13.c(string11);
        bp.l lVarQ14 = q3();
        String string12 = getString(n2.cb_accessibility_label_separator);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        String strC6 = lVarQ14.c(string12);
        bp.l lVarQ15 = q3();
        String string13 = getString(n2.cb_accessibility_heading_suffix);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        v80.b.r(textView4, new String[]{strC5, strC6, lVarQ15.c(string13)});
        TextView textView5 = this.filterClose;
        if (textView5 != null) {
            textView5.setOnClickListener(new View.OnClickListener() { // from class: ht.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    g.v3(this.a, view2);
                }
            });
        }
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(new View.OnKeyListener() { // from class: ht.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return g.w3(this.a, view2, i, keyEvent);
            }
        });
    }

    public final bp.l q3() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    protected void y2() {
        super/*com.disney.wdpro.support.filter.b*/.y2();
        d0 d0VarP3 = p3();
        if (d0VarP3 != null) {
            w0<e80.r, s> w0VarD3 = super.d3();
            Intrinsics.checkNotNullExpressionValue(w0VarD3, "getSelectedFilterItems(...)");
            d0VarP3.S(w0VarD3);
        }
        d0 d0VarP4 = p3();
        if (d0VarP4 != null) {
            d0.W(d0VarP4, false, 1, null);
        }
    }

    protected void z2() {
        to.b<String> bVarX0;
        d0 d0VarP3 = p3();
        String str = (d0VarP3 == null || (bVarX0 = d0VarP3.x0()) == null) ? null : (String) bVarX0.getValue();
        if (com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.b(str)) {
            w0<e80.r, s> w0VarD3 = super.d3();
            d0 d0VarP4 = p3();
            if (d0VarP4 != null) {
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(w0VarD3);
                d0VarP4.P0(str, w0VarD3);
            }
            d0 d0VarP5 = p3();
            if (d0VarP5 != null) {
                Intrinsics.checkNotNull(w0VarD3);
                d0VarP5.S(w0VarD3);
            }
        } else {
            super/*com.disney.wdpro.support.filter.b*/.z2();
        }
        d0 d0VarP6 = p3();
        if (d0VarP6 != null) {
            d0VarP6.d0("Filter_Reset");
        }
    }
}
