package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/n;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTSDKListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTSDKListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,627:1\n106#2,15:628\n1#3:643\n262#4,2:644\n262#4,2:646\n*S KotlinDebug\n*F\n+ 1 OTSDKListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTSDKListFragment\n*L\n66#1:628,15\n428#1:644,2\n429#1:646,2\n*E\n"})
public final class n extends BottomSheetDialogFragment {
    public static final /* synthetic */ int $r8$clinit = 0;
    public com.onetrust.otpublishers.headless.databinding.b a;
    public final Lazy b;
    public OTPublishersHeadlessSDK c;
    public OTConfiguration d;
    public final com.onetrust.otpublishers.headless.cmp.ui.helper.l e;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.i f;
    public BottomSheetDialog g;
    public u h;
    public final ArrayList i;

    public static final class a implements SearchView.OnQueryTextListener {
        public a() {
        }

        public final boolean onQueryTextChange(String str) {
            Intrinsics.checkNotNullParameter(str, "newText");
            if (str.length() != 0) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) n.this.b.getValue();
                bVar.getClass();
                Intrinsics.checkNotNullParameter(str, "query");
                bVar.i = str;
                bVar.b();
                return false;
            }
            n nVar = n.this;
            int i = n.$r8$clinit;
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar2 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue();
            bVar2.getClass();
            Intrinsics.checkNotNullParameter("", "query");
            bVar2.i = "";
            bVar2.b();
            return false;
        }

        public final boolean onQueryTextSubmit(String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) n.this.b.getValue();
            bVar.getClass();
            Intrinsics.checkNotNullParameter(str, "query");
            bVar.i = str;
            bVar.b();
            return false;
        }
    }

    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Lambda a;

        public b(Function1 function1) {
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
    public static final class c extends Lambda implements Function0<Fragment> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            return n.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class d extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.a = cVar;
        }

        public final Object invoke() {
            return n.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<ViewModelStore> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        public final Object invoke() {
            return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.a).getViewModelStore();
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<CreationExtras> {
        public final /* synthetic */ Lazy a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.a = lazy;
        }

        public final Object invoke() {
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2 = hasDefaultViewModelProviderFactory instanceof HasDefaultViewModelProviderFactory ? hasDefaultViewModelProviderFactory : null;
            return hasDefaultViewModelProviderFactory2 != null ? hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        public final Object invoke() {
            Application application = n.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b.a(application);
        }
    }

    public n() {
        g gVar = new g();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new d(new c()));
        this.b = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b.class), new e(lazy), new f(lazy), gVar);
        this.e = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        this.i = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    public static final void a(n nVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.databinding.b bVar = nVar.a;
        Intrinsics.checkNotNull(bVar);
        CoordinatorLayout coordinatorLayout = bVar.c;
        Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "parentSdkList");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(coordinatorLayout, jVar.c);
        RelativeLayout relativeLayout = bVar.b.h;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "sdkParentLayout");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(relativeLayout, jVar.c);
        TextView textView = bVar.b.e;
        Intrinsics.checkNotNullExpressionValue(textView, "sdkAllowAllTitle");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView, jVar.n, null, null, true, 6);
        TextView textView2 = bVar.b.e;
        Intrinsics.checkNotNullExpressionValue(textView2, "sdkAllowAllTitle");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = jVar.k.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(textView2, iVar, nVar.d);
        boolean zIsChecked = bVar.b.f.isChecked();
        com.onetrust.otpublishers.headless.databinding.b bVar2 = nVar.a;
        Intrinsics.checkNotNull(bVar2);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar2.b;
        if (zIsChecked) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = nVar.e;
            Context contextRequireContext = nVar.requireContext();
            SwitchCompat switchCompat = gVar.f;
            String str = jVar.i;
            String str2 = jVar.g;
            lVar2.getClass();
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, str, str2);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar3 = nVar.e;
            Context contextRequireContext2 = nVar.requireContext();
            SwitchCompat switchCompat2 = gVar.f;
            String str3 = jVar.i;
            String str4 = jVar.h;
            lVar3.getClass();
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat2, str3, str4);
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar3 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue();
        if (Boolean.parseBoolean(bVar3.d)) {
            boolean zC = !bVar3.a(bVar3.a()) || bVar3.d();
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                zC = nVar.c();
            }
            nVar.a(zC);
        } else {
            nVar.a(false);
        }
        com.onetrust.otpublishers.headless.databinding.b bVar4 = nVar.a;
        Intrinsics.checkNotNull(bVar4);
        com.onetrust.otpublishers.headless.databinding.g gVar2 = bVar4.b;
        String str5 = jVar.c;
        if (str5 != null && str5.length() != 0) {
            gVar2.i.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, jVar.c));
        }
        String str6 = jVar.k.c;
        String str7 = null;
        if (str6 != null) {
            Intrinsics.checkNotNull(str6);
            if (str6.length() <= 0) {
                str6 = null;
            }
            if (str6 == null) {
                str6 = "#E8E8E8";
            }
        } else {
            str6 = "#E8E8E8";
        }
        gVar2.g.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str6));
        TextView textView3 = gVar2.g;
        Intrinsics.checkNotNullExpressionValue(textView3, "sdkListPageTitle");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.n.a(textView3, jVar.c);
        ViewCompat.setAccessibilityHeading(gVar2.g, true);
        gVar2.b.setContentDescription(jVar.o.s.b());
        ImageView imageView = gVar2.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "backFromSdklist");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(imageView, jVar.o.s.a);
        nVar.a((Boolean) null);
        nVar.b();
        nVar.b(jVar);
        TextView textView4 = bVar.b.g;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = jVar.p;
        if (uVar != null && (lVar = uVar.S) != null && (c2 = lVar.a) != null) {
            str7 = c2.e;
        }
        textView4.setText(str7);
    }

    public final void b(boolean z) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        ImageView imageView = bVar.b.c;
        if (((com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).q.getValue()) == null) {
            return;
        }
        String str = z ? ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).q)).d : ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).q)).e;
        Intrinsics.checkNotNull(imageView);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(imageView, str);
    }

    public final boolean c() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("OT_GROUP_ID_LIST") : null;
        OTLogger.a("OTSDKListFragment", "getAllowAllVisibility group " + string);
        if (string == null || string.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default(StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), new String[]{","}, false, 0, 6, (Object) null);
        this.i.clear();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            String string2 = StringsKt.trim((String) it.next()).toString();
            if (string2.length() > 0) {
                this.i.add(string2);
            }
        }
        OTLogger.a("OTSDKListFragment", "Extracted group IDs: " + this.i);
        Iterator it2 = this.i.iterator();
        while (it2.hasNext()) {
            if (!((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).a((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        final com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        gVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.a(this.f$0, view);
            }
        });
        gVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.b(this.f$0, view);
            }
        });
        gVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.a(this.f$0, gVar, view);
            }
        });
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                n.b(this.f$0);
            }
        });
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.e;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        BottomSheetDialog bottomSheetDialog = this.g;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(fragmentActivityRequireActivity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).a(getArguments());
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                n.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerViewFindChildViewById;
        SwitchCompat switchCompatFindChildViewById;
        SearchView searchViewFindChildViewById;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.e;
        Context contextRequireContext = requireContext();
        int i = R$layout.fragment_ot_sdk_list;
        lVar.getClass();
        CoordinatorLayout coordinatorLayoutA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, layoutInflater, viewGroup, i);
        int i2 = R$id.main_layout;
        View viewFindChildViewById = ViewBindings.findChildViewById(coordinatorLayoutA, i2);
        if (viewFindChildViewById == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayoutA.getResources().getResourceName(i2)));
        }
        int i3 = R$id.back_from_sdklist;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
        if (imageView != null) {
            i3 = R$id.filter_sdk;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
            if (imageView2 != null && (recyclerViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById, (i3 = R$id.rv_sdk_list))) != null) {
                i3 = R$id.sdk_allow_all_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
                if (textView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById, (i3 = R$id.sdk_allow_all_toggle))) != null) {
                    i3 = R$id.sdk_list_allow_all_layout;
                    if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i3)) != null) {
                        i3 = R$id.sdk_list_page_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
                        if (textView2 != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) viewFindChildViewById;
                            i3 = R$id.sdk_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
                            if (textView3 != null && (searchViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById, (i3 = R$id.search_sdk))) != null) {
                                i3 = R$id.view2;
                                if (ViewBindings.findChildViewById(viewFindChildViewById, i3) != null) {
                                    i3 = R$id.view3;
                                    if (ViewBindings.findChildViewById(viewFindChildViewById, i3) != null) {
                                        CoordinatorLayout coordinatorLayout = coordinatorLayoutA;
                                        com.onetrust.otpublishers.headless.databinding.b bVar = new com.onetrust.otpublishers.headless.databinding.b(coordinatorLayout, new com.onetrust.otpublishers.headless.databinding.g(relativeLayout, imageView, imageView2, recyclerViewFindChildViewById, textView, switchCompatFindChildViewById, textView2, relativeLayout, textView3, searchViewFindChildViewById), coordinatorLayout);
                                        this.a = bVar;
                                        Intrinsics.checkNotNull(bVar);
                                        Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "getRoot(...)");
                                        return coordinatorLayout;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i3)));
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.a = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.scrollToPosition(0);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x011c  */
    /* JADX WARN: Code duplicated, block: B:43:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x012d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0133  */
    /* JADX WARN: Code duplicated, block: B:48:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0161  */
    /* JADX WARN: Code duplicated, block: B:50:0x0169  */
    /* JADX WARN: Code duplicated, block: B:53:0x017c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0199  */
    /* JADX WARN: Code duplicated, block: B:58:0x019f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9  */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x017c, please report this as an issue */
    public final void onViewCreated(View view, Bundle bundle) {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        String string;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y yVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        Application application;
        SharedPreferences sharedPreferences;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        boolean z3;
        String string2;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (bundle != null && bundle.containsKey("NAV_FROM_PCDETAILS")) {
            ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).c = bundle.getInt("NAV_FROM_PCDETAILS") == 1;
            bundle.remove("NAV_FROM_PCDETAILS");
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.d);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a("OTSDKListFragment", getContext(), view);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue();
        if (this.c == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            this.c = new OTPublishersHeadlessSDK(context);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.c;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        bVar.getClass();
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        bVar.b = oTPublishersHeadlessSDK;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONObject();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e eVar3 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e();
        if (bVar.b != null) {
            Application application2 = bVar.getApplication();
            SharedPreferences sharedPreferences2 = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z4) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences2, string3);
                    z = true;
                }
                gVar = null;
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences2 = aVar;
                } else if (z) {
                    sharedPreferences2 = gVar;
                }
                string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                    if (string != null) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = null;
                    }
                    Intrinsics.checkNotNull(jSONObject);
                    objectRef.element = jSONObject;
                    yVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(bVar.getApplication());
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = yVar.a(iA, bVar.getApplication(), (JSONObject) objectRef.element);
                    bVar.s = fVarA;
                    uVar = fVarA.k;
                    application = bVar.getApplication();
                    sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (z2) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string4);
                            gVar2 = null;
                        }
                        z3 = true;
                        if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                            sharedPreferences = aVar2;
                        } else if (z3) {
                            sharedPreferences = gVar2;
                        }
                        string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                        if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                            if (string2 != null) {
                                jSONObject2 = new JSONObject(string2);
                            } else {
                                jSONObject2 = null;
                            }
                            Intrinsics.checkNotNull(jSONObject2);
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA = yVar.a(iA, (JSONObject) objectRef.element);
                            Intrinsics.checkNotNull(wVarA);
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a3 = yVar.a(iA, (JSONObject) objectRef.element, jSONObject2);
                            Intrinsics.checkNotNull(a3);
                            eVar3 = eVar3;
                            eVar3.a(uVar, a3, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                            wVar = wVarA;
                            a2 = a3;
                        }
                    } else {
                        string = string;
                    }
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z3 = true;
                    } else {
                        aVar2 = null;
                        gVar2 = null;
                        z3 = false;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences = gVar2;
                        }
                    } else if (z3) {
                        sharedPreferences = gVar2;
                    }
                    string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                        if (string2 != null) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        Intrinsics.checkNotNull(jSONObject2);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA2 = yVar.a(iA, (JSONObject) objectRef.element);
                        Intrinsics.checkNotNull(wVarA2);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a4 = yVar.a(iA, (JSONObject) objectRef.element, jSONObject2);
                        Intrinsics.checkNotNull(a4);
                        eVar3 = eVar3;
                        eVar3.a(uVar, a4, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                        wVar = wVarA2;
                        a2 = a4;
                    }
                }
                dismiss();
                return;
            }
            eVar3 = eVar3;
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(application2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                z = false;
                gVar = null;
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z) {
                    sharedPreferences2 = gVar;
                }
            } else if (z) {
                sharedPreferences2 = gVar;
            }
            string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                if (string != null) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
                Intrinsics.checkNotNull(jSONObject);
                objectRef.element = jSONObject;
                yVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(bVar.getApplication());
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA2 = yVar.a(iA, bVar.getApplication(), (JSONObject) objectRef.element);
                bVar.s = fVarA2;
                uVar = fVarA2.k;
                application = bVar.getApplication();
                sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (z2) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application, sharedPreferences, string5);
                        gVar2 = null;
                    }
                    z3 = true;
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z3) {
                            sharedPreferences = gVar2;
                        }
                    } else if (z3) {
                        sharedPreferences = gVar2;
                    }
                    string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                        if (string2 != null) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        Intrinsics.checkNotNull(jSONObject2);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA3 = yVar.a(iA, (JSONObject) objectRef.element);
                        Intrinsics.checkNotNull(wVarA3);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a5 = yVar.a(iA, (JSONObject) objectRef.element, jSONObject2);
                        Intrinsics.checkNotNull(a5);
                        eVar3 = eVar3;
                        eVar3.a(uVar, a5, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                        wVar = wVarA3;
                        a2 = a5;
                    }
                } else {
                    string = string;
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z3 = true;
                } else {
                    aVar2 = null;
                    gVar2 = null;
                    z3 = false;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z3) {
                        sharedPreferences = gVar2;
                    }
                } else if (z3) {
                    sharedPreferences = gVar2;
                }
                string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                    if (string2 != null) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    Intrinsics.checkNotNull(jSONObject2);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA4 = yVar.a(iA, (JSONObject) objectRef.element);
                    Intrinsics.checkNotNull(wVarA4);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a6 = yVar.a(iA, (JSONObject) objectRef.element, jSONObject2);
                    Intrinsics.checkNotNull(a6);
                    eVar3 = eVar3;
                    eVar3.a(uVar, a6, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                    wVar = wVarA4;
                    a2 = a6;
                }
            }
            dismiss();
            return;
        }
        JSONObject jSONObject3 = (JSONObject) objectRef.element;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.a aVar3 = new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.a(iA);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = bVar.s;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = fVar != null ? fVar.k : null;
        Intrinsics.checkNotNullParameter(jSONObject3, "pcData");
        Intrinsics.checkNotNullParameter(aVar3, "otDataConfigUtils");
        Intrinsics.checkNotNullParameter(wVar, "otSdkListUIProperty");
        Intrinsics.checkNotNullParameter(eVar3, "vlDataConfig");
        MutableLiveData<com.onetrust.otpublishers.headless.cmp.ui.datamodels.j> mutableLiveData = bVar.q;
        boolean zA = !com.onetrust.otpublishers.headless.cmp.h.a ? com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a("PCShowCookieDescription", jSONObject3) : true;
        String str = wVar.e;
        if (str == null || str.length() == 0) {
            strA = null;
        } else {
            String str2 = wVar.e;
            Intrinsics.checkNotNull(str2);
            strA = aVar3.a(str2, com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject3, "PcTextColor", ""), "#696969", "#FFFFFF");
        }
        String str3 = wVar.a;
        if (str3 == null || str3.length() == 0) {
            strA2 = null;
        } else {
            String str4 = wVar.a;
            Intrinsics.checkNotNull(str4);
            strA2 = aVar3.a(str4, com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject3, "PcBackgroundColor", ""), "#696969", "#FFFFFF");
        }
        String str5 = wVar.c;
        if (str5 == null || str5.length() == 0) {
            strA3 = null;
        } else {
            String str6 = wVar.c;
            Intrinsics.checkNotNull(str6);
            strA3 = aVar3.a(str6, com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject3, "PcButtonColor", ""), "#6CC04A", "#80BE5A");
        }
        String str7 = wVar.d;
        if (str7 == null || str7.length() == 0) {
            strA4 = null;
        } else {
            String str8 = wVar.d;
            Intrinsics.checkNotNull(str8);
            strA4 = aVar3.a(str8, com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject3, "PcTextColor", ""), "#696969", "#FFFFFF");
        }
        String str9 = wVar.b;
        if (str9 == null || com.onetrust.otpublishers.headless.Internal.d.a(str9)) {
            str9 = "#E8E8E8";
        }
        String str10 = str9;
        String str11 = a2.c;
        String str12 = a2.d;
        String str13 = a2.e;
        String strA5 = com.onetrust.otpublishers.headless.cmp.ui.extensions.h.a(jSONObject3, "BConsentText", "");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cA = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e.a(jSONObject3, wVar.k, "Name", true);
        Intrinsics.checkNotNullExpressionValue(cA, "getTextProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cA2 = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e.a(jSONObject3, wVar.l, "Description", true);
        Intrinsics.checkNotNullExpressionValue(cA2, "getTextProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B bA = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e.a(wVar.n, wVar.a);
        Intrinsics.checkNotNullExpressionValue(bA, "getSearchBarProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cA3 = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.e.a(jSONObject3, wVar.m, "PCenterAllowAllConsentText", false);
        Intrinsics.checkNotNullExpressionValue(cA3, "getTextProperty(...)");
        mutableLiveData.setValue(new com.onetrust.otpublishers.headless.cmp.ui.datamodels.j(zA, strA, strA2, strA3, strA4, str10, str11, str12, str13, strA5, cA, cA2, bA, cA3, wVar, uVar2));
        bVar.b();
        bVar.o.observe(getViewLifecycleOwner(), new b(new q(this)));
        bVar.q.observe(getViewLifecycleOwner(), new b(new r(this)));
        bVar.p.observe(getViewLifecycleOwner(), new b(new s(this)));
        bVar.r.observe(getViewLifecycleOwner(), new b(new t(this)));
        d();
        com.onetrust.otpublishers.headless.databinding.b bVar2 = this.a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.b.d.setLayoutManager(new LinearLayoutManager(requireContext()));
        e();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putInt("NAV_FROM_PCDETAILS", !((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).g ? 1 : 0);
        super/*androidx.fragment.app.DialogFragment*/.onSaveInstanceState(bundle);
    }

    public final void b() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new a());
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda6
            public final boolean onClose() {
                return n.a(this.f$0);
            }
        });
    }

    public final void b(com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        String strH = jVar.d().h();
        if (strH != null && strH.length() != 0) {
            searchView.setQueryHint(jVar.d().h());
        }
        EditText editText = (EditText) searchView.findViewById(R.id.search_src_text);
        String strK = jVar.d().k();
        if (strK != null && strK.length() != 0) {
            editText.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, jVar.d().k()));
        }
        String strI = jVar.d().i();
        if (strI != null && strI.length() != 0) {
            editText.setHintTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, jVar.d().i()));
        }
        OTLogger.a("OTSDKListFragment", "font " + jVar.d().j());
        Intrinsics.checkNotNull(editText);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVarA = jVar.d().j().a();
        Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(editText, iVarA, this.d);
        com.onetrust.otpublishers.headless.cmp.ui.extensions.m.a(editText);
        String strG = jVar.d().g();
        if (strG != null && strG.length() != 0) {
            ((ImageView) searchView.findViewById(R.id.search_mag_icon)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, jVar.d().g()), PorterDuff.Mode.SRC_IN);
        }
        String strE = jVar.d().e();
        if (strE != null && strE.length() != 0) {
            ((ImageView) searchView.findViewById(R.id.search_close_btn)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, jVar.d().e()), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById = searchView.findViewById(R.id.search_edit_frame);
        viewFindViewById.setBackgroundResource(R$drawable.ot_search_border);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B bD = jVar.d();
        String strD = bD.d();
        String str = null;
        if (strD == null || strD.length() == 0) {
            strD = null;
        }
        if (strD == null) {
            strD = "0";
        }
        Intrinsics.checkNotNull(strD);
        String strB = bD.b();
        if (strB == null || strB.length() == 0) {
            strB = null;
        }
        if (strB == null) {
            strB = jVar.a();
        }
        String strA = bD.a();
        if (strA == null || strA.length() == 0) {
            strA = null;
        }
        if (strA == null) {
            strA = "#2D6B6767";
        }
        Intrinsics.checkNotNull(strA);
        String strC = bD.c();
        if (strC != null && strC.length() != 0) {
            str = strC;
        }
        if (str == null) {
            str = "20";
        }
        Intrinsics.checkNotNull(str);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(strD), com.onetrust.otpublishers.headless.cmp.ui.b.a(0, strB));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, strA));
        gradientDrawable.setCornerRadius(Float.parseFloat(str));
        viewFindViewById.setBackground(gradientDrawable);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(viewFindViewById.getContext())) {
            viewFindViewById.setLayoutDirection(1);
        }
    }

    public final void a(final com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SwitchCompat switchCompat = bVar.b.f;
        switchCompat.setContentDescription(jVar.j);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                n.a(this.f$0, jVar, compoundButton, z);
            }
        });
    }

    public static final void a(n nVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(jVar, "$sdkListData");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        com.onetrust.otpublishers.headless.databinding.b bVar = nVar.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        if (z) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = nVar.e;
            Context contextRequireContext = nVar.requireContext();
            SwitchCompat switchCompat = gVar.f;
            String str = jVar.i;
            String str2 = jVar.g;
            lVar.getClass();
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar2 = nVar.e;
        Context contextRequireContext2 = nVar.requireContext();
        SwitchCompat switchCompat2 = gVar.f;
        String str3 = jVar.i;
        String str4 = jVar.h;
        lVar2.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat2, str3, str4);
    }

    public static final void b(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        com.onetrust.otpublishers.headless.databinding.b bVar = nVar.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.j.setQuery(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).i, true);
    }

    public static final void b(n nVar, View view) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Fragment fragment = nVar.h;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
            fragment = null;
        }
        if (fragment.isAdded()) {
            return;
        }
        Fragment fragment3 = nVar.h;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            fragment2 = fragment3;
        }
        fragment2.show(nVar.requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment2), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void a(boolean z) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        SwitchCompat switchCompat = gVar.f;
        Intrinsics.checkNotNullExpressionValue(switchCompat, "sdkAllowAllToggle");
        switchCompat.setVisibility(z ? 0 : 8);
        TextView textView = gVar.e;
        Intrinsics.checkNotNullExpressionValue(textView, "sdkAllowAllTitle");
        textView.setVisibility(z ? 0 : 8);
    }

    public final void a(Boolean bool) {
        String strC;
        String strC2;
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVarA = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).c())).c().a();
        Intrinsics.checkNotNullExpressionValue(hVarA, "getFilterIconProperty(...)");
        if (bool != null) {
            b(bool.booleanValue());
            if (bool.booleanValue()) {
                strC2 = hVarA.b();
            } else {
                strC2 = hVarA.c();
            }
            Intrinsics.checkNotNull(strC2);
            gVar.c.setContentDescription(strC2 + " " + hVarA.a());
            return;
        }
        b(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).e());
        if (((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).e()) {
            strC = hVarA.b();
        } else {
            strC = hVarA.c();
        }
        Intrinsics.checkNotNull(strC);
        gVar.c.setContentDescription(strC + " " + hVarA.a());
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).c())).b();
        String strV = uVarB != null ? uVarB.v() : null;
        if (strV == null || strV.length() == 0) {
            return;
        }
        ImageView imageView = gVar.c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB2 = ((com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).c())).b();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(imageView, uVarB2 != null ? uVarB2.v() : null);
    }

    public static final boolean a(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter("", "query");
        bVar.i = "";
        bVar.b();
        return false;
    }

    public static final void a(n nVar, List list, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(list, "selectedCategories");
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(list, "selectedList");
        bVar.o.setValue(list);
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).g = z;
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).b();
        nVar.a(Boolean.valueOf(!z));
        boolean zD = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).d();
        if (Boolean.parseBoolean(((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).d)) {
            nVar.a(zD);
        } else {
            nVar.a(false);
        }
    }

    public static final void a(n nVar, View view) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        nVar.a();
    }

    public static final void a(n nVar, com.onetrust.otpublishers.headless.databinding.g gVar, View view) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(gVar, "$this_with");
        boolean zIsChecked = gVar.f.isChecked();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue();
        bVar.l.clear();
        bVar.m.clear();
        Object objA = com.onetrust.otpublishers.headless.cmp.ui.extensions.i.a(bVar.p);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        for (com.onetrust.otpublishers.headless.cmp.ui.datamodels.h hVar : (Iterable) objA) {
            bVar.l.add(hVar.a);
            String strA = bVar.j.a(hVar.a);
            if (strA != null) {
                LinkedHashMap linkedHashMap = bVar.m;
                Intrinsics.checkNotNull(strA);
                linkedHashMap.put(strA, bVar.l);
            }
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.b;
        if (oTPublishersHeadlessSDK != null) {
            ArrayList arrayList = bVar.l;
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            oTPublishersHeadlessSDK.updateAllSDKConsentStatus(jSONArray, zIsChecked);
        }
        bVar.b();
    }

    public final void a(List<String> list) {
        OTConfiguration oTConfiguration = this.d;
        u uVar = new u();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        uVar.setArguments(bundle);
        uVar.k = Collections.unmodifiableList(list);
        uVar.l = Collections.unmodifiableList(list);
        uVar.o = oTConfiguration;
        Intrinsics.checkNotNullExpressionValue(uVar, "newInstance(...)");
        this.h = uVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).b;
        u uVar2 = null;
        if (oTPublishersHeadlessSDK != null) {
            u uVar3 = this.h;
            if (uVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
                uVar3 = null;
            }
            uVar3.i = oTPublishersHeadlessSDK;
        }
        u uVar4 = this.h;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            uVar2 = uVar4;
        }
        uVar2.j = new u.a() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda1
            @Override // com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u.a
            public final void a(List list2, boolean z) {
                n.a(this.f$0, list2, z);
            }
        };
    }

    public final void a() {
        dismiss();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter("", "query");
        bVar.i = "";
        bVar.b();
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue()).o.setValue(CollectionsKt.emptyList());
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar2 = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.b.getValue();
        for (String str : bVar2.m.keySet()) {
            JSONArray jSONArrayB = bVar2.j.b(str);
            Intrinsics.checkNotNull(jSONArrayB);
            int length = jSONArrayB.length();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                String string = jSONArrayB.get(i3).toString();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar2.b;
                if (oTPublishersHeadlessSDK != null && oTPublishersHeadlessSDK.getConsentStatusForSDKId(string) == 0) {
                    i++;
                    if (i == jSONArrayB.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = bVar2.b;
                        if (oTPublishersHeadlessSDK2 != null) {
                            oTPublishersHeadlessSDK2.updatePurposeConsent(str, false, true);
                        }
                        i = 0;
                    }
                } else {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = bVar2.b;
                    if (oTPublishersHeadlessSDK3 != null && 1 == oTPublishersHeadlessSDK3.getConsentStatusForSDKId(string) && (i2 = i2 + 1) == jSONArrayB.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = bVar2.b;
                        if (oTPublishersHeadlessSDK4 != null) {
                            oTPublishersHeadlessSDK4.updatePurposeConsent(str, true, true);
                        }
                        i2 = 0;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final n nVar, DialogInterface dialogInterface) {
        AppCompatDialog appCompatDialog;
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        nVar.g = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = nVar.e;
        FragmentActivity activity = nVar.getActivity();
        BottomSheetDialog bottomSheetDialog = nVar.g;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        BottomSheetDialog bottomSheetDialog2 = nVar.g;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog3 = nVar.g;
        if (bottomSheetDialog3 != null) {
            bottomSheetDialog3.setCanceledOnTouchOutside(false);
        }
        if (nVar.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (appCompatDialog = nVar.g) != null) {
            appCompatDialog.setTitle(nVar.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        AppCompatDialog appCompatDialog2 = nVar.g;
        if (appCompatDialog2 != null) {
            appCompatDialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return n.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final boolean a(n nVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        nVar.a();
        return true;
    }
}
