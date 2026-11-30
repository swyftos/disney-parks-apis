package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends RecyclerView.h<a> {
    public final OTConfiguration a;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.e0 c;
    public final Context e;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.e f;
    public final JSONArray g;
    public final String h;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.e0 i;
    public final String b = "";
    public final String d = "";

    public static class a extends RecyclerView.g0 {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;
        public final TextView d;
        public final TextView e;
        public final TextView f;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.iab_illustration_purpose_item);
            this.b = (RelativeLayout) view.findViewById(mi0.d.iab_illustration_item_header);
            this.c = view.findViewById(mi0.d.iab_illustration_purpose_item_divider);
            this.d = (TextView) view.findViewById(mi0.d.general_vendor_description);
            this.e = (TextView) view.findViewById(mi0.d.general_vendor_sdk_list_title);
            this.f = (TextView) view.findViewById(mi0.d.view_powered_by_logo);
        }
    }

    public b(Context context, JSONArray jSONArray, String str, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var2, com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar) {
        this.e = context;
        this.g = jSONArray;
        this.h = str;
        this.i = e0Var;
        this.a = oTConfiguration;
        this.c = e0Var2;
        this.f = eVar;
    }

    public final void b0(a aVar) {
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.i.g;
        TextView textView = aVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            textView.setTextSize(Float.parseFloat(cVar.a.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.a, this.i.g.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.i.g.a;
        TextView textView2 = aVar.a;
        OTConfiguration oTConfiguration = this.a;
        String str = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView2.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView2, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView2, iA);
        } else {
            textView2.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public final int getItemCount() {
        return this.g.length() + 3;
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        a aVar = (a) g0Var;
        aVar.setIsRecyclable(false);
        try {
            if (i == this.g.length() + 2) {
                aVar.a.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.d.setVisibility(8);
                this.f.d(aVar.f, this.a);
                return;
            }
            if (i > 1) {
                if (i == 2) {
                    aVar.c.setVisibility(8);
                }
                aVar.b.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.e, aVar.a, this.g.getString(i - 2));
                aVar.a.setTextColor(Color.parseColor(this.h));
                if (this.i != null) {
                    b0(aVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                aVar.a.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.f.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.d)) {
                    aVar.d.setVisibility(8);
                    return;
                }
                aVar.d.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.e, aVar.d, this.d);
                aVar.d.setTextColor(Color.parseColor(this.h));
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.c.g.a;
                TextView textView = aVar.d;
                OTConfiguration oTConfiguration = this.a;
                String str = nVar.d;
                if (com.onetrust.otpublishers.headless.Internal.d.v(str) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str)) == null) {
                    int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                        textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                    } else {
                        textView.setTypeface(Typeface.create(nVar.a, iA));
                    }
                } else {
                    textView.setTypeface(otTypeFaceMap2);
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.d, this.c.g.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.c.g;
                TextView textView2 = aVar.d;
                if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
                    return;
                }
                textView2.setTextSize(Float.parseFloat(cVar.a.b));
                return;
            }
            if (i == 1) {
                aVar.a.setVisibility(8);
                aVar.d.setVisibility(8);
                aVar.f.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.b)) {
                    aVar.e.setVisibility(8);
                    return;
                }
                aVar.e.setVisibility(0);
                aVar.e.setText(this.b);
                aVar.e.setTextColor(0);
                androidx.core.view.r0.o0(aVar.e, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = this.c.f.a;
                TextView textView3 = aVar.e;
                OTConfiguration oTConfiguration2 = this.a;
                String str2 = nVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.d.v(str2) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str2)) == null) {
                    int iA2 = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView3, nVar2.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                        textView3.setTypeface(Typeface.create(textView3.getTypeface(), iA2));
                    } else {
                        textView3.setTypeface(Typeface.create(nVar2.a, iA2));
                    }
                } else {
                    textView3.setTypeface(otTypeFaceMap);
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.s(aVar.e, this.c.f.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.c.f;
                TextView textView4 = aVar.e;
                if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.a.b)) {
                    return;
                }
                textView4.setTextSize(Float.parseFloat(cVar2.a.b));
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_iab_illustration_details_purpose_item, viewGroup, false));
    }
}
