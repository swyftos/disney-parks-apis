package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.net.URL;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/i0;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTBannerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTBannerFragment.kt\ncom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1191:1\n106#2,15:1192\n262#3,2:1207\n262#3,2:1209\n262#3,2:1211\n262#3,2:1213\n262#3,2:1215\n262#3,2:1217\n262#3,2:1219\n262#3,2:1221\n262#3,2:1223\n262#3,2:1225\n262#3,2:1227\n262#3,2:1229\n262#3,2:1231\n262#3,2:1233\n262#3,2:1235\n262#3,2:1237\n262#3,2:1239\n262#3,2:1241\n262#3,2:1245\n262#3,2:1247\n1855#4,2:1243\n*S KotlinDebug\n*F\n+ 1 OTBannerFragment.kt\ncom/onetrust/otpublishers/headless/UI/fragment/OTBannerFragment\n*L\n83#1:1192,15\n527#1:1207,2\n544#1:1209,2\n556#1:1211,2\n580#1:1213,2\n597#1:1215,2\n601#1:1217,2\n631#1:1219,2\n648#1:1221,2\n681#1:1223,2\n755#1:1225,2\n782#1:1227,2\n789#1:1229,2\n804#1:1231,2\n833#1:1233,2\n849#1:1235,2\n858#1:1237,2\n934#1:1239,2\n945#1:1241,2\n1024#1:1245,2\n1038#1:1247,2\n991#1:1243,2\n*E\n"})
public final class i0 extends com.google.android.material.bottomsheet.b implements com.onetrust.otpublishers.headless.UI.a {

    @Nullable
    public OTPublishersHeadlessSDK a;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.Helper.c b;

    @NotNull
    public final Lazy c;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a d;

    @Nullable
    public OTConfiguration e;
    public v2 f;
    public e1 g;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0 h;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.Helper.m i;

    @Nullable
    public BottomSheetBehavior<View> j;

    @Nullable
    public com.google.android.material.bottomsheet.a k;
    public static final /* synthetic */ KProperty<Object>[] m = {Reflection.property1(new PropertyReference1Impl(i0.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/OtBannerContentBinding;", 0))};

    @NotNull
    public static final a l = new a();

    public static final class a {
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, com.onetrust.otpublishers.headless.databinding.d> {
        public static final b l = new b();

        public b() {
            super(1, com.onetrust.otpublishers.headless.databinding.d.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/OtBannerContentBinding;", 0);
        }

        public final Object invoke(Object obj) {
            CoordinatorLayout coordinatorLayout = (View) obj;
            Intrinsics.checkNotNullParameter(coordinatorLayout, "p0");
            int i = mi0.d.ot_banner_main;
            View viewA = z9.b.a(coordinatorLayout, i);
            if (viewA != null) {
                int i2 = mi0.d.alert_notice_text;
                TextView textView = (TextView) z9.b.a(viewA, i2);
                if (textView != null) {
                    i2 = mi0.d.banner_additional_desc_after_desc;
                    TextView textView2 = (TextView) z9.b.a(viewA, i2);
                    if (textView2 != null) {
                        i2 = mi0.d.banner_additional_desc_after_dpd;
                        TextView textView3 = (TextView) z9.b.a(viewA, i2);
                        if (textView3 != null) {
                            i2 = mi0.d.banner_additional_desc_after_title;
                            TextView textView4 = (TextView) z9.b.a(viewA, i2);
                            if (textView4 != null) {
                                i2 = mi0.d.banner_IAB_desc;
                                TextView textView5 = (TextView) z9.b.a(viewA, i2);
                                if (textView5 != null) {
                                    i2 = mi0.d.banner_IAB_title;
                                    TextView textView6 = (TextView) z9.b.a(viewA, i2);
                                    if (textView6 != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) viewA;
                                        i2 = mi0.d.banner_logo;
                                        ImageView imageView = (ImageView) z9.b.a(viewA, i2);
                                        if (imageView != null) {
                                            i2 = mi0.d.banner_title;
                                            TextView textView7 = (TextView) z9.b.a(viewA, i2);
                                            if (textView7 != null) {
                                                i2 = mi0.d.banner_top_layout;
                                                LinearLayout linearLayout = (LinearLayout) z9.b.a(viewA, i2);
                                                if (linearLayout != null) {
                                                    i2 = mi0.d.btn_accept_cookies;
                                                    Button button = (Button) z9.b.a(viewA, i2);
                                                    if (button != null) {
                                                        i2 = mi0.d.btn_reject_cookies;
                                                        Button button2 = (Button) z9.b.a(viewA, i2);
                                                        if (button2 != null) {
                                                            i2 = mi0.d.button_layout;
                                                            LinearLayout linearLayout2 = (LinearLayout) z9.b.a(viewA, i2);
                                                            if (linearLayout2 != null) {
                                                                i2 = mi0.d.close_banner;
                                                                ImageView imageView2 = (ImageView) z9.b.a(viewA, i2);
                                                                if (imageView2 != null) {
                                                                    i2 = mi0.d.close_banner_button;
                                                                    Button button3 = (Button) z9.b.a(viewA, i2);
                                                                    if (button3 != null) {
                                                                        i2 = mi0.d.close_banner_text;
                                                                        TextView textView8 = (TextView) z9.b.a(viewA, i2);
                                                                        if (textView8 != null) {
                                                                            i2 = mi0.d.cookie_policy_banner;
                                                                            TextView textView9 = (TextView) z9.b.a(viewA, i2);
                                                                            if (textView9 != null) {
                                                                                i2 = mi0.d.cookies_setting;
                                                                                TextView textView10 = (TextView) z9.b.a(viewA, i2);
                                                                                if (textView10 != null) {
                                                                                    i2 = mi0.d.cookies_setting_button;
                                                                                    Button button4 = (Button) z9.b.a(viewA, i2);
                                                                                    if (button4 != null) {
                                                                                        i2 = mi0.d.cookies_text_layout;
                                                                                        ScrollView scrollView = (ScrollView) z9.b.a(viewA, i2);
                                                                                        if (scrollView != null) {
                                                                                            i2 = mi0.d.floating_button_layout;
                                                                                            if (((LinearLayout) z9.b.a(viewA, i2)) != null) {
                                                                                                i2 = mi0.d.show_vendors_list;
                                                                                                TextView textView11 = (TextView) z9.b.a(viewA, i2);
                                                                                                if (textView11 != null) {
                                                                                                    i2 = mi0.d.small_banner_close;
                                                                                                    ImageView imageView3 = (ImageView) z9.b.a(viewA, i2);
                                                                                                    if (imageView3 != null) {
                                                                                                        i2 = mi0.d.small_banner_title;
                                                                                                        TextView textView12 = (TextView) z9.b.a(viewA, i2);
                                                                                                        if (textView12 != null) {
                                                                                                            i2 = mi0.d.small_banner_top_layout;
                                                                                                            RelativeLayout relativeLayout2 = (RelativeLayout) z9.b.a(viewA, i2);
                                                                                                            if (relativeLayout2 != null) {
                                                                                                                com.onetrust.otpublishers.headless.databinding.a aVar = new com.onetrust.otpublishers.headless.databinding.a(relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout, imageView, textView7, linearLayout, button, button2, linearLayout2, imageView2, button3, textView8, textView9, textView10, button4, scrollView, textView11, imageView3, textView12, relativeLayout2);
                                                                                                                i = mi0.d.progress_banner;
                                                                                                                LinearLayout linearLayout3 = (LinearLayout) z9.b.a(coordinatorLayout, i);
                                                                                                                if (linearLayout3 != null) {
                                                                                                                    return new com.onetrust.otpublishers.headless.databinding.d(coordinatorLayout, aVar, linearLayout3);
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
                throw new NullPointerException("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i2)));
            }
            throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayout.getResources().getResourceName(i)));
        }
    }

    public static final class c implements androidx.lifecycle.s0, FunctionAdapter {
        public final /* synthetic */ j0 a;

        public c(j0 j0Var) {
            Intrinsics.checkNotNullParameter(j0Var, "function");
            this.a = j0Var;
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
    public static final class d extends Lambda implements Function0<Fragment> {
        public d() {
            super(0);
        }

        public final Object invoke() {
            return i0.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<androidx.lifecycle.x1> {
        public final /* synthetic */ d l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.l = dVar;
        }

        public final Object invoke() {
            return i0.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<androidx.lifecycle.w1> {
        public final /* synthetic */ Lazy l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.l = lazy;
        }

        public final Object invoke() {
            return androidx.fragment.app.s0.a(this.l).getViewModelStore();
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<z5.a> {
        public final /* synthetic */ Lazy l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.l = lazy;
        }

        public final Object invoke() {
            androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(this.l);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public static final class h extends Lambda implements Function0<androidx.lifecycle.u1.c> {
        public h() {
            super(0);
        }

        public final Object invoke() {
            Application application = i0.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.UI.viewmodel.a.C0016a(application, i0.this.a);
        }
    }

    public i0() {
        b bVar = b.l;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "viewBindingFactory");
        this.b = new com.onetrust.otpublishers.headless.UI.Helper.c(this, bVar);
        h hVar = new h();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new e(new d()));
        this.c = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.UI.viewmodel.a.class), new f(lazy), new g(lazy), hVar);
        this.i = new com.onetrust.otpublishers.headless.UI.Helper.m();
    }

    public static final void A0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        i0Var.s0(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, true);
    }

    public static final void C0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        i0Var.s0(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, true);
    }

    public static final void D0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.BANNER_ALLOW_ALL, "type");
        aVar.b.saveConsent(OTConsentInteractionType.BANNER_ALLOW_ALL);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = i0Var.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(3);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = i0Var.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.BANNER_ALLOW_ALL;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = i0Var.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = i0Var.d;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar3);
        i0Var.dismiss();
    }

    public static final void E0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        i0Var.u0();
    }

    public static final void F0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        i0Var.u0();
    }

    public static final void G0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        if (!((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).t() || !com.onetrust.otpublishers.headless.cmp.h.a) {
            i0Var.z0();
            return;
        }
        if (i0Var.h0().c.getVisibility() != 0) {
            i0Var.h0().c.setVisibility(0);
        }
        OTLogger.a("OTCMP", 3, "onShowVendorsClicked: Vendor list Data fetch triggered");
        Context context = i0Var.getContext();
        if (context != null) {
            k0 k0Var = new k0(i0Var, context);
            com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(context);
            String str = com.onetrust.otpublishers.headless.cmp.h.b;
            androidx.lifecycle.e0 viewLifecycleOwner = i0Var.getViewLifecycleOwner();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).b;
            Intrinsics.checkNotNullParameter(k0Var, "callback");
            Intrinsics.checkNotNullParameter(str, "environment");
            bVar.e(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.j(bVar, str, oTPublishersHeadlessSDK, k0Var));
        }
    }

    public static final void K0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.BANNER_REJECT_ALL, "type");
        aVar.b.saveConsent(OTConsentInteractionType.BANNER_REJECT_ALL);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = i0Var.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(4);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = i0Var.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.BANNER_REJECT_ALL;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = i0Var.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = i0Var.d;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar3);
        i0Var.dismiss();
    }

    public static final void m0(final i0 i0Var, DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar;
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        i0Var.k = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(i0Var.getContext(), "OT_BANNERonCreateDialog")) {
            i0Var.v0(i0Var.getResources().getConfiguration().orientation);
        }
        com.google.android.material.bottomsheet.a aVar2 = i0Var.k;
        if (aVar2 != null) {
        }
        com.google.android.material.bottomsheet.a aVar3 = i0Var.k;
        if (aVar3 != null) {
            aVar3.setCancelable(false);
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(i0Var.requireContext()) && (aVar = i0Var.k) != null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).e.getValue();
            aVar.setTitle(aVar4 != null ? aVar4.t.p : null);
        }
        com.google.android.material.bottomsheet.a aVar5 = i0Var.k;
        if (aVar5 != null) {
            aVar5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.y
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return i0.t0(this.a, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final void o0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        i0Var.s0(OTConsentInteractionType.BANNER_CLOSE, true);
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03a5 A[PHI: r14
  0x03a5: PHI (r14v5 java.lang.String) = (r14v4 java.lang.String), (r14v7 java.lang.String) binds: [B:175:0x0365, B:171:0x031b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x045b  */
    public static final void p0(i0 i0Var, com.onetrust.otpublishers.headless.UI.DataModels.a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.w wVar, com.onetrust.otpublishers.headless.UI.UIProperty.x xVar) {
        String str;
        String str2;
        TextView textView;
        String str3;
        String strReplace$default;
        String str4;
        String strReplace$default2;
        String str5;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str6;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4;
        String str7;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = i0Var.h0().b;
        LinearLayout linearLayout = aVar2.k;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "bannerTopLayout");
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).d.getValue();
        linearLayout.setVisibility(!Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar3 != null ? aVar3.t.b : null) ? 0 : 8);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar4 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar5 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar4.d.getValue();
        String str8 = aVar5 != null ? aVar5.t.a : null;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar6 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar4.d.getValue();
            str8 = aVar6 != null ? aVar6.k : null;
        }
        if (str8 != null && str8.length() != 0) {
            aVar2.h.setBackgroundColor(Color.parseColor(str8));
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar7 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar8 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar7.d.getValue();
        String str9 = (aVar8 == null || (iVar = aVar8.t.h) == null) ? null : iVar.e;
        if (str9 == null || str9.length() == 0) {
            str9 = null;
        }
        if (str9 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar9 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar7.d.getValue();
            str9 = (aVar9 == null || (cVar5 = aVar9.t.e) == null) ? null : cVar5.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str9)) {
            aVar2.o.getDrawable().setTint(Color.parseColor(str9));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar6 = wVar.e;
        Intrinsics.checkNotNullExpressionValue(cVar6, "getSummaryTitleDescriptionTextProperty(...)");
        Intrinsics.checkNotNullParameter(cVar6, "<this>");
        cVar6.getClass();
        if (!String.valueOf(true).equalsIgnoreCase(cVar6.d) || (str7 = cVar6.e) == null || str7.length() == 0) {
            TextView textView2 = aVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView2, "alertNoticeText");
            textView2.setVisibility(8);
        } else {
            TextView textView3 = aVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView3, "alertNoticeText");
            com.onetrust.otpublishers.headless.UI.extensions.n.g(textView3, cVar6.e);
        }
        TextView textView4 = aVar2.r;
        Intrinsics.checkNotNull(textView4);
        textView4.setVisibility(Boolean.parseBoolean(aVar.t.l.d) ? 0 : 8);
        textView4.setText(wVar.l.a.e);
        com.onetrust.otpublishers.headless.databinding.a aVar10 = i0Var.h0().b;
        TextView textView5 = aVar10.j;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar7 = wVar.c;
        Intrinsics.checkNotNullExpressionValue(cVar7, "getSummaryTitleTextProperty(...)");
        Intrinsics.checkNotNull(textView5);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar11 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar12 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar11.d.getValue();
        String str10 = (aVar12 == null || (cVar4 = aVar12.t.c) == null) ? null : cVar4.c;
        if (str10 == null || str10.length() == 0) {
            str10 = null;
        }
        if (str10 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar13 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar11.d.getValue();
            str10 = aVar13 != null ? aVar13.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView5, cVar7, str10, true, i0Var.e);
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, wVar.b)) {
            textView5.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar8 = wVar.c;
            Intrinsics.checkNotNullExpressionValue(cVar8, "getSummaryTitleTextProperty(...)");
            String str11 = cVar8.e;
            int i = cVar8.f;
            Intrinsics.checkNotNullParameter(textView5, "<this>");
            textView5.setVisibility(i);
            com.onetrust.otpublishers.headless.UI.extensions.n.g(textView5, str11);
        }
        TextView textView6 = aVar10.g;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar9 = wVar.d;
        Intrinsics.checkNotNullExpressionValue(cVar9, "getIabTitleTextProperty(...)");
        Intrinsics.checkNotNull(textView6);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar14 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar15 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar14.d.getValue();
        String str12 = (aVar15 == null || (cVar3 = aVar15.t.d) == null) ? null : cVar3.c;
        if (str12 == null || str12.length() == 0) {
            str12 = null;
        }
        if (str12 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar16 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar14.d.getValue();
            str12 = aVar16 != null ? aVar16.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView6, cVar9, str12, true, i0Var.e);
        textView6.setVisibility((!aVar.p || (str6 = aVar.q) == null || str6.length() == 0 || aVar.r.length() <= 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.extensions.n.g(textView6, aVar.r);
        com.onetrust.otpublishers.headless.databinding.a aVar17 = i0Var.h0().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar10 = wVar.e;
        Intrinsics.checkNotNullExpressionValue(cVar10, "getSummaryTitleDescriptionTextProperty(...)");
        TextView textView7 = aVar17.b;
        Intrinsics.checkNotNullExpressionValue(textView7, "alertNoticeText");
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar18 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar19 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar18.d.getValue();
        String str13 = (aVar19 == null || (cVar2 = aVar19.t.e) == null) ? null : cVar2.c;
        if (str13 == null || str13.length() == 0) {
            str13 = null;
        }
        if (str13 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar20 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar18.d.getValue();
            str13 = aVar20 != null ? aVar20.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView7, cVar10, str13, false, i0Var.e);
        TextView textView8 = aVar17.f;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar11 = wVar.f;
        Intrinsics.checkNotNullExpressionValue(cVar11, "getIabTitleDescriptionTextProperty(...)");
        Intrinsics.checkNotNull(textView8);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar21 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar22 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar21.d.getValue();
        String str14 = (aVar22 == null || (cVar = aVar22.t.f) == null) ? null : cVar.c;
        if (str14 == null || str14.length() == 0) {
            str14 = null;
        }
        if (str14 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar23 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar21.d.getValue();
            str14 = aVar23 != null ? aVar23.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView8, cVar11, str14, false, i0Var.e);
        textView8.setVisibility((!aVar.p || (str5 = aVar.q) == null || str5.length() == 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar24 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar25 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.d.getValue();
        String str15 = "";
        if (aVar25 == null || (str3 = aVar25.s) == null) {
            str = null;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar26 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.d.getValue();
            String str16 = aVar26 != null ? aVar26.s : null;
            Pattern patternCompile = Pattern.compile(".*\\<[^>]+>.*", 32);
            if (str16 == null) {
                str16 = "";
            }
            if (patternCompile.matcher(str16).matches()) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar27 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.d.getValue();
                if (aVar27 != null && (str4 = aVar27.s) != null && (strReplace$default2 = StringsKt.replace$default(str4, "\\/", "/", false, 4, (Object) null)) != null) {
                    str15 = strReplace$default2;
                }
                str = null;
                if (StringsKt.startsWith$default(str15, "[", false, 2, (Object) null) || StringsKt.endsWith$default(str15, "]", false, 2, (Object) null)) {
                    if (((com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.d.getValue()) != null) {
                        Intrinsics.checkNotNullParameter(str15, "dpdDesc");
                        strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str15, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
                        str15 = strReplace$default;
                    } else {
                        str15 = str;
                    }
                }
            } else {
                str = null;
                if (((com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.d.getValue()) != null) {
                    Intrinsics.checkNotNullParameter(str3, "dpdDesc");
                    strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str3, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
                    str15 = strReplace$default;
                } else {
                    str15 = str;
                }
            }
        }
        textView8.setText(str15);
        i0Var.k0(aVar, wVar, xVar);
        com.onetrust.otpublishers.headless.databinding.a aVar28 = i0Var.h0().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar12 = wVar.g;
        Intrinsics.checkNotNullExpressionValue(cVar12, "getSummaryAdditionalDescriptionTextProperty(...)");
        TextView textView9 = aVar28.e;
        Intrinsics.checkNotNullExpressionValue(textView9, "bannerAdditionalDescAfterTitle");
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView9, cVar12, ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).r(), false, i0Var.e);
        TextView textView10 = aVar28.c;
        Intrinsics.checkNotNullExpressionValue(textView10, "bannerAdditionalDescAfterDesc");
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView10, cVar12, ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).r(), false, i0Var.e);
        TextView textView11 = aVar28.d;
        Intrinsics.checkNotNullExpressionValue(textView11, "bannerAdditionalDescAfterDpd");
        com.onetrust.otpublishers.headless.UI.extensions.n.c(textView11, cVar12, ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).r(), false, i0Var.e);
        String str17 = aVar.o;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar13 = wVar.g;
        Intrinsics.checkNotNullExpressionValue(cVar13, "getSummaryAdditionalDescriptionTextProperty(...)");
        String str18 = cVar13.e;
        Intrinsics.checkNotNullParameter(cVar13, "<this>");
        if (String.valueOf(true).equalsIgnoreCase(cVar13.d) && (str2 = cVar13.e) != null && str2.length() != 0) {
            int iHashCode = str17.hashCode();
            if (iHashCode != -769568260) {
                if (iHashCode != -278828896) {
                    if (iHashCode == 1067338236 && str17.equals("AfterDPD")) {
                        textView = aVar28.d;
                    } else {
                        textView = aVar28.c;
                    }
                } else if (str17.equals("AfterDescription")) {
                    textView = aVar28.c;
                } else {
                    textView = aVar28.c;
                }
            } else if (str17.equals("AfterTitle")) {
                textView = aVar28.e;
            } else {
                textView = aVar28.c;
            }
            Intrinsics.checkNotNull(textView);
            Intrinsics.checkNotNullParameter(textView, "<this>");
            textView.setVisibility(0);
            com.onetrust.otpublishers.headless.UI.extensions.n.g(textView, str18);
        }
        ImageView imageView = i0Var.h0().b.i;
        Intrinsics.checkNotNull(imageView);
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar29 = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).d.getValue();
        imageView.setVisibility(Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar29 != null ? aVar29.t.b : str) ? 8 : 0);
        imageView.setContentDescription(wVar.n.a());
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, wVar.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = wVar.n;
        Intrinsics.checkNotNullExpressionValue(rVar, "getLogoProperty(...)");
        if (rVar.d()) {
            i0Var.j0(imageView, rVar);
        } else {
            imageView.getLayoutParams().height = -2;
            imageView.setVisibility(8);
        }
    }

    public static final void q0(i0 i0Var, com.onetrust.otpublishers.headless.UI.UIProperty.w wVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        RelativeLayout relativeLayout = i0Var.h0().b.y;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "smallBannerTopLayout");
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).d.getValue();
        String str = null;
        relativeLayout.setVisibility(Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar != null ? aVar.t.b : null) ? 0 : 8);
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, wVar.b)) {
            ImageView imageView = i0Var.h0().b.w;
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = wVar.h;
            Intrinsics.checkNotNullExpressionValue(iVar2, "getCloseButtonProperty(...)");
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar2.d.getValue();
            String str2 = (aVar3 == null || (iVar = aVar3.t.h) == null) ? null : iVar.e;
            if (str2 == null || str2.length() == 0) {
                str2 = null;
            }
            if (str2 == null) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar2.d.getValue();
                str2 = (aVar4 == null || (cVar2 = aVar4.t.e) == null) ? null : cVar2.c;
            }
            imageView.setColorFilter(Color.parseColor(str2));
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(Boolean.parseBoolean(iVar2.d) ? 0 : 8);
            imageView.setContentDescription(iVar2.b);
            TextView textView = i0Var.h0().b.x;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = wVar.c;
            Intrinsics.checkNotNullExpressionValue(cVar3, "getSummaryTitleTextProperty(...)");
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(com.onetrust.otpublishers.headless.UI.extensions.h.a(cVar3.f) ? 0 : 8);
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar5 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar6 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar5.d.getValue();
            String str3 = (aVar6 == null || (cVar = aVar6.t.c) == null) ? null : cVar.c;
            if (str3 == null || str3.length() == 0) {
                str3 = null;
            }
            if (str3 == null) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar7 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar5.d.getValue();
                if (aVar7 != null) {
                    str = aVar7.h;
                }
            } else {
                str = str3;
            }
            com.onetrust.otpublishers.headless.UI.extensions.n.c(textView, cVar3, str, true, i0Var.e);
            com.onetrust.otpublishers.headless.UI.extensions.n.g(textView, cVar3.e);
        }
    }

    public static final void r0(i0 i0Var, com.onetrust.otpublishers.headless.UI.UIProperty.w wVar, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        Intrinsics.checkNotNullParameter(wVar, "$otBannerUIProperty");
        com.onetrust.otpublishers.headless.Internal.d.g(i0Var.requireContext(), wVar.l.b);
    }

    public static final boolean t0(i0 i0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 1) {
            OTConfiguration oTConfiguration = i0Var.e;
            if (oTConfiguration == null || oTConfiguration.isBannerBackButtonDisabled()) {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(18);
                bVar.d = OTConsentInteractionType.BANNER_BACK;
                com.onetrust.otpublishers.headless.UI.Helper.m mVar = i0Var.i;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = i0Var.d;
                mVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
            } else {
                if (oTConfiguration.isBannerBackButtonDisMissUI()) {
                    i0Var.s0(OTConsentInteractionType.BANNER_BACK, false);
                    return true;
                }
                if (oTConfiguration.isBannerBackButtonCloseBanner()) {
                    i0Var.s0(OTConsentInteractionType.BANNER_CLOSE, true);
                    return true;
                }
            }
        }
        return false;
    }

    public static final void x0(i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(i0Var, "this$0");
        i0Var.s0(OTConsentInteractionType.BANNER_CLOSE, true);
    }

    public static final void y0(i0 i0Var, com.onetrust.otpublishers.headless.UI.DataModels.a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.w wVar, com.onetrust.otpublishers.headless.UI.UIProperty.x xVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Float floatOrNull;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar5;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar6;
        String str7;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = i0Var.h0().b;
        i0Var.l0(wVar);
        Button button = aVar2.l;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar7 = wVar.i;
        Intrinsics.checkNotNullExpressionValue(hVar7, "getAcceptAllButtonProperty(...)");
        button.setText(aVar.b);
        Intrinsics.checkNotNull(button);
        int i = 8;
        button.setVisibility((!aVar.m || (str7 = aVar.b) == null || str7.length() == 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.d.getValue();
        String str8 = (aVar4 == null || (hVar6 = aVar4.t.i) == null) ? null : hVar6.b;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 != null) {
            str = str8;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar5 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.d.getValue();
            if (aVar5 != null) {
                str8 = aVar5.i;
                str = str8;
            } else {
                str = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar6 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar7 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.d.getValue();
        String strF = (aVar7 == null || (hVar5 = aVar7.t.i) == null) ? null : hVar5.f();
        if (strF == null || strF.length() == 0) {
            strF = null;
        }
        if (strF != null) {
            str2 = strF;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar8 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.d.getValue();
            if (aVar8 != null) {
                strF = aVar8.j;
                str2 = strF;
            } else {
                str2 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button, hVar7, str, str2, hVar7.d, i0Var.e);
        Button button2 = aVar2.m;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar8 = wVar.j;
        Intrinsics.checkNotNullExpressionValue(hVar8, "getRejectAllButtonProperty(...)");
        Intrinsics.checkNotNull(button2);
        button2.setVisibility(aVar.c ? 0 : 8);
        button2.setText(aVar.d);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar9 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar10 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar9.d.getValue();
        String str9 = (aVar10 == null || (hVar4 = aVar10.t.j) == null) ? null : hVar4.b;
        if (str9 == null || str9.length() == 0) {
            str9 = null;
        }
        if (str9 != null) {
            str3 = str9;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar11 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar9.d.getValue();
            if (aVar11 != null) {
                str9 = aVar11.i;
                str3 = str9;
            } else {
                str3 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar12 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar13 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar12.d.getValue();
        String strF2 = (aVar13 == null || (hVar3 = aVar13.t.j) == null) ? null : hVar3.f();
        if (strF2 == null || strF2.length() == 0) {
            strF2 = null;
        }
        if (strF2 != null) {
            str4 = strF2;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar14 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar12.d.getValue();
            if (aVar14 != null) {
                strF2 = aVar14.j;
                str4 = strF2;
            } else {
                str4 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button2, hVar8, str3, str4, hVar8.d, i0Var.e);
        com.onetrust.otpublishers.headless.databinding.a aVar15 = i0Var.h0().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar9 = wVar.k;
        Intrinsics.checkNotNullExpressionValue(hVar9, "getShowPreferencesButtonProperty(...)");
        Button button3 = aVar15.t;
        button3.setText(aVar.a);
        Intrinsics.checkNotNull(button3);
        button3.setVisibility((!aVar.n || aVar.e) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar16 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar17 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar16.d.getValue();
        String str10 = (aVar17 == null || (hVar2 = aVar17.t.k) == null) ? null : hVar2.b;
        if (str10 == null || str10.length() == 0) {
            str10 = null;
        }
        if (str10 != null) {
            str5 = str10;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar18 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar16.d.getValue();
            if (aVar18 != null) {
                str10 = aVar18.f;
                str5 = str10;
            } else {
                str5 = null;
            }
        }
        String strS = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).s();
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar19 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar20 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar19.d.getValue();
        String str11 = (aVar20 == null || (hVar = aVar20.t.k) == null) ? null : hVar.d;
        if (str11 == null || str11.length() == 0) {
            str11 = null;
        }
        if (str11 != null) {
            str6 = str11;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar21 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar19.d.getValue();
            if (aVar21 != null) {
                str11 = aVar21.g;
                str6 = str11;
            } else {
                str6 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button3, hVar9, str5, strS, str6, i0Var.e);
        String str12 = wVar.x;
        Intrinsics.checkNotNullParameter(button3, "<this>");
        androidx.core.view.r0.n0(button3, new com.onetrust.otpublishers.headless.UI.extensions.n.a(str12));
        TextView textView = aVar15.s;
        textView.setText(aVar.a);
        Intrinsics.checkNotNull(textView);
        if (aVar.n && aVar.e) {
            i = 0;
        }
        textView.setVisibility(i);
        String strS2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) i0Var.c.getValue()).s();
        OTConfiguration oTConfiguration = i0Var.e;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(hVar9, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = hVar9.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.d(textView, nVar, oTConfiguration);
        String str13 = nVar.b;
        if (str13 != null) {
            String str14 = str13.length() > 0 ? str13 : null;
            if (str14 != null && (floatOrNull = StringsKt.toFloatOrNull(str14)) != null) {
                textView.setTextSize(floatOrNull.floatValue());
            }
        }
        if (strS2 != null && strS2.length() != 0) {
            textView.setTextColor(Color.parseColor(strS2));
        }
        com.onetrust.otpublishers.headless.UI.extensions.n.f(textView, xVar);
        textView.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(aVar.a, wVar.z));
        String str15 = wVar.x;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        androidx.core.view.r0.n0(textView, new com.onetrust.otpublishers.headless.UI.extensions.n.a(str15));
    }

    public final void B0() {
        Fragment fragment = this.h;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpPreferenceCenterFragment");
            fragment = null;
        }
        if (fragment.isAdded() || getActivity() == null) {
            return;
        }
        h0().c.setVisibility(8);
        Fragment fragment3 = this.h;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpPreferenceCenterFragment");
        } else {
            fragment2 = fragment3;
        }
        fragment2.show(requireActivity().getSupportFragmentManager().r().u(fragment2), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            v2.a aVar = v2.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
            OTConfiguration oTConfiguration = this.e;
            aVar.getClass();
            v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            v2VarA.g = oTPublishersHeadlessSDK;
            v2VarA.f = this;
            this.f = v2VarA;
            return;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.d;
            OTConfiguration oTConfiguration2 = this.e;
            e1 e1Var = new e1();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            e1Var.setArguments(bundle);
            e1Var.C = aVar3;
            e1Var.D = oTConfiguration2;
            Intrinsics.checkNotNullExpressionValue(e1Var, "newInstance(...)");
            e1Var.B = this;
            e1Var.y = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
            this.g = e1Var;
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.d;
        OTConfiguration oTConfiguration3 = this.e;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0 a0Var = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0();
        Bundle bundle2 = new Bundle();
        bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        a0Var.setArguments(bundle2);
        a0Var.C = aVar4;
        a0Var.D = oTConfiguration3;
        a0Var.B = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        a0Var.y = oTPublishersHeadlessSDK2;
        this.h = a0Var;
    }

    public final com.onetrust.otpublishers.headless.databinding.d h0() {
        return (com.onetrust.otpublishers.headless.databinding.d) this.b.getValue(this, m[0]);
    }

    public final void j0(ImageView imageView, com.onetrust.otpublishers.headless.UI.UIProperty.r rVar) {
        String proxyDomainURLString;
        Drawable bannerLogo;
        Drawable bannerLogo2;
        int iB = com.onetrust.otpublishers.headless.UI.Helper.m.b(requireActivity(), true);
        int iB2 = com.onetrust.otpublishers.headless.UI.Helper.m.b(requireActivity(), false) / 2;
        int i = iB / 9;
        int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(mi0.b.ot_margin_very_small);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB2, i);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        imageView.setLayoutParams(layoutParams);
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(imageView.getContext())) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iB2, i);
            layoutParams2.gravity = 8388611;
            layoutParams2.setMargins(0, dimensionPixelSize, imageView.getResources().getDimensionPixelSize(mi0.b.ot_logo_margin), 0);
            imageView.setLayoutParams(layoutParams2);
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.n.b(imageView.getContext())) {
            OTConfiguration oTConfiguration = this.e;
            if (oTConfiguration == null || (bannerLogo2 = oTConfiguration.getBannerLogo()) == null) {
                return;
            }
            imageView.setImageDrawable(bannerLogo2);
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.Network.n.c(imageView.getContext()) || com.onetrust.otpublishers.headless.Internal.Network.m.a(imageView.getContext())) {
            try {
                proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(rVar.b())));
            } catch (Exception e2) {
                OTLogger.g("OTSDKBanner", "error while populating banner logo using proxy" + e2.getMessage());
                proxyDomainURLString = "";
            }
            com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ot, 10000, imageView, proxyDomainURLString, rVar.b(), "Banner");
            return;
        }
        com.onetrust.otpublishers.headless.cmp.constants.a.a(this.e, "otConfiguration");
        OTConfiguration oTConfiguration2 = this.e;
        com.onetrust.otpublishers.headless.cmp.constants.a.a(oTConfiguration2 != null ? oTConfiguration2.getBannerLogo() : null, " otConfiguration?.bannerLogo?");
        OTConfiguration oTConfiguration3 = this.e;
        if (oTConfiguration3 == null || (bannerLogo = oTConfiguration3.getBannerLogo()) == null) {
            return;
        }
        OTLogger.c("OTSDKBanner", "Loading offline set logo for Banner.");
        imageView.setImageDrawable(bannerLogo);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020d A[PHI: r0
  0x020d: PHI (r0v16 java.lang.String) = (r0v15 java.lang.String), (r0v23 java.lang.String) binds: [B:85:0x01df, B:96:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0194 A[PHI: r3
  0x0194: PHI (r3v28 java.lang.String) = (r3v27 java.lang.String), (r3v35 java.lang.String), (r3v36 java.lang.String) binds: [B:55:0x0167, B:66:0x0186, B:69:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    public final void k0(com.onetrust.otpublishers.headless.UI.DataModels.a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.w wVar, com.onetrust.otpublishers.headless.UI.UIProperty.x xVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.x xVar2;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        CharSequence text;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = h0().b;
        TextView textView = aVar2.v;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB = wVar.n().b();
        Intrinsics.checkNotNullExpressionValue(cVarB, "getLinkTextProperty(...)");
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarN = wVar.n();
        Intrinsics.checkNotNullExpressionValue(qVarN, "getVendorListLinkProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.e(textView, qVarN, xVar, aVar, this.e);
        textView.setText(cVarB.c());
        textView.setVisibility((!com.onetrust.otpublishers.headless.UI.extensions.h.a(cVarB.f()) || (text = textView.getText()) == null || text.length() == 0) ? 8 : 0);
        textView.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(cVarB.c(), wVar.g()));
        com.onetrust.otpublishers.headless.UI.extensions.n.h(textView, wVar.h());
        TextView textView2 = aVar2.r;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarI = wVar.i();
        Intrinsics.checkNotNullExpressionValue(qVarI, "getPolicyLinkProperty(...)");
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.extensions.n.e(textView2, qVarI, xVar, aVar, this.e);
        com.onetrust.otpublishers.headless.UI.extensions.n.h(textView2, qVarI.a());
        String strE = wVar.e();
        if (strE != null && strE.length() != 0) {
            textView2.setContentDescription(qVarI.b().c() + ".  " + wVar.e() + ".  " + wVar.g());
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVarC = wVar.c();
        Intrinsics.checkNotNullExpressionValue(iVarC, "getCloseButtonProperty(...)");
        if (!Boolean.parseBoolean(iVarC.c())) {
            ImageView imageView = aVar2.o;
            Intrinsics.checkNotNullExpressionValue(imageView, "closeBanner");
            imageView.setVisibility(8);
            return;
        }
        if (!com.onetrust.otpublishers.headless.UI.extensions.b.a(iVarC)) {
            ImageView imageView2 = aVar2.o;
            Intrinsics.checkNotNullExpressionValue(imageView2, "closeBanner");
            imageView2.setVisibility(0);
            aVar2.o.setContentDescription(iVarC.b().b());
            return;
        }
        Button button = h0().b.p;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = iVarC.i;
        Intrinsics.checkNotNullExpressionValue(hVar3, "getButtonProperty(...)");
        String str3 = null;
        if (Boolean.parseBoolean(hVar3.h)) {
            button.setText(iVarC.i.e());
            Intrinsics.checkNotNull(button);
            button.setVisibility(0);
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.d.getValue();
            String str4 = (aVar4 == null || (iVar4 = aVar4.t.h) == null || (hVar2 = iVar4.i) == null) ? null : hVar2.b;
            if (str4 == null || str4.length() == 0) {
                str4 = null;
            }
            if (str4 != null) {
                str = str4;
            } else {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar5 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.d.getValue();
                if (aVar5 != null) {
                    str4 = aVar5.i;
                    str = str4;
                } else {
                    str = null;
                }
            }
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar6 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar7 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.d.getValue();
            String strF = (aVar7 == null || (iVar3 = aVar7.t.h) == null || (hVar = iVar3.i) == null) ? null : hVar.f();
            if (strF == null || strF.length() == 0) {
                strF = null;
            }
            if (strF != null) {
                str2 = strF;
            } else {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar8 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.d.getValue();
                strF = (aVar8 == null || (iVar2 = aVar8.t.h) == null) ? null : iVar2.a;
                if (strF == null || strF.length() == 0) {
                    strF = null;
                }
                if (strF != null) {
                    str2 = strF;
                } else {
                    com.onetrust.otpublishers.headless.UI.DataModels.a aVar9 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.d.getValue();
                    if (aVar9 != null) {
                        strF = aVar9.j;
                        str2 = strF;
                    } else {
                        str2 = null;
                    }
                }
            }
            com.onetrust.otpublishers.headless.UI.extensions.a.a(button, hVar3, str, str2, hVar3.d, this.e);
        }
        TextView textView3 = h0().b.q;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4 = iVarC.i;
        Intrinsics.checkNotNullExpressionValue(hVar4, "getButtonProperty(...)");
        if (Boolean.parseBoolean(hVar4.h)) {
            return;
        }
        textView3.setText(iVarC.i.e());
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar10 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar11 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar10.d.getValue();
        String str5 = (aVar11 == null || (xVar2 = aVar11.u) == null) ? null : xVar2.b;
        if (str5 == null || str5.length() == 0) {
            str5 = null;
        }
        if (str5 != null) {
            str3 = str5;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar12 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar10.d.getValue();
            str5 = (aVar12 == null || (iVar = aVar12.t.h) == null) ? null : iVar.a;
            if (str5 == null || str5.length() == 0) {
                str5 = null;
            }
            if (str5 == null) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar13 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar10.d.getValue();
                if (aVar13 != null) {
                    str3 = aVar13.h;
                }
            } else {
                str3 = str5;
            }
        }
        if (str3 != null && str3.length() != 0) {
            textView3.setTextColor(Color.parseColor(str3));
        }
        Intrinsics.checkNotNull(textView3);
        textView3.setVisibility(0);
        com.onetrust.otpublishers.headless.UI.extensions.n.f(textView3, xVar);
        textView3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(iVarC.i.e(), wVar.z));
    }

    public final void l0(com.onetrust.otpublishers.headless.UI.UIProperty.w wVar) {
        int iC = wVar.a().c();
        int iC2 = wVar.k().c();
        int iC3 = wVar.l().c();
        LinearLayout linearLayout = h0().b.n;
        if (((iC == 0 || iC == -1) && ((iC2 == 0 || iC2 == -1) && iC3 == 0)) || iC3 == -1) {
            return;
        }
        try {
            OTLogger.c("OTSDKBanner", "Reordering buttons as per admin configuration");
            linearLayout.removeAllViews();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TextView textView = h0().b.v;
            Intrinsics.checkNotNullExpressionValue(textView, "showVendorsList");
            linkedHashMap.put(0, textView);
            Integer numValueOf = Integer.valueOf(iC + 1);
            Button button = h0().b.l;
            Intrinsics.checkNotNullExpressionValue(button, "btnAcceptCookies");
            linkedHashMap.put(numValueOf, button);
            Integer numValueOf2 = Integer.valueOf(iC2 + 1);
            Button button2 = h0().b.m;
            Intrinsics.checkNotNullExpressionValue(button2, "btnRejectCookies");
            linkedHashMap.put(numValueOf2, button2);
            Object obj = Boolean.parseBoolean(wVar.l().d()) ? h0().b.s : h0().b.t;
            Intrinsics.checkNotNull(obj);
            linkedHashMap.put(Integer.valueOf(iC3 + 1), obj);
            Collection collectionValues = MapsKt.toSortedMap(linkedHashMap).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                linearLayout.addView((View) it.next());
            }
        } catch (Exception e2) {
            OTLogger.g("OTSDKBanner", "Reordering buttons failed, falling back to default: " + e2);
            LinearLayout linearLayout2 = h0().b.n;
            linearLayout2.removeAllViews();
            linearLayout2.addView(h0().b.v);
            linearLayout2.addView(h0().b.l);
            linearLayout2.addView(h0().b.m);
            linearLayout2.addView(h0().b.t);
            linearLayout2.addView(h0().b.s);
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        OTLogger.a("OTSDKBanner", 3, "onConfigurationChanged:");
        if (this.k == null && getActivity() != null) {
            OTLogger.a("OTSDKBanner", 3, "onConfigurationChanged: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                str = string;
            }
            this.k = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new com.google.android.material.bottomsheet.a(requireActivity(), mi0.g.OTSDKTheme) : new com.google.android.material.bottomsheet.a(requireActivity());
        }
        v0(configuration.orientation);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getContext(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.w
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                i0.m0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.i;
        Context contextRequireContext = requireContext();
        int i = mi0.e.ot_banner_content;
        mVar.getClass();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(contextRequireContext, layoutInflater, viewGroup, i);
        Intrinsics.checkNotNullExpressionValue(viewD, "getOTView(...)");
        return viewD;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.d = null;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:187:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:191:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:202:0x04d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:212:0x04eb  */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) throws JSONException {
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVarJ;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        int i;
        int i2;
        String str2;
        int i3;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getContext(), "OT_BANNERinitializeViewModel")) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("OTSDKBanner", getContext(), getView());
            int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.e);
            JSONObject legacyBannerData = aVar2.b.getLegacyBannerData();
            if (legacyBannerData == null) {
                dismiss();
            } else {
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.y(legacyBannerData, true);
                }
                String string = aVar2.c.getString("OTT_BANNER_POSITION", "");
                if (string == null) {
                    string = "";
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.v vVar = new com.onetrust.otpublishers.headless.UI.UIProperty.v();
                if (legacyBannerData.has("BannerTitle")) {
                    vVar.a = legacyBannerData.getString("BannerTitle");
                }
                if (legacyBannerData.has("AlertNoticeText")) {
                    vVar.b = legacyBannerData.getString("AlertNoticeText");
                }
                if (legacyBannerData.has("BannerAdditionalDescription")) {
                    vVar.c = legacyBannerData.getString("BannerAdditionalDescription");
                }
                if (legacyBannerData.has("OptanonLogo")) {
                    vVar.d = legacyBannerData.getString("OptanonLogo");
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    vVar.e = string;
                }
                Intrinsics.checkNotNullExpressionValue(vVar, "getOTBannerData(...)");
                Application application = aVar2.getApplication();
                com.onetrust.otpublishers.headless.UI.UIProperty.e eVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.e(application);
                com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = new com.onetrust.otpublishers.headless.UI.UIProperty.t(iA, application);
                com.onetrust.otpublishers.headless.cmp.c cVar = new com.onetrust.otpublishers.headless.cmp.c(iA, application);
                JSONObject jSONObjectB = eVar2.b();
                JSONObject jSONObject = (jSONObjectB == null || !jSONObjectB.has(OTUXParamsKeys.OT_BANNER_THEME)) ? null : jSONObjectB.getJSONObject(OTUXParamsKeys.OT_BANNER_THEME);
                if (jSONObject != null) {
                    wVar = new com.onetrust.otpublishers.headless.UI.UIProperty.w();
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                        wVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                        if (jSONObject2.has(OTUXParamsKeys.OT_UX_TITLE)) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                            wVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.e.i(jSONObject3);
                            wVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.e.i(jSONObject3);
                        }
                        if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                            JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION);
                            wVar.e = com.onetrust.otpublishers.headless.UI.UIProperty.e.i(jSONObject4);
                            wVar.f = com.onetrust.otpublishers.headless.UI.UIProperty.e.i(jSONObject4);
                            wVar.g = com.onetrust.otpublishers.headless.UI.UIProperty.e.i(jSONObject4);
                        }
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                        JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                            String string2 = jSONObject5.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = new com.onetrust.otpublishers.headless.UI.UIProperty.i();
                            iVar.e = string2;
                            wVar.h = iVar;
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = wVar.h;
                            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarA = com.onetrust.otpublishers.headless.UI.UIProperty.e.a(jSONObject6);
                            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVarA.b)) {
                                hVarA.h = "true";
                                iVar2.i = hVarA;
                                wVar.h = iVar2;
                            }
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                            wVar.i = com.onetrust.otpublishers.headless.UI.UIProperty.e.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                            wVar.j = com.onetrust.otpublishers.headless.UI.UIProperty.e.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                            wVar.k = com.onetrust.otpublishers.headless.UI.UIProperty.e.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES));
                        }
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                        JSONObject jSONObject7 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                        if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                            wVar.l = com.onetrust.otpublishers.headless.UI.UIProperty.e.e(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                        }
                        if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                            wVar.m = com.onetrust.otpublishers.headless.UI.UIProperty.e.e(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                        }
                    }
                } else {
                    wVar = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.w wVarF = com.onetrust.otpublishers.headless.cmp.h.a ? cVar.f(true) : tVar.k();
                com.onetrust.otpublishers.headless.UI.UIProperty.x xVarD = eVar2.d();
                if (wVar == null) {
                    if (xVarD == null || com.onetrust.otpublishers.headless.Internal.d.v(xVarD.b)) {
                        wVar = wVarF;
                    } else {
                        String str6 = xVarD.b;
                        if (wVarF == null) {
                            wVar = null;
                        } else {
                            com.onetrust.otpublishers.headless.UI.UIProperty.q qVar = wVarF.l;
                            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = qVar.a;
                            cVar2.c = str6;
                            qVar.a = cVar2;
                            wVarF.l = qVar;
                            com.onetrust.otpublishers.headless.UI.UIProperty.q qVar2 = wVarF.m;
                            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = qVar2.a;
                            cVar3.c = str6;
                            qVar2.a = cVar3;
                            wVarF.m = qVar2;
                            wVar = wVarF;
                        }
                    }
                } else if (wVarF != null) {
                    String str7 = wVar.a;
                    String str8 = wVarF.a;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(str7)) {
                        str7 = str8;
                    }
                    if (str7 != null && !com.onetrust.otpublishers.headless.Internal.d.v(str7)) {
                        wVar.a = str7;
                    }
                    wVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.k.q(wVar.c, wVarF.c);
                    wVar.e = com.onetrust.otpublishers.headless.UI.UIProperty.k.q(wVar.e, wVarF.e);
                    wVar.g = com.onetrust.otpublishers.headless.UI.UIProperty.k.q(wVar.g, wVarF.g);
                    wVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.k.q(wVar.d, wVarF.d);
                    wVar.f = com.onetrust.otpublishers.headless.UI.UIProperty.k.q(wVar.f, wVarF.f);
                    com.onetrust.otpublishers.headless.UI.UIProperty.q qVarH = com.onetrust.otpublishers.headless.UI.UIProperty.k.h(wVar.l, wVarF.l, xVarD);
                    com.onetrust.otpublishers.headless.UI.UIProperty.q qVar3 = wVarF.l;
                    String str9 = qVar3.a.e;
                    String str10 = qVar3.d;
                    String str11 = qVar3.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str9)) {
                        qVarH.a.e = str9;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str10)) {
                        qVarH.d = str10;
                        qVarH.a.d = str10;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str11)) {
                        qVarH.b = str11;
                    }
                    qVarH.e = wVarF.l.a();
                    wVar.l = qVarH;
                    com.onetrust.otpublishers.headless.UI.UIProperty.q qVarH2 = com.onetrust.otpublishers.headless.UI.UIProperty.k.h(wVar.m, wVarF.m, xVarD);
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(wVarF.m.a.e)) {
                        qVarH2.a.e = wVarF.m.a.e;
                    }
                    wVar.m = qVarH2;
                    wVar.i = com.onetrust.otpublishers.headless.UI.UIProperty.k.p(wVar.i, wVarF.i);
                    wVar.j = com.onetrust.otpublishers.headless.UI.UIProperty.k.p(wVar.j, wVarF.j);
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVarP = com.onetrust.otpublishers.headless.UI.UIProperty.k.p(wVar.k, wVarF.k);
                    String str12 = wVar.k.d;
                    String str13 = wVarF.k.d;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(str12)) {
                        str12 = str13;
                    }
                    if (str12 != null && !com.onetrust.otpublishers.headless.Internal.d.v(str12)) {
                        hVarP.d = str12;
                    }
                    wVar.k = hVarP;
                    wVar.h = com.onetrust.otpublishers.headless.UI.UIProperty.k.e(wVar.h, wVarF.h);
                    wVar.n = com.onetrust.otpublishers.headless.UI.UIProperty.k.i(wVar.n, wVarF.n);
                    String str14 = wVar.b;
                    String str15 = wVarF.b;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(str14)) {
                        str14 = str15;
                    }
                    if (str14 != null && !com.onetrust.otpublishers.headless.Internal.d.v(str14)) {
                        wVar.b = str14;
                    }
                    wVar.p = wVarF.p;
                    wVar.x = wVarF.x;
                    wVar.w = wVarF.w;
                    wVar.y = wVarF.y;
                    wVar.z = wVarF.z;
                }
                if (wVar != null) {
                    wVarJ = com.onetrust.otpublishers.headless.UI.UIProperty.k.j(vVar, wVar);
                } else {
                    wVarJ = com.onetrust.otpublishers.headless.UI.UIProperty.k.j(vVar, new com.onetrust.otpublishers.headless.UI.UIProperty.w());
                    wVarJ.o = false;
                }
                Intrinsics.checkNotNullExpressionValue(wVarJ, "getOTBannerProperty(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.x xVarD2 = eVar2.d();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = wVarJ.c;
                cVar4.getClass();
                if (!String.valueOf(true).equalsIgnoreCase(cVar4.d) || (str5 = wVarJ.c.e) == null || str5.length() == 0) {
                    wVarJ.c.f = 8;
                } else {
                    wVarJ.c.f = 0;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = wVarJ.m.a;
                Intrinsics.checkNotNullExpressionValue(cVar5, "getLinkTextProperty(...)");
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    Application application2 = aVar2.getApplication();
                    SharedPreferences sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string3);
                            hVar = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                            } else {
                                aVar = null;
                                hVar = null;
                                z = false;
                            }
                        }
                        z = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z = true;
                        } else {
                            aVar = null;
                            hVar = null;
                            z = false;
                        }
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar;
                    SharedPreferences sharedPreferences2 = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA = com.onetrust.otpublishers.headless.Internal.Helper.u.a("activeprofileId = ", string4, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(application2);
                            String strP = dVar.p(string4);
                            if (strP == null) {
                                strP = dVar.o();
                            }
                            sbA.append(strP);
                            SharedPreferences sharedPreferences3 = application2.getSharedPreferences(sbA.toString(), 0);
                            sharedPreferences2.edit();
                            sharedPreferences3.edit();
                        } else {
                            i = 0;
                        }
                        if (legacyBannerData.optBoolean("IsIabEnabled")) {
                            str3 = cVar5.e;
                            if (str3 != null || str3.length() == 0) {
                                cVar5.e = legacyBannerData.optString("BannerIABPartnersLink");
                            }
                            str4 = cVar5.e;
                            if (str4 != null || str4.length() == 0) {
                                i3 = 8;
                            } else {
                                i2 = 0;
                                i3 = i2;
                            }
                        } else {
                            if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                                sharedPreferences = aVar3;
                            } else if (z) {
                                sharedPreferences = hVar;
                            }
                            i2 = 0;
                            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false) || (str2 = cVar5.e) == null || str2.length() == 0) {
                                i3 = 8;
                            } else {
                                i3 = i2;
                            }
                        }
                        cVar5.f = i3;
                    } else {
                        hVar = hVar;
                        i = 0;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", i) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(application2);
                        String strP2 = dVar2.p(string5);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        sb.append(strP2);
                        SharedPreferences sharedPreferences4 = application2.getSharedPreferences(sb.toString(), 0);
                        sharedPreferences2.edit();
                        sharedPreferences4.edit();
                    }
                    if (legacyBannerData.optBoolean("IsIabEnabled")) {
                        str3 = cVar5.e;
                        if (str3 != null) {
                            cVar5.e = legacyBannerData.optString("BannerIABPartnersLink");
                        } else {
                            cVar5.e = legacyBannerData.optString("BannerIABPartnersLink");
                        }
                        str4 = cVar5.e;
                        if (str4 != null) {
                        }
                        i3 = 8;
                    } else {
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z) {
                                sharedPreferences = hVar;
                            }
                        } else if (z) {
                            sharedPreferences = hVar;
                        }
                        i2 = 0;
                        if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
                        }
                        i3 = 8;
                    }
                    cVar5.f = i3;
                }
                String str16 = wVarJ.l.a.e;
                if (str16 == null || str16.length() == 0) {
                    wVarJ.l.a.e = legacyBannerData.optString("BannerLinkText");
                }
                String str17 = wVarJ.l.b;
                if (str17 == null || str17.length() == 0) {
                    wVarJ.l.b = legacyBannerData.optString("BannerLink");
                }
                wVarJ.m.a = cVar5;
                wVarJ.h.b = legacyBannerData.optString("BannerCloseButtonText");
                wVarJ.n.c = legacyBannerData.optString("BannerLogoAriaLabel");
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    wVarJ.l.e = legacyBannerData.optString("PCPrivacyLinkActionAriaLabel");
                }
                androidx.lifecycle.r0<com.onetrust.otpublishers.headless.UI.DataModels.a> r0Var = aVar2.d;
                Intrinsics.checkNotNullParameter(legacyBannerData, "<this>");
                Intrinsics.checkNotNullParameter(wVarJ, "otBannerUIProperty");
                r0Var.setValue(new com.onetrust.otpublishers.headless.UI.DataModels.a(com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyBannerData, "AlertMoreInfoText", ""), com.onetrust.otpublishers.headless.UI.extensions.i.c("AlertAllowCookiesText", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.b("BannerShowRejectAllButton", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyBannerData, "BannerRejectAllButtonText", ""), com.onetrust.otpublishers.headless.UI.extensions.i.b("BannerSettingsButtonDisplayLink", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("BannerMPButtonColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("BannerMPButtonTextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("TextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("ButtonColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("ButtonTextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("BackgroundColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("BannerLinksTextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.b("ShowBannerAcceptButton", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.b("ShowBannerCookieSettings", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyBannerData, "BannerAdditionalDescPlacement", ""), com.onetrust.otpublishers.headless.UI.extensions.i.b("IsIabEnabled", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.c("IabType", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyBannerData, "BannerDPDTitle", ""), com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyBannerData, "BannerDPDDescription", ""), wVarJ, xVarD2));
            }
            aVar2.e.observe(getViewLifecycleOwner(), new c(new j0(this)));
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.d;
            OTConfiguration oTConfiguration = this.e;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0 a0Var = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            a0Var.setArguments(bundle2);
            a0Var.C = aVar4;
            a0Var.D = oTConfiguration;
            a0Var.B = this;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            a0Var.y = oTPublishersHeadlessSDK;
            this.h = a0Var;
        } else {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.d;
            OTConfiguration oTConfiguration2 = this.e;
            e1 e1Var = new e1();
            Bundle bundle3 = new Bundle();
            bundle3.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            e1Var.setArguments(bundle3);
            e1Var.C = aVar5;
            e1Var.D = oTConfiguration2;
            Intrinsics.checkNotNullExpressionValue(e1Var, "newInstance(...)");
            e1Var.B = this;
            e1Var.y = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
            this.g = e1Var;
        }
        v2.a aVar6 = v2.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar7 = this.d;
        OTConfiguration oTConfiguration3 = this.e;
        aVar6.getClass();
        v2 v2VarA = v2.a.a(aVar7, oTConfiguration3);
        v2VarA.f = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        v2VarA.g = oTPublishersHeadlessSDK2;
        this.f = v2VarA;
        Context context = getContext();
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.d.o(context) || (str = ((com.onetrust.otpublishers.headless.UI.DataModels.a) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).e)).t.y) == null || str.length() == 0) {
            return;
        }
        String str18 = ((com.onetrust.otpublishers.headless.UI.DataModels.a) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).e)).t.y;
        Intrinsics.checkNotNullExpressionValue(str18, "getBannerLandingDescription(...)");
        com.onetrust.otpublishers.headless.accessibility.d.i(context, str18);
    }

    public final void s0(String str, boolean z) {
        if (z) {
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, "type");
            aVar.b.saveConsent(str);
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.d;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar3);
        dismiss();
    }

    public final void u0() {
        if (com.onetrust.otpublishers.headless.cmp.h.a) {
            if (h0().c.getVisibility() != 0) {
                h0().c.setVisibility(0);
            }
            if (((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).t()) {
                OTLogger.a("OTCMP", 3, "renderCMPPCFragment: PC Data fetch triggered");
                Context context = getContext();
                if (context != null) {
                    l0 l0Var = new l0(this, context);
                    com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(context);
                    String str = com.onetrust.otpublishers.headless.cmp.h.b;
                    androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b;
                    Intrinsics.checkNotNullParameter(l0Var, "callback");
                    Intrinsics.checkNotNullParameter(str, "environment");
                    bVar.e(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.j(bVar, str, oTPublishersHeadlessSDK, l0Var));
                }
            } else {
                B0();
            }
        } else {
            Fragment fragment = this.g;
            Fragment fragment2 = null;
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterFragment");
                fragment = null;
            }
            if (fragment.isAdded() || getActivity() == null) {
                return;
            }
            Fragment fragment3 = this.g;
            if (fragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterFragment");
            } else {
                fragment2 = fragment3;
            }
            fragment2.show(requireActivity().getSupportFragmentManager().r().u(fragment2), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        }
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar2.f = oTUIDisplayReason;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, aVar);
    }

    public final void v0(int i) {
        com.google.android.material.bottomsheet.a aVar = this.k;
        FrameLayout frameLayout = aVar != null ? (FrameLayout) aVar.findViewById(mi0.d.design_bottom_sheet) : null;
        if (frameLayout != null) {
            this.j = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            int iB = com.onetrust.otpublishers.headless.UI.Helper.m.b(getContext(), true);
            layoutParams.height = iB;
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).d.getValue();
            String str = aVar2 != null ? aVar2.t.b : null;
            double d2 = 1.0d;
            if (str != null && str.length() != 0) {
                int iHashCode = str.hashCode();
                if (iHashCode != 288473524) {
                    if (iHashCode != 1945285198) {
                        if (iHashCode == 2002049644 && str.equals(OTBannerHeightRatio.ONE_HALF)) {
                            d2 = 0.5d;
                        }
                    } else if (str.equals(OTBannerHeightRatio.ONE_THIRD)) {
                        d2 = 0.33d;
                    }
                } else if (str.equals(OTBannerHeightRatio.TWO_THIRD)) {
                    d2 = 0.66d;
                }
            }
            if (2 != i) {
                layoutParams.height = (int) (((double) iB) * d2);
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior<View> bottomSheetBehavior = this.j;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(iB);
            }
        }
    }

    public final void w0(final com.onetrust.otpublishers.headless.UI.UIProperty.w wVar) {
        com.onetrust.otpublishers.headless.databinding.a aVar = h0().b;
        aVar.l.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.D0(this.a, view);
            }
        });
        aVar.t.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.E0(this.a, view);
            }
        });
        aVar.s.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.F0(this.a, view);
            }
        });
        aVar.v.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.G0(this.a, view);
            }
        });
        aVar.m.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.K0(this.a, view);
            }
        });
        aVar.r.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.r0(this.a, wVar, view);
            }
        });
        aVar.w.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.o0(this.a, view);
            }
        });
        aVar.o.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.x0(this.a, view);
            }
        });
        aVar.q.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.A0(this.a, view);
            }
        });
        aVar.p.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.C0(this.a, view);
            }
        });
    }

    public final void z0() {
        if (com.onetrust.otpublishers.headless.Internal.a.d(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b.getVendorListData(OTVendorListMode.IAB)) && com.onetrust.otpublishers.headless.Internal.a.d(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).b.getVendorListData(OTVendorListMode.GENERAL))) {
            return;
        }
        Fragment fragment = this.f;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
            fragment = null;
        }
        if (fragment.isAdded() || getActivity() == null) {
            return;
        }
        Fragment fragment3 = this.f;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
            fragment3 = null;
        }
        fragment3.setArguments(t4.e.a(new Pair[]{TuplesKt.to("IS_FILTERED_VENDOR_LIST", Boolean.FALSE)}));
        h0().c.setVisibility(8);
        Fragment fragment4 = this.f;
        if (fragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
        } else {
            fragment2 = fragment4;
        }
        fragment2.show(requireActivity().getSupportFragmentManager().r().u(fragment2), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
    }
}
