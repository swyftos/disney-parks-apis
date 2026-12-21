package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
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
import androidx.appcompat.R;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.tabs.TabLayout;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/v;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTVendorListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTVendorListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTVendorListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,989:1\n106#2,15:990\n1#3:1005\n262#4,2:1006\n262#4,2:1008\n262#4,2:1010\n262#4,2:1012\n262#4,2:1014\n262#4,2:1016\n262#4,2:1018\n262#4,2:1020\n262#4,2:1022\n262#4,2:1024\n262#4,2:1026\n262#4,2:1028\n262#4,2:1030\n262#4,2:1032\n262#4,2:1034\n262#4,2:1036\n283#4,2:1038\n262#4,2:1040\n283#4,2:1042\n262#4,2:1044\n*S KotlinDebug\n*F\n+ 1 OTVendorListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTVendorListFragment\n*L\n82#1:990,15\n647#1:1006,2\n648#1:1008,2\n649#1:1010,2\n650#1:1012,2\n651#1:1014,2\n662#1:1016,2\n663#1:1018,2\n666#1:1020,2\n667#1:1022,2\n668#1:1024,2\n681#1:1026,2\n682#1:1028,2\n683#1:1030,2\n684#1:1032,2\n685#1:1034,2\n814#1:1036,2\n815#1:1038,2\n817#1:1040,2\n818#1:1042,2\n839#1:1044,2\n*E\n"})
public final class v extends BottomSheetDialogFragment {
    public final com.onetrust.otpublishers.headless.cmp.ui.helper.b a;
    public final Lazy b;
    public com.onetrust.otpublishers.headless.Internal.Event.a c;
    public OTConfiguration d;
    public final com.onetrust.otpublishers.headless.cmp.ui.helper.l e;
    public BottomSheetDialogFragment f;
    public OTPublishersHeadlessSDK g;
    public m h;
    public ViewOnClickListenerC0101i i;
    public ViewOnClickListenerC0099g j;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.l k;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.p l;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o m;
    public static final /* synthetic */ KProperty<Object>[] o = {Reflection.property1(new PropertyReference1Impl(v.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0))};
    public static final a n = new a();

    public static final class a {
        public static v a(com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)});
            v vVar = new v();
            vVar.setArguments(bundleBundleOf);
            vVar.c = aVar;
            vVar.d = oTConfiguration;
            return vVar;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, com.onetrust.otpublishers.headless.databinding.c> {
        public static final b a = new b();

        public b() {
            super(1, com.onetrust.otpublishers.headless.databinding.c.class, "bind", "bind(Landroid/view/View;)Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0);
        }

        public final Object invoke(Object obj) {
            SwitchCompat switchCompatFindChildViewById;
            RecyclerView recyclerViewFindChildViewById;
            SearchView searchViewFindChildViewById;
            View viewFindChildViewById;
            CoordinatorLayout coordinatorLayout = (View) obj;
            Intrinsics.checkNotNullParameter(coordinatorLayout, "p0");
            int i = R$id.main_layout;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(coordinatorLayout, i);
            if (viewFindChildViewById2 == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayout.getResources().getResourceName(i)));
            }
            int i2 = R$id.VL_page_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
            if (textView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R$id.all_consent_toggle))) != null) {
                i2 = R$id.all_leg_int_toggle;
                if (ViewBindings.findChildViewById(viewFindChildViewById2, i2) != null) {
                    i2 = R$id.allow_all_layout;
                    if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null) {
                        i2 = R$id.allow_all_toggle;
                        if (ViewBindings.findChildViewById(viewFindChildViewById2, i2) != null) {
                            i2 = R$id.back_from_vendorlist;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                            if (imageView != null) {
                                i2 = R$id.consent_text;
                                if (((TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null) {
                                    i2 = R$id.filter_vendors;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                    if (imageView2 != null) {
                                        i2 = R$id.footer_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                        if (relativeLayout != null) {
                                            i2 = R$id.leg_int_text;
                                            if (((TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null && (recyclerViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R$id.rv_vendors_list))) != null) {
                                                i2 = R$id.search_bar_layout;
                                                if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null && (searchViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R$id.search_vendor))) != null) {
                                                    i2 = R$id.tab_layout;
                                                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                                    if (tabLayout != null) {
                                                        i2 = R$id.vendor_allow_all_title;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                                        if (textView2 != null) {
                                                            i2 = R$id.vendors_confirm_choices_btn;
                                                            Button button = (Button) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                                            if (button != null) {
                                                                RelativeLayout relativeLayout2 = (RelativeLayout) viewFindChildViewById2;
                                                                i2 = R$id.view2;
                                                                if (ViewBindings.findChildViewById(viewFindChildViewById2, i2) != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R$id.view3))) != null) {
                                                                    return new com.onetrust.otpublishers.headless.databinding.c(coordinatorLayout, new com.onetrust.otpublishers.headless.databinding.i(relativeLayout2, textView, switchCompatFindChildViewById, imageView, imageView2, relativeLayout, recyclerViewFindChildViewById, searchViewFindChildViewById, tabLayout, textView2, button, relativeLayout2, viewFindChildViewById));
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
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById2.getResources().getResourceName(i2)));
        }
    }

    public static final class c implements SearchView.OnQueryTextListener {
        public c() {
        }

        public final boolean onQueryTextChange(String str) {
            Intrinsics.checkNotNullParameter(str, "newText");
            if (str.length() != 0) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) v.this.b.getValue();
                cVar.getClass();
                Intrinsics.checkNotNullParameter(str, "newSearchQuery");
                cVar.d = str;
                cVar.h();
                return false;
            }
            v vVar = v.this;
            a aVar = v.n;
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar2 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
            cVar2.getClass();
            Intrinsics.checkNotNullParameter("", "newSearchQuery");
            cVar2.d = "";
            cVar2.h();
            return false;
        }

        public final boolean onQueryTextSubmit(String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) v.this.b.getValue();
            cVar.getClass();
            Intrinsics.checkNotNullParameter(str, "newSearchQuery");
            cVar.d = str;
            cVar.h();
            return false;
        }
    }

    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Lambda a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.a = (Lambda) function1;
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

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<Fragment> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            return v.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.a = eVar;
        }

        public final Object invoke() {
            return v.this;
        }
    }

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

    public static final class i extends Lambda implements Function0<ViewModelProvider.Factory> {
        public i() {
            super(0);
        }

        public final Object invoke() {
            Application application = v.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c.a(application);
        }
    }

    public v() {
        b bVar = b.a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "viewBindingFactory");
        this.a = new com.onetrust.otpublishers.headless.cmp.ui.helper.b(this, bVar);
        i iVar = new i();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e()));
        this.b = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c.class), new g(lazy), new h(lazy), iVar);
        this.e = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        new C0150c();
        new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C();
        new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C();
        new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C();
    }

    public static final void a(v vVar, String str, String str2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        vVar.getClass();
        Fragment fragmentB = null;
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).e;
            if ((oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorDetails(str2, str) : null) == null && (oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).e) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
        }
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB)) {
            Fragment fragment = vVar.i;
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
                fragment = null;
            }
            if (fragment.isAdded() || vVar.getActivity() == null) {
                return;
            }
            ViewOnClickListenerC0101i viewOnClickListenerC0101i = vVar.i;
            if (viewOnClickListenerC0101i == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
                viewOnClickListenerC0101i = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).e;
            if (oTPublishersHeadlessSDK3 != null) {
                viewOnClickListenerC0101i.getClass();
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK3, "otPublishersHeadlessSDK");
                viewOnClickListenerC0101i.z = oTPublishersHeadlessSDK3;
            }
            viewOnClickListenerC0101i.a0 = vVar.c;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).g;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                fVar = null;
            }
            viewOnClickListenerC0101i.d0 = fVar;
            viewOnClickListenerC0101i.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("vendorId", str)}));
            viewOnClickListenerC0101i.P = new L(vVar);
            Fragment fragment2 = vVar.i;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
            } else {
                fragmentB = fragment2;
            }
            fragmentB.show(vVar.requireActivity().getSupportFragmentManager().beginTransaction().remove(fragmentB), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            return;
        }
        if (!Intrinsics.areEqual(str2, OTVendorListMode.GENERAL)) {
            if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
                CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
                Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "build(...)");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).e;
                JSONObject vendorDetails = oTPublishersHeadlessSDK4 != null ? oTPublishersHeadlessSDK4.getVendorDetails(str2, str) : null;
                fragmentB = vendorDetails != null ? com.onetrust.otpublishers.headless.cmp.ui.extensions.h.b("policyUrl", vendorDetails) : null;
                if (fragmentB == null || fragmentB.length() == 0) {
                    return;
                }
                Uri uri = Uri.parse(fragmentB);
                Context context = vVar.getContext();
                if (context != null) {
                    customTabsIntentBuild.launchUrl(context, uri);
                    return;
                }
                return;
            }
            return;
        }
        Fragment fragment3 = vVar.j;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
            fragment3 = null;
        }
        if (fragment3.isAdded() || vVar.getActivity() == null) {
            return;
        }
        ViewOnClickListenerC0099g viewOnClickListenerC0099g = vVar.j;
        if (viewOnClickListenerC0099g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
            viewOnClickListenerC0099g = null;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).e;
        if (oTPublishersHeadlessSDK5 != null) {
            viewOnClickListenerC0099g.getClass();
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK5, "otPublishersHeadlessSDK");
            viewOnClickListenerC0099g.j = oTPublishersHeadlessSDK5;
        }
        viewOnClickListenerC0099g.z = vVar.c;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).g;
        if (fVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
            fVar2 = null;
        }
        viewOnClickListenerC0099g.a = fVar2;
        viewOnClickListenerC0099g.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("vendorId", str)}));
        K k = new K(vVar);
        Intrinsics.checkNotNullParameter(k, "backClickListener");
        viewOnClickListenerC0099g.q = k;
        Fragment fragment4 = vVar.j;
        if (fragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
        } else {
            fragmentB = fragment4;
        }
        fragmentB.show(vVar.requireActivity().getSupportFragmentManager().beginTransaction().remove(fragmentB), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
    }

    public static final void b(v vVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar2;
        Context context;
        Drawable drawableMutate;
        vVar.getClass();
        vVar.k = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.l(oVar, vVar.d, new x(vVar), new y(vVar));
        vVar.a().b.i.addTab(vVar.a().b.i.newTab().setText(oVar.o).setTag(0));
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        if (cVar.b.a((ContextWrapper) cVar.getApplication())) {
            vVar.l = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.p(oVar, vVar.d, new z(vVar), new A(vVar));
            vVar.a().b.i.addTab(vVar.a().b.i.newTab().setText(oVar.p).setTag(1));
        }
        if (((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).a.c.a.b().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
            vVar.a().b.i.addTab(vVar.a().b.i.newTab().setText(oVar.q).setTag(2));
            if (!oVar.y) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar2 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
                cVar2.getClass();
                Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "newMode");
                cVar2.i.setValue(OTVendorListMode.GENERAL);
            }
            oVar2 = oVar;
            vVar.m = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.o(oVar2, vVar.d, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).a.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false), new B(vVar), new C(vVar));
        } else {
            oVar2 = oVar;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar3 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        if (cVar3.d()) {
            TabLayout.Tab tabAt = vVar.a().b.i.getTabAt(vVar.a().b.i.getTabCount() - 1);
            if (tabAt != null) {
                tabAt.select();
            }
            vVar.d(oVar2);
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, (String) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(cVar3.i), true)) {
            vVar.b();
        } else {
            vVar.e(oVar2);
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.b.a(0, oVar2.b.w.b);
        View childAt = vVar.a().b.i.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        vVar.a().b.i.setTabTextColors(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, oVar2.b.s.c), com.onetrust.otpublishers.headless.cmp.ui.b.a(0, oVar2.b.w.c));
        int selectedTabPosition = vVar.a().b.i.getSelectedTabPosition();
        int tabCount = vVar.a().b.i.getTabCount();
        int i2 = 0;
        while (true) {
            if (i2 >= tabCount) {
                break;
            }
            Context context2 = vVar.getContext();
            if (context2 != null) {
                Drawable drawable = ContextCompat.getDrawable(context2, R$drawable.ot_tab_button_bg);
                drawableMutate = drawable != null ? drawable.mutate() : null;
                if (drawableMutate != null) {
                    drawableMutate.setColorFilter(0, PorterDuff.Mode.SRC_IN);
                }
                viewGroup.getChildAt(i2).setBackground(drawableMutate);
            }
            i2++;
        }
        if (selectedTabPosition != -1 && (context = vVar.getContext()) != null) {
            Drawable drawable2 = ContextCompat.getDrawable(context, R$drawable.ot_tab_button_bg);
            drawableMutate = drawable2 != null ? drawable2.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(iA, PorterDuff.Mode.SRC_IN);
            }
            viewGroup.getChildAt(selectedTabPosition).setBackground(drawableMutate);
        }
        vVar.a().b.i.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new w(vVar, oVar2, iA, viewGroup));
    }

    public final void c() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                v.b(this.f$0);
            }
        });
    }

    public final void d(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "newMode");
        cVar.i.setValue(OTVendorListMode.GENERAL);
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).h();
        ImageView imageView = iVar.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "filterVendors");
        imageView.setVisibility(0);
        SearchView searchView = iVar.h;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchVendor");
        searchView.setVisibility(0);
        RecyclerView recyclerView = iVar.g;
        RecyclerView.Adapter adapter = this.m;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generalVendorAdapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
        boolean z = oVar.m;
        SwitchCompat switchCompat = iVar.c;
        Intrinsics.checkNotNullExpressionValue(switchCompat, "allConsentToggle");
        switchCompat.setVisibility(z ? 0 : 8);
        TextView textView = iVar.j;
        Intrinsics.checkNotNullExpressionValue(textView, "vendorAllowAllTitle");
        textView.setVisibility(z ? 0 : 8);
        View view = iVar.m;
        Intrinsics.checkNotNullExpressionValue(view, "view3");
        view.setVisibility(z ? 0 : 8);
        a(!((Map) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).l)).isEmpty(), oVar);
    }

    public final void e(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.IAB, "newMode");
        cVar.i.setValue(OTVendorListMode.IAB);
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).h();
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
        RecyclerView.Adapter adapter = this.k;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorAdapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
        a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).g(), oVar);
    }

    public final void onCreate(Bundle bundle) {
        LinkedHashMap linkedHashMap;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue();
        Bundle arguments = getArguments();
        cVar.getClass();
        if (arguments != null) {
            String str = (arguments.containsKey("generalVendors") && arguments.getBoolean("generalVendors")) ? OTVendorListMode.GENERAL : OTVendorListMode.IAB;
            Intrinsics.checkNotNullParameter(str, "newMode");
            cVar.i.setValue(str);
            String string = arguments.getString("PURPOSE_MAP");
            Map map = cVar.e() ? (Map) cVar.k.getValue() : (Map) cVar.l.getValue();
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
                cVar.a(linkedHashMap);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                v.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.e;
        Context contextRequireContext = requireContext();
        int i2 = R$layout.fragment_ot_vendors_list;
        lVar.getClass();
        View viewA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, layoutInflater, viewGroup, i2);
        Intrinsics.checkNotNullExpressionValue(viewA, "getOTView(...)");
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        OTVendorUtils oTVendorUtils = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).f;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(null);
            Unit unit = Unit.INSTANCE;
        }
        this.c = null;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.d);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            if (this.g == null) {
                this.g = new OTPublishersHeadlessSDK(context);
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.g;
            if (oTPublishersHeadlessSDK != null) {
                cVar.getClass();
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                cVar.e = oTPublishersHeadlessSDK;
                cVar.f = oTPublishersHeadlessSDK.getOtVendorUtils();
            }
            if (cVar.a(iA)) {
                cVar.h.observe(getViewLifecycleOwner(), new d(new D(this)));
                cVar.k.observe(getViewLifecycleOwner(), new d(new E(cVar, this)));
                cVar.l.observe(getViewLifecycleOwner(), new d(new F(cVar, this)));
                cVar.m.observe(getViewLifecycleOwner(), new d(new G(this)));
                cVar.n.observe(getViewLifecycleOwner(), new d(new H(this)));
                cVar.o.observe(getViewLifecycleOwner(), new d(new I(this)));
                cVar.j.observe(getViewLifecycleOwner(), new d(new J(this)));
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("VendorsList", getContext(), view);
                OTConfiguration oTConfiguration = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "string");
                ViewOnClickListenerC0101i viewOnClickListenerC0101i = new ViewOnClickListenerC0101i();
                Bundle bundle2 = new Bundle();
                bundle2.putString("string", OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                viewOnClickListenerC0101i.setArguments(bundle2);
                viewOnClickListenerC0101i.X = oTConfiguration;
                this.i = viewOnClickListenerC0101i;
                OTConfiguration oTConfiguration2 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG, "string");
                ViewOnClickListenerC0099g viewOnClickListenerC0099g = new ViewOnClickListenerC0099g();
                Bundle bundle3 = new Bundle();
                bundle3.putString("string", OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                viewOnClickListenerC0099g.setArguments(bundle3);
                viewOnClickListenerC0099g.w = oTConfiguration2;
                this.j = viewOnClickListenerC0099g;
                c();
                return;
            }
        }
        dismiss();
    }

    public static final void c(v vVar, View view) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Fragment fragment = vVar.h;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeListFragment");
            fragment = null;
        }
        if (fragment.isAdded()) {
            return;
        }
        fragment.q = (String) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).i);
        Fragment fragment3 = vVar.h;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeListFragment");
        } else {
            fragment2 = fragment3;
        }
        fragment2.show(vVar.requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment2), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void c(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        SearchView searchView = a().b.h;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new c());
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda8
            public final boolean onClose() {
                return v.a(this.f$0);
            }
        });
        SearchView searchView2 = a().b.h;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B b2 = oVar.n;
        String str = b2.i;
        if (str != null && str.length() != 0) {
            searchView2.setQueryHint(b2.i);
        }
        String str2 = b2.b;
        if (str2 != null && str2.length() != 0) {
            ((EditText) searchView2.findViewById(R.id.search_src_text)).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.b));
        }
        String str3 = b2.c;
        if (str3 != null && str3.length() != 0) {
            ((EditText) searchView2.findViewById(R.id.search_src_text)).setHintTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.c));
        }
        View viewFindViewById = searchView2.findViewById(R.id.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a((TextView) viewFindViewById);
        View viewFindViewById2 = searchView2.findViewById(R.id.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = b2.j.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a((TextView) viewFindViewById2, iVar, this.d);
        String str4 = b2.d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView2.findViewById(R.id.search_mag_icon)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = b2.f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView2.findViewById(R.id.search_close_btn)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.f), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById3 = searchView2.findViewById(R.id.search_edit_frame);
        viewFindViewById3.setBackgroundResource(R$drawable.ot_search_border);
        String str6 = b2.g;
        String str7 = b2.e;
        String str8 = b2.a;
        String str9 = b2.h;
        GradientDrawable gradientDrawable = new GradientDrawable();
        com.onetrust.otpublishers.headless.cmp.constants.a.a(str6, OTUXParamsKeys.OT_UX_BORDER_WIDTH);
        if (str6 != null) {
            gradientDrawable.setStroke(Integer.parseInt(str6), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str7));
        }
        gradientDrawable.setShape(0);
        com.onetrust.otpublishers.headless.cmp.constants.a.a(str8, "bgColor");
        if (str8 != null) {
            gradientDrawable.setColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str8));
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
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(viewFindViewById3.getContext())) {
            viewFindViewById3.setLayoutDirection(1);
        }
    }

    public static final void b(v vVar, View view) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.VENDOR_LIST_CONFIRM, OTVendorUtils.CONSENT_TYPE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(14);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = vVar.c;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.VENDOR_LIST_CONFIRM;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = vVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = vVar.c;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, aVar2);
        vVar.dismiss();
        AppCompatDialogFragment appCompatDialogFragment = vVar.f;
        if (appCompatDialogFragment != null) {
            appCompatDialogFragment.a(1);
        }
        ((Map) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).k)).clear();
    }

    public static final void b(v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        vVar.a().b.h.setQuery(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).d, true);
    }

    public final void b(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        final com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        iVar.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                v.a(this.f$0, oVar, compoundButton, z);
            }
        });
        iVar.d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.a(this.f$0, view);
            }
        });
        iVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.b(this.f$0, view);
            }
        });
        iVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.a(this.f$0, iVar, view);
            }
        });
        iVar.e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.c(this.f$0, view);
            }
        });
    }

    public final void b() {
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.GOOGLE, "newMode");
        cVar.i.setValue(OTVendorListMode.GOOGLE);
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).h();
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
        RecyclerView.Adapter adapter = this.l;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorAdapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
    }

    public final com.onetrust.otpublishers.headless.databinding.c a() {
        return (com.onetrust.otpublishers.headless.databinding.c) this.a.getValue(this, o[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    public static final void a(v vVar, String str, boolean z, String str2) throws NoWhenBranchMatchedException {
        MutableLiveData<List<com.onetrust.otpublishers.headless.cmp.ui.datamodels.l>> mutableLiveData;
        boolean zD;
        List mutableList;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.n nVar;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(str2, "vendorMode");
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(str2, str, z);
        }
        Intrinsics.checkNotNullParameter(str2, "vendorMode");
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        int iHashCode = str2.hashCode();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.l lVar = null;
        Object obj = null;
        if (iHashCode != -1240244679) {
            if (iHashCode != -80148248) {
                if (iHashCode == 104010 && str2.equals(OTVendorListMode.IAB)) {
                    mutableLiveData = cVar.m;
                } else {
                    mutableLiveData = null;
                }
            } else if (str2.equals(OTVendorListMode.GENERAL)) {
                mutableLiveData = cVar.o;
            } else {
                mutableLiveData = null;
            }
        } else if (str2.equals(OTVendorListMode.GOOGLE)) {
            mutableLiveData = cVar.n;
        } else {
            mutableLiveData = null;
        }
        if (mutableLiveData != null) {
            List list = (List) mutableLiveData.getValue();
            if (list != null) {
                Intrinsics.checkNotNull(list);
                mutableList = CollectionsKt.toMutableList(list);
            } else {
                mutableList = null;
            }
            if (mutableList != null) {
                for (Object obj2 : mutableList) {
                    if (Intrinsics.areEqual(((com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) obj2).a, str)) {
                        obj = obj2;
                        break;
                    }
                }
                lVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.l) obj;
            }
            if (lVar != null) {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.n.a.getClass();
                if (z) {
                    nVar = com.onetrust.otpublishers.headless.cmp.ui.datamodels.n.Grant;
                } else if (!z) {
                    nVar = com.onetrust.otpublishers.headless.cmp.ui.datamodels.n.Deny;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                Intrinsics.checkNotNullParameter(nVar, "<set-?>");
                lVar.c = nVar;
            }
            mutableLiveData.setValue(mutableList);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        bVar.e = str2;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = vVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = vVar.c;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar3 = vVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = vVar.c;
        lVar3.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar2);
        if (z) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar2 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
            cVar2.getClass();
            Intrinsics.checkNotNullParameter(str2, "mode");
            OTVendorUtils oTVendorUtils = cVar2.f;
            if (oTVendorUtils != null) {
                oTVendorUtils.updateSelectAllButtonStatus(str2);
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar3 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        cVar3.getClass();
        Intrinsics.checkNotNullParameter(str2, "mode");
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB)) {
            zD = cVar3.e();
        } else if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
            zD = StringsKt.equals(OTVendorListMode.GOOGLE, (String) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(cVar3.i), true);
        } else {
            zD = cVar3.d();
        }
        if (zD) {
            vVar.a().b.c.setChecked(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0082  */
    public static final void a(v vVar, Map map) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A aC;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVarB;
        String strB;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A aC2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVarB2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A aC3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVarB3;
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).a((Map<String, String>) map);
        vVar.a(!map.isEmpty(), (com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).c()));
        String strA = null;
        if (map.isEmpty()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).c().getValue();
            if (oVar == null || (aC3 = oVar.c()) == null || (hVarB3 = aC3.b()) == null) {
                strB = null;
            } else {
                strB = hVarB3.c();
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).c().getValue();
            if (oVar2 == null || (aC = oVar2.c()) == null || (hVarB = aC.b()) == null) {
                strB = null;
            } else {
                strB = hVarB.b();
            }
        }
        ImageView imageView = vVar.a().b.e;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar3 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).c().getValue();
        if (oVar3 != null && (aC2 = oVar3.c()) != null && (hVarB2 = aC2.b()) != null) {
            strA = hVarB2.a();
        }
        imageView.setContentDescription(strB + " " + strA);
    }

    public static final boolean a(v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter("", "newSearchQuery");
        cVar.d = "";
        cVar.h();
        return false;
    }

    public static final void a(v vVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = vVar.a().b;
        iVar.c.setContentDescription(oVar.r);
        iVar.c.setChecked(true);
        com.onetrust.otpublishers.headless.databinding.i iVar2 = vVar.a().b;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar.e;
        Context contextRequireContext = vVar.requireContext();
        SwitchCompat switchCompat = iVar2.c;
        String str = oVar.f;
        String str2 = oVar.g;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, str, str2);
        C0150c c0150c = oVar.i;
        Button button = iVar.k;
        Intrinsics.checkNotNullExpressionValue(button, "vendorsConfirmChoicesBtn");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        String str3 = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(cVar.h)).i.b;
        String str4 = null;
        if (str3 == null || str3.length() == 0) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(cVar.h)).t;
        }
        String str5 = oVar.j;
        OTConfiguration oTConfiguration = vVar.d;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(c0150c, "buttonProperty");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar3 = c0150c.a;
        Intrinsics.checkNotNullExpressionValue(iVar3, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.a.a(button, iVar3, oTConfiguration);
        button.setText(c0150c.g);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.d(button, iVar3.b);
        String str6 = c0150c.c;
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
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(button.getContext(), button, c0150c, str3, c0150c.d);
        iVar.d.setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, oVar.s), PorterDuff.Mode.SRC_IN);
        iVar.d.setContentDescription(oVar.b.A.b());
    }

    public static final void a(v vVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Intrinsics.checkNotNullParameter(oVar, "$vendorListData");
        OTLogger.a("OneTrust", "onCreateViewSetOnCheckedChangeListener " + z);
        com.onetrust.otpublishers.headless.databinding.i iVar = vVar.a().b;
        if (z) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar.e;
            Context contextRequireContext = vVar.requireContext();
            SwitchCompat switchCompat = iVar.c;
            String str = oVar.f;
            String str2 = oVar.g;
            lVar.getClass();
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = vVar.e;
        Context contextRequireContext2 = vVar.requireContext();
        SwitchCompat switchCompat2 = iVar.c;
        String str3 = oVar.f;
        String str4 = oVar.h;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat2, str3, str4);
    }

    public static final void a(v vVar, com.onetrust.otpublishers.headless.databinding.i iVar, View view) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Intrinsics.checkNotNullParameter(iVar, "$this_with");
        boolean zIsChecked = iVar.c.isChecked();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.e;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateAllVendorsConsentLocal((String) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(cVar.i), zIsChecked);
        }
        cVar.h();
    }

    public static final void a(v vVar, View view) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = vVar.c;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
        vVar.dismiss();
        AppCompatDialogFragment appCompatDialogFragment = vVar.f;
        if (appCompatDialogFragment != null) {
            appCompatDialogFragment.a(3);
        }
        ((Map) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).k)).clear();
    }

    public final void a(boolean z, com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        String str;
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        if (z) {
            str = oVar.c;
        } else {
            str = oVar.d;
        }
        if (str == null) {
            return;
        }
        iVar.e.getDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar) {
        String strC;
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVarB = oVar.c().b();
        Intrinsics.checkNotNullExpressionValue(hVarB, "getFilterIconProperty(...)");
        if ((((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).g() && ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).e()) || (((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).f() && ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).d())) {
            Drawable drawable = iVar.e.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            com.onetrust.otpublishers.headless.cmp.ui.extensions.c.a(drawable, oVar.a());
            a(true, oVar);
            OTLogger.a("VendorsList", "selectedFilterMap = " + ((Map) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).b())).size());
            strC = hVarB.b();
        } else {
            a(false, oVar);
            strC = hVarB.c();
        }
        Intrinsics.checkNotNull(strC);
        iVar.e.setContentDescription(strC + "  " + hVarB.a());
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB = oVar.b();
        String strV = uVarB != null ? uVarB.v() : null;
        if (strV == null || strV.length() == 0) {
            return;
        }
        ImageView imageView = iVar.e;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB2 = oVar.b();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(imageView, uVarB2 != null ? uVarB2.v() : null);
    }

    public final void a(Map<String, String> map) {
        OTConfiguration oTConfiguration = this.d;
        String str = (String) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).i);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).h)).b;
        m mVar = new m();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        mVar.setArguments(bundle);
        mVar.l = map;
        mVar.k = map;
        mVar.n = oTConfiguration;
        mVar.q = str;
        mVar.m = a2;
        Intrinsics.checkNotNullExpressionValue(mVar, "newInstance(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) this.b.getValue()).e;
        if (oTPublishersHeadlessSDK != null) {
            mVar.i = oTPublishersHeadlessSDK;
        }
        mVar.j = new m.a() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda0
            @Override // com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m.a
            public final void a(Map map2) {
                v.a(this.f$0, map2);
            }
        };
        this.h = mVar;
    }

    public final void a(ViewOnClickListenerC0103k viewOnClickListenerC0103k) {
        this.f = viewOnClickListenerC0103k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    public static final void a(final v vVar, DialogInterface dialogInterface) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.v vVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ?? r3 = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar.e;
        FragmentActivity fragmentActivityRequireActivity = vVar.requireActivity();
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(fragmentActivityRequireActivity, (BottomSheetDialog) r3);
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.o oVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.o) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).h.getValue();
        if (oVar != null && (vVar2 = oVar.u) != null && (c2 = vVar2.a) != null) {
            r3.setTitle(c2.e);
        }
        r3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i2, KeyEvent keyEvent) {
                return v.a(this.f$0, dialogInterface2, i2, keyEvent);
            }
        });
    }

    public static final boolean a(v vVar, DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i2 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = vVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = vVar.c;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, aVar);
        vVar.dismiss();
        AppCompatDialogFragment appCompatDialogFragment = vVar.f;
        if (appCompatDialogFragment != null) {
            appCompatDialogFragment.a(3);
        }
        ((Map) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) vVar.b.getValue()).k)).clear();
        return true;
    }
}
