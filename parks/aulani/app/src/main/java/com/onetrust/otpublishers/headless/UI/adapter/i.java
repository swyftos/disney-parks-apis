package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final JSONArray b;
    public final ArrayList c;
    public final w d;
    public final com.onetrust.otpublishers.headless.UI.fragment.r e;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final View c;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.category_name);
            this.b = (CheckBox) view.findViewById(R.id.category_select);
            this.c = view.findViewById(R.id.sdk_name_divider);
        }
    }

    public i(JSONArray jSONArray, List list, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.UI.mobiledatautils.g gVar, com.onetrust.otpublishers.headless.UI.fragment.r rVar) {
        this.b = jSONArray;
        this.d = gVar.a;
        this.a = oTConfiguration;
        this.e = rVar;
        this.c = new ArrayList(list);
    }

    public final void a(TextView textView, C c) {
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
    }

    public final int getItemCount() {
        return this.b.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_sdk_list_filter_item, viewGroup, false));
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
            aVar.a.setLabelFor(R.id.category_select);
            w wVar = this.d;
            final String str = wVar.o;
            final String str2 = wVar.q.c;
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
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(aVar.b, Color.parseColor(str), Color.parseColor(str2));
            String str3 = this.d.b;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str3, aVar.c);
            if (aVar.getAdapterPosition() == 0) {
                OTLogger.a("OT_Automation", 3, "setLineBreakColor SDK Filter List: " + str3);
            }
            aVar.b.setContentDescription("Filter");
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.i$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.a(aVar, str, str2, string2, view);
                }
            });
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while parsing "), 6, "OneTrust");
        }
    }

    public final void a(a aVar, String str, String str2, String str3, View view) {
        boolean zIsChecked = aVar.b.isChecked();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(aVar.b, Color.parseColor(str), Color.parseColor(str2));
        if (zIsChecked) {
            if (this.c.contains(str3)) {
                return;
            }
            this.c.add(str3);
            com.onetrust.otpublishers.headless.UI.fragment.r rVar = this.e;
            ArrayList arrayList = this.c;
            rVar.getClass();
            rVar.l = Collections.unmodifiableList(arrayList);
            C0154d.a("onClick add:", 4, str3, "OTPurposeListAdapter");
            return;
        }
        boolean zRemove = this.c.remove(str3);
        com.onetrust.otpublishers.headless.UI.fragment.r rVar2 = this.e;
        ArrayList arrayList2 = this.c;
        rVar2.getClass();
        rVar2.l = Collections.unmodifiableList(arrayList2);
        OTLogger.a("OTPurposeListAdapter", 4, "onClick remove:" + str3 + ", status : " + zRemove);
    }
}
