package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/v2;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTVendorListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorListFragment.kt\ncom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1062:1\n106#2,15:1063\n1#3:1078\n262#4,2:1079\n262#4,2:1081\n262#4,2:1083\n262#4,2:1085\n262#4,2:1087\n262#4,2:1089\n262#4,2:1091\n262#4,2:1093\n262#4,2:1095\n262#4,2:1097\n262#4,2:1099\n262#4,2:1101\n262#4,2:1103\n262#4,2:1105\n262#4,2:1107\n262#4,2:1109\n283#4,2:1111\n262#4,2:1113\n283#4,2:1115\n262#4,2:1117\n*S KotlinDebug\n*F\n+ 1 OTVendorListFragment.kt\ncom/onetrust/otpublishers/headless/UI/fragment/OTVendorListFragment\n*L\n88#1:1063,15\n717#1:1079,2\n718#1:1081,2\n719#1:1083,2\n720#1:1085,2\n721#1:1087,2\n732#1:1089,2\n733#1:1091,2\n736#1:1093,2\n737#1:1095,2\n738#1:1097,2\n751#1:1099,2\n752#1:1101,2\n753#1:1103,2\n754#1:1105,2\n755#1:1107,2\n884#1:1109,2\n885#1:1111,2\n887#1:1113,2\n888#1:1115,2\n909#1:1117,2\n*E\n"})
public final class v2 extends com.google.android.material.bottomsheet.b {

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.Helper.c a;

    @NotNull
    public final Lazy b;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a c;

    @Nullable
    public OTConfiguration d;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.Helper.m e;

    @Nullable
    public com.google.android.material.bottomsheet.b f;

    @Nullable
    public OTPublishersHeadlessSDK g;
    public h1 h;
    public s i;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l j;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d k;
    public p0 l;
    public com.onetrust.otpublishers.headless.UI.adapter.i0 m;
    public com.onetrust.otpublishers.headless.UI.adapter.s0 n;
    public com.onetrust.otpublishers.headless.UI.adapter.p0 o;
    public static final /* synthetic */ KProperty<Object>[] q = {Reflection.property1(new PropertyReference1Impl(v2.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0))};

    @NotNull
    public static final a p = new a();

    public static final class a {
        @NotNull
        public static v2 a(@Nullable com.onetrust.otpublishers.headless.Internal.Event.a aVar, @Nullable OTConfiguration oTConfiguration) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Bundle bundleA = t4.e.a(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)});
            v2 v2Var = new v2();
            v2Var.setArguments(bundleA);
            v2Var.c = aVar;
            v2Var.d = oTConfiguration;
            return v2Var;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, com.onetrust.otpublishers.headless.databinding.c> {
        public static final b l = new b();

        public b() {
            super(1, com.onetrust.otpublishers.headless.databinding.c.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0);
        }

        public final Object invoke(Object obj) {
            SwitchCompat switchCompatA;
            RecyclerView recyclerViewA;
            SearchView searchViewA;
            TabLayout tabLayoutA;
            View viewA;
            CoordinatorLayout coordinatorLayout = (View) obj;
            Intrinsics.checkNotNullParameter(coordinatorLayout, "p0");
            int i = mi0.d.main_layout;
            View viewA2 = z9.b.a(coordinatorLayout, i);
            if (viewA2 == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayout.getResources().getResourceName(i)));
            }
            int i2 = mi0.d.VL_page_title;
            TextView textView = (TextView) z9.b.a(viewA2, i2);
            if (textView != null && (switchCompatA = z9.b.a(viewA2, (i2 = mi0.d.all_consent_toggle))) != null) {
                i2 = mi0.d.all_leg_int_toggle;
                if (z9.b.a(viewA2, i2) != null) {
                    i2 = mi0.d.allow_all_layout;
                    if (((LinearLayout) z9.b.a(viewA2, i2)) != null) {
                        i2 = mi0.d.allow_all_toggle;
                        if (z9.b.a(viewA2, i2) != null) {
                            i2 = mi0.d.back_from_vendorlist;
                            ImageView imageView = (ImageView) z9.b.a(viewA2, i2);
                            if (imageView != null) {
                                i2 = mi0.d.consent_text;
                                if (((TextView) z9.b.a(viewA2, i2)) != null) {
                                    i2 = mi0.d.filter_vendors;
                                    ImageView imageView2 = (ImageView) z9.b.a(viewA2, i2);
                                    if (imageView2 != null) {
                                        i2 = mi0.d.footer_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) z9.b.a(viewA2, i2);
                                        if (relativeLayout != null) {
                                            i2 = mi0.d.leg_int_text;
                                            if (((TextView) z9.b.a(viewA2, i2)) != null && (recyclerViewA = z9.b.a(viewA2, (i2 = mi0.d.rv_vendors_list))) != null) {
                                                i2 = mi0.d.search_bar_layout;
                                                if (((LinearLayout) z9.b.a(viewA2, i2)) != null && (searchViewA = z9.b.a(viewA2, (i2 = mi0.d.search_vendor))) != null && (tabLayoutA = z9.b.a(viewA2, (i2 = mi0.d.tab_layout))) != null) {
                                                    i2 = mi0.d.vendor_allow_all_title;
                                                    TextView textView2 = (TextView) z9.b.a(viewA2, i2);
                                                    if (textView2 != null) {
                                                        i2 = mi0.d.vendors_confirm_choices_btn;
                                                        Button button = (Button) z9.b.a(viewA2, i2);
                                                        if (button != null) {
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) viewA2;
                                                            i2 = mi0.d.view2;
                                                            if (z9.b.a(viewA2, i2) != null && (viewA = z9.b.a(viewA2, (i2 = mi0.d.view3))) != null) {
                                                                return new com.onetrust.otpublishers.headless.databinding.c(coordinatorLayout, new com.onetrust.otpublishers.headless.databinding.i(relativeLayout2, textView, switchCompatA, imageView, imageView2, relativeLayout, recyclerViewA, searchViewA, tabLayoutA, textView2, button, relativeLayout2, viewA));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewA2.getResources().getResourceName(i2)));
        }
    }

    public static final class c implements SearchView.m {
        public c() {
        }

        public final boolean a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "newText");
            if (str.length() != 0) {
                com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2.this.b.getValue();
                dVar.getClass();
                Intrinsics.checkNotNullParameter(str, "newSearchQuery");
                dVar.d = str;
                dVar.B();
                return false;
            }
            v2 v2Var = v2.this;
            a aVar = v2.p;
            com.onetrust.otpublishers.headless.UI.viewmodel.d dVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
            dVar2.getClass();
            Intrinsics.checkNotNullParameter("", "newSearchQuery");
            dVar2.d = "";
            dVar2.B();
            return false;
        }

        public final boolean b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2.this.b.getValue();
            dVar.getClass();
            Intrinsics.checkNotNullParameter(str, "newSearchQuery");
            dVar.d = str;
            dVar.B();
            return false;
        }
    }

    public static final class d implements androidx.lifecycle.s0, FunctionAdapter {
        public final /* synthetic */ Lambda a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.a = (Lambda) function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(this.a, ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<Fragment> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            return v2.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<androidx.lifecycle.x1> {
        public final /* synthetic */ e l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.l = eVar;
        }

        public final Object invoke() {
            return v2.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<androidx.lifecycle.w1> {
        public final /* synthetic */ Lazy l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.l = lazy;
        }

        public final Object invoke() {
            return androidx.fragment.app.s0.a(this.l).getViewModelStore();
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class h extends Lambda implements Function0<z5.a> {
        public final /* synthetic */ Lazy l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Lazy lazy) {
            super(0);
            this.l = lazy;
        }

        public final Object invoke() {
            androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(this.l);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public static final class i extends Lambda implements Function0<androidx.lifecycle.u1.c> {
        public i() {
            super(0);
        }

        public final Object invoke() {
            Application application = v2.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.UI.viewmodel.d.a(application);
        }
    }

    public v2() {
        b bVar = b.l;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "viewBindingFactory");
        this.a = new com.onetrust.otpublishers.headless.UI.Helper.c(this, bVar);
        i iVar = new i();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e()));
        this.b = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.UI.viewmodel.d.class), new g(lazy), new h(lazy), iVar);
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.m();
        new com.onetrust.otpublishers.headless.UI.UIProperty.h();
        new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        new com.onetrust.otpublishers.headless.UI.UIProperty.c();
        new com.onetrust.otpublishers.headless.UI.UIProperty.c();
    }

    public static final void A0(v2 v2Var, View view) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.VENDOR_LIST_CONFIRM, OTVendorUtils.CONSENT_TYPE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVar.e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = v2Var.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(14);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = v2Var.c;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.VENDOR_LIST_CONFIRM;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = v2Var.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = v2Var.c;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar2);
        v2Var.dismiss();
        com.google.android.material.bottomsheet.b bVar3 = v2Var.f;
        if (bVar3 != null) {
            bVar3.a(1);
        }
        ((Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).k)).clear();
    }

    public static final void B0(v2 v2Var, com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar2;
        Context context;
        Drawable drawableMutate;
        v2Var.getClass();
        v2Var.m = new com.onetrust.otpublishers.headless.UI.adapter.i0(mVar, v2Var.d, new x2(v2Var), new y2(v2Var));
        v2Var.h0().b.i.addTab(v2Var.h0().b.i.newTab().v(mVar.o).u(0));
        if (((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).b.C()) {
            v2Var.n = new com.onetrust.otpublishers.headless.UI.adapter.s0(mVar, v2Var.d, new z2(v2Var), new a3(v2Var));
            v2Var.h0().b.i.addTab(v2Var.h0().b.i.newTab().v(mVar.p).u(1));
        }
        if (((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).b.c.h()) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                v2Var.h0().b.i.addTab(v2Var.h0().b.i.newTab().v(mVar.q).u(2));
            } else {
                com.onetrust.otpublishers.headless.Internal.Helper.s0 s0VarB = new com.onetrust.otpublishers.headless.Internal.Helper.s0(v2Var.requireContext()).b();
                Intrinsics.checkNotNullExpressionValue(s0VarB, "getVendorLabels(...)");
                v2Var.h0().b.i.addTab(v2Var.h0().b.i.newTab().v(s0VarB.a).u(2));
            }
            if (!com.onetrust.otpublishers.headless.Internal.Helper.k0.h(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).b.B())) {
                com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
                dVar.getClass();
                Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "newMode");
                dVar.i.setValue(OTVendorListMode.GENERAL);
            }
            mVar2 = mVar;
            v2Var.o = new com.onetrust.otpublishers.headless.UI.adapter.p0(mVar2, v2Var.d, ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).b.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false), new com.onetrust.otpublishers.headless.UI.fragment.a(v2Var), new com.onetrust.otpublishers.headless.UI.fragment.b(v2Var));
        } else {
            mVar2 = mVar;
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        if (dVar2.x()) {
            TabLayout.f tabAt = v2Var.h0().b.i.getTabAt(v2Var.h0().b.i.getTabCount() - 1);
            if (tabAt != null) {
                tabAt.n();
            }
            v2Var.L0(mVar2);
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, (String) com.onetrust.otpublishers.headless.UI.extensions.j.a(dVar2.i), true)) {
            v2Var.y0();
        } else {
            v2Var.O0(mVar2);
        }
        int iB = com.onetrust.otpublishers.headless.cmp.ui.b.b(0, mVar2.b.v.b);
        View childAt = v2Var.h0().b.i.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        v2Var.h0().b.i.setTabTextColors(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, mVar2.b.r.c), com.onetrust.otpublishers.headless.cmp.ui.b.b(0, mVar2.b.v.f()));
        int selectedTabPosition = v2Var.h0().b.i.getSelectedTabPosition();
        int tabCount = v2Var.h0().b.i.getTabCount();
        int i2 = 0;
        while (true) {
            if (i2 >= tabCount) {
                break;
            }
            Context context2 = v2Var.getContext();
            if (context2 != null) {
                Drawable drawable = androidx.core.content.a.getDrawable(context2, mi0.c.ot_tab_button_bg);
                drawableMutate = drawable != null ? drawable.mutate() : null;
                if (drawableMutate != null) {
                    drawableMutate.setColorFilter(0, PorterDuff.Mode.SRC_IN);
                }
                viewGroup.getChildAt(i2).setBackground(drawableMutate);
            }
            i2++;
        }
        if (selectedTabPosition != -1 && (context = v2Var.getContext()) != null) {
            Drawable drawable2 = androidx.core.content.a.getDrawable(context, mi0.c.ot_tab_button_bg);
            drawableMutate = drawable2 != null ? drawable2.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(iB, PorterDuff.Mode.SRC_IN);
            }
            viewGroup.getChildAt(selectedTabPosition).setBackground(drawableMutate);
        }
        v2Var.h0().b.i.addOnTabSelectedListener(new w2(v2Var, mVar2, iB, viewGroup));
    }

    public static final boolean C0(v2 v2Var) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter("", "newSearchQuery");
        dVar.d = "";
        dVar.B();
        return false;
    }

    public static final void G0(v2 v2Var) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).B();
    }

    public static final void K0(v2 v2Var, View view) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        Fragment fragment = v2Var.h;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeListFragment");
            fragment = null;
        }
        if (fragment.isAdded()) {
            return;
        }
        fragment.q = (String) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).i);
        Fragment fragment3 = v2Var.h;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeListFragment");
        } else {
            fragment2 = fragment3;
        }
        fragment2.show(v2Var.requireActivity().getSupportFragmentManager().r().u(fragment2), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public static final void M0(v2 v2Var) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        v2Var.h0().b.h.G(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).d, true);
    }

    public static final void k0(v2 v2Var) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).B();
    }

    public static final void l0(final v2 v2Var, DialogInterface dialogInterface) {
        com.onetrust.otpublishers.headless.UI.UIProperty.a0 a0Var;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = v2Var.e;
        androidx.fragment.app.r rVarRequireActivity = v2Var.requireActivity();
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(rVarRequireActivity, aVar);
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).h.getValue();
        if (mVar2 != null && (a0Var = mVar2.u) != null && (cVar = a0Var.a) != null) {
            aVar.setTitle(cVar.e);
        }
        aVar.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i2, KeyEvent keyEvent) {
                return v2.x0(this.a, dialogInterface2, i2, keyEvent);
            }
        });
    }

    public static final void m0(v2 v2Var, View view) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = v2Var.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = v2Var.c;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        v2Var.dismiss();
        com.google.android.material.bottomsheet.b bVar2 = v2Var.f;
        if (bVar2 != null) {
            bVar2.a(3);
        }
        ((Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).k)).clear();
    }

    public static final void o0(v2 v2Var, com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = v2Var.h0().b;
        iVar.c.setContentDescription(mVar.r);
        iVar.c.setChecked(true);
        com.onetrust.otpublishers.headless.databinding.i iVar2 = v2Var.h0().b;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = v2Var.e;
        Context contextRequireContext = v2Var.requireContext();
        SwitchCompat switchCompat = iVar2.c;
        String str = mVar.f;
        String str2 = mVar.g;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, str, str2);
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = mVar.i;
        Button button = iVar.k;
        Intrinsics.checkNotNullExpressionValue(button, "vendorsConfirmChoicesBtn");
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        String str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.j.a(dVar.h)).i.b;
        String str4 = null;
        if (str3 == null || str3.length() == 0) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.j.a(dVar.h)).t;
        }
        String str5 = mVar.j;
        OTConfiguration oTConfiguration = v2Var.d;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(hVar, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = hVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.a.b(button, nVar, oTConfiguration);
        button.setText(hVar.g);
        com.onetrust.otpublishers.headless.UI.extensions.n.j(button, nVar.b);
        String str6 = hVar.c;
        if (str6 != null && str6.length() != 0) {
            str4 = str6;
        }
        if (str4 != null) {
            str5 = str4;
        }
        Intrinsics.checkNotNullParameter(button, "<this>");
        if (str5 != null && str5.length() != 0) {
            button.setTextColor(Color.parseColor(str5));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.k(button.getContext(), button, hVar, str3, hVar.d);
        iVar.d.setColorFilter(Color.parseColor(mVar.s), PorterDuff.Mode.SRC_IN);
        iVar.d.setContentDescription(mVar.b.z.b());
    }

    public static final void p0(v2 v2Var, com.onetrust.otpublishers.headless.UI.DataModels.m mVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        Intrinsics.checkNotNullParameter(mVar, "$vendorListData");
        OTLogger.c("OneTrust", "onCreateViewSetOnCheckedChangeListener " + z);
        com.onetrust.otpublishers.headless.databinding.i iVar = v2Var.h0().b;
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = v2Var.e;
            Context contextRequireContext = v2Var.requireContext();
            SwitchCompat switchCompat = iVar.c;
            String str = mVar.f;
            String str2 = mVar.g;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = v2Var.e;
        Context contextRequireContext2 = v2Var.requireContext();
        SwitchCompat switchCompat2 = iVar.c;
        String str3 = mVar.f;
        String str4 = mVar.h;
        mVar3.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat2, str3, str4);
    }

    public static final void q0(v2 v2Var, com.onetrust.otpublishers.headless.databinding.i iVar, View view) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        Intrinsics.checkNotNullParameter(iVar, "$this_with");
        boolean zIsChecked = iVar.c.isChecked();
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVar.e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateAllVendorsConsentLocal((String) com.onetrust.otpublishers.headless.UI.extensions.j.a(dVar.i), zIsChecked);
        }
        dVar.B();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    public static final void r0(v2 v2Var, String str, boolean z, String str2) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<List<com.onetrust.otpublishers.headless.UI.DataModels.j>> r0Var;
        List mutableList;
        com.onetrust.otpublishers.headless.UI.DataModels.l lVar;
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter(str2, "vendorMode");
        Intrinsics.checkNotNullParameter(str, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVar.e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(str2, str, z);
        }
        Intrinsics.checkNotNullParameter(str2, "vendorMode");
        Intrinsics.checkNotNullParameter(str, "id");
        int iHashCode = str2.hashCode();
        com.onetrust.otpublishers.headless.UI.DataModels.j jVar = null;
        Object obj = null;
        if (iHashCode != -1240244679) {
            if (iHashCode != -80148248) {
                if (iHashCode == 104010 && str2.equals(OTVendorListMode.IAB)) {
                    r0Var = dVar.m;
                } else {
                    r0Var = null;
                }
            } else if (str2.equals(OTVendorListMode.GENERAL)) {
                r0Var = dVar.o;
            } else {
                r0Var = null;
            }
        } else if (str2.equals(OTVendorListMode.GOOGLE)) {
            r0Var = dVar.n;
        } else {
            r0Var = null;
        }
        if (r0Var != null) {
            List list = (List) r0Var.getValue();
            if (list != null) {
                Intrinsics.checkNotNull(list);
                mutableList = CollectionsKt.toMutableList(list);
            } else {
                mutableList = null;
            }
            if (mutableList != null) {
                for (Object obj2 : mutableList) {
                    if (Intrinsics.areEqual(((com.onetrust.otpublishers.headless.UI.DataModels.j) obj2).a, str)) {
                        obj = obj2;
                        break;
                    }
                }
                jVar = (com.onetrust.otpublishers.headless.UI.DataModels.j) obj;
            }
            if (jVar != null) {
                com.onetrust.otpublishers.headless.UI.DataModels.l.a.getClass();
                if (z) {
                    lVar = com.onetrust.otpublishers.headless.UI.DataModels.l.Grant;
                } else {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    lVar = com.onetrust.otpublishers.headless.UI.DataModels.l.Deny;
                }
                Intrinsics.checkNotNullParameter(lVar, "<set-?>");
                jVar.c = lVar;
            }
            r0Var.setValue(mutableList);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        bVar.e = str2;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = v2Var.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = v2Var.c;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = v2Var.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = v2Var.c;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar2);
        if (z) {
            com.onetrust.otpublishers.headless.UI.viewmodel.d dVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
            dVar2.getClass();
            Intrinsics.checkNotNullParameter(str2, "mode");
            OTVendorUtils oTVendorUtils = dVar2.f;
            if (oTVendorUtils != null) {
                oTVendorUtils.updateSelectAllButtonStatus(str2);
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue();
        dVar3.getClass();
        Intrinsics.checkNotNullParameter(str2, "mode");
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB) ? dVar3.y() : Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE) ? StringsKt.equals(OTVendorListMode.GOOGLE, (String) com.onetrust.otpublishers.headless.UI.extensions.j.a(dVar3.i), true) : dVar3.x()) {
            v2Var.h0().b.c.setChecked(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    public static final void s0(v2 v2Var, Map map) {
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVarC;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVarB;
        String strB;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVarC2;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVarC3;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVarB3;
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).t(map);
        v2Var.w0(!map.isEmpty(), (com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).w()));
        String strA = null;
        if (map.isEmpty()) {
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).w().getValue();
            if (mVar == null || (aVarC3 = mVar.c()) == null || (mVarB3 = aVarC3.b()) == null) {
                strB = null;
            } else {
                strB = mVarB3.c();
            }
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).w().getValue();
            if (mVar2 == null || (aVarC = mVar2.c()) == null || (mVarB = aVarC.b()) == null) {
                strB = null;
            } else {
                strB = mVarB.b();
            }
        }
        ImageView imageView = v2Var.h0().b.e;
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).w().getValue();
        if (mVar3 != null && (aVarC2 = mVar3.c()) != null && (mVarB2 = aVarC2.b()) != null) {
            strA = mVarB2.a();
        }
        imageView.setContentDescription(strB + " " + strA);
    }

    public static final boolean x0(v2 v2Var, DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(v2Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i2 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = v2Var.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = v2Var.c;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        v2Var.dismiss();
        com.google.android.material.bottomsheet.b bVar2 = v2Var.f;
        if (bVar2 != null) {
            bVar2.a(3);
        }
        ((Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) v2Var.b.getValue()).k)).clear();
        return true;
    }

    public final boolean D0(String str, String str2) {
        if (!Intrinsics.areEqual(str, OTVendorListMode.IAB)) {
            return false;
        }
        Fragment fragment = null;
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            Fragment fragment2 = this.i;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsDetailsFragment");
                fragment2 = null;
            }
            if (fragment2.isAdded() || getActivity() == null) {
                return true;
            }
            s sVar = this.i;
            if (sVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsDetailsFragment");
                sVar = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
            if (oTPublishersHeadlessSDK != null) {
                sVar.A = oTPublishersHeadlessSDK;
            }
            sVar.p0 = this.c;
            sVar.setArguments(t4.e.a(new Pair[]{TuplesKt.to("vendorId", str2)}));
            sVar.R = new s.b() { // from class: com.onetrust.otpublishers.headless.UI.fragment.l2
                @Override // com.onetrust.otpublishers.headless.UI.fragment.s.b
                public final void a() {
                    v2.G0(this.a);
                }
            };
            Fragment fragment3 = this.i;
            if (fragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsDetailsFragment");
            } else {
                fragment = fragment3;
            }
            fragment.show(requireActivity().getSupportFragmentManager().r().u(fragment), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            return false;
        }
        Fragment fragment4 = this.j;
        if (fragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
            fragment4 = null;
        }
        if (!fragment4.isAdded() && getActivity() != null) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l lVar = this.j;
            if (lVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
                lVar = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
            if (oTPublishersHeadlessSDK2 != null) {
                lVar.getClass();
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
                lVar.z = oTPublishersHeadlessSDK2;
            }
            lVar.n0 = this.c;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).g;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                aVar = null;
            }
            lVar.q0 = aVar;
            lVar.setArguments(t4.e.a(new Pair[]{TuplesKt.to("vendorId", str2)}));
            lVar.Q = new k(this);
            Fragment fragment5 = this.j;
            if (fragment5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
            } else {
                fragment = fragment5;
            }
            fragment.show(requireActivity().getSupportFragmentManager().r().u(fragment), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        }
        return true;
    }

    public final void E0() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.j2
            @Override // java.lang.Runnable
            public final void run() {
                v2.M0(this.a);
            }
        });
    }

    public final void F0(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        SearchView searchView = h0().b.h;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new c());
        searchView.setOnCloseListener(new SearchView.l() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o2
            public final boolean a() {
                return v2.C0(this.a);
            }
        });
        SearchView searchView2 = h0().b.h;
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVar = mVar.n;
        String str = bVar.i;
        if (str != null && str.length() != 0) {
            searchView2.setQueryHint(bVar.i);
        }
        String str2 = bVar.b;
        if (str2 != null && str2.length() != 0) {
            ((EditText) searchView2.findViewById(i.f.search_src_text)).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, bVar.b));
        }
        String str3 = bVar.c;
        if (str3 != null && str3.length() != 0) {
            ((EditText) searchView2.findViewById(i.f.search_src_text)).setHintTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, bVar.c));
        }
        View viewFindViewById = searchView2.findViewById(i.f.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.a((TextView) viewFindViewById);
        View viewFindViewById2 = searchView2.findViewById(i.f.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = bVar.j.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.d((TextView) viewFindViewById2, nVar, this.d);
        String str4 = bVar.d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView2.findViewById(i.f.search_mag_icon)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, bVar.d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = bVar.f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView2.findViewById(i.f.search_close_btn)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, bVar.f), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById3 = searchView2.findViewById(i.f.search_edit_frame);
        viewFindViewById3.setBackgroundResource(mi0.c.ot_search_border);
        String str6 = bVar.g;
        String str7 = bVar.e;
        String str8 = bVar.a;
        String str9 = bVar.h;
        GradientDrawable gradientDrawable = new GradientDrawable();
        com.onetrust.otpublishers.headless.cmp.constants.a.a(str6, OTUXParamsKeys.OT_UX_BORDER_WIDTH);
        if (str6 != null) {
            gradientDrawable.setStroke(Integer.parseInt(str6), com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str7));
        }
        gradientDrawable.setShape(0);
        com.onetrust.otpublishers.headless.cmp.constants.a.a(str8, "bgColor");
        if (str8 != null) {
            gradientDrawable.setColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str8));
        }
        com.onetrust.otpublishers.headless.cmp.constants.a.a(str9, "radius");
        if (str9 != null) {
            if (str9.length() <= 0) {
                str9 = null;
            }
            if (str9 != null) {
                gradientDrawable.setCornerRadius(Float.parseFloat(str9));
            }
        }
        viewFindViewById3.setBackground(gradientDrawable);
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(viewFindViewById3.getContext())) {
            viewFindViewById3.setLayoutDirection(1);
        }
    }

    public final void L0(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = h0().b;
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "newMode");
        dVar.i.setValue(OTVendorListMode.GENERAL);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).B();
        ImageView imageView = iVar.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "filterVendors");
        imageView.setVisibility(0);
        SearchView searchView = iVar.h;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchVendor");
        searchView.setVisibility(0);
        RecyclerView recyclerView = iVar.g;
        RecyclerView.h hVar = this.o;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generalVendorAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        boolean z = mVar.m;
        SwitchCompat switchCompat = iVar.c;
        Intrinsics.checkNotNullExpressionValue(switchCompat, "allConsentToggle");
        switchCompat.setVisibility(z ? 0 : 8);
        TextView textView = iVar.j;
        Intrinsics.checkNotNullExpressionValue(textView, "vendorAllowAllTitle");
        textView.setVisibility(z ? 0 : 8);
        View view = iVar.m;
        Intrinsics.checkNotNullExpressionValue(view, "view3");
        view.setVisibility(z ? 0 : 8);
        w0(!((Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).l)).isEmpty(), mVar);
    }

    public final void O0(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = h0().b;
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.IAB, "newMode");
        dVar.i.setValue(OTVendorListMode.IAB);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).B();
        ImageView imageView = iVar.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "filterVendors");
        imageView.setVisibility(0);
        SearchView searchView = iVar.h;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchVendor");
        searchView.setVisibility(0);
        SwitchCompat switchCompat = iVar.c;
        Intrinsics.checkNotNullExpressionValue(switchCompat, "allConsentToggle");
        switchCompat.setVisibility(0);
        TextView textView = iVar.j;
        Intrinsics.checkNotNullExpressionValue(textView, "vendorAllowAllTitle");
        textView.setVisibility(0);
        View view = iVar.m;
        Intrinsics.checkNotNullExpressionValue(view, "view3");
        view.setVisibility(0);
        RecyclerView recyclerView = iVar.g;
        RecyclerView.h hVar = this.m;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        w0(((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).A(), mVar);
    }

    public final com.onetrust.otpublishers.headless.databinding.c h0() {
        return (com.onetrust.otpublishers.headless.databinding.c) this.a.getValue(this, q[0]);
    }

    public final void j0(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        String strC;
        com.onetrust.otpublishers.headless.databinding.i iVar = h0().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVarB = mVar.c().b();
        Intrinsics.checkNotNullExpressionValue(mVarB, "getFilterIconProperty(...)");
        if ((((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).A() && ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).y()) || (((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).z() && ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).x())) {
            Drawable drawable = iVar.e.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            com.onetrust.otpublishers.headless.UI.extensions.c.a(drawable, mVar.a());
            w0(true, mVar);
            OTLogger.c("VendorsList", "selectedFilterMap = " + ((Map) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).v())).size());
            strC = mVarB.b();
        } else {
            w0(false, mVar);
            strC = mVarB.c();
        }
        Intrinsics.checkNotNull(strC);
        iVar.e.setContentDescription(strC + "  " + mVarB.a());
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVarB = mVar.b();
        String strH = zVarB != null ? zVarB.H() : null;
        if (strH == null || strH.length() == 0) {
            return;
        }
        ImageView imageView = iVar.e;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVarB2 = mVar.b();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(zVarB2 != null ? zVarB2.H() : null, imageView);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        LinkedHashMap linkedHashMap;
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue();
        Bundle arguments = getArguments();
        dVar.getClass();
        if (arguments != null) {
            String str = (arguments.containsKey("generalVendors") && arguments.getBoolean("generalVendors")) ? OTVendorListMode.GENERAL : OTVendorListMode.IAB;
            Intrinsics.checkNotNullParameter(str, "newMode");
            dVar.i.setValue(str);
            String string = arguments.getString("PURPOSE_MAP");
            Map map = dVar.y() ? (Map) dVar.k.getValue() : (Map) dVar.l.getValue();
            if (map == null || map.isEmpty()) {
                if (string == null || string.length() == 0 || Intrinsics.areEqual(string, "{}")) {
                    linkedHashMap = null;
                } else {
                    String strSubstring = string.substring(1, string.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    String[] strArr = (String[]) StringsKt.split$default(strSubstring, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : strArr) {
                        String[] strArr2 = (String[]) StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                        String str3 = strArr2[0];
                        int length = str3.length() - 1;
                        int i2 = 0;
                        boolean z = false;
                        while (i2 <= length) {
                            boolean z2 = Intrinsics.compare(str3.charAt(!z ? i2 : length), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z2) {
                                i2++;
                            } else {
                                z = true;
                            }
                        }
                        String string2 = str3.subSequence(i2, length + 1).toString();
                        String str4 = strArr2[1];
                        int length2 = str4.length() - 1;
                        int i3 = 0;
                        boolean z3 = false;
                        while (i3 <= length2) {
                            boolean z4 = Intrinsics.compare(str4.charAt(!z3 ? i3 : length2), 32) <= 0;
                            if (z3) {
                                if (!z4) {
                                    break;
                                } else {
                                    length2--;
                                }
                            } else if (z4) {
                                i3++;
                            } else {
                                z3 = true;
                            }
                        }
                        linkedHashMap.put(string2, str4.subSequence(i3, length2 + 1).toString());
                    }
                }
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                dVar.t(linkedHashMap);
            }
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.m2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                v2.l0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.e;
        Context contextRequireContext = requireContext();
        int i2 = mi0.e.fragment_ot_vendors_list;
        mVar.getClass();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(contextRequireContext, layoutInflater, viewGroup, i2);
        Intrinsics.checkNotNullExpressionValue(viewD, "getOTView(...)");
        return viewD;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        OTVendorUtils oTVendorUtils = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).f;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(null);
            Unit unit = Unit.INSTANCE;
        }
        this.c = null;
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.d);
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue();
        com.onetrust.otpublishers.headless.cmp.constants.a.a(getContext(), "context OTVendorListFragment");
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            if (this.g == null) {
                this.g = new OTPublishersHeadlessSDK(context);
            }
            com.onetrust.otpublishers.headless.cmp.constants.a.a(this.g, "this@OTVendorListFragment.otPublishersHeadlessSDK");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.g;
            if (oTPublishersHeadlessSDK != null) {
                dVar.getClass();
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                dVar.e = oTPublishersHeadlessSDK;
                dVar.f = oTPublishersHeadlessSDK.getOtVendorUtils();
            }
            if (dVar.u(iA)) {
                dVar.h.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.c(this)));
                dVar.k.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.d(dVar, this)));
                dVar.l.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.e(dVar, this)));
                dVar.m.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.f(this)));
                dVar.n.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.g(this)));
                dVar.o.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.h(this)));
                dVar.j.observe(getViewLifecycleOwner(), new d(new com.onetrust.otpublishers.headless.UI.fragment.i(this)));
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorsList", getContext(), view);
                OTConfiguration oTConfiguration = this.d;
                s sVar = new s();
                Bundle bundle2 = new Bundle();
                bundle2.putString("string", OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                sVar.setArguments(bundle2);
                sVar.m0 = oTConfiguration;
                Intrinsics.checkNotNullExpressionValue(sVar, "newInstance(...)");
                this.i = sVar;
                OTConfiguration oTConfiguration2 = this.d;
                p0 p0Var = new p0();
                Bundle bundle3 = new Bundle();
                bundle3.putString("string", OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                p0Var.setArguments(bundle3);
                p0Var.w = oTConfiguration2;
                Intrinsics.checkNotNullExpressionValue(p0Var, "newInstance(...)");
                this.l = p0Var;
                OTConfiguration oTConfiguration3 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "string");
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l lVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l();
                Bundle bundle4 = new Bundle();
                bundle4.putString("string", OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                lVar.setArguments(bundle4);
                lVar.Z = oTConfiguration3;
                this.j = lVar;
                OTConfiguration oTConfiguration4 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG, "string");
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d dVar2 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d();
                Bundle bundle5 = new Bundle();
                bundle5.putString("string", OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                dVar2.setArguments(bundle5);
                dVar2.w = oTConfiguration4;
                this.k = dVar2;
                E0();
                return;
            }
        }
        dismiss();
    }

    public final void t0(@Nullable com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x xVar) {
        this.f = xVar;
    }

    public final void u0(String str, String str2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        Fragment fragmentC = null;
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
            if ((oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorDetails(str2, str) : null) == null && (oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
        }
        if (D0(str2, str)) {
            return;
        }
        if (Intrinsics.areEqual(str2, OTVendorListMode.GENERAL)) {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                Fragment fragment = this.k;
                if (fragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
                    fragment = null;
                }
                if (fragment.isAdded() || getActivity() == null) {
                    return;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d dVar = this.k;
                if (dVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
                    dVar = null;
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
                if (oTPublishersHeadlessSDK3 != null) {
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK3, "otPublishersHeadlessSDK");
                    dVar.j = oTPublishersHeadlessSDK3;
                }
                dVar.z = this.c;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).g;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                    aVar = null;
                }
                dVar.a = aVar;
                dVar.setArguments(t4.e.a(new Pair[]{TuplesKt.to("vendorId", str)}));
                j jVar = new j(this);
                Intrinsics.checkNotNullParameter(jVar, "backClickListener");
                dVar.q = jVar;
                Fragment fragment2 = this.k;
                if (fragment2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
                } else {
                    fragmentC = fragment2;
                }
                fragmentC.show(requireActivity().getSupportFragmentManager().r().u(fragmentC), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                return;
            }
            Fragment fragment3 = this.l;
            if (fragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsGeneralDetailsFragment");
                fragment3 = null;
            }
            if (fragment3.isAdded() || getActivity() == null) {
                return;
            }
            p0 p0Var = this.l;
            if (p0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsGeneralDetailsFragment");
                p0Var = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
            if (oTPublishersHeadlessSDK4 != null) {
                p0Var.i = oTPublishersHeadlessSDK4;
            }
            p0Var.B = this.c;
            p0Var.setArguments(t4.e.a(new Pair[]{TuplesKt.to("vendorId", str)}));
            p0Var.p = new p0.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u2
                @Override // com.onetrust.otpublishers.headless.UI.fragment.p0.a
                public final void a() {
                    v2.k0(this.a);
                }
            };
            Fragment fragment4 = this.l;
            if (fragment4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsGeneralDetailsFragment");
                fragment4 = null;
            }
            fragment4.show(requireActivity().getSupportFragmentManager().r().u(fragment4), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        }
        if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
            u.c cVarA = new u.c.e().a();
            Intrinsics.checkNotNullExpressionValue(cVarA, "build(...)");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
            JSONObject vendorDetails = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorDetails(str2, str) : null;
            fragmentC = vendorDetails != null ? com.onetrust.otpublishers.headless.UI.extensions.i.c("policyUrl", vendorDetails) : null;
            if (fragmentC == null || fragmentC.length() == 0) {
                return;
            }
            Uri uri = Uri.parse(fragmentC);
            Context context = getContext();
            if (context != null) {
                cVarA.b(context, uri);
            }
        }
    }

    public final void v0(Map<String, String> map) {
        OTConfiguration oTConfiguration = this.d;
        String str = (String) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).i);
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = ((com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).h)).b;
        h1 h1Var = new h1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        h1Var.setArguments(bundle);
        h1Var.l = map;
        h1Var.k = map;
        h1Var.n = oTConfiguration;
        h1Var.q = str;
        h1Var.m = aVar;
        Intrinsics.checkNotNullExpressionValue(h1Var, "newInstance(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).e;
        if (oTPublishersHeadlessSDK != null) {
            h1Var.i = oTPublishersHeadlessSDK;
        }
        h1Var.j = new h1.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.n2
            @Override // com.onetrust.otpublishers.headless.UI.fragment.h1.a
            public final void a(Map map2) {
                v2.s0(this.a, map2);
            }
        };
        this.h = h1Var;
    }

    public final void w0(boolean z, com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = h0().b;
        String str = z ? mVar.c : mVar.d;
        if (str == null) {
            return;
        }
        iVar.e.getDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
    }

    public final void y0() {
        com.onetrust.otpublishers.headless.databinding.i iVar = h0().b;
        com.onetrust.otpublishers.headless.UI.viewmodel.d dVar = (com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue();
        dVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.GOOGLE, "newMode");
        dVar.i.setValue(OTVendorListMode.GOOGLE);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) this.b.getValue()).B();
        ImageView imageView = iVar.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "filterVendors");
        imageView.setVisibility(8);
        SearchView searchView = iVar.h;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchVendor");
        searchView.setVisibility(0);
        SwitchCompat switchCompat = iVar.c;
        Intrinsics.checkNotNullExpressionValue(switchCompat, "allConsentToggle");
        switchCompat.setVisibility(0);
        TextView textView = iVar.j;
        Intrinsics.checkNotNullExpressionValue(textView, "vendorAllowAllTitle");
        textView.setVisibility(0);
        View view = iVar.m;
        Intrinsics.checkNotNullExpressionValue(view, "view3");
        view.setVisibility(0);
        RecyclerView recyclerView = iVar.g;
        RecyclerView.h hVar = this.n;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
    }

    public final void z0(final com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        final com.onetrust.otpublishers.headless.databinding.i iVar = h0().b;
        iVar.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.p2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                v2.p0(this.a, mVar, compoundButton, z);
            }
        });
        iVar.d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.q2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v2.m0(this.a, view);
            }
        });
        iVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v2.A0(this.a, view);
            }
        });
        iVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v2.q0(this.a, iVar, view);
            }
        });
        iVar.e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v2.K0(this.a, view);
            }
        });
    }
}
