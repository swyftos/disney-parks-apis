package com.disney.wdpro.facilityui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import co.CategoryItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import com.disney.wdpro.facilityui.views.category_selector.CategorySelectorItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/w1;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "e0", "b0", "m0", "n0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/util/x;", "glyphValidator", "Lcom/disney/wdpro/facilityui/util/x;", "c0", "()Lcom/disney/wdpro/facilityui/util/x;", "setGlyphValidator", "(Lcom/disney/wdpro/facilityui/util/x;)V", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "genericMapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "Lcom/disney/wdpro/facilityui/viewmodels/d0;", "filterViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/d0;", "Lbo/b;", "binding", "Lbo/b;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderMapHeaderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderMapHeaderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderMapHeaderFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1586#2:167\n1661#2,3:168\n1#3:171\n*S KotlinDebug\n*F\n+ 1 FinderMapHeaderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderMapHeaderFragment\n*L\n90#1:167\n90#1:168,3\n*E\n"})
public final class w1 extends com.disney.wdpro.commons.f {

    @NotNull
    public static final String CATEGORY_SELECTOR_FRAGMENT_TAG = "CATEGORY_SELECTOR_FRAGMENT_TAG";
    public static final long MULTI_TAP_PROTECTION = 1000;

    @Nullable
    private bo.b binding;
    private com.disney.wdpro.facilityui.viewmodels.d0 filterViewModel;
    private com.disney.wdpro.facilityui.viewmodels.c2 genericMapViewModel;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    public com.disney.wdpro.facilityui.util.x glyphValidator;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/w1$b", "Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "Lcom/disney/wdpro/facilityui/views/category_selector/e;", "item", "", "position", "", "a", "(Lcom/disney/wdpro/facilityui/views/category_selector/e;I)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CategoryAndFiltersSelectorView.b {
        b() {
        }

        @Override // com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView.b
        public void a(CategorySelectorItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            com.disney.wdpro.facilityui.viewmodels.c2 c2Var = w1.this.genericMapViewModel;
            com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = null;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            com.disney.wdpro.facilityui.viewmodels.c2 c2Var3 = w1.this.genericMapViewModel;
            if (c2Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            } else {
                c2Var2 = c2Var3;
            }
            c2Var.L0(c2Var2.Y().get(position).getCategory());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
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

    private final void b0() {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        bo.b bVar = this.binding;
        if (bVar == null || (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) == null) {
            return;
        }
        categoryAndFiltersSelectorView.setCategorySelectorListener(new b());
    }

    private final void e0() {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.genericMapViewModel;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        manage(c2Var.u1()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.p1
            public final Object invoke(Object obj) {
                return w1.f0(this.a, (Boolean) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        manage(c2Var3.W()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.q1
            public final Object invoke(Object obj) {
                return w1.g0(this.a, (CategoryItem) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var4 = this.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var4 = null;
        }
        manage(c2Var4.b0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.r1
            public final Object invoke(Object obj) {
                return w1.h0(this.a, (Integer) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.d0 d0Var = this.filterViewModel;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var = null;
        }
        manage(d0Var.Z()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.s1
            public final Object invoke(Object obj) {
                return w1.i0(this.a, (FilterState) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.d0 d0Var2 = this.filterViewModel;
        if (d0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var2 = null;
        }
        manage(d0Var2.i0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.t1
            public final Object invoke(Object obj) {
                return w1.j0(this.a, (List) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.d0 d0Var3 = this.filterViewModel;
        if (d0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var3 = null;
        }
        manage(d0Var3.l0()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.u1
            public final Object invoke(Object obj) {
                return w1.k0(this.a, (String) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var5 = this.genericMapViewModel;
        if (c2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var5;
        }
        manage(c2Var2.K()).observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.v1
            public final Object invoke(Object obj) {
                return w1.l0(this.a, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(w1 w1Var, Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            w1Var.m0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(w1 w1Var, CategoryItem categoryItem) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = w1Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        List<CategoryItem> listN = c2Var.N();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listN, 10));
        for (CategoryItem categoryItem2 : listN) {
            arrayList.add(new CategorySelectorItem(com.disney.wdpro.facilityui.util.d.b(categoryItem2.getIcon(), w1Var.c0(), (char) 0, 4, null), categoryItem2.getName(), Intrinsics.areEqual(categoryItem2.getName(), categoryItem.getName())));
        }
        bo.b bVar = w1Var.binding;
        if (bVar != null && (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) != null) {
            categoryAndFiltersSelectorView.setCategoryItems(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(w1 w1Var, Integer num) {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = w1Var.genericMapViewModel;
        com.disney.wdpro.facilityui.viewmodels.d0 d0Var = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        FilterState fVarI0 = c2Var.i0();
        if (fVarI0 != null) {
            com.disney.wdpro.facilityui.viewmodels.d0 d0Var2 = w1Var.filterViewModel;
            if (d0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                d0Var2 = null;
            }
            d0Var2.r0(fVarI0);
        }
        com.disney.wdpro.facilityui.viewmodels.d0 d0Var3 = w1Var.filterViewModel;
        if (d0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
        } else {
            d0Var = d0Var3;
        }
        d0Var.F0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(w1 w1Var, FilterState fVar) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        bo.b bVar = w1Var.binding;
        if (bVar != null && (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) != null) {
            com.disney.wdpro.facilityui.viewmodels.d0 d0Var = w1Var.filterViewModel;
            if (d0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                d0Var = null;
            }
            categoryAndFiltersSelectorView.setFilterItems(d0Var.a0());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(w1 w1Var, List list) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        bo.b bVar = w1Var.binding;
        if (bVar != null && (categoryAndFiltersSelectorView = bVar.categoryAndFiltersSelectorView) != null) {
            com.disney.wdpro.facilityui.viewmodels.d0 d0Var = w1Var.filterViewModel;
            if (d0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                d0Var = null;
            }
            categoryAndFiltersSelectorView.setFilterItems(d0Var.a0());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(w1 w1Var, String str) {
        if (!com.disney.wdpro.facilityui.model.finderfilter.e.INSTANCE.d(str)) {
            w1Var.n0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(w1 w1Var, Integer num) {
        com.disney.wdpro.facilityui.viewmodels.d0 d0Var = w1Var.filterViewModel;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            d0Var = null;
        }
        d0Var.K0(num);
        return Unit.INSTANCE;
    }

    private final void m0() {
        com.disney.wdpro.facilityui.fragments.finder.v.Companion aVar = com.disney.wdpro.facilityui.fragments.finder.v.INSTANCE;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        aVar.a((CategoryItem) c2Var.W().getValue()).show(getParentFragmentManager(), "CATEGORY_SELECTOR_FRAGMENT_TAG");
    }

    private final void n0() {
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.genericMapViewModel;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.d0();
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var3;
        }
        FilterState fVarI0 = c2Var2.i0();
        if (fVarI0 != null) {
            com.disney.wdpro.facilityui.fragments.filters.k.INSTANCE.a(fVarI0).show(getParentFragmentManager(), com.disney.wdpro.facilityui.fragments.filters.k.TAG);
        }
    }

    @NotNull
    public final com.disney.wdpro.facilityui.util.x c0() {
        com.disney.wdpro.facilityui.util.x xVar = this.glyphValidator;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glyphValidator");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (data != null && requestCode == 9876 && resultCode == -1) {
            com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(getContext());
            bo.b bVar = this.binding;
            bVarR.y(bVar != null ? bVar.categoryAndFiltersSelectorView : null);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.genericMapViewModel = (com.disney.wdpro.facilityui.viewmodels.c2) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.c2.class);
        this.filterViewModel = (com.disney.wdpro.facilityui.viewmodels.d0) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.d0.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        RelativeLayout relativeLayoutB;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        bo.b bVarC = bo.b.c(inflater, container, false);
        this.binding = bVarC;
        return (bVarC == null || (relativeLayoutB = bVarC.getRoot()) == null) ? inflater.inflate(com.disney.wdpro.facilityui.l2.finder_header_layout, container, false) : relativeLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        b0();
        e0();
    }
}
