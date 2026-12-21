package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.fragment.app.Fragment;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/k;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVGoogleVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVGoogleVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVGoogleVendorDetailFragment\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,532:1\n107#2:533\n79#2,22:534\n*S KotlinDebug\n*F\n+ 1 OTCMPTVGoogleVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVGoogleVendorDetailFragment\n*L\n383#1:533\n383#1:534,22\n*E\n"})
public final class ViewOnKeyListenerC0133k extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u t = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u();
    public Trace _nr_trace;
    public TextView a;
    public Button b;
    public TextView c;
    public RelativeLayout d;
    public LinearLayout e;
    public CheckBox f;
    public ScrollView g;
    public Context h;
    public OTPublishersHeadlessSDK i;
    public JSONObject j;
    public a0 k;
    public com.onetrust.otpublishers.headless.Internal.Event.a l;
    public String n;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z p;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.k q;
    public boolean r;
    public boolean m = true;
    public final ArrayList<View> o = new ArrayList<>();
    public int s = -1;

    public final void a(View view) {
        View viewFindViewById = view.findViewById(R$id.vendor_name_tv);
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
        View viewFindViewById2 = view.findViewById(R$id.vendors_privacy_notice_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.b = button;
        ArrayList<View> arrayList2 = this.o;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        arrayList2.add(button);
        View viewFindViewById3 = view.findViewById(R$id.vd_linearLyt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById3;
        this.d = relativeLayout;
        ArrayList<View> arrayList3 = this.o;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
            relativeLayout = null;
        }
        arrayList3.add(relativeLayout);
        View viewFindViewById4 = view.findViewById(R$id.tv_vd_card_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById4;
        this.e = linearLayout2;
        ArrayList<View> arrayList4 = this.o;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout2 = null;
        }
        arrayList4.add(linearLayout2);
        View viewFindViewById5 = view.findViewById(R$id.vd_consent_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.c = textView2;
        ArrayList<View> arrayList5 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView2 = null;
        }
        arrayList5.add(textView2);
        View viewFindViewById6 = view.findViewById(R$id.tv_vd_consent_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById6;
        this.f = checkBox;
        ArrayList<View> arrayList6 = this.o;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        arrayList6.add(checkBox);
        View viewFindViewById7 = view.findViewById(R$id.bg_main);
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
        if (context != null && com.onetrust.otpublishers.headless.accessibility.a.d(context)) {
            for (View view2 : this.o) {
                if (view2 != null) {
                    if (this.r) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, view2.getId());
                    } else {
                        int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                        if (iC == -1) {
                            iC = R$id.tv_btn_vl_confirm;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, iC);
                    }
                }
            }
            for (View view3 : this.o) {
                if (view3 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view3, R$id.vl_focus_redirector);
                }
            }
        }
        CheckBox checkBox2 = this.f;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox2 = null;
        }
        checkBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.k$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ViewOnKeyListenerC0133k.a(this.f$0, compoundButton, z);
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
        view.findViewById(R$id.ot_vendors_privacy_li_notice_tv_layout).setVisibility(8);
        view.findViewById(R$id.tv_vd_card_li).setVisibility(8);
        view.findViewById(R$id.vd_purpose_rv).setVisibility(8);
        view.findViewById(R$id.cookie_duration_RL).setVisibility(8);
        if (this.r) {
            int iC2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
            Button button4 = this.b;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button4 = null;
            }
            if (iC2 == -1) {
                iC2 = R$id.tv_btn_vl_confirm;
            }
            button4.setNextFocusDownId(iC2);
        } else {
            Button button5 = this.b;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button5 = null;
            }
            button5.setNextFocusDownId(R$id.vendors_privacy_notice_tv);
        }
        if (!this.r || this.s == -1) {
            LinearLayout linearLayout5 = this.e;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            } else {
                linearLayout = linearLayout5;
            }
            linearLayout.setNextFocusUpId(R$id.tv_vd_card_consent);
            return;
        }
        LinearLayout linearLayout6 = this.e;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        } else {
            linearLayout = linearLayout6;
        }
        linearLayout.setNextFocusUpId(this.s);
    }

    public final void b() {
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
        if (com.onetrust.otpublishers.headless.Internal.d.a(button.getText().toString())) {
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

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[PHI: r3
  0x0020: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v5 android.view.View) binds: [B:23:0x0044, B:11:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c() {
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
            if (!com.onetrust.otpublishers.headless.Internal.d.a(button.getText().toString())) {
                view = this.b;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                } else {
                    view2 = view;
                }
            }
        }
        if (view2 != null) {
            ViewCompat.setImportantForAccessibility(view2, 1);
            view2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.k$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0133k.b(view2);
                }
            }, 1000L);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("k");
        try {
            TraceMachine.enterMethod(this._nr_trace, "k#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "k#onCreate", null);
        }
        super.onCreate(bundle);
        this.h = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        JSONObject jSONObject;
        try {
            TraceMachine.enterMethod(this._nr_trace, "k#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "k#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.h;
        if (context == null) {
            View viewInflate = layoutInflater.inflate(R$layout.ot_vendor_details_tv_fragment, viewGroup, false);
            TraceMachine.exitMethod();
            return viewInflate;
        }
        int i = R$layout.ot_vendor_details_tv_fragment;
        View viewInflate2 = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "getOTView(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVarA = new com.onetrust.otpublishers.headless.cmp.f(22, context).a();
        this.q = kVarA;
        this.p = kVarA != null ? kVarA.C : null;
        a(viewInflate2);
        a();
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 != null && !jSONObject2.has("IS_EMPTY_OBJECT") && ((jSONObject = this.j) == null || jSONObject.length() != 0)) {
            TraceMachine.exitMethod();
            return viewInflate2;
        }
        OTLogger.a("TV", 3, "vendorDetails is empty");
        viewInflate2.findViewById(R$id.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate2;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        this.o.clear();
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = t;
        Button button = null;
        C0150c c0150c = uVar != null ? uVar.L : null;
        if (view.getId() == R$id.tv_vd_card_consent) {
            if (z) {
                a(c0150c != null ? c0150c.j : null, c0150c != null ? c0150c.i : null);
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = t;
                a((uVar2 == null || (c = uVar2.y) == null) ? null : c.c, this.n);
            }
        }
        if (view.getId() == R$id.vendors_privacy_notice_tv) {
            Button button2 = this.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            } else {
                button = button2;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, c0150c);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (view.getId() == R$id.tv_vd_card_consent && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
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
        if (view.getId() == R$id.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            JSONObject jSONObject = this.j;
            String strOptString = jSONObject != null ? jSONObject.optString("policyUrl") : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.q;
            String str = kVar != null ? kVar.c : null;
            Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
            C c = new C();
            Bundle bundle = new Bundle();
            bundle.putString("OTTVQrCode", "QRCode");
            c.setArguments(bundle);
            c.b = strOptString;
            c.c = str;
            C.g = t;
            c.show(getChildFragmentManager(), "QRCode");
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            a0 a0Var = this.k;
            if (a0Var != null) {
                a0Var.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 24) {
            a0 a0Var2 = this.k;
            if (a0Var2 != null) {
                a0Var2.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 22) {
            return false;
        }
        a0 a0Var3 = this.k;
        if (a0Var3 != null) {
            a0Var3.g();
        }
        a0 a0Var4 = this.k;
        if (a0Var4 != null) {
            a0Var4.a(22);
        }
        return true;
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
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, this.h);
        View view2 = null;
        if (this.d != null) {
            int dimensionPixelSize = this.r ? 0 : getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary);
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
                relativeLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
            }
            relativeLayout.setLayoutParams(marginLayoutParams);
        }
        Context context = this.h;
        if (context != null) {
            if (com.onetrust.otpublishers.headless.accessibility.a.a(context) == null) {
                TextView textView = this.a;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
                } else {
                    view2 = textView;
                }
                com.onetrust.otpublishers.headless.accessibility.a.a(view2, false);
                return;
            }
            LinearLayout linearLayout = this.e;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
                linearLayout = null;
            }
            linearLayout.setNextFocusUpId(-1);
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
                textView2 = null;
            }
            com.onetrust.otpublishers.headless.accessibility.a.a((View) textView2, true);
        }
        TextView textView3 = this.c;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView3 = null;
        }
        CheckBox checkBox = this.f;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        textView3.setLabelFor(checkBox.getId());
        Button button = this.b;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        button.setAccessibilityDelegate(new C0131i(this));
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        } else {
            view2 = linearLayout2;
        }
        view2.setAccessibilityDelegate(new C0132j(this));
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    public final void a() {
        String str;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        ScrollView scrollView = this.g;
        Button button = null;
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
        JSONObject jSONObject = this.j;
        textView.setText(jSONObject != null ? jSONObject.optString("name") : null);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
                textView2 = null;
            }
            textView2.setTextAlignment(5);
        }
        Button button2 = this.b;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.q;
        button2.setText(kVar != null ? kVar.c : null);
        TextView textView3 = this.c;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar = this.p;
        textView3.setText((zVar == null || (c = zVar.h) == null) ? null : c.e);
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        this.m = false;
        JSONObject jSONObject2 = this.j;
        Intrinsics.checkNotNull(jSONObject2);
        int iOptInt = jSONObject2.optInt("consentStatus");
        CheckBox checkBox = this.f;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        checkBox.setChecked(iOptInt == 1);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar2 = this.p;
        if (zVar2 != null && (str2 = zVar2.a) != null) {
            this.n = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str2);
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(Color.parseColor(str2));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = t;
        if (uVar == null || (str = uVar.y.c) == null || str.length() == 0) {
            return;
        }
        TextView textView4 = this.a;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView4 = null;
        }
        textView4.setTextColor(Color.parseColor(str));
        Button button3 = this.b;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button3 = null;
        }
        button3.setTextColor(Color.parseColor(str));
        a(str, this.n);
        C0150c c0150c = t.L;
        Intrinsics.checkNotNullExpressionValue(c0150c, "getConfirmMyChoiceProperty(...)");
        Button button4 = this.b;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
        } else {
            button = button4;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, button, c0150c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(ViewOnKeyListenerC0133k viewOnKeyListenerC0133k, CompoundButton compoundButton, boolean z) {
        String string;
        String strOptString;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0133k, "this$0");
        JSONObject jSONObject = viewOnKeyListenerC0133k.j;
        if (jSONObject == null || (strOptString = jSONObject.optString(DistributedTracing.NR_ID_ATTRIBUTE)) == null) {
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
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnKeyListenerC0133k.i;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.GOOGLE, string, z);
        }
        if (viewOnKeyListenerC0133k.m) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = viewOnKeyListenerC0133k.l;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        LinearLayout linearLayout = null;
        if (str != null && str.length() != 0) {
            int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
            CheckBox checkBox = this.f;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox = null;
            }
            CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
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
}
