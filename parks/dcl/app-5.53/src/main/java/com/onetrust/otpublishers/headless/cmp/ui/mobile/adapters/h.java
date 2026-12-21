package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class h extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m b;
    public final String c;
    public final JSONArray d;
    public final HashMap e;
    public final A f;
    public String g = "Type";
    public String h = "GroupName";
    public String i = "CustomGroupId";

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.purpose_name);
            this.b = (CheckBox) view.findViewById(R$id.purpose_select);
            this.c = view.findViewById(R$id.purpose_name_divider);
        }
    }

    public h(JSONArray jSONArray, Map map, A a2, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m mVar, String str) {
        this.e = new HashMap();
        this.d = jSONArray;
        this.f = a2;
        this.a = oTConfiguration;
        this.b = mVar;
        this.c = str;
        this.e = new HashMap(map);
    }

    public final void a(TextView textView, C c) {
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.a(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c.c)) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
    }

    public final int getItemCount() {
        return this.d.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_purpose_list_item, viewGroup, false));
    }

    public final void a(final a aVar) {
        aVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.d.getJSONObject(aVar.getAdapterPosition());
            if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.c) && com.onetrust.otpublishers.headless.cmp.h.a) {
                this.g = AnalyticsAttribute.TYPE_ATTRIBUTE;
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
            aVar.a.setLabelFor(R$id.purpose_select);
            A a2 = this.f;
            if (a2 != null) {
                a(aVar.a, a2.u);
                if (!com.onetrust.otpublishers.headless.Internal.d.a(this.f.h) && !com.onetrust.otpublishers.headless.Internal.d.a(this.f.u.c)) {
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(aVar.b, Color.parseColor(this.f.h), Color.parseColor(this.f.u.c));
                }
                String str = this.f.b;
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(aVar.c, str);
                if (aVar.getAdapterPosition() == 0) {
                    OTLogger.a("OT_Automation", 3, "setLineBreakColor Vendor Filter List: " + str);
                }
            }
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.a(aVar, string2, string, view);
                }
            });
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void a(a aVar, String str, String str2, View view) {
        boolean zIsChecked = aVar.b.isChecked();
        A a2 = this.f;
        if (a2 != null && !com.onetrust.otpublishers.headless.Internal.d.a(a2.h) && !com.onetrust.otpublishers.headless.Internal.d.a(this.f.u.c)) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(aVar.b, Color.parseColor(this.f.h), Color.parseColor(this.f.u.c));
        }
        if (zIsChecked) {
            if (this.e.containsKey(str)) {
                return;
            }
            this.e.put(str, str2);
            this.b.l = this.e;
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("Purposes Added : ", 4, str, "OneTrust");
            return;
        }
        this.e.remove(str);
        this.b.l = this.e;
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("Purposes Removed : ", 4, str, "OneTrust");
    }
}
