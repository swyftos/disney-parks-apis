package com.disney.wdpro.facilityui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku.CategorySelectorItem;
import ts.CategoryItem;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/w1;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "z2", "x2", "H2", "I2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "Lbp/l;", "glueTextUtil", "Lbp/l;", "getGlueTextUtil", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lgu/x;", "glyphValidator", "Lgu/x;", "y2", "()Lgu/x;", "setGlyphValidator", "(Lgu/x;)V", "Liu/c2;", "genericMapViewModel", "Liu/c2;", "Liu/d0;", "filterViewModel", "Liu/d0;", "Lrs/b;", "binding", "Lrs/b;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderMapHeaderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderMapHeaderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderMapHeaderFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1586#2:167\n1661#2,3:168\n1#3:171\n*S KotlinDebug\n*F\n+ 1 FinderMapHeaderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderMapHeaderFragment\n*L\n90#1:167\n90#1:168,3\n*E\n"})
public final class w1 extends com.disney.wdpro.commons.f {
    private rs.b binding;
    private iu.d0 filterViewModel;
    private iu.c2 genericMapViewModel;

    @Inject
    public bp.l glueTextUtil;

    @Inject
    public gu.x glyphValidator;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/w1$b", "Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "Lku/e;", "item", "", "position", "", "a", "(Lku/e;I)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CategoryAndFiltersSelectorView.b {
        b() {
        }

        @Override // com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView.b
        public void a(CategorySelectorItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            iu.c2 c2Var = w1.this.genericMapViewModel;
            iu.c2 c2Var2 = null;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            iu.c2 c2Var3 = w1.this.genericMapViewModel;
            if (c2Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            } else {
                c2Var2 = c2Var3;
            }
            c2Var.X0(c2Var2.k0().get(position).getCategory());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A2(w1 w1Var, Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            w1Var.H2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B2(w1 w1Var, CategoryItem categoryItem) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        iu.c2 c2Var = w1Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        List<CategoryItem> listA0 = c2Var.a0();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA0, 10));
        for (CategoryItem categoryItem2 : listA0) {
            arrayList.add(new CategorySelectorItem(gu.d.b(categoryItem2.getIcon(), w1Var.y2(), (char) 0, 4, null), categoryItem2.getName(), Intrinsics.areEqual(categoryItem2.getName(), categoryItem.getName())));
        }
        rs.b bVar = w1Var.binding;
        if (bVar != null && (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) != null) {
            categoryAndFiltersSelectorView.setCategoryItems(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C2(w1 w1Var, Integer num) {
        iu.c2 c2Var = w1Var.genericMapViewModel;
        iu.d0 d0Var = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        FilterState fVarU0 = c2Var.u0();
        if (fVarU0 != null) {
            iu.d0 d0Var2 = w1Var.filterViewModel;
            if (d0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                d0Var2 = null;
            }
            d0Var2.D0(fVarU0);
        }
        iu.d0 d0Var3 = w1Var.filterViewModel;
        if (d0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
        } else {
            d0Var = d0Var3;
        }
        d0Var.S0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D2(w1 w1Var, FilterState fVar) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        rs.b bVar = w1Var.binding;
        if (bVar != null && (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) != null) {
            iu.d0 d0Var = w1Var.filterViewModel;
            if (d0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                d0Var = null;
            }
            categoryAndFiltersSelectorView.setFilterItems(d0Var.m0());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2(w1 w1Var, List list) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        rs.b bVar = w1Var.binding;
        if (bVar != null && (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) != null) {
            iu.d0 d0Var = w1Var.filterViewModel;
            if (d0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                d0Var = null;
            }
            categoryAndFiltersSelectorView.setFilterItems(d0Var.m0());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(w1 w1Var, String str) {
        if (!com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.d(str)) {
            w1Var.I2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(w1 w1Var, Integer num) {
        iu.d0 d0Var = w1Var.filterViewModel;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var = null;
        }
        d0Var.W0(num);
        return Unit.INSTANCE;
    }

    private final void H2() {
        jt.v.Companion aVar = jt.v.INSTANCE;
        iu.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        aVar.a((CategoryItem) c2Var.i0().getValue()).show(getParentFragmentManager(), "CATEGORY_SELECTOR_FRAGMENT_TAG");
    }

    private final void I2() {
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.p0();
        iu.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var3;
        }
        FilterState fVarU0 = c2Var2.u0();
        if (fVarU0 != null) {
            ht.k.INSTANCE.a(fVarU0).show(getParentFragmentManager(), "FinderFiltersBottomSheetFragment");
        }
    }

    private final void x2() {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        rs.b bVar = this.binding;
        if (bVar == null || (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) == null) {
            return;
        }
        categoryAndFiltersSelectorView.setCategorySelectorListener(new b());
    }

    private final void z2() {
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        manage(c2Var.H1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.p1
            public final Object invoke(Object obj) {
                return w1.A2(this.a, (Boolean) obj);
            }
        }));
        iu.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        manage(c2Var3.i0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.q1
            public final Object invoke(Object obj) {
                return w1.B2(this.a, (CategoryItem) obj);
            }
        }));
        iu.c2 c2Var4 = this.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var4 = null;
        }
        manage(c2Var4.n0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.r1
            public final Object invoke(Object obj) {
                return w1.C2(this.a, (Integer) obj);
            }
        }));
        iu.d0 d0Var = this.filterViewModel;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var = null;
        }
        manage(d0Var.l0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.s1
            public final Object invoke(Object obj) {
                return w1.D2(this.a, (FilterState) obj);
            }
        }));
        iu.d0 d0Var2 = this.filterViewModel;
        if (d0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var2 = null;
        }
        manage(d0Var2.u0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.t1
            public final Object invoke(Object obj) {
                return w1.E2(this.a, (List) obj);
            }
        }));
        iu.d0 d0Var3 = this.filterViewModel;
        if (d0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var3 = null;
        }
        manage(d0Var3.x0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.u1
            public final Object invoke(Object obj) {
                return w1.F2(this.a, (String) obj);
            }
        }));
        iu.c2 c2Var5 = this.genericMapViewModel;
        if (c2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var5;
        }
        manage(c2Var2.X()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.v1
            public final Object invoke(Object obj) {
                return w1.G2(this.a, (Integer) obj);
            }
        }));
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (data != null && requestCode == 9876 && resultCode == -1) {
            v80.b bVarK = v80.b.k(getContext());
            rs.b bVar = this.binding;
            bVarK.q(bVar != null ? bVar.categoryAndFiltersSelectorView : null);
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.genericMapViewModel = (iu.c2) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.c2.class);
        this.filterViewModel = (iu.d0) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.d0.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        RelativeLayout relativeLayoutB;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        rs.b bVarC = rs.b.c(inflater, container, false);
        this.binding = bVarC;
        return (bVarC == null || (relativeLayoutB = bVarC.getRoot()) == null) ? inflater.inflate(ls.l2.finder_header_layout, container, false) : relativeLayoutB;
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        x2();
        z2();
    }

    public final gu.x y2() {
        gu.x xVar = this.glyphValidator;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glyphValidator");
        return null;
    }
}
