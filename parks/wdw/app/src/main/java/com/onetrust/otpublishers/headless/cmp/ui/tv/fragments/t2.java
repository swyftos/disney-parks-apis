package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/t2;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVGoogleVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVGoogleVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVGoogleVendorDetailFragment\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,469:1\n107#2:470\n79#2,22:471\n*S KotlinDebug\n*F\n+ 1 OTCMPTVGoogleVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVGoogleVendorDetailFragment\n*L\n325#1:470\n325#1:471,22\n*E\n"})
public final class t2 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {

    @NotNull
    public static com.onetrust.otpublishers.headless.UI.UIProperty.z s = new com.onetrust.otpublishers.headless.UI.UIProperty.z();
    public TextView a;
    public Button b;
    public TextView c;
    public RelativeLayout d;
    public LinearLayout e;
    public CheckBox f;
    public ScrollView g;

    @Nullable
    public Context h;

    @Nullable
    public OTPublishersHeadlessSDK i;

    @Nullable
    public JSONObject j;

    @Nullable
    public z3 k;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a l;

    @Nullable
    public String n;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.e0 p;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.c q;
    public Trace r;
    public boolean m = true;

    @NotNull
    public final ArrayList<View> o = new ArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j0(t2 t2Var, CompoundButton compoundButton, boolean z) {
        String string;
        String strOptString;
        Intrinsics.checkNotNullParameter(t2Var, "this$0");
        JSONObject jSONObject = t2Var.j;
        if (jSONObject == null || (strOptString = jSONObject.optString("id")) == null) {
            string = null;
        } else {
            int length = strOptString.length() - 1;
            int i = 0;
            Object[] objArr = false;
            while (i <= length) {
                Object[] objArr2 = Intrinsics.compare(strOptString.charAt(objArr == false ? i : length), 32) <= 0;
                if (objArr == true) {
                    if (objArr2 != true) {
                        break;
                    } else {
                        length--;
                    }
                } else if (objArr2 == true) {
                    i++;
                } else {
                    objArr = true;
                }
            }
            string = strOptString.subSequence(i, length + 1).toString();
        }
        if (string == null || string.length() == 0) {
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = t2Var.i;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.GOOGLE, string, z);
        }
        if (t2Var.m) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = t2Var.l;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public static final void m0(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void a() {
        if (this.e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        }
        LinearLayout linearLayout = this.e;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = this.e;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            } else {
                view = linearLayout2;
            }
            view.requestFocus();
            return;
        }
        if (this.b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
        }
        Button button = this.b;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) {
            return;
        }
        Button button2 = this.b;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
        } else {
            view = button2;
        }
        view.requestFocus();
    }

    public final void h0(View view) {
        View viewFindViewById = view.findViewById(mi0.d.vendor_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.a = textView;
        ArrayList<View> arrayList = this.o;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView = null;
        }
        arrayList.add(textView);
        View viewFindViewById2 = view.findViewById(mi0.d.vendors_privacy_notice_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.b = button;
        ArrayList<View> arrayList2 = this.o;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        arrayList2.add(button);
        View viewFindViewById3 = view.findViewById(mi0.d.vd_linearLyt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById3;
        this.d = relativeLayout;
        ArrayList<View> arrayList3 = this.o;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
            relativeLayout = null;
        }
        arrayList3.add(relativeLayout);
        View viewFindViewById4 = view.findViewById(mi0.d.tv_vd_card_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById4;
        this.e = linearLayout2;
        ArrayList<View> arrayList4 = this.o;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout2 = null;
        }
        arrayList4.add(linearLayout2);
        View viewFindViewById5 = view.findViewById(mi0.d.vd_consent_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.c = textView2;
        ArrayList<View> arrayList5 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView2 = null;
        }
        arrayList5.add(textView2);
        View viewFindViewById6 = view.findViewById(mi0.d.tv_vd_consent_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById6;
        this.f = checkBox;
        ArrayList<View> arrayList6 = this.o;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        arrayList6.add(checkBox);
        View viewFindViewById7 = view.findViewById(mi0.d.bg_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        ScrollView scrollView = (ScrollView) viewFindViewById7;
        this.g = scrollView;
        ArrayList<View> arrayList7 = this.o;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            scrollView = null;
        }
        arrayList7.add(scrollView);
        Context context = this.h;
        if (context != null && com.onetrust.otpublishers.headless.accessibility.d.m(context)) {
            for (View view2 : this.o) {
                if (view2 != null) {
                    view2.setNextFocusRightId(mi0.d.tv_btn_vl_confirm);
                }
            }
            for (View view3 : this.o) {
                if (view3 != null) {
                    view3.setNextFocusLeftId(mi0.d.vl_focus_redirector);
                }
            }
        }
        CheckBox checkBox2 = this.f;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox2 = null;
        }
        checkBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.q2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                t2.j0(this.a, compoundButton, z);
            }
        });
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout3 = null;
        }
        linearLayout3.setOnKeyListener(this);
        LinearLayout linearLayout4 = this.e;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout4 = null;
        }
        linearLayout4.setOnFocusChangeListener(this);
        Button button2 = this.b;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button2 = null;
        }
        button2.setOnKeyListener(this);
        Button button3 = this.b;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button3 = null;
        }
        button3.setOnFocusChangeListener(this);
        view.findViewById(mi0.d.ot_vendors_privacy_li_notice_tv_layout).setVisibility(8);
        view.findViewById(mi0.d.tv_vd_card_li).setVisibility(8);
        view.findViewById(mi0.d.vd_purpose_rv).setVisibility(8);
        view.findViewById(mi0.d.cookie_duration_RL).setVisibility(8);
        Button button4 = this.b;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button4 = null;
        }
        button4.setNextFocusDownId(mi0.d.vendors_privacy_notice_tv);
        LinearLayout linearLayout5 = this.e;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        } else {
            linearLayout = linearLayout5;
        }
        linearLayout.setNextFocusUpId(mi0.d.tv_vd_card_consent);
    }

    public final void k0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        LinearLayout linearLayout = null;
        if (str != null && str.length() != 0) {
            int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
            CheckBox checkBox = this.f;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox = null;
            }
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, checkBox);
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
                textView = null;
            }
            textView.setTextColor(Color.parseColor(str));
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(Color.parseColor(str2));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[PHI: r3
  0x0020: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v5 android.view.View) binds: [B:23:0x0043, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void l0() {
        View view;
        if (this.e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        }
        LinearLayout linearLayout = this.e;
        final View view2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            view = this.e;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            } else {
                view2 = view;
            }
        } else {
            if (this.b == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            }
            Button button = this.b;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button = null;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) {
                view = this.b;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                } else {
                    view2 = view;
                }
            }
        }
        if (view2 != null) {
            androidx.core.view.r0.v0(view2, 1);
            view2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.r2
                @Override // java.lang.Runnable
                public final void run() {
                    t2.m0(view2);
                }
            }, 1000L);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("k");
        try {
            TraceMachine.enterMethod(this.r, "k#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "k#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.h = getContext();
        TraceMachine.exitMethod();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) throws JSONException {
        JSONObject jSONObject;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Button button = null;
        try {
            TraceMachine.enterMethod(this.r, "k#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "k#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.h;
        if (context == null) {
            View viewInflate = layoutInflater.inflate(mi0.e.ot_vendor_details_tv_fragment, viewGroup, false);
            TraceMachine.exitMethod();
            return viewInflate;
        }
        int i = mi0.e.ot_vendor_details_tv_fragment;
        View viewInflate2 = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "getOTView(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarG = new com.onetrust.otpublishers.headless.cmp.e(22, context).g();
        this.q = cVarG;
        this.p = cVarG != null ? cVarG.C : null;
        h0(viewInflate2);
        ScrollView scrollView = this.g;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            scrollView = null;
        }
        scrollView.setSmoothScrollingEnabled(true);
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView = null;
        }
        JSONObject jSONObject2 = this.j;
        textView.setText(jSONObject2 != null ? jSONObject2.optString("name") : null);
        Button button2 = this.b;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.q;
        button2.setText(cVar2 != null ? cVar2.c : null);
        TextView textView2 = this.c;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var = this.p;
        textView2.setText((e0Var == null || (cVar = e0Var.h) == null) ? null : cVar.e);
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        this.m = false;
        JSONObject jSONObject3 = this.j;
        Intrinsics.checkNotNull(jSONObject3);
        int iOptInt = jSONObject3.optInt("consentStatus");
        CheckBox checkBox = this.f;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        checkBox.setChecked(iOptInt == 1);
        com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var2 = this.p;
        if (e0Var2 != null && (str2 = e0Var2.a) != null) {
            this.n = com.onetrust.otpublishers.headless.UI.Helper.j.l(str2);
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(Color.parseColor(str2));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = s;
        if (zVar != null && (str = zVar.A.c) != null && str.length() != 0) {
            TextView textView3 = this.a;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
                textView3 = null;
            }
            textView3.setTextColor(Color.parseColor(str));
            Button button3 = this.b;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button3 = null;
            }
            button3.setTextColor(Color.parseColor(str));
            k0(str, this.n);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = s.N;
            Intrinsics.checkNotNullExpressionValue(hVar, "getConfirmMyChoiceProperty(...)");
            Button button4 = this.b;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            } else {
                button = button4;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button, hVar);
        }
        JSONObject jSONObject4 = this.j;
        if (jSONObject4 != null && !jSONObject4.has("IS_EMPTY_OBJECT") && ((jSONObject = this.j) == null || jSONObject.length() != 0)) {
            TraceMachine.exitMethod();
            return viewInflate2;
        }
        OTLogger.a("TV", 3, "vendorDetails is empty");
        viewInflate2.findViewById(mi0.d.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = s;
        Button button = null;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar != null ? zVar.N : null;
        if (view.getId() == mi0.d.tv_vd_card_consent) {
            if (z) {
                k0(hVar != null ? hVar.j : null, hVar != null ? hVar.i : null);
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = s;
                k0((zVar2 == null || (cVar = zVar2.A) == null) ? null : cVar.c, this.n);
            }
        }
        if (view.getId() == mi0.d.vendors_privacy_notice_tv) {
            Button button2 = this.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            } else {
                button = button2;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, hVar);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (view.getId() == mi0.d.tv_vd_card_consent && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.m = true;
            CheckBox checkBox = this.f;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox = null;
            }
            CheckBox checkBox2 = this.f;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox2 = null;
            }
            checkBox.setChecked(!checkBox2.isChecked());
        }
        if (view.getId() == mi0.d.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            JSONObject jSONObject = this.j;
            String strOptString = jSONObject != null ? jSONObject.optString("policyUrl") : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.q;
            String str = cVar != null ? cVar.c : null;
            Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
            y yVar = new y();
            Bundle bundle = new Bundle();
            bundle.putString("OTTVQrCode", "QRCode");
            yVar.setArguments(bundle);
            yVar.b = strOptString;
            yVar.c = str;
            y.g = s;
            yVar.show(getChildFragmentManager(), "QRCode");
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            z3 z3Var = this.k;
            if (z3Var != null) {
                z3Var.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            z3 z3Var2 = this.k;
            if (z3Var2 != null) {
                z3Var2.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 22) {
            return false;
        }
        z3 z3Var3 = this.k;
        if (z3Var3 != null) {
            z3Var3.a(22);
        }
        return true;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = this.h;
        LinearLayout linearLayout = null;
        if (context != null) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(context, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager == null) {
                return;
            }
        }
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView = null;
        }
        CheckBox checkBox = this.f;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        textView.setLabelFor(checkBox.getId());
        Button button = this.b;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        button.setAccessibilityDelegate(new n2(this));
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setAccessibilityDelegate(new p2(this));
    }
}
