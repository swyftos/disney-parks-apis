package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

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
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class m extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final JSONArray b;
    public final String c;
    public final z d;
    public final String e = OTVendorListMode.IAB;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.vd_purpose_item);
        }
    }

    public m(JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration) {
        this.b = jSONArray;
        this.c = str;
        this.d = zVar;
        this.a = oTConfiguration;
    }

    public final void a(a aVar) {
        Typeface otTypeFaceMap;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(this.d.g.a.b)) {
            aVar.a.setTextSize(Float.parseFloat(this.d.g.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(this.d.g.b)) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(aVar.a, this.d.g.b);
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = this.d.g.a;
        TextView textView = aVar.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
        } else {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        }
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        aVar.setIsRecyclable(false);
        try {
            aVar.a.setText(this.b.getJSONObject(aVar.getAdapterPosition()).getString(OTVendorListMode.GENERAL.equalsIgnoreCase(this.e) ? "Name" : "name"));
            String str = this.c;
            String str2 = "#696969";
            aVar.a.setTextColor(Color.parseColor((str == null || str.isEmpty()) ? "#696969" : this.c));
            TextView textView = aVar.a;
            String str3 = this.c;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
                str2 = str3;
            }
            for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str2), PorterDuff.Mode.SRC_IN));
                }
            }
            if (this.d != null) {
                a(aVar);
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_vendor_details_purpose_item, viewGroup, false));
    }
}
