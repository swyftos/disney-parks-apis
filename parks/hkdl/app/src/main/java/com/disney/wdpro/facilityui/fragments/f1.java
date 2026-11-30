package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facilityui.activities.FilterActivity;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import ku.CategorySelectorItem;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J)\u0010,\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020!H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/f1;", "Lcom/disney/wdpro/commons/f;", "Lvo/a;", "<init>", "()V", "", "A2", "z2", "w2", "F2", "", "bottomSheetState", "I2", "(I)V", "G2", "count", "H2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "", "hidden", "onHiddenChanged", "(Z)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "()Z", "onDestroyView", "Lbp/l;", "glueTextUtil", "Lbp/l;", "y2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Liu/g1;", "finderViewModel", "Liu/g1;", "Lcom/disney/wdpro/facilityui/fragments/o;", "listFragment", "Lcom/disney/wdpro/facilityui/fragments/o;", "Lcom/disney/wdpro/facilityui/fragments/g0;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/g0;", "Lrs/h;", "binding", "Lrs/h;", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "finderBottomSheetBehavior", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1#2:262\n1586#3:263\n1661#3,3:264\n*S KotlinDebug\n*F\n+ 1 FinderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderFragment\n*L\n89#1:263\n89#1:264,3\n*E\n"})
public final class f1 extends com.disney.wdpro.commons.f implements vo.a {
    private rs.h binding;
    private FinderBottomSheetBehavior<?> finderBottomSheetBehavior;
    private iu.g1 finderViewModel;

    @Inject
    public bp.l glueTextUtil;
    private o listFragment;
    private g0 mapFragment;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", "", "newState", "", "onStateChanged", "(Landroid/view/View;I)V", "", "slideOffset", "onSlide", "(Landroid/view/View;F)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends BottomSheetBehavior.g {
        b() {
        }

        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            iu.g1 g1Var = f1.this.finderViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            g1Var.b1(slideOffset);
        }

        public void onStateChanged(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            iu.g1 g1Var = f1.this.finderViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            g1Var.c1(newState);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$c", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends com.disney.wdpro.support.views.n {
        c() {
        }

        public void onDebouncedClick(View v) {
            iu.g1 g1Var = f1.this.finderViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            g1Var.l1();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$d", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "view", "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends com.disney.wdpro.support.views.n {
        d() {
            super(1000L);
        }

        public void onDebouncedClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            f1.this.G2();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$e", "Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "Lku/e;", "item", "", "position", "", "a", "(Lku/e;I)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements CategoryAndFiltersSelectorView.b {
        e() {
        }

        @Override // com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView.b
        public void a(CategorySelectorItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            iu.g1 g1Var = f1.this.finderViewModel;
            iu.g1 g1Var2 = null;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            iu.g1 g1Var3 = f1.this.finderViewModel;
            if (g1Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                g1Var2 = g1Var3;
            }
            g1Var.j1(g1Var2.O0().get(position).getCategory());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class f implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        f(Function1 function1) {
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

    private final void A2() {
        iu.g1 g1Var = this.finderViewModel;
        iu.g1 g1Var2 = null;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        manage(g1Var.x0()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a1
            public final Object invoke(Object obj) {
                return f1.B2(this.a, (Integer) obj);
            }
        }));
        iu.g1 g1Var3 = this.finderViewModel;
        if (g1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var3 = null;
        }
        manage(g1Var3.A1()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.b1
            public final Object invoke(Object obj) {
                return f1.C2(this.a, (Boolean) obj);
            }
        }));
        iu.g1 g1Var4 = this.finderViewModel;
        if (g1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var4 = null;
        }
        manage(g1Var4.F()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.c1
            public final Object invoke(Object obj) {
                return f1.D2(this.a, (CategoryListItem) obj);
            }
        }));
        iu.g1 g1Var5 = this.finderViewModel;
        if (g1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var2 = g1Var5;
        }
        manage(g1Var2.I0()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d1
            public final Object invoke(Object obj) {
                return f1.E2(this.a, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B2(f1 f1Var, Integer num) {
        Intrinsics.checkNotNull(num);
        f1Var.I2(num.intValue());
        iu.g1 g1Var = f1Var.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = f1Var.finderBottomSheetBehavior;
        boolean z = false;
        if (finderBottomSheetBehavior != null && finderBottomSheetBehavior.u0() == 5) {
            z = true;
        }
        g1Var.x1(!z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C2(f1 f1Var, Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            f1Var.F2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D2(f1 f1Var, CategoryListItem categoryListItem) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        String strValueOf;
        iu.g1 g1Var = f1Var.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        List<CategoryListItem> listN0 = g1Var.N0();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listN0, 10));
        for (CategoryListItem categoryListItem2 : listN0) {
            String icon = categoryListItem2.getIcon();
            Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
            Integer intOrNull = StringsKt.toIntOrNull(icon, 16);
            if (intOrNull == null || (strValueOf = String.valueOf((char) intOrNull.intValue())) == null) {
                strValueOf = "";
            }
            String name = categoryListItem2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(new CategorySelectorItem(strValueOf, name, Intrinsics.areEqual(categoryListItem2.getName(), categoryListItem.getName())));
        }
        rs.h hVar = f1Var.binding;
        if (hVar != null && (categoryAndFiltersSelectorView = hVar.categoryAndFiltersSelectorView) != null) {
            categoryAndFiltersSelectorView.setCategoryItems(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2(f1 f1Var, Integer num) {
        Intrinsics.checkNotNull(num);
        f1Var.H2(num.intValue());
        return Unit.INSTANCE;
    }

    private final void F2() {
        jt.l.Companion companion = jt.l.INSTANCE;
        iu.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        companion.a(g1Var.P0()).show(getParentFragmentManager(), "CATEGORY_SELECTOR_FRAGMENT_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G2() {
        iu.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.J0();
        iu.g1 g1Var2 = this.finderViewModel;
        if (g1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var2 = null;
        }
        FilterState currentFilterState = g1Var2.getCurrentFilterState();
        if (currentFilterState != null) {
            FilterActivity.Companion companion = FilterActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            IntentNavigationEntry.b bVarT = new IntentNavigationEntry.b(companion.a(contextRequireContext, currentFilterState)).withAnimations(new p70.d()).t(9876);
            String tag = getTag();
            if (tag != null) {
                bVarT.r(tag);
            }
            Fragment parentFragment = getParentFragment() != null ? getParentFragment() : getActivity();
            if (parentFragment instanceof vo.b) {
                ((vo.b) parentFragment).navigate(null, bVarT.build());
            }
        }
    }

    private final void H2(int count) {
        TextView textView;
        TextView textView2;
        bp.l lVarY2 = y2();
        String string = getString(ls.n2.cb_filter_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = lVarY2.c(string);
        if (count > 0) {
            bp.l lVarY3 = y2();
            String string2 = getString(ls.n2.cb_accessibility_label_separator);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strC2 = lVarY3.c(string2);
            bp.l lVarY4 = y2();
            String string3 = getString(ls.n2.cb_accessibility_applied_text);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String strC3 = lVarY4.c(string3);
            bp.l lVarY5 = y2();
            String string4 = getString(ls.n2.cb_filter_title_with_counter);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String strC4 = lVarY5.c(string4);
            strC = strC + count + strC2 + strC3;
            rs.h hVar = this.binding;
            if (hVar != null && (textView2 = hVar.filterTitle) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(strC4, Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            rs.h hVar2 = this.binding;
            v80.b.e(hVar2 != null ? hVar2.filterTitle : null, strC);
        } else {
            rs.h hVar3 = this.binding;
            if (hVar3 != null && (textView = hVar3.filterTitle) != null) {
                textView.setText(strC);
            }
        }
        rs.h hVar4 = this.binding;
        v80.b.e(hVar4 != null ? hVar4.filterTitle : null, strC);
    }

    private final void I2(int bottomSheetState) {
        DrawerPillButton drawerPillButton;
        DrawerPillButton drawerPillButton2;
        CharSequence text;
        DrawerPillButton drawerPillButton3;
        DrawerPillButton drawerPillButton4;
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.Z0(bottomSheetState);
        }
        String string = null;
        if (bottomSheetState == 5) {
            rs.h hVar = this.binding;
            if (hVar != null && (drawerPillButton4 = hVar.buttonShowList) != null) {
                bp.l lVarY2 = y2();
                String string2 = getString(ls.n2.cb_finder_menu_show_list);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                drawerPillButton4.setText(lVarY2.c(string2));
            }
            rs.h hVar2 = this.binding;
            if (hVar2 != null && (drawerPillButton3 = hVar2.buttonShowList) != null) {
                DrawerPillButton.j(drawerPillButton3, y2().c("finderMap.showListIcon"), (com.disney.wdpro.support.widget.h) null, 2, (Object) null);
            }
        } else {
            rs.h hVar3 = this.binding;
            if (hVar3 != null && (drawerPillButton = hVar3.buttonShowList) != null) {
                bp.l lVarY3 = y2();
                String string3 = getString(ls.n2.cb_finder_menu_hide_list);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                drawerPillButton.setText(lVarY3.c(string3));
            }
            o oVar = this.listFragment;
            if (oVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                oVar = null;
            }
            oVar.D2();
        }
        rs.h hVar4 = this.binding;
        DrawerPillButton drawerPillButton5 = hVar4 != null ? hVar4.buttonShowList : null;
        if (hVar4 != null && (drawerPillButton2 = hVar4.buttonShowList) != null && (text = drawerPillButton2.getText()) != null) {
            string = text.toString();
        }
        v80.b.e(drawerPillButton5, string);
    }

    private final void w2() {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        TextView textView;
        DrawerPillButton drawerPillButton;
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.c0(new b());
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior2 = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior2 != null) {
            finderBottomSheetBehavior2.p1(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.e1
                public final Object invoke() {
                    return f1.x2(this.a);
                }
            });
        }
        rs.h hVar = this.binding;
        if (hVar != null && (drawerPillButton = hVar.buttonShowList) != null) {
            drawerPillButton.setOnClickListener(new c());
        }
        rs.h hVar2 = this.binding;
        if (hVar2 != null && (textView = hVar2.filterTitle) != null) {
            textView.setOnClickListener(new d());
        }
        rs.h hVar3 = this.binding;
        if (hVar3 == null || (categoryAndFiltersSelectorView = hVar3.categoryAndFiltersSelectorView) == null) {
            return;
        }
        categoryAndFiltersSelectorView.setCategorySelectorListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x2(f1 f1Var) {
        iu.g1 g1Var = f1Var.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.k1();
        return Unit.INSTANCE;
    }

    private final void z2() {
        FrameLayout frameLayout;
        rs.h hVar = this.binding;
        if (hVar != null && (frameLayout = hVar.listContainer) != null) {
            this.finderBottomSheetBehavior = FinderBottomSheetBehavior.INSTANCE.b(frameLayout);
        }
        androidx.fragment.app.m0 m0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction(...)");
        Fragment fragmentN0 = getChildFragmentManager().n0(ls.j2.finderContent);
        o oVar = null;
        if (fragmentN0 == null) {
            g0 g0VarB = g0.Companion.b(g0.INSTANCE, false, false, false, false, false, false, false, 127, null);
            this.mapFragment = g0VarB;
            int i = ls.j2.finderContent;
            if (g0VarB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
                g0VarB = null;
            }
            Intrinsics.checkNotNull(m0VarR.b(i, g0VarB));
        } else {
            this.mapFragment = (g0) fragmentN0;
        }
        Fragment fragmentN1 = getChildFragmentManager().n0(ls.j2.listContainer);
        if (fragmentN1 == null) {
            o oVarA = o.INSTANCE.a(iu.g1.class);
            this.listFragment = oVarA;
            int i2 = ls.j2.listContainer;
            if (oVarA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            } else {
                oVar = oVarA;
            }
            Intrinsics.checkNotNull(m0VarR.b(i2, oVar));
        } else {
            this.listFragment = (o) fragmentN1;
        }
        m0VarR.k();
        w2();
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
            rs.h hVar = this.binding;
            bVarK.q(hVar != null ? hVar.filterTitle : null);
        }
    }

    @Override // vo.a
    public boolean onBackPressed() {
        g0 g0Var = this.mapFragment;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            g0Var = null;
        }
        return g0Var.onBackPressed();
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.finderViewModel = (iu.g1) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.g1.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        RelativeLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        rs.h hVarC = rs.h.c(inflater, container, false);
        this.binding = hVarC;
        return (hVarC == null || (root = hVarC.getRoot()) == null) ? inflater.inflate(ls.l2.fragment_finder_home, container, false) : root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        g0 g0Var = this.mapFragment;
        iu.g1 g1Var = null;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            g0Var = null;
        }
        g0Var.onHiddenChanged(hidden);
        if (hidden) {
            iu.g1 g1Var2 = this.finderViewModel;
            if (g1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                g1Var = g1Var2;
            }
            g1Var.m1();
            return;
        }
        iu.g1 g1Var3 = this.finderViewModel;
        if (g1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var = g1Var3;
        }
        g1Var.s1();
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        iu.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.m1();
        super.onPause();
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        iu.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.s1();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        z2();
        A2();
    }

    public final bp.l y2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }
}
