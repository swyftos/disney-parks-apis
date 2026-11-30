package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class q extends RecyclerView.Adapter<a> {
    public final JSONObject a;
    public final OTPublishersHeadlessSDK b;
    public final z c;
    public final JSONObject d;
    public final OTConfiguration e;

    public static class a extends RecyclerView.ViewHolder {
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
            this.b = (TextView) view.findViewById(R.id.disclosure_id_label);
            this.e = (TextView) view.findViewById(R.id.disclosure_type_label);
            this.c = (TextView) view.findViewById(R.id.disclosure_ls_label);
            this.d = (TextView) view.findViewById(R.id.disclosure_domain_label);
            this.a = (TextView) view.findViewById(R.id.disclosure_purpose_label);
            this.f = (TextView) view.findViewById(R.id.disclosure_id_val);
            this.g = (TextView) view.findViewById(R.id.disclosure_type_val);
            this.h = (TextView) view.findViewById(R.id.disclosure_ls_val);
            this.i = (TextView) view.findViewById(R.id.disclosure_domain_val);
            this.j = view.findViewById(R.id.disclosure_purpose_listview);
        }
    }

    public q(JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, z zVar, JSONObject jSONObject2, OTConfiguration oTConfiguration) {
        this.a = jSONObject;
        this.b = oTPublishersHeadlessSDK;
        this.c = zVar;
        this.d = jSONObject2;
        this.e = oTConfiguration;
    }

    public static void a(a aVar, z zVar) {
        String str = zVar.g.b;
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.b, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.f, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.e, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.g, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.d, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.i, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.c, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.h, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.a, str);
    }

    public final int getItemCount() {
        try {
            return this.a.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.a("OneTrust", 6, "Error on populating disclosures");
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        try {
            JSONObject legacyPreferenceCenterData = this.b.getLegacyPreferenceCenterData();
            JSONArray jSONArray = this.a.getJSONArray("disclosures");
            if (legacyPreferenceCenterData != null) {
                a(legacyPreferenceCenterData, aVar);
                aVar.b.setText(legacyPreferenceCenterData.optString("PCenterVendorListStorageIdentifier"));
                if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONArray.getJSONObject(i).optString("identifier"))) {
                    aVar.f.setText(jSONArray.getJSONObject(i).optString("identifier"));
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(jSONArray.getJSONObject(i).optString("name"))) {
                    aVar.f.setVisibility(8);
                    aVar.b.setVisibility(8);
                } else {
                    aVar.f.setText(jSONArray.getJSONObject(i).optString("name"));
                }
                aVar.e.setText(legacyPreferenceCenterData.optString("PCenterVendorListStorageType"));
                if (com.onetrust.otpublishers.headless.Internal.d.d(jSONArray.getJSONObject(i).optString("type"))) {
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
                aVar.h.setText(com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONArray.getJSONObject(i).optLong("maxAgeSeconds"), legacyPreferenceCenterData));
                aVar.a.setText(legacyPreferenceCenterData.optString("PCenterVendorListStoragePurposes"));
                a(aVar, legacyPreferenceCenterData, jSONArray.getJSONObject(i).optJSONArray("purposes"));
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Error on populating disclosures, err : "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_vendor_disclosure_item, viewGroup, false));
    }

    public final void a(a aVar, JSONObject jSONObject, JSONArray jSONArray) {
        String strOptString;
        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) && !com.onetrust.otpublishers.headless.Internal.a.a(this.d)) {
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObject2 = this.d;
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getInt(i) <= 10) {
                    jSONArray2.put(jSONObject2.getJSONObject(jSONArray.get(i).toString()));
                }
            }
            C c = this.c.g;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                strOptString = c.c;
            } else {
                strOptString = jSONObject.optString("PcTextColor");
            }
            o oVar = new o(jSONArray2, strOptString, this.c, this.e, null, null);
            aVar.j.setLayoutManager(new LinearLayoutManager(aVar.j.getContext()));
            aVar.j.setAdapter(oVar);
            return;
        }
        aVar.a.setVisibility(8);
    }

    public final void a(JSONObject jSONObject, a aVar) {
        String strOptString;
        try {
            z zVar = this.c;
            if (zVar != null) {
                C c = zVar.g;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                    strOptString = c.c;
                } else {
                    strOptString = jSONObject.optString("PcTextColor");
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(this.c.g.a.b)) {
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
                a(aVar, this.c);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.c.g.a;
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.b, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.f, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.e, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.g, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.d, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.i, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.c, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.h, iVar, this.e);
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.a, iVar, this.e);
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
            C0160j.a(e, new StringBuilder("Error while applying styles to Vendor disclosures, err : "), 6, "OneTrust");
        }
    }
}
