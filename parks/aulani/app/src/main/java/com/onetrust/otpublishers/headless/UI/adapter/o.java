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
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class o extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final String b;
    public final JSONArray c;
    public final JSONObject d;
    public final String e;
    public final z f;
    public final String g = OTVendorListMode.IAB;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.vd_purpose_item);
        }
    }

    public o(JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, JSONObject jSONObject, String str2) {
        this.c = jSONArray;
        this.d = jSONObject;
        this.e = str;
        this.f = zVar;
        this.a = oTConfiguration;
        this.b = str2;
    }

    public final String a(a aVar, String str) throws JSONException {
        String string = this.c.getJSONObject(aVar.getAdapterPosition()).getString(str);
        if (this.d != null) {
            String strOptString = this.d.optString(this.c.getJSONObject(aVar.getAdapterPosition()).getString("id"));
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString) && Integer.parseInt(strOptString) >= 0) {
                return string + " (" + strOptString + " " + this.b + ")";
            }
        }
        return string;
    }

    public final int getItemCount() {
        return this.c.length();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        aVar.setIsRecyclable(false);
        try {
            aVar.a.setText(a(aVar, OTVendorListMode.GENERAL.equalsIgnoreCase(this.g) ? "Name" : "name"));
            aVar.a.setTextColor(Color.parseColor(this.e));
            TextView textView = aVar.a;
            String str = this.e;
            for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
            if (this.f != null) {
                a(aVar);
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_vendor_details_purpose_item, viewGroup, false));
    }

    public final void a(a aVar) {
        Typeface otTypeFaceMap;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.f.g.a.b)) {
            aVar.a.setTextSize(Float.parseFloat(this.f.g.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.f.g.b)) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.a, this.f.g.b);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.f.g.a;
        TextView textView = aVar.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
        }
    }
}
