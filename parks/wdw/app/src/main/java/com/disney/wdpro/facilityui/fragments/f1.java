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
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facilityui.activities.FilterActivity;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior;
import com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView;
import com.disney.wdpro.facilityui.views.category_selector.CategorySelectorItem;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.looksery.sdk.listener.AnalyticsListener;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J)\u0010,\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020!H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/f1;", "Lcom/disney/wdpro/commons/f;", "Lbn/a;", "<init>", "()V", "", "t0", "s0", "q0", "y0", "", "bottomSheetState", "B0", "(I)V", "z0", AnalyticsListener.ANALYTICS_COUNT_KEY, "A0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "", "hidden", "onHiddenChanged", "(Z)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "()Z", "onDestroyView", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/g1;", "Lcom/disney/wdpro/facilityui/fragments/o;", "listFragment", "Lcom/disney/wdpro/facilityui/fragments/o;", "Lcom/disney/wdpro/facilityui/fragments/g0;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/g0;", "Lro/h;", "binding", "Lro/h;", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "finderBottomSheetBehavior", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1#2:262\n1586#3:263\n1661#3,3:264\n*S KotlinDebug\n*F\n+ 1 FinderFragment.kt\ncom/disney/wdpro/facilityui/fragments/FinderFragment\n*L\n89#1:263\n89#1:264,3\n*E\n"})
public final class f1 extends com.disney.wdpro.commons.f implements bn.a {

    @NotNull
    public static final String CATEGORY_SELECTOR_FRAGMENT_TAG = "CATEGORY_SELECTOR_FRAGMENT_TAG";
    public static final long MULTI_TAP_PROTECTION = 1000;

    @Nullable
    private ro.h binding;

    @Nullable
    private FinderBottomSheetBehavior<?> finderBottomSheetBehavior;
    private com.disney.wdpro.facilityui.viewmodels.g1 finderViewModel;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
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
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1.this.finderViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            g1Var.P0(slideOffset);
        }

        public void onStateChanged(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1.this.finderViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            g1Var.Q0(newState);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$c", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends com.disney.wdpro.support.views.n {
        c() {
        }

        public void onDebouncedClick(View v) {
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1.this.finderViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            g1Var.b1();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$d", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "view", "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends com.disney.wdpro.support.views.n {
        d() {
            super(1000L);
        }

        public void onDebouncedClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            f1.this.z0();
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/facilityui/fragments/f1$e", "Lcom/disney/wdpro/facilityui/views/category_selector/CategoryAndFiltersSelectorView$b;", "Lcom/disney/wdpro/facilityui/views/category_selector/e;", "item", "", "position", "", "a", "(Lcom/disney/wdpro/facilityui/views/category_selector/e;I)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements CategoryAndFiltersSelectorView.b {
        e() {
        }

        @Override // com.disney.wdpro.facilityui.views.category_selector.CategoryAndFiltersSelectorView.b
        public void a(CategorySelectorItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1.this.finderViewModel;
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = null;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
                g1Var = null;
            }
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var3 = f1.this.finderViewModel;
            if (g1Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                g1Var2 = g1Var3;
            }
            g1Var.Y0(g1Var2.B0().get(position).getCategory());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class f implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        f(Function1 function1) {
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

    private final void A0(int count) {
        TextView textView;
        TextView textView2;
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string = getString(com.disney.wdpro.facilityui.o2.cb_filter_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = glueTextUtil.c(string);
        if (count > 0) {
            com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
            String string2 = getString(com.disney.wdpro.facilityui.o2.cb_accessibility_label_separator);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strC2 = glueTextUtil2.c(string2);
            com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
            String string3 = getString(com.disney.wdpro.facilityui.o2.cb_accessibility_applied_text);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String strC3 = glueTextUtil3.c(string3);
            com.disney.wdpro.commons.utils.l glueTextUtil4 = getGlueTextUtil();
            String string4 = getString(com.disney.wdpro.facilityui.o2.cb_filter_title_with_counter);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String strC4 = glueTextUtil4.c(string4);
            strC = strC + count + strC2 + strC3;
            ro.h hVar = this.binding;
            if (hVar != null && (textView2 = hVar.filterTitle) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(strC4, Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView2.setText(str);
            }
            ro.h hVar2 = this.binding;
            com.disney.wdpro.support.util.b.h(hVar2 != null ? hVar2.filterTitle : null, strC);
        } else {
            ro.h hVar3 = this.binding;
            if (hVar3 != null && (textView = hVar3.filterTitle) != null) {
                textView.setText(strC);
            }
        }
        ro.h hVar4 = this.binding;
        com.disney.wdpro.support.util.b.h(hVar4 != null ? hVar4.filterTitle : null, strC);
    }

    private final void B0(int bottomSheetState) {
        DrawerPillButton drawerPillButton;
        DrawerPillButton drawerPillButton2;
        CharSequence text;
        DrawerPillButton drawerPillButton3;
        DrawerPillButton drawerPillButton4;
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.setState(bottomSheetState);
        }
        String string = null;
        if (bottomSheetState == 5) {
            ro.h hVar = this.binding;
            if (hVar != null && (drawerPillButton4 = hVar.buttonShowList) != null) {
                com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
                String string2 = getString(com.disney.wdpro.facilityui.o2.cb_finder_menu_show_list);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                drawerPillButton4.setText(glueTextUtil.c(string2));
            }
            ro.h hVar2 = this.binding;
            if (hVar2 != null && (drawerPillButton3 = hVar2.buttonShowList) != null) {
                DrawerPillButton.j(drawerPillButton3, getGlueTextUtil().c("finderMap.showListIcon"), (com.disney.wdpro.support.widget.h) null, 2, (Object) null);
            }
        } else {
            ro.h hVar3 = this.binding;
            if (hVar3 != null && (drawerPillButton = hVar3.buttonShowList) != null) {
                com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
                String string3 = getString(com.disney.wdpro.facilityui.o2.cb_finder_menu_hide_list);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                drawerPillButton.setText(glueTextUtil2.c(string3));
            }
            o oVar = this.listFragment;
            if (oVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
                oVar = null;
            }
            oVar.x0();
        }
        ro.h hVar4 = this.binding;
        DrawerPillButton drawerPillButton5 = hVar4 != null ? hVar4.buttonShowList : null;
        if (hVar4 != null && (drawerPillButton2 = hVar4.buttonShowList) != null && (text = drawerPillButton2.getText()) != null) {
            string = text.toString();
        }
        com.disney.wdpro.support.util.b.h(drawerPillButton5, string);
    }

    private final void q0() {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        TextView textView;
        DrawerPillButton drawerPillButton;
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.addBottomSheetCallback(new b());
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior2 = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior2 != null) {
            finderBottomSheetBehavior2.c(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.e1
                public final Object invoke() {
                    return f1.r0(this.a);
                }
            });
        }
        ro.h hVar = this.binding;
        if (hVar != null && (drawerPillButton = hVar.buttonShowList) != null) {
            drawerPillButton.setOnClickListener(new c());
        }
        ro.h hVar2 = this.binding;
        if (hVar2 != null && (textView = hVar2.filterTitle) != null) {
            textView.setOnClickListener(new d());
        }
        ro.h hVar3 = this.binding;
        if (hVar3 == null || (categoryAndFiltersSelectorView = hVar3.categoryAndFiltersSelectorView) == null) {
            return;
        }
        categoryAndFiltersSelectorView.setCategorySelectorListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(f1 f1Var) {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1Var.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.Z0();
        return Unit.INSTANCE;
    }

    private final void s0() {
        FrameLayout frameLayout;
        ro.h hVar = this.binding;
        if (hVar != null && (frameLayout = hVar.listContainer) != null) {
            this.finderBottomSheetBehavior = FinderBottomSheetBehavior.INSTANCE.b(frameLayout);
        }
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        g0 g0VarO0 = getChildFragmentManager().o0(com.disney.wdpro.facilityui.k2.finderContent);
        Fragment fragment = null;
        if (g0VarO0 == null) {
            Fragment fragmentB = g0.Companion.b(g0.INSTANCE, false, false, false, false, false, false, false, 127, null);
            this.mapFragment = fragmentB;
            int i = com.disney.wdpro.facilityui.k2.finderContent;
            if (fragmentB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
                fragmentB = null;
            }
            Intrinsics.checkNotNull(n0VarR.b(i, fragmentB));
        } else {
            this.mapFragment = g0VarO0;
        }
        o oVarO0 = getChildFragmentManager().o0(com.disney.wdpro.facilityui.k2.listContainer);
        if (oVarO0 == null) {
            Fragment fragmentA = o.INSTANCE.a(com.disney.wdpro.facilityui.viewmodels.g1.class);
            this.listFragment = fragmentA;
            int i2 = com.disney.wdpro.facilityui.k2.listContainer;
            if (fragmentA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listFragment");
            } else {
                fragment = fragmentA;
            }
            Intrinsics.checkNotNull(n0VarR.b(i2, fragment));
        } else {
            this.listFragment = oVarO0;
        }
        n0VarR.k();
        q0();
    }

    private final void t0() {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.finderViewModel;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = null;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        manage(g1Var.l0()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a1
            public final Object invoke(Object obj) {
                return f1.u0(this.a, (Integer) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var3 = this.finderViewModel;
        if (g1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var3 = null;
        }
        manage(g1Var3.p1()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.b1
            public final Object invoke(Object obj) {
                return f1.v0(this.a, (Boolean) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var4 = this.finderViewModel;
        if (g1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var4 = null;
        }
        manage(g1Var4.s()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.c1
            public final Object invoke(Object obj) {
                return f1.w0(this.a, (CategoryListItem) obj);
            }
        }));
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var5 = this.finderViewModel;
        if (g1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var2 = g1Var5;
        }
        manage(g1Var2.w0()).observe(getViewLifecycleOwner(), new f(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d1
            public final Object invoke(Object obj) {
                return f1.x0(this.a, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(f1 f1Var, Integer num) {
        Intrinsics.checkNotNull(num);
        f1Var.B0(num.intValue());
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1Var.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = f1Var.finderBottomSheetBehavior;
        boolean z = false;
        if (finderBottomSheetBehavior != null && finderBottomSheetBehavior.getState() == 5) {
            z = true;
        }
        g1Var.m1(!z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(f1 f1Var, Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            f1Var.y0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(f1 f1Var, CategoryListItem categoryListItem) {
        CategoryAndFiltersSelectorView categoryAndFiltersSelectorView;
        String strValueOf;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = f1Var.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        List<CategoryListItem> listA0 = g1Var.A0();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA0, 10));
        for (CategoryListItem categoryListItem2 : listA0) {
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
        ro.h hVar = f1Var.binding;
        if (hVar != null && (categoryAndFiltersSelectorView = hVar.categoryAndFiltersSelectorView) != null) {
            categoryAndFiltersSelectorView.setCategoryItems(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(f1 f1Var, Integer num) {
        Intrinsics.checkNotNull(num);
        f1Var.A0(num.intValue());
        return Unit.INSTANCE;
    }

    private final void y0() {
        com.disney.wdpro.facilityui.fragments.finder.l.Companion companion = com.disney.wdpro.facilityui.fragments.finder.l.INSTANCE;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        companion.a(g1Var.C0()).show(getParentFragmentManager(), "CATEGORY_SELECTOR_FRAGMENT_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0() {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.x0();
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = this.finderViewModel;
        if (g1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var2 = null;
        }
        FilterState currentFilterState = g1Var2.getCurrentFilterState();
        if (currentFilterState != null) {
            FilterActivity.Companion companion = FilterActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            IntentNavigationEntry.b bVarV = new IntentNavigationEntry.b(companion.a(contextRequireContext, currentFilterState)).withAnimations(new com.disney.wdpro.support.anim.f()).v(FilterActivity.FILTER_REQUEST_CODE);
            String tag = getTag();
            if (tag != null) {
                bVarV.s(tag);
            }
            Fragment parentFragment = getParentFragment() != null ? getParentFragment() : getActivity();
            if (parentFragment instanceof bn.b) {
                ((bn.b) parentFragment).navigate((String) null, bVarV.m());
            }
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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
            com.disney.wdpro.support.util.b bVarU = com.disney.wdpro.support.util.b.u(getContext());
            ro.h hVar = this.binding;
            bVarU.B(hVar != null ? hVar.filterTitle : null);
        }
    }

    public boolean onBackPressed() {
        g0 g0Var = this.mapFragment;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            g0Var = null;
        }
        return g0Var.onBackPressed();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.finderViewModel = (com.disney.wdpro.facilityui.viewmodels.g1) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.g1.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        RelativeLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ro.h hVarC = ro.h.c(inflater, container, false);
        this.binding = hVarC;
        return (hVarC == null || (root = hVarC.getRoot()) == null) ? inflater.inflate(com.disney.wdpro.facilityui.m2.fragment_finder_home, container, false) : root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        g0 g0Var = this.mapFragment;
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = null;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapFragment");
            g0Var = null;
        }
        g0Var.onHiddenChanged(hidden);
        if (hidden) {
            com.disney.wdpro.facilityui.viewmodels.g1 g1Var2 = this.finderViewModel;
            if (g1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            } else {
                g1Var = g1Var2;
            }
            g1Var.pause();
            return;
        }
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var3 = this.finderViewModel;
        if (g1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            g1Var = g1Var3;
        }
        g1Var.resume();
    }

    public void onPause() {
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.pause();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        com.disney.wdpro.facilityui.viewmodels.g1 g1Var = this.finderViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
            g1Var = null;
        }
        g1Var.resume();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        s0();
        t0();
    }
}
