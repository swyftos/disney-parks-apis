package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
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
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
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
import kotlin.enums.EnumEntriesKt;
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
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/b;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "a", "b", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTBannerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTBannerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTBannerFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1214:1\n106#2,15:1215\n1#3:1230\n262#4,2:1231\n262#4,2:1233\n262#4,2:1235\n262#4,2:1237\n262#4,2:1239\n262#4,2:1241\n262#4,2:1243\n262#4,2:1245\n262#4,2:1247\n262#4,2:1249\n262#4,2:1251\n262#4,2:1253\n262#4,2:1255\n262#4,2:1257\n262#4,2:1259\n262#4,2:1261\n262#4,2:1263\n262#4,2:1265\n262#4,2:1269\n262#4,2:1271\n1855#5,2:1267\n*S KotlinDebug\n*F\n+ 1 OTBannerFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTBannerFragment\n*L\n100#1:1215,15\n553#1:1231,2\n570#1:1233,2\n582#1:1235,2\n606#1:1237,2\n623#1:1239,2\n627#1:1241,2\n657#1:1243,2\n674#1:1245,2\n707#1:1247,2\n781#1:1249,2\n808#1:1251,2\n815#1:1253,2\n830#1:1255,2\n859#1:1257,2\n875#1:1259,2\n884#1:1261,2\n957#1:1263,2\n968#1:1265,2\n1047#1:1269,2\n1061#1:1271,2\n1014#1:1267,2\n*E\n"})
public final class C0094b extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.UI.a {
    public OTPublishersHeadlessSDK a;
    public final com.onetrust.otpublishers.headless.cmp.ui.helper.b b;
    public final Lazy c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public OTConfiguration e;
    public v f;
    public ViewOnClickListenerC0104l g;
    public final com.onetrust.otpublishers.headless.cmp.ui.helper.l h;
    public BottomSheetBehavior<View> i;
    public BottomSheetDialog j;
    public EnumC0069b k;
    public static final /* synthetic */ KProperty<Object>[] m = {Reflection.property1(new PropertyReference1Impl(C0094b.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/OtBannerContentBinding;", 0))};
    public static final a l = new a();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$a */
    public static final class a {
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$b[], still in use, count: 1, list:
  (r0v1 com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$b[]) from 0x002e: INVOKE (r0v1 com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$b[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$b, reason: collision with other inner class name */
    public static final class EnumC0069b {
        NONE,
        SHOW_PC,
        SHOW_VENDOR_LIST,
        SHOW_ERROR_DIALOG;

        static {
            EnumEntriesKt.enumEntries(enumC0069bArr);
        }

        public EnumC0069b() {
            super(str, i);
        }

        public static EnumC0069b valueOf(String str) {
            return (EnumC0069b) Enum.valueOf(EnumC0069b.class, str);
        }

        public static EnumC0069b[] values() {
            return (EnumC0069b[]) e.clone();
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<View, com.onetrust.otpublishers.headless.databinding.d> {
        public static final c a = new c();

        public c() {
            super(1, com.onetrust.otpublishers.headless.databinding.d.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/OtBannerContentBinding;", 0);
        }

        public final Object invoke(Object obj) {
            CoordinatorLayout coordinatorLayout = (View) obj;
            Intrinsics.checkNotNullParameter(coordinatorLayout, "p0");
            int i = R$id.ot_banner_main;
            View viewFindChildViewById = ViewBindings.findChildViewById(coordinatorLayout, i);
            if (viewFindChildViewById != null) {
                int i2 = R$id.alert_notice_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                if (textView != null) {
                    i2 = R$id.banner_additional_desc_after_desc;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                    if (textView2 != null) {
                        i2 = R$id.banner_additional_desc_after_dpd;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                        if (textView3 != null) {
                            i2 = R$id.banner_additional_desc_after_title;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                            if (textView4 != null) {
                                i2 = R$id.banner_IAB_desc;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                if (textView5 != null) {
                                    i2 = R$id.banner_IAB_title;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                    if (textView6 != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) viewFindChildViewById;
                                        i2 = R$id.banner_logo;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                        if (imageView != null) {
                                            i2 = R$id.banner_title;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                            if (textView7 != null) {
                                                i2 = R$id.banner_top_layout;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                if (linearLayout != null) {
                                                    i2 = R$id.btn_accept_cookies;
                                                    Button button = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                    if (button != null) {
                                                        i2 = R$id.btn_reject_cookies;
                                                        Button button2 = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                        if (button2 != null) {
                                                            i2 = R$id.button_layout;
                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                            if (linearLayout2 != null) {
                                                                i2 = R$id.close_banner;
                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                if (imageView2 != null) {
                                                                    i2 = R$id.close_banner_button;
                                                                    Button button3 = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                    if (button3 != null) {
                                                                        i2 = R$id.close_banner_text;
                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                        if (textView8 != null) {
                                                                            i2 = R$id.cookie_policy_banner;
                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                            if (textView9 != null) {
                                                                                i2 = R$id.cookies_setting;
                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                if (textView10 != null) {
                                                                                    i2 = R$id.cookies_setting_button;
                                                                                    Button button4 = (Button) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                    if (button4 != null) {
                                                                                        i2 = R$id.cookies_text_layout;
                                                                                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                        if (scrollView != null) {
                                                                                            i2 = R$id.floating_button_layout;
                                                                                            if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2)) != null) {
                                                                                                i2 = R$id.show_vendors_list;
                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                if (textView11 != null) {
                                                                                                    i2 = R$id.small_banner_close;
                                                                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                    if (imageView3 != null) {
                                                                                                        i2 = R$id.small_banner_title;
                                                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                        if (textView12 != null) {
                                                                                                            i2 = R$id.small_banner_top_layout;
                                                                                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(viewFindChildViewById, i2);
                                                                                                            if (relativeLayout2 != null) {
                                                                                                                com.onetrust.otpublishers.headless.databinding.a aVar = new com.onetrust.otpublishers.headless.databinding.a(relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout, imageView, textView7, linearLayout, button, button2, linearLayout2, imageView2, button3, textView8, textView9, textView10, button4, scrollView, textView11, imageView3, textView12, relativeLayout2);
                                                                                                                i = R$id.progress_banner;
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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$d */
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ C0096d a;

        public d(C0096d c0096d) {
            Intrinsics.checkNotNullParameter(c0096d, "function");
            this.a = c0096d;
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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$e */
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<Fragment> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            return C0094b.this;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$f */
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.a = eVar;
        }

        public final Object invoke() {
            return C0094b.this;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$g */
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class g extends Lambda implements Function0<ViewModelStore> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        public final Object invoke() {
            return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.a).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$h */
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class h extends Lambda implements Function0<CreationExtras> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        public final Object invoke() {
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
            return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$i */
    public static final class i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public i() {
            super(0);
        }

        public final Object invoke() {
            Application application = C0094b.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a.C0070a(application, C0094b.this.a);
        }
    }

    public C0094b() {
        c cVar = c.a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "viewBindingFactory");
        this.b = new com.onetrust.otpublishers.headless.cmp.ui.helper.b(this, cVar);
        i iVar = new i();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e()));
        this.c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a.class), new g(lazy), new h(lazy), iVar);
        this.h = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        this.k = EnumC0069b.NONE;
    }

    public static final void d(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        c0094b.a(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, true);
    }

    public static final void e(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.BANNER_ALLOW_ALL, AnalyticsAttribute.TYPE_ATTRIBUTE);
        aVar.a.saveConsent(OTConsentInteractionType.BANNER_ALLOW_ALL);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = c0094b.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(3);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = c0094b.d;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.BANNER_ALLOW_ALL;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = c0094b.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = c0094b.d;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, aVar3);
        c0094b.dismiss();
    }

    public static final void f(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        c0094b.b();
    }

    public static final void g(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        c0094b.b();
    }

    public static final void h(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        if (!com.onetrust.otpublishers.headless.cmp.h.i(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).getApplication()) || !com.onetrust.otpublishers.headless.cmp.h.a) {
            c0094b.c();
            return;
        }
        c0094b.a().c.setVisibility(0);
        OTLogger.a("OTCMP", 3, "onShowVendorsClicked: Vendor list Data fetch triggered");
        Context context = c0094b.getContext();
        if (context != null) {
            C0095c c0095c = new C0095c(c0094b, "vendor list render", context, EnumC0069b.SHOW_VENDOR_LIST, new C0097e(c0094b));
            com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(context);
            String str = com.onetrust.otpublishers.headless.cmp.h.b;
            LifecycleOwner viewLifecycleOwner = c0094b.getViewLifecycleOwner();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).a;
            Intrinsics.checkNotNullParameter(c0095c, "callback");
            Intrinsics.checkNotNullParameter(str, "environment");
            aVar.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar, str, oTPublishersHeadlessSDK, c0095c));
        }
    }

    public static final void i(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.BANNER_REJECT_ALL, AnalyticsAttribute.TYPE_ATTRIBUTE);
        aVar.a.saveConsent(OTConsentInteractionType.BANNER_REJECT_ALL);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = c0094b.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(4);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = c0094b.d;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.BANNER_REJECT_ALL;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = c0094b.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = c0094b.d;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, aVar3);
        c0094b.dismiss();
    }

    public final void b(final com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar) {
        com.onetrust.otpublishers.headless.databinding.a aVar = a().b;
        aVar.l.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.e(this.f$0, view);
            }
        });
        aVar.t.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.f(this.f$0, view);
            }
        });
        aVar.s.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.g(this.f$0, view);
            }
        });
        aVar.v.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.h(this.f$0, view);
            }
        });
        aVar.m.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.i(this.f$0, view);
            }
        });
        aVar.r.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.a(this.f$0, rVar, view);
            }
        });
        aVar.w.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.a(this.f$0, view);
            }
        });
        aVar.o.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.b(this.f$0, view);
            }
        });
        aVar.q.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.c(this.f$0, view);
            }
        });
        aVar.p.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0094b.d(this.f$0, view);
            }
        });
    }

    public final void c() {
        if (com.onetrust.otpublishers.headless.Internal.a.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).a.getVendorListData(OTVendorListMode.IAB)) && com.onetrust.otpublishers.headless.Internal.a.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).a.getVendorListData(OTVendorListMode.GENERAL))) {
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
        fragment3.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("IS_FILTERED_VENDOR_LIST", Boolean.FALSE)}));
        a().c.setVisibility(8);
        Fragment fragment4 = this.f;
        if (fragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorsListFragment");
        } else {
            fragment2 = fragment4;
        }
        fragment2.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment2), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        OTLogger.a("OTSDKBanner", 3, "onConfigurationChanged:");
        if (this.j == null && getActivity() != null) {
            OTLogger.a("OTSDKBanner", 3, "onConfigurationChanged: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                str = string;
            }
            this.j = str.equals(OTThemeConstants.OT_SDK_UI_THEME) ? new BottomSheetDialog(requireActivity(), R$style.OTSDKTheme) : new BottomSheetDialog(requireActivity());
        }
        b(configuration.orientation);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(this, getContext(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C0094b.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.h;
        Context contextRequireContext = requireContext();
        int i2 = R$layout.ot_banner_content;
        lVar.getClass();
        View viewA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, layoutInflater, viewGroup, i2);
        Intrinsics.checkNotNullExpressionValue(viewA, "getOTView(...)");
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.d = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        int iOrdinal = this.k.ordinal();
        if (iOrdinal == 1) {
            OTLogger.a("OTCMP", 3, "OTBannerFragment: Processing deferred PC render");
            this.k = EnumC0069b.NONE;
            a().c.setVisibility(8);
            d();
            return;
        }
        if (iOrdinal == 2) {
            OTLogger.a("OTCMP", 3, "OTBannerFragment: Processing deferred vendor list render");
            this.k = EnumC0069b.NONE;
            a().c.setVisibility(8);
            c();
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        OTLogger.a("OTCMP", 3, "OTBannerFragment: Processing deferred error dialog");
        this.k = EnumC0069b.NONE;
        a().c.setVisibility(8);
        Context context = getContext();
        if (context != null) {
            com.onetrust.otpublishers.headless.cmp.h.a(context, (ViewOnClickListenerC0104l) null);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVarA;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue();
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(getContext(), "OT_BANNERinitializeViewModel")) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("OTSDKBanner", getContext(), getView());
            int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.e);
            JSONObject legacyBannerData = aVar.a.getLegacyBannerData();
            if (legacyBannerData == null) {
                dismiss();
            } else {
                String string = aVar.b.getString("OTT_BANNER_POSITION", "");
                if (string == null) {
                    string = "";
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.q qVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.q();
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
                if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                    qVar.e = string;
                }
                Intrinsics.checkNotNullExpressionValue(qVar, "getOTBannerData(...)");
                Application application = aVar.getApplication();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D d2 = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D(application);
                com.onetrust.otpublishers.headless.cmp.d dVar = new com.onetrust.otpublishers.headless.cmp.d(iA, application);
                JSONObject jSONObjectA = d2.a();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar2 = null;
                JSONObject jSONObject = (jSONObjectA == null || !jSONObjectA.has(OTUXParamsKeys.OT_BANNER_THEME)) ? null : jSONObjectA.getJSONObject(OTUXParamsKeys.OT_BANNER_THEME);
                if (jSONObject != null) {
                    rVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r();
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)) {
                        rVar.a = jSONObject.getString(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                        if (jSONObject2.has(OTUXParamsKeys.OT_UX_TITLE)) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                            rVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject3);
                            rVar.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject3);
                        }
                        if (jSONObject2.has("description")) {
                            JSONObject jSONObject4 = jSONObject2.getJSONObject("description");
                            rVar.e = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject4);
                            rVar.f = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject4);
                            rVar.g = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.e(jSONObject4);
                        }
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                        JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                            String string2 = jSONObject5.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                            C0151d c0151d = new C0151d();
                            c0151d.e = string2;
                            rVar.h = c0151d;
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                            JSONObject jSONObject6 = jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                            C0151d c0151d2 = rVar.h;
                            C0150c c0150cA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.a(jSONObject6);
                            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150cA.b)) {
                                c0150cA.h = "true";
                                c0151d2.i = c0150cA;
                                rVar.h = c0151d2;
                            }
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                            rVar.i = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                            rVar.j = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                        }
                        if (jSONObject5.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                            rVar.k = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.a(jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES));
                        }
                    }
                    if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                        JSONObject jSONObject7 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                        if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                            rVar.l = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                        }
                        if (jSONObject7.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                            rVar.m = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D.c(jSONObject7.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                        }
                    }
                } else {
                    rVar = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVarA2 = dVar.a(true);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVarB = d2.b();
                if (rVar != null) {
                    if (rVarA2 != null) {
                        String str3 = rVar.a;
                        String str4 = rVarA2.a;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                            str3 = str4;
                        }
                        if (str3 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                            rVar.a = str3;
                        }
                        rVar.c = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(rVar.c, rVarA2.c);
                        rVar.e = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(rVar.e, rVarA2.e);
                        rVar.g = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(rVar.g, rVarA2.g);
                        rVar.d = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(rVar.d, rVarA2.d);
                        rVar.f = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.c(rVar.f, rVarA2.f);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(rVar.l, rVarA2.l, sVarB);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar = rVarA2.l;
                        String str5 = lVar.a.e;
                        String str6 = lVar.c;
                        String str7 = lVar.b;
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(str5)) {
                            lVarA.a.e = str5;
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                            lVarA.c = str6;
                            lVarA.a.d = str6;
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(str7)) {
                            lVarA.b = str7;
                        }
                        lVarA.d = rVarA2.l.a();
                        rVar.l = lVarA;
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarA2 = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(rVar.m, rVarA2.m, sVarB);
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(rVarA2.m.a.e)) {
                            lVarA2.a.e = rVarA2.m.a.e;
                        }
                        rVar.m = lVarA2;
                        rVar.i = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.b(rVar.i, rVarA2.i);
                        rVar.j = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.b(rVar.j, rVarA2.j);
                        C0150c c0150cB = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.b(rVar.k, rVarA2.k);
                        String str8 = rVar.k.d;
                        String str9 = rVarA2.k.d;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                            str8 = str9;
                        }
                        if (str8 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                            c0150cB.d = str8;
                        }
                        rVar.k = c0150cB;
                        rVar.h = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(rVar.h, rVarA2.h);
                        rVar.n = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(rVar.n, rVarA2.n);
                        String str10 = rVar.b;
                        String str11 = rVarA2.b;
                        if (com.onetrust.otpublishers.headless.Internal.d.a(str10)) {
                            str10 = str11;
                        }
                        if (str10 != null && !com.onetrust.otpublishers.headless.Internal.d.a(str10)) {
                            rVar.b = str10;
                        }
                        rVar.p = rVarA2.p;
                        rVar.w = rVarA2.w;
                        rVar.v = rVarA2.v;
                        rVar.x = rVarA2.x;
                        rVar.y = rVarA2.y;
                    }
                    rVar2 = rVar;
                } else if (sVarB == null || com.onetrust.otpublishers.headless.Internal.d.a(sVarB.b)) {
                    rVar2 = rVarA2;
                } else {
                    String str12 = sVarB.b;
                    if (rVarA2 != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar2 = rVarA2.l;
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2 = lVar2.a;
                        c2.c = str12;
                        lVar2.a = c2;
                        rVarA2.l = lVar2;
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar3 = rVarA2.m;
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3 = lVar3.a;
                        c3.c = str12;
                        lVar3.a = c3;
                        rVarA2.m = lVar3;
                        rVar2 = rVarA2;
                    }
                }
                if (rVar2 != null) {
                    rVarA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(qVar, rVar2);
                } else {
                    rVarA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(qVar, new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r());
                    rVarA.o = false;
                }
                Intrinsics.checkNotNullExpressionValue(rVarA, "getOTBannerProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVarB2 = d2.b();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4 = rVarA.c;
                c4.getClass();
                if (!String.valueOf(true).equalsIgnoreCase(c4.d) || (str2 = rVarA.c.e) == null || str2.length() == 0) {
                    rVarA.c.f = 8;
                } else {
                    rVarA.c.f = 0;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5 = rVarA.m.a;
                Intrinsics.checkNotNullExpressionValue(c5, "getLinkTextProperty(...)");
                String str13 = rVarA.l.a.e;
                if (str13 == null || str13.length() == 0) {
                    rVarA.l.a.e = legacyBannerData.optString("BannerLinkText");
                }
                String str14 = rVarA.l.b;
                if (str14 == null || str14.length() == 0) {
                    rVarA.l.b = legacyBannerData.optString("BannerLink");
                }
                rVarA.m.a = c5;
                rVarA.h.b = legacyBannerData.optString("BannerCloseButtonText");
                rVarA.n.c = legacyBannerData.optString("BannerLogoAriaLabel");
                MutableLiveData<com.onetrust.otpublishers.headless.cmp.ui.datamodels.a> mutableLiveData = aVar.c;
                Intrinsics.checkNotNullParameter(legacyBannerData, "<this>");
                Intrinsics.checkNotNullParameter(rVarA, "otBannerUIProperty");
                mutableLiveData.setValue(new com.onetrust.otpublishers.headless.cmp.ui.datamodels.a(com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(legacyBannerData, "AlertMoreInfoText", ""), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("AlertAllowCookiesText", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a("BannerShowRejectAllButton", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(legacyBannerData, "BannerRejectAllButtonText", ""), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a("BannerSettingsButtonDisplayLink", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("BannerMPButtonColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("BannerMPButtonTextColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("TextColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("ButtonColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("ButtonTextColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("BackgroundColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("BannerLinksTextColor", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a("ShowBannerAcceptButton", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a("ShowBannerCookieSettings", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(legacyBannerData, "BannerAdditionalDescPlacement", ""), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a("IsIabEnabled", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("IabType", legacyBannerData), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(legacyBannerData, "BannerDPDTitle", ""), com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(legacyBannerData, "BannerDPDDescription", ""), rVarA, sVarB2));
            }
            aVar.d.observe(getViewLifecycleOwner(), new d(new C0096d(this)));
        }
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
        OTConfiguration oTConfiguration = this.e;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        ViewOnClickListenerC0104l viewOnClickListenerC0104l = new ViewOnClickListenerC0104l();
        Bundle bundle2 = new Bundle();
        bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnClickListenerC0104l.setArguments(bundle2);
        viewOnClickListenerC0104l.C = aVar2;
        viewOnClickListenerC0104l.D = oTConfiguration;
        viewOnClickListenerC0104l.B = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).a;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        viewOnClickListenerC0104l.y = oTPublishersHeadlessSDK;
        this.g = viewOnClickListenerC0104l;
        v.a aVar3 = v.n;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar4 = this.d;
        OTConfiguration oTConfiguration2 = this.e;
        aVar3.getClass();
        v vVarA = v.a.a(aVar4, oTConfiguration2);
        vVarA.f = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).a;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        vVarA.g = oTPublishersHeadlessSDK2;
        this.f = vVarA;
        Context context = getContext();
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.a.f(context) || (str = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).d)).t.x) == null || str.length() == 0) {
            return;
        }
        String str15 = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).d)).t.x;
        Intrinsics.checkNotNullExpressionValue(str15, "getBannerLandingDescription(...)");
        com.onetrust.otpublishers.headless.accessibility.a.b(context, str15);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    /* JADX WARN: Code duplicated, block: B:12:0x0055  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    public static final void a(C0094b c0094b, Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        c0094b.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        sharedPreferences.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
    }

    public final void d() {
        Fragment fragment = this.g;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpPreferenceCenterFragment");
            fragment = null;
        }
        if (fragment.isAdded() || getActivity() == null) {
            return;
        }
        a().c.setVisibility(8);
        Fragment fragment3 = this.g;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpPreferenceCenterFragment");
        } else {
            fragment2 = fragment3;
        }
        fragment2.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment2), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    public static final void b(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        c0094b.a(OTConsentInteractionType.BANNER_CLOSE, true);
    }

    public final void b() {
        C0094b c0094b;
        a().c.setVisibility(0);
        if (com.onetrust.otpublishers.headless.cmp.h.i(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).getApplication())) {
            OTLogger.a("OTCMP", 3, "renderCMPPCFragment: PC Data fetch triggered");
            Context context = getContext();
            if (context != null) {
                c0094b = this;
                C0095c c0095c = new C0095c(c0094b, "PC render", context, EnumC0069b.SHOW_PC, new C0098f(this));
                com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(context);
                String str = com.onetrust.otpublishers.headless.cmp.h.b;
                LifecycleOwner viewLifecycleOwner = c0094b.getViewLifecycleOwner();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).a;
                Intrinsics.checkNotNullParameter(c0095c, "callback");
                Intrinsics.checkNotNullParameter(str, "environment");
                aVar.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar, str, oTPublishersHeadlessSDK, c0095c));
            } else {
                c0094b = this;
            }
        } else {
            c0094b = this;
            c0094b.d();
        }
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = c0094b.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = c0094b.d;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar2);
    }

    public static final void c(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        c0094b.a(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, true);
    }

    public final com.onetrust.otpublishers.headless.databinding.d a() {
        return (com.onetrust.otpublishers.headless.databinding.d) this.b.getValue(this, m[0]);
    }

    public final void a(String str, boolean z) {
        if (z) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue();
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
            aVar.a.saveConsent(str);
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(2);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar2);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = str;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = this.h;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.d;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, aVar3);
        dismiss();
    }

    public static final boolean b(C0094b c0094b) {
        FragmentActivity activity;
        return (!c0094b.isAdded() || (activity = c0094b.getActivity()) == null || activity.isFinishing()) ? false : true;
    }

    public static final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        com.onetrust.otpublishers.headless.cmp.h.a(context, (ViewOnClickListenerC0104l) null);
    }

    public static final void b(C0094b c0094b, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Float floatOrNull;
        C0150c c0150c;
        C0150c c0150c2;
        C0150c c0150c3;
        C0150c c0150c4;
        C0150c c0150c5;
        C0150c c0150c6;
        String str7;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = c0094b.a().b;
        c0094b.a(rVar);
        Button button = aVar2.l;
        C0150c c0150c7 = rVar.i;
        Intrinsics.checkNotNullExpressionValue(c0150c7, "getAcceptAllButtonProperty(...)");
        button.setText(aVar.b);
        Intrinsics.checkNotNull(button);
        int i2 = 8;
        button.setVisibility((!aVar.m || (str7 = aVar.b) == null || str7.length() == 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar3 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar3.c.getValue();
        String str8 = (aVar4 == null || (c0150c6 = aVar4.t.i) == null) ? null : c0150c6.b;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 != null) {
            str = str8;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar3.c.getValue();
            if (aVar5 != null) {
                str8 = aVar5.i;
                str = str8;
            } else {
                str = null;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar6 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar6.c.getValue();
        String str9 = (aVar7 == null || (c0150c5 = aVar7.t.i) == null) ? null : c0150c5.c;
        if (str9 == null || str9.length() == 0) {
            str9 = null;
        }
        if (str9 != null) {
            str2 = str9;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar8 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar6.c.getValue();
            if (aVar8 != null) {
                str9 = aVar8.j;
                str2 = str9;
            } else {
                str2 = null;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.a.a(button, c0150c7, str, str2, c0150c7.d, c0094b.e);
        Button button2 = aVar2.m;
        C0150c c0150c8 = rVar.j;
        Intrinsics.checkNotNullExpressionValue(c0150c8, "getRejectAllButtonProperty(...)");
        Intrinsics.checkNotNull(button2);
        button2.setVisibility(aVar.c ? 0 : 8);
        button2.setText(aVar.d);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar9 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar10 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar9.c.getValue();
        String str10 = (aVar10 == null || (c0150c4 = aVar10.t.j) == null) ? null : c0150c4.b;
        if (str10 == null || str10.length() == 0) {
            str10 = null;
        }
        if (str10 != null) {
            str3 = str10;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar11 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar9.c.getValue();
            if (aVar11 != null) {
                str10 = aVar11.i;
                str3 = str10;
            } else {
                str3 = null;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar12 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar13 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar12.c.getValue();
        String str11 = (aVar13 == null || (c0150c3 = aVar13.t.j) == null) ? null : c0150c3.c;
        if (str11 == null || str11.length() == 0) {
            str11 = null;
        }
        if (str11 != null) {
            str4 = str11;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar14 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar12.c.getValue();
            if (aVar14 != null) {
                str11 = aVar14.j;
                str4 = str11;
            } else {
                str4 = null;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.a.a(button2, c0150c8, str3, str4, c0150c8.d, c0094b.e);
        com.onetrust.otpublishers.headless.databinding.a aVar15 = c0094b.a().b;
        C0150c c0150c9 = rVar.k;
        Intrinsics.checkNotNullExpressionValue(c0150c9, "getShowPreferencesButtonProperty(...)");
        Button button3 = aVar15.t;
        button3.setText(aVar.a);
        Intrinsics.checkNotNull(button3);
        button3.setVisibility((!aVar.n || aVar.e) ? 8 : 0);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar16 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar17 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar16.c.getValue();
        String str12 = (aVar17 == null || (c0150c2 = aVar17.t.k) == null) ? null : c0150c2.b;
        if (str12 == null || str12.length() == 0) {
            str12 = null;
        }
        if (str12 != null) {
            str5 = str12;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar18 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar16.c.getValue();
            if (aVar18 != null) {
                str12 = aVar18.f;
                str5 = str12;
            } else {
                str5 = null;
            }
        }
        String strB = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).b();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar19 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar20 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar19.c.getValue();
        String str13 = (aVar20 == null || (c0150c = aVar20.t.k) == null) ? null : c0150c.d;
        if (str13 == null || str13.length() == 0) {
            str13 = null;
        }
        if (str13 != null) {
            str6 = str13;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar21 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar19.c.getValue();
            if (aVar21 != null) {
                str13 = aVar21.g;
                str6 = str13;
            } else {
                str6 = null;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.a.a(button3, c0150c9, str5, strB, str6, c0094b.e);
        String str14 = rVar.w;
        Intrinsics.checkNotNullParameter(button3, "<this>");
        ViewCompat.setAccessibilityDelegate(button3, new com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(str14));
        TextView textView = aVar15.s;
        textView.setText(aVar.a);
        Intrinsics.checkNotNull(textView);
        if (aVar.n && aVar.e) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        String strB2 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).b();
        OTConfiguration oTConfiguration = c0094b.e;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(c0150c9, "buttonProperty");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c0150c9.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, iVar, oTConfiguration);
        String str15 = iVar.b;
        if (str15 != null) {
            String str16 = str15.length() > 0 ? str15 : null;
            if (str16 != null && (floatOrNull = StringsKt.toFloatOrNull(str16)) != null) {
                textView.setTextSize(floatOrNull.floatValue());
            }
        }
        if (strB2 != null && strB2.length() != 0) {
            textView.setTextColor(Color.parseColor(strB2));
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, sVar);
        textView.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(aVar.a, rVar.y));
        String str17 = rVar.w;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ViewCompat.setAccessibilityDelegate(textView, new com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(str17));
    }

    public static final void a(C0094b c0094b, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        c0094b.a(OTConsentInteractionType.BANNER_CLOSE, true);
    }

    public final void a(final Context context) {
        FragmentActivity activity;
        if (isAdded() && (activity = getActivity()) != null && !activity.isFinishing()) {
            if (!isResumed()) {
                OTLogger.a("OTCMP", 3, "OTBannerFragment: Fragment not resumed, deferring error dialog");
                this.k = EnumC0069b.SHOW_ERROR_DIALOG;
                return;
            }
            a().c.setVisibility(8);
            View view = getView();
            if (view != null) {
                view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0094b.b(context);
                    }
                });
                return;
            }
            return;
        }
        OTLogger.a("OTCMP", 3, "OTBannerFragment: Fragment not in valid state, skipping error handling");
    }

    public static final void a(C0094b c0094b, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar, View view) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        Intrinsics.checkNotNullParameter(rVar, "$otBannerUIProperty");
        com.onetrust.otpublishers.headless.Internal.d.a(c0094b.requireContext(), rVar.l.b);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i2) {
        if (i2 == 1) {
            dismiss();
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                return;
            }
            v.a aVar = v.n;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
            OTConfiguration oTConfiguration = this.e;
            aVar.getClass();
            v vVarA = v.a.a(aVar2, oTConfiguration);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).a;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            vVarA.g = oTPublishersHeadlessSDK;
            vVarA.f = this;
            this.f = vVarA;
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.d;
        OTConfiguration oTConfiguration2 = this.e;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        ViewOnClickListenerC0104l viewOnClickListenerC0104l = new ViewOnClickListenerC0104l();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnClickListenerC0104l.setArguments(bundle);
        viewOnClickListenerC0104l.C = aVar3;
        viewOnClickListenerC0104l.D = oTConfiguration2;
        viewOnClickListenerC0104l.B = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).a;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        viewOnClickListenerC0104l.y = oTPublishersHeadlessSDK2;
        this.g = viewOnClickListenerC0104l;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(int i2) {
        AppCompatDialog appCompatDialog = this.j;
        FrameLayout frameLayout = appCompatDialog != null ? (FrameLayout) appCompatDialog.findViewById(R$id.design_bottom_sheet) : null;
        if (frameLayout != null) {
            this.i = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(getContext(), true);
            layoutParams.height = iA;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue()).c.getValue();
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
            if (2 != i2) {
                layoutParams.height = (int) (((double) iA) * d2);
            }
            frameLayout.setLayoutParams(layoutParams);
            BottomSheetBehavior<View> bottomSheetBehavior = this.i;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(iA);
            }
        }
    }

    public static final void a(C0094b c0094b, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        C0151d c0151d;
        RelativeLayout relativeLayout = c0094b.a().b.y;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "smallBannerTopLayout");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).c.getValue();
        String str = null;
        relativeLayout.setVisibility(Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar != null ? aVar.t.b : null) ? 0 : 8);
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar.b)) {
            ImageView imageView = c0094b.a().b.w;
            C0151d c0151d2 = rVar.h;
            Intrinsics.checkNotNullExpressionValue(c0151d2, "getCloseButtonProperty(...)");
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar2 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar2.c.getValue();
            String str2 = (aVar3 == null || (c0151d = aVar3.t.h) == null) ? null : c0151d.e;
            if (str2 == null || str2.length() == 0) {
                str2 = null;
            }
            if (str2 == null) {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar2.c.getValue();
                str2 = (aVar4 == null || (c3 = aVar4.t.e) == null) ? null : c3.c;
            }
            imageView.setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str2));
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(Boolean.parseBoolean(c0151d2.d) ? 0 : 8);
            imageView.setContentDescription(c0151d2.b);
            TextView textView = c0094b.a().b.x;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4 = rVar.c;
            Intrinsics.checkNotNullExpressionValue(c4, "getSummaryTitleTextProperty(...)");
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(com.onetrust.otpublishers.headless.cmp.ui.extensions.g.a(c4.f) ? 0 : 8);
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar5 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar5.c.getValue();
            String str3 = (aVar6 == null || (c2 = aVar6.t.c) == null) ? null : c2.c;
            if (str3 == null || str3.length() == 0) {
                str3 = null;
            }
            if (str3 == null) {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar5.c.getValue();
                if (aVar7 != null) {
                    str = aVar7.h;
                }
            } else {
                str = str3;
            }
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, c4, str, true, c0094b.e);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, c4.e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03a5 A[PHI: r14
  0x03a5: PHI (r14v5 java.lang.String) = (r14v4 java.lang.String), (r14v7 java.lang.String) binds: [B:175:0x0365, B:171:0x031b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x045b  */
    public static final void a(C0094b c0094b, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar) {
        String str;
        String str2;
        TextView textView;
        String str3;
        String strReplace$default;
        String str4;
        String strReplace$default2;
        String str5;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        String str6;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5;
        String str7;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c6;
        C0151d c0151d;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = c0094b.a().b;
        LinearLayout linearLayout = aVar2.k;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "bannerTopLayout");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).c.getValue();
        linearLayout.setVisibility(!Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar3 != null ? aVar3.t.b : null) ? 0 : 8);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar4 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar4.c.getValue();
        String str8 = aVar5 != null ? aVar5.t.a : null;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        if (str8 == null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar4.c.getValue();
            str8 = aVar6 != null ? aVar6.k : null;
        }
        if (str8 != null && str8.length() != 0) {
            aVar2.h.setBackgroundColor(Color.parseColor(str8));
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar7 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar8 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar7.c.getValue();
        String str9 = (aVar8 == null || (c0151d = aVar8.t.h) == null) ? null : c0151d.e;
        if (str9 == null || str9.length() == 0) {
            str9 = null;
        }
        if (str9 == null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar9 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar7.c.getValue();
            str9 = (aVar9 == null || (c6 = aVar9.t.e) == null) ? null : c6.c;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
            aVar2.o.getDrawable().setTint(Color.parseColor(str9));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c7 = rVar.e;
        Intrinsics.checkNotNullExpressionValue(c7, "getSummaryTitleDescriptionTextProperty(...)");
        Intrinsics.checkNotNullParameter(c7, "<this>");
        c7.getClass();
        if (String.valueOf(true).equalsIgnoreCase(c7.d) && (str7 = c7.e) != null && str7.length() != 0) {
            TextView textView2 = aVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView2, "alertNoticeText");
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView2, c7.e);
        } else {
            TextView textView3 = aVar2.b;
            Intrinsics.checkNotNullExpressionValue(textView3, "alertNoticeText");
            textView3.setVisibility(8);
        }
        TextView textView4 = aVar2.r;
        Intrinsics.checkNotNull(textView4);
        textView4.setVisibility(Boolean.parseBoolean(aVar.t.l.c) ? 0 : 8);
        textView4.setText(rVar.l.a.e);
        com.onetrust.otpublishers.headless.databinding.a aVar10 = c0094b.a().b;
        TextView textView5 = aVar10.j;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c8 = rVar.c;
        Intrinsics.checkNotNullExpressionValue(c8, "getSummaryTitleTextProperty(...)");
        Intrinsics.checkNotNull(textView5);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar11 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar12 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar11.c.getValue();
        String str10 = (aVar12 == null || (c5 = aVar12.t.c) == null) ? null : c5.c;
        if (str10 == null || str10.length() == 0) {
            str10 = null;
        }
        if (str10 == null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar13 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar11.c.getValue();
            str10 = aVar13 != null ? aVar13.h : null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView5, c8, str10, true, c0094b.e);
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar.b)) {
            textView5.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c9 = rVar.c;
            Intrinsics.checkNotNullExpressionValue(c9, "getSummaryTitleTextProperty(...)");
            String str11 = c9.e;
            int i2 = c9.f;
            Intrinsics.checkNotNullParameter(textView5, "<this>");
            textView5.setVisibility(i2);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView5, str11);
        }
        TextView textView6 = aVar10.g;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c10 = rVar.d;
        Intrinsics.checkNotNullExpressionValue(c10, "getIabTitleTextProperty(...)");
        Intrinsics.checkNotNull(textView6);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar14 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar15 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar14.c.getValue();
        String str12 = (aVar15 == null || (c4 = aVar15.t.d) == null) ? null : c4.c;
        if (str12 == null || str12.length() == 0) {
            str12 = null;
        }
        if (str12 == null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar16 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar14.c.getValue();
            str12 = aVar16 != null ? aVar16.h : null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView6, c10, str12, true, c0094b.e);
        textView6.setVisibility((!aVar.p || (str6 = aVar.q) == null || str6.length() == 0 || aVar.r.length() <= 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView6, aVar.r);
        com.onetrust.otpublishers.headless.databinding.a aVar17 = c0094b.a().b;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c11 = rVar.e;
        Intrinsics.checkNotNullExpressionValue(c11, "getSummaryTitleDescriptionTextProperty(...)");
        TextView textView7 = aVar17.b;
        Intrinsics.checkNotNullExpressionValue(textView7, "alertNoticeText");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar18 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar19 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar18.c.getValue();
        String str13 = (aVar19 == null || (c3 = aVar19.t.e) == null) ? null : c3.c;
        if (str13 == null || str13.length() == 0) {
            str13 = null;
        }
        if (str13 == null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar20 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar18.c.getValue();
            str13 = aVar20 != null ? aVar20.h : null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView7, c11, str13, false, c0094b.e);
        TextView textView8 = aVar17.f;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c12 = rVar.f;
        Intrinsics.checkNotNullExpressionValue(c12, "getIabTitleDescriptionTextProperty(...)");
        Intrinsics.checkNotNull(textView8);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar21 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar22 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar21.c.getValue();
        String str14 = (aVar22 == null || (c2 = aVar22.t.f) == null) ? null : c2.c;
        if (str14 == null || str14.length() == 0) {
            str14 = null;
        }
        if (str14 == null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar23 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar21.c.getValue();
            str14 = aVar23 != null ? aVar23.h : null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView8, c12, str14, false, c0094b.e);
        textView8.setVisibility((!aVar.p || (str5 = aVar.q) == null || str5.length() == 0) ? 8 : 0);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar24 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar25 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar24.c.getValue();
        String str15 = "";
        if (aVar25 == null || (str3 = aVar25.s) == null) {
            str = null;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar26 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar24.c.getValue();
            String str16 = aVar26 != null ? aVar26.s : null;
            Pattern patternCompile = Pattern.compile(".*\\<[^>]+>.*", 32);
            if (str16 == null) {
                str16 = "";
            }
            if (patternCompile.matcher(str16).matches()) {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar27 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar24.c.getValue();
                if (aVar27 != null && (str4 = aVar27.s) != null && (strReplace$default2 = StringsKt.replace$default(str4, "\\/", "/", false, 4, (Object) null)) != null) {
                    str15 = strReplace$default2;
                }
                str = null;
                if (StringsKt.startsWith$default(str15, "[", false, 2, (Object) null) || StringsKt.endsWith$default(str15, "]", false, 2, (Object) null)) {
                    if (((com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar24.c.getValue()) != null) {
                        Intrinsics.checkNotNullParameter(str15, "dpdDesc");
                        strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str15, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
                        str15 = strReplace$default;
                    } else {
                        str15 = str;
                    }
                }
            } else {
                str = null;
                if (((com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar24.c.getValue()) != null) {
                    Intrinsics.checkNotNullParameter(str3, "dpdDesc");
                    strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str3, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
                    str15 = strReplace$default;
                } else {
                    str15 = str;
                }
            }
        }
        textView8.setText(str15);
        c0094b.a(aVar, rVar, sVar);
        com.onetrust.otpublishers.headless.databinding.a aVar28 = c0094b.a().b;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c13 = rVar.g;
        Intrinsics.checkNotNullExpressionValue(c13, "getSummaryAdditionalDescriptionTextProperty(...)");
        TextView textView9 = aVar28.e;
        Intrinsics.checkNotNullExpressionValue(textView9, "bannerAdditionalDescAfterTitle");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView9, c13, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).a(), false, c0094b.e);
        TextView textView10 = aVar28.c;
        Intrinsics.checkNotNullExpressionValue(textView10, "bannerAdditionalDescAfterDesc");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView10, c13, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).a(), false, c0094b.e);
        TextView textView11 = aVar28.d;
        Intrinsics.checkNotNullExpressionValue(textView11, "bannerAdditionalDescAfterDpd");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView11, c13, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).a(), false, c0094b.e);
        String str17 = aVar.o;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c14 = rVar.g;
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
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, str18);
        }
        ImageView imageView = c0094b.a().b.i;
        Intrinsics.checkNotNull(imageView);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar29 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).c.getValue();
        imageView.setVisibility(Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, aVar29 != null ? aVar29.t.b : str) ? 8 : 0);
        imageView.setContentDescription(rVar.n.a());
        if (Intrinsics.areEqual(OTBannerHeightRatio.ONE_THIRD, rVar.b)) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m mVar = rVar.n;
        Intrinsics.checkNotNullExpressionValue(mVar, "getLogoProperty(...)");
        if (mVar.d()) {
            c0094b.a(imageView, mVar);
        } else {
            imageView.getLayoutParams().height = -2;
            imageView.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0207 A[PHI: r0
  0x0207: PHI (r0v16 java.lang.String) = (r0v15 java.lang.String), (r0v23 java.lang.String) binds: [B:85:0x01d9, B:96:0x01f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0190 A[PHI: r3
  0x0190: PHI (r3v28 java.lang.String) = (r3v27 java.lang.String), (r3v35 java.lang.String), (r3v36 java.lang.String) binds: [B:55:0x0163, B:66:0x0182, B:69:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar) {
        C0151d c0151d;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar2;
        String str;
        String str2;
        C0151d c0151d2;
        C0151d c0151d3;
        C0150c c0150c;
        C0151d c0151d4;
        C0150c c0150c2;
        CharSequence text;
        com.onetrust.otpublishers.headless.databinding.a aVar2 = a().b;
        TextView textView = aVar2.v;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB = rVar.n().b();
        Intrinsics.checkNotNullExpressionValue(cB, "getLinkTextProperty(...)");
        Intrinsics.checkNotNull(textView);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarN = rVar.n();
        Intrinsics.checkNotNullExpressionValue(lVarN, "getVendorListLinkProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, lVarN, sVar, aVar, this.e);
        textView.setText(cB.b());
        textView.setVisibility((!com.onetrust.otpublishers.headless.cmp.ui.extensions.g.a(cB.d()) || (text = textView.getText()) == null || text.length() == 0) ? 8 : 0);
        textView.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(cB.b(), rVar.g()));
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.b(textView, rVar.h());
        TextView textView2 = aVar2.r;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarI = rVar.i();
        Intrinsics.checkNotNullExpressionValue(lVarI, "getPolicyLinkProperty(...)");
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView2, lVarI, sVar, aVar, this.e);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.b(textView2, lVarI.a());
        String strE = rVar.e();
        if (strE != null && strE.length() != 0) {
            textView2.setContentDescription(lVarI.b().b() + ".  " + rVar.e() + ".  " + rVar.g());
        }
        C0151d c0151dC = rVar.c();
        Intrinsics.checkNotNullExpressionValue(c0151dC, "getCloseButtonProperty(...)");
        if (!Boolean.parseBoolean(c0151dC.c())) {
            ImageView imageView = aVar2.o;
            Intrinsics.checkNotNullExpressionValue(imageView, "closeBanner");
            imageView.setVisibility(8);
            return;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.extensions.b.a(c0151dC)) {
            Button button = a().b.p;
            C0150c c0150c3 = c0151dC.i;
            Intrinsics.checkNotNullExpressionValue(c0150c3, "getButtonProperty(...)");
            String str3 = null;
            if (Boolean.parseBoolean(c0150c3.h)) {
                button.setText(c0151dC.i.g);
                Intrinsics.checkNotNull(button);
                button.setVisibility(0);
                com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar3 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue();
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar3.c.getValue();
                String str4 = (aVar4 == null || (c0151d4 = aVar4.t.h) == null || (c0150c2 = c0151d4.i) == null) ? null : c0150c2.b;
                if (str4 == null || str4.length() == 0) {
                    str4 = null;
                }
                if (str4 != null) {
                    str = str4;
                } else {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar3.c.getValue();
                    if (aVar5 != null) {
                        str4 = aVar5.i;
                        str = str4;
                    } else {
                        str = null;
                    }
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar6 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue();
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar6.c.getValue();
                String str5 = (aVar7 == null || (c0151d3 = aVar7.t.h) == null || (c0150c = c0151d3.i) == null) ? null : c0150c.c;
                if (str5 == null || str5.length() == 0) {
                    str5 = null;
                }
                if (str5 != null) {
                    str2 = str5;
                } else {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar8 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar6.c.getValue();
                    str5 = (aVar8 == null || (c0151d2 = aVar8.t.h) == null) ? null : c0151d2.a;
                    if (str5 == null || str5.length() == 0) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        str2 = str5;
                    } else {
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar9 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar6.c.getValue();
                        if (aVar9 != null) {
                            str5 = aVar9.j;
                            str2 = str5;
                        } else {
                            str2 = null;
                        }
                    }
                }
                com.onetrust.otpublishers.headless.cmp.ui.extensions.a.a(button, c0150c3, str, str2, c0150c3.d, this.e);
            }
            TextView textView3 = a().b.q;
            C0150c c0150c4 = c0151dC.i;
            Intrinsics.checkNotNullExpressionValue(c0150c4, "getButtonProperty(...)");
            if (Boolean.parseBoolean(c0150c4.h)) {
                return;
            }
            textView3.setText(c0151dC.i.g);
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a aVar10 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) this.c.getValue();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar11 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar10.c.getValue();
            String str6 = (aVar11 == null || (sVar2 = aVar11.u) == null) ? null : sVar2.b;
            if (str6 == null || str6.length() == 0) {
                str6 = null;
            }
            if (str6 != null) {
                str3 = str6;
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar12 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar10.c.getValue();
                str6 = (aVar12 == null || (c0151d = aVar12.t.h) == null) ? null : c0151d.a;
                if (str6 == null || str6.length() == 0) {
                    str6 = null;
                }
                if (str6 == null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar13 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) aVar10.c.getValue();
                    if (aVar13 != null) {
                        str3 = aVar13.h;
                    }
                } else {
                    str3 = str6;
                }
            }
            if (str3 != null && str3.length() != 0) {
                textView3.setTextColor(Color.parseColor(str3));
            }
            Intrinsics.checkNotNull(textView3);
            textView3.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView3, sVar);
            textView3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(c0151dC.i.g, rVar.y));
            return;
        }
        ImageView imageView2 = aVar2.o;
        Intrinsics.checkNotNullExpressionValue(imageView2, "closeBanner");
        imageView2.setVisibility(0);
        aVar2.o.setContentDescription(c0151dC.b().b());
    }

    public final void a(ImageView imageView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m mVar) {
        String proxyDomainURLString;
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a((Context) requireActivity(), true);
        int iA2 = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a((Context) requireActivity(), false) / 2;
        int i2 = iA / 9;
        int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R$dimen.ot_margin_very_small);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA2, i2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        imageView.setLayoutParams(layoutParams);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(imageView.getContext())) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA2, i2);
            layoutParams2.gravity = 8388611;
            layoutParams2.setMargins(0, dimensionPixelSize, imageView.getResources().getDimensionPixelSize(R$dimen.ot_logo_margin), 0);
            imageView.setLayoutParams(layoutParams2);
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.b.a(imageView.getContext())) {
            try {
                proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(mVar.b())));
            } catch (Exception e2) {
                OTLogger.c("OTSDKBanner", "error while populating banner logo using proxy" + e2.getMessage());
                proxyDomainURLString = "";
            }
            com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ot, 10000, imageView, proxyDomainURLString, mVar.b(), "Banner");
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.c.a(imageView.getContext()) || com.onetrust.otpublishers.headless.Internal.Network.c.b(imageView.getContext())) {
            OTConfiguration oTConfiguration = this.e;
            if ((oTConfiguration != null ? oTConfiguration.getBannerLogo() : null) != null) {
                OTLogger.a("OTSDKBanner", "Device offline. Loading offline logo for Banner.");
                com.onetrust.otpublishers.headless.cmp.constants.a.a(this.e, "otConfiguration");
                OTConfiguration oTConfiguration2 = this.e;
                com.onetrust.otpublishers.headless.cmp.constants.a.a(oTConfiguration2 != null ? oTConfiguration2.getBannerLogo() : null, "otConfiguration?.bannerLogo?");
                OTConfiguration oTConfiguration3 = this.e;
                Intrinsics.checkNotNull(oTConfiguration3);
                imageView.setImageDrawable(oTConfiguration3.getBannerLogo());
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar) {
        Object obj;
        int iA = rVar.a().a();
        int iA2 = rVar.k().a();
        int iA3 = rVar.l().a();
        LinearLayout linearLayout = a().b.n;
        if (((iA == 0 || iA == -1) && ((iA2 == 0 || iA2 == -1) && iA3 == 0)) || iA3 == -1) {
            return;
        }
        try {
            OTLogger.a("OTSDKBanner", "Reordering buttons as per admin configuration");
            linearLayout.removeAllViews();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TextView textView = a().b.v;
            Intrinsics.checkNotNullExpressionValue(textView, "showVendorsList");
            linkedHashMap.put(0, textView);
            Integer numValueOf = Integer.valueOf(iA + 1);
            Button button = a().b.l;
            Intrinsics.checkNotNullExpressionValue(button, "btnAcceptCookies");
            linkedHashMap.put(numValueOf, button);
            Integer numValueOf2 = Integer.valueOf(iA2 + 1);
            Button button2 = a().b.m;
            Intrinsics.checkNotNullExpressionValue(button2, "btnRejectCookies");
            linkedHashMap.put(numValueOf2, button2);
            if (Boolean.parseBoolean(rVar.l().b())) {
                obj = a().b.s;
            } else {
                obj = a().b.t;
            }
            Intrinsics.checkNotNull(obj);
            linkedHashMap.put(Integer.valueOf(iA3 + 1), obj);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(final C0094b c0094b, DialogInterface dialogInterface) {
        AppCompatDialog appCompatDialog;
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        c0094b.j = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(c0094b.getContext(), "OT_BANNERonCreateDialog")) {
            c0094b.b(c0094b.getResources().getConfiguration().orientation);
        }
        AppCompatDialog appCompatDialog2 = c0094b.j;
        if (appCompatDialog2 != null) {
        }
        BottomSheetDialog bottomSheetDialog = c0094b.j;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setCancelable(false);
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(c0094b.requireContext()) && (appCompatDialog = c0094b.j) != null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.a) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.a) c0094b.c.getValue()).d.getValue();
            appCompatDialog.setTitle(aVar != null ? aVar.t.p : null);
        }
        AppCompatDialog appCompatDialog3 = c0094b.j;
        if (appCompatDialog3 != null) {
            appCompatDialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b$$ExternalSyntheticLambda11
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i2, KeyEvent keyEvent) {
                    return C0094b.a(this.f$0, dialogInterface2, i2, keyEvent);
                }
            });
        }
    }

    public static final boolean a(C0094b c0094b, DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(c0094b, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i2 == 4 && keyEvent.getAction() == 1) {
            OTConfiguration oTConfiguration = c0094b.e;
            if (oTConfiguration != null && !oTConfiguration.isBannerBackButtonDisabled()) {
                if (oTConfiguration.isBannerBackButtonDisMissUI()) {
                    c0094b.a(OTConsentInteractionType.BANNER_BACK, false);
                    return true;
                }
                if (oTConfiguration.isBannerBackButtonCloseBanner()) {
                    c0094b.a(OTConsentInteractionType.BANNER_CLOSE, true);
                    return true;
                }
            } else {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(18);
                bVar.d = OTConsentInteractionType.BANNER_BACK;
                com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = c0094b.h;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = c0094b.d;
                lVar.getClass();
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
            }
        }
        return false;
    }
}
