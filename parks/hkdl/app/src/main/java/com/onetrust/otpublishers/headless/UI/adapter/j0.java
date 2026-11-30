package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class j0 extends RecyclerView.h<a> {
    public final OTConfiguration a;
    public final String b;
    public final JSONArray c;
    public final JSONObject d;
    public final String e;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.e0 f;
    public final String g = OTVendorListMode.IAB;

    public static class a extends RecyclerView.f0 {
        public final TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(nh0.d.r7);
        }
    }

    public j0(JSONArray jSONArray, String str, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var, OTConfiguration oTConfiguration, JSONObject jSONObject, String str2) {
        this.c = jSONArray;
        this.d = jSONObject;
        this.e = str;
        this.f = e0Var;
        this.a = oTConfiguration;
        this.b = str2;
    }

    public final String I(a aVar, String str) throws JSONException {
        String string = this.c.getJSONObject(aVar.getAdapterPosition()).getString(str);
        if (this.d != null) {
            String strOptString = this.d.optString(this.c.getJSONObject(aVar.getAdapterPosition()).getString(DistributedTracing.NR_ID_ATTRIBUTE));
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString) && Integer.parseInt(strOptString) >= 0) {
                return string + " (" + strOptString + " " + this.b + ")";
            }
        }
        return string;
    }

    public final void J(a aVar) {
        Typeface otTypeFaceMap;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.f.g.a.b)) {
            aVar.a.setTextSize(Float.parseFloat(this.f.g.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.f.g.b)) {
            com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.a, this.f.g.b);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.f.g.a;
        TextView textView = aVar.a;
        OTConfiguration oTConfiguration = this.a;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public final int getItemCount() {
        return this.c.length();
    }

    public final void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        a aVar = (a) f0Var;
        aVar.setIsRecyclable(false);
        try {
            aVar.a.setText(I(aVar, OTVendorListMode.GENERAL.equalsIgnoreCase(this.g) ? "Name" : "name"));
            aVar.a.setTextColor(Color.parseColor(this.e));
            TextView textView = aVar.a;
            String str = this.e;
            for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
            if (this.f != null) {
                J(aVar);
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.U, viewGroup, false));
    }
}
