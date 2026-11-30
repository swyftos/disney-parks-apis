package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.UI.fragment.h1;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends RecyclerView.h<a> {
    public final OTConfiguration a;
    public final h1 b;
    public final String c;
    public final JSONArray d;
    public final HashMap e;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.a f;
    public String g = LSEventsConstantsKt.TYPE;
    public String h = "GroupName";
    public String i = "CustomGroupId";

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final CheckBox b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.purpose_name);
            this.b = (CheckBox) view.findViewById(mi0.d.purpose_select);
            this.c = view.findViewById(mi0.d.purpose_name_divider);
        }
    }

    public p(JSONArray jSONArray, Map map, com.onetrust.otpublishers.headless.UI.UIProperty.a aVar, OTConfiguration oTConfiguration, h1 h1Var, String str) {
        this.e = new HashMap();
        this.d = jSONArray;
        this.f = aVar;
        this.a = oTConfiguration;
        this.b = h1Var;
        this.c = str;
        this.e = new HashMap(map);
    }

    public final void b0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        OTConfiguration oTConfiguration = this.a;
        String str = nVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            textView.setTextSize(Float.parseFloat(nVar.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            textView.setTextColor(Color.parseColor(cVar.c));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
    }

    public final void c0(final a aVar) {
        aVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.d.getJSONObject(aVar.getAdapterPosition());
            if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.c) && com.onetrust.otpublishers.headless.cmp.h.a) {
                this.g = "type";
                this.h = "groupName";
                this.i = "groupId";
            }
            final String string = jSONObject.getString(this.g);
            aVar.a.setText(jSONObject.getString(this.h));
            final String string2 = jSONObject.getString(this.i);
            OTLogger.a("OneTrust", 4, "Purposes to pass on apply filters : " + this.e);
            boolean zContainsKey = this.e.containsKey(string2);
            OTLogger.a("OTPurposeListAdapter", 3, "purpose status : " + zContainsKey);
            aVar.b.setChecked(zContainsKey);
            aVar.b.setContentDescription("Filter");
            aVar.a.setLabelFor(mi0.d.purpose_select);
            com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = this.f;
            if (aVar2 != null) {
                b0(aVar.a, aVar2.t);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(this.f.h) && !com.onetrust.otpublishers.headless.Internal.d.v(this.f.t.c)) {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.c(aVar.b, Color.parseColor(this.f.h), Color.parseColor(this.f.t.c));
                }
                String str = this.f.b;
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, aVar.c);
                if (aVar.getAdapterPosition() == 0) {
                    OTLogger.a("OT_Automation", 3, "setLineBreakColor Vendor Filter List: " + str);
                }
            }
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.d0(aVar, string2, string, view);
                }
            });
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void d0(a aVar, String str, String str2, View view) {
        boolean zIsChecked = aVar.b.isChecked();
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = this.f;
        if (aVar2 != null && !com.onetrust.otpublishers.headless.Internal.d.v(aVar2.h) && !com.onetrust.otpublishers.headless.Internal.d.v(this.f.t.c)) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.c(aVar.b, Color.parseColor(this.f.h), Color.parseColor(this.f.t.c));
        }
        if (!zIsChecked) {
            this.e.remove(str);
            this.b.l = this.e;
            com.onetrust.otpublishers.headless.Internal.Helper.w.a("Purposes Removed : ", 4, str, "OneTrust");
            return;
        }
        if (this.e.containsKey(str)) {
            return;
        }
        this.e.put(str, str2);
        this.b.l = this.e;
        com.onetrust.otpublishers.headless.Internal.Helper.w.a("Purposes Added : ", 4, str, "OneTrust");
    }

    public final int getItemCount() {
        return this.d.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_purpose_list_item, viewGroup, false));
    }
}
