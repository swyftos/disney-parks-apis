package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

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
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class k extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final JSONArray b;
    public final ArrayList c;
    public final w d;
    public final u e;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.category_name);
            this.b = (CheckBox) view.findViewById(R$id.category_select);
            this.c = view.findViewById(R$id.sdk_name_divider);
        }
    }

    public k(JSONArray jSONArray, List list, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d dVar, u uVar) {
        this.b = jSONArray;
        this.d = dVar.a;
        this.a = oTConfiguration;
        this.e = uVar;
        this.c = new ArrayList(list);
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
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_sdk_list_filter_item, viewGroup, false));
    }

    public final void a(final a aVar) {
        boolean z = false;
        aVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.b.getJSONObject(aVar.getAdapterPosition());
            String string = jSONObject.getString("GroupName");
            aVar.a.setText(string);
            if (this.d == null) {
                return;
            }
            aVar.a.setLabelFor(R$id.category_select);
            final String str = this.d.o;
            final String str2 = "#696969";
            if (str == null || str.isEmpty()) {
                str = "#696969";
            }
            String str3 = this.d.q.c;
            if (str3 != null && !str3.isEmpty()) {
                str2 = str3;
            }
            final String string2 = jSONObject.getString("CustomGroupId");
            for (int i = 0; i < this.c.size(); i++) {
                if (((String) this.c.get(i)).trim().equals(string2)) {
                    z = true;
                    break;
                }
            }
            OTLogger.a("OTPurposeListAdapter", 3, "CategoryName : " + string + ", purpose status : " + z);
            aVar.b.setChecked(z);
            a(aVar.a, this.d.q);
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(aVar.b, Color.parseColor(str), Color.parseColor(str2));
            String str4 = this.d.b;
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(aVar.c, str4);
            if (aVar.getAdapterPosition() == 0) {
                OTLogger.a("OT_Automation", 3, "setLineBreakColor SDK Filter List: " + str4);
            }
            aVar.b.setContentDescription("Filter");
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.a(aVar, str, str2, string2, view);
                }
            });
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void a(a aVar, String str, String str2, String str3, View view) {
        boolean zIsChecked = aVar.b.isChecked();
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(aVar.b, Color.parseColor(str), Color.parseColor(str2));
        if (zIsChecked) {
            if (this.c.contains(str3)) {
                return;
            }
            this.c.add(str3);
            u uVar = this.e;
            ArrayList arrayList = this.c;
            uVar.getClass();
            uVar.l = Collections.unmodifiableList(arrayList);
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("onClick add:", 4, str3, "OTPurposeListAdapter");
            return;
        }
        boolean zRemove = this.c.remove(str3);
        u uVar2 = this.e;
        ArrayList arrayList2 = this.c;
        uVar2.getClass();
        uVar2.l = Collections.unmodifiableList(arrayList2);
        OTLogger.a("OTPurposeListAdapter", 4, "onClick remove:" + str3 + ", status : " + zRemove);
    }
}
