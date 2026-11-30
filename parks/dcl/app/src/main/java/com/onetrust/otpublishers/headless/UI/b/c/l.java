package com.onetrust.otpublishers.headless.UI.b.c;

import android.R;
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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.cardview.widget.CardView;
import androidx.core.widget.CompoundButtonCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class l extends Fragment implements com.onetrust.otpublishers.headless.UI.b.a.i.c, View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public ScrollView B;
    public String C;
    public com.onetrust.otpublishers.headless.UI.b.b.e D;
    public Trace _nr_trace;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public RelativeLayout i;
    public CardView j;
    public CardView k;
    public LinearLayout l;
    public LinearLayout m;
    public View n;
    public RecyclerView o;
    public Context p;
    public OTPublishersHeadlessSDK q;
    public JSONObject r;
    public a s;
    public com.onetrust.otpublishers.headless.UI.b.b.c t;
    public CheckBox u;
    public CheckBox v;
    public JSONObject w;
    public com.onetrust.otpublishers.headless.UI.b.a.i x;
    public com.onetrust.otpublishers.headless.Internal.Event.a y;
    public boolean z = true;
    public boolean A = true;
    public int E = -1;

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        com.onetrust.otpublishers.headless.UI.b.a.i iVar = this.x;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
            this.E = 2;
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.UI.b.b.e eVar) {
        String string = jSONObject.getString("stdRetention");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string) || Integer.parseInt(string) < 0) {
            return;
        }
        jSONObject2.put(eVar.A + " (" + string + " " + eVar.B + ")", 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(CompoundButton compoundButton, boolean z) {
        String strTrim = this.r.optString("id").trim();
        this.q.updateVendorLegitInterest(strTrim, z);
        if (this.A) {
            a(z, strTrim, 16);
        }
    }

    public final void a(View view) {
        CardView cardView;
        this.a = (TextView) view.findViewById(R$id.vendor_name_tv);
        this.b = (TextView) view.findViewById(R$id.vendors_privacy_notice_tv);
        this.c = (TextView) view.findViewById(R$id.vendors_privacy_li_notice_tv);
        this.d = (TextView) view.findViewById(R$id.lifespan_label_tv);
        this.e = (TextView) view.findViewById(R$id.VD_lifespan_value);
        this.i = (RelativeLayout) view.findViewById(R$id.vd_linearLyt_tv);
        this.j = (CardView) view.findViewById(R$id.tv_vd_card_consent);
        this.k = (CardView) view.findViewById(R$id.tv_vd_card_li);
        this.l = (LinearLayout) view.findViewById(R$id.vd_consent_lyt);
        this.m = (LinearLayout) view.findViewById(R$id.vd_li_lyt);
        this.f = (TextView) view.findViewById(R$id.vd_consent_label_tv);
        this.g = (TextView) view.findViewById(R$id.vd_li_label_tv);
        this.h = (TextView) view.findViewById(R$id.lifespan_desc_tv);
        this.n = view.findViewById(R$id.tv_vd_cb_div);
        this.o = (RecyclerView) view.findViewById(R$id.vd_purpose_rv);
        this.u = (CheckBox) view.findViewById(R$id.tv_vd_consent_cb);
        this.v = (CheckBox) view.findViewById(R$id.tv_vd_li_cb);
        this.B = (ScrollView) view.findViewById(R$id.bg_main);
        this.u.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.b.c.l$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
            }
        });
        this.v.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.b.c.l$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.b(compoundButton, z);
            }
        });
        this.j.setOnKeyListener(this);
        this.k.setOnKeyListener(this);
        this.j.setOnFocusChangeListener(this);
        this.k.setOnFocusChangeListener(this);
        this.b.setOnKeyListener(this);
        this.c.setOnKeyListener(this);
        this.b.setOnFocusChangeListener(this);
        this.c.setOnFocusChangeListener(this);
        this.h.setOnFocusChangeListener(this);
        if (this.k.getVisibility() == 8 && this.j.getVisibility() == 0) {
            cardView = this.j;
        } else if (this.k.getVisibility() != 0) {
            return;
        } else {
            cardView = this.k;
        }
        cardView.setNextFocusDownId(R$id.lifespan_desc_tv);
    }

    public final void a(String str, String str2) {
        CompoundButtonCompat.setButtonTintList(this.u, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f.setTextColor(Color.parseColor(str));
        this.l.setBackgroundColor(Color.parseColor(str2));
    }

    public void b() {
        ((n) this.s).a(24);
    }

    public final void b(String str, String str2) {
        CompoundButtonCompat.setButtonTintList(this.v, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.g.setTextColor(Color.parseColor(str));
        this.m.setBackgroundColor(Color.parseColor(str2));
    }

    public void c() {
        View view;
        com.onetrust.otpublishers.headless.UI.b.b.e eVar = this.D;
        if (eVar != null && !com.onetrust.otpublishers.headless.Internal.b.c(eVar.q)) {
            String str = this.D.q;
            OTLogger.a(3, "TV Vendor", "IAB Vendor Disclosure API called ");
            ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new k(this));
        }
        TextView textView = this.b;
        if (textView == null || com.onetrust.otpublishers.headless.Internal.b.c(textView.getText().toString())) {
            TextView textView2 = this.c;
            if (textView2 == null || com.onetrust.otpublishers.headless.Internal.b.c(textView2.getText().toString())) {
                CardView cardView = this.j;
                if (cardView == null || cardView.getVisibility() != 0) {
                    CardView cardView2 = this.k;
                    if (cardView2 == null || cardView2.getVisibility() != 0) {
                        return;
                    } else {
                        view = this.k;
                    }
                } else {
                    view = this.j;
                }
            } else {
                view = this.c;
            }
        } else {
            view = this.b;
        }
        view.requestFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("l");
        try {
            TraceMachine.enterMethod(this._nr_trace, "l#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "l#onCreate", null);
        }
        super.onCreate(bundle);
        this.p = getContext();
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "l#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "l#onCreateView", null);
        }
        Context context = this.p;
        int i = R$layout.ot_vendor_details_tv_fragment;
        if (new com.onetrust.otpublishers.headless.Internal.b().h(context)) {
            layoutInflater = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        this.w = new JSONObject();
        this.D = com.onetrust.otpublishers.headless.UI.b.b.e.a();
        a(viewInflate);
        this.D.a(this.r, OTVendorListMode.IAB);
        this.t = com.onetrust.otpublishers.headless.UI.b.b.c.c();
        this.x = new com.onetrust.otpublishers.headless.UI.b.a.i(a(this.D, this.w), this);
        this.o.setLayoutManager(new LinearLayoutManager(this.p));
        this.o.setAdapter(this.x);
        this.B.setSmoothScrollingEnabled(true);
        this.a.setText(this.D.c);
        if (com.onetrust.otpublishers.headless.Internal.b.c(this.D.d)) {
            this.b.setVisibility(8);
        } else {
            this.b.setText(this.D.f);
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(this.D.e)) {
            this.c.setVisibility(8);
        } else {
            this.c.setText(this.D.g);
            this.c.setVisibility(0);
        }
        this.d.setText(this.D.h);
        this.e.setText(this.D.i);
        this.f.setText(this.t.a(false));
        this.g.setText(this.t.i);
        this.h.setText(this.D.p);
        JSONObject jSONObject = this.r;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            this.z = false;
            this.A = false;
            this.v.setChecked(iOptInt == 1);
            this.u.setChecked(this.r.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
            this.k.setVisibility(this.t.a(this.r.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)));
            this.j.setVisibility(this.r.optInt(OTVendorUtils.CONSENT_TYPE) > -1 ? 0 : 8);
        }
        this.C = new com.onetrust.otpublishers.headless.UI.Helper.d().a(this.t.b());
        String strD = this.t.d();
        this.a.setTextColor(Color.parseColor(strD));
        this.b.setTextColor(Color.parseColor(strD));
        this.c.setTextColor(Color.parseColor(strD));
        this.h.setTextColor(Color.parseColor(strD));
        this.d.setTextColor(Color.parseColor(strD));
        this.e.setTextColor(Color.parseColor(strD));
        this.i.setBackgroundColor(Color.parseColor(this.t.b()));
        this.n.setBackgroundColor(Color.parseColor(strD));
        this.j.setCardElevation(1.0f);
        this.k.setCardElevation(1.0f);
        a(strD, this.C);
        b(strD, this.C);
        this.E = 0;
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        TextView textView;
        String strD;
        TextView textView2;
        String strD2;
        if (view.getId() == R$id.tv_vd_card_consent) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.t.k.y;
                a(cVar.j, cVar.i);
                this.j.setCardElevation(6.0f);
            } else {
                a(this.t.d(), this.C);
                this.j.setCardElevation(1.0f);
            }
        }
        if (view.getId() == R$id.tv_vd_card_li) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.t.k.y;
                b(cVar2.j, cVar2.i);
                this.k.setCardElevation(6.0f);
            } else {
                b(this.t.d(), this.C);
                this.k.setCardElevation(1.0f);
            }
        }
        if (view.getId() == R$id.vendors_privacy_notice_tv) {
            if (z) {
                this.b.setBackgroundColor(Color.parseColor(this.t.k.y.i));
                textView2 = this.b;
                strD2 = this.t.k.y.j;
            } else {
                this.b.setBackgroundColor(Color.parseColor(this.C));
                textView2 = this.b;
                strD2 = this.t.d();
            }
            textView2.setTextColor(Color.parseColor(strD2));
        }
        if (view.getId() == R$id.vendors_privacy_li_notice_tv) {
            if (z) {
                this.c.setBackgroundColor(Color.parseColor(this.t.k.y.i));
                textView = this.c;
                strD = this.t.k.y.j;
            } else {
                this.c.setBackgroundColor(Color.parseColor(this.C));
                textView = this.c;
                strD = this.t.d();
            }
            textView.setTextColor(Color.parseColor(strD));
        }
        if (view.getId() == R$id.lifespan_desc_tv && z && this.E <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.b.c.l$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[RETURN] */
    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        CheckBox checkBox;
        if (view.getId() != R$id.tv_vd_card_consent || com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) != 21) {
            if (view.getId() == R$id.tv_vd_card_li && com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 21) {
                this.A = true;
                checkBox = this.v;
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(this.D.d)) {
                this.b.setVisibility(8);
            } else if (view.getId() == R$id.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 21) {
                com.onetrust.otpublishers.headless.UI.Helper.d dVar = new com.onetrust.otpublishers.headless.UI.Helper.d();
                FragmentActivity activity = getActivity();
                com.onetrust.otpublishers.headless.UI.b.b.e eVar = this.D;
                dVar.a(activity, eVar.d, eVar.f, this.t.k.y);
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(this.D.e)) {
                this.c.setVisibility(8);
            } else if (view.getId() == R$id.vendors_privacy_li_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 21) {
                this.c.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = new com.onetrust.otpublishers.headless.UI.Helper.d();
                FragmentActivity activity2 = getActivity();
                com.onetrust.otpublishers.headless.UI.b.b.e eVar2 = this.D;
                dVar2.a(activity2, eVar2.e, eVar2.g, this.t.k.y);
            }
            if (i == 4 && keyEvent.getAction() == 1) {
                ((n) this.s).a(23);
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 24) {
                return false;
            }
            ((n) this.s).a(24);
            return true;
        }
        this.z = true;
        checkBox = this.u;
        checkBox.setChecked(!checkBox.isChecked());
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.D.d)) {
            this.b.setVisibility(8);
        } else if (view.getId() == R$id.vendors_privacy_notice_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.d dVar3 = new com.onetrust.otpublishers.headless.UI.Helper.d();
            FragmentActivity activity3 = getActivity();
            com.onetrust.otpublishers.headless.UI.b.b.e eVar3 = this.D;
            dVar3.a(activity3, eVar3.d, eVar3.f, this.t.k.y);
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.D.e)) {
            this.c.setVisibility(8);
        } else if (view.getId() == R$id.vendors_privacy_li_notice_tv) {
            this.c.setVisibility(0);
            com.onetrust.otpublishers.headless.UI.Helper.d dVar4 = new com.onetrust.otpublishers.headless.UI.Helper.d();
            FragmentActivity activity4 = getActivity();
            com.onetrust.otpublishers.headless.UI.b.b.e eVar4 = this.D;
            dVar4.a(activity4, eVar4.e, eVar4.g, this.t.k.y);
        }
        if (i == 4) {
            ((n) this.s).a(23);
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.d.a(i, keyEvent) == 24) {
            return false;
        }
        ((n) this.s).a(24);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public static void a(JSONArray jSONArray, String str, JSONObject jSONObject, boolean z, boolean z2, JSONObject jSONObject2, String str2) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    jSONObject.put(str, 1);
                    int i = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObject3 = jSONObject;
                        boolean z3 = z;
                        boolean z4 = z2;
                        JSONObject jSONObject4 = jSONObject2;
                        String str3 = str2;
                        a(jSONObject3, z4, jSONArray.optJSONObject(i), z3, jSONObject4, str3);
                        i++;
                        jSONObject = jSONObject3;
                        z2 = z4;
                        z = z3;
                        jSONObject2 = jSONObject4;
                        str2 = str3;
                    }
                }
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "exception thrown while constructing vendor purpose data, err: " + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CompoundButton compoundButton, boolean z) {
        String strTrim = this.r.optString("id").trim();
        this.q.updateVendorConsent(strTrim, z);
        if (this.z) {
            a(z, strTrim, 15);
        }
        ((n) this.s).getClass();
    }

    public static void a(JSONObject jSONObject, boolean z, JSONObject jSONObject2, boolean z2, JSONObject jSONObject3, String str) {
        String strOptString;
        int i;
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
            return;
        }
        if (z) {
            strOptString = jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
        } else {
            strOptString = jSONObject2.optString("name");
        }
        if (jSONObject3 != null && jSONObject2.has("id")) {
            String string = jSONObject2.getString("id");
            if (jSONObject3.has(string) && !com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                String strOptString2 = jSONObject3.optString(string);
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString2) && Integer.parseInt(strOptString2) >= 0) {
                    strOptString = strOptString + " (" + strOptString2 + " " + str + ")";
                }
            }
        }
        if (z) {
            i = z2 ? 4 : 3;
        } else {
            i = 2;
        }
        jSONObject.put(strOptString, i);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public final JSONObject a(com.onetrust.otpublishers.headless.UI.b.b.e eVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = this.r;
        if (jSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("dataRetention");
            if (com.onetrust.otpublishers.headless.Internal.b.d(this.t.f)) {
                a(this.r.optJSONArray("dataDeclaration"), eVar.y, jSONObject2, false, false, null, null);
                if (jSONObjectOptJSONObject3 != null) {
                    try {
                        jSONObject2.put(eVar.z, 1);
                        if (jSONObjectOptJSONObject3.has("stdRetention") && !com.onetrust.otpublishers.headless.Internal.b.c(jSONObjectOptJSONObject3.getString("stdRetention"))) {
                            a(jSONObjectOptJSONObject3, jSONObject2, eVar);
                        }
                    } catch (JSONException e) {
                        OTLogger.a(6, "TV Vendor", "Error on updating data retention, error = " + e.getMessage());
                    }
                }
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("purposes");
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("specialPurposes");
                } else {
                    jSONObjectOptJSONObject = null;
                    jSONObjectOptJSONObject2 = null;
                }
            } else {
                jSONObjectOptJSONObject = null;
                jSONObjectOptJSONObject2 = null;
            }
            a(this.r.optJSONArray("purposes"), eVar.k, jSONObject2, false, false, jSONObjectOptJSONObject2, eVar.B);
            a(this.r.optJSONArray("specialPurposes"), eVar.n, jSONObject2, false, false, jSONObjectOptJSONObject, eVar.B);
            a(this.r.optJSONArray("legIntPurposes"), eVar.l, jSONObject2, false, false, null, null);
            a(jSONObject.optJSONArray("disclosures"), eVar.j, jSONObject2, false, true, null, null);
            a(jSONObject.optJSONArray("domains"), eVar.w, jSONObject2, true, true, null, null);
            a(this.r.optJSONArray("specialFeatures"), eVar.o, jSONObject2, false, false, null, null);
            a(this.r.optJSONArray("features"), eVar.m, jSONObject2, false, false, null, null);
            OTLogger.a(2, "OneTrust", "vendor purposes:" + jSONObject2);
        }
        return jSONObject2;
    }

    public final void a(boolean z, String str, int i) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(i);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.y;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }
}
