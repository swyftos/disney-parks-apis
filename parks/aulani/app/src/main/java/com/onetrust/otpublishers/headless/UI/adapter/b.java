package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final z c;
    public final Context e;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.e f;
    public final JSONArray g;
    public final String h;
    public final z i;
    public final String b = "";
    public final String d = "";

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;
        public final TextView d;
        public final TextView e;
        public final TextView f;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.iab_illustration_purpose_item);
            this.b = (RelativeLayout) view.findViewById(R.id.iab_illustration_item_header);
            this.c = view.findViewById(R.id.iab_illustration_purpose_item_divider);
            this.d = (TextView) view.findViewById(R.id.general_vendor_description);
            this.e = (TextView) view.findViewById(R.id.general_vendor_sdk_list_title);
            this.f = (TextView) view.findViewById(R.id.view_powered_by_logo);
        }
    }

    public b(Context context, JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, z zVar2, com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar) {
        this.e = context;
        this.g = jSONArray;
        this.h = str;
        this.i = zVar;
        this.a = oTConfiguration;
        this.c = zVar2;
        this.f = eVar;
    }

    public final void a(a aVar) {
        Typeface otTypeFaceMap;
        C c = this.i.g;
        TextView textView = aVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            textView.setTextSize(Float.parseFloat(c.a.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.a, this.i.g.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.i.g.a;
        TextView textView2 = aVar.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView2.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView2, iVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.l.a(textView2, iA);
        } else {
            textView2.setTypeface(Typeface.create(iVar.a, iA));
        }
    }

    public final int getItemCount() {
        return this.g.length() + 3;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        a aVar = (a) viewHolder;
        aVar.setIsRecyclable(false);
        try {
            if (i == this.g.length() + 2) {
                aVar.a.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.d.setVisibility(8);
                this.f.a(aVar.f, this.a);
                return;
            }
            if (i > 1) {
                if (i == 2) {
                    aVar.c.setVisibility(8);
                }
                aVar.b.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.n.b(this.e, aVar.a, this.g.getString(i - 2));
                aVar.a.setTextColor(Color.parseColor(this.h));
                if (this.i != null) {
                    a(aVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                aVar.a.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.f.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.d)) {
                    aVar.d.setVisibility(8);
                    return;
                }
                aVar.d.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.n.b(this.e, aVar.d, this.d);
                aVar.d.setTextColor(Color.parseColor(this.h));
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.c.g.a;
                TextView textView = aVar.d;
                OTConfiguration oTConfiguration = this.a;
                String str = iVar.d;
                if (com.onetrust.otpublishers.headless.Internal.d.d(str) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str)) == null) {
                    int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                        textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
                    } else {
                        textView.setTypeface(Typeface.create(iVar.a, iA));
                    }
                } else {
                    textView.setTypeface(otTypeFaceMap2);
                }
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.d, this.c.g.b);
                C c = this.c.g;
                TextView textView2 = aVar.d;
                if (com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
                    return;
                }
                textView2.setTextSize(Float.parseFloat(c.a.b));
                return;
            }
            if (i == 1) {
                aVar.a.setVisibility(8);
                aVar.d.setVisibility(8);
                aVar.f.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.b)) {
                    aVar.e.setVisibility(8);
                    return;
                }
                aVar.e.setVisibility(0);
                aVar.e.setText(this.b);
                aVar.e.setTextColor(0);
                ViewCompat.setAccessibilityHeading(aVar.e, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.c.f.a;
                TextView textView3 = aVar.e;
                OTConfiguration oTConfiguration2 = this.a;
                String str2 = iVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.d.d(str2) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str2)) == null) {
                    int iA2 = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView3, iVar2.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                        textView3.setTypeface(Typeface.create(textView3.getTypeface(), iA2));
                    } else {
                        textView3.setTypeface(Typeface.create(iVar2.a, iA2));
                    }
                } else {
                    textView3.setTypeface(otTypeFaceMap);
                }
                com.onetrust.otpublishers.headless.UI.Helper.n.a(aVar.e, this.c.f.b);
                C c2 = this.c.f;
                TextView textView4 = aVar.e;
                if (com.onetrust.otpublishers.headless.Internal.d.d(c2.a.b)) {
                    return;
                }
                textView4.setTextSize(Float.parseFloat(c2.a.b));
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_iab_illustration_details_purpose_item, viewGroup, false));
    }
}
