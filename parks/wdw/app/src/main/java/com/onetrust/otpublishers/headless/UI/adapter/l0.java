package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends RecyclerView.h<a> {
    public final JSONObject a;
    public final OTPublishersHeadlessSDK b;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.e0 c;
    public final JSONObject d;
    public final OTConfiguration e;

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final TextView f;
        public final TextView g;
        public final TextView h;
        public final TextView i;
        public final RecyclerView j;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(mi0.d.disclosure_id_label);
            this.e = (TextView) view.findViewById(mi0.d.disclosure_type_label);
            this.c = (TextView) view.findViewById(mi0.d.disclosure_ls_label);
            this.d = (TextView) view.findViewById(mi0.d.disclosure_domain_label);
            this.a = (TextView) view.findViewById(mi0.d.disclosure_purpose_label);
            this.f = (TextView) view.findViewById(mi0.d.disclosure_id_val);
            this.g = (TextView) view.findViewById(mi0.d.disclosure_type_val);
            this.h = (TextView) view.findViewById(mi0.d.disclosure_ls_val);
            this.i = (TextView) view.findViewById(mi0.d.disclosure_domain_val);
            this.j = view.findViewById(mi0.d.disclosure_purpose_listview);
        }
    }

    public l0(JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var, JSONObject jSONObject2, OTConfiguration oTConfiguration) {
        this.a = jSONObject;
        this.b = oTPublishersHeadlessSDK;
        this.c = e0Var;
        this.d = jSONObject2;
        this.e = oTConfiguration;
    }

    public static void b0(a aVar, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var) {
        String str = e0Var.g.b;
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.b, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.f, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.e, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.g, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.d, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.i, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.c, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.h, str);
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.a, str);
    }

    public final void c0(a aVar, JSONObject jSONObject, JSONArray jSONArray) {
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray) || com.onetrust.otpublishers.headless.Internal.a.d(this.d)) {
            aVar.a.setVisibility(8);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = this.d;
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.getInt(i) <= 10) {
                jSONArray2.put(jSONObject2.getJSONObject(jSONArray.get(i).toString()));
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.c.g;
        j0 j0Var = new j0(jSONArray2, !com.onetrust.otpublishers.headless.Internal.d.v(cVar.c) ? cVar.c : jSONObject.optString("PcTextColor"), this.c, this.e, null, null);
        RecyclerView recyclerView = aVar.j;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        aVar.j.setAdapter(j0Var);
    }

    public final void d0(JSONObject jSONObject, a aVar) {
        String strOptString;
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var = this.c;
            if (e0Var != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = e0Var.g;
                strOptString = !com.onetrust.otpublishers.headless.Internal.d.v(cVar.c) ? cVar.c : jSONObject.optString("PcTextColor");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(this.c.g.a.b)) {
                    float f = Float.parseFloat(this.c.g.a.b);
                    aVar.b.setTextSize(f);
                    aVar.f.setTextSize(f);
                    aVar.e.setTextSize(f);
                    aVar.g.setTextSize(f);
                    aVar.d.setTextSize(f);
                    aVar.i.setTextSize(f);
                    aVar.c.setTextSize(f);
                    aVar.h.setTextSize(f);
                    aVar.a.setTextSize(f);
                }
                b0(aVar, this.c);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.c.g.a;
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.b, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.f, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.e, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.g, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.d, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.i, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.c, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.h, nVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(aVar.a, nVar, this.e);
            } else {
                strOptString = jSONObject.optString("PcTextColor");
            }
            aVar.b.setTextColor(Color.parseColor(strOptString));
            aVar.f.setTextColor(Color.parseColor(strOptString));
            aVar.e.setTextColor(Color.parseColor(strOptString));
            aVar.g.setTextColor(Color.parseColor(strOptString));
            aVar.d.setTextColor(Color.parseColor(strOptString));
            aVar.i.setTextColor(Color.parseColor(strOptString));
            aVar.c.setTextColor(Color.parseColor(strOptString));
            aVar.h.setTextColor(Color.parseColor(strOptString));
            aVar.a.setTextColor(Color.parseColor(strOptString));
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("Error while applying styles to Vendor disclosures, err : "), 6, "OneTrust");
        }
    }

    public final int getItemCount() {
        try {
            return this.a.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.a("OneTrust", 6, "Error on populating disclosures");
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        a aVar = (a) g0Var;
        try {
            JSONObject legacyPreferenceCenterData = this.b.getLegacyPreferenceCenterData();
            JSONArray jSONArray = this.a.getJSONArray("disclosures");
            if (legacyPreferenceCenterData != null) {
                d0(legacyPreferenceCenterData, aVar);
                aVar.b.setText(legacyPreferenceCenterData.optString("PCenterVendorListStorageIdentifier"));
                if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONArray.getJSONObject(i).optString("identifier"))) {
                    aVar.f.setText(jSONArray.getJSONObject(i).optString("identifier"));
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(jSONArray.getJSONObject(i).optString("name"))) {
                    aVar.f.setVisibility(8);
                    aVar.b.setVisibility(8);
                } else {
                    aVar.f.setText(jSONArray.getJSONObject(i).optString("name"));
                }
                aVar.e.setText(legacyPreferenceCenterData.optString("PCenterVendorListStorageType"));
                if (com.onetrust.otpublishers.headless.Internal.d.v(jSONArray.getJSONObject(i).optString("type"))) {
                    aVar.g.setVisibility(8);
                    aVar.e.setVisibility(8);
                } else {
                    aVar.g.setText(jSONArray.getJSONObject(i).optString("type"));
                }
                aVar.d.setText(legacyPreferenceCenterData.optString("PCenterVendorListStorageDomain"));
                if (jSONArray.getJSONObject(i).has("domain")) {
                    aVar.i.setText(jSONArray.getJSONObject(i).optString("domain"));
                } else {
                    aVar.d.setVisibility(8);
                    aVar.i.setVisibility(8);
                }
                aVar.c.setText(legacyPreferenceCenterData.optString("PCenterVendorListLifespan"));
                aVar.h.setText(com.onetrust.otpublishers.headless.UI.Helper.m.e(jSONArray.getJSONObject(i).optLong("maxAgeSeconds"), legacyPreferenceCenterData));
                aVar.a.setText(legacyPreferenceCenterData.optString("PCenterVendorListStoragePurposes"));
                c0(aVar, legacyPreferenceCenterData, jSONArray.getJSONObject(i).optJSONArray("purposes"));
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("Error on populating disclosures, err : "), 6, "OneTrust");
        }
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_vendor_disclosure_item, viewGroup, false));
    }
}
