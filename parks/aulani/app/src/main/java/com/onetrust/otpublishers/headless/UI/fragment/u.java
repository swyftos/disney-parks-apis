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
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.tabs.TabLayout;
import com.onetrust.otpublishers.headless.Internal.Helper.C0167q;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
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
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/u;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class u extends BottomSheetDialogFragment {
    public final com.onetrust.otpublishers.headless.UI.Helper.b a;
    public final Lazy b;
    public com.onetrust.otpublishers.headless.Internal.Event.a c;
    public OTConfiguration d;
    public final com.onetrust.otpublishers.headless.UI.Helper.n e;
    public BottomSheetDialogFragment f;
    public OTPublishersHeadlessSDK g;
    public ViewOnClickListenerC0214j h;
    public L i;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c j;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a k;
    public ViewOnClickListenerC0210f l;
    public com.onetrust.otpublishers.headless.UI.adapter.n m;
    public com.onetrust.otpublishers.headless.UI.adapter.t n;
    public com.onetrust.otpublishers.headless.UI.adapter.s o;
    public static final /* synthetic */ KProperty<Object>[] q = {Reflection.property1(new PropertyReference1Impl(u.class, "binding", "getBinding()Lcom/onetrust/otpublishers/headless/databinding/FragmentOtVendorsListBinding;", 0))};
    public static final a p = new a();

    public static final class a {
        public static u a(com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)});
            u uVar = new u();
            uVar.setArguments(bundleBundleOf);
            uVar.c = aVar;
            uVar.d = oTConfiguration;
            return uVar;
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
            TabLayout tabLayoutFindChildViewById;
            View viewFindChildViewById;
            CoordinatorLayout coordinatorLayout = (View) obj;
            Intrinsics.checkNotNullParameter(coordinatorLayout, "p0");
            int i = R.id.main_layout;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(coordinatorLayout, i);
            if (viewFindChildViewById2 == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayout.getResources().getResourceName(i)));
            }
            int i2 = R.id.VL_page_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
            if (textView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R.id.all_consent_toggle))) != null) {
                i2 = R.id.all_leg_int_toggle;
                if (ViewBindings.findChildViewById(viewFindChildViewById2, i2) != null) {
                    i2 = R.id.allow_all_layout;
                    if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null) {
                        i2 = R.id.allow_all_toggle;
                        if (ViewBindings.findChildViewById(viewFindChildViewById2, i2) != null) {
                            i2 = R.id.back_from_vendorlist;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                            if (imageView != null) {
                                i2 = R.id.consent_text;
                                if (((TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null) {
                                    i2 = R.id.filter_vendors;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                    if (imageView2 != null) {
                                        i2 = R.id.footer_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                        if (relativeLayout != null) {
                                            i2 = R.id.leg_int_text;
                                            if (((TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null && (recyclerViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R.id.rv_vendors_list))) != null) {
                                                i2 = R.id.search_bar_layout;
                                                if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i2)) != null && (searchViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R.id.search_vendor))) != null && (tabLayoutFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R.id.tab_layout))) != null) {
                                                    i2 = R.id.vendor_allow_all_title;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                                    if (textView2 != null) {
                                                        i2 = R.id.vendors_confirm_choices_btn;
                                                        Button button = (Button) ViewBindings.findChildViewById(viewFindChildViewById2, i2);
                                                        if (button != null) {
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) viewFindChildViewById2;
                                                            i2 = R.id.view2;
                                                            if (ViewBindings.findChildViewById(viewFindChildViewById2, i2) != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById2, (i2 = R.id.view3))) != null) {
                                                                return new com.onetrust.otpublishers.headless.databinding.c(coordinatorLayout, new com.onetrust.otpublishers.headless.databinding.i(relativeLayout2, textView, switchCompatFindChildViewById, imageView, imageView2, relativeLayout, recyclerViewFindChildViewById, searchViewFindChildViewById, tabLayoutFindChildViewById, textView2, button, relativeLayout2, viewFindChildViewById));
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
                com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) u.this.b.getValue();
                cVar.getClass();
                Intrinsics.checkNotNullParameter(str, "newSearchQuery");
                cVar.c = str;
                cVar.h();
                return false;
            }
            u uVar = u.this;
            a aVar = u.p;
            com.onetrust.otpublishers.headless.UI.viewmodel.c cVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
            int i = com.onetrust.otpublishers.headless.UI.viewmodel.c.o;
            cVar2.getClass();
            Intrinsics.checkNotNullParameter("", "newSearchQuery");
            cVar2.c = "";
            cVar2.h();
            return false;
        }

        public final boolean onQueryTextSubmit(String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) u.this.b.getValue();
            cVar.getClass();
            Intrinsics.checkNotNullParameter(str, "newSearchQuery");
            cVar.c = str;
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

    public static final class e extends Lambda implements Function0<Fragment> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            return u.this;
        }
    }

    public static final class f extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.a = eVar;
        }

        public final Object invoke() {
            return u.this;
        }
    }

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
            Application application = u.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.UI.viewmodel.c.a(application);
        }
    }

    public u() {
        b bVar = b.a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(bVar, "viewBindingFactory");
        this.a = new com.onetrust.otpublishers.headless.UI.Helper.b(this, bVar);
        i iVar = new i();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new f(new e()));
        this.b = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.UI.viewmodel.c.class), new g(lazy), new h(lazy), iVar);
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.n();
        new C0202c();
        new com.onetrust.otpublishers.headless.UI.UIProperty.C();
        new com.onetrust.otpublishers.headless.UI.UIProperty.C();
        new com.onetrust.otpublishers.headless.UI.UIProperty.C();
    }

    public static final void b(u uVar, com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar2;
        Context context;
        Drawable drawableMutate;
        uVar.getClass();
        uVar.m = new com.onetrust.otpublishers.headless.UI.adapter.n(mVar, uVar.d, new w(uVar), new x(uVar));
        uVar.a().b.i.addTab(uVar.a().b.i.newTab().setText(mVar.o).setTag(0));
        if (((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).a.m()) {
            uVar.n = new com.onetrust.otpublishers.headless.UI.adapter.t(mVar, uVar.d, new y(uVar), new z(uVar));
            uVar.a().b.i.addTab(uVar.a().b.i.newTab().setText(mVar.p).setTag(1));
        }
        if (((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).a.c.b()) {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                uVar.a().b.i.addTab(uVar.a().b.i.newTab().setText(mVar.q).setTag(2));
            } else {
                com.onetrust.otpublishers.headless.Internal.Helper.y yVarA = new com.onetrust.otpublishers.headless.Internal.Helper.y(uVar.requireContext()).a();
                Intrinsics.checkNotNullExpressionValue(yVarA, "getVendorLabels(...)");
                uVar.a().b.i.addTab(uVar.a().b.i.newTab().setText(yVarA.a).setTag(2));
            }
            if (!C0167q.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).a.l())) {
                com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
                cVar.getClass();
                Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "newMode");
                cVar.h.setValue(OTVendorListMode.GENERAL);
            }
            mVar2 = mVar;
            uVar.o = new com.onetrust.otpublishers.headless.UI.adapter.s(mVar2, uVar.d, ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).a.c.a.b().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false), new A(uVar), new B(uVar));
        } else {
            mVar2 = mVar;
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        if (cVar2.d()) {
            TabLayout.Tab tabAt = uVar.a().b.i.getTabAt(uVar.a().b.i.getTabCount() - 1);
            if (tabAt != null) {
                tabAt.select();
            }
            uVar.d(mVar2);
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, (String) com.onetrust.otpublishers.headless.UI.extensions.i.a(cVar2.h), true)) {
            uVar.b();
        } else {
            uVar.e(mVar2);
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.b.a(0, mVar2.b.v.b);
        View childAt = uVar.a().b.i.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        uVar.a().b.i.setTabTextColors(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, mVar2.b.r.c), com.onetrust.otpublishers.headless.cmp.ui.b.a(0, mVar2.b.v.e()));
        int selectedTabPosition = uVar.a().b.i.getSelectedTabPosition();
        int tabCount = uVar.a().b.i.getTabCount();
        int i2 = 0;
        while (true) {
            if (i2 >= tabCount) {
                break;
            }
            Context context2 = uVar.getContext();
            if (context2 != null) {
                Drawable drawable = ContextCompat.getDrawable(context2, R.drawable.ot_tab_button_bg);
                drawableMutate = drawable != null ? drawable.mutate() : null;
                if (drawableMutate != null) {
                    drawableMutate.setColorFilter(0, PorterDuff.Mode.SRC_IN);
                }
                viewGroup.getChildAt(i2).setBackground(drawableMutate);
            }
            i2++;
        }
        if (selectedTabPosition != -1 && (context = uVar.getContext()) != null) {
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.ot_tab_button_bg);
            drawableMutate = drawable2 != null ? drawable2.mutate() : null;
            if (drawableMutate != null) {
                drawableMutate.setColorFilter(iA, PorterDuff.Mode.SRC_IN);
            }
            viewGroup.getChildAt(selectedTabPosition).setBackground(drawableMutate);
        }
        uVar.a().b.i.addOnTabSelectedListener(new v(uVar, mVar2, iA, viewGroup));
    }

    public static final void c(u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).h();
    }

    public static final void d(u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        uVar.a().b.h.setQuery(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).c, true);
    }

    public final com.onetrust.otpublishers.headless.databinding.c a() {
        return (com.onetrust.otpublishers.headless.databinding.c) this.a.getValue(this, q[0]);
    }

    public final void e(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.IAB, "newMode");
        cVar.h.setValue(OTVendorListMode.IAB);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).h();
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
        RecyclerView.Adapter adapter = this.m;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorAdapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
        a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).g(), mVar);
    }

    public final void onCreate(Bundle bundle) {
        LinkedHashMap linkedHashMap;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue();
        Bundle arguments = getArguments();
        cVar.getClass();
        if (arguments != null) {
            String str = (arguments.containsKey("generalVendors") && arguments.getBoolean("generalVendors")) ? OTVendorListMode.GENERAL : OTVendorListMode.IAB;
            Intrinsics.checkNotNullParameter(str, "newMode");
            cVar.h.setValue(str);
            String string = arguments.getString("PURPOSE_MAP");
            Map map = cVar.e() ? (Map) cVar.j.getValue() : (Map) cVar.k.getValue();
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
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                u.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.e;
        Context contextRequireContext = requireContext();
        int i2 = R.layout.fragment_ot_vendors_list;
        nVar.getClass();
        View viewA = com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, layoutInflater, viewGroup, i2);
        Intrinsics.checkNotNullExpressionValue(viewA, "getOTView(...)");
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        OTVendorUtils oTVendorUtils = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).e;
        if (oTVendorUtils != null) {
            oTVendorUtils.setSelectAllButtonListener(null);
            Unit unit = Unit.INSTANCE;
        }
        this.c = null;
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(requireContext(), this.d);
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue();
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
                cVar.getClass();
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                cVar.d = oTPublishersHeadlessSDK;
                cVar.e = oTPublishersHeadlessSDK.getOtVendorUtils();
            }
            if (cVar.a(iA)) {
                cVar.g.observe(getViewLifecycleOwner(), new d(new C(this)));
                cVar.j.observe(getViewLifecycleOwner(), new d(new D(cVar, this)));
                cVar.k.observe(getViewLifecycleOwner(), new d(new E(cVar, this)));
                cVar.l.observe(getViewLifecycleOwner(), new d(new F(this)));
                cVar.m.observe(getViewLifecycleOwner(), new d(new G(this)));
                cVar.n.observe(getViewLifecycleOwner(), new d(new H(this)));
                cVar.i.observe(getViewLifecycleOwner(), new d(new I(this)));
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorsList", getContext(), view);
                OTConfiguration oTConfiguration = this.d;
                L l = new L();
                Bundle bundle2 = new Bundle();
                bundle2.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                l.setArguments(bundle2);
                l.Z = oTConfiguration;
                Intrinsics.checkNotNullExpressionValue(l, "newInstance(...)");
                this.i = l;
                OTConfiguration oTConfiguration2 = this.d;
                ViewOnClickListenerC0210f viewOnClickListenerC0210f = new ViewOnClickListenerC0210f();
                Bundle bundle3 = new Bundle();
                bundle3.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                viewOnClickListenerC0210f.setArguments(bundle3);
                viewOnClickListenerC0210f.w = oTConfiguration2;
                Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC0210f, "newInstance(...)");
                this.l = viewOnClickListenerC0210f;
                OTConfiguration oTConfiguration3 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING);
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c cVar2 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c();
                Bundle bundle4 = new Bundle();
                bundle4.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                cVar2.setArguments(bundle4);
                cVar2.X = oTConfiguration3;
                this.j = cVar2;
                OTConfiguration oTConfiguration4 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG, LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING);
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a aVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a();
                Bundle bundle5 = new Bundle();
                bundle5.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                aVar.setArguments(bundle5);
                aVar.w = oTConfiguration4;
                this.k = aVar;
                c();
                return;
            }
        }
        dismiss();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    public static final void a(u uVar, String str, boolean z, String str2) throws NoWhenBranchMatchedException {
        MutableLiveData<List<com.onetrust.otpublishers.headless.UI.DataModels.j>> mutableLiveData;
        List mutableList;
        com.onetrust.otpublishers.headless.UI.DataModels.l lVar;
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(str2, "vendorMode");
        Intrinsics.checkNotNullParameter(str, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.d;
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
                    mutableLiveData = cVar.l;
                } else {
                    mutableLiveData = null;
                }
            } else if (str2.equals(OTVendorListMode.GENERAL)) {
                mutableLiveData = cVar.n;
            } else {
                mutableLiveData = null;
            }
        } else if (str2.equals(OTVendorListMode.GOOGLE)) {
            mutableLiveData = cVar.m;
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
            mutableLiveData.setValue(mutableList);
        }
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        bVar.e = str2;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = uVar.c;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = uVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = uVar.c;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar2);
        if (z) {
            com.onetrust.otpublishers.headless.UI.viewmodel.c cVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
            cVar2.getClass();
            Intrinsics.checkNotNullParameter(str2, DeepLinkResortHybrid.MODE);
            OTVendorUtils oTVendorUtils = cVar2.e;
            if (oTVendorUtils != null) {
                oTVendorUtils.updateSelectAllButtonStatus(str2);
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        cVar3.getClass();
        Intrinsics.checkNotNullParameter(str2, DeepLinkResortHybrid.MODE);
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB) ? cVar3.e() : Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE) ? StringsKt.equals(OTVendorListMode.GOOGLE, (String) com.onetrust.otpublishers.headless.UI.extensions.i.a(cVar3.h), true) : cVar3.d()) {
            uVar.a().b.c.setChecked(z);
        }
    }

    public final void c() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                u.d(this.f$0);
            }
        });
    }

    public static final void c(u uVar, View view) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        ViewOnClickListenerC0214j viewOnClickListenerC0214j = uVar.h;
        Fragment fragment = null;
        if (viewOnClickListenerC0214j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeListFragment");
            viewOnClickListenerC0214j = null;
        }
        if (viewOnClickListenerC0214j.isAdded()) {
            return;
        }
        viewOnClickListenerC0214j.q = (String) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).h);
        Fragment fragment2 = uVar.h;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeListFragment");
        } else {
            fragment = fragment2;
        }
        fragment.show(uVar.requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void d(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.GENERAL, "newMode");
        cVar.h.setValue(OTVendorListMode.GENERAL);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).h();
        ImageView imageView = iVar.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "filterVendors");
        imageView.setVisibility(0);
        SearchView searchView = iVar.h;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchVendor");
        searchView.setVisibility(0);
        RecyclerView recyclerView = iVar.g;
        RecyclerView.Adapter adapter = this.o;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generalVendorAdapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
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
        a(!((Map) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).k)).isEmpty(), mVar);
    }

    public final void c(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        SearchView searchView = a().b.h;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new c());
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda7
            public final boolean onClose() {
                return u.b(this.f$0);
            }
        });
        SearchView searchView2 = a().b.h;
        com.onetrust.otpublishers.headless.UI.UIProperty.B b2 = mVar.n;
        String str = b2.i;
        if (str != null && str.length() != 0) {
            searchView2.setQueryHint(b2.i);
        }
        String str2 = b2.b;
        if (str2 != null && str2.length() != 0) {
            ((EditText) searchView2.findViewById(androidx.appcompat.R.id.search_src_text)).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.b));
        }
        String str3 = b2.c;
        if (str3 != null && str3.length() != 0) {
            ((EditText) searchView2.findViewById(androidx.appcompat.R.id.search_src_text)).setHintTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.c));
        }
        View viewFindViewById = searchView2.findViewById(androidx.appcompat.R.id.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a((TextView) viewFindViewById);
        View viewFindViewById2 = searchView2.findViewById(androidx.appcompat.R.id.search_src_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = b2.j.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a((TextView) viewFindViewById2, iVar, this.d);
        String str4 = b2.d;
        if (str4 != null && str4.length() != 0) {
            ((ImageView) searchView2.findViewById(androidx.appcompat.R.id.search_mag_icon)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.d), PorterDuff.Mode.SRC_IN);
        }
        String str5 = b2.f;
        if (str5 != null && str5.length() != 0) {
            ((ImageView) searchView2.findViewById(androidx.appcompat.R.id.search_close_btn)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, b2.f), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById3 = searchView2.findViewById(androidx.appcompat.R.id.search_edit_frame);
        viewFindViewById3.setBackgroundResource(R.drawable.ot_search_border);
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
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(viewFindViewById3.getContext())) {
            viewFindViewById3.setLayoutDirection(1);
        }
    }

    public static final void b(u uVar, View view) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.VENDOR_LIST_CONFIRM, OTVendorUtils.CONSENT_TYPE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.VENDOR_LIST_CONFIRM);
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(14);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = uVar.c;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar2.d = OTConsentInteractionType.VENDOR_LIST_CONFIRM;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = uVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = uVar.c;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar2, aVar2);
        uVar.dismiss();
        BottomSheetDialogFragment bottomSheetDialogFragment = uVar.f;
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.a(1);
        }
        ((Map) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).j)).clear();
    }

    public static final boolean b(u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        int i2 = com.onetrust.otpublishers.headless.UI.viewmodel.c.o;
        cVar.getClass();
        Intrinsics.checkNotNullParameter("", "newSearchQuery");
        cVar.c = "";
        cVar.h();
        return false;
    }

    public final boolean b(String str, String str2) {
        if (Intrinsics.areEqual(str, OTVendorListMode.IAB)) {
            Fragment fragment = null;
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c cVar = this.j;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
                    cVar = null;
                }
                if (!cVar.isAdded() && getActivity() != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c cVar2 = this.j;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
                        cVar2 = null;
                    }
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
                    if (oTPublishersHeadlessSDK != null) {
                        cVar2.getClass();
                        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                        cVar2.z = oTPublishersHeadlessSDK;
                    }
                    cVar2.a0 = this.c;
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).f;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                        aVar = null;
                    }
                    cVar2.d0 = aVar;
                    cVar2.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("vendorId", str2)}));
                    cVar2.P = new K(this);
                    Fragment fragment2 = this.j;
                    if (fragment2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cmpVendorsDetailsFragment");
                    } else {
                        fragment = fragment2;
                    }
                    fragment.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                }
                return true;
            }
            L l = this.i;
            if (l == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsDetailsFragment");
                l = null;
            }
            if (l.isAdded() || getActivity() == null) {
                return true;
            }
            L l2 = this.i;
            if (l2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsDetailsFragment");
                l2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
            if (oTPublishersHeadlessSDK2 != null) {
                l2.A = oTPublishersHeadlessSDK2;
            }
            l2.c0 = this.c;
            l2.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("vendorId", str2)}));
            l2.Q = new L.b() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda5
                @Override // com.onetrust.otpublishers.headless.UI.fragment.L.b
                public final void a() {
                    u.c(this.f$0);
                }
            };
            Fragment fragment3 = this.i;
            if (fragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsDetailsFragment");
            } else {
                fragment = fragment3;
            }
            fragment.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        }
        return false;
    }

    public final void b(final com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        final com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        iVar.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                u.a(this.f$0, mVar, compoundButton, z);
            }
        });
        iVar.d.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u.a(this.f$0, view);
            }
        });
        iVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u.b(this.f$0, view);
            }
        });
        iVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u.a(this.f$0, iVar, view);
            }
        });
        iVar.e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u.c(this.f$0, view);
            }
        });
    }

    public final void b() {
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue();
        cVar.getClass();
        Intrinsics.checkNotNullParameter(OTVendorListMode.GOOGLE, "newMode");
        cVar.h.setValue(OTVendorListMode.GOOGLE);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).h();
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
        RecyclerView.Adapter adapter = this.n;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorAdapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
    }

    public static final void a(u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).h();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0082  */
    public static final void a(u uVar, Map map) {
        com.onetrust.otpublishers.headless.UI.UIProperty.A aC;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarB;
        String strB;
        com.onetrust.otpublishers.headless.UI.UIProperty.A aC2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.A aC3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarB3;
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).a((Map<String, String>) map);
        uVar.a(!map.isEmpty(), (com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).c()));
        String strA = null;
        if (map.isEmpty()) {
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).c().getValue();
            if (mVar == null || (aC3 = mVar.c()) == null || (hVarB3 = aC3.b()) == null) {
                strB = null;
            } else {
                strB = hVarB3.c();
            }
        } else {
            com.onetrust.otpublishers.headless.UI.DataModels.m mVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).c().getValue();
            if (mVar2 == null || (aC = mVar2.c()) == null || (hVarB = aC.b()) == null) {
                strB = null;
            } else {
                strB = hVarB.b();
            }
        }
        ImageView imageView = uVar.a().b.e;
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).c().getValue();
        if (mVar3 != null && (aC2 = mVar3.c()) != null && (hVarB2 = aC2.b()) != null) {
            strA = hVarB2.a();
        }
        imageView.setContentDescription(strB + " " + strA);
    }

    public final void a(String str, String str2) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        Fragment fragmentB = null;
        if (Intrinsics.areEqual(str2, OTVendorListMode.IAB)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
            if ((oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorDetails(str2, str) : null) == null && (oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
        }
        if (b(str2, str)) {
            return;
        }
        if (Intrinsics.areEqual(str2, OTVendorListMode.GENERAL)) {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a aVar = this.k;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
                    aVar = null;
                }
                if (aVar.isAdded() || getActivity() == null) {
                    return;
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a aVar2 = this.k;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
                    aVar2 = null;
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
                if (oTPublishersHeadlessSDK3 != null) {
                    aVar2.getClass();
                    Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK3, "otPublishersHeadlessSDK");
                    aVar2.j = oTPublishersHeadlessSDK3;
                }
                aVar2.z = this.c;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).f;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                    aVar3 = null;
                }
                aVar2.a = aVar3;
                aVar2.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("vendorId", str)}));
                J j = new J(this);
                Intrinsics.checkNotNullParameter(j, "backClickListener");
                aVar2.q = j;
                Fragment fragment = this.k;
                if (fragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cmpGeneralVendorsDetailsFragment");
                } else {
                    fragmentB = fragment;
                }
                fragmentB.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragmentB), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
                return;
            }
            ViewOnClickListenerC0210f viewOnClickListenerC0210f = this.l;
            if (viewOnClickListenerC0210f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsGeneralDetailsFragment");
                viewOnClickListenerC0210f = null;
            }
            if (viewOnClickListenerC0210f.isAdded() || getActivity() == null) {
                return;
            }
            ViewOnClickListenerC0210f viewOnClickListenerC0210f2 = this.l;
            if (viewOnClickListenerC0210f2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsGeneralDetailsFragment");
                viewOnClickListenerC0210f2 = null;
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
            if (oTPublishersHeadlessSDK4 != null) {
                viewOnClickListenerC0210f2.i = oTPublishersHeadlessSDK4;
            }
            viewOnClickListenerC0210f2.B = this.c;
            viewOnClickListenerC0210f2.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("vendorId", str)}));
            viewOnClickListenerC0210f2.p = new ViewOnClickListenerC0210f.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda2
                @Override // com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0210f.a
                public final void a() {
                    u.a(this.f$0);
                }
            };
            Fragment fragment2 = this.l;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsGeneralDetailsFragment");
                fragment2 = null;
            }
            fragment2.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment2), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        }
        if (Intrinsics.areEqual(str2, OTVendorListMode.GOOGLE)) {
            CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
            Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "build(...)");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
            JSONObject vendorDetails = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorDetails(str2, str) : null;
            fragmentB = vendorDetails != null ? com.onetrust.otpublishers.headless.UI.extensions.h.b("policyUrl", vendorDetails) : null;
            if (fragmentB == null || fragmentB.length() == 0) {
                return;
            }
            Uri uri = Uri.parse(fragmentB);
            Context context = getContext();
            if (context != null) {
                customTabsIntentBuild.launchUrl(context, uri);
            }
        }
    }

    public static final void a(u uVar, com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        com.onetrust.otpublishers.headless.databinding.i iVar = uVar.a().b;
        iVar.c.setContentDescription(mVar.r);
        iVar.c.setChecked(true);
        com.onetrust.otpublishers.headless.databinding.i iVar2 = uVar.a().b;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
        Context contextRequireContext = uVar.requireContext();
        SwitchCompat switchCompat = iVar2.c;
        String str = mVar.f;
        String str2 = mVar.g;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, switchCompat, str, str2);
        C0202c c0202c = mVar.i;
        Button button = iVar.k;
        Intrinsics.checkNotNullExpressionValue(button, "vendorsConfirmChoicesBtn");
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        String str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.i.a(cVar.g)).i.b;
        String str4 = null;
        if (str3 == null || str3.length() == 0) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.i.a(cVar.g)).t;
        }
        String str5 = mVar.j;
        OTConfiguration oTConfiguration = uVar.d;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(c0202c, "buttonProperty");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = c0202c.a;
        Intrinsics.checkNotNullExpressionValue(iVar3, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.a.a(button, iVar3, oTConfiguration);
        button.setText(c0202c.g);
        com.onetrust.otpublishers.headless.UI.extensions.m.d(button, iVar3.b);
        String str6 = c0202c.c;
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
        com.onetrust.otpublishers.headless.UI.Helper.n.a(button.getContext(), button, c0202c, str3, c0202c.d);
        iVar.d.setColorFilter(Color.parseColor(mVar.s), PorterDuff.Mode.SRC_IN);
        iVar.d.setContentDescription(mVar.b.z.b());
    }

    public static final void a(u uVar, com.onetrust.otpublishers.headless.UI.DataModels.m mVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        Intrinsics.checkNotNullParameter(mVar, "$vendorListData");
        OTLogger.a("OneTrust", "onCreateViewSetOnCheckedChangeListener " + z);
        com.onetrust.otpublishers.headless.databinding.i iVar = uVar.a().b;
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
            Context contextRequireContext = uVar.requireContext();
            SwitchCompat switchCompat = iVar.c;
            String str = mVar.f;
            String str2 = mVar.g;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = uVar.e;
        Context contextRequireContext2 = uVar.requireContext();
        SwitchCompat switchCompat2 = iVar.c;
        String str3 = mVar.f;
        String str4 = mVar.h;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext2, switchCompat2, str3, str4);
    }

    public static final void a(u uVar, com.onetrust.otpublishers.headless.databinding.i iVar, View view) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        Intrinsics.checkNotNullParameter(iVar, "$this_with");
        boolean zIsChecked = iVar.c.isChecked();
        com.onetrust.otpublishers.headless.UI.viewmodel.c cVar = (com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateAllVendorsConsentLocal((String) com.onetrust.otpublishers.headless.UI.extensions.i.a(cVar.h), zIsChecked);
        }
        cVar.h();
    }

    public static final void a(u uVar, View view) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = uVar.c;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        uVar.dismiss();
        BottomSheetDialogFragment bottomSheetDialogFragment = uVar.f;
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.a(3);
        }
        ((Map) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).j)).clear();
    }

    public final void a(boolean z, com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        String str;
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        if (z) {
            str = mVar.c;
        } else {
            str = mVar.d;
        }
        if (str == null) {
            return;
        }
        iVar.e.getDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
    }

    public final void a(com.onetrust.otpublishers.headless.UI.DataModels.m mVar) {
        String strC;
        com.onetrust.otpublishers.headless.databinding.i iVar = a().b;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarB = mVar.c().b();
        Intrinsics.checkNotNullExpressionValue(hVarB, "getFilterIconProperty(...)");
        if ((((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).g() && ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).e()) || (((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).f() && ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d())) {
            Drawable drawable = iVar.e.getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            com.onetrust.otpublishers.headless.UI.extensions.c.a(drawable, mVar.a());
            a(true, mVar);
            OTLogger.a("VendorsList", "selectedFilterMap = " + ((Map) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).b())).size());
            strC = hVarB.b();
        } else {
            a(false, mVar);
            strC = hVarB.c();
        }
        Intrinsics.checkNotNull(strC);
        iVar.e.setContentDescription(strC + "  " + hVarB.a());
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVarB = mVar.b();
        String strU = uVarB != null ? uVarB.u() : null;
        if (strU == null || strU.length() == 0) {
            return;
        }
        ImageView imageView = iVar.e;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVarB2 = mVar.b();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(uVarB2 != null ? uVarB2.u() : null, imageView);
    }

    public final void a(Map<String, String> map) {
        OTConfiguration oTConfiguration = this.d;
        String str = (String) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).h);
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2 = ((com.onetrust.otpublishers.headless.UI.DataModels.m) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).g)).b;
        ViewOnClickListenerC0214j viewOnClickListenerC0214j = new ViewOnClickListenerC0214j();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        viewOnClickListenerC0214j.setArguments(bundle);
        viewOnClickListenerC0214j.l = map;
        viewOnClickListenerC0214j.k = map;
        viewOnClickListenerC0214j.n = oTConfiguration;
        viewOnClickListenerC0214j.q = str;
        viewOnClickListenerC0214j.m = a2;
        Intrinsics.checkNotNullExpressionValue(viewOnClickListenerC0214j, "newInstance(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.c) this.b.getValue()).d;
        if (oTPublishersHeadlessSDK != null) {
            viewOnClickListenerC0214j.i = oTPublishersHeadlessSDK;
        }
        viewOnClickListenerC0214j.j = new ViewOnClickListenerC0214j.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda6
            @Override // com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0214j.a
            public final void a(Map map2) {
                u.a(this.f$0, map2);
            }
        };
        this.h = viewOnClickListenerC0214j;
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar) {
        this.f = eVar;
    }

    public static final void a(final u uVar, DialogInterface dialogInterface) {
        com.onetrust.otpublishers.headless.UI.UIProperty.v vVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
        FragmentActivity fragmentActivityRequireActivity = uVar.requireActivity();
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(fragmentActivityRequireActivity, bottomSheetDialog);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.UI.DataModels.m mVar = (com.onetrust.otpublishers.headless.UI.DataModels.m) ((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).g.getValue();
        if (mVar != null && (vVar = mVar.u) != null && (c2 = vVar.a) != null) {
            bottomSheetDialog.setTitle(c2.e);
        }
        bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i2, KeyEvent keyEvent) {
                return u.a(this.f$0, dialogInterface2, i2, keyEvent);
            }
        });
    }

    public static final boolean a(u uVar, DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(uVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i2 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = uVar.e;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(13);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = uVar.c;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        uVar.dismiss();
        BottomSheetDialogFragment bottomSheetDialogFragment = uVar.f;
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.a(3);
        }
        ((Map) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.c) uVar.b.getValue()).j)).clear();
        return true;
    }
}
