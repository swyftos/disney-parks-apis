package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.fragment.a2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends RecyclerView.h<a> {
    public final OTConfiguration a;
    public final JSONArray b;
    public final ArrayList c;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.b0 d;
    public final a2 e;

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final CheckBox b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.category_name);
            this.b = (CheckBox) view.findViewById(mi0.d.category_select);
            this.c = view.findViewById(mi0.d.sdk_name_divider);
        }
    }

    public v(JSONArray jSONArray, List list, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar, a2 a2Var) {
        this.b = jSONArray;
        this.d = gVar.a;
        this.a = oTConfiguration;
        this.e = a2Var;
        this.c = new ArrayList(list);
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
        boolean z = false;
        aVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.b.getJSONObject(aVar.getAdapterPosition());
            String string = jSONObject.getString("GroupName");
            aVar.a.setText(string);
            if (this.d == null) {
                return;
            }
            aVar.a.setLabelFor(mi0.d.category_select);
            com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = this.d;
            final String str = b0Var.o;
            final String str2 = b0Var.q.c;
            final String string2 = jSONObject.getString("CustomGroupId");
            for (int i = 0; i < this.c.size(); i++) {
                if (((String) this.c.get(i)).trim().equals(string2)) {
                    z = true;
                    break;
                }
            }
            OTLogger.a("OTPurposeListAdapter", 3, "CategoryName : " + string + ", purpose status : " + z);
            aVar.b.setChecked(z);
            b0(aVar.a, this.d.q);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.c(aVar.b, Color.parseColor(str), Color.parseColor(str2));
            String str3 = this.d.b;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str3, aVar.c);
            if (aVar.getAdapterPosition() == 0) {
                OTLogger.a("OT_Automation", 3, "setLineBreakColor SDK Filter List: " + str3);
            }
            aVar.b.setContentDescription("Filter");
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.d0(aVar, str, str2, string2, view);
                }
            });
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void d0(a aVar, String str, String str2, String str3, View view) {
        boolean zIsChecked = aVar.b.isChecked();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.c(aVar.b, Color.parseColor(str), Color.parseColor(str2));
        if (zIsChecked) {
            if (this.c.contains(str3)) {
                return;
            }
            this.c.add(str3);
            a2 a2Var = this.e;
            ArrayList arrayList = this.c;
            a2Var.getClass();
            a2Var.l = Collections.unmodifiableList(arrayList);
            com.onetrust.otpublishers.headless.Internal.Helper.w.a("onClick add:", 4, str3, "OTPurposeListAdapter");
            return;
        }
        boolean zRemove = this.c.remove(str3);
        a2 a2Var2 = this.e;
        ArrayList arrayList2 = this.c;
        a2Var2.getClass();
        a2Var2.l = Collections.unmodifiableList(arrayList2);
        OTLogger.a("OTPurposeListAdapter", 4, "onClick remove:" + str3 + ", status : " + zRemove);
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_sdk_list_filter_item, viewGroup, false));
    }
}
