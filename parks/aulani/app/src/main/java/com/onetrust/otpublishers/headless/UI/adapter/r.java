package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class r extends RecyclerView.Adapter<a> {
    public final JSONArray a;
    public final z b;
    public final JSONObject c;
    public final OTConfiguration d;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.domain_label);
            this.b = (TextView) view.findViewById(R.id.domain_value);
            this.c = (TextView) view.findViewById(R.id.used_label);
            this.d = (TextView) view.findViewById(R.id.used_val);
        }
    }

    public r(JSONArray jSONArray, JSONObject jSONObject, z zVar, OTConfiguration oTConfiguration) {
        this.a = jSONArray;
        this.c = jSONObject;
        this.b = zVar;
        this.d = oTConfiguration;
    }

    public final void a(TextView textView, String str) {
        Typeface otTypeFaceMap;
        z zVar = this.b;
        if (zVar == null) {
            return;
        }
        C c = zVar.g;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(!com.onetrust.otpublishers.headless.Internal.d.d(c.c) ? c.c : this.c.optString("PcTextColor")));
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            textView.setTextSize(Float.parseFloat(c.a.b));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
        OTConfiguration oTConfiguration = this.d;
        String str2 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        }
    }

    public final int getItemCount() {
        try {
            return this.a.length();
        } catch (Exception unused) {
            OTLogger.a("OneTrust", 6, "Error on populating domains used");
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        try {
            JSONObject jSONObject = this.a.getJSONObject(aVar.getAdapterPosition());
            if (this.c == null || com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                return;
            }
            if (!jSONObject.has("domain") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("domain"))) {
                aVar.a.setVisibility(8);
                aVar.b.setVisibility(8);
            } else {
                a(aVar.a, this.c.optString("PCenterVendorListStorageDomain"));
                a(aVar.b, jSONObject.optString("domain"));
            }
            if (!jSONObject.has("use") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.optString("use"))) {
                aVar.c.setVisibility(8);
                aVar.d.setVisibility(8);
            } else {
                a(aVar.c, this.c.optString("PCVLSUse"));
                a(aVar.d, jSONObject.optString("use"));
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on populating disclosures, err : "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_vendor_domains_used_item, viewGroup, false));
    }
}
