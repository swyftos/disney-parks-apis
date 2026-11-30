package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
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
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends RecyclerView.h<C0015a> {
    public final OTConfiguration a;
    public final String b;
    public final int c;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.e0 d;
    public final String e;
    public final Context f;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.e g;
    public final JSONArray h;
    public final String i;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.e0 j;
    public final String k = OTVendorListMode.GENERAL;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.adapter.a$a, reason: collision with other inner class name */
    public static class C0015a extends RecyclerView.g0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        public C0015a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(mi0.d.vd_purpose_item);
            this.b = (TextView) view.findViewById(mi0.d.general_vendor_description);
            this.c = (TextView) view.findViewById(mi0.d.general_vendor_sdk_list_title);
            this.d = (TextView) view.findViewById(mi0.d.view_powered_by_logo);
        }
    }

    public a(Context context, JSONArray jSONArray, String str, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var, OTConfiguration oTConfiguration, String str2, int i, com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var2, String str3, com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar) {
        this.f = context;
        this.h = jSONArray;
        this.i = str;
        this.j = e0Var;
        this.a = oTConfiguration;
        this.b = str2;
        this.c = i;
        this.d = e0Var2;
        this.e = str3;
        this.g = eVar;
    }

    public final void b0(C0015a c0015a) {
        Typeface otTypeFaceMap;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.j.g;
        TextView textView = c0015a.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            textView.setTextSize(Float.parseFloat(cVar.a.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(c0015a.a, this.j.g.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.j.g.a;
        TextView textView2 = c0015a.a;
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
        return this.h.length() + 3;
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        C0015a c0015a = (C0015a) g0Var;
        c0015a.setIsRecyclable(false);
        try {
            if (i == this.h.length() + 2) {
                c0015a.a.setVisibility(8);
                c0015a.c.setVisibility(8);
                c0015a.b.setVisibility(8);
                this.g.d(c0015a.d, this.a);
                return;
            }
            if (i > 1) {
                c0015a.a.setText(this.h.getJSONObject(i - 2).getString(OTVendorListMode.GENERAL.equalsIgnoreCase(this.k) ? "Name" : "name"));
                c0015a.a.setTextColor(Color.parseColor(this.i));
                TextView textView = c0015a.a;
                String str = this.i;
                for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                    }
                }
                if (this.j != null) {
                    b0(c0015a);
                    return;
                }
                return;
            }
            if (i == 0) {
                c0015a.a.setVisibility(8);
                c0015a.c.setVisibility(8);
                c0015a.d.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.e)) {
                    c0015a.b.setVisibility(8);
                    return;
                }
                c0015a.b.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.f, c0015a.b, this.e);
                c0015a.b.setTextColor(Color.parseColor(this.i));
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.d.g.a;
                TextView textView2 = c0015a.b;
                OTConfiguration oTConfiguration = this.a;
                String str2 = nVar.d;
                if (com.onetrust.otpublishers.headless.Internal.d.v(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                    int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView2, nVar.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                        textView2.setTypeface(Typeface.create(textView2.getTypeface(), iA));
                    } else {
                        textView2.setTypeface(Typeface.create(nVar.a, iA));
                    }
                } else {
                    textView2.setTypeface(otTypeFaceMap2);
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.s(c0015a.b, this.d.g.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.d.g;
                TextView textView3 = c0015a.b;
                if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
                    return;
                }
                textView3.setTextSize(Float.parseFloat(cVar.a.b));
                return;
            }
            if (i == 1) {
                c0015a.a.setVisibility(8);
                c0015a.b.setVisibility(8);
                c0015a.d.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.b)) {
                    c0015a.c.setVisibility(8);
                    return;
                }
                c0015a.c.setVisibility(0);
                c0015a.c.setText(this.b);
                c0015a.c.setTextColor(this.c);
                androidx.core.view.r0.o0(c0015a.c, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = this.d.f.a;
                TextView textView4 = c0015a.c;
                OTConfiguration oTConfiguration2 = this.a;
                String str3 = nVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.d.v(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                    int iA2 = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView4, nVar2.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(nVar2.a)) {
                        textView4.setTypeface(Typeface.create(textView4.getTypeface(), iA2));
                    } else {
                        textView4.setTypeface(Typeface.create(nVar2.a, iA2));
                    }
                } else {
                    textView4.setTypeface(otTypeFaceMap);
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.s(c0015a.c, this.d.f.b);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.d.f;
                TextView textView5 = c0015a.c;
                if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.a.b)) {
                    return;
                }
                textView5.setTextSize(Float.parseFloat(cVar2.a.b));
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0015a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_general_vendor_details_purpose_item, viewGroup, false));
    }
}
