package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/F;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVSDKDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVSDKDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
public final class F extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w A;
    public static boolean B;
    public static com.onetrust.otpublishers.headless.cmp.ui.datamodels.f C;
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u z;
    public Trace _nr_trace;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RelativeLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public CheckBox i;
    public CheckBox j;
    public CheckBox k;
    public NestedScrollView l;
    public Context m;
    public JSONObject n;
    public H o;
    public String p;
    public String q;
    public com.onetrust.otpublishers.headless.Internal.Event.a r;
    public OTPublishersHeadlessSDK s;
    public final ArrayList<View> t = new ArrayList<>();
    public boolean u = true;
    public boolean v;
    public View w;
    public Integer x;
    public boolean y;

    public final boolean a(View view) {
        Object parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        this.w = (View) parent;
        OTLogger.a("OTCMP", "TVSDKListLocked the Focus to the last visible item confirmed , view : " + view.getClass().getName());
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    public final void b() {
        for (int size = this.t.size(); size > 0; size--) {
            View view = this.t.get(size - 1);
            if (view != null && view.getVisibility() == 0 && view.isFocusable()) {
                OTLogger.a("OTCMP", "TVSDKListLocking the Focus to the last visible item " + size);
                OTLogger.a("OTCMP", "TVSDKListLocking the Focus to the last visible item " + view.getClass().getName());
                this.w = view;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((view instanceof RecyclerView) || a(view)) {
                    return;
                }
            }
        }
    }

    public final void c(boolean z2) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(this.q)) {
            OTLogger.a("TVSDKList", "setSavedStatus: empty sdkId");
            return;
        }
        OTLogger.a("TVSDKList", "setSavedStatus: SDK- " + this.q + ", status- " + z2);
        CheckBox checkBox = null;
        if (this.u) {
            CheckBox checkBox2 = this.i;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            } else {
                checkBox = checkBox2;
            }
            checkBox.setChecked(z2);
            return;
        }
        if (z2) {
            CheckBox checkBox3 = this.j;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                checkBox3 = null;
            }
            checkBox3.setChecked(true);
            CheckBox checkBox4 = this.k;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            } else {
                checkBox = checkBox4;
            }
            checkBox.setChecked(false);
            return;
        }
        CheckBox checkBox5 = this.k;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox5 = null;
        }
        checkBox5.setChecked(true);
        CheckBox checkBox6 = this.j;
        if (checkBox6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
        } else {
            checkBox = checkBox6;
        }
        checkBox.setChecked(false);
    }

    public final void d() {
        Boolean boolValueOf;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        String str;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        LinearLayout linearLayout = this.h;
        String str2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        JSONObject jSONObject = this.n;
        if (jSONObject == null || !jSONObject.has("IS_EMPTY_OBJECT")) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = z;
            boolean zB = com.onetrust.otpublishers.headless.Internal.b.b(uVar != null ? uVar.C() : null);
            OTLogger.a("TVSDKList", "setToggleVisibility: " + zB);
            String str3 = this.q;
            Integer numValueOf = (str3 == null || (oTPublishersHeadlessSDK = this.s) == null) ? null : Integer.valueOf(oTPublishersHeadlessSDK.getConsentStatusForSDKId(str3));
            OTLogger.a("TVSDKList", "setToggleVisibility: status " + numValueOf + ": sdkId " + this.q);
            boolean z2 = numValueOf != null && numValueOf.intValue() == 1;
            Context context = this.m;
            String strA = (context == null || (str = this.q) == null) ? null : new com.onetrust.otpublishers.headless.Internal.Helper.l(context).a(str);
            Context context2 = this.m;
            if (context2 != null) {
                com.onetrust.otpublishers.headless.Internal.Preferences.f fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context2);
                if (strA == null) {
                    strA = "";
                }
                boolValueOf = Boolean.valueOf(fVar.a(strA));
            } else {
                boolValueOf = null;
            }
            if (zB) {
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    LinearLayout linearLayout3 = this.g;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout3 = null;
                    }
                    linearLayout3.setVisibility(8);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = z;
                    String str4 = (uVar2 == null || (c2 = uVar2.H) == null) ? null : c2.e;
                    if (com.onetrust.otpublishers.headless.Internal.d.a(str4)) {
                        return;
                    }
                    TextView textView = this.e;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                        textView = null;
                    }
                    textView.setVisibility(0);
                    TextView textView2 = this.e;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                        textView2 = null;
                    }
                    textView2.setText(str4);
                    TextView textView3 = this.e;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                        textView3 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = z;
                    if (uVar3 != null && (c = uVar3.y) != null) {
                        str2 = c.c;
                    }
                    textView3.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str2));
                    return;
                }
                if (this.u) {
                    CheckBox checkBox = this.j;
                    if (checkBox == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                        checkBox = null;
                    }
                    checkBox.setVisibility(8);
                    LinearLayout linearLayout4 = this.g;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout4 = null;
                    }
                    linearLayout4.setVisibility(0);
                    TextView textView4 = this.b;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
                        textView4 = null;
                    }
                    if (B) {
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = C;
                        if (fVar2 != null) {
                            str2 = fVar2.c;
                        }
                    } else {
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = A;
                        if (wVar != null) {
                            str2 = wVar.g;
                        }
                    }
                    textView4.setText(str2);
                } else {
                    LinearLayout linearLayout5 = this.g;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout5 = null;
                    }
                    linearLayout5.setVisibility(0);
                    LinearLayout linearLayout6 = this.h;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("offCard");
                        linearLayout6 = null;
                    }
                    linearLayout6.setVisibility(0);
                    CheckBox checkBox2 = this.i;
                    if (checkBox2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                        checkBox2 = null;
                    }
                    checkBox2.setVisibility(8);
                    TextView textView5 = this.b;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
                        textView5 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar2 = A;
                    textView5.setText(wVar2 != null ? wVar2.h : null);
                    TextView textView6 = this.c;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("offToggleLabel");
                        textView6 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar3 = A;
                    textView6.setText(wVar3 != null ? wVar3.i : null);
                }
                c(z2);
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("F");
        try {
            TraceMachine.enterMethod(this._nr_trace, "F#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "F#onCreate", null);
        }
        super.onCreate(bundle);
        this.m = getContext();
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0222  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        TextView textView = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "F#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "F#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.m;
        if (context == null) {
            View viewInflate = layoutInflater.inflate(R$layout.ot_sdk_details_tv_fragment, viewGroup, false);
            TraceMachine.exitMethod();
            return viewInflate;
        }
        int i = R$layout.ot_sdk_details_tv_fragment;
        View viewInflate2 = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "getOTView(...)");
        View viewFindViewById = viewInflate2.findViewById(R$id.sdk_linearLyt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.f = relativeLayout;
        ArrayList<View> arrayList = this.t;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDetailLyt");
            relativeLayout = null;
        }
        arrayList.add(relativeLayout);
        View viewFindViewById2 = viewInflate2.findViewById(R$id.sdk_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.a = textView2;
        ArrayList<View> arrayList2 = this.t;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
            textView2 = null;
        }
        arrayList2.add(textView2);
        View viewFindViewById3 = viewInflate2.findViewById(R$id.bg_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View view = (NestedScrollView) viewFindViewById3;
        this.l = view;
        ArrayList<View> arrayList3 = this.t;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        arrayList3.add(view);
        View viewFindViewById4 = viewInflate2.findViewById(R$id.tv_sdk_always_active);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.e = textView3;
        ArrayList<View> arrayList4 = this.t;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
            textView3 = null;
        }
        arrayList4.add(textView3);
        View viewFindViewById5 = viewInflate2.findViewById(R$id.tv_sdk_card_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById5;
        this.g = linearLayout;
        ArrayList<View> arrayList5 = this.t;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        arrayList5.add(linearLayout);
        View viewFindViewById6 = viewInflate2.findViewById(R$id.sdk_consent_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById6;
        this.b = textView4;
        ArrayList<View> arrayList6 = this.t;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
            textView4 = null;
        }
        arrayList6.add(textView4);
        View viewFindViewById7 = viewInflate2.findViewById(R$id.tv_sdk_consent_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById7;
        this.i = checkBox;
        ArrayList<View> arrayList7 = this.t;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            checkBox = null;
        }
        arrayList7.add(checkBox);
        View viewFindViewById8 = viewInflate2.findViewById(R$id.tv_sdk_on_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        CheckBox checkBox2 = (CheckBox) viewFindViewById8;
        this.j = checkBox2;
        ArrayList<View> arrayList8 = this.t;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
            checkBox2 = null;
        }
        arrayList8.add(checkBox2);
        View viewFindViewById9 = viewInflate2.findViewById(R$id.tv_sdk_card_off);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById9;
        this.h = linearLayout2;
        ArrayList<View> arrayList9 = this.t;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout2 = null;
        }
        arrayList9.add(linearLayout2);
        View viewFindViewById10 = viewInflate2.findViewById(R$id.sdk_off_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById10;
        this.c = textView5;
        ArrayList<View> arrayList10 = this.t;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offToggleLabel");
            textView5 = null;
        }
        arrayList10.add(textView5);
        View viewFindViewById11 = viewInflate2.findViewById(R$id.sdk_off_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        CheckBox checkBox3 = (CheckBox) viewFindViewById11;
        this.k = checkBox3;
        ArrayList<View> arrayList11 = this.t;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox3 = null;
        }
        arrayList11.add(checkBox3);
        View viewFindViewById12 = viewInflate2.findViewById(R$id.sdk_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById12;
        this.d = textView6;
        ArrayList<View> arrayList12 = this.t;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView6 = null;
        }
        arrayList12.add(textView6);
        TextView textView7 = this.d;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView7 = null;
        }
        textView7.setOnKeyListener(this);
        LinearLayout linearLayout3 = this.g;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout3 = null;
        }
        linearLayout3.setOnKeyListener(this);
        LinearLayout linearLayout4 = this.h;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout4 = null;
        }
        linearLayout4.setOnKeyListener(this);
        LinearLayout linearLayout5 = this.g;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout5 = null;
        }
        linearLayout5.setOnFocusChangeListener(this);
        LinearLayout linearLayout6 = this.h;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout6 = null;
        }
        linearLayout6.setOnFocusChangeListener(this);
        Context context2 = this.m;
        if (context2 != null && com.onetrust.otpublishers.headless.accessibility.a.d(context2)) {
            for (View view2 : this.t) {
                if (view2 != null) {
                    if (this.v) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, view2.getId());
                    } else {
                        int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                        if (iC == -1) {
                            iC = R$id.tv_btn_sdk_accept;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, iC);
                    }
                }
            }
            for (View view3 : this.t) {
                if (view3 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view3, R$id.sdk_list_focus_redirector);
                }
            }
        }
        JSONObject jSONObject = this.n;
        this.q = jSONObject != null ? jSONObject.optString("SdkId") : null;
        if (B) {
            z2 = true;
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = A;
            String str = wVar != null ? wVar.g : null;
            if (str == null || str.length() == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        this.u = z2;
        d();
        JSONObject jSONObject2 = this.n;
        if (jSONObject2 == null || !jSONObject2.has("IS_EMPTY_OBJECT")) {
            Context contextRequireContext = requireContext();
            TextView textView8 = this.a;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView8 = null;
            }
            JSONObject jSONObject3 = this.n;
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext, textView8, jSONObject3 != null ? jSONObject3.optString("Name") : null);
        } else {
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView9 = null;
            }
            textView9.setText("");
        }
        JSONObject jSONObject4 = this.n;
        String strOptString = jSONObject4 != null ? jSONObject4.optString("Description") : null;
        if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString) || StringsKt.equals(SafeJsonPrimitive.NULL_STRING, strOptString, true)) {
            TextView textView10 = this.d;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView10 = null;
            }
            textView10.setVisibility(8);
            Context context3 = this.m;
            if (context3 != null && !com.onetrust.otpublishers.headless.accessibility.a.c(context3)) {
                LinearLayout linearLayout7 = this.g;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                    linearLayout7 = null;
                }
                linearLayout7.setNextFocusUpId(R$id.tv_sdk_card_consent);
            }
            LinearLayout linearLayout8 = this.h;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCard");
                linearLayout8 = null;
            }
            if (linearLayout8.getVisibility() == 0) {
                LinearLayout linearLayout9 = this.g;
                if (linearLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                    linearLayout9 = null;
                }
                linearLayout9.setNextFocusDownId(R$id.tv_sdk_card_off);
                LinearLayout linearLayout10 = this.h;
                if (linearLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCard");
                    linearLayout10 = null;
                }
                linearLayout10.setNextFocusDownId(R$id.tv_sdk_card_off);
            } else {
                LinearLayout linearLayout11 = this.g;
                if (linearLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                    linearLayout11 = null;
                }
                linearLayout11.setNextFocusDownId(R$id.tv_sdk_card_consent);
            }
        } else {
            Context contextRequireContext2 = requireContext();
            TextView textView11 = this.d;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView11 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext2, textView11, strOptString);
            LinearLayout linearLayout12 = this.g;
            if (linearLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                linearLayout12 = null;
            }
            if (linearLayout12.getVisibility() == 0) {
                TextView textView12 = this.d;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                    textView12 = null;
                }
                textView12.setNextFocusUpId(R$id.tv_sdk_card_consent);
            } else {
                Context context4 = this.m;
                if (context4 != null && com.onetrust.otpublishers.headless.accessibility.a.b(context4)) {
                    TextView textView13 = this.d;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                        textView13 = null;
                    }
                    textView13.setNextFocusUpId(-1);
                }
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = z;
        String str2 = uVar != null ? uVar.a : null;
        String str3 = (uVar == null || (c = uVar.y) == null) ? null : c.c;
        if (str2 != null && str2.length() != 0) {
            this.p = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str2);
            RelativeLayout relativeLayout2 = this.f;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDetailLyt");
                relativeLayout2 = null;
            }
            relativeLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str2));
        }
        TextView textView14 = this.a;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
            textView14 = null;
        }
        textView14.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str3));
        TextView textView15 = this.d;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView15 = null;
        }
        textView15.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str3));
        TextView textView16 = this.e;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
        } else {
            textView = textView16;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str3));
        a(str3, this.p);
        b(str3, this.p);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext3) != null) {
            d(true);
        } else {
            d(false);
        }
        TraceMachine.exitMethod();
        return viewInflate2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = z;
        String str = null;
        C0150c c0150c = uVar != null ? uVar.L : null;
        if (view.getId() == R$id.tv_sdk_card_consent) {
            if (z2) {
                CheckBox checkBox = this.i;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                    checkBox = null;
                }
                checkBox.setImportantForAccessibility(1);
                CheckBox checkBox2 = this.j;
                if (checkBox2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox2 = null;
                }
                checkBox2.setImportantForAccessibility(1);
                a(c0150c != null ? c0150c.j : null, c0150c != null ? c0150c.i : null);
            } else {
                CheckBox checkBox3 = this.i;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                    checkBox3 = null;
                }
                checkBox3.setImportantForAccessibility(2);
                CheckBox checkBox4 = this.j;
                if (checkBox4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox4 = null;
                }
                checkBox4.setImportantForAccessibility(2);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = z;
                a((uVar2 == null || (c2 = uVar2.y) == null) ? null : c2.c, this.p);
            }
        }
        if (view.getId() == R$id.tv_sdk_card_off) {
            if (z2) {
                CheckBox checkBox5 = this.k;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                    checkBox5 = null;
                }
                checkBox5.setImportantForAccessibility(1);
                b(c0150c != null ? c0150c.j : null, c0150c != null ? c0150c.i : null);
                return;
            }
            CheckBox checkBox6 = this.k;
            if (checkBox6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                checkBox6 = null;
            }
            checkBox6.setImportantForAccessibility(2);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = z;
            if (uVar3 != null && (c = uVar3.y) != null) {
                str = c.c;
            }
            b(str, this.p);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i == 4 && keyEvent.getAction() == 1) {
            H h = this.o;
            if (h != null) {
                h.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 24) {
            H h2 = this.o;
            if (h2 != null) {
                h2.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 22 && !this.v) {
            H h3 = this.o;
            if (h3 != null) {
                h3.a(22);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 26 && Intrinsics.areEqual(view, this.w) && this.v) {
            H h4 = this.o;
            if (h4 != null) {
                h4.e();
            }
            H h5 = this.o;
            if (h5 != null) {
                h5.a(26);
            }
            return true;
        }
        CompoundButton compoundButton = null;
        if (view.getId() == R$id.sdk_desc_tv && keyEvent.getAction() == 0) {
            int bottom = view.getBottom();
            View view2 = this.l;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                view2 = null;
            }
            int scrollY = view2.getScrollY();
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                view3 = null;
            }
            int height = view3.getHeight() + scrollY;
            int top = view.getTop();
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                view4 = null;
            }
            int scrollY2 = view4.getScrollY();
            boolean z2 = bottom > height;
            boolean z3 = top < scrollY2;
            if (!z2 && !z3) {
                if (i != 20 || !this.v) {
                    return false;
                }
                H h6 = this.o;
                if (h6 != null) {
                    h6.e();
                }
                H h7 = this.o;
                if (h7 != null) {
                    h7.a(26);
                }
                return true;
            }
            int i2 = (int) (100 * getResources().getDisplayMetrics().density);
            if (i == 19) {
                if (!z3) {
                    View viewFocusSearch = view.focusSearch(33);
                    if (viewFocusSearch != null) {
                        viewFocusSearch.requestFocus();
                    }
                    return true;
                }
                CompoundButton compoundButton2 = this.l;
                if (compoundButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                } else {
                    compoundButton = compoundButton2;
                }
                compoundButton.scrollBy(0, -i2);
                return true;
            }
            if (i == 20) {
                if (z2) {
                    CompoundButton compoundButton3 = this.l;
                    if (compoundButton3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    } else {
                        compoundButton = compoundButton3;
                    }
                    compoundButton.scrollBy(0, i2);
                    return true;
                }
                if (this.v) {
                    H h8 = this.o;
                    if (h8 != null) {
                        h8.e();
                    }
                    H h9 = this.o;
                    if (h9 != null) {
                        h9.a(26);
                    }
                }
                return true;
            }
        }
        if (this.u) {
            if (view.getId() == R$id.tv_sdk_card_consent && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.i;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                    checkBox = null;
                }
                boolean z4 = !checkBox.isChecked();
                CompoundButton compoundButton4 = this.i;
                if (compoundButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
                } else {
                    compoundButton = compoundButton4;
                }
                compoundButton.setChecked(z4);
                a(z4);
            }
        } else if (view.getId() == R$id.tv_sdk_card_consent && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            CheckBox checkBox2 = this.j;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                checkBox2 = null;
            }
            if (!checkBox2.isChecked()) {
                a(true);
                CheckBox checkBox3 = this.j;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox3 = null;
                }
                checkBox3.setChecked(true);
                CompoundButton compoundButton5 = this.k;
                if (compoundButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                } else {
                    compoundButton = compoundButton5;
                }
                compoundButton.setChecked(false);
            }
        } else if (view.getId() == R$id.tv_sdk_card_off && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            CheckBox checkBox4 = this.k;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                checkBox4 = null;
            }
            if (!checkBox4.isChecked()) {
                a(false);
                CheckBox checkBox5 = this.j;
                if (checkBox5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
                    checkBox5 = null;
                }
                checkBox5.setChecked(false);
                CompoundButton compoundButton6 = this.k;
                if (compoundButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
                } else {
                    compoundButton = compoundButton6;
                }
                compoundButton.setChecked(true);
            }
        }
        return false;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.y = true;
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, this.m);
        b();
        TextView textView = this.a;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
            textView = null;
        }
        ViewCompat.setAccessibilityHeading(textView, true);
        LinearLayout linearLayout = this.g;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        linearLayout.setAccessibilityDelegate(new D(this));
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
            linearLayout2 = null;
        }
        linearLayout2.setAccessibilityDelegate(new E(this));
        Context context = this.m;
        if (context != null && com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            TextView textView3 = this.e;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                textView3 = null;
            }
            textView3.setFocusable(true);
            TextView textView4 = this.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                textView4 = null;
            }
            textView4.setFocusableInTouchMode(true);
            TextView textView5 = this.a;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView5 = null;
            }
            textView5.setFocusable(true);
            TextView textView6 = this.a;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView6 = null;
            }
            textView6.setFocusableInTouchMode(true);
            TextView textView7 = this.a;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView7 = null;
            }
            TextView textView8 = this.a;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView8 = null;
            }
            textView7.setNextFocusUpId(textView8.getId());
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
                textView9 = null;
            }
            textView9.setOnKeyListener(this);
        }
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDetailLyt");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(this.v ? 0 : getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary));
        }
        relativeLayout.setLayoutParams(marginLayoutParams);
        if (this.v) {
            int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
            View view2 = this.w;
            if (view2 != null) {
                view2.setNextFocusDownId(iC != -1 ? iC : R$id.tv_btn_sdk_confirm);
            }
            TextView textView10 = this.d;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView10 = null;
            }
            if (iC == -1) {
                iC = R$id.tv_btn_sdk_confirm;
            }
            textView10.setNextFocusDownId(iC);
            TextView textView11 = this.d;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView11 = null;
            }
            TextView textView12 = this.d;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            } else {
                textView2 = textView12;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(textView11, textView2.getId());
        }
        a();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a A[PHI: r4
  0x001a: PHI (r4v2 android.view.View) = (r4v1 android.view.View), (r4v4 android.view.View) binds: [B:20:0x0041, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c() {
        View view;
        LinearLayout linearLayout = this.g;
        final View view2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            view = this.g;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            } else {
                view2 = view;
            }
        } else {
            TextView textView = this.d;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                textView = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(textView.getText().toString())) {
                TextView textView2 = this.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                    textView2 = null;
                }
                textView2.setFocusableInTouchMode(true);
                view = this.d;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                } else {
                    view2 = view;
                }
            }
        }
        if (view2 != null) {
            ViewCompat.setImportantForAccessibility(view2, 1);
            view2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.F$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    F.b(view2);
                }
            }, 1000L);
        }
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)};
        CheckBox checkBox = this.i;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckBox");
            checkBox = null;
        }
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.j;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onCheckBox");
            checkBox2 = null;
        }
        CompoundButtonCompat.setButtonTintList(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnToggleLabel");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
            textView2 = null;
        }
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
    }

    public final void a(boolean z2) {
        String str = this.q;
        if (str != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.s;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updateSDKConsentStatus(str, z2);
            }
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(24);
            bVar.b = str;
            bVar.c = z2 ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.r;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void a() {
        Integer num;
        int id;
        Integer num2;
        int id2;
        Integer num3;
        if (this.y) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            boolean zB = com.onetrust.otpublishers.headless.accessibility.a.b(contextRequireContext);
            LinearLayout linearLayout = this.g;
            int id3 = -1;
            TextView textView = null;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                LinearLayout linearLayout2 = this.g;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                    linearLayout2 = null;
                }
                if (zB) {
                    id2 = -1;
                } else if (!this.v || (num3 = this.x) == null) {
                    LinearLayout linearLayout3 = this.g;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                        linearLayout3 = null;
                    }
                    id2 = linearLayout3.getId();
                } else {
                    Intrinsics.checkNotNull(num3);
                    id2 = num3.intValue();
                }
                linearLayout2.setNextFocusUpId(id2);
            }
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 != null && linearLayout4.getVisibility() == 0) {
                LinearLayout linearLayout5 = this.h;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offCard");
                    linearLayout5 = null;
                }
                if (zB) {
                    id = -1;
                } else if (!this.v || (num2 = this.x) == null) {
                    LinearLayout linearLayout6 = this.h;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("offCard");
                        linearLayout6 = null;
                    }
                    id = linearLayout6.getId();
                } else {
                    Intrinsics.checkNotNull(num2);
                    id = num2.intValue();
                }
                linearLayout5.setNextFocusUpId(id);
            }
            TextView textView2 = this.e;
            if (textView2 == null || textView2.getVisibility() != 0) {
                return;
            }
            TextView textView3 = this.e;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                textView3 = null;
            }
            if (!zB) {
                if (!this.v || (num = this.x) == null) {
                    TextView textView4 = this.e;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
                    } else {
                        textView = textView4;
                    }
                    id3 = textView.getId();
                } else {
                    Intrinsics.checkNotNull(num);
                    id3 = num.intValue();
                }
            }
            textView3.setNextFocusUpId(id3);
        }
    }

    public final void d(boolean z2) {
        TextView textView = this.a;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSDKName");
            textView = null;
        }
        boolean z3 = false;
        boolean z4 = z2 && textView != null && textView.getVisibility() == 0;
        if (textView != null) {
            textView.setFocusable(z4);
        }
        if (textView != null) {
            textView.setFocusableInTouchMode(z4);
        }
        TextView textView3 = this.e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
        } else {
            textView2 = textView3;
        }
        if (z2 && textView2 != null && textView2.getVisibility() == 0) {
            z3 = true;
        }
        if (textView2 != null) {
            textView2.setFocusable(z3);
        }
        if (textView2 == null) {
            return;
        }
        textView2.setFocusableInTouchMode(z3);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)};
        CheckBox checkBox = this.k;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCheckBox");
            checkBox = null;
        }
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offToggleLabel");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alwaysActiveConsent");
            textView2 = null;
        }
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str2));
    }

    public final void b(boolean z2) {
        LinearLayout linearLayout = this.g;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
            } else {
                view = linearLayout2;
            }
            view.requestFocus();
            return;
        }
        TextView textView = this.d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView = null;
        }
        textView.setFocusableInTouchMode(true);
        TextView textView2 = this.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            textView2 = null;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(textView2.getText().toString())) {
            TextView textView3 = this.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
            } else {
                view = textView3;
            }
            view.requestFocus();
            return;
        }
        if (z2) {
            H h = this.o;
            if (h != null) {
                h.a(22);
                return;
            }
            return;
        }
        H h2 = this.o;
        if (h2 != null) {
            h2.a(24);
        }
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }
}
