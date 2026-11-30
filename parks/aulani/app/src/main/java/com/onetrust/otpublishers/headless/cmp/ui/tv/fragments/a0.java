package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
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
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.C0180h;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/a0;", "Landroidx/fragment/app/Fragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class a0 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public static com.onetrust.otpublishers.headless.UI.UIProperty.u J = new com.onetrust.otpublishers.headless.UI.UIProperty.u();
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j A;
    public com.onetrust.otpublishers.headless.Internal.Event.a B;
    public String E;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z H;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.c I;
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
    public s0 y;
    public JSONObject z;
    public boolean C = true;
    public boolean D = true;
    public int F = -1;
    public final ArrayList<View> G = new ArrayList<>();

    public static final class a {
        public static void b(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) throws JSONException {
            String string = jSONObject.getString("stdRetention");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return;
            }
            Intrinsics.checkNotNull(string);
            if (Integer.parseInt(string) >= 0) {
                jSONObject2.put(cVar.e() + " (" + string + " " + cVar.n() + ")", 5);
            }
        }

        public static String a(String str, String str2, String str3, JSONObject jSONObject) {
            if (!jSONObject.has(str2) || com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                return str;
            }
            String strOptString = jSONObject.optString(str2);
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                return str;
            }
            Intrinsics.checkNotNull(strOptString);
            return Integer.parseInt(strOptString) >= 0 ? str + " (" + strOptString + " " + str3 + ")" : str;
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
                                    if (jSONObjectOptJSONObject instanceof JSONObject) {
                                        JSONObject jSONObject3 = jSONObjectOptJSONObject;
                                        strOptString = JSONObjectInstrumentation.toString(jSONObjectOptJSONObject);
                                    } else {
                                        strOptString = jSONObjectOptJSONObject.toString();
                                    }
                                } else {
                                    strOptString = jSONObjectOptJSONObject.optString("name");
                                }
                                if (jSONObject2 != null && jSONObjectOptJSONObject.has("id")) {
                                    Intrinsics.checkNotNull(strOptString);
                                    String string = jSONObjectOptJSONObject.getString("id");
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    strOptString = a(strOptString, string, str2, jSONObject2);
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

    /* JADX WARN: Code duplicated, block: B:90:0x014d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0151  */
    public final void d() {
        a0 a0Var;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar;
        View view;
        String strA;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cF;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectA = a(this.I, this.z);
        String strC = J.D().c();
        String strC2 = (strC == null || strC.length() == 0) ? "#E8E8E8" : J.D().c();
        Context context = this.v;
        Button button = null;
        if (context != null) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.I;
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            a0Var = this;
            jVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j(jSONObjectA, a0Var, context, cVar, strC2, com.onetrust.otpublishers.headless.cmp.ui.tv.a.b());
        } else {
            a0Var = this;
            jVar = null;
        }
        a0Var.A = jVar;
        RecyclerView recyclerView = a0Var.q;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeLists");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(a0Var.v));
        RecyclerView recyclerView2 = a0Var.q;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeLists");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(a0Var.A);
        ScrollView scrollView = a0Var.t;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            scrollView = null;
        }
        scrollView.setSmoothScrollingEnabled(true);
        TextView textView = a0Var.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView = null;
        }
        JSONObject jSONObject = a0Var.x;
        textView.setText(jSONObject != null ? jSONObject.optString("name") : null);
        JSONObject jSONObject2 = a0Var.x;
        if (com.onetrust.otpublishers.headless.Internal.d.d((jSONObject2 == null || (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject2.optString("privacy"))) {
            LinearLayout linearLayout = a0Var.i;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        } else {
            Button button2 = a0Var.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = a0Var.I;
            button2.setText(cVar2 != null ? cVar2.z() : null);
            LinearLayout linearLayout2 = a0Var.i;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
        }
        JSONObject jSONObject3 = a0Var.x;
        if (com.onetrust.otpublishers.headless.Internal.d.d((jSONObject3 == null || (jSONObjectOptJSONObject = jSONObject3.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject.optString("legIntClaim"))) {
            LinearLayout linearLayout3 = a0Var.j;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
        } else {
            Button button3 = a0Var.c;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = a0Var.I;
            button3.setText(cVar3 != null ? cVar3.k() : null);
            LinearLayout linearLayout4 = a0Var.j;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(0);
        }
        LinearLayout linearLayout5 = a0Var.i;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
            linearLayout5 = null;
        }
        if (linearLayout5.getVisibility() == 0) {
            view = a0Var.u;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                view = null;
            }
            view.setVisibility(0);
        } else {
            LinearLayout linearLayout6 = a0Var.j;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
                linearLayout6 = null;
            }
            if (linearLayout6.getVisibility() == 0) {
                view = a0Var.u;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                    view = null;
                }
                view.setVisibility(0);
            } else {
                View view2 = a0Var.u;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                    view2 = null;
                }
                view2.setVisibility(8);
            }
        }
        TextView textView2 = a0Var.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanLabel");
            textView2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = a0Var.I;
        textView2.setText((cVar4 != null ? cVar4.q() : null) + ": ");
        TextView textView3 = a0Var.e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
            textView3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = a0Var.I;
        if (cVar5 != null) {
            JSONObject jSONObject4 = a0Var.x;
            strA = com.onetrust.otpublishers.headless.cmp.g.a(jSONObject4 != null ? jSONObject4.optLong("cookieMaxAgeSeconds") : 0L, cVar5);
        } else {
            strA = null;
        }
        textView3.setText(strA);
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(a0Var.requireContext())) {
            TextView textView4 = a0Var.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
                textView4 = null;
            }
            textView4.setTextAlignment(5);
        }
        TextView textView5 = a0Var.f;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView5 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = a0Var.H;
        textView5.setText((zVar == null || (c = zVar.c()) == null) ? null : c.b());
        TextView textView6 = a0Var.g;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView6 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = a0Var.H;
        textView6.setText((zVar2 == null || (cF = zVar2.f()) == null) ? null : cF.b());
        TextView textView7 = a0Var.h;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
            textView7 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = a0Var.I;
        textView7.setText(cVar6 != null ? cVar6.b() : null);
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(a0Var.requireContext())) {
            TextView textView8 = a0Var.h;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
                textView8 = null;
            }
            textView8.setTextAlignment(5);
        }
        JSONObject jSONObject5 = a0Var.x;
        if (jSONObject5 != null) {
            int iOptInt = jSONObject5.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            a0Var.C = false;
            a0Var.D = false;
            CheckBox checkBox = a0Var.s;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
                checkBox = null;
            }
            checkBox.setChecked(iOptInt == 1);
            JSONObject jSONObject6 = a0Var.x;
            Integer numValueOf = jSONObject6 != null ? Integer.valueOf(jSONObject6.optInt("consentStatus")) : null;
            CheckBox checkBox2 = a0Var.r;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
                checkBox2 = null;
            }
            checkBox2.setChecked(numValueOf != null && numValueOf.intValue() == 1);
            int iOptInt2 = jSONObject5.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            LinearLayout linearLayout7 = a0Var.o;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
                linearLayout7 = null;
            }
            linearLayout7.setVisibility(com.onetrust.otpublishers.headless.cmp.ui.b.a(iOptInt2));
            int iOptInt3 = jSONObject5.optInt("consentStatus");
            LinearLayout linearLayout8 = a0Var.n;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentCard");
                linearLayout8 = null;
            }
            linearLayout8.setVisibility(com.onetrust.otpublishers.headless.cmp.ui.b.a(iOptInt3));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = a0Var.H;
        if (zVar3 != null && (str = zVar3.a) != null) {
            a0Var.E = com.onetrust.otpublishers.headless.UI.Helper.i.b(str);
            RelativeLayout relativeLayout = a0Var.k;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = J;
        if (uVar != null) {
            String str2 = uVar.A.c;
            if (str2 == null || str2.length() == 0) {
                str2 = "#000000";
            } else {
                TextView textView9 = a0Var.a;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
                    textView9 = null;
                }
                textView9.setTextColor(Color.parseColor(str2));
                Button button4 = a0Var.b;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                    button4 = null;
                }
                button4.setTextColor(Color.parseColor(str2));
                Button button5 = a0Var.c;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                    button5 = null;
                }
                button5.setTextColor(Color.parseColor(str2));
                TextView textView10 = a0Var.h;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
                    textView10 = null;
                }
                textView10.setTextColor(Color.parseColor(str2));
                TextView textView11 = a0Var.d;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLifespanLabel");
                    textView11 = null;
                }
                textView11.setTextColor(Color.parseColor(str2));
                TextView textView12 = a0Var.e;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
                    textView12 = null;
                }
                textView12.setTextColor(Color.parseColor(str2));
                View view3 = a0Var.p;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checkboxDiv");
                    view3 = null;
                }
                view3.setBackgroundColor(Color.parseColor(str2));
                ImageView imageView = a0Var.l;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyConsentArrow");
                    imageView = null;
                }
                imageView.getDrawable().setTint(Color.parseColor(str2));
                ImageView imageView2 = a0Var.m;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyLIArrow");
                    imageView2 = null;
                }
                imageView2.getDrawable().setTint(Color.parseColor(str2));
                View view4 = a0Var.u;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyBottomDivider");
                    view4 = null;
                }
                view4.setBackgroundColor(Color.parseColor(str2));
            }
            a0Var.b(str2, a0Var.E);
            a0Var.c(str2, a0Var.E);
            C0202c c0202c = J.N;
            Intrinsics.checkNotNullExpressionValue(c0202c, "getConfirmMyChoiceProperty(...)");
            Button button6 = a0Var.b;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button6 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button6, c0202c);
            Button button7 = a0Var.c;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            } else {
                button = button7;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button, c0202c);
        }
    }

    public final void e() {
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
        if (!com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) {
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
        if (com.onetrust.otpublishers.headless.Internal.d.d(button3.getText().toString())) {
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
    public final void f() {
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
                if (com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) {
                    if (this.c == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                    }
                    Button button2 = this.c;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
                        button2 = null;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(button2.getText().toString())) {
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
            view2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    a0.b(view2);
                }
            }, 1000L);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("a0");
        try {
            TraceMachine.enterMethod(this._nr_trace, "a0#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a0#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.v = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        try {
            TraceMachine.enterMethod(this._nr_trace, "a0#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a0#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.v;
        if (context == null) {
            View viewInflate = layoutInflater.inflate(R.layout.ot_vendor_details_tv_fragment, viewGroup, false);
            TraceMachine.exitMethod();
            return viewInflate;
        }
        int i = R.layout.ot_vendor_details_tv_fragment;
        View viewInflate2 = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "getOTView(...)");
        this.z = new JSONObject();
        Intrinsics.checkNotNullParameter(context, "context");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarA = new com.onetrust.otpublishers.headless.cmp.e(22, context).a();
        this.I = cVarA;
        this.H = cVarA != null ? cVarA.C : null;
        a(viewInflate2);
        d();
        this.F = 0;
        JSONObject jSONObject = this.x;
        if (jSONObject != null && !jSONObject.has("IS_EMPTY_OBJECT")) {
            TraceMachine.exitMethod();
            return viewInflate2;
        }
        viewInflate2.findViewById(R.id.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        Intrinsics.checkNotNullParameter(view, "view");
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = J;
        Button button = null;
        C0202c c0202c = uVar != null ? uVar.N : null;
        if (view.getId() == R.id.tv_vd_card_consent) {
            if (z) {
                b(c0202c != null ? c0202c.j : null, c0202c != null ? c0202c.i : null);
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = J;
                b((uVar2 == null || (c2 = uVar2.A) == null) ? null : c2.c, this.E);
            }
        }
        if (view.getId() == R.id.tv_vd_card_li) {
            if (z) {
                c(c0202c != null ? c0202c.j : null, c0202c != null ? c0202c.i : null);
            } else {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = J;
                c((uVar3 == null || (c = uVar3.A) == null) ? null : c.c, this.E);
            }
        }
        if (view.getId() == R.id.vendors_privacy_notice_tv) {
            Button button2 = this.b;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, c0202c);
        }
        if (view.getId() == R.id.vendors_privacy_li_notice_tv) {
            Button button3 = this.c;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            } else {
                button = button3;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, c0202c);
        }
        if (view.getId() == R.id.lifespan_desc_tv && z && this.F <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    a0.d(this.f$0);
                }
            });
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        s0 s0Var;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        CheckBox checkBox = null;
        CheckBox checkBox2 = null;
        if (view.getId() == R.id.tv_vd_card_consent && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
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
        if (view.getId() == R.id.tv_vd_card_li && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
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
        if (view.getId() == R.id.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            JSONObject jSONObject = this.x;
            String strOptString = (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject2.optString("privacy");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.I;
            a(strOptString, cVar != null ? cVar.c : null);
        }
        if (view.getId() == R.id.vendors_privacy_li_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            JSONObject jSONObject2 = this.x;
            String strOptString2 = (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("urls")) == null) ? null : jSONObjectOptJSONObject.optString("legIntClaim");
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.I;
            a(strOptString2, cVar2 != null ? cVar2.d : null);
        }
        if (i == 4 && keyEvent.getAction() == 1 && (s0Var = this.y) != null) {
            s0Var.a(24);
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            s0 s0Var2 = this.y;
            if (s0Var2 != null) {
                s0Var2.a(24);
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 22) {
            return false;
        }
        s0 s0Var3 = this.y;
        if (s0Var3 != null) {
            s0Var3.a(22);
        }
        return true;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final void onViewCreated(View view, Bundle bundle) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, this.v);
        Context context = this.v;
        LinearLayout linearLayout = null;
        if (context != null) {
            accessibilityManager = (AccessibilityManager) C0180h.a(context, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
        } else {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVendorName");
            textView = null;
        }
        ViewCompat.setAccessibilityHeading(textView, true);
        TextView textView2 = this.f;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView2 = null;
        }
        CheckBox checkBox = this.r;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        textView2.setLabelFor(checkBox.getId());
        TextView textView3 = this.g;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView3 = null;
        }
        CheckBox checkBox2 = this.s;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox2 = null;
        }
        textView3.setLabelFor(checkBox2.getId());
        Button button = this.b;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        button.setAccessibilityDelegate(new b0(this));
        Button button2 = this.c;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button2 = null;
        }
        button2.setAccessibilityDelegate(new c0(this));
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout2 = null;
        }
        linearLayout2.setAccessibilityDelegate(new d0(this));
        LinearLayout linearLayout3 = this.o;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setAccessibilityDelegate(new e0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(a0 a0Var, CompoundButton compoundButton, boolean z) {
        String string;
        String strOptString;
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        JSONObject jSONObject = a0Var.x;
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
        if (string != null) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = a0Var.w;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.updateVendorLegitInterest(string, z);
            }
            if (a0Var.D) {
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
                bVar.b = string;
                bVar.c = z ? 1 : 0;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = a0Var.B;
                if (aVar != null) {
                    aVar.a(bVar);
                } else {
                    OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
                }
            }
        }
    }

    public final void c(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)};
        CheckBox checkBox = this.s;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox = null;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, checkBox);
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

    public final void a(View view) {
        View viewFindViewById = view.findViewById(R.id.vendor_name_tv);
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
        View viewFindViewById2 = view.findViewById(R.id.vendors_privacy_notice_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.b = button;
        ArrayList<View> arrayList2 = this.G;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyUrl");
            button = null;
        }
        arrayList2.add(button);
        View viewFindViewById3 = view.findViewById(R.id.vendors_privacy_li_notice_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        Button button2 = (Button) viewFindViewById3;
        this.c = button2;
        ArrayList<View> arrayList3 = this.G;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPolicyLiUrl");
            button2 = null;
        }
        arrayList3.add(button2);
        View viewFindViewById4 = view.findViewById(R.id.lifespan_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.VD_lifespan_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.ot_lifespan_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById6;
        ArrayList<View> arrayList4 = this.G;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifeSpanView");
            linearLayout = null;
        }
        arrayList4.add(linearLayout);
        View viewFindViewById7 = view.findViewById(R.id.vd_linearLyt_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById7;
        this.k = relativeLayout;
        ArrayList<View> arrayList5 = this.G;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailLyt");
            relativeLayout = null;
        }
        arrayList5.add(relativeLayout);
        View viewFindViewById8 = view.findViewById(R.id.tv_vd_card_consent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById8;
        this.n = linearLayout2;
        ArrayList<View> arrayList6 = this.G;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCard");
            linearLayout2 = null;
        }
        arrayList6.add(linearLayout2);
        View viewFindViewById9 = view.findViewById(R.id.tv_vd_card_li);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewFindViewById9;
        this.o = linearLayout3;
        ArrayList<View> arrayList7 = this.G;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCard");
            linearLayout3 = null;
        }
        arrayList7.add(linearLayout3);
        View viewFindViewById10 = view.findViewById(R.id.vd_consent_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById10;
        this.f = textView3;
        ArrayList<View> arrayList8 = this.G;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentToggleLabel");
            textView3 = null;
        }
        arrayList8.add(textView3);
        View viewFindViewById11 = view.findViewById(R.id.vd_li_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById11;
        this.g = textView4;
        ArrayList<View> arrayList9 = this.G;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legToggleLabel");
            textView4 = null;
        }
        arrayList9.add(textView4);
        View viewFindViewById12 = view.findViewById(R.id.lifespan_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById12;
        this.h = textView5;
        ArrayList<View> arrayList10 = this.G;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifeSpanDesc");
            textView5 = null;
        }
        arrayList10.add(textView5);
        View viewFindViewById13 = view.findViewById(R.id.tv_vd_cb_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.p = viewFindViewById13;
        ArrayList<View> arrayList11 = this.G;
        if (viewFindViewById13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkboxDiv");
            viewFindViewById13 = null;
        }
        arrayList11.add(viewFindViewById13);
        View viewFindViewById14 = view.findViewById(R.id.vd_purpose_rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        View view2 = (RecyclerView) viewFindViewById14;
        this.q = view2;
        ArrayList<View> arrayList12 = this.G;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeLists");
            view2 = null;
        }
        arrayList12.add(view2);
        View viewFindViewById15 = view.findViewById(R.id.tv_vd_consent_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById15;
        this.r = checkBox;
        ArrayList<View> arrayList13 = this.G;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        arrayList13.add(checkBox);
        View viewFindViewById16 = view.findViewById(R.id.tv_vd_li_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        CheckBox checkBox2 = (CheckBox) viewFindViewById16;
        this.s = checkBox2;
        ArrayList<View> arrayList14 = this.G;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox2 = null;
        }
        arrayList14.add(checkBox2);
        View viewFindViewById17 = view.findViewById(R.id.bg_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        ScrollView scrollView = (ScrollView) viewFindViewById17;
        this.t = scrollView;
        ArrayList<View> arrayList15 = this.G;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            scrollView = null;
        }
        arrayList15.add(scrollView);
        View viewFindViewById18 = view.findViewById(R.id.ot_vendors_privacy_notice_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        LinearLayout linearLayout4 = (LinearLayout) viewFindViewById18;
        this.i = linearLayout4;
        ArrayList<View> arrayList16 = this.G;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyUrlLayout");
            linearLayout4 = null;
        }
        arrayList16.add(linearLayout4);
        View viewFindViewById19 = view.findViewById(R.id.ot_vendors_privacy_li_notice_tv_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        LinearLayout linearLayout5 = (LinearLayout) viewFindViewById19;
        this.j = linearLayout5;
        ArrayList<View> arrayList17 = this.G;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyLiUrlLayout");
            linearLayout5 = null;
        }
        arrayList17.add(linearLayout5);
        View viewFindViewById20 = view.findViewById(R.id.tv_vendors_privacy_notice_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById20;
        this.l = imageView;
        ArrayList<View> arrayList18 = this.G;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyConsentArrow");
            imageView = null;
        }
        arrayList18.add(imageView);
        View viewFindViewById21 = view.findViewById(R.id.tv_vendors_privacy_li_notice_tv_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById21;
        this.m = imageView2;
        ArrayList<View> arrayList19 = this.G;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyLIArrow");
            imageView2 = null;
        }
        arrayList19.add(imageView2);
        View viewFindViewById22 = view.findViewById(R.id.tv_vd_cb_div_bottom);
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
        checkBox3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                a0.a(this.f$0, compoundButton, z);
            }
        });
        CheckBox checkBox4 = this.s;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legIntCheckbox");
            checkBox4 = null;
        }
        checkBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                a0.b(this.f$0, compoundButton, z);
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
        Context context = this.v;
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            return;
        }
        for (View view3 : this.G) {
            if (view3 != null) {
                int iB = com.onetrust.otpublishers.headless.cmp.ui.tv.a.b();
                if (iB == -1) {
                    iB = R.id.tv_btn_vl_confirm;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.b(view3, iB);
            }
        }
        for (View view4 : this.G) {
            if (view4 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(view4, R.id.vl_focus_redirector);
            }
        }
        TextView textView7 = this.e;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanValue");
            textView7 = null;
        }
        int iB2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.b();
        if (iB2 == -1) {
            iB2 = R.id.tv_btn_vl_confirm;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(textView7, iB2);
        TextView textView8 = this.d;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLifespanLabel");
        } else {
            textView2 = textView8;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.a(textView2, R.id.vl_focus_redirector);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    public final JSONObject a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, JSONObject jSONObject) {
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.I;
            if (cVar2 == null || !cVar2.A()) {
                jSONObjectOptJSONObject = null;
                jSONObjectOptJSONObject2 = null;
            } else {
                JSONObject jSONObject4 = this.x;
                JSONArray jSONArrayOptJSONArray = jSONObject4 != null ? jSONObject4.optJSONArray("dataDeclaration") : null;
                if (cVar == null || (strC = cVar.c()) == null) {
                    strC = "";
                }
                a.b(jSONArrayOptJSONArray, strC, jSONObject2, false, false, null, null);
                if (cVar != null) {
                    a(jSONObjectOptJSONObject3, jSONObject2, cVar);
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
            if (cVar == null || (strA = cVar.a()) == null) {
                strA = "";
            }
            a.b(jSONArrayOptJSONArray2, strA, jSONObject2, false, false, jSONObjectOptJSONObject, cVar != null ? cVar.n() : null);
            JSONObject jSONObject6 = this.x;
            JSONArray jSONArrayOptJSONArray3 = jSONObject6 != null ? jSONObject6.optJSONArray("specialPurposes") : null;
            if (cVar == null || (strS = cVar.s()) == null) {
                strS = "";
            }
            a.b(jSONArrayOptJSONArray3, strS, jSONObject2, false, false, jSONObjectOptJSONObject2, cVar != null ? cVar.n() : null);
            JSONObject jSONObject7 = this.x;
            JSONArray jSONArrayOptJSONArray4 = jSONObject7 != null ? jSONObject7.optJSONArray("legIntPurposes") : null;
            if (cVar == null || (strL = cVar.l()) == null) {
                strL = "";
            }
            a.b(jSONArrayOptJSONArray4, strL, jSONObject2, false, false, null, null);
            JSONArray jSONArrayOptJSONArray5 = jSONObject != null ? jSONObject.optJSONArray("disclosures") : null;
            if (cVar == null || (strF = cVar.f()) == null) {
                strF = "";
            }
            a.b(jSONArrayOptJSONArray5, strF, jSONObject2, false, true, null, null);
            a.b(jSONObject != null ? jSONObject.optJSONArray("domains") : null, (cVar == null || (strH = cVar.h()) == null) ? "" : strH, jSONObject2, true, true, null, null);
            JSONObject jSONObject8 = this.x;
            a.b(jSONObject8 != null ? jSONObject8.optJSONArray("specialFeatures") : null, (cVar == null || (strR = cVar.r()) == null) ? "" : strR, jSONObject2, false, false, null, null);
            JSONObject jSONObject9 = this.x;
            a.b(jSONObject9 != null ? jSONObject9.optJSONArray("features") : null, (cVar == null || (strI = cVar.i()) == null) ? "" : strI, jSONObject2, false, false, null, null);
            OTLogger.e("OneTrust", "vendor purposes:" + jSONObject2);
        }
        return jSONObject2;
    }

    public static final void d(a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar = a0Var.A;
        if (jVar != null) {
            if (jVar != null) {
                jVar.notifyDataSetChanged();
            }
            a0Var.F = 2;
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) {
        if (jSONObject != null) {
            try {
                String strD = cVar.d();
                if (strD == null) {
                    strD = "";
                }
                jSONObject2.put(strD, 1);
                if (!jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.getString("stdRetention"))) {
                    return;
                }
                a.b(jSONObject, jSONObject2, cVar);
            } catch (JSONException e) {
                OTLogger.c("TV Vendor", "Error on updating data retention, error = " + e.getMessage());
            }
        }
    }

    public final void a(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = J.g;
            Intrinsics.checkNotNullParameter("QRCode", "fragmentTag");
            J j = new J();
            Bundle bundle = new Bundle();
            bundle.putString("OTTVQrCode", "QRCode");
            j.setArguments(bundle);
            j.b = str;
            j.c = str2;
            J.g = J;
            j.show(getChildFragmentManager(), "QRCode");
            return;
        }
        OTLogger.a("TV Vendor", 6, "Render QR code failed, Empty policy urls found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(a0 a0Var, CompoundButton compoundButton, boolean z) {
        String string;
        String strOptString;
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        JSONObject jSONObject = a0Var.x;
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
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = a0Var.w;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateVendorConsent(string, z);
        }
        if (a0Var.C) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = a0Var.B;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void c() {
        s0 s0Var = this.y;
        if (s0Var != null) {
            s0Var.a(22);
        }
    }

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)};
        CheckBox checkBox = this.r;
        LinearLayout linearLayout = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentCheckbox");
            checkBox = null;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, checkBox);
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

    public final void a() {
        JSONObject jSONObject = this.x;
        String strOptString = jSONObject != null ? jSONObject.optString("deviceStorageDisclosureUrl") : null;
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        Intrinsics.checkNotNullParameter(strOptString, "disclosureUrl");
        OTLogger.a("TV Vendor", 3, "IAB Vendor Disclosure API called ");
        Call<String> callA = ((com.onetrust.otpublishers.headless.cmp.api.p) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.cmp.api.p.class)).a(strOptString);
        if (callA != null) {
            callA.enqueue(new f0(this));
        }
    }

    public final void b() {
        s0 s0Var = this.y;
        if (s0Var != null) {
            s0Var.a(24);
        }
    }
}
