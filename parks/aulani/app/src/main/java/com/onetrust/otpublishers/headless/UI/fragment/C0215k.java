package com.onetrust.otpublishers.headless.UI.fragment;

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
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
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
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/k;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class C0215k extends BottomSheetDialogFragment {
    public static final /* synthetic */ int k = 0;
    public com.onetrust.otpublishers.headless.databinding.b a;
    public final Lazy b;
    public OTPublishersHeadlessSDK c;
    public OTConfiguration d;
    public final com.onetrust.otpublishers.headless.UI.Helper.n e;
    public BottomSheetDialogFragment f;
    public com.onetrust.otpublishers.headless.UI.adapter.f g;
    public BottomSheetDialog h;
    public r i;
    public final ArrayList j;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$a */
    public static final class a implements SearchView.OnQueryTextListener {
        public a() {
        }

        public final boolean onQueryTextChange(String str) {
            Intrinsics.checkNotNullParameter(str, "newText");
            if (str.length() != 0) {
                com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) C0215k.this.b.getValue();
                bVar.getClass();
                Intrinsics.checkNotNullParameter(str, "query");
                bVar.i = str;
                bVar.b();
                return false;
            }
            C0215k c0215k = C0215k.this;
            int i = C0215k.k;
            com.onetrust.otpublishers.headless.UI.viewmodel.b bVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue();
            int i2 = com.onetrust.otpublishers.headless.UI.viewmodel.b.s;
            bVar2.getClass();
            Intrinsics.checkNotNullParameter("", "query");
            bVar2.i = "";
            bVar2.b();
            return false;
        }

        public final boolean onQueryTextSubmit(String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) C0215k.this.b.getValue();
            bVar.getClass();
            Intrinsics.checkNotNullParameter(str, "query");
            bVar.i = str;
            bVar.b();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$b */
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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$c */
    public static final class c extends Lambda implements Function0<Fragment> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            return C0215k.this;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$d */
    public static final class d extends Lambda implements Function0<ViewModelStoreOwner> {
        public final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.a = cVar;
        }

        public final Object invoke() {
            return C0215k.this;
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$e */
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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$f */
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

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.k$g */
    public static final class g extends Lambda implements Function0<ViewModelProvider.Factory> {
        public g() {
            super(0);
        }

        public final Object invoke() {
            Application application = C0215k.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.UI.viewmodel.b.a(application);
        }
    }

    public C0215k() {
        g gVar = new g();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new d(new c()));
        this.b = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.UI.viewmodel.b.class), new e(lazy), new f(lazy), gVar);
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.n();
        this.j = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    public static final void a(C0215k c0215k, com.onetrust.otpublishers.headless.UI.DataModels.h hVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        com.onetrust.otpublishers.headless.databinding.b bVar = c0215k.a;
        Intrinsics.checkNotNull(bVar);
        CoordinatorLayout coordinatorLayout = bVar.c;
        Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "parentSdkList");
        com.onetrust.otpublishers.headless.UI.extensions.n.a(hVar.c, coordinatorLayout);
        RelativeLayout relativeLayout = bVar.b.h;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "sdkParentLayout");
        com.onetrust.otpublishers.headless.UI.extensions.n.a(hVar.c, relativeLayout);
        TextView textView = bVar.b.e;
        Intrinsics.checkNotNullExpressionValue(textView, "sdkAllowAllTitle");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView, hVar.n, null, null, true, 6);
        TextView textView2 = bVar.b.e;
        Intrinsics.checkNotNullExpressionValue(textView2, "sdkAllowAllTitle");
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = hVar.k.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(textView2, iVar, c0215k.d);
        boolean zIsChecked = bVar.b.f.isChecked();
        com.onetrust.otpublishers.headless.databinding.b bVar2 = c0215k.a;
        Intrinsics.checkNotNull(bVar2);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar2.b;
        if (zIsChecked) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = c0215k.e;
            Context contextRequireContext = c0215k.requireContext();
            SwitchCompat switchCompat = gVar.f;
            String str = hVar.i;
            String str2 = hVar.g;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, switchCompat, str, str2);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = c0215k.e;
            Context contextRequireContext2 = c0215k.requireContext();
            SwitchCompat switchCompat2 = gVar.f;
            String str3 = hVar.i;
            String str4 = hVar.h;
            nVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext2, switchCompat2, str3, str4);
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue();
        if (Boolean.parseBoolean(bVar3.d)) {
            boolean zC = !bVar3.a(bVar3.a()) || bVar3.d();
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                zC = c0215k.c();
            }
            c0215k.a(zC);
        } else {
            c0215k.a(false);
        }
        com.onetrust.otpublishers.headless.databinding.b bVar4 = c0215k.a;
        Intrinsics.checkNotNull(bVar4);
        com.onetrust.otpublishers.headless.databinding.g gVar2 = bVar4.b;
        String str5 = hVar.c;
        if (str5 != null && str5.length() != 0) {
            gVar2.i.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, hVar.c));
        }
        String str6 = hVar.k.c;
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
        com.onetrust.otpublishers.headless.UI.extensions.n.a(hVar.c, textView3);
        ViewCompat.setAccessibilityHeading(gVar2.g, true);
        gVar2.b.setContentDescription(hVar.o.s.b());
        ImageView imageView = gVar2.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "backFromSdklist");
        com.onetrust.otpublishers.headless.UI.extensions.f.a(imageView, hVar.o.s.a);
        c0215k.a((Boolean) null);
        c0215k.b();
        c0215k.b(hVar);
        TextView textView4 = bVar.b.g;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = hVar.p;
        if (uVar != null && (lVar = uVar.U) != null && (c2 = lVar.a) != null) {
            str7 = c2.e;
        }
        textView4.setText(str7);
    }

    public final void b(boolean z) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        ImageView imageView = bVar.b.c;
        if (((com.onetrust.otpublishers.headless.UI.DataModels.h) ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).q.getValue()) == null) {
            return;
        }
        String str = z ? ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).q)).d : ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).q)).e;
        Intrinsics.checkNotNull(imageView);
        com.onetrust.otpublishers.headless.UI.extensions.f.a(imageView, str);
    }

    public final boolean c() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("OT_GROUP_ID_LIST") : null;
        OTLogger.a("OTSDKListFragment", "getAllowAllVisibility group " + string);
        if (string != null && string.length() != 0) {
            List listSplit$default = StringsKt.split$default(StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), new String[]{","}, false, 0, 6, (Object) null);
            this.j.clear();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                String string2 = StringsKt.trim((String) it.next()).toString();
                if (string2.length() > 0) {
                    this.j.add(string2);
                }
            }
            OTLogger.a("OTSDKListFragment", "Extracted group IDs: " + this.j);
            Iterator it2 = this.j.iterator();
            while (it2.hasNext()) {
                if (!((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).a((String) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        final com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        gVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0215k.a(this.f$0, view);
            }
        });
        gVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0215k.b(this.f$0, view);
            }
        });
        gVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0215k.a(this.f$0, gVar, view);
            }
        });
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C0215k.b(this.f$0);
            }
        });
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.e;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        BottomSheetDialog bottomSheetDialog = this.h;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(fragmentActivityRequireActivity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).a(getArguments());
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C0215k.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerViewFindChildViewById;
        SwitchCompat switchCompatFindChildViewById;
        SearchView searchViewFindChildViewById;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.e;
        Context contextRequireContext = requireContext();
        int i = R.layout.fragment_ot_sdk_list;
        nVar.getClass();
        CoordinatorLayout coordinatorLayoutA = com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, layoutInflater, viewGroup, i);
        int i2 = R.id.main_layout;
        View viewFindChildViewById = ViewBindings.findChildViewById(coordinatorLayoutA, i2);
        if (viewFindChildViewById == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayoutA.getResources().getResourceName(i2)));
        }
        int i3 = R.id.back_from_sdklist;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
        if (imageView != null) {
            i3 = R.id.filter_sdk;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
            if (imageView2 != null && (recyclerViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById, (i3 = R.id.rv_sdk_list))) != null) {
                i3 = R.id.sdk_allow_all_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
                if (textView != null && (switchCompatFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById, (i3 = R.id.sdk_allow_all_toggle))) != null) {
                    i3 = R.id.sdk_list_allow_all_layout;
                    if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById, i3)) != null) {
                        i3 = R.id.sdk_list_page_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
                        if (textView2 != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) viewFindChildViewById;
                            i3 = R.id.sdk_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(viewFindChildViewById, i3);
                            if (textView3 != null && (searchViewFindChildViewById = ViewBindings.findChildViewById(viewFindChildViewById, (i3 = R.id.search_sdk))) != null) {
                                i3 = R.id.view2;
                                if (ViewBindings.findChildViewById(viewFindChildViewById, i3) != null) {
                                    i3 = R.id.view3;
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

    /* JADX WARN: Code duplicated, block: B:40:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0143  */
    /* JADX WARN: Code duplicated, block: B:48:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x019e  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x020b  */
    /* JADX WARN: Code duplicated, block: B:75:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x021c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0222  */
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        String string;
        JSONObject jSONObject;
        Application application;
        com.onetrust.otpublishers.headless.UI.UIProperty.E e2;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVarA;
        Application application2;
        SharedPreferences sharedPreferences;
        boolean z2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        String string2;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (bundle != null && bundle.containsKey("NAV_FROM_PCDETAILS")) {
            ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).c = bundle.getInt("NAV_FROM_PCDETAILS") == 1;
            bundle.remove("NAV_FROM_PCDETAILS");
        }
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(requireContext(), this.d);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("OTSDKListFragment", getContext(), view);
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue();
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
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            JSONObject legacyPreferenceCenterData = oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getLegacyPreferenceCenterData() : null;
            if (legacyPreferenceCenterData != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = new com.onetrust.otpublishers.headless.UI.UIProperty.y(bVar.getApplication());
                com.onetrust.otpublishers.headless.UI.UIProperty.w wVarA = yVar.a(iA);
                Intrinsics.checkNotNullExpressionValue(wVarA, "getOTSDKListProperty(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = wVarA.t;
                Intrinsics.checkNotNullExpressionValue(hVar3, "getFilterIconProperty(...)");
                if (legacyPreferenceCenterData.has("PCenterCookieListFilterAria")) {
                    hVar3.a = com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyPreferenceCenterData, "PCenterCookieListFilterAria", "");
                }
                if (legacyPreferenceCenterData.has("PCVendorListFilterUnselectedAriaLabel")) {
                    hVar3.c = com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyPreferenceCenterData, "PCVendorListFilterUnselectedAriaLabel", "");
                }
                if (legacyPreferenceCenterData.has("PCVendorListFilterSelectedAriaLabel")) {
                    hVar3.b = com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyPreferenceCenterData, "PCVendorListFilterSelectedAriaLabel", "");
                }
                if (legacyPreferenceCenterData.has("PCenterCookieListSearch")) {
                    wVarA.n.i = com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyPreferenceCenterData, "PCenterCookieListSearch", "");
                }
                if (legacyPreferenceCenterData.has("PCenterBackText")) {
                    wVarA.s.b = com.onetrust.otpublishers.headless.UI.extensions.h.a(legacyPreferenceCenterData, "PCenterBackText", "");
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar3 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = bVar.b;
                if (oTPublishersHeadlessSDK2 == null || eVar3.a(iA, bVar.getApplication(), oTPublishersHeadlessSDK2)) {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar3 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.a(iA);
                    com.onetrust.otpublishers.headless.UI.UIProperty.A aG = yVar.a.g();
                    com.onetrust.otpublishers.headless.UI.UIProperty.A aB = yVar.b.b(iA);
                    yVar.d.getClass();
                    bVar.q.setValue(new com.onetrust.otpublishers.headless.UI.DataModels.i(legacyPreferenceCenterData, aVar3, wVarA, com.onetrust.otpublishers.headless.UI.UIProperty.f.a(aG, aB), new com.onetrust.otpublishers.headless.UI.mobiledatautils.h(), eVar3).a());
                    bVar.b();
                    bVar.o.observe(getViewLifecycleOwner(), new b(new n(this)));
                    bVar.q.observe(getViewLifecycleOwner(), new b(new o(this)));
                    bVar.p.observe(getViewLifecycleOwner(), new b(new p(this)));
                    bVar.r.observe(getViewLifecycleOwner(), new b(new q(this)));
                    d();
                    com.onetrust.otpublishers.headless.databinding.b bVar2 = this.a;
                    Intrinsics.checkNotNull(bVar2);
                    bVar2.b.d.setLayoutManager(new LinearLayoutManager(requireContext()));
                    e();
                }
            }
            dismiss();
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONObject();
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = new com.onetrust.otpublishers.headless.UI.UIProperty.w();
        com.onetrust.otpublishers.headless.UI.UIProperty.A a3 = new com.onetrust.otpublishers.headless.UI.UIProperty.A();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar4 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.h();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar4 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = bVar.b;
        if (oTPublishersHeadlessSDK3 != null) {
            Application application3 = bVar.getApplication();
            SharedPreferences sharedPreferences2 = application3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z5) {
                if (C0158h.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    str = "activeprofileId = ";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application3, sharedPreferences2, string3);
                    hVar = null;
                }
                z = true;
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z) {
                    sharedPreferences2 = aVar;
                } else if (z) {
                    sharedPreferences2 = hVar;
                }
                string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    eVar4.a(iA, bVar.getApplication(), oTPublishersHeadlessSDK3);
                    if (string != null) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = null;
                    }
                    Intrinsics.checkNotNull(jSONObject);
                    objectRef.element = jSONObject;
                    application = bVar.getApplication();
                    e2 = new com.onetrust.otpublishers.headless.UI.UIProperty.E(application);
                    new com.onetrust.otpublishers.headless.UI.UIProperty.o(application);
                    Intrinsics.checkNotNullParameter(application, "context");
                    Application application4 = bVar.getApplication();
                    JSONObject jSONObject3 = (JSONObject) objectRef.element;
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVarD = e2.d();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = new com.onetrust.otpublishers.headless.cmp.e(iA, application4).a(jSONObject3, true);
                    uVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(uVarD, aVarA.k, e2.b());
                    Intrinsics.checkNotNullParameter(uVarA, "<set-?>");
                    aVarA.k = uVarA;
                    eVar4.u = uVarA;
                    application2 = bVar.getApplication();
                    sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z2) {
                        if (z2) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str + string4);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string4);
                            hVar2 = null;
                            z4 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                z3 = false;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z3 = false;
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z4 = true;
                            } else {
                                z4 = z3;
                                hVar2 = null;
                            }
                            aVar2 = null;
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            z3 = false;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z3 = false;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = z3;
                            hVar2 = null;
                        }
                        aVar2 = null;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z4) {
                        sharedPreferences = aVar2;
                    } else if (z4) {
                        sharedPreferences = hVar2;
                    }
                    string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        if (string2 != null) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        Intrinsics.checkNotNull(jSONObject2);
                        wVar = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e2.e(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).a((JSONObject) objectRef.element));
                        Intrinsics.checkNotNull(wVar);
                        com.onetrust.otpublishers.headless.UI.UIProperty.A a4 = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e2.g(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).a((JSONObject) objectRef.element, jSONObject2, true));
                        Intrinsics.checkNotNull(a4);
                        hVar4.a(oTPublishersHeadlessSDK3, uVarA, a4, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                        a2 = a4;
                    }
                }
                dismiss();
                return;
            }
            bVar = bVar;
            str = "activeprofileId = ";
            if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                hVar = null;
                z = false;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z) {
                    sharedPreferences2 = hVar;
                }
            } else if (z) {
                sharedPreferences2 = hVar;
            }
            string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                eVar4.a(iA, bVar.getApplication(), oTPublishersHeadlessSDK3);
                if (string != null) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
                Intrinsics.checkNotNull(jSONObject);
                objectRef.element = jSONObject;
                application = bVar.getApplication();
                e2 = new com.onetrust.otpublishers.headless.UI.UIProperty.E(application);
                new com.onetrust.otpublishers.headless.UI.UIProperty.o(application);
                Intrinsics.checkNotNullParameter(application, "context");
                Application application5 = bVar.getApplication();
                JSONObject jSONObject4 = (JSONObject) objectRef.element;
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVarD2 = e2.d();
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA2 = new com.onetrust.otpublishers.headless.cmp.e(iA, application5).a(jSONObject4, true);
                uVarA = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(uVarD2, aVarA2.k, e2.b());
                Intrinsics.checkNotNullParameter(uVarA, "<set-?>");
                aVarA2.k = uVarA;
                eVar4.u = uVarA;
                application2 = bVar.getApplication();
                sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        z3 = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z3 = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z4 = true;
                    } else {
                        z4 = z3;
                        hVar2 = null;
                    }
                    aVar2 = null;
                } else {
                    if (z2) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str + string5);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string5);
                        hVar2 = null;
                        z4 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            z3 = false;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z3 = false;
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = z3;
                            hVar2 = null;
                        }
                        aVar2 = null;
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z4) {
                        sharedPreferences = hVar2;
                    }
                } else if (z4) {
                    sharedPreferences = hVar2;
                }
                string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    if (string2 != null) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    Intrinsics.checkNotNull(jSONObject2);
                    wVar = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e2.e(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).a((JSONObject) objectRef.element));
                    Intrinsics.checkNotNull(wVar);
                    com.onetrust.otpublishers.headless.UI.UIProperty.A a5 = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(e2.g(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).a((JSONObject) objectRef.element, jSONObject2, true));
                    Intrinsics.checkNotNull(a5);
                    hVar4.a(oTPublishersHeadlessSDK3, uVarA, a5, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                    a2 = a5;
                }
            }
            dismiss();
            return;
        }
        bVar = bVar;
        a2 = a3;
        bVar = bVar;
        bVar.q.setValue(new com.onetrust.otpublishers.headless.UI.DataModels.i((JSONObject) objectRef.element, new com.onetrust.otpublishers.headless.UI.mobiledatautils.a(iA), wVar, a2, hVar4, eVar4).a());
        bVar.b();
        bVar.o.observe(getViewLifecycleOwner(), new b(new n(this)));
        bVar.q.observe(getViewLifecycleOwner(), new b(new o(this)));
        bVar.p.observe(getViewLifecycleOwner(), new b(new p(this)));
        bVar.r.observe(getViewLifecycleOwner(), new b(new q(this)));
        d();
        com.onetrust.otpublishers.headless.databinding.b bVar3 = this.a;
        Intrinsics.checkNotNull(bVar3);
        bVar3.b.d.setLayoutManager(new LinearLayoutManager(requireContext()));
        e();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putInt("NAV_FROM_PCDETAILS", !((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).g ? 1 : 0);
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
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda5
            public final boolean onClose() {
                return C0215k.a(this.f$0);
            }
        });
    }

    public final void b(com.onetrust.otpublishers.headless.UI.DataModels.h hVar) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        String strH = hVar.d().h();
        if (strH != null && strH.length() != 0) {
            searchView.setQueryHint(hVar.d().h());
        }
        EditText editText = (EditText) searchView.findViewById(androidx.appcompat.R.id.search_src_text);
        String strK = hVar.d().k();
        if (strK != null && strK.length() != 0) {
            editText.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, hVar.d().k()));
        }
        String strI = hVar.d().i();
        if (strI != null && strI.length() != 0) {
            editText.setHintTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, hVar.d().i()));
        }
        OTLogger.a("OTSDKListFragment", "font " + hVar.d().j());
        Intrinsics.checkNotNull(editText);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVarA = hVar.d().j().a();
        Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.m.a(editText, iVarA, this.d);
        com.onetrust.otpublishers.headless.UI.extensions.m.a(editText);
        String strG = hVar.d().g();
        if (strG != null && strG.length() != 0) {
            ((ImageView) searchView.findViewById(androidx.appcompat.R.id.search_mag_icon)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, hVar.d().g()), PorterDuff.Mode.SRC_IN);
        }
        String strE = hVar.d().e();
        if (strE != null && strE.length() != 0) {
            ((ImageView) searchView.findViewById(androidx.appcompat.R.id.search_close_btn)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, hVar.d().e()), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById = searchView.findViewById(androidx.appcompat.R.id.search_edit_frame);
        viewFindViewById.setBackgroundResource(R.drawable.ot_search_border);
        com.onetrust.otpublishers.headless.UI.UIProperty.B bD = hVar.d();
        String strD = bD.d();
        String str = null;
        if (strD == null || strD.length() == 0) {
            strD = null;
        }
        if (strD == null) {
            strD = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
        }
        Intrinsics.checkNotNull(strD);
        String strB = bD.b();
        if (strB == null || strB.length() == 0) {
            strB = null;
        }
        if (strB == null) {
            strB = hVar.a();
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
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(viewFindViewById.getContext())) {
            viewFindViewById.setLayoutDirection(1);
        }
    }

    public final void a(final com.onetrust.otpublishers.headless.UI.DataModels.h hVar) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SwitchCompat switchCompat = bVar.b.f;
        switchCompat.setContentDescription(hVar.j);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                C0215k.a(this.f$0, hVar, compoundButton, z);
            }
        });
    }

    public static final void a(C0215k c0215k, com.onetrust.otpublishers.headless.UI.DataModels.h hVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        Intrinsics.checkNotNullParameter(hVar, "$sdkListData");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        com.onetrust.otpublishers.headless.databinding.b bVar = c0215k.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = c0215k.e;
            Context contextRequireContext = c0215k.requireContext();
            SwitchCompat switchCompat = gVar.f;
            String str = hVar.i;
            String str2 = hVar.g;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = c0215k.e;
        Context contextRequireContext2 = c0215k.requireContext();
        SwitchCompat switchCompat2 = gVar.f;
        String str3 = hVar.i;
        String str4 = hVar.h;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(contextRequireContext2, switchCompat2, str3, str4);
    }

    public static final void b(C0215k c0215k) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        com.onetrust.otpublishers.headless.databinding.b bVar = c0215k.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.j.setQuery(((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).i, true);
    }

    public static final void b(C0215k c0215k, View view) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        r rVar = c0215k.i;
        Fragment fragment = null;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
            rVar = null;
        }
        if (rVar.isAdded()) {
            return;
        }
        Fragment fragment2 = c0215k.i;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            fragment = fragment2;
        }
        fragment.show(c0215k.requireActivity().getSupportFragmentManager().beginTransaction().remove(fragment), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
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
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarA = ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).c())).c().a();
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
        b(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).e());
        if (((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).e()) {
            strC = hVarA.b();
        } else {
            strC = hVarA.c();
        }
        Intrinsics.checkNotNull(strC);
        gVar.c.setContentDescription(strC + " " + hVarA.a());
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVarB = ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).c())).b();
        String strU = uVarB != null ? uVarB.u() : null;
        if (strU == null || strU.length() == 0) {
            return;
        }
        ImageView imageView = gVar.c;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVarB2 = ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.i.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).c())).b();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(uVarB2 != null ? uVarB2.u() : null, imageView);
    }

    public static final boolean a(C0215k c0215k) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue();
        int i = com.onetrust.otpublishers.headless.UI.viewmodel.b.s;
        bVar.getClass();
        Intrinsics.checkNotNullParameter("", "query");
        bVar.i = "";
        bVar.b();
        return false;
    }

    public static final void a(C0215k c0215k, List list, boolean z) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        Intrinsics.checkNotNullParameter(list, "selectedCategories");
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(list, "selectedList");
        bVar.o.setValue(list);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).g = z;
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).b();
        c0215k.a(Boolean.valueOf(!z));
        boolean zD = ((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).d();
        if (Boolean.parseBoolean(((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).d)) {
            c0215k.a(zD);
        } else {
            c0215k.a(false);
        }
    }

    public static final void a(C0215k c0215k, View view) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        c0215k.a();
    }

    public static final void a(C0215k c0215k, com.onetrust.otpublishers.headless.databinding.g gVar, View view) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        Intrinsics.checkNotNullParameter(gVar, "$this_with");
        boolean zIsChecked = gVar.f.isChecked();
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue();
        bVar.l.clear();
        bVar.m.clear();
        Object objA = com.onetrust.otpublishers.headless.UI.extensions.i.a(bVar.p);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        for (com.onetrust.otpublishers.headless.UI.DataModels.f fVar : (Iterable) objA) {
            bVar.l.add(fVar.a);
            String strA = bVar.j.a(fVar.a);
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
        r rVar = new r();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        rVar.setArguments(bundle);
        rVar.k = Collections.unmodifiableList(list);
        rVar.l = Collections.unmodifiableList(list);
        rVar.o = oTConfiguration;
        Intrinsics.checkNotNullExpressionValue(rVar, "newInstance(...)");
        this.i = rVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).b;
        r rVar2 = null;
        if (oTPublishersHeadlessSDK != null) {
            r rVar3 = this.i;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
                rVar3 = null;
            }
            rVar3.i = oTPublishersHeadlessSDK;
        }
        r rVar4 = this.i;
        if (rVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            rVar2 = rVar4;
        }
        rVar2.j = new r.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda3
            @Override // com.onetrust.otpublishers.headless.UI.fragment.r.a
            public final void a(List list2, boolean z) {
                C0215k.a(this.f$0, list2, z);
            }
        };
    }

    public final void a() {
        dismiss();
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter("", "query");
        bVar.i = "";
        bVar.b();
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).o.setValue(CollectionsKt.emptyList());
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue();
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
        BottomSheetDialogFragment bottomSheetDialogFragment = this.f;
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.a();
        }
    }

    public static final void a(final C0215k c0215k, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog;
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        c0215k.h = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = c0215k.e;
        FragmentActivity activity = c0215k.getActivity();
        BottomSheetDialog bottomSheetDialog2 = c0215k.h;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog2);
        BottomSheetDialog bottomSheetDialog3 = c0215k.h;
        if (bottomSheetDialog3 != null) {
            bottomSheetDialog3.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog4 = c0215k.h;
        if (bottomSheetDialog4 != null) {
            bottomSheetDialog4.setCanceledOnTouchOutside(false);
        }
        if (c0215k.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (bottomSheetDialog = c0215k.h) != null) {
            bottomSheetDialog.setTitle(c0215k.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        BottomSheetDialog bottomSheetDialog5 = c0215k.h;
        if (bottomSheetDialog5 != null) {
            bottomSheetDialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return C0215k.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final boolean a(C0215k c0215k, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(c0215k, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        c0215k.a();
        return true;
    }
}
