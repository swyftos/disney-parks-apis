package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes5.dex */
public class s extends com.google.android.material.bottomsheet.b implements View.OnClickListener {
    public OTPublishersHeadlessSDK A;
    public JSONObject B;
    public SwitchCompat C;
    public SwitchCompat D;
    public RecyclerView E;
    public RecyclerView F;
    public RecyclerView G;
    public RecyclerView H;
    public RecyclerView I;
    public RecyclerView J;
    public RecyclerView K;
    public RelativeLayout L;
    public RelativeLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public String Q;
    public b R;
    public View S;
    public View T;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public String a;
    public String b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public com.onetrust.otpublishers.headless.UI.UIProperty.e0 h0;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public OTConfiguration m0;
    public TextView n;
    public com.onetrust.otpublishers.headless.UI.UIProperty.x n0;
    public TextView o;
    public com.onetrust.otpublishers.headless.UI.Helper.m o0;
    public TextView p;
    public com.onetrust.otpublishers.headless.Internal.Event.a p0;
    public TextView q;
    public TextView q0;
    public TextView r;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e r0;
    public TextView s;
    public TextView t;
    public TextView u;
    public RecyclerView v;
    public RelativeLayout w;
    public com.google.android.material.bottomsheet.a x;
    public ImageView y;
    public Context z;

    public interface a {
        void a(JSONObject jSONObject);
    }

    public interface b {
        void a();
    }

    public final void A0() {
        String str = this.h0.c;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            this.Y = this.h0.c;
        }
        String str2 = this.h0.b;
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            this.X = this.h0.b;
        }
        String str3 = this.h0.d;
        if (str3 == null || com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
            return;
        }
        this.Z = this.h0.d;
    }

    public final void a() {
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.h0.e.a.b)) {
            this.c.setTextSize(Float.parseFloat(this.h0.e.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.h0.h.a.b)) {
            this.o.setTextSize(Float.parseFloat(this.h0.h.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.h0.i.a.b)) {
            this.p.setTextSize(Float.parseFloat(this.h0.i.a.b));
        }
        String str = this.h0.j.a.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            this.d.setTextSize(Float.parseFloat(str));
            this.e.setTextSize(Float.parseFloat(str));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.h0.f.a.b)) {
            float f = Float.parseFloat(this.h0.f.a.b);
            this.f.setTextSize(f);
            this.g.setTextSize(f);
            this.h.setTextSize(f);
            this.j.setTextSize(f);
            this.l.setTextSize(f);
            this.m.setTextSize(f);
            this.k.setTextSize(f);
            this.q.setTextSize(f);
            this.t.setTextSize(f);
            this.u.setTextSize(f);
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.h0.g.a.b)) {
            return;
        }
        float f2 = Float.parseFloat(this.h0.g.a.b);
        this.r.setTextSize(f2);
        this.s.setTextSize(f2);
        this.i.setTextSize(f2);
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.x = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.x;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.x.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar2 = this.x;
        if (aVar2 != null && (jSONObject = this.B) != null) {
            aVar2.setTitle(jSONObject.optString("name"));
        }
        this.x.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.r0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void j0(View view) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = this.Q;
        bVar.c = this.C.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.p0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.e = OTVendorListMode.IAB;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.p0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final /* synthetic */ void k0(CompoundButton compoundButton, boolean z) {
        this.A.updateVendorConsent(OTVendorListMode.IAB, this.Q, z);
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
            Context context = this.z;
            SwitchCompat switchCompat = this.C;
            String str = this.Z;
            String str2 = this.X;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(context, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.o0;
        Context context2 = this.z;
        SwitchCompat switchCompat2 = this.C;
        String str3 = this.Z;
        String str4 = this.Y;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.m(context2, switchCompat2, str3, str4);
    }

    public final void l0(String str, String str2, String str3, String str4, String str5, String str6) {
        this.c.setTextColor(Color.parseColor(this.W));
        this.n.setTextColor(Color.parseColor(this.W));
        this.o.setTextColor(Color.parseColor(str2));
        this.p.setTextColor(Color.parseColor(str3));
        this.M.setBackgroundColor(Color.parseColor(str));
        this.L.setBackgroundColor(Color.parseColor(str));
        this.O.setBackgroundColor(Color.parseColor(str));
        this.N.setBackgroundColor(Color.parseColor(str));
        this.y.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        this.d.setTextColor(Color.parseColor(str6));
        this.e.setTextColor(Color.parseColor(str6));
        this.f.setTextColor(Color.parseColor(str4));
        this.g.setTextColor(Color.parseColor(str4));
        this.h.setTextColor(Color.parseColor(str4));
        this.l.setTextColor(Color.parseColor(str4));
        this.m.setTextColor(Color.parseColor(str4));
        this.k.setTextColor(Color.parseColor(str4));
        this.j.setTextColor(Color.parseColor(str4));
        this.q.setTextColor(Color.parseColor(str4));
        this.s.setTextColor(Color.parseColor(this.V));
        this.i.setTextColor(Color.parseColor(this.V));
        this.r.setTextColor(Color.parseColor(this.V));
        this.t.setTextColor(Color.parseColor(str4));
        this.u.setTextColor(Color.parseColor(str4));
    }

    public final void m0(String str, final JSONObject jSONObject, final JSONObject jSONObject2) {
        a aVar = new a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.q
            @Override // com.onetrust.otpublishers.headless.UI.fragment.s.a
            public final void a(JSONObject jSONObject3) {
                this.a.q0(jSONObject2, jSONObject, jSONObject3);
            }
        };
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.z, "OTT_DEFAULT_USER");
        OTLogger.a("NetworkRequestHandler", 3, "IAB Vendor Disclosure API called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new com.onetrust.otpublishers.headless.Internal.Network.l(new JSONObject[1], aVar));
    }

    public final void o0(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.h0.e;
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            this.W = jSONObject.optString("PcTextColor");
        } else {
            this.W = cVar.c;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.h0.g;
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.c)) {
            this.V = jSONObject.optString("PcTextColor");
        } else {
            this.V = cVar2.c;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == mi0.d.vendor_detail_back) {
            dismiss();
            b bVar = this.R;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        if (id == mi0.d.VD_vendors_privacy_notice) {
            com.onetrust.otpublishers.headless.Internal.d.g(this.z, this.a);
        } else if (id == mi0.d.VD_vendors_li_privacy_notice) {
            com.onetrust.otpublishers.headless.Internal.d.g(this.z, this.b);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.x;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.A == null && getActivity() != null) {
            this.A = new OTPublishersHeadlessSDK(getActivity());
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.l
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.z = getContext();
        this.r0 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (!this.r0.k(com.onetrust.otpublishers.headless.UI.Helper.m.a(this.z, this.m0), this.z, this.A)) {
            dismiss();
            return null;
        }
        Context context = this.z;
        int i = mi0.e.ot_vendors_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.c = (TextView) viewInflate.findViewById(mi0.d.VD_vendor_name);
        this.d = (TextView) viewInflate.findViewById(mi0.d.VD_vendors_privacy_notice);
        this.e = (TextView) viewInflate.findViewById(mi0.d.VD_vendors_li_privacy_notice);
        this.L = (RelativeLayout) viewInflate.findViewById(mi0.d.vendor_detail_header);
        this.M = (RelativeLayout) viewInflate.findViewById(mi0.d.vendor_detail_RL);
        this.n = (TextView) viewInflate.findViewById(mi0.d.VD_page_title);
        this.y = (ImageView) viewInflate.findViewById(mi0.d.vendor_detail_back);
        this.C = viewInflate.findViewById(mi0.d.VD_consent_switch);
        this.D = viewInflate.findViewById(mi0.d.VD_LI_switch);
        this.N = (LinearLayout) viewInflate.findViewById(mi0.d.vd_linearLyt);
        this.o = (TextView) viewInflate.findViewById(mi0.d.VD_consent_title);
        this.p = (TextView) viewInflate.findViewById(mi0.d.VD_LISwitch_title);
        this.S = viewInflate.findViewById(mi0.d.name_view);
        this.T = viewInflate.findViewById(mi0.d.consent_title_view);
        this.E = viewInflate.findViewById(mi0.d.vd_purpose_rv);
        this.F = viewInflate.findViewById(mi0.d.vd_declaration_rv);
        this.G = viewInflate.findViewById(mi0.d.vd_liPurpose_rv);
        this.H = viewInflate.findViewById(mi0.d.vd_feature_rv);
        this.I = viewInflate.findViewById(mi0.d.vd_spFeature_rv);
        this.J = viewInflate.findViewById(mi0.d.vd_SpPurpose_rv);
        this.f = (TextView) viewInflate.findViewById(mi0.d.VD_purpose_title);
        this.g = (TextView) viewInflate.findViewById(mi0.d.VD_declaration_title);
        this.h = (TextView) viewInflate.findViewById(mi0.d.VD_retention_title);
        this.i = (TextView) viewInflate.findViewById(mi0.d.VD_standard_retention_title);
        this.j = (TextView) viewInflate.findViewById(mi0.d.VD_LIPurpose_title);
        this.k = (TextView) viewInflate.findViewById(mi0.d.VD_Feature_title);
        this.m = (TextView) viewInflate.findViewById(mi0.d.VD_SpFeature_title);
        this.l = (TextView) viewInflate.findViewById(mi0.d.VD_SpPurpose_title);
        this.q = (TextView) viewInflate.findViewById(mi0.d.VD_lifespan_label);
        this.r = (TextView) viewInflate.findViewById(mi0.d.VD_lifespan_value);
        this.s = (TextView) viewInflate.findViewById(mi0.d.VD_lifespan_desc);
        this.w = (RelativeLayout) viewInflate.findViewById(mi0.d.disclosure_RL);
        this.t = (TextView) viewInflate.findViewById(mi0.d.VD_disclosure_title);
        this.K = viewInflate.findViewById(mi0.d.VD_disclosure_rv);
        this.O = (LinearLayout) viewInflate.findViewById(mi0.d.scrollable_content);
        this.q0 = (TextView) viewInflate.findViewById(mi0.d.view_powered_by_logo);
        this.u = (TextView) viewInflate.findViewById(mi0.d.VD_domain_used_title);
        this.v = viewInflate.findViewById(mi0.d.VD_domains_rv);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorDetail", this.z, viewInflate);
        this.o0 = new com.onetrust.otpublishers.headless.UI.Helper.m();
        x0();
        try {
            JSONObject legacyPreferenceCenterData = this.A.getLegacyPreferenceCenterData();
            v0(legacyPreferenceCenterData);
            String strOptString = legacyPreferenceCenterData.optString("BConsentText");
            this.o.setText(strOptString);
            this.C.setContentDescription(strOptString);
            String strOptString2 = legacyPreferenceCenterData.optString("BLegitInterestText");
            this.p.setText(strOptString2);
            this.D.setContentDescription(strOptString2);
            if (legacyPreferenceCenterData.has("PCenterViewPrivacyPolicyText")) {
                this.d.setText(legacyPreferenceCenterData.getString("PCenterViewPrivacyPolicyText"));
                if (legacyPreferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    androidx.core.view.r0.n0(this.d, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel")));
                }
            }
            if (legacyPreferenceCenterData.has("PCIABVendorLegIntClaimText")) {
                this.e.setText(legacyPreferenceCenterData.getString("PCIABVendorLegIntClaimText"));
                if (legacyPreferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    androidx.core.view.r0.n0(this.e, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel")));
                }
            }
            if (legacyPreferenceCenterData.has("PCenterBackText")) {
                this.y.setContentDescription(legacyPreferenceCenterData.optString("PCenterBackText"));
            }
            if (getArguments() != null) {
                String string = getArguments().getString("vendorId");
                this.Q = string;
                JSONObject vendorDetails = this.A.getVendorDetails(OTVendorListMode.IAB, string);
                this.B = vendorDetails;
                if (vendorDetails != null) {
                    String string2 = vendorDetails.getString("name");
                    JSONObject jSONObjectOptJSONObject = this.B.optJSONObject("dataRetention");
                    this.c.setText(string2);
                    androidx.core.view.r0.o0(this.c, true);
                    if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(this.z)) {
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.z, string2, this.N, mi0.d.VD_consent_switch);
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.z, string2, this.N, mi0.d.VD_LI_switch);
                    }
                    String str = this.r0.M;
                    JSONObject jSONObject = this.B;
                    String strC = com.onetrust.otpublishers.headless.Internal.d.x(str) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.c(legacyPreferenceCenterData, jSONObject, false) : jSONObject.optString("policyUrl");
                    this.a = strC;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strC)) {
                        this.d.setVisibility(8);
                    }
                    String strC2 = com.onetrust.otpublishers.headless.Internal.d.x(this.r0.M) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.c(legacyPreferenceCenterData, this.B, true) : "";
                    this.b = strC2;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strC2)) {
                        this.e.setVisibility(0);
                    }
                    this.q.setText(legacyPreferenceCenterData.optString("PCenterVendorListLifespan") + ":");
                    this.s.setText(legacyPreferenceCenterData.optString("PCenterVendorListNonCookieUsage"));
                    this.r.setText(com.onetrust.otpublishers.headless.UI.Helper.m.e(this.B.optLong("cookieMaxAgeSeconds"), legacyPreferenceCenterData));
                    y0(legacyPreferenceCenterData);
                    p0(legacyPreferenceCenterData, jSONObjectOptJSONObject);
                    w0(jSONObjectOptJSONObject, legacyPreferenceCenterData);
                }
            }
            this.r0.d(this.q0, this.m0);
            return viewInflate;
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while populating Vendor Detail fields"), 6, "VendorDetail");
            return viewInflate;
        }
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        JSONObject jSONObject = this.B;
        if (jSONObject == null) {
            return;
        }
        try {
            int i = jSONObject.getInt(OTVendorUtils.CONSENT_TYPE);
            int i2 = this.B.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (i == 0) {
                this.C.setChecked(false);
                com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
                Context context = this.z;
                SwitchCompat switchCompat = this.C;
                String str = this.Z;
                String str2 = this.Y;
                mVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.m(context, switchCompat, str, str2);
            } else if (i != 1) {
                this.C.setVisibility(8);
                this.o.setVisibility(8);
                this.S.setVisibility(8);
            } else {
                this.C.setChecked(true);
                com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.o0;
                Context context2 = this.z;
                SwitchCompat switchCompat2 = this.C;
                String str3 = this.Z;
                String str4 = this.X;
                mVar2.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.m(context2, switchCompat2, str3, str4);
            }
            if (i2 == 0) {
                this.D.setChecked(false);
                com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.o0;
                Context context3 = this.z;
                SwitchCompat switchCompat3 = this.D;
                String str5 = this.Z;
                String str6 = this.Y;
                mVar3.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.m(context3, switchCompat3, str5, str6);
                return;
            }
            if (i2 != 1) {
                this.D.setVisibility(8);
                this.p.setVisibility(8);
                this.T.setVisibility(8);
                return;
            }
            this.D.setChecked(true);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.o0;
            Context context4 = this.z;
            SwitchCompat switchCompat4 = this.D;
            String str7 = this.Z;
            String str8 = this.X;
            mVar4.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(context4, switchCompat4, str7, str8);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while setting toggle values"), 6, "VendorDetail");
        }
    }

    public final void p0(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = null;
        if (this.B.getJSONArray("purposes").length() > 0) {
            this.f.setVisibility(0);
            TextView textView = this.f;
            textView.setText(jSONObject.optString("BConsentPurposesText", getString(mi0.f.ot_vd_purposes_consent_title)));
            androidx.core.view.r0.o0(textView, true);
            this.E.setVisibility(0);
            this.E.setLayoutManager(new LinearLayoutManager(this.z));
            this.E.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j0(this.B.getJSONArray("purposes"), this.V, this.h0, this.m0, (jSONObject2 == null || !jSONObject2.has("purposes")) ? null : jSONObject2.getJSONObject("purposes"), jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.E.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("legIntPurposes").length() > 0) {
            this.j.setVisibility(0);
            TextView textView2 = this.j;
            textView2.setText(jSONObject.optString("BLegitimateInterestPurposesText", getString(mi0.f.ot_vd_LIPurposes_consent_title)));
            androidx.core.view.r0.o0(textView2, true);
            this.G.setVisibility(0);
            this.G.setLayoutManager(new LinearLayoutManager(this.z));
            this.G.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j0(this.B.getJSONArray("legIntPurposes"), this.V, this.h0, this.m0, null, null));
            this.G.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("features").length() > 0) {
            this.k.setVisibility(0);
            TextView textView3 = this.k;
            textView3.setText(jSONObject.optString("BFeaturesText", getString(mi0.f.ot_vd_feature_consent_title)));
            androidx.core.view.r0.o0(textView3, true);
            this.H.setVisibility(0);
            this.H.setLayoutManager(new LinearLayoutManager(this.z));
            this.H.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j0(this.B.getJSONArray("features"), this.V, this.h0, this.m0, null, null));
            this.H.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("specialFeatures").length() > 0) {
            this.m.setVisibility(0);
            TextView textView4 = this.m;
            textView4.setText(jSONObject.optString("BSpecialFeaturesText", getString(mi0.f.ot_vd_SpFeature_consent_title)));
            androidx.core.view.r0.o0(textView4, true);
            this.I.setVisibility(0);
            this.I.setLayoutManager(new LinearLayoutManager(this.z));
            this.I.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j0(this.B.getJSONArray("specialFeatures"), this.V, this.h0, this.m0, null, null));
            this.I.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("specialPurposes").length() > 0) {
            this.l.setVisibility(0);
            TextView textView5 = this.l;
            textView5.setText(jSONObject.optString("BSpecialPurposesText", getString(mi0.f.ot_vd_SpPurposes_consent_title)));
            androidx.core.view.r0.o0(textView5, true);
            this.J.setVisibility(0);
            this.J.setLayoutManager(new LinearLayoutManager(this.z));
            if (jSONObject2 != null && jSONObject2.has("purposes")) {
                jSONObject3 = jSONObject2.getJSONObject("specialPurposes");
            }
            this.J.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j0(this.B.getJSONArray("specialPurposes"), this.V, this.h0, this.m0, jSONObject3, jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.J.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("dataDeclaration").length() > 0) {
            this.g.setText(jSONObject.optString("PCVListDataDeclarationText", getString(mi0.f.ot_vd_data_declaration_title)));
            this.g.setVisibility(0);
            androidx.core.view.r0.o0(this.g, true);
            this.F.setVisibility(0);
            this.F.setLayoutManager(new LinearLayoutManager(this.z));
            this.F.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j0(this.B.getJSONArray("dataDeclaration"), this.V, this.h0, this.m0, null, null));
            this.F.setNestedScrollingEnabled(false);
        }
    }

    public final void q0(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        com.onetrust.otpublishers.headless.UI.adapter.l0 l0Var = new com.onetrust.otpublishers.headless.UI.adapter.l0(jSONObject3, this.A, this.h0, jSONObject, this.m0);
        try {
            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject3)) {
                this.w.setVisibility(8);
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject3) && jSONObject3.has("disclosures") && jSONObject3.getJSONArray("disclosures").length() > 0) {
                this.w.setVisibility(0);
                this.t.setVisibility(0);
                this.K.setLayoutManager(new LinearLayoutManager(this.z));
                this.K.setAdapter(l0Var);
            }
            JSONArray jSONArray = new JSONArray();
            if (jSONObject3.has("domains")) {
                jSONArray = jSONObject3.getJSONArray("domains");
            }
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
                return;
            }
            this.w.setVisibility(0);
            this.u.setVisibility(0);
            this.u.setText(jSONObject2.optString("PCVLSDomainsUsed"));
            com.onetrust.otpublishers.headless.UI.adapter.m0 m0Var = new com.onetrust.otpublishers.headless.UI.adapter.m0(jSONArray, jSONObject2, this.h0, this.m0);
            this.v.setLayoutManager(new LinearLayoutManager(this.z));
            this.v.setAdapter(m0Var);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.g0.a("showVendorDisclosureDetails: ", e, 6, "VendorDetail");
        }
    }

    public final boolean r0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        dismiss();
        b bVar = this.R;
        if (bVar == null) {
            return false;
        }
        bVar.a();
        return false;
    }

    public final void s0() {
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.c, this.h0.e.b);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.o, this.h0.h.b);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.p, this.h0.i.b);
        String str = this.h0.f.b;
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.f, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.g, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.h, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.k, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.m, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.l, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.j, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.q, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.t, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.u, str);
        String str2 = this.h0.g.b;
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.r, str2);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(this.s, str2);
    }

    public final void t0(View view) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
        bVar.b = this.Q;
        bVar.c = this.D.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.p0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final /* synthetic */ void u0(CompoundButton compoundButton, boolean z) {
        this.A.updateVendorLegitInterest(OTVendorListMode.IAB, this.Q, z);
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
            Context context = this.z;
            SwitchCompat switchCompat = this.D;
            String str = this.Z;
            String str2 = this.X;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(context, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.o0;
        Context context2 = this.z;
        SwitchCompat switchCompat2 = this.D;
        String str3 = this.Z;
        String str4 = this.Y;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.m(context2, switchCompat2, str3, str4);
    }

    public final void v0(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.z, this.m0);
            com.onetrust.otpublishers.headless.UI.UIProperty.d0 d0Var = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(iA, this.z);
            this.h0 = d0Var.i();
            this.n0 = d0Var.a.d();
            o0(jSONObject);
            String str = this.h0.f.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            String str3 = this.h0.h.c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    str3 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str3 = strOptString2;
                }
            }
            String str4 = this.h0.i.c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                    str4 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str4 = strOptString3;
                }
            }
            String str5 = this.h0.a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                    str5 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str5 = strOptString4;
                }
            }
            String str6 = this.h0.k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str6)) {
                str2 = str6;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                str2 = strOptString5;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            A0();
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.h0.j.a;
            String strOptString6 = jSONObject.optString("PcLinksTextColor");
            mVar.getClass();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                strOptString6 = cVar.c;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.n0;
            if (xVar == null) {
                TextView textView = this.d;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
                TextView textView2 = this.e;
                textView2.setPaintFlags(textView2.getPaintFlags() | 8);
            } else if (xVar.a) {
                TextView textView3 = this.d;
                textView3.setPaintFlags(textView3.getPaintFlags() | 8);
                TextView textView4 = this.e;
                textView4.setPaintFlags(textView4.getPaintFlags() | 8);
            }
            a();
            s0();
            z0();
            l0(str5, str3, str4, str, str2, strOptString6);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while applying styles to Vendor details, err : "), 6, "OneTrust");
        }
    }

    public final void w0(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (com.onetrust.otpublishers.headless.Internal.d.x(this.r0.M)) {
            this.h.setText(jSONObject2.optString("PCVListDataRetentionText", getString(mi0.f.ot_vd_data_retention_title)));
            this.h.setVisibility(0);
            androidx.core.view.r0.o0(this.h, true);
            if (jSONObject == null || !jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.getString("stdRetention"))) {
                return;
            }
            String string = jSONObject.getString("stdRetention");
            if (com.onetrust.otpublishers.headless.Internal.d.v(string) || Integer.parseInt(string) < 0) {
                return;
            }
            this.i.setVisibility(0);
            this.i.setText(jSONObject2.optString("PCVListStdRetentionText", getString(mi0.f.ot_vd_standard_data_retention)) + " (" + string + " " + jSONObject2.optString("PCenterVendorListLifespanDays") + ")");
        }
    }

    public final void x0() {
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.m
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.k0(compoundButton, z);
            }
        });
        this.D.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.n
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.u0(compoundButton, z);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.j0(view);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t0(view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0091  */
    /* JADX WARN: Code duplicated, block: B:16:0x0098  */
    /* JADX WARN: Code duplicated, block: B:19:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:31:0x0101  */
    /* JADX WARN: Code duplicated, block: B:32:0x0108  */
    /* JADX WARN: Code duplicated, block: B:35:0x011b  */
    public final void y0(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        if (!this.B.has("deviceStorageDisclosureUrl")) {
            this.w.setVisibility(8);
            return;
        }
        this.t.setVisibility(8);
        this.t.setText(jSONObject.optString("PCenterVendorListDisclosure") + ":");
        String string = this.B.getString("deviceStorageDisclosureUrl");
        Context context = this.z;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    z = false;
                }
            }
            hVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
                z = false;
                hVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
        JSONObject jSONObject2 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
            jSONObject2 = new JSONObject(string4);
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2.has("purposes")) {
            jSONObject3 = jSONObject2.getJSONObject("purposes");
        }
        m0(string, jSONObject, jSONObject3);
    }

    public final void z0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.h0.e.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.o0;
        TextView textView = this.c;
        OTConfiguration oTConfiguration = this.m0;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView, nVar, oTConfiguration);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = this.h0.j.a.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.o0;
        TextView textView2 = this.d;
        OTConfiguration oTConfiguration2 = this.m0;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView2, nVar2, oTConfiguration2);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.o0;
        TextView textView3 = this.e;
        OTConfiguration oTConfiguration3 = this.m0;
        mVar3.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView3, nVar2, oTConfiguration3);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar3 = this.h0.f.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.o0;
        TextView textView4 = this.f;
        OTConfiguration oTConfiguration4 = this.m0;
        mVar4.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView4, nVar3, oTConfiguration4);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar5 = this.o0;
        TextView textView5 = this.g;
        OTConfiguration oTConfiguration5 = this.m0;
        mVar5.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView5, nVar3, oTConfiguration5);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar6 = this.o0;
        TextView textView6 = this.h;
        OTConfiguration oTConfiguration6 = this.m0;
        mVar6.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView6, nVar3, oTConfiguration6);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar7 = this.o0;
        TextView textView7 = this.j;
        OTConfiguration oTConfiguration7 = this.m0;
        mVar7.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView7, nVar3, oTConfiguration7);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar8 = this.o0;
        TextView textView8 = this.l;
        OTConfiguration oTConfiguration8 = this.m0;
        mVar8.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView8, nVar3, oTConfiguration8);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar9 = this.o0;
        TextView textView9 = this.m;
        OTConfiguration oTConfiguration9 = this.m0;
        mVar9.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView9, nVar3, oTConfiguration9);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar10 = this.o0;
        TextView textView10 = this.k;
        OTConfiguration oTConfiguration10 = this.m0;
        mVar10.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView10, nVar3, oTConfiguration10);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar11 = this.o0;
        TextView textView11 = this.q;
        OTConfiguration oTConfiguration11 = this.m0;
        mVar11.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView11, nVar3, oTConfiguration11);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar12 = this.o0;
        TextView textView12 = this.t;
        OTConfiguration oTConfiguration12 = this.m0;
        mVar12.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView12, nVar3, oTConfiguration12);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar13 = this.o0;
        TextView textView13 = this.u;
        OTConfiguration oTConfiguration13 = this.m0;
        mVar13.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView13, nVar3, oTConfiguration13);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar4 = this.h0.g.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar14 = this.o0;
        TextView textView14 = this.r;
        OTConfiguration oTConfiguration14 = this.m0;
        mVar14.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView14, nVar4, oTConfiguration14);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar15 = this.o0;
        TextView textView15 = this.s;
        OTConfiguration oTConfiguration15 = this.m0;
        mVar15.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView15, nVar4, oTConfiguration15);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar16 = this.o0;
        TextView textView16 = this.i;
        OTConfiguration oTConfiguration16 = this.m0;
        mVar16.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView16, nVar4, oTConfiguration16);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar5 = this.h0.h.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar17 = this.o0;
        TextView textView17 = this.o;
        OTConfiguration oTConfiguration17 = this.m0;
        mVar17.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView17, nVar5, oTConfiguration17);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar6 = this.h0.i.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar18 = this.o0;
        TextView textView18 = this.p;
        OTConfiguration oTConfiguration18 = this.m0;
        mVar18.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView18, nVar6, oTConfiguration18);
    }
}
