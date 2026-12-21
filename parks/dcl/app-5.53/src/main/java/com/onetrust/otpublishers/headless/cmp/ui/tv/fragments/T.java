package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/T;", "Landroidx/fragment/app/Fragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPTVVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,1124:1\n1#2:1125\n260#3:1126\n260#3:1127\n107#4:1128\n79#4,22:1129\n107#4:1151\n79#4,22:1152\n*S KotlinDebug\n*F\n+ 1 OTCMPTVVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorDetailFragment\n*L\n381#1:1126\n388#1:1127\n758#1:1128\n758#1:1129,22\n774#1:1151\n774#1:1152,22\n*E\n"})
public final class T extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u L = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u();
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j A;
    public com.onetrust.otpublishers.headless.Internal.Event.a B;
    public String E;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z H;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.k I;
    public boolean J;
    public Trace _nr_trace;
    public TextView a;
    public Button b;
    public Button c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public LinearLayout i;
    public LinearLayout j;
    public RelativeLayout k;
    public ImageView l;
    public ImageView m;
    public LinearLayout n;
    public LinearLayout o;
    public View p;
    public RecyclerView q;
    public CheckBox r;
    public CheckBox s;
    public ScrollView t;
    public View u;
    public Context v;
    public OTPublishersHeadlessSDK w;
    public JSONObject x;
    public a0 y;
    public JSONObject z;
    public boolean C = true;
    public boolean D = true;
    public int F = -1;
    public final ArrayList<View> G = new ArrayList<>();
    public int K = -1;

    @Instrumented
    public static final class a {
        public static void b(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar) throws JSONException {
            String string = jSONObject.getString("stdRetention");
            if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
                return;
            }
            Intrinsics.checkNotNull(string);
            if (Integer.parseInt(string) >= 0) {
                jSONObject2.put(kVar.e() + " (" + string + " " + kVar.n() + ")", 5);
            }
        }

        public static String a(String str, String str2, JSONObject jSONObject, String str3) {
            if (!jSONObject.has(str2) || com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                return str;
            }
            String strOptString = jSONObject.optString(str2);
            if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                return str;
            }
            Intrinsics.checkNotNull(strOptString);
            if (Integer.parseInt(strOptString) < 0) {
                return str;
            }
            return str + " (" + strOptString + " " + str3 + ")";
        }

        public static void b(JSONArray jSONArray, String str, JSONObject jSONObject, boolean z, boolean z2, JSONObject jSONObject2, String str2) {
            String strOptString;
            if (jSONArray != null) {
                try {
                    if (jSONArray.length() > 0) {
                        jSONObject.put(str, 1);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                                if (z2) {
                                    strOptString = jSONObjectOptJSONObject == null ? jSONObjectOptJSONObject.toString() : JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
                                } else {
                                    strOptString = jSONObjectOptJSONObject.optString("name");
                                }
                                if (jSONObject2 != null && jSONObjectOptJSONObject.has(DistributedTracing.NR_ID_ATTRIBUTE)) {
                                    Intrinsics.checkNotNull(strOptString);
                                    String string = jSONObjectOptJSONObject.getString(DistributedTracing.NR_ID_ATTRIBUTE);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    strOptString = a(strOptString, string, jSONObject2, str2);
                                }
                                jSONObject.put(strOptString, z2 ? z ? 4 : 3 : 2);
                            }
                        }
                    }
                } catch (JSONException e) {
                    OTLogger.c("OneTrust", "exception thrown while constructing vendor purpose data, err: " + e);
                }
            }
        }
    }

    public final void d() {
        a();
        if (this.n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        }
        LinearLayout linearLayout = this.n;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout2 = this.n;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            } else {
                view = linearLayout2;
            }
            view.requestFocus();
            return;
        }
        if (this.o == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
        }
        LinearLayout linearLayout3 = this.o;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            linearLayout3 = null;
        }
        if (linearLayout3.getVisibility() == 0) {
            LinearLayout linearLayout4 = this.o;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            } else {
                view = linearLayout4;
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
        if (!com.onetrust.otpublishers.headless.Internal.d.a(button.getText().toString())) {
            Button button2 = this.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            } else {
                view = button2;
            }
            view.requestFocus();
            return;
        }
        if (this.c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
        }
        Button button3 = this.c;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button3 = null;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a(button3.getText().toString())) {
            return;
        }
        Button button4 = this.c;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
        } else {
            view = button4;
        }
        view.requestFocus();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024 A[PHI: r3
  0x0024: PHI (r3v4 android.view.View) = (r3v1 android.view.View), (r3v2 android.view.View), (r3v3 android.view.View), (r3v7 android.view.View) binds: [B:45:0x0090, B:34:0x0068, B:23:0x0040, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void e() {
        View view;
        a();
        if (this.n == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        }
        LinearLayout linearLayout = this.n;
        final View view2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            view = this.n;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            } else {
                view2 = view;
            }
        } else {
            if (this.o == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            }
            LinearLayout linearLayout2 = this.o;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
                linearLayout2 = null;
            }
            if (linearLayout2.getVisibility() == 0) {
                view = this.o;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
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
                if (com.onetrust.otpublishers.headless.Internal.d.a(button.getText().toString())) {
                    if (this.c == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                    }
                    Button button2 = this.c;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                        button2 = null;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(button2.getText().toString())) {
                        view = this.c;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                        } else {
                            view2 = view;
                        }
                    }
                } else {
                    view = this.b;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                    } else {
                        view2 = view;
                    }
                }
            }
        }
        if (view2 != null) {
            ViewCompat.setImportantForAccessibility(view2, 1);
            view2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.T$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    T.b(view2);
                }
            }, 1000L);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("T");
        try {
            TraceMachine.enterMethod(this._nr_trace, "T#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "T#onCreate", null);
        }
        super.onCreate(bundle);
        this.v = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        try {
            TraceMachine.enterMethod(this._nr_trace, "T#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "T#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.v;
        if (context == null) {
            View viewInflate = layoutInflater.inflate(R$layout.ot_vendor_details_tv_fragment, viewGroup, false);
            TraceMachine.exitMethod();
            return viewInflate;
        }
        int i = R$layout.ot_vendor_details_tv_fragment;
        View viewInflate2 = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "getOTView(...)");
        this.z = new JSONObject();
        Intrinsics.checkNotNullParameter(context, "context");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVarA = new com.onetrust.otpublishers.headless.cmp.f(22, context).a();
        this.I = kVarA;
        this.H = kVarA != null ? kVarA.C : null;
        a(viewInflate2);
        c();
        this.F = 0;
        JSONObject jSONObject = this.x;
        if (jSONObject != null && !jSONObject.has("IS_EMPTY_OBJECT")) {
            TraceMachine.exitMethod();
            return viewInflate2;
        }
        viewInflate2.findViewById(R$id.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate2;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        this.G.clear();
        this.A = null;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = L;
        Button button = null;
        C0150c c0150c = uVar != null ? uVar.L : null;
        if (view.getId() == R$id.tv_vd_card_consent) {
            if (z) {
                b(c0150c != null ? c0150c.j : null, c0150c != null ? c0150c.i : null);
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = L;
                b((uVar2 == null || (c2 = uVar2.y) == null) ? null : c2.c, this.E);
            }
        }
        if (view.getId() == R$id.tv_vd_card_li) {
            if (z) {
                c(c0150c != null ? c0150c.j : null, c0150c != null ? c0150c.i : null);
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = L;
                c((uVar3 == null || (c = uVar3.y) == null) ? null : c.c, this.E);
            }
        }
        if (view.getId() == R$id.vendors_privacy_notice_tv) {
            Button button2 = this.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button2, c0150c);
        }
        if (view.getId() == R$id.vendors_privacy_li_notice_tv) {
            Button button3 = this.c;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            } else {
                button = button3;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, c0150c);
        }
        if (view.getId() == R$id.lifespan_desc_tv && z && this.F <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.T$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    T.d(this.f$0);
                }
            });
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        a0 a0Var;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        CheckBox checkBox = null;
        CheckBox checkBox2 = null;
        if (view.getId() == R$id.tv_vd_card_consent && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            this.C = true;
            CheckBox checkBox3 = this.r;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox3 = null;
            }
            boolean z = !checkBox3.isChecked();
            CheckBox checkBox4 = this.r;
            if (checkBox4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            } else {
                checkBox = checkBox4;
            }
            checkBox.setChecked(z);
            return true;
        }
        if (view.getId() == R$id.tv_vd_card_li && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            this.D = true;
            CheckBox checkBox5 = this.s;
            if (checkBox5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
                checkBox5 = null;
            }
            boolean z2 = !checkBox5.isChecked();
            CheckBox checkBox6 = this.s;
            if (checkBox6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            } else {
                checkBox2 = checkBox6;
            }
            checkBox2.setChecked(z2);
            return true;
        }
        if (view.getId() == R$id.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            JSONObject jSONObject = this.x;
            String strOptString = (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject2.optString("privacy");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.I;
            a(strOptString, kVar != null ? kVar.c : null);
        }
        if (view.getId() == R$id.vendors_privacy_li_notice_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            JSONObject jSONObject2 = this.x;
            String strOptString2 = (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject.optString("legIntClaim");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.I;
            a(strOptString2, kVar2 != null ? kVar2.d : null);
        }
        if (i == 4 && keyEvent.getAction() == 1 && (a0Var = this.y) != null) {
            a0Var.a(24);
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 24) {
            a0 a0Var2 = this.y;
            if (a0Var2 != null) {
                a0Var2.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 22) {
            return false;
        }
        a0 a0Var3 = this.y;
        if (a0Var3 != null) {
            a0Var3.g();
        }
        a0 a0Var4 = this.y;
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
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, this.v);
        View view2 = null;
        if (this.k != null) {
            int dimensionPixelSize = this.J ? 0 : getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary);
            RelativeLayout relativeLayout = this.k;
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
        Context context = this.v;
        if ((context != null ? com.onetrust.otpublishers.headless.accessibility.a.a(context) : null) == null) {
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            } else {
                view2 = textView;
            }
            com.onetrust.otpublishers.headless.accessibility.a.a(view2, false);
            return;
        }
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView2 = null;
        }
        ViewCompat.setAccessibilityHeading(textView2, true);
        TextView textView3 = this.a;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView3 = null;
        }
        com.onetrust.otpublishers.headless.accessibility.a.a((View) textView3, true);
        TextView textView4 = this.f;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView4 = null;
        }
        CheckBox checkBox = this.r;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        textView4.setLabelFor(checkBox.getId());
        TextView textView5 = this.g;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView5 = null;
        }
        CheckBox checkBox2 = this.s;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox2 = null;
        }
        textView5.setLabelFor(checkBox2.getId());
        Button button = this.b;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        button.setAccessibilityDelegate(new U(this));
        Button button2 = this.c;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button2 = null;
        }
        button2.setAccessibilityDelegate(new V(this));
        LinearLayout linearLayout = this.n;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout = null;
        }
        linearLayout.setAccessibilityDelegate(new W(this));
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
        } else {
            view2 = linearLayout2;
        }
        view2.setAccessibilityDelegate(new X(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(T t, CompoundButton compoundButton, boolean z) {
        String string;
        String strOptString;
        Intrinsics.checkNotNullParameter(t, "this$0");
        JSONObject jSONObject = t.x;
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
        if (string != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = t.w;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updateVendorLegitInterest(string, z);
            }
            if (t.D) {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
                bVar.b = string;
                bVar.c = z ? 1 : 0;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = t.B;
                if (aVar != null) {
                    aVar.a(bVar);
                } else {
                    OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0164  */
    /* JADX WARN: Code duplicated, block: B:103:0x0168  */
    @SuppressLint({"SetTextI18n"})
    public final void c() {
        T t;
        View view;
        String strA;
        String str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cF;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar;
        JSONObject jSONObjectA = a(this.I, this.z);
        String strC = L.E().c();
        String strC2 = (strC == null || strC.length() == 0) ? "#E8E8E8" : L.E().c();
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar2 = this.A;
        Button button = null;
        if (jVar2 == null) {
            Context context = this.v;
            if (context != null) {
                t = this;
                jVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j(jSONObjectA, t, context, this.I, strC2, com.onetrust.otpublishers.headless.cmp.ui.tv.a.c());
            } else {
                t = this;
                jVar = null;
            }
            t.A = jVar;
            if (jVar != null) {
                jVar.a(t.J);
            }
            RecyclerView recyclerView = t.q;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeLists");
                recyclerView = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(t.v));
            RecyclerView recyclerView2 = t.q;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeLists");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter(t.A);
        } else {
            t = this;
            jVar2.a(jSONObjectA);
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar3 = t.A;
            if (jVar3 != null) {
                jVar3.notifyDataSetChanged();
            }
        }
        ScrollView scrollView = t.t;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            scrollView = null;
        }
        scrollView.setSmoothScrollingEnabled(true);
        TextView textView = t.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView = null;
        }
        JSONObject jSONObject = t.x;
        textView.setText(jSONObject != null ? jSONObject.optString("name") : null);
        JSONObject jSONObject2 = t.x;
        if (com.onetrust.otpublishers.headless.Internal.d.a((jSONObject2 == null || (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject2.optString("privacy"))) {
            LinearLayout linearLayout = t.i;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        } else {
            Button button2 = t.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = t.I;
            button2.setText(kVar != null ? kVar.z() : null);
            LinearLayout linearLayout2 = t.i;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
        }
        JSONObject jSONObject3 = t.x;
        if (com.onetrust.otpublishers.headless.Internal.d.a((jSONObject3 == null || (jSONObjectOptJSONObject = jSONObject3.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject.optString("legIntClaim"))) {
            LinearLayout linearLayout3 = t.j;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
        } else {
            Button button3 = t.c;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = t.I;
            button3.setText(kVar2 != null ? kVar2.k() : null);
            LinearLayout linearLayout4 = t.j;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(0);
        }
        LinearLayout linearLayout5 = t.i;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
            linearLayout5 = null;
        }
        if (linearLayout5.getVisibility() == 0) {
            view = t.u;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                view = null;
            }
            view.setVisibility(0);
        } else {
            LinearLayout linearLayout6 = t.j;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
                linearLayout6 = null;
            }
            if (linearLayout6.getVisibility() == 0) {
                view = t.u;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                    view = null;
                }
                view.setVisibility(0);
            } else {
                View view2 = t.u;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                    view2 = null;
                }
                view2.setVisibility(8);
            }
        }
        TextView textView2 = t.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanLabel");
            textView2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar3 = t.I;
        textView2.setText((kVar3 != null ? kVar3.q() : null) + ": ");
        TextView textView3 = t.e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
            textView3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar4 = t.I;
        if (kVar4 != null) {
            JSONObject jSONObject4 = t.x;
            strA = com.onetrust.otpublishers.headless.cmp.h.a(jSONObject4 != null ? jSONObject4.optLong("cookieMaxAgeSeconds") : 0L, kVar4);
        } else {
            strA = null;
        }
        textView3.setText(strA);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(t.requireContext())) {
            TextView textView4 = t.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
                textView4 = null;
            }
            textView4.setTextAlignment(5);
        }
        TextView textView5 = t.f;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView5 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar = t.H;
        textView5.setText((zVar == null || (c = zVar.c()) == null) ? null : c.b());
        TextView textView6 = t.g;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView6 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar2 = t.H;
        textView6.setText((zVar2 == null || (cF = zVar2.f()) == null) ? null : cF.b());
        TextView textView7 = t.h;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
            textView7 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar5 = t.I;
        textView7.setText(kVar5 != null ? kVar5.b() : null);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(t.requireContext())) {
            TextView textView8 = t.h;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
                textView8 = null;
            }
            textView8.setTextAlignment(5);
        }
        JSONObject jSONObject5 = t.x;
        if (jSONObject5 != null) {
            int iOptInt = jSONObject5.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            t.C = false;
            t.D = false;
            CheckBox checkBox = t.s;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
                checkBox = null;
            }
            checkBox.setChecked(iOptInt == 1);
            JSONObject jSONObject6 = t.x;
            Integer numValueOf = jSONObject6 != null ? Integer.valueOf(jSONObject6.optInt("consentStatus")) : null;
            CheckBox checkBox2 = t.r;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox2 = null;
            }
            checkBox2.setChecked(numValueOf != null && numValueOf.intValue() == 1);
            int iOptInt2 = jSONObject5.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            LinearLayout linearLayout7 = t.o;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
                linearLayout7 = null;
            }
            linearLayout7.setVisibility(com.onetrust.otpublishers.headless.cmp.ui.b.a(iOptInt2));
            int iOptInt3 = jSONObject5.optInt("consentStatus");
            LinearLayout linearLayout8 = t.n;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
                linearLayout8 = null;
            }
            linearLayout8.setVisibility(com.onetrust.otpublishers.headless.cmp.ui.b.a(iOptInt3));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar3 = t.H;
        if (zVar3 != null && (str = zVar3.a) != null) {
            t.E = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str);
            RelativeLayout relativeLayout = t.k;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = L;
        if (uVar != null) {
            String str2 = uVar.y.c;
            if (str2 == null || str2.length() == 0) {
                str2 = "#000000";
            }
            TextView textView9 = t.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
                textView9 = null;
            }
            textView9.setTextColor(Color.parseColor(str2));
            Button button4 = t.b;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button4 = null;
            }
            button4.setTextColor(Color.parseColor(str2));
            Button button5 = t.c;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                button5 = null;
            }
            button5.setTextColor(Color.parseColor(str2));
            TextView textView10 = t.h;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
                textView10 = null;
            }
            textView10.setTextColor(Color.parseColor(str2));
            TextView textView11 = t.d;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLifespanLabel");
                textView11 = null;
            }
            textView11.setTextColor(Color.parseColor(str2));
            TextView textView12 = t.e;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
                textView12 = null;
            }
            textView12.setTextColor(Color.parseColor(str2));
            View view3 = t.p;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkboxDiv");
                view3 = null;
            }
            view3.setBackgroundColor(Color.parseColor(str2));
            ImageView imageView = t.l;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyConsentArrow");
                imageView = null;
            }
            imageView.getDrawable().setTint(Color.parseColor(str2));
            ImageView imageView2 = t.m;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLIArrow");
                imageView2 = null;
            }
            imageView2.getDrawable().setTint(Color.parseColor(str2));
            View view4 = t.u;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                view4 = null;
            }
            view4.setBackgroundColor(Color.parseColor(str2));
            t.b(str2, t.E);
            t.c(str2, t.E);
            C0150c c0150c = L.L;
            Intrinsics.checkNotNullExpressionValue(c0150c, "getConfirmMyChoiceProperty(...)");
            Button button6 = t.b;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button6 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, button6, c0150c);
            Button button7 = t.c;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            } else {
                button = button7;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, button, c0150c);
        }
    }

    public final void a(View view) {
        int id;
        int id2;
        View viewFindViewById = view.findViewById(R$id.vendor_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.a = textView;
        ArrayList<View> arrayList = this.G;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView = null;
        }
        arrayList.add(textView);
        View viewFindViewById2 = view.findViewById(R$id.vendors_privacy_notice_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.b = button;
        ArrayList<View> arrayList2 = this.G;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        arrayList2.add(button);
        View viewFindViewById3 = view.findViewById(R$id.vendors_privacy_li_notice_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        Button button2 = (Button) viewFindViewById3;
        this.c = button2;
        ArrayList<View> arrayList3 = this.G;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button2 = null;
        }
        arrayList3.add(button2);
        View viewFindViewById4 = view.findViewById(R$id.lifespan_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.VD_lifespan_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.ot_lifespan_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById6;
        ArrayList<View> arrayList4 = this.G;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifeSpanView");
            linearLayout = null;
        }
        arrayList4.add(linearLayout);
        View viewFindViewById7 = view.findViewById(R$id.vd_linearLyt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById7;
        this.k = relativeLayout;
        ArrayList<View> arrayList5 = this.G;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
            relativeLayout = null;
        }
        arrayList5.add(relativeLayout);
        View viewFindViewById8 = view.findViewById(R$id.tv_vd_card_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById8;
        this.n = linearLayout2;
        ArrayList<View> arrayList6 = this.G;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout2 = null;
        }
        arrayList6.add(linearLayout2);
        View viewFindViewById9 = view.findViewById(R$id.tv_vd_card_li);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewFindViewById9;
        this.o = linearLayout3;
        ArrayList<View> arrayList7 = this.G;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            linearLayout3 = null;
        }
        arrayList7.add(linearLayout3);
        View viewFindViewById10 = view.findViewById(R$id.vd_consent_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById10;
        this.f = textView3;
        ArrayList<View> arrayList8 = this.G;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView3 = null;
        }
        arrayList8.add(textView3);
        View viewFindViewById11 = view.findViewById(R$id.vd_li_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById11;
        this.g = textView4;
        ArrayList<View> arrayList9 = this.G;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView4 = null;
        }
        arrayList9.add(textView4);
        View viewFindViewById12 = view.findViewById(R$id.lifespan_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById12;
        this.h = textView5;
        ArrayList<View> arrayList10 = this.G;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
            textView5 = null;
        }
        arrayList10.add(textView5);
        View viewFindViewById13 = view.findViewById(R$id.tv_vd_cb_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.p = viewFindViewById13;
        ArrayList<View> arrayList11 = this.G;
        if (viewFindViewById13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkboxDiv");
            viewFindViewById13 = null;
        }
        arrayList11.add(viewFindViewById13);
        View viewFindViewById14 = view.findViewById(R$id.vd_purpose_rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        View view2 = (RecyclerView) viewFindViewById14;
        this.q = view2;
        ArrayList<View> arrayList12 = this.G;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeLists");
            view2 = null;
        }
        arrayList12.add(view2);
        View viewFindViewById15 = view.findViewById(R$id.tv_vd_consent_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById15;
        this.r = checkBox;
        ArrayList<View> arrayList13 = this.G;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        arrayList13.add(checkBox);
        View viewFindViewById16 = view.findViewById(R$id.tv_vd_li_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        CheckBox checkBox2 = (CheckBox) viewFindViewById16;
        this.s = checkBox2;
        ArrayList<View> arrayList14 = this.G;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox2 = null;
        }
        arrayList14.add(checkBox2);
        View viewFindViewById17 = view.findViewById(R$id.bg_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        ScrollView scrollView = (ScrollView) viewFindViewById17;
        this.t = scrollView;
        ArrayList<View> arrayList15 = this.G;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            scrollView = null;
        }
        arrayList15.add(scrollView);
        View viewFindViewById18 = view.findViewById(R$id.ot_vendors_privacy_notice_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        LinearLayout linearLayout4 = (LinearLayout) viewFindViewById18;
        this.i = linearLayout4;
        ArrayList<View> arrayList16 = this.G;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
            linearLayout4 = null;
        }
        arrayList16.add(linearLayout4);
        View viewFindViewById19 = view.findViewById(R$id.ot_vendors_privacy_li_notice_tv_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        LinearLayout linearLayout5 = (LinearLayout) viewFindViewById19;
        this.j = linearLayout5;
        ArrayList<View> arrayList17 = this.G;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
            linearLayout5 = null;
        }
        arrayList17.add(linearLayout5);
        View viewFindViewById20 = view.findViewById(R$id.tv_vendors_privacy_notice_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById20;
        this.l = imageView;
        ArrayList<View> arrayList18 = this.G;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyConsentArrow");
            imageView = null;
        }
        arrayList18.add(imageView);
        View viewFindViewById21 = view.findViewById(R$id.tv_vendors_privacy_li_notice_tv_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById21;
        this.m = imageView2;
        ArrayList<View> arrayList19 = this.G;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyLIArrow");
            imageView2 = null;
        }
        arrayList19.add(imageView2);
        View viewFindViewById22 = view.findViewById(R$id.tv_vd_cb_div_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.u = viewFindViewById22;
        ArrayList<View> arrayList20 = this.G;
        if (viewFindViewById22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
            viewFindViewById22 = null;
        }
        arrayList20.add(viewFindViewById22);
        CheckBox checkBox3 = this.r;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox3 = null;
        }
        checkBox3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.T$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                T.a(this.f$0, compoundButton, z);
            }
        });
        CheckBox checkBox4 = this.s;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox4 = null;
        }
        checkBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.T$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                T.b(this.f$0, compoundButton, z);
            }
        });
        LinearLayout linearLayout6 = this.n;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout6 = null;
        }
        linearLayout6.setOnKeyListener(this);
        LinearLayout linearLayout7 = this.o;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            linearLayout7 = null;
        }
        linearLayout7.setOnKeyListener(this);
        LinearLayout linearLayout8 = this.n;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout8 = null;
        }
        linearLayout8.setOnFocusChangeListener(this);
        LinearLayout linearLayout9 = this.o;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            linearLayout9 = null;
        }
        linearLayout9.setOnFocusChangeListener(this);
        Button button3 = this.b;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button3 = null;
        }
        button3.setOnKeyListener(this);
        Button button4 = this.c;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button4 = null;
        }
        button4.setOnKeyListener(this);
        Button button5 = this.b;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button5 = null;
        }
        button5.setOnFocusChangeListener(this);
        Button button6 = this.c;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button6 = null;
        }
        button6.setOnFocusChangeListener(this);
        TextView textView6 = this.h;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
            textView6 = null;
        }
        textView6.setOnFocusChangeListener(this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zB = com.onetrust.otpublishers.headless.accessibility.a.b(contextRequireContext);
        if (this.J && this.K != -1) {
            LinearLayout linearLayout10 = this.n;
            if (linearLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
                linearLayout10 = null;
            }
            if (linearLayout10.getVisibility() == 0) {
                LinearLayout linearLayout11 = this.n;
                if (linearLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentCard");
                    linearLayout11 = null;
                }
                if (zB) {
                    id2 = -1;
                } else if (!this.J || (id2 = this.K) == -1) {
                    LinearLayout linearLayout12 = this.n;
                    if (linearLayout12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consentCard");
                        linearLayout12 = null;
                    }
                    id2 = linearLayout12.getId();
                }
                linearLayout11.setNextFocusUpId(id2);
            } else {
                LinearLayout linearLayout13 = this.o;
                if (linearLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
                    linearLayout13 = null;
                }
                if (linearLayout13.getVisibility() == 0) {
                    LinearLayout linearLayout14 = this.o;
                    if (linearLayout14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
                        linearLayout14 = null;
                    }
                    if (zB) {
                        id = -1;
                    } else if (!this.J || (id = this.K) == -1) {
                        LinearLayout linearLayout15 = this.o;
                        if (linearLayout15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
                            linearLayout15 = null;
                        }
                        id = linearLayout15.getId();
                    }
                    linearLayout14.setNextFocusUpId(id);
                }
            }
        }
        Context context = this.v;
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.a.d(context)) {
            return;
        }
        for (View view3 : this.G) {
            if (view3 != null) {
                if (!this.J) {
                    int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                    if (iC == -1) {
                        iC = R$id.tv_btn_vl_confirm;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view3, iC);
                } else {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view3, view3.getId());
                }
            }
        }
        for (View view4 : this.G) {
            if (view4 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view4, R$id.vl_focus_redirector);
            }
        }
        TextView textView7 = this.e;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
            textView7 = null;
        }
        if (!this.J) {
            int iC2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
            if (iC2 == -1) {
                iC2 = R$id.tv_btn_vl_confirm;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(textView7, iC2);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(textView7, textView7.getId());
        }
        TextView textView8 = this.d;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanLabel");
        } else {
            textView2 = textView8;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView2, R$id.vl_focus_redirector);
    }

    public static final void d(T t) {
        Intrinsics.checkNotNullParameter(t, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar = t.A;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
            t.F = 2;
        }
    }

    public final void c(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)};
        CheckBox checkBox = this.s;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox = null;
        }
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str2));
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)};
        CheckBox checkBox = this.r;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        TextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str2));
    }

    public final void b() {
        a0 a0Var = this.y;
        if (a0Var != null) {
            a0Var.a(24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    public final JSONObject a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strA;
        String strS;
        String strL;
        String strF;
        String strI;
        String strR;
        String strH;
        String strC;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = this.x;
        if (jSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("dataRetention");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.I;
            if (kVar2 == null || !kVar2.A()) {
                jSONObjectOptJSONObject = null;
                jSONObjectOptJSONObject2 = null;
            } else {
                JSONObject jSONObject4 = this.x;
                JSONArray jSONArrayOptJSONArray = jSONObject4 != null ? jSONObject4.optJSONArray("dataDeclaration") : null;
                if (kVar == null || (strC = kVar.c()) == null) {
                    strC = "";
                }
                a.b(jSONArrayOptJSONArray, strC, jSONObject2, false, false, null, null);
                if (kVar != null) {
                    a(jSONObjectOptJSONObject3, jSONObject2, kVar);
                }
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("purposes");
                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("specialPurposes");
                } else {
                    jSONObjectOptJSONObject = null;
                    jSONObjectOptJSONObject2 = null;
                }
            }
            JSONObject jSONObject5 = this.x;
            JSONArray jSONArrayOptJSONArray2 = jSONObject5 != null ? jSONObject5.optJSONArray("purposes") : null;
            if (kVar == null || (strA = kVar.a()) == null) {
                strA = "";
            }
            a.b(jSONArrayOptJSONArray2, strA, jSONObject2, false, false, jSONObjectOptJSONObject, kVar != null ? kVar.n() : null);
            JSONObject jSONObject6 = this.x;
            JSONArray jSONArrayOptJSONArray3 = jSONObject6 != null ? jSONObject6.optJSONArray("specialPurposes") : null;
            if (kVar == null || (strS = kVar.s()) == null) {
                strS = "";
            }
            a.b(jSONArrayOptJSONArray3, strS, jSONObject2, false, false, jSONObjectOptJSONObject2, kVar != null ? kVar.n() : null);
            JSONObject jSONObject7 = this.x;
            JSONArray jSONArrayOptJSONArray4 = jSONObject7 != null ? jSONObject7.optJSONArray("legIntPurposes") : null;
            if (kVar == null || (strL = kVar.l()) == null) {
                strL = "";
            }
            a.b(jSONArrayOptJSONArray4, strL, jSONObject2, false, false, null, null);
            JSONArray jSONArrayOptJSONArray5 = jSONObject != null ? jSONObject.optJSONArray("disclosures") : null;
            if (kVar == null || (strF = kVar.f()) == null) {
                strF = "";
            }
            a.b(jSONArrayOptJSONArray5, strF, jSONObject2, false, true, null, null);
            a.b(jSONObject != null ? jSONObject.optJSONArray("domains") : null, (kVar == null || (strH = kVar.h()) == null) ? "" : strH, jSONObject2, true, true, null, null);
            JSONObject jSONObject8 = this.x;
            a.b(jSONObject8 != null ? jSONObject8.optJSONArray("specialFeatures") : null, (kVar == null || (strR = kVar.r()) == null) ? "" : strR, jSONObject2, false, false, null, null);
            JSONObject jSONObject9 = this.x;
            a.b(jSONObject9 != null ? jSONObject9.optJSONArray("features") : null, (kVar == null || (strI = kVar.i()) == null) ? "" : strI, jSONObject2, false, false, null, null);
            OTLogger.e("OneTrust", "vendor purposes:" + jSONObject2);
        }
        return jSONObject2;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar) {
        if (jSONObject != null) {
            try {
                String strD = kVar.d();
                if (strD == null) {
                    strD = "";
                }
                jSONObject2.put(strD, 1);
                if (!jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.a(jSONObject.getString("stdRetention"))) {
                    return;
                }
                a.b(jSONObject, jSONObject2, kVar);
            } catch (JSONException e) {
                OTLogger.c("TV Vendor", "Error on updating data retention, error = " + e.getMessage());
            }
        }
    }

    public final void a(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
            C c = new C();
            Bundle bundle = new Bundle();
            bundle.putString("OTTVQrCode", "QRCode");
            c.setArguments(bundle);
            c.b = str;
            c.c = str2;
            C.g = L;
            c.show(getChildFragmentManager(), "QRCode");
            return;
        }
        OTLogger.a("TV Vendor", 6, "Render QR code failed, Empty policy urls found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(T t, CompoundButton compoundButton, boolean z) {
        String string;
        String strOptString;
        Intrinsics.checkNotNullParameter(t, "this$0");
        JSONObject jSONObject = t.x;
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
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = t.w;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(string, z);
        }
        if (t.C) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = t.B;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void a() {
        JSONObject jSONObject = this.x;
        String strOptString = jSONObject != null ? jSONObject.optString("deviceStorageDisclosureUrl") : null;
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        Intrinsics.checkNotNullParameter(strOptString, "disclosureUrl");
        OTLogger.a("TV Vendor", 3, "IAB Vendor Disclosure API called ");
        Call<String> callA = ((com.onetrust.otpublishers.headless.cmp.api.q) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.cmp.api.q.class)).a(strOptString);
        if (callA != null) {
            callA.enqueue(new Y(this));
        }
    }

    public final void a(int i) {
        a0 a0Var = this.y;
        if (a0Var != null) {
            a0Var.g();
        }
        a0 a0Var2 = this.y;
        if (a0Var2 != null) {
            a0Var2.a(i);
        }
    }
}
