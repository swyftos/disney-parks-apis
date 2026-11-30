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
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBindings;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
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
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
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
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/b;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class C0206b extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.UI.a {
    public OTPublishersHeadlessSDK a;
    public final com.onetrust.otpublishers.headless.UI.Helper.b b;
    public final Lazy c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public OTConfiguration e;
    public u f;
    public ViewOnClickListenerC0213i g;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f h;
    public final com.onetrust.otpublishers.headless.UI.Helper.n i;
    public BottomSheetBehavior<View> j;
    public BottomSheetDialog k;
    public static final /* synthetic */ KProperty<Object>[] m = {Reflection.property1(new PropertyReference1Impl(C0206b.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/OtBannerContentBinding;", 0))};
    public static final a l = new a();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$a */
    public static final class a {
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0026b extends FunctionReferenceImpl implements Function1<View, com.onetrust.otpublishers.headless.databinding.d> {
        public static final C0026b a = new C0026b();

        public C0026b() {
            super(1, com.onetrust.otpublishers.headless.databinding.d.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/OtBannerContentBinding;", 0);
        }

        public final Object invoke(Object obj) {
            CoordinatorLayout coordinatorLayout = (View) obj;
            Intrinsics.checkNotNullParameter(coordinatorLayout, "p0");
            int i = R.id.ot_banner_main;
            View viewFindChildViewById = ViewBindings.findChildViewById(coordinatorLayout, i);
            if (viewFindChildViewById != null) {
                int i2 = R.id.alert_notice_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                if (textView != null) {
                    i2 = R.id.banner_additional_desc_after_desc;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                    if (textView2 != null) {
                        i2 = R.id.banner_additional_desc_after_dpd;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                        if (textView3 != null) {
                            i2 = R.id.banner_additional_desc_after_title;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                            if (textView4 != null) {
                                i2 = R.id.banner_IAB_desc;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                if (textView5 != null) {
                                    i2 = R.id.banner_IAB_title;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                    if (textView6 != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) viewFindChildViewById;
                                        i2 = R.id.banner_logo;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                        if (imageView != null) {
                                            i2 = R.id.banner_title;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                            if (textView7 != null) {
                                                i2 = R.id.banner_top_layout;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                if (linearLayout != null) {
                                                    i2 = R.id.btn_accept_cookies;
                                                    Button button = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                    if (button != null) {
                                                        i2 = R.id.btn_reject_cookies;
                                                        Button button2 = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                        if (button2 != null) {
                                                            i2 = R.id.button_layout;
                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                            if (linearLayout2 != null) {
                                                                i2 = R.id.close_banner;
                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                if (imageView2 != null) {
                                                                    i2 = R.id.close_banner_button;
                                                                    Button button3 = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                    if (button3 != null) {
                                                                        i2 = R.id.close_banner_text;
                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                        if (textView8 != null) {
                                                                            i2 = R.id.cookie_policy_banner;
                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                            if (textView9 != null) {
                                                                                i2 = R.id.cookies_setting;
                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                if (textView10 != null) {
                                                                                    i2 = R.id.cookies_setting_button;
                                                                                    Button button4 = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                    if (button4 != null) {
                                                                                        i2 = R.id.cookies_text_layout;
                                                                                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                        if (scrollView != null) {
                                                                                            i2 = R.id.floating_button_layout;
                                                                                            if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2)) != null) {
                                                                                                i2 = R.id.show_vendors_list;
                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                if (textView11 != null) {
                                                                                                    i2 = R.id.small_banner_close;
                                                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                    if (imageView3 != null) {
                                                                                                        i2 = R.id.small_banner_title;
                                                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                        if (textView12 != null) {
                                                                                                            i2 = R.id.small_banner_top_layout;
                                                                                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                            if (relativeLayout2 != null) {
                                                                                                                com.onetrust.otpublishers.headless.databinding.a aVar = new com.onetrust.otpublishers.headless.databinding.a(relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout, imageView, textView7, linearLayout, button, button2, linearLayout2, imageView2, button3, textView8, textView9, textView10, button4, scrollView, textView11, imageView3, textView12, relativeLayout2);
                                                                                                                i = R.id.progress_banner;
                                                                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(coordinatorLayout, i);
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
                throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i2)));
            }
            throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayout.getResources().getResourceName(i)));
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$c */
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ C0207c a;

        public c(C0207c c0207c) {
            Intrinsics.checkNotNullParameter(c0207c, "function");
            this.a = c0207c;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(this.a, ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$d */
    public static final class d extends Lambda implements Function0<Fragment> {
        public d() {
            super(0);
        }

        public final Object invoke() {
            return C0206b.this;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$e */
    public static final class e extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.a = dVar;
        }

        public final Object invoke() {
            return C0206b.this;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$f */
    public static final class f extends Lambda implements Function0<ViewModelStore> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        public final Object invoke() {
            return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.a).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$g */
    public static final class g extends Lambda implements Function0<CreationExtras> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        public final Object invoke() {
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
            return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.b$h */
    public static final class h extends Lambda implements Function0<ViewModelProvider.Factory> {
        public h() {
            super(0);
        }

        public final Object invoke() {
            Application application = C0206b.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.UI.viewmodel.a.C0027a(application, C0206b.this.a);
        }
    }

    public C0206b() {
        C0026b c0026b = C0026b.a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(c0026b, "viewBindingFactory");
        this.b = new com.onetrust.otpublishers.headless.UI.Helper.b(this, c0026b);
        h hVar = new h();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new e(new d()));
        this.c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.UI.viewmodel.a.class), new f(lazy), new g(lazy), hVar);
        this.i = new com.onetrust.otpublishers.headless.UI.Helper.n();
    }

    public static final void d(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        c0206b.a(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, true);
    }

    public static final void e(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.BANNER_ALLOW_ALL, "type");
        aVar.a.saveConsent(OTConsentInteractionType.BANNER_ALLOW_ALL);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = c0206b.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(3);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = c0206b.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.BANNER_ALLOW_ALL;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = c0206b.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = c0206b.d;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar3);
        c0206b.dismiss();
    }

    public static final void f(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        c0206b.b();
    }

    public static final void g(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        c0206b.b();
    }

    public static final void h(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        if (!com.onetrust.otpublishers.headless.cmp.g.i(((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).getApplication()) || !com.onetrust.otpublishers.headless.cmp.g.a) {
            c0206b.c();
            return;
        }
        if (c0206b.a().c.getVisibility() != 0) {
            c0206b.a().c.setVisibility(0);
        }
        OTLogger.a("OTCMP", 3, "onShowVendorsClicked: Vendor list Data fetch triggered");
        Context context = c0206b.getContext();
        if (context != null) {
            C0208d c0208d = new C0208d(c0206b, context);
            com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(context);
            String str = com.onetrust.otpublishers.headless.cmp.g.b;
            LifecycleOwner viewLifecycleOwner = c0206b.getViewLifecycleOwner();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).a;
            Intrinsics.checkNotNullParameter(c0208d, "callback");
            Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            aVar.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar, str, oTPublishersHeadlessSDK, c0208d));
        }
    }

    public static final void i(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.BANNER_REJECT_ALL, "type");
        aVar.a.saveConsent(OTConsentInteractionType.BANNER_REJECT_ALL);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = c0206b.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(4);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = c0206b.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.BANNER_REJECT_ALL;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = c0206b.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = c0206b.d;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar3);
        c0206b.dismiss();
    }

    public final com.onetrust.otpublishers.headless.databinding.d a() {
        return (com.onetrust.otpublishers.headless.databinding.d) this.b.getValue(this, m[0]);
    }

    public final void b() {
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            if (a().c.getVisibility() != 0) {
                a().c.setVisibility(0);
            }
            if (com.onetrust.otpublishers.headless.cmp.g.i(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).getApplication())) {
                OTLogger.a("OTCMP", 3, "renderCMPPCFragment: PC Data fetch triggered");
                Context context = getContext();
                if (context != null) {
                    C0209e c0209e = new C0209e(this, context);
                    com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(context);
                    String str = com.onetrust.otpublishers.headless.cmp.g.b;
                    LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
                    Intrinsics.checkNotNullParameter(c0209e, "callback");
                    Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                    aVar.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar, str, oTPublishersHeadlessSDK, c0209e));
                }
            } else {
                d();
            }
        } else {
            ViewOnClickListenerC0213i viewOnClickListenerC0213i = this.g;
            Fragment fragment = null;
            if (viewOnClickListenerC0213i == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterFragment");
                viewOnClickListenerC0213i = null;
            }
            if (viewOnClickListenerC0213i.isAdded() || getActivity() == null) {
                return;
            }
            Fragment fragment2 = this.g;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterFragment");
            } else {
                fragment = fragment2;
            }
            fragment.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        }
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar2);
    }

    public final void c() {
        if (com.onetrust.otpublishers.headless.Internal.a.a(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a.getVendorListData(OTVendorListMode.IAB)) && com.onetrust.otpublishers.headless.Internal.a.a(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a.getVendorListData(OTVendorListMode.GENERAL))) {
            return;
        }
        u uVar = this.f;
        Fragment fragment = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
            uVar = null;
        }
        if (uVar.isAdded() || getActivity() == null) {
            return;
        }
        u uVar2 = this.f;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
            uVar2 = null;
        }
        uVar2.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("IS_FILTERED_VENDOR_LIST", Boolean.FALSE)}));
        a().c.setVisibility(8);
        Fragment fragment2 = this.f;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
        } else {
            fragment = fragment2;
        }
        fragment.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        OTLogger.a("OTSDKBanner", 3, "onConfigurationChanged:");
        if (this.k == null && getActivity() != null) {
            OTLogger.a("OTSDKBanner", 3, "onConfigurationChanged: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                str = string;
            }
            this.k = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new BottomSheetDialog(requireActivity(), R.style.OTSDKTheme) : new BottomSheetDialog(requireActivity());
        }
        b(configuration.orientation);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this, getContext(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C0206b.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.i;
        Context contextRequireContext = requireContext();
        int i = R.layout.ot_banner_content;
        nVar.getClass();
        View viewA = com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, layoutInflater, viewGroup, i);
        Intrinsics.checkNotNullExpressionValue(viewA, "getOTView(...)");
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.d = null;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:153:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:157:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0401  */
    /* JADX WARN: Code duplicated, block: B:187:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:191:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:198:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:202:0x04df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:212:0x04f9  */
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVarA;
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
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(getContext(), "OT_BANNERinitializeViewModel")) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("OTSDKBanner", getContext(), getView());
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(requireContext(), this.e);
            JSONObject legacyBannerData = aVar2.a.getLegacyBannerData();
            if (legacyBannerData == null) {
                dismiss();
            } else {
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.a(legacyBannerData, true);
                }
                String string = aVar2.b.getString("OTT_BANNER_POSITION", "");
                if (string == null) {
                    string = "";
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.q qVar = new com.onetrust.otpublishers.headless.UI.UIProperty.q();
                if (legacyBannerData.has("BannerTitle")) {
                    qVar.a = legacyBannerData.getString("BannerTitle");
                }
                if (legacyBannerData.has("AlertNoticeText")) {
                    qVar.b = legacyBannerData.getString("AlertNoticeText");
                }
                if (legacyBannerData.has("BannerAdditionalDescription")) {
                    qVar.c = legacyBannerData.getString("BannerAdditionalDescription");
                }
                if (legacyBannerData.has("OptanonLogo")) {
                    qVar.d = legacyBannerData.getString("OptanonLogo");
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    qVar.e = string;
                }
                Intrinsics.checkNotNullExpressionValue(qVar, "getOTBannerData(...)");
                Application application = aVar2.getApplication();
                com.onetrust.otpublishers.headless.UI.UIProperty.E e2 = new com.onetrust.otpublishers.headless.UI.UIProperty.E(application);
                com.onetrust.otpublishers.headless.UI.UIProperty.o oVar = new com.onetrust.otpublishers.headless.UI.UIProperty.o(iA, application);
                com.onetrust.otpublishers.headless.cmp.c cVar = new com.onetrust.otpublishers.headless.cmp.c(iA, application);
                JSONObject jSONObjectA = e2.a();
                JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_BANNER_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_BANNER_THEME);
                if (jSONObject != null) {
                    rVar = new com.onetrust.otpublishers.headless.UI.UIProperty.r();
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                        rVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                        if (jSONObject2.has("title")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("title");
                            rVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.E.e(jSONObject3);
                            rVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.E.e(jSONObject3);
                        }
                        if (jSONObject2.has("description")) {
                            JSONObject jSONObject4 = jSONObject2.getJSONObject("description");
                            rVar.e = com.onetrust.otpublishers.headless.UI.UIProperty.E.e(jSONObject4);
                            rVar.f = com.onetrust.otpublishers.headless.UI.UIProperty.E.e(jSONObject4);
                            rVar.g = com.onetrust.otpublishers.headless.UI.UIProperty.E.e(jSONObject4);
                        }
                    }
                    if (jSONObject.has("buttons")) {
                        JSONObject jSONObject5 = jSONObject.getJSONObject("buttons");
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                            String string2 = jSONObject5.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                            C0203d c0203d = new C0203d();
                            c0203d.e = string2;
                            rVar.h = c0203d;
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                            C0203d c0203d2 = rVar.h;
                            C0202c c0202cA = com.onetrust.otpublishers.headless.UI.UIProperty.E.a(jSONObject6);
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202cA.b)) {
                                c0202cA.h = "true";
                                c0203d2.i = c0202cA;
                                rVar.h = c0203d2;
                            }
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                            rVar.i = com.onetrust.otpublishers.headless.UI.UIProperty.E.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                            rVar.j = com.onetrust.otpublishers.headless.UI.UIProperty.E.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                            rVar.k = com.onetrust.otpublishers.headless.UI.UIProperty.E.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES));
                        }
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                        JSONObject jSONObject7 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                        if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                            rVar.l = com.onetrust.otpublishers.headless.UI.UIProperty.E.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                        }
                        if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                            rVar.m = com.onetrust.otpublishers.headless.UI.UIProperty.E.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                        }
                    }
                } else {
                    rVar = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.r rVarA2 = com.onetrust.otpublishers.headless.cmp.g.a ? cVar.a(true) : oVar.b();
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVarB = e2.b();
                if (rVar == null) {
                    if (sVarB == null || com.onetrust.otpublishers.headless.Internal.d.d(sVarB.b)) {
                        rVar = rVarA2;
                    } else {
                        String str6 = sVarB.b;
                        if (rVarA2 == null) {
                            rVar = null;
                        } else {
                            com.onetrust.otpublishers.headless.UI.UIProperty.l lVar = rVarA2.l;
                            com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = lVar.a;
                            c2.c = str6;
                            lVar.a = c2;
                            rVarA2.l = lVar;
                            com.onetrust.otpublishers.headless.UI.UIProperty.l lVar2 = rVarA2.m;
                            com.onetrust.otpublishers.headless.UI.UIProperty.C c3 = lVar2.a;
                            c3.c = str6;
                            lVar2.a = c3;
                            rVarA2.m = lVar2;
                            rVar = rVarA2;
                        }
                    }
                } else if (rVarA2 != null) {
                    String str7 = rVar.a;
                    String str8 = rVarA2.a;
                    if (com.onetrust.otpublishers.headless.Internal.d.d(str7)) {
                        str7 = str8;
                    }
                    if (str7 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str7)) {
                        rVar.a = str7;
                    }
                    rVar.c = com.onetrust.otpublishers.headless.UI.UIProperty.f.c(rVar.c, rVarA2.c);
                    rVar.e = com.onetrust.otpublishers.headless.UI.UIProperty.f.c(rVar.e, rVarA2.e);
                    rVar.g = com.onetrust.otpublishers.headless.UI.UIProperty.f.c(rVar.g, rVarA2.g);
                    rVar.d = com.onetrust.otpublishers.headless.UI.UIProperty.f.c(rVar.d, rVarA2.d);
                    rVar.f = com.onetrust.otpublishers.headless.UI.UIProperty.f.c(rVar.f, rVarA2.f);
                    com.onetrust.otpublishers.headless.UI.UIProperty.l lVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(rVar.l, rVarA2.l, sVarB);
                    com.onetrust.otpublishers.headless.UI.UIProperty.l lVar3 = rVarA2.l;
                    String str9 = lVar3.a.e;
                    String str10 = lVar3.d;
                    String str11 = lVar3.b;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(str9)) {
                        lVarA.a.e = str9;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(str10)) {
                        lVarA.d = str10;
                        lVarA.a.d = str10;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(str11)) {
                        lVarA.b = str11;
                    }
                    lVarA.e = rVarA2.l.a();
                    rVar.l = lVarA;
                    com.onetrust.otpublishers.headless.UI.UIProperty.l lVarA2 = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(rVar.m, rVarA2.m, sVarB);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(rVarA2.m.a.e)) {
                        lVarA2.a.e = rVarA2.m.a.e;
                    }
                    rVar.m = lVarA2;
                    rVar.i = com.onetrust.otpublishers.headless.UI.UIProperty.f.b(rVar.i, rVarA2.i);
                    rVar.j = com.onetrust.otpublishers.headless.UI.UIProperty.f.b(rVar.j, rVarA2.j);
                    C0202c c0202cB = com.onetrust.otpublishers.headless.UI.UIProperty.f.b(rVar.k, rVarA2.k);
                    String str12 = rVar.k.d;
                    String str13 = rVarA2.k.d;
                    if (com.onetrust.otpublishers.headless.Internal.d.d(str12)) {
                        str12 = str13;
                    }
                    if (str12 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str12)) {
                        c0202cB.d = str12;
                    }
                    rVar.k = c0202cB;
                    rVar.h = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(rVar.h, rVarA2.h);
                    rVar.n = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(rVar.n, rVarA2.n);
                    String str14 = rVar.b;
                    String str15 = rVarA2.b;
                    if (com.onetrust.otpublishers.headless.Internal.d.d(str14)) {
                        str14 = str15;
                    }
                    if (str14 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str14)) {
                        rVar.b = str14;
                    }
                    rVar.p = rVarA2.p;
                    rVar.x = rVarA2.x;
                    rVar.w = rVarA2.w;
                    rVar.y = rVarA2.y;
                    rVar.z = rVarA2.z;
                }
                if (rVar != null) {
                    rVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(qVar, rVar);
                } else {
                    rVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(qVar, new com.onetrust.otpublishers.headless.UI.UIProperty.r());
                    rVarA.o = false;
                }
                Intrinsics.checkNotNullExpressionValue(rVarA, "getOTBannerProperty(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVarB2 = e2.b();
                com.onetrust.otpublishers.headless.UI.UIProperty.C c4 = rVarA.c;
                c4.getClass();
                if (!String.valueOf(true).equalsIgnoreCase(c4.d) || (str5 = rVarA.c.e) == null || str5.length() == 0) {
                    rVarA.c.f = 8;
                } else {
                    rVarA.c.f = 0;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.C c5 = rVarA.m.a;
                Intrinsics.checkNotNullExpressionValue(c5, "getLinkTextProperty(...)");
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    Application application2 = aVar2.getApplication();
                    SharedPreferences sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z2) {
                        if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string3);
                            hVar = null;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z3) {
                        if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA = C0152b.a("activeprofileId = ", string4, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(application2);
                            String strD = dVar.d(string4);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            SharedPreferences sharedPreferences3 = application2.getSharedPreferences(sbA.append(strD).toString(), 0);
                            sharedPreferences2.edit();
                            sharedPreferences3.edit();
                        } else {
                            i = 0;
                        }
                        if (legacyBannerData.optBoolean("IsIabEnabled")) {
                            str3 = c5.e;
                            if (str3 != null || str3.length() == 0) {
                                c5.e = legacyBannerData.optString("BannerIABPartnersLink");
                            }
                            str4 = c5.e;
                            if (str4 != null || str4.length() == 0) {
                                i3 = 8;
                            } else {
                                i2 = 0;
                                i3 = i2;
                            }
                        } else {
                            if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                                sharedPreferences = aVar3;
                            } else if (z) {
                                sharedPreferences = hVar;
                            }
                            i2 = 0;
                            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false) || (str2 = c5.e) == null || str2.length() == 0) {
                                i3 = 8;
                            } else {
                                i3 = i2;
                            }
                        }
                        c5.f = i3;
                    } else {
                        hVar = hVar;
                        i = 0;
                    }
                    if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", i) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(application2);
                        String strD2 = dVar2.d(string5);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        SharedPreferences sharedPreferences4 = application2.getSharedPreferences(sb.append(strD2).toString(), 0);
                        sharedPreferences2.edit();
                        sharedPreferences4.edit();
                    }
                    if (legacyBannerData.optBoolean("IsIabEnabled")) {
                        str3 = c5.e;
                        if (str3 != null) {
                            c5.e = legacyBannerData.optString("BannerIABPartnersLink");
                        } else {
                            c5.e = legacyBannerData.optString("BannerIABPartnersLink");
                        }
                        str4 = c5.e;
                        if (str4 != null) {
                        }
                        i3 = 8;
                    } else {
                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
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
                    c5.f = i3;
                }
                String str16 = rVarA.l.a.e;
                if (str16 == null || str16.length() == 0) {
                    rVarA.l.a.e = legacyBannerData.optString("BannerLinkText");
                }
                String str17 = rVarA.l.b;
                if (str17 == null || str17.length() == 0) {
                    rVarA.l.b = legacyBannerData.optString("BannerLink");
                }
                rVarA.m.a = c5;
                rVarA.h.b = legacyBannerData.optString("BannerCloseButtonText");
                rVarA.n.c = legacyBannerData.optString("BannerLogoAriaLabel");
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    rVarA.l.e = legacyBannerData.optString("PCPrivacyLinkActionAriaLabel");
                }
                MutableLiveData<com.onetrust.otpublishers.headless.UI.DataModels.a> mutableLiveData = aVar2.c;
                Intrinsics.checkNotNullParameter(legacyBannerData, "<this>");
                Intrinsics.checkNotNullParameter(rVarA, "otBannerUIProperty");
                mutableLiveData.setValue(new com.onetrust.otpublishers.headless.UI.DataModels.a(com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyBannerData, "AlertMoreInfoText", ""), com.onetrust.otpublishers.headless.UI.extensions.h.b("AlertAllowCookiesText", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.a("BannerShowRejectAllButton", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyBannerData, "BannerRejectAllButtonText", ""), com.onetrust.otpublishers.headless.UI.extensions.h.a("BannerSettingsButtonDisplayLink", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("BannerMPButtonColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("BannerMPButtonTextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("TextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("ButtonColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("ButtonTextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("BackgroundColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("BannerLinksTextColor", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.a("ShowBannerAcceptButton", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.a("ShowBannerCookieSettings", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyBannerData, "BannerAdditionalDescPlacement", ""), com.onetrust.otpublishers.headless.UI.extensions.h.a("IsIabEnabled", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.b("IabType", legacyBannerData), com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyBannerData, "BannerDPDTitle", ""), com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyBannerData, "BannerDPDDescription", ""), rVarA, sVarB2));
            }
            aVar2.d.observe(getViewLifecycleOwner(), new c(new C0207c(this)));
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.d;
            OTConfiguration oTConfiguration = this.e;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f fVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            fVar.setArguments(bundle2);
            fVar.C = aVar4;
            fVar.D = oTConfiguration;
            fVar.B = this;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            fVar.y = oTPublishersHeadlessSDK;
            this.h = fVar;
        } else {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar5 = this.d;
            OTConfiguration oTConfiguration2 = this.e;
            ViewOnClickListenerC0213i viewOnClickListenerC0213i = new ViewOnClickListenerC0213i();
            Bundle bundle3 = new Bundle();
            bundle3.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            viewOnClickListenerC0213i.setArguments(bundle3);
            viewOnClickListenerC0213i.C = aVar5;
            viewOnClickListenerC0213i.D = oTConfiguration2;
            Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC0213i, "newInstance(...)");
            viewOnClickListenerC0213i.B = this;
            viewOnClickListenerC0213i.y = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
            this.g = viewOnClickListenerC0213i;
        }
        u.a aVar6 = u.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar7 = this.d;
        OTConfiguration oTConfiguration3 = this.e;
        aVar6.getClass();
        u uVarA = u.a.a(aVar7, oTConfiguration3);
        uVarA.f = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        uVarA.g = oTPublishersHeadlessSDK2;
        this.f = uVarA;
        Context context = getContext();
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.a.e(context) || (str = ((com.onetrust.otpublishers.headless.UI.DataModels.a) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).d)).t.y) == null || str.length() == 0) {
            return;
        }
        String str18 = ((com.onetrust.otpublishers.headless.UI.DataModels.a) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).d)).t.y;
        Intrinsics.checkNotNullExpressionValue(str18, "getBannerLandingDescription(...)");
        com.onetrust.otpublishers.headless.accessibility.a.b(context, str18);
    }

    public final void a(String str, boolean z) {
        if (z) {
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, "type");
            aVar.a.saveConsent(str);
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.i;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.d;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar3);
        dismiss();
    }

    public final void d() {
        com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f fVar = this.h;
        Fragment fragment = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpPreferenceCenterFragment");
            fVar = null;
        }
        if (fVar.isAdded() || getActivity() == null) {
            return;
        }
        a().c.setVisibility(8);
        Fragment fragment2 = this.h;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpPreferenceCenterFragment");
        } else {
            fragment = fragment2;
        }
        fragment.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    public static final void a(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        c0206b.a(OTConsentInteractionType.BANNER_CLOSE, true);
    }

    public static final void a(C0206b c0206b, com.onetrust.otpublishers.headless.UI.UIProperty.r rVar, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        Intrinsics.checkNotNullParameter(rVar, "$otBannerUIProperty");
        com.onetrust.otpublishers.headless.Internal.d.a(c0206b.requireContext(), rVar.l.b);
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
            u.a aVar = u.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
            OTConfiguration oTConfiguration = this.e;
            aVar.getClass();
            u uVarA = u.a.a(aVar2, oTConfiguration);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            uVarA.g = oTPublishersHeadlessSDK;
            uVarA.f = this;
            this.f = uVarA;
            return;
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.d;
            OTConfiguration oTConfiguration2 = this.e;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f fVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            fVar.setArguments(bundle);
            fVar.C = aVar3;
            fVar.D = oTConfiguration2;
            fVar.B = this;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
            fVar.y = oTPublishersHeadlessSDK2;
            this.h = fVar;
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.d;
        OTConfiguration oTConfiguration3 = this.e;
        ViewOnClickListenerC0213i viewOnClickListenerC0213i = new ViewOnClickListenerC0213i();
        Bundle bundle2 = new Bundle();
        bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnClickListenerC0213i.setArguments(bundle2);
        viewOnClickListenerC0213i.C = aVar4;
        viewOnClickListenerC0213i.D = oTConfiguration3;
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC0213i, "newInstance(...)");
        viewOnClickListenerC0213i.B = this;
        viewOnClickListenerC0213i.y = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).a;
        this.g = viewOnClickListenerC0213i;
    }

    public static final void c(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        c0206b.a(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, true);
    }

    public final void b(final com.onetrust.otpublishers.headless.UI.UIProperty.r rVar) {
        com.onetrust.otpublishers.headless.databinding.a aVar = a().b;
        aVar.l.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.e(this.f$0, view);
            }
        });
        aVar.t.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.f(this.f$0, view);
            }
        });
        aVar.s.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.g(this.f$0, view);
            }
        });
        aVar.v.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.h(this.f$0, view);
            }
        });
        aVar.m.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.i(this.f$0, view);
            }
        });
        aVar.r.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.a(this.f$0, rVar, view);
            }
        });
        aVar.w.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.a(this.f$0, view);
            }
        });
        aVar.o.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.b(this.f$0, view);
            }
        });
        aVar.q.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.c(this.f$0, view);
            }
        });
        aVar.p.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0206b.d(this.f$0, view);
            }
        });
    }

    public static final void b(C0206b c0206b, View view) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        c0206b.a(OTConsentInteractionType.BANNER_CLOSE, true);
    }

    public static final void b(C0206b c0206b, com.onetrust.otpublishers.headless.UI.DataModels.a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.r rVar, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Float floatOrNull;
        C0202c c0202c;
        C0202c c0202c2;
        C0202c c0202c3;
        C0202c c0202c4;
        C0202c c0202c5;
        C0202c c0202c6;
        String str7;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = c0206b.a().b;
        c0206b.a(rVar);
        Button button = aVar2.l;
        C0202c c0202c7 = rVar.i;
        Intrinsics.checkNotNullExpressionValue(c0202c7, "getAcceptAllButtonProperty(...)");
        button.setText(aVar.b);
        Intrinsics.checkNotNull(button);
        button.setVisibility((!aVar.m || (str7 = aVar.b) == null || str7.length() == 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.c.getValue();
        String str8 = (aVar4 == null || (c0202c6 = aVar4.t.i) == null) ? null : c0202c6.b;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 != null) {
            str = str8;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar5 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.c.getValue();
            if (aVar5 != null) {
                str8 = aVar5.i;
                str = str8;
            } else {
                str = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar6 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar7 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.c.getValue();
        String strE = (aVar7 == null || (c0202c5 = aVar7.t.i) == null) ? null : c0202c5.e();
        if (strE == null || strE.length() == 0) {
            strE = null;
        }
        if (strE != null) {
            str2 = strE;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar8 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.c.getValue();
            if (aVar8 != null) {
                strE = aVar8.j;
                str2 = strE;
            } else {
                str2 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button, c0202c7, str, str2, c0202c7.d, c0206b.e);
        Button button2 = aVar2.m;
        C0202c c0202c8 = rVar.j;
        Intrinsics.checkNotNullExpressionValue(c0202c8, "getRejectAllButtonProperty(...)");
        Intrinsics.checkNotNull(button2);
        button2.setVisibility(aVar.c ? 0 : 8);
        button2.setText(aVar.d);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar9 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar10 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar9.c.getValue();
        String str9 = (aVar10 == null || (c0202c4 = aVar10.t.j) == null) ? null : c0202c4.b;
        if (str9 == null || str9.length() == 0) {
            str9 = null;
        }
        if (str9 != null) {
            str3 = str9;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar11 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar9.c.getValue();
            if (aVar11 != null) {
                str9 = aVar11.i;
                str3 = str9;
            } else {
                str3 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar12 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar13 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar12.c.getValue();
        String strE2 = (aVar13 == null || (c0202c3 = aVar13.t.j) == null) ? null : c0202c3.e();
        if (strE2 == null || strE2.length() == 0) {
            strE2 = null;
        }
        if (strE2 != null) {
            str4 = strE2;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar14 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar12.c.getValue();
            if (aVar14 != null) {
                strE2 = aVar14.j;
                str4 = strE2;
            } else {
                str4 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button2, c0202c8, str3, str4, c0202c8.d, c0206b.e);
        com.onetrust.otpublishers.headless.databinding.a aVar15 = c0206b.a().b;
        C0202c c0202c9 = rVar.k;
        Intrinsics.checkNotNullExpressionValue(c0202c9, "getShowPreferencesButtonProperty(...)");
        Button button3 = aVar15.t;
        button3.setText(aVar.a);
        Intrinsics.checkNotNull(button3);
        button3.setVisibility((!aVar.n || aVar.e) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar16 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar17 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar16.c.getValue();
        String str10 = (aVar17 == null || (c0202c2 = aVar17.t.k) == null) ? null : c0202c2.b;
        if (str10 == null || str10.length() == 0) {
            str10 = null;
        }
        if (str10 != null) {
            str5 = str10;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar18 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar16.c.getValue();
            if (aVar18 != null) {
                str10 = aVar18.f;
                str5 = str10;
            } else {
                str5 = null;
            }
        }
        String strB = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).b();
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar19 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar20 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar19.c.getValue();
        String str11 = (aVar20 == null || (c0202c = aVar20.t.k) == null) ? null : c0202c.d;
        if (str11 == null || str11.length() == 0) {
            str11 = null;
        }
        if (str11 != null) {
            str6 = str11;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar21 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar19.c.getValue();
            if (aVar21 != null) {
                str11 = aVar21.g;
                str6 = str11;
            } else {
                str6 = null;
            }
        }
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button3, c0202c9, str5, strB, str6, c0206b.e);
        String str12 = rVar.x;
        Intrinsics.checkNotNullParameter(button3, "<this>");
        ViewCompat.setAccessibilityDelegate(button3, new com.onetrust.otpublishers.headless.UI.extensions.m.a(str12));
        TextView textView = aVar15.s;
        textView.setText(aVar.a);
        Intrinsics.checkNotNull(textView);
        textView.setVisibility((aVar.n && aVar.e) ? 0 : 8);
        String strB2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).b();
        OTConfiguration oTConfiguration = c0206b.e;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(c0202c9, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c0202c9.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, iVar, oTConfiguration);
        String str13 = iVar.b;
        if (str13 != null) {
            String str14 = str13.length() > 0 ? str13 : null;
            if (str14 != null && (floatOrNull = StringsKt.toFloatOrNull(str14)) != null) {
                textView.setTextSize(floatOrNull.floatValue());
            }
        }
        if (strB2 != null && strB2.length() != 0) {
            textView.setTextColor(Color.parseColor(strB2));
        }
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, sVar);
        textView.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(aVar.a, rVar.z));
        String str15 = rVar.x;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ViewCompat.setAccessibilityDelegate(textView, new com.onetrust.otpublishers.headless.UI.extensions.m.a(str15));
    }

    public final void b(int i) {
        BottomSheetDialog bottomSheetDialog = this.k;
        FrameLayout frameLayout = bottomSheetDialog != null ? (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet) : null;
        if (frameLayout != null) {
            this.j = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(getContext(), true);
            layoutParams.height = iA;
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue()).c.getValue();
            String str = aVar != null ? aVar.t.b : null;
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
                layoutParams.height = (int) (((double) iA) * d2);
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior<View> bottomSheetBehavior = this.j;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(iA);
            }
        }
    }

    public static final void a(C0206b c0206b, com.onetrust.otpublishers.headless.UI.UIProperty.r rVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c3;
        C0203d c0203d;
        RelativeLayout relativeLayout = c0206b.a().b.y;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "smallBannerTopLayout");
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).c.getValue();
        String str = null;
        relativeLayout.setVisibility(Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar != null ? aVar.t.b : null) ? 0 : 8);
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar.b)) {
            ImageView imageView = c0206b.a().b.w;
            C0203d c0203d2 = rVar.h;
            Intrinsics.checkNotNullExpressionValue(c0203d2, "getCloseButtonProperty(...)");
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar2.c.getValue();
            String str2 = (aVar3 == null || (c0203d = aVar3.t.h) == null) ? null : c0203d.e;
            if (str2 == null || str2.length() == 0) {
                str2 = null;
            }
            if (str2 == null) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar2.c.getValue();
                str2 = (aVar4 == null || (c3 = aVar4.t.e) == null) ? null : c3.c;
            }
            imageView.setColorFilter(Color.parseColor(str2));
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(Boolean.parseBoolean(c0203d2.d) ? 0 : 8);
            imageView.setContentDescription(c0203d2.b);
            TextView textView = c0206b.a().b.x;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c4 = rVar.c;
            Intrinsics.checkNotNullExpressionValue(c4, "getSummaryTitleTextProperty(...)");
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(com.onetrust.otpublishers.headless.UI.extensions.g.a(c4.f) ? 0 : 8);
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar5 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar6 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar5.c.getValue();
            String str3 = (aVar6 == null || (c2 = aVar6.t.c) == null) ? null : c2.c;
            if (str3 == null || str3.length() == 0) {
                str3 = null;
            }
            if (str3 == null) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar7 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar5.c.getValue();
                if (aVar7 != null) {
                    str = aVar7.h;
                }
            } else {
                str = str3;
            }
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, c4, str, true, c0206b.e);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, c4.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03a4 A[PHI: r14
  0x03a4: PHI (r14v5 java.lang.String) = (r14v4 java.lang.String), (r14v7 java.lang.String) binds: [B:174:0x0363, B:171:0x031a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:204:0x045c  */
    public static final void a(C0206b c0206b, com.onetrust.otpublishers.headless.UI.DataModels.a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.r rVar, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar) {
        String str;
        String str2;
        TextView textView;
        String str3;
        String strReplace$default;
        String str4;
        String strReplace$default2;
        String str5;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c3;
        String str6;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c4;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c5;
        String str7;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c6;
        C0203d c0203d;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = c0206b.a().b;
        LinearLayout linearLayout = aVar2.k;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "bannerTopLayout");
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).c.getValue();
        linearLayout.setVisibility(!Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar3 != null ? aVar3.t.b : null) ? 0 : 8);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar4 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar5 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar4.c.getValue();
        String str8 = aVar5 != null ? aVar5.t.a : null;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar6 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar4.c.getValue();
            str8 = aVar6 != null ? aVar6.k : null;
        }
        if (str8 != null && str8.length() != 0) {
            aVar2.h.setBackgroundColor(Color.parseColor(str8));
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar7 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar8 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar7.c.getValue();
        String str9 = (aVar8 == null || (c0203d = aVar8.t.h) == null) ? null : c0203d.e;
        if (str9 == null || str9.length() == 0) {
            str9 = null;
        }
        if (str9 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar9 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar7.c.getValue();
            str9 = (aVar9 == null || (c6 = aVar9.t.e) == null) ? null : c6.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str9)) {
            aVar2.o.getDrawable().setTint(Color.parseColor(str9));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.C c7 = rVar.e;
        Intrinsics.checkNotNullExpressionValue(c7, "getSummaryTitleDescriptionTextProperty(...)");
        Intrinsics.checkNotNullParameter(c7, "<this>");
        c7.getClass();
        if (String.valueOf(true).equalsIgnoreCase(c7.d) && (str7 = c7.e) != null && str7.length() != 0) {
            TextView textView2 = aVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView2, "alertNoticeText");
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView2, c7.e);
        } else {
            TextView textView3 = aVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView3, "alertNoticeText");
            textView3.setVisibility(8);
        }
        TextView textView4 = aVar2.r;
        Intrinsics.checkNotNull(textView4);
        textView4.setVisibility(Boolean.parseBoolean(aVar.t.l.d) ? 0 : 8);
        textView4.setText(rVar.l.a.e);
        com.onetrust.otpublishers.headless.databinding.a aVar10 = c0206b.a().b;
        TextView textView5 = aVar10.j;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c8 = rVar.c;
        Intrinsics.checkNotNullExpressionValue(c8, "getSummaryTitleTextProperty(...)");
        Intrinsics.checkNotNull(textView5);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar11 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar12 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar11.c.getValue();
        String str10 = (aVar12 == null || (c5 = aVar12.t.c) == null) ? null : c5.c;
        if (str10 == null || str10.length() == 0) {
            str10 = null;
        }
        if (str10 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar13 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar11.c.getValue();
            str10 = aVar13 != null ? aVar13.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView5, c8, str10, true, c0206b.e);
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar.b)) {
            textView5.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.UI.UIProperty.C c9 = rVar.c;
            Intrinsics.checkNotNullExpressionValue(c9, "getSummaryTitleTextProperty(...)");
            String str11 = c9.e;
            int i = c9.f;
            Intrinsics.checkNotNullParameter(textView5, "<this>");
            textView5.setVisibility(i);
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView5, str11);
        }
        TextView textView6 = aVar10.g;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c10 = rVar.d;
        Intrinsics.checkNotNullExpressionValue(c10, "getIabTitleTextProperty(...)");
        Intrinsics.checkNotNull(textView6);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar14 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar15 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar14.c.getValue();
        String str12 = (aVar15 == null || (c4 = aVar15.t.d) == null) ? null : c4.c;
        if (str12 == null || str12.length() == 0) {
            str12 = null;
        }
        if (str12 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar16 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar14.c.getValue();
            str12 = aVar16 != null ? aVar16.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView6, c10, str12, true, c0206b.e);
        textView6.setVisibility((!aVar.p || (str6 = aVar.q) == null || str6.length() == 0 || aVar.r.length() <= 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView6, aVar.r);
        com.onetrust.otpublishers.headless.databinding.a aVar17 = c0206b.a().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c11 = rVar.e;
        Intrinsics.checkNotNullExpressionValue(c11, "getSummaryTitleDescriptionTextProperty(...)");
        TextView textView7 = aVar17.b;
        Intrinsics.checkNotNullExpressionValue(textView7, "alertNoticeText");
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar18 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar19 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar18.c.getValue();
        String str13 = (aVar19 == null || (c3 = aVar19.t.e) == null) ? null : c3.c;
        if (str13 == null || str13.length() == 0) {
            str13 = null;
        }
        if (str13 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar20 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar18.c.getValue();
            str13 = aVar20 != null ? aVar20.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView7, c11, str13, false, c0206b.e);
        TextView textView8 = aVar17.f;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c12 = rVar.f;
        Intrinsics.checkNotNullExpressionValue(c12, "getIabTitleDescriptionTextProperty(...)");
        Intrinsics.checkNotNull(textView8);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar21 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar22 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar21.c.getValue();
        String str14 = (aVar22 == null || (c2 = aVar22.t.f) == null) ? null : c2.c;
        if (str14 == null || str14.length() == 0) {
            str14 = null;
        }
        if (str14 == null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar23 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar21.c.getValue();
            str14 = aVar23 != null ? aVar23.h : null;
        }
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView8, c12, str14, false, c0206b.e);
        textView8.setVisibility((!aVar.p || (str5 = aVar.q) == null || str5.length() == 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.viewmodel.a aVar24 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue();
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar25 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.c.getValue();
        String str15 = "";
        if (aVar25 == null || (str3 = aVar25.s) == null) {
            str = null;
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar26 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.c.getValue();
            String str16 = aVar26 != null ? aVar26.s : null;
            Pattern patternCompile = Pattern.compile(".*\\<[^>]+>.*", 32);
            if (str16 == null) {
                str16 = "";
            }
            if (patternCompile.matcher(str16).matches()) {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar27 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.c.getValue();
                if (aVar27 != null && (str4 = aVar27.s) != null && (strReplace$default2 = StringsKt.replace$default(str4, "\\/", "/", false, 4, (Object) null)) != null) {
                    str15 = strReplace$default2;
                }
                str = null;
                if (StringsKt.startsWith$default(str15, "[", false, 2, (Object) null) || StringsKt.endsWith$default(str15, "]", false, 2, (Object) null)) {
                    if (((com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.c.getValue()) != null) {
                        Intrinsics.checkNotNullParameter(str15, "dpdDesc");
                        strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str15, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
                        str15 = strReplace$default;
                    } else {
                        str15 = str;
                    }
                }
            } else {
                str = null;
                if (((com.onetrust.otpublishers.headless.UI.DataModels.a) aVar24.c.getValue()) != null) {
                    Intrinsics.checkNotNullParameter(str3, "dpdDesc");
                    strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str3, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
                    str15 = strReplace$default;
                } else {
                    str15 = str;
                }
            }
        }
        textView8.setText(str15);
        c0206b.a(aVar, rVar, sVar);
        com.onetrust.otpublishers.headless.databinding.a aVar28 = c0206b.a().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c13 = rVar.g;
        Intrinsics.checkNotNullExpressionValue(c13, "getSummaryAdditionalDescriptionTextProperty(...)");
        TextView textView9 = aVar28.e;
        Intrinsics.checkNotNullExpressionValue(textView9, "bannerAdditionalDescAfterTitle");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView9, c13, ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).a(), false, c0206b.e);
        TextView textView10 = aVar28.c;
        Intrinsics.checkNotNullExpressionValue(textView10, "bannerAdditionalDescAfterDesc");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView10, c13, ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).a(), false, c0206b.e);
        TextView textView11 = aVar28.d;
        Intrinsics.checkNotNullExpressionValue(textView11, "bannerAdditionalDescAfterDpd");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView11, c13, ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).a(), false, c0206b.e);
        String str17 = aVar.o;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c14 = rVar.g;
        Intrinsics.checkNotNullExpressionValue(c14, "getSummaryAdditionalDescriptionTextProperty(...)");
        String str18 = c14.e;
        Intrinsics.checkNotNullParameter(c14, "<this>");
        if (String.valueOf(true).equalsIgnoreCase(c14.d) && (str2 = c14.e) != null && str2.length() != 0) {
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
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, str18);
        }
        ImageView imageView = c0206b.a().b.i;
        Intrinsics.checkNotNull(imageView);
        com.onetrust.otpublishers.headless.UI.DataModels.a aVar29 = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).c.getValue();
        imageView.setVisibility(Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar29 != null ? aVar29.t.b : str) ? 8 : 0);
        imageView.setContentDescription(rVar.n.a());
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVar = rVar.n;
        Intrinsics.checkNotNullExpressionValue(mVar, "getLogoProperty(...)");
        if (mVar.d()) {
            c0206b.a(imageView, mVar);
        } else {
            imageView.getLayoutParams().height = -2;
            imageView.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0214 A[PHI: r0
  0x0214: PHI (r0v16 java.lang.String) = (r0v15 java.lang.String), (r0v23 java.lang.String) binds: [B:85:0x01e6, B:96:0x0205] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x019d A[PHI: r3
  0x019d: PHI (r3v28 java.lang.String) = (r3v27 java.lang.String), (r3v35 java.lang.String), (r3v36 java.lang.String) binds: [B:55:0x016d, B:66:0x018c, B:69:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(com.onetrust.otpublishers.headless.UI.DataModels.a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.r rVar, com.onetrust.otpublishers.headless.UI.UIProperty.s sVar) {
        C0203d c0203d;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        String str;
        String str2;
        C0203d c0203d2;
        C0203d c0203d3;
        C0202c c0202c;
        C0203d c0203d4;
        C0202c c0202c2;
        CharSequence text;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = a().b;
        TextView textView = aVar2.v;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB = rVar.n().b();
        Intrinsics.checkNotNullExpressionValue(cB, "getLinkTextProperty(...)");
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarN = rVar.n();
        Intrinsics.checkNotNullExpressionValue(lVarN, "getVendorListLinkProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, lVarN, sVar, aVar, this.e);
        textView.setText(cB.b());
        textView.setVisibility((!com.onetrust.otpublishers.headless.UI.extensions.g.a(cB.d()) || (text = textView.getText()) == null || text.length() == 0) ? 8 : 0);
        textView.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(cB.b(), rVar.g()));
        com.onetrust.otpublishers.headless.UI.extensions.m.b(textView, rVar.h());
        TextView textView2 = aVar2.r;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarI = rVar.i();
        Intrinsics.checkNotNullExpressionValue(lVarI, "getPolicyLinkProperty(...)");
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView2, lVarI, sVar, aVar, this.e);
        com.onetrust.otpublishers.headless.UI.extensions.m.b(textView2, lVarI.a());
        String strE = rVar.e();
        if (strE != null && strE.length() != 0) {
            textView2.setContentDescription(lVarI.b().b() + ".  " + rVar.e() + ".  " + rVar.g());
        }
        C0203d c0203dC = rVar.c();
        Intrinsics.checkNotNullExpressionValue(c0203dC, "getCloseButtonProperty(...)");
        if (!Boolean.parseBoolean(c0203dC.c())) {
            ImageView imageView = aVar2.o;
            Intrinsics.checkNotNullExpressionValue(imageView, "closeBanner");
            imageView.setVisibility(8);
            return;
        }
        if (com.onetrust.otpublishers.headless.UI.extensions.b.a(c0203dC)) {
            Button button = a().b.p;
            C0202c c0202c3 = c0203dC.i;
            Intrinsics.checkNotNullExpressionValue(c0202c3, "getButtonProperty(...)");
            String str3 = null;
            if (Boolean.parseBoolean(c0202c3.h)) {
                button.setText(c0203dC.i.d());
                Intrinsics.checkNotNull(button);
                button.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.viewmodel.a aVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.c.getValue();
                String str4 = (aVar4 == null || (c0203d4 = aVar4.t.h) == null || (c0202c2 = c0203d4.i) == null) ? null : c0202c2.b;
                if (str4 == null || str4.length() == 0) {
                    str4 = null;
                }
                if (str4 != null) {
                    str = str4;
                } else {
                    com.onetrust.otpublishers.headless.UI.DataModels.a aVar5 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar3.c.getValue();
                    if (aVar5 != null) {
                        str4 = aVar5.i;
                        str = str4;
                    } else {
                        str = null;
                    }
                }
                com.onetrust.otpublishers.headless.UI.viewmodel.a aVar6 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar7 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.c.getValue();
                String strE2 = (aVar7 == null || (c0203d3 = aVar7.t.h) == null || (c0202c = c0203d3.i) == null) ? null : c0202c.e();
                if (strE2 == null || strE2.length() == 0) {
                    strE2 = null;
                }
                if (strE2 != null) {
                    str2 = strE2;
                } else {
                    com.onetrust.otpublishers.headless.UI.DataModels.a aVar8 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.c.getValue();
                    strE2 = (aVar8 == null || (c0203d2 = aVar8.t.h) == null) ? null : c0203d2.a;
                    if (strE2 == null || strE2.length() == 0) {
                        strE2 = null;
                    }
                    if (strE2 != null) {
                        str2 = strE2;
                    } else {
                        com.onetrust.otpublishers.headless.UI.DataModels.a aVar9 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar6.c.getValue();
                        if (aVar9 != null) {
                            strE2 = aVar9.j;
                            str2 = strE2;
                        } else {
                            str2 = null;
                        }
                    }
                }
                com.onetrust.otpublishers.headless.UI.extensions.a.a(button, c0202c3, str, str2, c0202c3.d, this.e);
            }
            TextView textView3 = a().b.q;
            C0202c c0202c4 = c0203dC.i;
            Intrinsics.checkNotNullExpressionValue(c0202c4, "getButtonProperty(...)");
            if (Boolean.parseBoolean(c0202c4.h)) {
                return;
            }
            textView3.setText(c0203dC.i.d());
            com.onetrust.otpublishers.headless.UI.viewmodel.a aVar10 = (com.onetrust.otpublishers.headless.UI.viewmodel.a) this.c.getValue();
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar11 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar10.c.getValue();
            String str5 = (aVar11 == null || (sVar2 = aVar11.u) == null) ? null : sVar2.b;
            if (str5 == null || str5.length() == 0) {
                str5 = null;
            }
            if (str5 != null) {
                str3 = str5;
            } else {
                com.onetrust.otpublishers.headless.UI.DataModels.a aVar12 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar10.c.getValue();
                str5 = (aVar12 == null || (c0203d = aVar12.t.h) == null) ? null : c0203d.a;
                if (str5 == null || str5.length() == 0) {
                    str5 = null;
                }
                if (str5 == null) {
                    com.onetrust.otpublishers.headless.UI.DataModels.a aVar13 = (com.onetrust.otpublishers.headless.UI.DataModels.a) aVar10.c.getValue();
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
            com.onetrust.otpublishers.headless.UI.extensions.m.a(textView3, sVar);
            textView3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(c0203dC.i.d(), rVar.z));
            return;
        }
        ImageView imageView2 = aVar2.o;
        Intrinsics.checkNotNullExpressionValue(imageView2, "closeBanner");
        imageView2.setVisibility(0);
        aVar2.o.setContentDescription(c0203dC.b().b());
    }

    public final void a(ImageView imageView, com.onetrust.otpublishers.headless.UI.UIProperty.m mVar) {
        String proxyDomainURLString;
        Drawable bannerLogo;
        Drawable bannerLogo2;
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a((Context) requireActivity(), true);
        int iA2 = com.onetrust.otpublishers.headless.UI.Helper.n.a((Context) requireActivity(), false) / 2;
        int i = iA / 9;
        int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.ot_margin_very_small);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA2, i);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        imageView.setLayoutParams(layoutParams);
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(imageView.getContext())) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA2, i);
            layoutParams2.gravity = 8388611;
            layoutParams2.setMargins(0, dimensionPixelSize, imageView.getResources().getDimensionPixelSize(R.dimen.ot_logo_margin), 0);
            imageView.setLayoutParams(layoutParams2);
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.g.a(imageView.getContext())) {
            OTConfiguration oTConfiguration = this.e;
            if (oTConfiguration == null || (bannerLogo2 = oTConfiguration.getBannerLogo()) == null) {
                return;
            }
            imageView.setImageDrawable(bannerLogo2);
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.g.b(imageView.getContext()) && !com.onetrust.otpublishers.headless.Internal.Network.f.a(imageView.getContext())) {
            com.onetrust.otpublishers.headless.cmp.constants.a.a(this.e, "otConfiguration");
            OTConfiguration oTConfiguration2 = this.e;
            com.onetrust.otpublishers.headless.cmp.constants.a.a(oTConfiguration2 != null ? oTConfiguration2.getBannerLogo() : null, " otConfiguration?.bannerLogo?");
            OTConfiguration oTConfiguration3 = this.e;
            if (oTConfiguration3 == null || (bannerLogo = oTConfiguration3.getBannerLogo()) == null) {
                return;
            }
            OTLogger.a("OTSDKBanner", "Loading offline set logo for Banner.");
            imageView.setImageDrawable(bannerLogo);
            return;
        }
        try {
            proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(mVar.b())));
        } catch (Exception e2) {
            OTLogger.c("OTSDKBanner", "error while populating banner logo using proxy" + e2.getMessage());
            proxyDomainURLString = "";
        }
        com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ot, 10000, imageView, proxyDomainURLString, mVar.b(), "Banner");
    }

    public final void a(com.onetrust.otpublishers.headless.UI.UIProperty.r rVar) {
        Object obj;
        int iB = rVar.a().b();
        int iB2 = rVar.k().b();
        int iB3 = rVar.l().b();
        LinearLayout linearLayout = a().b.n;
        if (((iB == 0 || iB == -1) && ((iB2 == 0 || iB2 == -1) && iB3 == 0)) || iB3 == -1) {
            return;
        }
        try {
            OTLogger.a("OTSDKBanner", "Reordering buttons as per admin configuration");
            linearLayout.removeAllViews();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TextView textView = a().b.v;
            Intrinsics.checkNotNullExpressionValue(textView, "showVendorsList");
            linkedHashMap.put(0, textView);
            Integer numValueOf = Integer.valueOf(iB + 1);
            Button button = a().b.l;
            Intrinsics.checkNotNullExpressionValue(button, "btnAcceptCookies");
            linkedHashMap.put(numValueOf, button);
            Integer numValueOf2 = Integer.valueOf(iB2 + 1);
            Button button2 = a().b.m;
            Intrinsics.checkNotNullExpressionValue(button2, "btnRejectCookies");
            linkedHashMap.put(numValueOf2, button2);
            if (Boolean.parseBoolean(rVar.l().c())) {
                obj = a().b.s;
            } else {
                obj = a().b.t;
            }
            Intrinsics.checkNotNull(obj);
            linkedHashMap.put(Integer.valueOf(iB3 + 1), obj);
            Collection collectionValues = MapsKt.toSortedMap(linkedHashMap).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                linearLayout.addView((View) it.next());
            }
        } catch (Exception e2) {
            OTLogger.c("OTSDKBanner", "Reordering buttons failed, falling back to default: " + e2);
            LinearLayout linearLayout2 = a().b.n;
            linearLayout2.removeAllViews();
            linearLayout2.addView(a().b.v);
            linearLayout2.addView(a().b.l);
            linearLayout2.addView(a().b.m);
            linearLayout2.addView(a().b.t);
            linearLayout2.addView(a().b.s);
        }
    }

    public static final void a(final C0206b c0206b, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog;
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        c0206b.k = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(c0206b.getContext(), "OT_BANNERonCreateDialog")) {
            c0206b.b(c0206b.getResources().getConfiguration().orientation);
        }
        BottomSheetDialog bottomSheetDialog2 = c0206b.k;
        if (bottomSheetDialog2 != null) {
        }
        BottomSheetDialog bottomSheetDialog3 = c0206b.k;
        if (bottomSheetDialog3 != null) {
            bottomSheetDialog3.setCancelable(false);
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(c0206b.requireContext()) && (bottomSheetDialog = c0206b.k) != null) {
            com.onetrust.otpublishers.headless.UI.DataModels.a aVar = (com.onetrust.otpublishers.headless.UI.DataModels.a) ((com.onetrust.otpublishers.headless.UI.viewmodel.a) c0206b.c.getValue()).d.getValue();
            bottomSheetDialog.setTitle(aVar != null ? aVar.t.p : null);
        }
        BottomSheetDialog bottomSheetDialog4 = c0206b.k;
        if (bottomSheetDialog4 != null) {
            bottomSheetDialog4.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return C0206b.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final boolean a(C0206b c0206b, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(c0206b, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 1) {
            OTConfiguration oTConfiguration = c0206b.e;
            if (oTConfiguration != null && !oTConfiguration.isBannerBackButtonDisabled()) {
                if (oTConfiguration.isBannerBackButtonDisMissUI()) {
                    c0206b.a(OTConsentInteractionType.BANNER_BACK, false);
                    return true;
                }
                if (oTConfiguration.isBannerBackButtonCloseBanner()) {
                    c0206b.a(OTConsentInteractionType.BANNER_CLOSE, true);
                    return true;
                }
            } else {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(18);
                bVar.d = OTConsentInteractionType.BANNER_BACK;
                com.onetrust.otpublishers.headless.UI.Helper.n nVar = c0206b.i;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = c0206b.d;
                nVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
            }
        }
        return false;
    }
}
