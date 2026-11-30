package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.R;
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
import androidx.fragment.app.Fragment;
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
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class b3 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public com.onetrust.otpublishers.headless.Internal.Event.a A;
    public ScrollView D;
    public String E;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.e F;
    public View H;
    public Trace J;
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
    public Context r;
    public OTPublishersHeadlessSDK s;
    public JSONObject t;
    public r u;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c v;
    public CheckBox w;
    public CheckBox x;
    public JSONObject y;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.f0 z;
    public boolean B = true;
    public boolean C = true;
    public int G = -1;
    public final ArrayList<View> I = new ArrayList<>();

    public static void m0(JSONArray jSONArray, String str, JSONObject jSONObject, boolean z, boolean z2, JSONObject jSONObject2, String str2) {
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
                        p0(jSONObject3, z4, jSONArray.optJSONObject(i), z3, jSONObject4, str3);
                        i++;
                        jSONObject = jSONObject3;
                        z2 = z4;
                        z = z3;
                        jSONObject2 = jSONObject4;
                        str2 = str3;
                    }
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.g0.a("exception thrown while constructing vendor purpose data, err: ", e, 6, "OneTrust");
            }
        }
    }

    public static void o0(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar) throws JSONException {
        String string = jSONObject.getString("stdRetention");
        if (com.onetrust.otpublishers.headless.Internal.d.v(string) || Integer.parseInt(string) < 0) {
            return;
        }
        jSONObject2.put(eVar.A + " (" + string + " " + eVar.B + ")", 5);
    }

    public static void p0(JSONObject jSONObject, boolean z, JSONObject jSONObject2, boolean z2, JSONObject jSONObject3, String str) throws JSONException {
        String strOptString;
        int i;
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
            return;
        }
        if (z) {
            strOptString = jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
        } else {
            strOptString = jSONObject2.optString("name");
        }
        if (jSONObject3 != null && jSONObject2.has("id")) {
            String string = jSONObject2.getString("id");
            if (jSONObject3.has(string) && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                String strOptString2 = jSONObject3.optString(string);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2) && Integer.parseInt(strOptString2) >= 0) {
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

    public static /* synthetic */ void r0(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final /* synthetic */ void a() {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.f0 f0Var = this.z;
        if (f0Var != null) {
            f0Var.notifyDataSetChanged();
            this.G = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    public final JSONObject h0(com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = this.t;
        if (jSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("dataRetention");
            if (com.onetrust.otpublishers.headless.Internal.d.x(this.v.f)) {
                m0(this.t.optJSONArray("dataDeclaration"), eVar.y, jSONObject2, false, false, null, null);
                if (jSONObjectOptJSONObject3 != null) {
                    try {
                        jSONObject2.put(eVar.z, 1);
                        if (jSONObjectOptJSONObject3.has("stdRetention") && !com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject3.getString("stdRetention"))) {
                            o0(jSONObjectOptJSONObject3, jSONObject2, eVar);
                        }
                    } catch (JSONException e) {
                        com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error on updating data retention, error = "), 6, "TV Vendor");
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
            m0(this.t.optJSONArray("purposes"), eVar.k, jSONObject2, false, false, jSONObjectOptJSONObject2, eVar.B);
            m0(this.t.optJSONArray("specialPurposes"), eVar.n, jSONObject2, false, false, jSONObjectOptJSONObject, eVar.B);
            m0(this.t.optJSONArray("legIntPurposes"), eVar.l, jSONObject2, false, false, null, null);
            m0(jSONObject.optJSONArray("disclosures"), eVar.j, jSONObject2, false, true, null, null);
            m0(jSONObject.optJSONArray("domains"), eVar.w, jSONObject2, true, true, null, null);
            m0(this.t.optJSONArray("specialFeatures"), eVar.o, jSONObject2, false, false, null, null);
            m0(this.t.optJSONArray("features"), eVar.m, jSONObject2, false, false, null, null);
            OTLogger.a("OneTrust", 2, "vendor purposes:" + jSONObject2);
        }
        return jSONObject2;
    }

    public final void j0(View view) {
        TextView textView = (TextView) view.findViewById(mi0.d.vendor_name_tv);
        this.a = textView;
        this.I.add(textView);
        Button button = (Button) view.findViewById(mi0.d.vendors_privacy_notice_tv);
        this.b = button;
        this.I.add(button);
        Button button2 = (Button) view.findViewById(mi0.d.vendors_privacy_li_notice_tv);
        this.c = button2;
        this.I.add(button2);
        this.d = (TextView) view.findViewById(mi0.d.lifespan_label_tv);
        this.e = (TextView) view.findViewById(mi0.d.VD_lifespan_value);
        this.I.add((LinearLayout) view.findViewById(mi0.d.ot_lifespan_layout));
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(mi0.d.vd_linearLyt_tv);
        this.k = relativeLayout;
        this.I.add(relativeLayout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(mi0.d.tv_vd_card_consent);
        this.n = linearLayout;
        this.I.add(linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(mi0.d.tv_vd_card_li);
        this.o = linearLayout2;
        this.I.add(linearLayout2);
        TextView textView2 = (TextView) view.findViewById(mi0.d.vd_consent_label_tv);
        this.f = textView2;
        this.I.add(textView2);
        TextView textView3 = (TextView) view.findViewById(mi0.d.vd_li_label_tv);
        this.g = textView3;
        this.I.add(textView3);
        TextView textView4 = (TextView) view.findViewById(mi0.d.lifespan_desc_tv);
        this.h = textView4;
        this.I.add(textView4);
        View viewFindViewById = view.findViewById(mi0.d.tv_vd_cb_div);
        this.p = viewFindViewById;
        this.I.add(viewFindViewById);
        View view2 = (RecyclerView) view.findViewById(mi0.d.vd_purpose_rv);
        this.q = view2;
        this.I.add(view2);
        CheckBox checkBox = (CheckBox) view.findViewById(mi0.d.tv_vd_consent_cb);
        this.w = checkBox;
        this.I.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(mi0.d.tv_vd_li_cb);
        this.x = checkBox2;
        this.I.add(checkBox2);
        ScrollView scrollView = (ScrollView) view.findViewById(mi0.d.bg_main);
        this.D = scrollView;
        this.I.add(scrollView);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(mi0.d.ot_vendors_privacy_notice_layout);
        this.i = linearLayout3;
        this.I.add(linearLayout3);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(mi0.d.ot_vendors_privacy_li_notice_tv_layout);
        this.j = linearLayout4;
        this.I.add(linearLayout4);
        ImageView imageView = (ImageView) view.findViewById(mi0.d.tv_vendors_privacy_notice_arrow);
        this.l = imageView;
        this.I.add(imageView);
        ImageView imageView2 = (ImageView) view.findViewById(mi0.d.tv_vendors_privacy_li_notice_tv_arrow);
        this.m = imageView2;
        this.I.add(imageView2);
        View viewFindViewById2 = view.findViewById(mi0.d.tv_vd_cb_div_bottom);
        this.H = viewFindViewById2;
        this.I.add(viewFindViewById2);
        this.w.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.x2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.k0(compoundButton, z);
            }
        });
        this.x.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.y2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.s0(compoundButton, z);
            }
        });
        this.n.setOnKeyListener(this);
        this.o.setOnKeyListener(this);
        this.n.setOnFocusChangeListener(this);
        this.o.setOnFocusChangeListener(this);
        this.b.setOnKeyListener(this);
        this.c.setOnKeyListener(this);
        this.b.setOnFocusChangeListener(this);
        this.c.setOnFocusChangeListener(this);
        this.h.setOnFocusChangeListener(this);
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.r)) {
            Iterator<View> it = this.I.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(mi0.d.tv_btn_vl_confirm);
            }
            Iterator<View> it2 = this.I.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(mi0.d.vl_focus_redirector);
            }
            this.e.setNextFocusRightId(mi0.d.tv_btn_vl_confirm);
            this.d.setNextFocusLeftId(mi0.d.vl_focus_redirector);
        }
    }

    public final void k0(CompoundButton compoundButton, boolean z) {
        String strTrim = this.t.optString("id").trim();
        this.s.updateVendorConsent(strTrim, z);
        if (this.B) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = strTrim;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.A;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
        this.u.getClass();
    }

    public final void l0(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.w);
        this.f.setTextColor(Color.parseColor(str));
        this.n.setBackgroundColor(Color.parseColor(str2));
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("j0");
        try {
            TraceMachine.enterMethod(this.J, "j0#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "j0#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.r = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.J, "j0#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "j0#onCreateView", (ArrayList) null);
        }
        Context context = this.r;
        int i = mi0.e.ot_vendor_details_tv_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.y = new JSONObject();
        this.F = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
        j0(viewInflate);
        this.F.d(OTVendorListMode.IAB, this.t);
        this.v = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.z = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.f0(h0(this.F, this.y), this, this.r);
        this.q.setLayoutManager(new LinearLayoutManager(this.r));
        this.q.setAdapter(this.z);
        this.D.setSmoothScrollingEnabled(true);
        this.a.setText(this.F.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.F.d)) {
            this.i.setVisibility(8);
        } else {
            this.b.setText(this.F.f);
            this.i.setVisibility(0);
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.F.e)) {
            this.j.setVisibility(8);
        } else {
            this.c.setText(this.F.g);
            this.j.setVisibility(0);
        }
        if (this.i.getVisibility() == 0 || this.j.getVisibility() == 0) {
            this.H.setVisibility(0);
        } else {
            this.H.setVisibility(8);
        }
        this.d.setText(this.F.h);
        this.e.setText(this.F.i);
        this.f.setText(this.v.g);
        this.g.setText(this.v.h);
        this.h.setText(this.F.p);
        JSONObject jSONObject = this.t;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            this.B = false;
            this.C = false;
            this.x.setChecked(iOptInt == 1);
            this.w.setChecked(this.t.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
            this.o.setVisibility((!this.v.i || this.t.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) <= -1) ? 8 : 0);
            this.n.setVisibility(this.t.optInt(OTVendorUtils.CONSENT_TYPE) > -1 ? 0 : 8);
        }
        this.E = com.onetrust.otpublishers.headless.UI.Helper.j.l(this.v.a());
        String strL = this.v.l();
        this.a.setTextColor(Color.parseColor(strL));
        this.b.setTextColor(Color.parseColor(strL));
        this.c.setTextColor(Color.parseColor(strL));
        this.h.setTextColor(Color.parseColor(strL));
        this.d.setTextColor(Color.parseColor(strL));
        this.e.setTextColor(Color.parseColor(strL));
        this.k.setBackgroundColor(Color.parseColor(this.v.a()));
        this.p.setBackgroundColor(Color.parseColor(strL));
        l0(strL, this.E);
        t0(strL, this.E);
        this.l.getDrawable().setTint(Color.parseColor(strL));
        this.m.getDrawable().setTint(Color.parseColor(strL));
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.b, this.v.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.c, this.v.j.N);
        this.H.setBackgroundColor(Color.parseColor(strL));
        this.G = 0;
        JSONObject jSONObject2 = this.t;
        if (jSONObject2 != null && !jSONObject2.has("IS_EMPTY_OBJECT")) {
            TraceMachine.exitMethod();
            return viewInflate;
        }
        viewInflate.findViewById(mi0.d.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == mi0.d.tv_vd_card_consent) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.v.j.N;
                l0(hVar.j, hVar.i);
            } else {
                l0(this.v.l(), this.E);
            }
        }
        if (view.getId() == mi0.d.tv_vd_card_li) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.v.j.N;
                t0(hVar2.j, hVar2.i);
            } else {
                t0(this.v.l(), this.E);
            }
        }
        if (view.getId() == mi0.d.vendors_privacy_notice_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.b, this.v.j.N);
        }
        if (view.getId() == mi0.d.vendors_privacy_li_notice_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.c, this.v.j.N);
        }
        if (view.getId() == mi0.d.lifespan_desc_tv && z && this.G <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.z2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a();
                }
            });
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.r)) {
            return true;
        }
        if (view.getId() == mi0.d.tv_vd_card_consent && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.B = true;
            this.w.setChecked(!this.w.isChecked());
            return true;
        }
        if (view.getId() == mi0.d.tv_vd_card_li && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.C = true;
            this.x.setChecked(!this.x.isChecked());
            return true;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.F.d)) {
            this.i.setVisibility(8);
        } else if (view.getId() == mi0.d.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.F;
            String str = eVar.d;
            String str2 = eVar.f;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.v;
            v0 v0Var = new v0();
            Bundle bundle = new Bundle();
            bundle.putString("OTTVQrCode", "QRCode");
            v0Var.setArguments(bundle);
            v0Var.b = str;
            v0Var.c = str2;
            v0Var.f = cVar;
            v0Var.d = cVar.j.N;
            v0Var.show(getChildFragmentManager(), "QRCode");
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.F.e)) {
            this.j.setVisibility(8);
        } else if (view.getId() == mi0.d.vendors_privacy_li_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar2 = this.F;
            String str3 = eVar2.e;
            String str4 = eVar2.g;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.v;
            v0 v0Var2 = new v0();
            Bundle bundle2 = new Bundle();
            bundle2.putString("OTTVQrCode", "QRCode");
            v0Var2.setArguments(bundle2);
            v0Var2.b = str3;
            v0Var2.c = str4;
            v0Var2.f = cVar2;
            v0Var2.d = cVar2.j.N;
            v0Var2.show(getChildFragmentManager(), "QRCode");
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            this.u.a(24);
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.u.a(24);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 22) {
            return false;
        }
        this.u.a(22);
        return true;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        AccessibilityManager accessibilityManager = (AccessibilityManager) t2.a(this.r, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        androidx.core.view.r0.o0(this.a, true);
        this.f.setLabelFor(this.w.getId());
        this.g.setLabelFor(this.x.getId());
        this.b.setAccessibilityDelegate(new m2(this));
        this.c.setAccessibilityDelegate(new o2(this));
        this.n.setAccessibilityDelegate(new q2(this));
        this.o.setAccessibilityDelegate(new s2(this));
    }

    public final void q0() {
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.F;
        if (eVar != null && !com.onetrust.otpublishers.headless.Internal.d.v(eVar.q)) {
            String str = this.F.q;
            OTLogger.a("TV Vendor", 3, "IAB Vendor Disclosure API called ");
            ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new v2(this));
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            this.n.requestFocus();
            return;
        }
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
            this.o.requestFocus();
            return;
        }
        Button button = this.b;
        if (button != null && !com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) {
            this.b.requestFocus();
            return;
        }
        Button button2 = this.c;
        if (button2 == null || com.onetrust.otpublishers.headless.Internal.d.v(button2.getText().toString())) {
            return;
        }
        this.c.requestFocus();
    }

    public final void s0(CompoundButton compoundButton, boolean z) {
        String strTrim = this.t.optString("id").trim();
        this.s.updateVendorLegitInterest(strTrim, z);
        if (this.C) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
            bVar.b = strTrim;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.A;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void t0(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.x);
        this.g.setTextColor(Color.parseColor(str));
        this.o.setBackgroundColor(Color.parseColor(str2));
    }

    public final void u0() {
        final View view;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.F;
        if (eVar != null && !com.onetrust.otpublishers.headless.Internal.d.v(eVar.q)) {
            String str = this.F.q;
            OTLogger.a("TV Vendor", 3, "IAB Vendor Disclosure API called ");
            ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new v2(this));
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            LinearLayout linearLayout2 = this.o;
            if (linearLayout2 == null || linearLayout2.getVisibility() != 0) {
                Button button = this.b;
                if (button == null || com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) {
                    Button button2 = this.c;
                    view = (button2 == null || com.onetrust.otpublishers.headless.Internal.d.v(button2.getText().toString())) ? null : this.c;
                } else {
                    view = this.b;
                }
            } else {
                view = this.o;
            }
        } else {
            view = this.n;
        }
        if (view != null) {
            androidx.core.view.r0.v0(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a3
                @Override // java.lang.Runnable
                public final void run() {
                    b3.r0(view);
                }
            }, 1000L);
        }
    }
}
