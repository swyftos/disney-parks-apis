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
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/fragment/r1;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTSDKListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTSDKListFragment.kt\ncom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,642:1\n106#2,15:643\n1#3:658\n262#4,2:659\n262#4,2:661\n*S KotlinDebug\n*F\n+ 1 OTSDKListFragment.kt\ncom/onetrust/otpublishers/headless/UI/fragment/OTSDKListFragment\n*L\n69#1:643,15\n436#1:659,2\n437#1:661,2\n*E\n"})
public final class r1 extends com.google.android.material.bottomsheet.b {
    public static final /* synthetic */ int k = 0;

    @Nullable
    public com.onetrust.otpublishers.headless.databinding.b a;

    @NotNull
    public final Lazy b;

    @Nullable
    public OTPublishersHeadlessSDK c;

    @Nullable
    public OTConfiguration d;

    @NotNull
    public final com.onetrust.otpublishers.headless.UI.Helper.m e;

    @Nullable
    public com.google.android.material.bottomsheet.b f;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.adapter.r g;

    @Nullable
    public com.google.android.material.bottomsheet.a h;
    public a2 i;

    @NotNull
    public final ArrayList j;

    public static final class a implements SearchView.m {
        public a() {
        }

        public final boolean a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "newText");
            if (str.length() != 0) {
                com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1.this.b.getValue();
                bVar.getClass();
                Intrinsics.checkNotNullParameter(str, "query");
                bVar.j = str;
                bVar.u();
                return false;
            }
            r1 r1Var = r1.this;
            int i = r1.k;
            com.onetrust.otpublishers.headless.UI.viewmodel.b bVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue();
            bVar2.getClass();
            Intrinsics.checkNotNullParameter("", "query");
            bVar2.j = "";
            bVar2.u();
            return false;
        }

        public final boolean b(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "query");
            com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1.this.b.getValue();
            bVar.getClass();
            Intrinsics.checkNotNullParameter(str, "query");
            bVar.j = str;
            bVar.u();
            return false;
        }
    }

    public static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        public final /* synthetic */ Lambda a;

        public b(Function1 function1) {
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
    public static final class c extends Lambda implements Function0<Fragment> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            return r1.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class d extends Lambda implements Function0<androidx.lifecycle.x1> {
        public final /* synthetic */ c l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.l = cVar;
        }

        public final Object invoke() {
            return r1.this;
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<androidx.lifecycle.w1> {
        public final /* synthetic */ Lazy l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.l = lazy;
        }

        public final Object invoke() {
            return androidx.fragment.app.s0.a(this.l).getViewModelStore();
        }
    }

    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<z5.a> {
        public final /* synthetic */ Lazy l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lazy lazy) {
            super(0);
            this.l = lazy;
        }

        public final Object invoke() {
            androidx.lifecycle.s sVarA = androidx.fragment.app.s0.a(this.l);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public static final class g extends Lambda implements Function0<androidx.lifecycle.u1.c> {
        public g() {
            super(0);
        }

        public final Object invoke() {
            Application application = r1.this.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            return new com.onetrust.otpublishers.headless.UI.viewmodel.b.a(application);
        }
    }

    public r1() {
        g gVar = new g();
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new d(new c()));
        this.b = androidx.fragment.app.s0.b(this, Reflection.getOrCreateKotlinClass(com.onetrust.otpublishers.headless.UI.viewmodel.b.class), new e(lazy), new f(lazy), gVar);
        this.e = new com.onetrust.otpublishers.headless.UI.Helper.m();
        this.j = new ArrayList();
    }

    public static final void j0(final r1 r1Var, DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar;
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        r1Var.h = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = r1Var.e;
        androidx.fragment.app.r activity = r1Var.getActivity();
        com.google.android.material.bottomsheet.a aVar2 = r1Var.h;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar2);
        com.google.android.material.bottomsheet.a aVar3 = r1Var.h;
        if (aVar3 != null) {
            aVar3.setCancelable(false);
        }
        com.google.android.material.bottomsheet.a aVar4 = r1Var.h;
        if (aVar4 != null) {
            aVar4.setCanceledOnTouchOutside(false);
        }
        if (r1Var.requireArguments().containsKey("SDK_LIST_VIEW_TITLE") && (aVar = r1Var.h) != null) {
            aVar.setTitle(r1Var.requireArguments().getString("SDK_LIST_VIEW_TITLE"));
        }
        com.google.android.material.bottomsheet.a aVar5 = r1Var.h;
        if (aVar5 != null) {
            aVar5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.q1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return r1.u0(this.a, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final void k0(r1 r1Var, View view) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        r1Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    public static final void l0(r1 r1Var, com.onetrust.otpublishers.headless.UI.DataModels.h hVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.databinding.b bVar = r1Var.a;
        Intrinsics.checkNotNull(bVar);
        CoordinatorLayout coordinatorLayout = bVar.c;
        Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "parentSdkList");
        com.onetrust.otpublishers.headless.UI.extensions.o.a(hVar.c, coordinatorLayout);
        RelativeLayout relativeLayout = bVar.b.h;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "sdkParentLayout");
        com.onetrust.otpublishers.headless.UI.extensions.o.a(hVar.c, relativeLayout);
        TextView textView = bVar.b.e;
        Intrinsics.checkNotNullExpressionValue(textView, "sdkAllowAllTitle");
        com.onetrust.otpublishers.headless.UI.extensions.n.b(textView, hVar.n, null, null, true, 6);
        TextView textView2 = bVar.b.e;
        Intrinsics.checkNotNullExpressionValue(textView2, "sdkAllowAllTitle");
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = hVar.k.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.d(textView2, nVar, r1Var.d);
        boolean zIsChecked = bVar.b.f.isChecked();
        com.onetrust.otpublishers.headless.databinding.b bVar2 = r1Var.a;
        Intrinsics.checkNotNull(bVar2);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar2.b;
        if (zIsChecked) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = r1Var.e;
            Context contextRequireContext = r1Var.requireContext();
            SwitchCompat switchCompat = gVar.f;
            String str = hVar.i;
            String str2 = hVar.g;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, str, str2);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = r1Var.e;
            Context contextRequireContext2 = r1Var.requireContext();
            SwitchCompat switchCompat2 = gVar.f;
            String str3 = hVar.i;
            String str4 = hVar.h;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat2, str3, str4);
        }
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar3 = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue();
        if (Boolean.parseBoolean(bVar3.e)) {
            boolean zA0 = !bVar3.t(bVar3.r()) || bVar3.w();
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                zA0 = r1Var.A0();
            }
            r1Var.s0(zA0);
        } else {
            r1Var.s0(false);
        }
        com.onetrust.otpublishers.headless.databinding.b bVar4 = r1Var.a;
        Intrinsics.checkNotNull(bVar4);
        com.onetrust.otpublishers.headless.databinding.g gVar2 = bVar4.b;
        String str5 = hVar.c;
        if (str5 != null && str5.length() != 0) {
            gVar2.i.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.c));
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
        gVar2.g.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str6));
        TextView textView3 = gVar2.g;
        Intrinsics.checkNotNullExpressionValue(textView3, "sdkListPageTitle");
        com.onetrust.otpublishers.headless.UI.extensions.o.a(hVar.c, textView3);
        androidx.core.view.r0.o0(gVar2.g, true);
        gVar2.b.setContentDescription(hVar.o.s.b());
        ImageView imageView = gVar2.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "backFromSdklist");
        com.onetrust.otpublishers.headless.UI.extensions.g.b(imageView, hVar.o.s.a);
        r1Var.q0(null);
        r1Var.v0();
        r1Var.w0(hVar);
        TextView textView4 = bVar.b.g;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = hVar.p;
        if (zVar != null && (qVar = zVar.U) != null && (cVar = qVar.a) != null) {
            str7 = cVar.e;
        }
        textView4.setText(str7);
    }

    public static final void m0(r1 r1Var, com.onetrust.otpublishers.headless.UI.DataModels.h hVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        Intrinsics.checkNotNullParameter(hVar, "$sdkListData");
        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
        com.onetrust.otpublishers.headless.databinding.b bVar = r1Var.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = r1Var.e;
            Context contextRequireContext = r1Var.requireContext();
            SwitchCompat switchCompat = gVar.f;
            String str = hVar.i;
            String str2 = hVar.g;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = r1Var.e;
        Context contextRequireContext2 = r1Var.requireContext();
        SwitchCompat switchCompat2 = gVar.f;
        String str3 = hVar.i;
        String str4 = hVar.h;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.m(contextRequireContext2, switchCompat2, str3, str4);
    }

    public static final void o0(r1 r1Var, com.onetrust.otpublishers.headless.databinding.g gVar, View view) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        Intrinsics.checkNotNullParameter(gVar, "$this_with");
        boolean zIsChecked = gVar.f.isChecked();
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue();
        bVar.m.clear();
        bVar.n.clear();
        Object objA = com.onetrust.otpublishers.headless.UI.extensions.j.a(bVar.q);
        Intrinsics.checkNotNullExpressionValue(objA, "requireValue(...)");
        for (com.onetrust.otpublishers.headless.UI.DataModels.f fVar : (Iterable) objA) {
            bVar.m.add(fVar.a);
            String strC = bVar.k.c(fVar.a);
            if (strC != null) {
                LinkedHashMap linkedHashMap = bVar.n;
                Intrinsics.checkNotNull(strC);
                linkedHashMap.put(strC, bVar.m);
            }
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.c;
        if (oTPublishersHeadlessSDK != null) {
            ArrayList arrayList = bVar.m;
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            oTPublishersHeadlessSDK.updateAllSDKConsentStatus(jSONArray, zIsChecked);
        }
        bVar.u();
    }

    public static final void p0(r1 r1Var, List list, boolean z) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        Intrinsics.checkNotNullParameter(list, "selectedCategories");
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(list, "selectedList");
        bVar.p.setValue(list);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).h = z;
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).u();
        r1Var.q0(Boolean.valueOf(!z));
        boolean zW = ((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).w();
        if (Boolean.parseBoolean(((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).e)) {
            r1Var.s0(zW);
        } else {
            r1Var.s0(false);
        }
    }

    public static final boolean t0(r1 r1Var) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter("", "query");
        bVar.j = "";
        bVar.u();
        return false;
    }

    public static final boolean u0(r1 r1Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        r1Var.a();
        return true;
    }

    public static final void x0(r1 r1Var) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        com.onetrust.otpublishers.headless.databinding.b bVar = r1Var.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.j.G(((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).j, true);
    }

    public static final void y0(r1 r1Var, View view) {
        Intrinsics.checkNotNullParameter(r1Var, "this$0");
        Fragment fragment = r1Var.i;
        Fragment fragment2 = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
            fragment = null;
        }
        if (fragment.isAdded()) {
            return;
        }
        Fragment fragment3 = r1Var.i;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            fragment2 = fragment3;
        }
        fragment2.show(r1Var.requireActivity().getSupportFragmentManager().r().u(fragment2), OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
    }

    public final boolean A0() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("OT_GROUP_ID_LIST") : null;
        OTLogger.c("OTSDKListFragment", "getAllowAllVisibility group " + string);
        if (string == null || string.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default(StringsKt.replace$default(StringsKt.replace$default(string, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), new String[]{","}, false, 0, 6, (Object) null);
        this.j.clear();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            String string2 = StringsKt.trim((String) it.next()).toString();
            if (string2.length() > 0) {
                this.j.add(string2);
            }
        }
        OTLogger.c("OTSDKListFragment", "Extracted group IDs: " + this.j);
        Iterator it2 = this.j.iterator();
        while (it2.hasNext()) {
            if (!((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).t((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public final void B0() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        final com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        gVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r1.k0(this.a, view);
            }
        });
        gVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r1.y0(this.a, view);
            }
        });
        gVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r1.o0(this.a, gVar, view);
            }
        });
    }

    public final void C0() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.fragment.i1
            @Override // java.lang.Runnable
            public final void run() {
                r1.x0(this.a);
            }
        });
    }

    public final void a() {
        dismiss();
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter("", "query");
        bVar.j = "";
        bVar.u();
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).p.setValue(CollectionsKt.emptyList());
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar2 = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue();
        for (String str : bVar2.n.keySet()) {
            JSONArray jSONArrayH = bVar2.k.h(str);
            Intrinsics.checkNotNull(jSONArrayH);
            int length = jSONArrayH.length();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                String string = jSONArrayH.get(i3).toString();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar2.c;
                if (oTPublishersHeadlessSDK == null || oTPublishersHeadlessSDK.getConsentStatusForSDKId(string) != 0) {
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = bVar2.c;
                    if (oTPublishersHeadlessSDK2 != null && 1 == oTPublishersHeadlessSDK2.getConsentStatusForSDKId(string) && (i2 = i2 + 1) == jSONArrayH.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = bVar2.c;
                        if (oTPublishersHeadlessSDK3 != null) {
                            oTPublishersHeadlessSDK3.updatePurposeConsent(str, true, true);
                        }
                        i2 = 0;
                    }
                } else {
                    i++;
                    if (i == jSONArrayH.length()) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = bVar2.c;
                        if (oTPublishersHeadlessSDK4 != null) {
                            oTPublishersHeadlessSDK4.updatePurposeConsent(str, false, true);
                        }
                        i = 0;
                    }
                }
            }
        }
        com.google.android.material.bottomsheet.b bVar3 = this.f;
        if (bVar3 != null) {
            bVar3.a();
        }
    }

    public final void h0(final com.onetrust.otpublishers.headless.UI.DataModels.h hVar) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SwitchCompat switchCompat = bVar.b.f;
        switchCompat.setContentDescription(hVar.j);
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.l1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                r1.m0(this.a, hVar, compoundButton, z);
            }
        });
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.e;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        com.google.android.material.bottomsheet.a aVar = this.h;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(rVarRequireActivity, aVar);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).s(getArguments());
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.j1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                r1.j0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        RecyclerView recyclerViewA;
        SwitchCompat switchCompatA;
        SearchView searchViewA;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.e;
        Context contextRequireContext = requireContext();
        int i = mi0.e.fragment_ot_sdk_list;
        mVar.getClass();
        CoordinatorLayout coordinatorLayoutD = com.onetrust.otpublishers.headless.UI.Helper.m.d(contextRequireContext, layoutInflater, viewGroup, i);
        int i2 = mi0.d.main_layout;
        View viewA = z9.b.a(coordinatorLayoutD, i2);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(coordinatorLayoutD.getResources().getResourceName(i2)));
        }
        int i3 = mi0.d.back_from_sdklist;
        ImageView imageView = (ImageView) z9.b.a(viewA, i3);
        if (imageView != null) {
            i3 = mi0.d.filter_sdk;
            ImageView imageView2 = (ImageView) z9.b.a(viewA, i3);
            if (imageView2 != null && (recyclerViewA = z9.b.a(viewA, (i3 = mi0.d.rv_sdk_list))) != null) {
                i3 = mi0.d.sdk_allow_all_title;
                TextView textView = (TextView) z9.b.a(viewA, i3);
                if (textView != null && (switchCompatA = z9.b.a(viewA, (i3 = mi0.d.sdk_allow_all_toggle))) != null) {
                    i3 = mi0.d.sdk_list_allow_all_layout;
                    if (((LinearLayout) z9.b.a(viewA, i3)) != null) {
                        i3 = mi0.d.sdk_list_page_title;
                        TextView textView2 = (TextView) z9.b.a(viewA, i3);
                        if (textView2 != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) viewA;
                            i3 = mi0.d.sdk_title;
                            TextView textView3 = (TextView) z9.b.a(viewA, i3);
                            if (textView3 != null && (searchViewA = z9.b.a(viewA, (i3 = mi0.d.search_sdk))) != null) {
                                i3 = mi0.d.view2;
                                if (z9.b.a(viewA, i3) != null) {
                                    i3 = mi0.d.view3;
                                    if (z9.b.a(viewA, i3) != null) {
                                        CoordinatorLayout coordinatorLayout = coordinatorLayoutD;
                                        com.onetrust.otpublishers.headless.databinding.b bVar = new com.onetrust.otpublishers.headless.databinding.b(coordinatorLayout, new com.onetrust.otpublishers.headless.databinding.g(relativeLayout, imageView, imageView2, recyclerViewA, textView, switchCompatA, textView2, relativeLayout, textView3, searchViewA), coordinatorLayout);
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
        throw new NullPointerException("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i3)));
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.a = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.scrollToPosition(0);
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putInt("NAV_FROM_PCDETAILS", !((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).h ? 1 : 0);
        super/*androidx.fragment.app.l*/.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x012b  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0143  */
    /* JADX WARN: Code duplicated, block: B:49:0x0149  */
    /* JADX WARN: Code duplicated, block: B:52:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x019e  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01df  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x020c  */
    /* JADX WARN: Code duplicated, block: B:76:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x021d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0223  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x01b5, please report this as an issue */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z;
        String string;
        JSONObject jSONObject;
        Application application;
        com.onetrust.otpublishers.headless.UI.UIProperty.e eVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVarL;
        Application application2;
        SharedPreferences sharedPreferences;
        boolean z2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        String string2;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (bundle != null && bundle.containsKey("NAV_FROM_PCDETAILS")) {
            ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).d = bundle.getInt("NAV_FROM_PCDETAILS") == 1;
            bundle.remove("NAV_FROM_PCDETAILS");
        }
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.d);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("OTSDKListFragment", getContext(), view);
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
        bVar.c = oTPublishersHeadlessSDK;
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            JSONObject legacyPreferenceCenterData = oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getLegacyPreferenceCenterData() : null;
            if (legacyPreferenceCenterData != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.d0 d0Var = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(bVar.getApplication());
                com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0VarC = d0Var.c(iA);
                Intrinsics.checkNotNullExpressionValue(b0VarC, "getOTSDKListProperty(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.m mVar = b0VarC.t;
                Intrinsics.checkNotNullExpressionValue(mVar, "getFilterIconProperty(...)");
                if (legacyPreferenceCenterData.has("PCenterCookieListFilterAria")) {
                    mVar.a = com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyPreferenceCenterData, "PCenterCookieListFilterAria", "");
                }
                if (legacyPreferenceCenterData.has("PCVendorListFilterUnselectedAriaLabel")) {
                    mVar.c = com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyPreferenceCenterData, "PCVendorListFilterUnselectedAriaLabel", "");
                }
                if (legacyPreferenceCenterData.has("PCVendorListFilterSelectedAriaLabel")) {
                    mVar.b = com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyPreferenceCenterData, "PCVendorListFilterSelectedAriaLabel", "");
                }
                if (legacyPreferenceCenterData.has("PCenterCookieListSearch")) {
                    b0VarC.n.i = com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyPreferenceCenterData, "PCenterCookieListSearch", "");
                }
                if (legacyPreferenceCenterData.has("PCenterBackText")) {
                    b0VarC.s.b = com.onetrust.otpublishers.headless.UI.extensions.i.a(legacyPreferenceCenterData, "PCenterBackText", "");
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar4 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = bVar.c;
                if (oTPublishersHeadlessSDK2 == null || eVar4.k(iA, bVar.getApplication(), oTPublishersHeadlessSDK2)) {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.a aVar4 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.a(iA);
                    com.onetrust.otpublishers.headless.UI.UIProperty.a aVarL = d0Var.a.l();
                    com.onetrust.otpublishers.headless.UI.UIProperty.a aVarI = d0Var.b.i(iA);
                    d0Var.d.getClass();
                    bVar.r.setValue(new com.onetrust.otpublishers.headless.UI.DataModels.i(legacyPreferenceCenterData, aVar4, b0VarC, com.onetrust.otpublishers.headless.UI.UIProperty.k.a(aVarL, aVarI), new com.onetrust.otpublishers.headless.UI.mobiledatautils.h(), eVar4).a());
                    bVar.u();
                    bVar.p.observe(getViewLifecycleOwner(), new b(new u1(this)));
                    bVar.r.observe(getViewLifecycleOwner(), new b(new v1(this)));
                    bVar.q.observe(getViewLifecycleOwner(), new b(new w1(this)));
                    bVar.s.observe(getViewLifecycleOwner(), new b(new x1(this)));
                    B0();
                    com.onetrust.otpublishers.headless.databinding.b bVar2 = this.a;
                    Intrinsics.checkNotNull(bVar2);
                    bVar2.b.d.setLayoutManager(new LinearLayoutManager(requireContext()));
                    C0();
                }
            }
            dismiss();
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONObject();
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = new com.onetrust.otpublishers.headless.UI.UIProperty.b0();
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar5 = new com.onetrust.otpublishers.headless.UI.UIProperty.a();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.h hVar3 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.h();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar5 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = bVar.c;
        if (oTPublishersHeadlessSDK3 != null) {
            Application application3 = bVar.getApplication();
            SharedPreferences sharedPreferences2 = application3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z5) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    str = "activeprofileId = ";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application3, sharedPreferences2, string3);
                    hVar = null;
                }
                z = true;
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences2 = aVar2;
                } else if (z) {
                    sharedPreferences2 = hVar;
                }
                string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    eVar5.k(iA, bVar.getApplication(), oTPublishersHeadlessSDK3);
                    if (string != null) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = null;
                    }
                    Intrinsics.checkNotNull(jSONObject);
                    objectRef.element = jSONObject;
                    application = bVar.getApplication();
                    eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(application);
                    new com.onetrust.otpublishers.headless.UI.UIProperty.t(application);
                    Intrinsics.checkNotNullParameter(application, "context");
                    Application application4 = bVar.getApplication();
                    JSONObject jSONObject3 = (JSONObject) objectRef.element;
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVarH = eVar.h();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarF = new com.onetrust.otpublishers.headless.cmp.e(iA, application4).f(jSONObject3, true);
                    zVarL = com.onetrust.otpublishers.headless.UI.UIProperty.k.l(zVarH, aVarF.k, eVar.d());
                    Intrinsics.checkNotNullParameter(zVarL, "<set-?>");
                    aVarF.k = zVarL;
                    eVar5.u = zVarL;
                    application2 = bVar.getApplication();
                    sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z2) {
                        if (z2) {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, str + string4);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string4);
                            hVar2 = null;
                            z4 = true;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                                z3 = false;
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z3 = false;
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z4 = true;
                            } else {
                                z4 = z3;
                                hVar2 = null;
                            }
                            aVar3 = null;
                        }
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            z3 = false;
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z3 = false;
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = z3;
                            hVar2 = null;
                        }
                        aVar3 = null;
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                        sharedPreferences = aVar3;
                    } else if (z4) {
                        sharedPreferences = hVar2;
                    }
                    string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        if (string2 != null) {
                            jSONObject2 = new JSONObject(string2);
                        } else {
                            jSONObject2 = null;
                        }
                        Intrinsics.checkNotNull(jSONObject2);
                        b0Var = com.onetrust.otpublishers.headless.UI.UIProperty.k.m(eVar.j(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).g((JSONObject) objectRef.element));
                        Intrinsics.checkNotNull(b0Var);
                        com.onetrust.otpublishers.headless.UI.UIProperty.a aVarA = com.onetrust.otpublishers.headless.UI.UIProperty.k.a(eVar.l(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).a((JSONObject) objectRef.element, jSONObject2, true));
                        Intrinsics.checkNotNull(aVarA);
                        hVar3.f(oTPublishersHeadlessSDK3, zVarL, aVarA, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                        aVar = aVarA;
                    }
                }
                dismiss();
                return;
            }
            bVar = bVar;
            str = "activeprofileId = ";
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(application3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application3, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z = true;
            } else {
                aVar2 = null;
                hVar = null;
                z = false;
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z) {
                    sharedPreferences2 = hVar;
                }
            } else if (z) {
                sharedPreferences2 = hVar;
            }
            string = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                eVar5.k(iA, bVar.getApplication(), oTPublishersHeadlessSDK3);
                if (string != null) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
                Intrinsics.checkNotNull(jSONObject);
                objectRef.element = jSONObject;
                application = bVar.getApplication();
                eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(application);
                new com.onetrust.otpublishers.headless.UI.UIProperty.t(application);
                Intrinsics.checkNotNullParameter(application, "context");
                Application application5 = bVar.getApplication();
                JSONObject jSONObject4 = (JSONObject) objectRef.element;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVarH2 = eVar.h();
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarF2 = new com.onetrust.otpublishers.headless.cmp.e(iA, application5).f(jSONObject4, true);
                zVarL = com.onetrust.otpublishers.headless.UI.UIProperty.k.l(zVarH2, aVarF2.k, eVar.d());
                Intrinsics.checkNotNullParameter(zVarL, "<set-?>");
                aVarF2.k = zVarL;
                eVar5.u = zVarL;
                application2 = bVar.getApplication();
                sharedPreferences = application2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z3 = false;
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z3 = false;
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z4 = true;
                    } else {
                        z4 = z3;
                        hVar2 = null;
                    }
                    aVar3 = null;
                } else {
                    if (z2) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, str + string5);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(application2, sharedPreferences, string5);
                        hVar2 = null;
                        z4 = true;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            z3 = false;
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z3 = false;
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(application2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(application2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = z3;
                            hVar2 = null;
                        }
                        aVar3 = null;
                    }
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z4) {
                        sharedPreferences = hVar2;
                    }
                } else if (z4) {
                    sharedPreferences = hVar2;
                }
                string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    if (string2 != null) {
                        jSONObject2 = new JSONObject(string2);
                    } else {
                        jSONObject2 = null;
                    }
                    Intrinsics.checkNotNull(jSONObject2);
                    b0Var = com.onetrust.otpublishers.headless.UI.UIProperty.k.m(eVar.j(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).g((JSONObject) objectRef.element));
                    Intrinsics.checkNotNull(b0Var);
                    com.onetrust.otpublishers.headless.UI.UIProperty.a aVarA2 = com.onetrust.otpublishers.headless.UI.UIProperty.k.a(eVar.l(), new com.onetrust.otpublishers.headless.cmp.c(iA, application).a((JSONObject) objectRef.element, jSONObject2, true));
                    Intrinsics.checkNotNull(aVarA2);
                    hVar3.f(oTPublishersHeadlessSDK3, zVarL, aVarA2, (JSONObject) objectRef.element, bVar.getApplication(), iA);
                    aVar = aVarA2;
                }
            }
            dismiss();
            return;
        }
        bVar = bVar;
        aVar = aVar5;
        bVar = bVar;
        bVar.r.setValue(new com.onetrust.otpublishers.headless.UI.DataModels.i((JSONObject) objectRef.element, new com.onetrust.otpublishers.headless.UI.mobiledatautils.a(iA), b0Var, aVar, hVar3, eVar5).a());
        bVar.u();
        bVar.p.observe(getViewLifecycleOwner(), new b(new u1(this)));
        bVar.r.observe(getViewLifecycleOwner(), new b(new v1(this)));
        bVar.q.observe(getViewLifecycleOwner(), new b(new w1(this)));
        bVar.s.observe(getViewLifecycleOwner(), new b(new x1(this)));
        B0();
        com.onetrust.otpublishers.headless.databinding.b bVar3 = this.a;
        Intrinsics.checkNotNull(bVar3);
        bVar3.b.d.setLayoutManager(new LinearLayoutManager(requireContext()));
        C0();
    }

    public final void q0(Boolean bool) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        com.onetrust.otpublishers.headless.databinding.g gVar = bVar.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVarA = ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).v())).c().a();
        Intrinsics.checkNotNullExpressionValue(mVarA, "getFilterIconProperty(...)");
        if (bool != null) {
            z0(bool.booleanValue());
            String strB = bool.booleanValue() ? mVarA.b() : mVarA.c();
            Intrinsics.checkNotNull(strB);
            gVar.c.setContentDescription(strB + " " + mVarA.a());
            return;
        }
        z0(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).x());
        String strB2 = ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).x() ? mVarA.b() : mVarA.c();
        Intrinsics.checkNotNull(strB2);
        gVar.c.setContentDescription(strB2 + " " + mVarA.a());
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVarB = ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).v())).b();
        String strH = zVarB != null ? zVarB.H() : null;
        if (strH == null || strH.length() == 0) {
            return;
        }
        ImageView imageView = gVar.c;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVarB2 = ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).v())).b();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(zVarB2 != null ? zVarB2.H() : null, imageView);
    }

    public final void r0(List<String> list) {
        OTConfiguration oTConfiguration = this.d;
        a2 a2Var = new a2();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        a2Var.setArguments(bundle);
        a2Var.k = Collections.unmodifiableList(list);
        a2Var.l = Collections.unmodifiableList(list);
        a2Var.o = oTConfiguration;
        Intrinsics.checkNotNullExpressionValue(a2Var, "newInstance(...)");
        this.i = a2Var;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).c;
        a2 a2Var2 = null;
        if (oTPublishersHeadlessSDK != null) {
            a2 a2Var3 = this.i;
            if (a2Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
                a2Var3 = null;
            }
            a2Var3.i = oTPublishersHeadlessSDK;
        }
        a2 a2Var4 = this.i;
        if (a2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otSdkListFilterFragment");
        } else {
            a2Var2 = a2Var4;
        }
        a2Var2.j = new a2.a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.k1
            @Override // com.onetrust.otpublishers.headless.UI.fragment.a2.a
            public final void a(List list2, boolean z) {
                r1.p0(this.a, list2, z);
            }
        };
    }

    public final void s0(boolean z) {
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

    public final void v0() {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        searchView.setIconifiedByDefault(false);
        searchView.onActionViewExpanded();
        searchView.clearFocus();
        searchView.setOnQueryTextListener(new a());
        searchView.setOnCloseListener(new SearchView.l() { // from class: com.onetrust.otpublishers.headless.UI.fragment.m1
            public final boolean a() {
                return r1.t0(this.a);
            }
        });
    }

    public final void w0(com.onetrust.otpublishers.headless.UI.DataModels.h hVar) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        SearchView searchView = bVar.b.j;
        String strH = hVar.d().h();
        if (strH != null && strH.length() != 0) {
            searchView.setQueryHint(hVar.d().h());
        }
        EditText editText = (EditText) searchView.findViewById(i.f.search_src_text);
        String strK = hVar.d().k();
        if (strK != null && strK.length() != 0) {
            editText.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.d().k()));
        }
        String strI = hVar.d().i();
        if (strI != null && strI.length() != 0) {
            editText.setHintTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.d().i()));
        }
        OTLogger.c("OTSDKListFragment", "font " + hVar.d().j());
        Intrinsics.checkNotNull(editText);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = hVar.d().j().a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
        com.onetrust.otpublishers.headless.UI.extensions.n.d(editText, nVarA, this.d);
        com.onetrust.otpublishers.headless.UI.extensions.n.a(editText);
        String strG = hVar.d().g();
        if (strG != null && strG.length() != 0) {
            ((ImageView) searchView.findViewById(i.f.search_mag_icon)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.d().g()), PorterDuff.Mode.SRC_IN);
        }
        String strE = hVar.d().e();
        if (strE != null && strE.length() != 0) {
            ((ImageView) searchView.findViewById(i.f.search_close_btn)).setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.d().e()), PorterDuff.Mode.SRC_IN);
        }
        View viewFindViewById = searchView.findViewById(i.f.search_edit_frame);
        viewFindViewById.setBackgroundResource(mi0.c.ot_search_border);
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVarD = hVar.d();
        String strD = bVarD.d();
        String str = null;
        if (strD == null || strD.length() == 0) {
            strD = null;
        }
        if (strD == null) {
            strD = "0";
        }
        Intrinsics.checkNotNull(strD);
        String strB = bVarD.b();
        if (strB == null || strB.length() == 0) {
            strB = null;
        }
        if (strB == null) {
            strB = hVar.a();
        }
        String strA = bVarD.a();
        if (strA == null || strA.length() == 0) {
            strA = null;
        }
        if (strA == null) {
            strA = "#2D6B6767";
        }
        Intrinsics.checkNotNull(strA);
        String strC = bVarD.c();
        if (strC != null && strC.length() != 0) {
            str = strC;
        }
        if (str == null) {
            str = "20";
        }
        Intrinsics.checkNotNull(str);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(Integer.parseInt(strD), com.onetrust.otpublishers.headless.cmp.ui.b.b(0, strB));
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, strA));
        gradientDrawable.setCornerRadius(Float.parseFloat(str));
        viewFindViewById.setBackground(gradientDrawable);
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(viewFindViewById.getContext())) {
            viewFindViewById.setLayoutDirection(1);
        }
    }

    public final void z0(boolean z) {
        com.onetrust.otpublishers.headless.databinding.b bVar = this.a;
        Intrinsics.checkNotNull(bVar);
        ImageView imageView = bVar.b.c;
        if (((com.onetrust.otpublishers.headless.UI.DataModels.h) ((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).r.getValue()) == null) {
            return;
        }
        String str = z ? ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).r)).d : ((com.onetrust.otpublishers.headless.UI.DataModels.h) com.onetrust.otpublishers.headless.UI.extensions.j.a(((com.onetrust.otpublishers.headless.UI.viewmodel.b) this.b.getValue()).r)).e;
        Intrinsics.checkNotNull(imageView);
        com.onetrust.otpublishers.headless.UI.extensions.g.b(imageView, str);
    }
}
