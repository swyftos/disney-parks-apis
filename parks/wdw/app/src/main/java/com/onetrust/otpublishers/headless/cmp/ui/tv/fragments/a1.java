package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/a1;", "Lcom/google/android/material/bottomsheet/b;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVSDKListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVSDKListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1405:1\n1#2:1406\n*E\n"})
public final class a1 extends com.google.android.material.bottomsheet.b implements View.OnKeyListener, View.OnFocusChangeListener {

    @Nullable
    public static com.onetrust.otpublishers.headless.UI.UIProperty.z H;
    public View A;
    public View B;
    public View C;
    public View D;
    public View E;
    public int F;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.b0 G;

    @Nullable
    public androidx.fragment.app.r a;

    @Nullable
    public t b;
    public RecyclerView c;
    public RelativeLayout d;
    public LinearLayout e;
    public ImageButton f;

    @Nullable
    public ArrayList<String> g = new ArrayList<>();

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s h;
    public TextView i;

    @Nullable
    public c0 j;
    public Button k;
    public Button l;
    public Button m;
    public Button n;
    public Button o;
    public Button p;
    public Button q;
    public ImageButton r;

    @Nullable
    public ArrayList<String> s;

    @Nullable
    public String t;

    @Nullable
    public OTPublishersHeadlessSDK u;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a v;
    public boolean w;
    public TextView x;
    public ImageButton y;
    public Button z;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i == 16) {
                a1.this.dismiss();
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public static final void A0(a1 a1Var) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        RecyclerView recyclerView = a1Var.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(a1Var.F) : null;
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public static final void B0(a1 a1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            a1Var.F0();
        }
    }

    public static final void E0(a1 a1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from Button section.");
            int i = a1Var.F;
            a1Var.w = true;
            c0 c0Var = a1Var.j;
            if (c0Var != null) {
                c0Var.p0();
            }
        }
    }

    public static final void G0(a1 a1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from RV item section.");
            int i = a1Var.F;
            a1Var.w = true;
            c0 c0Var = a1Var.j;
            if (c0Var != null) {
                c0Var.p0();
            }
        }
    }

    public static final void l0(a1 a1Var) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        ImageButton imageButton = a1Var.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setImportantForAccessibility(1);
    }

    public static final void m0(a1 a1Var, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(a1Var.getActivity(), "OT_SDK_LISTonCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(a1Var.requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
    }

    public static final void o0(a1 a1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item in filter section.");
            a1Var.D0();
        }
    }

    public static final void p0(a1 a1Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            Button button = a1Var.m;
            Button button2 = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button = null;
            }
            button.clearFocus();
            Button button3 = a1Var.l;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button3 = null;
            }
            button3.clearFocus();
            Button button4 = a1Var.k;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            } else {
                button2 = button4;
            }
            button2.clearFocus();
        }
    }

    public static final boolean x0(a1 a1Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(a1Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ImageButton imageButton = a1Var.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setImportantForAccessibility(2);
        a1Var.dismiss();
        return true;
    }

    public static final void z0(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void C0(ArrayList<JSONObject> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().a());
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            OTLogger.c("TvSDKListFilter", "JSONException : " + e);
        }
        arrayList.add(jSONObject);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar = this.h;
        if (sVar != null) {
            sVar.b0();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar2 = this.h;
        if (sVar2 != null) {
            sVar2.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r4
  0x0015: PHI (r4v7 android.widget.Button) = (r4v1 android.widget.Button), (r4v3 android.widget.Button), (r4v5 android.widget.Button), (r4v10 android.widget.Button) binds: [B:21:0x004b, B:16:0x0037, B:11:0x0023, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void D0() {
        Button button;
        final Button button2 = null;
        if (Intrinsics.areEqual(this.t, "A_F")) {
            button = this.n;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            } else {
                button2 = button;
            }
        } else if (Intrinsics.areEqual(this.t, "G_L")) {
            button = this.o;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            } else {
                button2 = button;
            }
        } else if (Intrinsics.areEqual(this.t, "M_R")) {
            button = this.p;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            } else {
                button2 = button;
            }
        } else if (Intrinsics.areEqual(this.t, "S_Z")) {
            button = this.q;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button2 = button;
            }
        }
        if (button2 != null) {
            androidx.core.view.r0.v0(button2, 1);
            button2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.y0
                @Override // java.lang.Runnable
                public final void run() {
                    a1.z0(button2);
                }
            }, 300L);
        }
    }

    public final void F0() {
        RecyclerView recyclerView = this.c;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        recyclerView.scrollToPosition(this.F);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
        } else {
            view = view2;
        }
        view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.z0
            @Override // java.lang.Runnable
            public final void run() {
                a1.A0(this.a);
            }
        }, 500L);
    }

    public final void K0() {
        ArrayList<String> arrayList = this.g;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(this, "listener");
        f0 f0Var = new f0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        f0Var.setArguments(bundle);
        if (arrayList != null) {
            f0Var.e = arrayList;
        }
        Intrinsics.checkNotNullParameter(this, "actionListener");
        f0Var.c = this;
        f0.j = H;
        f0.k = this.G;
        f0Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void a() {
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        ImageButton imageButton = this.f;
        ImageButton imageButton2 = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.q0
            @Override // java.lang.Runnable
            public final void run() {
                a1.l0(this.a);
            }
        });
        ImageButton imageButton3 = this.f;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
        imageButton3.setContentDescription((zVar == null || (oVar = zVar.b0) == null) ? null : oVar.b());
        ImageButton imageButton4 = this.f;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
        } else {
            imageButton2 = imageButton4;
        }
        imageButton2.setAccessibilityDelegate(new a());
    }

    public final void h0(int i, String str) {
        t tVar = this.b;
        if (tVar != null) {
            tVar.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.u, this.v, str, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
        }
    }

    public final void j0(Button button, boolean z, String str, String str2) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        String str3;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
        if (zVar != null && (hVar = zVar.N) != null && (str3 = hVar.d) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button, z, zVar2 != null ? zVar2.N : null, zVar2 != null ? zVar2.Q : null);
                return;
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = H;
        if (zVar3 != null) {
            r0(str, str2, button, zVar3);
        }
    }

    public final void k0(c0 c0Var) {
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        n0VarR.v(mi0.d.ot_sdk_detail_container, c0Var).i((String) null).k();
        c0Var.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.r0
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                a1.p0(this.a, e0Var, aVar);
            }
        });
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        this.a = getActivity();
        this.s = new ArrayList<>();
        this.t = "A_F";
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.w0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                a1.m0(this.a, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.x0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return a1.x0(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009d  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        JSONObject jSONObject;
        ImageButton imageButton;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVar;
        ImageButton imageButton2;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        androidx.fragment.app.r rVar = this.a;
        if (rVar == null) {
            return layoutInflater.inflate(mi0.e.ot_sdk_list_tvfragment, viewGroup, false);
        }
        int i = mi0.e.ot_sdk_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        Intrinsics.checkNotNullParameter(rVar, "context");
        JSONObject jSONObjectC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c(rVar);
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0VarG = jSONObjectC != null ? new com.onetrust.otpublishers.headless.cmp.c(22, rVar).g(jSONObjectC) : null;
        Intrinsics.checkNotNullParameter(rVar, "context");
        SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            hVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "{}");
        if (string2 == null || string2.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (Exception unused) {
                OTLogger.a("OTCMP", 6, "Error parsing Vendor json");
                jSONObject = new JSONObject();
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("vendorListUIData");
        int i2 = Intrinsics.areEqual((jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL)) == null) ? null : Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("showFilterIcon")), Boolean.FALSE) ? 8 : 0;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVar2 = b0VarG != null ? b0VarG.t : null;
        if (mVar2 != null) {
            mVar2.d = i2;
        }
        this.G = b0VarG;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.tv_sdk_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.c = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        View viewFindViewById = viewInflate.findViewById(mi0.d.tv_sdk_main_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.tv_btn_sdk_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.ot_sdk_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (ImageButton) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.tv_sdk_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.tv_btn_sdk_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.k = (Button) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(mi0.d.tv_btn_sdk_accept);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.l = (Button) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(mi0.d.tv_btn_sdk_reject);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.m = (Button) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(mi0.d.ot_sdk_tv_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.r = (ImageButton) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_a_f_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.n = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_g_l_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.o = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_m_r_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.p = (Button) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_s_z_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.q = (Button) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(mi0.d.ot_sdk_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.A = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(mi0.d.ot_tv_sdk_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.z = (Button) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(mi0.d.ot_tv_sdk_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.y = (ImageButton) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.x = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(mi0.d.sdk_list_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.B = viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(mi0.d.sdk_list_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.C = viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(mi0.d.sdk_list_accessibility_focus_bridge_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.D = viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(mi0.d.sdk_list_filter_accessibility_focus_bridge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.E = viewFindViewById20;
        y0();
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = this.G;
        String str = b0Var != null ? b0Var.a : null;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
        String str2 = (zVar2 == null || (cVar = zVar2.A) == null) ? null : cVar.c;
        if (zVar2 != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4 = zVar2.N;
            Intrinsics.checkNotNullExpressionValue(hVar4, "getConfirmMyChoiceProperty(...)");
            String str3 = hVar4.b;
            String strF = hVar4.f();
            Button button = this.k;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar4, button);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar5 = zVar2.L;
            Intrinsics.checkNotNullExpressionValue(hVar5, "getAcceptAllButtonProperty(...)");
            Button button2 = this.l;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar5, button2);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar6 = zVar2.M;
            Intrinsics.checkNotNullExpressionValue(hVar6, "getRejectAllButtonProperty(...)");
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar6, button3);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar7 = zVar2.N;
            Intrinsics.checkNotNullExpressionValue(hVar7, "getConfirmMyChoiceProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2 = zVar2.Q;
            Intrinsics.checkNotNullExpressionValue(sVar2, "getMenuProperty(...)");
            String str4 = hVar7.d;
            if (str4 == null || str4.length() == 0) {
                Button button4 = this.n;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button4 = null;
                }
                r0(str3, strF, button4, zVar2);
                Button button5 = this.o;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button5 = null;
                }
                r0(str3, strF, button5, zVar2);
                Button button6 = this.p;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button6 = null;
                }
                r0(str3, strF, button6, zVar2);
                Button button7 = this.q;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button7 = null;
                }
                r0(str3, strF, button7, zVar2);
                ImageButton imageButton3 = this.r;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton3 = null;
                }
                r0(str3, strF, imageButton3, zVar2);
            } else {
                Button button8 = this.n;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button8 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button8, false, hVar7, sVar2);
                Button button9 = this.o;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button9 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button9, false, hVar7, sVar2);
                Button button10 = this.p;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button10 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button10, false, hVar7, sVar2);
                Button button11 = this.q;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button11 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button11, false, hVar7, sVar2);
                ImageButton imageButton4 = this.r;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton4 = null;
                }
                ImageButton imageButton5 = this.r;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton5 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, imageButton4, v0(imageButton5), hVar7, sVar2);
            }
            ImageButton imageButton6 = this.f;
            if (imageButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton6 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar4, imageButton6, str2);
            ImageButton imageButton7 = this.y;
            if (imageButton7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton7 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar4, imageButton7, str2);
        }
        ImageButton imageButton8 = this.f;
        if (imageButton8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton8 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = H;
        imageButton8.setContentDescription((zVar3 == null || (oVar = zVar3.b0) == null) ? null : oVar.b());
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkMainLyt");
            relativeLayout = null;
        }
        relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
            linearLayout = null;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            view = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = H;
        view.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, (zVar4 == null || (sVar = zVar4.Q) == null) ? null : sVar.a));
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
        View view2 = this.A;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
            view2 = null;
        }
        view2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = H;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = zVar5 != null ? zVar5.O : null;
        ImageButton imageButton9 = this.y;
        if (imageButton9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton9 = null;
        }
        imageButton9.setVisibility(iVar != null ? iVar.h.c : 8);
        TextView textView2 = this.x;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
            textView2 = null;
        }
        ImageButton imageButton10 = this.y;
        if (imageButton10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton10 = null;
        }
        textView2.setVisibility(imageButton10.getVisibility());
        String strB = iVar != null ? iVar.h.b() : null;
        ImageButton imageButton11 = this.y;
        if (imageButton11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton11 = null;
        }
        if (imageButton11.getVisibility() == 0 && strB != null && strB.length() != 0) {
            ImageButton imageButton12 = this.y;
            if (imageButton12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton12 = null;
            }
            imageButton12.setContentDescription(strB);
            TextView textView3 = this.x;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
                textView3 = null;
            }
            textView3.setText(strB);
        }
        TextView textView4 = this.x;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
            textView4 = null;
        }
        textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
        String strE = (iVar == null || (hVar3 = iVar.i) == null) ? null : hVar3.e();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
            Button button12 = this.z;
            if (button12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button12 = null;
            }
            button12.setText(strE);
            Button button13 = this.z;
            if (button13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button13 = null;
            }
            button13.setVisibility(0);
            if (iVar != null && iVar.g) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar8 = iVar.i;
                String strF2 = hVar8 != null ? hVar8.f() : null;
                Button button14 = this.z;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button14 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.c(button14, strF2, str);
            } else if (iVar != null && (hVar2 = iVar.i) != null) {
                Button button15 = this.z;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button15 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar2, button15);
            }
        }
        TextView textView5 = this.i;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView5 = null;
        }
        textView5.setVisibility(0);
        TextView textView6 = this.i;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView6 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var2 = this.G;
        textView6.setText(b0Var2 != null ? b0Var2.f : null);
        ImageButton imageButton13 = this.f;
        if (imageButton13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton13 = null;
        }
        imageButton13.setNextFocusUpId(mi0.d.ot_sdk_back);
        androidx.fragment.app.r rVar2 = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar3 = (rVar2 == null || (zVar = H) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s(rVar2, this, this.g, zVar);
        this.h = sVar3;
        ArrayList<JSONObject> arrayListG0 = sVar3 != null ? sVar3.g0() : null;
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.h);
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var3 = this.G;
        if (b0Var3 == null || (mVar = b0Var3.t) == null || 8 != mVar.d) {
            ImageButton imageButton14 = this.r;
            if (imageButton14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton = null;
            } else {
                imageButton = imageButton14;
            }
            imageButton.setVisibility(0);
        } else {
            ImageButton imageButton15 = this.r;
            if (imageButton15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton2 = null;
            } else {
                imageButton2 = imageButton15;
            }
            imageButton2.setVisibility(8);
        }
        if (arrayListG0 != null && !arrayListG0.isEmpty()) {
            t0(arrayListG0.get(0));
        }
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
        Button button = null;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar != null ? zVar.N : null;
        if (hVar != null) {
            if (view.getId() == mi0.d.tv_btn_sdk_confirm) {
                Button button2 = this.k;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                    button2 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button2, hVar);
            }
            if (view.getId() == mi0.d.tv_btn_sdk_reject) {
                Button button3 = this.m;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button3, hVar);
            }
            if (view.getId() == mi0.d.tv_btn_sdk_accept) {
                Button button4 = this.l;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                    button4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button4, hVar);
            }
            if (view.getId() == mi0.d.ot_tv_alphabet_a_f_sdk) {
                Button button5 = this.n;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button5 = null;
                }
                u0(z, button5, hVar);
            }
            if (view.getId() == mi0.d.ot_tv_alphabet_g_l_sdk) {
                Button button6 = this.o;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button6 = null;
                }
                u0(z, button6, hVar);
            }
            if (view.getId() == mi0.d.ot_tv_alphabet_m_r_sdk) {
                Button button7 = this.p;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button7 = null;
                }
                u0(z, button7, hVar);
            }
            if (view.getId() == mi0.d.ot_tv_alphabet_s_z_sdk) {
                Button button8 = this.q;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button8 = null;
                }
                u0(z, button8, hVar);
            }
            if (view.getId() == mi0.d.ot_sdk_tv_filter) {
                ImageButton imageButton = this.r;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton = null;
                }
                u0(z, imageButton, hVar);
            }
            if (view.getId() == mi0.d.ot_sdk_back) {
                ImageButton imageButton2 = this.f;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                    imageButton2 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
                com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton2, (zVar2 == null || (cVar2 = zVar2.A) == null) ? null : cVar2.c);
            }
            if (view.getId() == mi0.d.ot_tv_sdk_close) {
                ImageButton imageButton3 = this.y;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    imageButton3 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = H;
                com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton3, (zVar3 == null || (cVar = zVar3.A) == null) ? null : cVar.c);
            }
        }
        if (view.getId() == mi0.d.ot_tv_sdk_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = H;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = (zVar4 == null || (iVar2 = zVar4.O) == null) ? null : iVar2.i;
            if (zVar4 == null || (iVar = zVar4.O) == null || !iVar.g) {
                Button button9 = this.z;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                } else {
                    button = button9;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, hVar2);
                return;
            }
            if (hVar2 != null) {
                Button button10 = this.z;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button10 = null;
                }
                String strF = hVar2.f();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = H;
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, button10, hVar2, strF, zVar5 != null ? zVar5.a : null);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        Button button = null;
        if (view.getId() == mi0.d.ot_sdk_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            ArrayList<String> arrayList = this.g;
            ArrayList<String> arrayListB = (arrayList == null || arrayList.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().b(this.a) : this.g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.u;
            if (oTPublishersHeadlessSDK != null) {
                new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).e(arrayListB, oTPublishersHeadlessSDK);
            }
            ImageButton imageButton = this.f;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton = null;
            }
            imageButton.setImportantForAccessibility(2);
            dismiss();
        }
        if (view.getId() == mi0.d.tv_btn_sdk_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            ArrayList<String> arrayList2 = this.g;
            ArrayList<String> arrayListB2 = (arrayList2 == null || arrayList2.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().b(this.a) : this.g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.u;
            if (oTPublishersHeadlessSDK2 != null) {
                new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).e(arrayListB2, oTPublishersHeadlessSDK2);
            }
            h0(43, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
        if ((view.getId() == mi0.d.tv_btn_sdk_accept || view.getId() == mi0.d.tv_btn_sdk_reject || view.getId() == mi0.d.tv_btn_sdk_confirm) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            if (this.w) {
                c0 c0Var = this.j;
                if (c0Var != null) {
                    c0Var.l0();
                }
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar = this.h;
                if (sVar != null) {
                    sVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_sdk_accept && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            h0(41, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (view.getId() == mi0.d.tv_btn_sdk_reject && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            h0(12, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (view.getId() == mi0.d.ot_sdk_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            K0();
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_a_f_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button2 = this.n;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            q0("A_F", button2);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_g_l_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button3 = this.o;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button3 = null;
            }
            q0("G_L", button3);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_m_r_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button4 = this.p;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button4 = null;
            }
            q0("M_R", button4);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_s_z_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button5 = this.q;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            q0("S_Z", button);
        }
        if (view.getId() == mi0.d.ot_tv_sdk_close_button && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.u, this.v, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
            return true;
        }
        if (view.getId() != mi0.d.ot_tv_sdk_close || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.u, this.v, OTConsentInteractionType.SDK_LIST_CLOSE, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h());
        return true;
    }

    public final void onStart() {
        Window window;
        String str;
        super/*androidx.fragment.app.l*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
        if (zVar == null || (str = zVar.a) == null) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, com.onetrust.otpublishers.headless.UI.Helper.j.l(str)));
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        boolean zN;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        androidx.fragment.app.r rVar = this.a;
        if (rVar == null) {
            zN = false;
        } else if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) == null) {
            return;
        } else {
            zN = com.onetrust.otpublishers.headless.accessibility.d.n(rVar);
        }
        boolean z = zN;
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView = null;
        }
        androidx.core.view.r0.o0(textView, true);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
        String str = zVar != null ? zVar.q : null;
        if (str == null) {
            str = "";
        }
        String str2 = zVar != null ? zVar.x : null;
        if (str2 == null) {
            str2 = "Selected";
        }
        String str3 = str2;
        Button button = this.n;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button = null;
        }
        Button button2 = this.n;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button2 = null;
        }
        boolean zIsFocused = button2.isFocused();
        Button button3 = this.n;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button3 = null;
        }
        button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "A_F", z, zIsFocused, v0(button3), str3));
        Button button4 = this.o;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button4 = null;
        }
        Button button5 = this.o;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button5 = null;
        }
        boolean zIsFocused2 = button5.isFocused();
        Button button6 = this.o;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button6 = null;
        }
        button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "G_L", z, zIsFocused2, v0(button6), str3));
        Button button7 = this.p;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button7 = null;
        }
        Button button8 = this.p;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button8 = null;
        }
        boolean zIsFocused3 = button8.isFocused();
        Button button9 = this.p;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button9 = null;
        }
        button7.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "M_R", z, zIsFocused3, v0(button9), str3));
        Button button10 = this.q;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button10 = null;
        }
        Button button11 = this.q;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button11 = null;
        }
        boolean zIsFocused4 = button11.isFocused();
        Button button12 = this.q;
        if (button12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button12 = null;
        }
        button10.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "S_Z", z, zIsFocused4, v0(button12), str3));
        a();
        ImageButton imageButton = this.r;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton = null;
        }
        ImageButton imageButton2 = this.r;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton2 = null;
        }
        imageButton.setSelected(v0(imageButton2));
        ImageButton imageButton3 = this.r;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
        String str4 = zVar2 != null ? zVar2.t : null;
        String str5 = str4 != null ? str4 : "";
        ImageButton imageButton4 = this.r;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton4 = null;
        }
        boolean zIsFocused5 = imageButton4.isFocused();
        ImageButton imageButton5 = this.r;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton5 = null;
        }
        imageButton3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(str5, z, zIsFocused5, v0(imageButton5), str3));
        Button button13 = this.l;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button13 = null;
        }
        button13.setAccessibilityDelegate(new i0(this));
        Button button14 = this.m;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button14 = null;
        }
        button14.setAccessibilityDelegate(new j0(this));
        Button button15 = this.k;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button15 = null;
        }
        button15.setAccessibilityDelegate(new k0(this));
        Button button16 = this.z;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button16 = null;
        }
        button16.setAccessibilityDelegate(new l0(this));
        ImageButton imageButton6 = this.y;
        if (imageButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton6 = null;
        }
        imageButton6.setAccessibilityDelegate(new m0(this));
        Button button17 = this.n;
        if (button17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button17 = null;
        }
        button17.setAccessibilityDelegate(new n0(this));
        Button button18 = this.o;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button18 = null;
        }
        button18.setAccessibilityDelegate(new o0(this));
        Button button19 = this.p;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button19 = null;
        }
        button19.setAccessibilityDelegate(new p0(this));
        Button button20 = this.q;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button20 = null;
        }
        button20.setAccessibilityDelegate(new g0(this));
        ImageButton imageButton7 = this.r;
        if (imageButton7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton7 = null;
        }
        imageButton7.setAccessibilityDelegate(new h0(this));
        androidx.fragment.app.r rVar2 = this.a;
        if (rVar2 != null) {
            Intrinsics.checkNotNullParameter(rVar2, "context");
            Object systemService = rVar2.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                Intrinsics.checkNotNullParameter(rVar2, "context");
                Object systemService2 = rVar2.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService2;
                if (!accessibilityManager.isEnabled()) {
                    accessibilityManager = null;
                }
                if (accessibilityManager == null) {
                    return;
                }
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(16384);
                StringBuilder sb = new StringBuilder();
                TextView textView2 = this.i;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView2 = null;
                }
                androidx.core.view.r0.o0(textView2, true);
                TextView textView3 = this.i;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView3 = null;
                }
                sb.append(textView3.getText());
                sb.append(". ");
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = H;
                sb.append(zVar3 != null ? zVar3.u : null);
                accessibilityEventObtain.setContentDescription(sb);
                accessibilityEventObtain.getText().add(sb);
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
        }
    }

    public final void q0(String str, Button button) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar5;
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.t = str;
            ArrayList<String> arrayList = this.s;
            if (arrayList != null) {
                arrayList.add(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
            j0(button, true, (zVar == null || (sVar2 = zVar.Q) == null) ? null : sVar2.e, (zVar == null || (sVar = zVar.Q) == null) ? null : sVar.f);
        } else {
            ArrayList<String> arrayList2 = this.s;
            if (arrayList2 != null) {
                arrayList2.remove(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
            j0(button, false, (zVar2 == null || (sVar5 = zVar2.Q) == null) ? null : sVar5.e, (zVar2 == null || (sVar4 = zVar2.Q) == null) ? null : sVar4.f);
            ArrayList<String> arrayList3 = this.s;
            Intrinsics.checkNotNull(arrayList3);
            if (arrayList3.size() == 0) {
                this.t = "A_F";
            } else {
                ArrayList<String> arrayList4 = this.s;
                Intrinsics.checkNotNull(arrayList4);
                if (!CollectionsKt.contains(arrayList4, this.t)) {
                    ArrayList<String> arrayList5 = this.s;
                    Intrinsics.checkNotNull(arrayList5);
                    ArrayList<String> arrayList6 = this.s;
                    Intrinsics.checkNotNull(arrayList6);
                    this.t = arrayList5.get(arrayList6.size() - 1);
                }
            }
        }
        ArrayList<String> arrayList7 = this.s;
        if (arrayList7 != null && (sVar3 = this.h) != null) {
            Intrinsics.checkNotNullParameter(arrayList7, "alphabetBracket");
            sVar3.f = arrayList7;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar6 = this.h;
        ArrayList<JSONObject> arrayListG0 = sVar6 != null ? sVar6.g0() : null;
        if (arrayListG0 != null && arrayListG0.isEmpty()) {
            C0(arrayListG0);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar7 = this.h;
        if (sVar7 != null) {
            sVar7.d = 0;
        }
        if (sVar7 != null) {
            sVar7.notifyDataSetChanged();
        }
        if (arrayListG0 == null || arrayListG0.isEmpty()) {
            return;
        }
        t0(arrayListG0.get(0));
    }

    public final void r0(String str, String str2, View view, com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (v0(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = zVar.Q;
                str2 = sVar.f;
                view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, sVar.e));
            }
            androidx.core.widget.e.c((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2)));
        }
    }

    public final void s0(@NotNull ArrayList<String> arrayList) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        Intrinsics.checkNotNullParameter(arrayList, "updatedPurposes");
        this.g = arrayList;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar = this.h;
        if (sVar != null) {
            Intrinsics.checkNotNullParameter(arrayList, "selectedMap");
            sVar.c = arrayList;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
        if (zVar != null && (hVar = zVar.N) != null) {
            ImageButton imageButton = this.r;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton = null;
            }
            u0(false, imageButton, hVar);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar2 = this.h;
        ArrayList<JSONObject> arrayListG0 = sVar2 != null ? sVar2.g0() : null;
        if (arrayListG0 == null || !arrayListG0.isEmpty()) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar3 = this.h;
            if (sVar3 != null) {
                sVar3.d = 0;
            }
            if (sVar3 != null) {
                sVar3.notifyDataSetChanged();
            }
            if (arrayListG0 != null && !arrayListG0.isEmpty()) {
                t0(arrayListG0.get(0));
            }
        } else {
            C0(arrayListG0);
        }
        ImageButton imageButton2 = this.r;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton2 = null;
        }
        ImageButton imageButton3 = this.r;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton3 = null;
        }
        imageButton2.setSelected(v0(imageButton3));
        androidx.fragment.app.r rVar = this.a;
        if (rVar == null || !com.onetrust.otpublishers.headless.accessibility.d.k(rVar)) {
            return;
        }
        ImageButton imageButton4 = this.r;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton4 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
        String str = zVar2 != null ? zVar2.t : null;
        if (str == null) {
            str = "";
        } else {
            Intrinsics.checkNotNull(str);
        }
        ImageButton imageButton5 = this.r;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton5 = null;
        }
        boolean zIsFocused = imageButton5.isFocused();
        ImageButton imageButton6 = this.r;
        if (imageButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton6 = null;
        }
        boolean zV0 = v0(imageButton6);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = H;
        String str2 = zVar3 != null ? zVar3.x : null;
        if (str2 == null) {
            str2 = "Selected";
        } else {
            Intrinsics.checkNotNull(str2);
        }
        imageButton4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(str, true, zIsFocused, zV0, str2));
    }

    public final void t0(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.v;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.u;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_DETAIL_FRAGMENT, "fragmentTag");
        Intrinsics.checkNotNullParameter(jSONObject, "firstSDKDetail");
        c0 c0Var = new c0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        c0Var.setArguments(bundle);
        c0Var.n = this;
        Intrinsics.checkNotNullParameter(jSONObject, "sdkDetails");
        c0Var.m = jSONObject;
        c0Var.q = aVar;
        c0Var.r = oTPublishersHeadlessSDK;
        this.j = c0Var;
        c0.v = H;
        c0.w = this.G;
        k0(c0Var);
    }

    public final void u0(boolean z, View view, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar3;
        Drawable background;
        String str;
        String str2;
        androidx.fragment.app.r rVar = this.a;
        str = null;
        String str3 = null;
        str = null;
        String str4 = null;
        if (rVar == null || !com.onetrust.otpublishers.headless.accessibility.d.k(rVar)) {
            z2 = z;
        } else {
            String str5 = "Selected";
            String str6 = "";
            if (view instanceof Button) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = H;
                String str7 = zVar != null ? zVar.q : null;
                if (str7 == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(str7);
                    str = str7;
                }
                String string = ((Button) view).getText().toString();
                boolean zV0 = v0(view);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = H;
                String str8 = zVar2 != null ? zVar2.x : null;
                if (str8 == null) {
                    str2 = "Selected";
                } else {
                    Intrinsics.checkNotNull(str8);
                    str2 = str8;
                }
                z2 = z;
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, string, true, z2, zV0, str2));
            } else {
                z2 = z;
                if (view instanceof ImageButton) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = H;
                    String str9 = zVar3 != null ? zVar3.t : null;
                    if (str9 != null) {
                        Intrinsics.checkNotNull(str9);
                        str6 = str9;
                    }
                    ImageButton imageButton = this.r;
                    if (imageButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                        imageButton = null;
                    }
                    boolean zV1 = v0(imageButton);
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = H;
                    String str10 = zVar4 != null ? zVar4.x : null;
                    if (str10 != null) {
                        Intrinsics.checkNotNull(str10);
                        str5 = str10;
                    }
                    view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(str6, true, z2, zV1, str5));
                }
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = H;
                com.onetrust.otpublishers.headless.UI.Helper.j.h(true, view, false, zVar5 != null ? zVar5.N : null, zVar5 != null ? zVar5.Q : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.i) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.j)) {
                return;
            }
            if (view != null && (background = view.getBackground()) != null) {
                background.setTint(Color.parseColor(hVar.i));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(hVar.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    androidx.core.widget.e.c((ImageView) view, ColorStateList.valueOf(Color.parseColor(hVar.j)));
                    return;
                }
                return;
            }
        }
        if (!v0(view)) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6 = H;
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, view, false, zVar6 != null ? zVar6.N : null, zVar6 != null ? zVar6.Q : null);
                return;
            }
            view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16711936, hVar.b));
            if (view instanceof Button) {
                ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.f()));
                return;
            } else {
                if (view instanceof ImageButton) {
                    androidx.core.widget.e.c((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.f())));
                    return;
                }
                return;
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7 = H;
            com.onetrust.otpublishers.headless.UI.Helper.j.h(false, view, true, zVar7 != null ? zVar7.N : null, zVar7 != null ? zVar7.Q : null);
            return;
        }
        Drawable background2 = view.getBackground();
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar8 = H;
        background2.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16711936, (zVar8 == null || (sVar3 = zVar8.Q) == null) ? null : sVar3.e));
        if (view instanceof Button) {
            Button button = (Button) view;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar9 = H;
            if (zVar9 != null && (sVar2 = zVar9.Q) != null) {
                str3 = sVar2.f;
            }
            button.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str3));
            return;
        }
        if (view instanceof ImageButton) {
            ImageView imageView = (ImageView) view;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar10 = H;
            if (zVar10 != null && (sVar = zVar10.Q) != null) {
                str4 = sVar.f;
            }
            androidx.core.widget.e.c(imageView, ColorStateList.valueOf(Color.parseColor(str4)));
        }
    }

    public final boolean v0(View view) {
        if (view instanceof Button) {
            Button button = (Button) view;
            return w0(button, "A_F", "A") || w0(button, "G_L", "G") || w0(button, "M_R", "M") || w0(button, "S_Z", "S");
        }
        ArrayList<String> arrayList = this.g;
        return arrayList != null && (arrayList.isEmpty() ^ true);
    }

    public final boolean w0(Button button, String str, String str2) {
        ArrayList<String> arrayList = this.s;
        return arrayList != null && arrayList.contains(str) && StringsKt.startsWith$default(button.getText().toString(), str2, false, 2, (Object) null);
    }

    public final void y0() {
        androidx.fragment.app.r rVar = this.a;
        View view = null;
        if (rVar != null && com.onetrust.otpublishers.headless.accessibility.d.m(rVar)) {
            View view2 = this.B;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.C;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.D;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
                view4 = null;
            }
            view4.setVisibility(0);
            View view5 = this.E;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
                view5 = null;
            }
            view5.setVisibility(0);
            Button button = this.k;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button = null;
            }
            button.setNextFocusLeftId(mi0.d.sdk_list_accessibility_focus_bridge_right);
            Button button2 = this.l;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button2 = null;
            }
            button2.setNextFocusLeftId(mi0.d.sdk_list_accessibility_focus_bridge_right);
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button3 = null;
            }
            button3.setNextFocusLeftId(mi0.d.sdk_list_accessibility_focus_bridge_right);
        }
        ImageButton imageButton = this.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        Button button4 = this.m;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button4 = null;
        }
        button4.setOnKeyListener(this);
        Button button5 = this.l;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button5 = null;
        }
        button5.setOnKeyListener(this);
        Button button6 = this.k;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button6 = null;
        }
        button6.setOnKeyListener(this);
        ImageButton imageButton2 = this.r;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton2 = null;
        }
        imageButton2.setOnKeyListener(this);
        Button button7 = this.n;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button7 = null;
        }
        button7.setOnKeyListener(this);
        Button button8 = this.o;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button8 = null;
        }
        button8.setOnKeyListener(this);
        Button button9 = this.p;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button9 = null;
        }
        button9.setOnKeyListener(this);
        Button button10 = this.q;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button10 = null;
        }
        button10.setOnKeyListener(this);
        ImageButton imageButton3 = this.f;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton3 = null;
        }
        imageButton3.setOnFocusChangeListener(this);
        Button button11 = this.m;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button11 = null;
        }
        button11.setOnFocusChangeListener(this);
        Button button12 = this.l;
        if (button12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button12 = null;
        }
        button12.setOnFocusChangeListener(this);
        Button button13 = this.k;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button13 = null;
        }
        button13.setOnFocusChangeListener(this);
        ImageButton imageButton4 = this.r;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton4 = null;
        }
        imageButton4.setOnFocusChangeListener(this);
        Button button14 = this.n;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button14 = null;
        }
        button14.setOnFocusChangeListener(this);
        Button button15 = this.o;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button15 = null;
        }
        button15.setOnFocusChangeListener(this);
        Button button16 = this.p;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button16 = null;
        }
        button16.setOnFocusChangeListener(this);
        Button button17 = this.q;
        if (button17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button17 = null;
        }
        button17.setOnFocusChangeListener(this);
        Button button18 = this.z;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button18 = null;
        }
        button18.setOnFocusChangeListener(this);
        Button button19 = this.z;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button19 = null;
        }
        button19.setOnKeyListener(this);
        ImageButton imageButton5 = this.y;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton5 = null;
        }
        imageButton5.setOnKeyListener(this);
        ImageButton imageButton6 = this.y;
        if (imageButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton6 = null;
        }
        imageButton6.setOnFocusChangeListener(this);
        View view6 = this.B;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
            view6 = null;
        }
        view6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view7, boolean z) {
                a1.B0(this.a, view7, z);
            }
        });
        View view7 = this.C;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
            view7 = null;
        }
        view7.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view8, boolean z) {
                a1.E0(this.a, view8, z);
            }
        });
        View view8 = this.D;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
            view8 = null;
        }
        view8.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.u0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view9, boolean z) {
                a1.G0(this.a, view9, z);
            }
        });
        View view9 = this.E;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
        } else {
            view = view9;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.v0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view10, boolean z) {
                a1.o0(this.a, view10, z);
            }
        });
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.s sVar;
        if (i == 24 && (sVar = this.h) != null) {
            sVar.notifyDataSetChanged();
        }
        if (i == 22) {
            Button button = this.k;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button = null;
            }
            button.requestFocus();
        }
    }
}
