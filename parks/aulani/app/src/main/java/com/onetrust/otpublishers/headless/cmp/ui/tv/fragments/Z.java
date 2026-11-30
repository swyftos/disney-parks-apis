package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/Z;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Z extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public static com.onetrust.otpublishers.headless.UI.UIProperty.u H;
    public static boolean I;
    public View A;
    public View B;
    public View C;
    public View D;
    public View E;
    public int F;
    public com.onetrust.otpublishers.headless.UI.UIProperty.w G;
    public FragmentActivity a;
    public I b;
    public RecyclerView c;
    public RelativeLayout d;
    public LinearLayout e;
    public ImageButton f;
    public ArrayList<String> g = new ArrayList<>();
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f h;
    public TextView i;
    public M j;
    public Button k;
    public Button l;
    public Button m;
    public Button n;
    public Button o;
    public Button p;
    public Button q;
    public ImageButton r;
    public ArrayList<String> s;
    public String t;
    public OTPublishersHeadlessSDK u;
    public com.onetrust.otpublishers.headless.Internal.Event.a v;
    public boolean w;
    public TextView x;
    public ImageButton y;
    public Button z;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            if (i == 16) {
                Z.this.dismiss();
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public static final void a(Z z, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) z.getActivity(), "OT_SDK_LISTonCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(z.requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.a = getActivity();
        this.s = new ArrayList<>();
        this.t = "A_F";
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Z.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return Z.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:265:0x053a A[PHI: r2
  0x053a: PHI (r2v21 android.view.View) = (r2v13 android.view.View), (r2v17 android.view.View), (r2v19 android.view.View), (r2v46 android.view.View) binds: [B:284:0x056d, B:281:0x0565, B:272:0x054d, B:262:0x0532] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:283:0x056b  */
    /* JADX WARN: Code duplicated, block: B:285:0x056f  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        JSONObject jSONObject;
        boolean z2;
        View view;
        View view2;
        LinearLayout linearLayout;
        Button button;
        Button button2;
        Button button3;
        View view3;
        ImageButton imageButton;
        int i;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        ImageButton imageButton2;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        C0202c c0202c;
        C0202c c0202c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return layoutInflater.inflate(R.layout.ot_sdk_list_tvfragment, viewGroup, false);
        }
        int i2 = R.layout.ot_sdk_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i2, viewGroup, false) : layoutInflater.inflate(i2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        JSONObject jSONObjectB = com.onetrust.otpublishers.headless.cmp.ui.tv.d.b(fragmentActivity);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVarA = jSONObjectB != null ? new com.onetrust.otpublishers.headless.cmp.c(22, fragmentActivity).a(jSONObjectB) : null;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            hVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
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
        int i3 = Intrinsics.areEqual((jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL)) == null) ? null : Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("showFilterIcon")), Boolean.FALSE) ? 8 : 0;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = wVarA != null ? wVarA.t : null;
        if (hVar3 != null) {
            hVar3.d = i3;
        }
        this.G = wVarA;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_sdk_list);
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
        View viewFindViewById = viewInflate.findViewById(R.id.tv_sdk_main_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tv_btn_sdk_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ot_sdk_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (ImageButton) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_sdk_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.tv_btn_sdk_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.k = (Button) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.tv_btn_sdk_accept);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.l = (Button) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.tv_btn_sdk_reject);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.m = (Button) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.ot_sdk_tv_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.r = (ImageButton) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ot_tv_alphabet_a_f_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.n = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.ot_tv_alphabet_g_l_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.o = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.ot_tv_alphabet_m_r_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.p = (Button) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.ot_tv_alphabet_s_z_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.q = (Button) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.ot_sdk_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.A = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.ot_tv_sdk_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.z = (Button) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.ot_tv_sdk_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.y = (ImageButton) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.x = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.sdk_list_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.B = viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R.id.sdk_list_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.C = viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R.id.sdk_list_accessibility_focus_bridge_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.D = viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R.id.sdk_list_filter_accessibility_focus_bridge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.E = viewFindViewById20;
        ImageButton imageButton3 = this.r;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(imageButton3, R.id.ot_sdk_tv_filter);
        ImageButton imageButton4 = this.f;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton4 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton4, R.id.ot_sdk_back);
        ImageButton imageButton5 = this.y;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton5 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(imageButton5, R.id.ot_tv_sdk_close);
        b();
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.G;
        String str = wVar != null ? wVar.a : null;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
        String str2 = (uVar2 == null || (c = uVar2.A) == null) ? null : c.c;
        if (uVar2 != null) {
            C0202c c0202c3 = uVar2.N;
            Intrinsics.checkNotNullExpressionValue(c0202c3, "getConfirmMyChoiceProperty(...)");
            String str3 = c0202c3.b;
            String strE = c0202c3.e();
            Button button4 = this.k;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button4 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c3, button4);
            C0202c c0202c4 = uVar2.L;
            Intrinsics.checkNotNullExpressionValue(c0202c4, "getAcceptAllButtonProperty(...)");
            Button button5 = this.l;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button5 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c4, button5);
            C0202c c0202c5 = uVar2.M;
            Intrinsics.checkNotNullExpressionValue(c0202c5, "getRejectAllButtonProperty(...)");
            Button button6 = this.m;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button6 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c5, button6);
            C0202c c0202c6 = uVar2.N;
            Intrinsics.checkNotNullExpressionValue(c0202c6, "getConfirmMyChoiceProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = uVar2.Q;
            Intrinsics.checkNotNullExpressionValue(nVar2, "getMenuProperty(...)");
            String str4 = c0202c6.d;
            if (str4 == null || str4.length() == 0) {
                Button button7 = this.n;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button7 = null;
                }
                a(str3, strE, button7, uVar2);
                Button button8 = this.o;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button8 = null;
                }
                a(str3, strE, button8, uVar2);
                Button button9 = this.p;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button9 = null;
                }
                a(str3, strE, button9, uVar2);
                Button button10 = this.q;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button10 = null;
                }
                a(str3, strE, button10, uVar2);
                ImageButton imageButton6 = this.r;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton6 = null;
                }
                a(str3, strE, imageButton6, uVar2);
            } else {
                Button button11 = this.n;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button11 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button11, false, c0202c6, nVar2);
                Button button12 = this.o;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button12 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button12, false, c0202c6, nVar2);
                Button button13 = this.p;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button13 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button13, false, c0202c6, nVar2);
                Button button14 = this.q;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button14 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button14, false, c0202c6, nVar2);
                ImageButton imageButton7 = this.r;
                if (imageButton7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton7 = null;
                }
                ImageButton imageButton8 = this.r;
                if (imageButton8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton8 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) imageButton7, a(imageButton8), c0202c6, nVar2);
            }
            ImageButton imageButton9 = this.f;
            if (imageButton9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton9 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c3, (ImageView) imageButton9, str2);
            ImageButton imageButton10 = this.y;
            if (imageButton10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton10 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c3, (ImageView) imageButton10, str2);
        }
        ImageButton imageButton11 = this.f;
        if (imageButton11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton11 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = H;
        imageButton11.setContentDescription((uVar3 == null || (jVar = uVar3.b0) == null) ? null : jVar.b());
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkMainLyt");
            relativeLayout = null;
        }
        relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
            linearLayout2 = null;
        }
        linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
        View view4 = this.c;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            view4 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = H;
        view4.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, (uVar4 == null || (nVar = uVar4.Q) == null) ? null : nVar.a));
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
        View view5 = this.A;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
            view5 = null;
        }
        view5.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = H;
        C0203d c0203d = uVar5 != null ? uVar5.O : null;
        ImageButton imageButton12 = this.y;
        if (imageButton12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton12 = null;
        }
        imageButton12.setVisibility(c0203d != null ? c0203d.h.c : 8);
        TextView textView2 = this.x;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
            textView2 = null;
        }
        ImageButton imageButton13 = this.y;
        if (imageButton13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton13 = null;
        }
        textView2.setVisibility(imageButton13.getVisibility());
        String strB = c0203d != null ? c0203d.h.b() : null;
        ImageButton imageButton14 = this.y;
        if (imageButton14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton14 = null;
        }
        if (imageButton14.getVisibility() == 0 && strB != null && strB.length() != 0) {
            ImageButton imageButton15 = this.y;
            if (imageButton15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton15 = null;
            }
            imageButton15.setContentDescription(strB);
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
        textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
        String strD = (c0203d == null || (c0202c2 = c0203d.i) == null) ? null : c0202c2.d();
        if (com.onetrust.otpublishers.headless.Internal.d.d(strD)) {
            z2 = true;
        } else {
            Button button15 = this.z;
            if (button15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button15 = null;
            }
            button15.setText(strD);
            Button button16 = this.z;
            if (button16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button16 = null;
            }
            button16.setVisibility(0);
            if (c0203d != null) {
                z2 = true;
                if (c0203d.g) {
                    C0202c c0202c7 = c0203d.i;
                    String strE2 = c0202c7 != null ? c0202c7.e() : null;
                    Button button17 = this.z;
                    if (button17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button17 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(button17, strE2, str);
                }
            } else {
                z2 = true;
            }
            if (c0203d != null && (c0202c = c0203d.i) != null) {
                Button button18 = this.z;
                if (button18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button18 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, button18);
            }
        }
        TextView textView5 = this.i;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView5 = null;
        }
        textView5.setVisibility(0);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Object systemService = contextRequireContext.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        boolean z4 = accessibilityManager != null ? z2 : false;
        ImageButton imageButton16 = this.y;
        if (imageButton16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton16 = null;
        }
        if (imageButton16.getVisibility() == 0) {
            view = this.y;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                view2 = null;
            } else {
                view2 = view;
            }
        } else {
            Button button19 = this.z;
            if (button19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button19 = null;
            }
            if (button19.getVisibility() == 0) {
                view = this.z;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    view2 = null;
                } else {
                    view2 = view;
                }
            } else if (z4) {
                TextView textView6 = this.i;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView6 = null;
                }
                if (textView6.getVisibility() == 0) {
                    view = this.i;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                        view2 = null;
                    } else {
                        view2 = view;
                    }
                } else {
                    view = this.y;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                        view2 = null;
                    } else {
                        view2 = view;
                    }
                }
            } else {
                view = this.y;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    view2 = null;
                } else {
                    view2 = view;
                }
            }
        }
        List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
            linearLayout = null;
        } else {
            linearLayout = linearLayout3;
        }
        Button button20 = this.k;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button = null;
        } else {
            button = button20;
        }
        Button button21 = this.l;
        if (button21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button2 = null;
        } else {
            button2 = button21;
        }
        Button button22 = this.m;
        if (button22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button3 = null;
        } else {
            button3 = button22;
        }
        View view6 = this.A;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
            view3 = null;
        } else {
            view3 = view6;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = H;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout, button, button2, button3, view2, view3, uVar6, resources, null);
        TextView textView7 = this.i;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView7 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar2 = this.G;
        textView7.setText(wVar2 != null ? wVar2.f : null);
        ImageButton imageButton17 = this.f;
        if (imageButton17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton17 = null;
        }
        imageButton17.setNextFocusUpId(R.id.ot_sdk_back);
        FragmentActivity fragmentActivity2 = this.a;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = (fragmentActivity2 == null || (uVar = H) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f(fragmentActivity2, this, this.g, uVar);
        this.h = fVar;
        ArrayList<JSONObject> arrayListB = fVar != null ? fVar.b() : null;
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView3 = null;
        }
        recyclerView3.setAdapter(this.h);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar3 = this.G;
        if (wVar3 == null || (hVar2 = wVar3.t) == null || 8 != hVar2.d) {
            ImageButton imageButton18 = this.r;
            if (imageButton18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton = null;
            } else {
                imageButton = imageButton18;
            }
            i = 0;
            imageButton.setVisibility(0);
        } else {
            ImageButton imageButton19 = this.r;
            if (imageButton19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton2 = null;
            } else {
                imageButton2 = imageButton19;
            }
            imageButton2.setVisibility(8);
            i = 0;
        }
        if (arrayListB != null && !arrayListB.isEmpty()) {
            a(arrayListB.get(i));
        }
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        C0203d c0203d;
        C0203d c0203d2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
        Button button = null;
        C0202c c0202c = uVar != null ? uVar.N : null;
        if (c0202c != null) {
            if (view.getId() == R.id.tv_btn_sdk_confirm) {
                Button button2 = this.k;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                    button2 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, c0202c);
            }
            if (view.getId() == R.id.tv_btn_sdk_reject) {
                Button button3 = this.m;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button3, c0202c);
            }
            if (view.getId() == R.id.tv_btn_sdk_accept) {
                Button button4 = this.l;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                    button4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button4, c0202c);
            }
            if (view.getId() == R.id.ot_tv_alphabet_a_f_sdk) {
                Button button5 = this.n;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button5 = null;
                }
                a(z, button5, c0202c);
            }
            if (view.getId() == R.id.ot_tv_alphabet_g_l_sdk) {
                Button button6 = this.o;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button6 = null;
                }
                a(z, button6, c0202c);
            }
            if (view.getId() == R.id.ot_tv_alphabet_m_r_sdk) {
                Button button7 = this.p;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button7 = null;
                }
                a(z, button7, c0202c);
            }
            if (view.getId() == R.id.ot_tv_alphabet_s_z_sdk) {
                Button button8 = this.q;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button8 = null;
                }
                a(z, button8, c0202c);
            }
            if (view.getId() == R.id.ot_sdk_tv_filter) {
                ImageButton imageButton = this.r;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton = null;
                }
                a(z, imageButton, c0202c);
            }
            if (view.getId() == R.id.ot_sdk_back) {
                ImageButton imageButton2 = this.f;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                    imageButton2 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton2, (uVar2 == null || (c2 = uVar2.A) == null) ? null : c2.c);
            }
            if (view.getId() == R.id.ot_tv_sdk_close) {
                ImageButton imageButton3 = this.y;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    imageButton3 = null;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = H;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton3, (uVar3 == null || (c = uVar3.A) == null) ? null : c.c);
            }
        }
        if (view.getId() == R.id.ot_tv_sdk_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = H;
            C0202c c0202c2 = (uVar4 == null || (c0203d2 = uVar4.O) == null) ? null : c0203d2.i;
            if (uVar4 == null || (c0203d = uVar4.O) == null || !c0203d.g) {
                Button button9 = this.z;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                } else {
                    button = button9;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, c0202c2);
                return;
            }
            if (c0202c2 != null) {
                Button button10 = this.z;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button10 = null;
                }
                String strE = c0202c2.e();
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = H;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, button10, c0202c2, strE, uVar5 != null ? uVar5.a : null);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        Button button = null;
        if (view.getId() == R.id.ot_sdk_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            ArrayList<String> arrayList = this.g;
            ArrayList<String> arrayListA = (arrayList == null || arrayList.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a(this.a) : this.g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.u;
            if (oTPublishersHeadlessSDK != null) {
                new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a(arrayListA, oTPublishersHeadlessSDK);
            }
            ImageButton imageButton = this.f;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton = null;
            }
            imageButton.setImportantForAccessibility(2);
            dismiss();
        }
        if (view.getId() == R.id.tv_btn_sdk_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            ArrayList<String> arrayList2 = this.g;
            ArrayList<String> arrayListA2 = (arrayList2 == null || arrayList2.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().a(this.a) : this.g;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.u;
            if (oTPublishersHeadlessSDK2 != null) {
                new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a(arrayListA2, oTPublishersHeadlessSDK2);
            }
            a(43, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
        if ((view.getId() == R.id.tv_btn_sdk_accept || view.getId() == R.id.tv_btn_sdk_reject || view.getId() == R.id.tv_btn_sdk_confirm) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            if (this.w) {
                M m = this.j;
                if (m != null) {
                    m.b(false);
                }
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = this.h;
                if (fVar != null) {
                    fVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == R.id.tv_btn_sdk_accept && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a(41, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (view.getId() == R.id.tv_btn_sdk_reject && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            a(12, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (view.getId() == R.id.ot_sdk_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            e();
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button2 = this.n;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            a("A_F", button2);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button3 = this.o;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button3 = null;
            }
            a("G_L", button3);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button4 = this.p;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button4 = null;
            }
            a("M_R", button4);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z_sdk && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button5 = this.q;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            a("S_Z", button);
        }
        if (view.getId() == R.id.ot_tv_sdk_close_button && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.u, this.v, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
            return true;
        }
        if (view.getId() != R.id.ot_tv_sdk_close || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.u, this.v, OTConsentInteractionType.SDK_LIST_CLOSE, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
        return true;
    }

    public final void onStart() {
        Window window;
        String str;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
        if (uVar == null || (str = uVar.a) == null) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, com.onetrust.otpublishers.headless.UI.Helper.i.b(str)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        boolean zD;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, (Context) this.a);
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            zD = false;
        } else if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) == null) {
            return;
        } else {
            zD = com.onetrust.otpublishers.headless.accessibility.a.d(fragmentActivity);
        }
        boolean z = zD;
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView = null;
        }
        ViewCompat.setAccessibilityHeading(textView, true);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
        String str = uVar != null ? uVar.q : null;
        if (str == null) {
            str = "";
        }
        String str2 = uVar != null ? uVar.x : null;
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
        button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "A_F", z, zIsFocused, a(button3), str3));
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
        button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "G_L", z, zIsFocused2, a(button6), str3));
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
        button7.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "M_R", z, zIsFocused3, a(button9), str3));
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
        button10.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "S_Z", z, zIsFocused4, a(button12), str3));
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
        imageButton.setSelected(a(imageButton2));
        ImageButton imageButton3 = this.r;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
        String str4 = uVar2 != null ? uVar2.t : null;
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
        imageButton3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str5, z, zIsFocused5, a(imageButton5), str3));
        Button button13 = this.l;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button13 = null;
        }
        button13.setAccessibilityDelegate(new Q(this));
        Button button14 = this.m;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button14 = null;
        }
        button14.setAccessibilityDelegate(new S(this));
        Button button15 = this.k;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button15 = null;
        }
        button15.setAccessibilityDelegate(new T(this));
        Button button16 = this.z;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button16 = null;
        }
        button16.setAccessibilityDelegate(new U(this));
        ImageButton imageButton6 = this.y;
        if (imageButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton6 = null;
        }
        imageButton6.setAccessibilityDelegate(new V(this));
        Button button17 = this.n;
        if (button17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button17 = null;
        }
        button17.setAccessibilityDelegate(new W(this));
        Button button18 = this.o;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button18 = null;
        }
        button18.setAccessibilityDelegate(new X(this));
        Button button19 = this.p;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button19 = null;
        }
        button19.setAccessibilityDelegate(new Y(this));
        Button button20 = this.q;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button20 = null;
        }
        button20.setAccessibilityDelegate(new O(this));
        ImageButton imageButton7 = this.r;
        if (imageButton7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton7 = null;
        }
        imageButton7.setAccessibilityDelegate(new P(this));
        FragmentActivity fragmentActivity2 = this.a;
        if (fragmentActivity2 != null) {
            Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
            Object systemService = fragmentActivity2.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                Object systemService2 = fragmentActivity2.getSystemService("accessibility");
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
                ViewCompat.setAccessibilityHeading(textView2, true);
                TextView textView3 = this.i;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView3 = null;
                }
                StringBuilder sbAppend = sb.append(textView3.getText()).append(". ");
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = H;
                sbAppend.append(uVar3 != null ? uVar3.u : null);
                accessibilityEventObtain.setContentDescription(sb);
                accessibilityEventObtain.getText().add(sb);
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
        }
    }

    public static final void b(Z z, View view, boolean z2) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        if (z2) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            z.d();
        }
    }

    public static final void c(Z z, View view, boolean z2) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        if (z2) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from Button section.");
            int i = z.F;
            z.w = true;
            M m = z.j;
            if (m != null) {
                m.b();
            }
        }
    }

    public static final void d(Z z, View view, boolean z2) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        if (z2) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from RV item section.");
            int i = z.F;
            z.w = true;
            M m = z.j;
            if (m != null) {
                m.b();
            }
        }
    }

    public final void e() {
        ArrayList<String> arrayList = this.g;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(this, "listener");
        N n = new N();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        n.setArguments(bundle);
        if (arrayList != null) {
            n.e = arrayList;
        }
        Intrinsics.checkNotNullParameter(this, "actionListener");
        n.c = this;
        N.j = H;
        N.k = this.G;
        n.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public static final void b(Z z) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        RecyclerView recyclerView = z.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(z.F) : null;
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r4
  0x0015: PHI (r4v7 android.widget.Button) = (r4v1 android.widget.Button), (r4v3 android.widget.Button), (r4v5 android.widget.Button), (r4v10 android.widget.Button) binds: [B:21:0x004b, B:16:0x0037, B:11:0x0023, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c() {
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
            ViewCompat.setImportantForAccessibility(button2, 1);
            button2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Z.b(button2);
                }
            }, 300L);
        }
    }

    public final void d() {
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
        view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Z.b(this.f$0);
            }
        }, 500L);
    }

    public final void b() {
        FragmentActivity fragmentActivity = this.a;
        RecyclerView recyclerView = null;
        if (fragmentActivity != null && com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity)) {
            View view = this.B;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
                view = null;
            }
            view.setVisibility(0);
            View view2 = this.C;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.D;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.E;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
                view4 = null;
            }
            view4.setVisibility(0);
            Button button = this.k;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button, R.id.sdk_list_accessibility_focus_bridge_right);
            Button button2 = this.l;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button2, R.id.sdk_list_accessibility_focus_bridge_right);
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button3, R.id.sdk_list_accessibility_focus_bridge_right);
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
        View view5 = this.B;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
            view5 = null;
        }
        view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                Z.b(this.f$0, view6, z);
            }
        });
        View view6 = this.C;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
            view6 = null;
        }
        view6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view7, boolean z) {
                Z.c(this.f$0, view7, z);
            }
        });
        View view7 = this.D;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
            view7 = null;
        }
        view7.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda6
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view8, boolean z) {
                Z.d(this.f$0, view8, z);
            }
        });
        View view8 = this.E;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
            view8 = null;
        }
        view8.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda7
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view9, boolean z) {
                Z.a(this.f$0, view9, z);
            }
        });
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
        } else {
            recyclerView = recyclerView2;
        }
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.addOnScrollListener(new com.onetrust.otpublishers.headless.UI.Helper.j());
    }

    public static final boolean a(Z z, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ImageButton imageButton = z.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setImportantForAccessibility(2);
        z.dismiss();
        return true;
    }

    public final void a() {
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVar;
        ImageButton imageButton = this.f;
        ImageButton imageButton2 = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Z.a(this.f$0);
            }
        });
        ImageButton imageButton3 = this.f;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
        imageButton3.setContentDescription((uVar == null || (jVar = uVar.b0) == null) ? null : jVar.b());
        ImageButton imageButton4 = this.f;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
        } else {
            imageButton2 = imageButton4;
        }
        imageButton2.setAccessibilityDelegate(new a());
    }

    public static final void a(Z z) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        ImageButton imageButton = z.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setImportantForAccessibility(1);
    }

    public static final void a(Z z, View view, boolean z2) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        if (z2) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item in filter section.");
            z.c();
        }
    }

    public final void a(String str, String str2, View view, com.onetrust.otpublishers.headless.UI.UIProperty.u uVar) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (a(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = uVar.Q;
                str2 = nVar.f;
                view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, nVar.e));
            }
            ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2)));
        }
    }

    public final void a(int i, String str) {
        I i2 = this.b;
        if (i2 != null) {
            i2.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.u, this.v, str, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b());
        }
    }

    public final void a(String str, Button button) {
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar4;
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            ArrayList<String> arrayList = this.s;
            if (arrayList != null) {
                arrayList.remove(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
            a(button, false, (uVar == null || (nVar4 = uVar.Q) == null) ? null : nVar4.e, (uVar == null || (nVar3 = uVar.Q) == null) ? null : nVar3.f);
            ArrayList<String> arrayList2 = this.s;
            Intrinsics.checkNotNull(arrayList2);
            if (arrayList2.size() == 0) {
                this.t = "A_F";
            } else {
                ArrayList<String> arrayList3 = this.s;
                Intrinsics.checkNotNull(arrayList3);
                if (!CollectionsKt.contains(arrayList3, this.t)) {
                    ArrayList<String> arrayList4 = this.s;
                    Intrinsics.checkNotNull(arrayList4);
                    ArrayList<String> arrayList5 = this.s;
                    Intrinsics.checkNotNull(arrayList5);
                    this.t = arrayList4.get(arrayList5.size() - 1);
                }
            }
        } else {
            this.t = str;
            ArrayList<String> arrayList6 = this.s;
            if (arrayList6 != null) {
                arrayList6.add(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
            a(button, true, (uVar2 == null || (nVar2 = uVar2.Q) == null) ? null : nVar2.e, (uVar2 == null || (nVar = uVar2.Q) == null) ? null : nVar.f);
        }
        ArrayList<String> arrayList7 = this.s;
        if (arrayList7 != null && (fVar = this.h) != null) {
            Intrinsics.checkNotNullParameter(arrayList7, "alphabetBracket");
            fVar.f = arrayList7;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar2 = this.h;
        ArrayList<JSONObject> arrayListB = fVar2 != null ? fVar2.b() : null;
        if (arrayListB != null && arrayListB.isEmpty()) {
            b(arrayListB);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar3 = this.h;
        if (fVar3 != null) {
            fVar3.d = 0;
        }
        if (fVar3 != null) {
            fVar3.notifyDataSetChanged();
        }
        if (arrayListB == null || arrayListB.isEmpty()) {
            return;
        }
        a(arrayListB.get(0));
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void b(ArrayList<JSONObject> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().a());
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            OTLogger.a("TvSDKListFilter", "JSONException : " + e);
        }
        arrayList.add(jSONObject);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = this.h;
        if (fVar != null) {
            fVar.a();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar2 = this.h;
        if (fVar2 != null) {
            fVar2.notifyDataSetChanged();
        }
    }

    public final void a(Button button, boolean z, String str, String str2) {
        C0202c c0202c;
        String str3;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
        if (uVar != null && (c0202c = uVar.N) != null && (str3 = c0202c.d) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button, z, uVar2 != null ? uVar2.N : null, uVar2 != null ? uVar2.Q : null);
                return;
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = H;
        if (uVar3 != null) {
            a(str, str2, button, uVar3);
        }
    }

    public final void a(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.v;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.u;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_DETAIL_FRAGMENT, "fragmentTag");
        Intrinsics.checkNotNullParameter(jSONObject, "firstSDKDetail");
        M m = new M();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        m.setArguments(bundle);
        m.n = this;
        Intrinsics.checkNotNullParameter(jSONObject, "sdkDetails");
        m.m = jSONObject;
        m.q = aVar;
        m.r = oTPublishersHeadlessSDK;
        this.j = m;
        M.u = H;
        M.v = this.G;
        M.w = I;
        a(m);
    }

    public final void a(M m) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.ot_sdk_detail_container, m).addToBackStack((String) null).commit();
        m.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda1
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Z.a(this.f$0, lifecycleOwner, event);
            }
        });
    }

    public static final void a(Z z, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            Button button = z.m;
            Button button2 = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button = null;
            }
            button.clearFocus();
            Button button3 = z.l;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button3 = null;
            }
            button3.clearFocus();
            Button button4 = z.k;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            } else {
                button2 = button4;
            }
            button2.clearFocus();
        }
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar;
        if (i == 24 && (fVar = this.h) != null) {
            fVar.notifyDataSetChanged();
        }
        if (i == 22) {
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
        }
    }

    public final void a(ArrayList<String> arrayList) {
        C0202c c0202c;
        Intrinsics.checkNotNullParameter(arrayList, "updatedPurposes");
        this.g = arrayList;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = this.h;
        if (fVar != null) {
            Intrinsics.checkNotNullParameter(arrayList, "selectedMap");
            fVar.c = arrayList;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
        if (uVar != null && (c0202c = uVar.N) != null) {
            ImageButton imageButton = this.r;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton = null;
            }
            a(false, (View) imageButton, c0202c);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar2 = this.h;
        ArrayList<JSONObject> arrayListB = fVar2 != null ? fVar2.b() : null;
        if (arrayListB != null && arrayListB.isEmpty()) {
            b(arrayListB);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar3 = this.h;
            if (fVar3 != null) {
                fVar3.d = 0;
            }
            if (fVar3 != null) {
                fVar3.notifyDataSetChanged();
            }
            if (arrayListB != null && !arrayListB.isEmpty()) {
                a(arrayListB.get(0));
            }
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
        imageButton2.setSelected(a(imageButton3));
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null || !com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity)) {
            return;
        }
        ImageButton imageButton4 = this.r;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton4 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
        String str = uVar2 != null ? uVar2.t : null;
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
        boolean zA = a(imageButton6);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = H;
        String str2 = uVar3 != null ? uVar3.x : null;
        if (str2 == null) {
            str2 = "Selected";
        } else {
            Intrinsics.checkNotNull(str2);
        }
        imageButton4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, true, zIsFocused, zA, str2));
    }

    public final void a(boolean z, View view, C0202c c0202c) {
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar3;
        Drawable background;
        String str;
        String str2;
        FragmentActivity fragmentActivity = this.a;
        str = null;
        String str3 = null;
        str = null;
        String str4 = null;
        if (fragmentActivity == null || !com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity)) {
            z2 = z;
        } else {
            String str5 = "Selected";
            String str6 = "";
            if (view instanceof Button) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = H;
                String str7 = uVar != null ? uVar.q : null;
                if (str7 == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(str7);
                    str = str7;
                }
                String string = ((Button) view).getText().toString();
                boolean zA = a(view);
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = H;
                String str8 = uVar2 != null ? uVar2.x : null;
                if (str8 == null) {
                    str2 = "Selected";
                } else {
                    Intrinsics.checkNotNull(str8);
                    str2 = str8;
                }
                z2 = z;
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, string, true, z2, zA, str2));
            } else {
                z2 = z;
                if (view instanceof ImageButton) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = H;
                    String str9 = uVar3 != null ? uVar3.t : null;
                    if (str9 != null) {
                        Intrinsics.checkNotNull(str9);
                        str6 = str9;
                    }
                    ImageButton imageButton = this.r;
                    if (imageButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                        imageButton = null;
                    }
                    boolean zA2 = a(imageButton);
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = H;
                    String str10 = uVar4 != null ? uVar4.x : null;
                    if (str10 != null) {
                        Intrinsics.checkNotNull(str10);
                        str5 = str10;
                    }
                    view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str6, true, z2, zA2, str5));
                }
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = H;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(true, view, false, uVar5 != null ? uVar5.N : null, uVar5 != null ? uVar5.Q : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.i) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.j)) {
                return;
            }
            if (view != null && (background = view.getBackground()) != null) {
                background.setTint(Color.parseColor(c0202c.i));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(c0202c.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(Color.parseColor(c0202c.j)));
                    return;
                }
                return;
            }
        }
        if (a(view)) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = H;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, true, uVar6 != null ? uVar6.N : null, uVar6 != null ? uVar6.Q : null);
                return;
            }
            Drawable background2 = view.getBackground();
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7 = H;
            background2.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, (uVar7 == null || (nVar3 = uVar7.Q) == null) ? null : nVar3.e));
            if (view instanceof Button) {
                Button button = (Button) view;
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar8 = H;
                if (uVar8 != null && (nVar2 = uVar8.Q) != null) {
                    str3 = nVar2.f;
                }
                button.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                return;
            }
            if (view instanceof ImageButton) {
                ImageView imageView = (ImageView) view;
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar9 = H;
                if (uVar9 != null && (nVar = uVar9.Q) != null) {
                    str4 = nVar.f;
                }
                ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(Color.parseColor(str4)));
                return;
            }
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar10 = H;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, false, uVar10 != null ? uVar10.N : null, uVar10 != null ? uVar10.Q : null);
            return;
        }
        view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, c0202c.b));
        if (view instanceof Button) {
            ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.e()));
        } else if (view instanceof ImageButton) {
            ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.e())));
        }
    }

    public final boolean a(View view) {
        if (!(view instanceof Button)) {
            ArrayList<String> arrayList = this.g;
            return (arrayList == null || arrayList == null || !(arrayList.isEmpty() ^ true)) ? false : true;
        }
        Button button = (Button) view;
        return a(button, "A_F", "A") || a(button, "G_L", ErrorCodeUtils.ERROR_CODE_G) || a(button, "M_R", "M") || a(button, "S_Z", "S");
    }

    public final boolean a(Button button, String str, String str2) {
        ArrayList<String> arrayList = this.s;
        return arrayList != null && arrayList.contains(str) && StringsKt.startsWith$default(button.getText().toString(), str2, false, 2, (Object) null);
    }
}
