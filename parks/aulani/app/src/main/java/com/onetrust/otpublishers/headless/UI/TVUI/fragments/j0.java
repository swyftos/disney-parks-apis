package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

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
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class j0 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public com.onetrust.otpublishers.headless.Internal.Event.a A;
    public ScrollView D;
    public String E;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.e F;
    public View H;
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
    public Context r;
    public OTPublishersHeadlessSDK s;
    public JSONObject t;
    public A0 u;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c v;
    public CheckBox w;
    public CheckBox x;
    public JSONObject y;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.l z;
    public boolean B = true;
    public boolean C = true;
    public int G = -1;
    public final ArrayList<View> I = new ArrayList<>();

    public final void a(View view) {
        TextView textView = (TextView) view.findViewById(R.id.vendor_name_tv);
        this.a = textView;
        this.I.add(textView);
        Button button = (Button) view.findViewById(R.id.vendors_privacy_notice_tv);
        this.b = button;
        this.I.add(button);
        Button button2 = (Button) view.findViewById(R.id.vendors_privacy_li_notice_tv);
        this.c = button2;
        this.I.add(button2);
        this.d = (TextView) view.findViewById(R.id.lifespan_label_tv);
        this.e = (TextView) view.findViewById(R.id.VD_lifespan_value);
        this.I.add((LinearLayout) view.findViewById(R.id.ot_lifespan_layout));
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.vd_linearLyt_tv);
        this.k = relativeLayout;
        this.I.add(relativeLayout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tv_vd_card_consent);
        this.n = linearLayout;
        this.I.add(linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.tv_vd_card_li);
        this.o = linearLayout2;
        this.I.add(linearLayout2);
        TextView textView2 = (TextView) view.findViewById(R.id.vd_consent_label_tv);
        this.f = textView2;
        this.I.add(textView2);
        TextView textView3 = (TextView) view.findViewById(R.id.vd_li_label_tv);
        this.g = textView3;
        this.I.add(textView3);
        TextView textView4 = (TextView) view.findViewById(R.id.lifespan_desc_tv);
        this.h = textView4;
        this.I.add(textView4);
        View viewFindViewById = view.findViewById(R.id.tv_vd_cb_div);
        this.p = viewFindViewById;
        this.I.add(viewFindViewById);
        View view2 = (RecyclerView) view.findViewById(R.id.vd_purpose_rv);
        this.q = view2;
        this.I.add(view2);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.tv_vd_consent_cb);
        this.w = checkBox;
        this.I.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.tv_vd_li_cb);
        this.x = checkBox2;
        this.I.add(checkBox2);
        ScrollView scrollView = (ScrollView) view.findViewById(R.id.bg_main);
        this.D = scrollView;
        this.I.add(scrollView);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.ot_vendors_privacy_notice_layout);
        this.i = linearLayout3;
        this.I.add(linearLayout3);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.ot_vendors_privacy_li_notice_tv_layout);
        this.j = linearLayout4;
        this.I.add(linearLayout4);
        ImageView imageView = (ImageView) view.findViewById(R.id.tv_vendors_privacy_notice_arrow);
        this.l = imageView;
        this.I.add(imageView);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.tv_vendors_privacy_li_notice_tv_arrow);
        this.m = imageView2;
        this.I.add(imageView2);
        View viewFindViewById2 = view.findViewById(R.id.tv_vd_cb_div_bottom);
        this.H = viewFindViewById2;
        this.I.add(viewFindViewById2);
        this.w.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j0$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
            }
        });
        this.x.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j0$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.b(compoundButton, z);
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
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.r)) {
            Iterator<View> it = this.I.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(R.id.tv_btn_vl_confirm);
            }
            Iterator<View> it2 = this.I.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(R.id.vl_focus_redirector);
            }
            this.e.setNextFocusRightId(R.id.tv_btn_vl_confirm);
            this.d.setNextFocusLeftId(R.id.vl_focus_redirector);
        }
    }

    public final void b(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.x);
        this.g.setTextColor(Color.parseColor(str));
        this.o.setBackgroundColor(Color.parseColor(str2));
    }

    public final void c() {
        final View view;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.F;
        if (eVar != null && !com.onetrust.otpublishers.headless.Internal.d.d(eVar.q)) {
            String str = this.F.q;
            OTLogger.a("TV Vendor", 3, "IAB Vendor Disclosure API called ");
            ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new i0(this));
        }
        LinearLayout linearLayout = this.n;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            LinearLayout linearLayout2 = this.o;
            if (linearLayout2 == null || linearLayout2.getVisibility() != 0) {
                Button button = this.b;
                if (button == null || com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) {
                    Button button2 = this.c;
                    view = (button2 == null || com.onetrust.otpublishers.headless.Internal.d.d(button2.getText().toString())) ? null : this.c;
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
            ViewCompat.setImportantForAccessibility(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j0$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    j0.b(view);
                }
            }, 1000L);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("j0");
        try {
            TraceMachine.enterMethod(this._nr_trace, "j0#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "j0#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.r = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "j0#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "j0#onCreateView", (ArrayList) null);
        }
        Context context = this.r;
        int i = R.layout.ot_vendor_details_tv_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.y = new JSONObject();
        this.F = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
        a(viewInflate);
        this.F.a(OTVendorListMode.IAB, this.t);
        this.v = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.z = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.l(a(this.F, this.y), this, this.r);
        this.q.setLayoutManager(new LinearLayoutManager(this.r));
        this.q.setAdapter(this.z);
        this.D.setSmoothScrollingEnabled(true);
        this.a.setText(this.F.c);
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.F.d)) {
            this.i.setVisibility(8);
        } else {
            this.b.setText(this.F.f);
            this.i.setVisibility(0);
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.F.e)) {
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
        this.E = com.onetrust.otpublishers.headless.UI.Helper.i.b(this.v.a());
        String strC = this.v.c();
        this.a.setTextColor(Color.parseColor(strC));
        this.b.setTextColor(Color.parseColor(strC));
        this.c.setTextColor(Color.parseColor(strC));
        this.h.setTextColor(Color.parseColor(strC));
        this.d.setTextColor(Color.parseColor(strC));
        this.e.setTextColor(Color.parseColor(strC));
        this.k.setBackgroundColor(Color.parseColor(this.v.a()));
        this.p.setBackgroundColor(Color.parseColor(strC));
        a(strC, this.E);
        b(strC, this.E);
        this.l.getDrawable().setTint(Color.parseColor(strC));
        this.m.getDrawable().setTint(Color.parseColor(strC));
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.b, this.v.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.c, this.v.j.N);
        this.H.setBackgroundColor(Color.parseColor(strC));
        this.G = 0;
        JSONObject jSONObject2 = this.t;
        if (jSONObject2 != null && !jSONObject2.has("IS_EMPTY_OBJECT")) {
            TraceMachine.exitMethod();
            return viewInflate;
        }
        viewInflate.findViewById(R.id.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_vd_card_consent) {
            if (z) {
                C0202c c0202c = this.v.j.N;
                a(c0202c.j, c0202c.i);
            } else {
                a(this.v.c(), this.E);
            }
        }
        if (view.getId() == R.id.tv_vd_card_li) {
            if (z) {
                C0202c c0202c2 = this.v.j.N;
                b(c0202c2.j, c0202c2.i);
            } else {
                b(this.v.c(), this.E);
            }
        }
        if (view.getId() == R.id.vendors_privacy_notice_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.b, this.v.j.N);
        }
        if (view.getId() == R.id.vendors_privacy_li_notice_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.c, this.v.j.N);
        }
        if (view.getId() == R.id.lifespan_desc_tv && z && this.G <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j0$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.r)) {
            return true;
        }
        if (view.getId() == R.id.tv_vd_card_consent && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.B = true;
            this.w.setChecked(!this.w.isChecked());
            return true;
        }
        if (view.getId() == R.id.tv_vd_card_li && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.C = true;
            this.x.setChecked(!this.x.isChecked());
            return true;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.F.d)) {
            this.i.setVisibility(8);
        } else if (view.getId() == R.id.vendors_privacy_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.F;
            String str = eVar.d;
            String str2 = eVar.f;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.v;
            K k = new K();
            Bundle bundle = new Bundle();
            bundle.putString("OTTVQrCode", "QRCode");
            k.setArguments(bundle);
            k.b = str;
            k.c = str2;
            k.f = cVar;
            k.d = cVar.j.N;
            k.show(getChildFragmentManager(), "QRCode");
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.F.e)) {
            this.j.setVisibility(8);
        } else if (view.getId() == R.id.vendors_privacy_li_notice_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar2 = this.F;
            String str3 = eVar2.e;
            String str4 = eVar2.g;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.v;
            K k2 = new K();
            Bundle bundle2 = new Bundle();
            bundle2.putString("OTTVQrCode", "QRCode");
            k2.setArguments(bundle2);
            k2.b = str3;
            k2.c = str4;
            k2.f = cVar2;
            k2.d = cVar2.j.N;
            k2.show(getChildFragmentManager(), "QRCode");
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            this.u.a(24);
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.u.a(24);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 22) {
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
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(this.r, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        ViewCompat.setAccessibilityHeading(this.a, true);
        this.f.setLabelFor(this.w.getId());
        this.g.setLabelFor(this.x.getId());
        this.b.setAccessibilityDelegate(new e0(this));
        this.c.setAccessibilityDelegate(new f0(this));
        this.n.setAccessibilityDelegate(new g0(this));
        this.o.setAccessibilityDelegate(new h0(this));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    public final JSONObject a(com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = this.t;
        if (jSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("dataRetention");
            if (com.onetrust.otpublishers.headless.Internal.d.e(this.v.f)) {
                a(this.t.optJSONArray("dataDeclaration"), eVar.y, jSONObject2, false, false, null, null);
                if (jSONObjectOptJSONObject3 != null) {
                    try {
                        jSONObject2.put(eVar.z, 1);
                        if (jSONObjectOptJSONObject3.has("stdRetention") && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObjectOptJSONObject3.getString("stdRetention"))) {
                            a(jSONObjectOptJSONObject3, jSONObject2, eVar);
                        }
                    } catch (JSONException e) {
                        C0159i.a(e, new StringBuilder("Error on updating data retention, error = "), 6, "TV Vendor");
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
            a(this.t.optJSONArray("purposes"), eVar.k, jSONObject2, false, false, jSONObjectOptJSONObject2, eVar.B);
            a(this.t.optJSONArray("specialPurposes"), eVar.n, jSONObject2, false, false, jSONObjectOptJSONObject, eVar.B);
            a(this.t.optJSONArray("legIntPurposes"), eVar.l, jSONObject2, false, false, null, null);
            a(jSONObject.optJSONArray("disclosures"), eVar.j, jSONObject2, false, true, null, null);
            a(jSONObject.optJSONArray("domains"), eVar.w, jSONObject2, true, true, null, null);
            a(this.t.optJSONArray("specialFeatures"), eVar.o, jSONObject2, false, false, null, null);
            a(this.t.optJSONArray("features"), eVar.m, jSONObject2, false, false, null, null);
            OTLogger.a("OneTrust", 2, "vendor purposes:" + jSONObject2);
        }
        return jSONObject2;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2, com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar) throws JSONException {
        String string = jSONObject.getString("stdRetention");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string) || Integer.parseInt(string) < 0) {
            return;
        }
        jSONObject2.put(eVar.A + " (" + string + " " + eVar.B + ")", 5);
    }

    public final void b(CompoundButton compoundButton, boolean z) {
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
                C0164n.a("exception thrown while constructing vendor purpose data, err: ", e, 6, "OneTrust");
            }
        }
    }

    public final void b() {
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.F;
        if (eVar != null && !com.onetrust.otpublishers.headless.Internal.d.d(eVar.q)) {
            String str = this.F.q;
            OTLogger.a("TV Vendor", 3, "IAB Vendor Disclosure API called ");
            ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new i0(this));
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
        if (button != null && !com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) {
            this.b.requestFocus();
            return;
        }
        Button button2 = this.c;
        if (button2 == null || com.onetrust.otpublishers.headless.Internal.d.d(button2.getText().toString())) {
            return;
        }
        this.c.requestFocus();
    }

    public static /* synthetic */ void b(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public static void a(JSONObject jSONObject, boolean z, JSONObject jSONObject2, boolean z2, JSONObject jSONObject3, String str) throws JSONException {
        String strOptString;
        int i;
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
            return;
        }
        if (z) {
            strOptString = !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2);
        } else {
            strOptString = jSONObject2.optString("name");
        }
        if (jSONObject3 != null && jSONObject2.has("id")) {
            String string = jSONObject2.getString("id");
            if (jSONObject3.has(string) && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                String strOptString2 = jSONObject3.optString(string);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2) && Integer.parseInt(strOptString2) >= 0) {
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

    public final void a(CompoundButton compoundButton, boolean z) {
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

    public final void a(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.w);
        this.f.setTextColor(Color.parseColor(str));
        this.n.setBackgroundColor(Color.parseColor(str2));
    }

    public final /* synthetic */ void a() {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = this.z;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
            this.G = 2;
        }
    }
}
