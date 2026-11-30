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
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a extends RecyclerView.Adapter<C0025a> {
    public final OTConfiguration a;
    public final String b;
    public final int c;
    public final z d;
    public final String e;
    public final Context f;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.e g;
    public final JSONArray h;
    public final String i;
    public final z j;
    public final String k = OTVendorListMode.GENERAL;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.adapter.a$a, reason: collision with other inner class name */
    public static class C0025a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        public C0025a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.vd_purpose_item);
            this.b = (TextView) view.findViewById(R.id.general_vendor_description);
            this.c = (TextView) view.findViewById(R.id.general_vendor_sdk_list_title);
            this.d = (TextView) view.findViewById(R.id.view_powered_by_logo);
        }
    }

    public a(Context context, JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, String str2, int i, z zVar2, String str3, com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar) {
        this.f = context;
        this.h = jSONArray;
        this.i = str;
        this.j = zVar;
        this.a = oTConfiguration;
        this.b = str2;
        this.c = i;
        this.d = zVar2;
        this.e = str3;
        this.g = eVar;
    }

    public final void a(C0025a c0025a) {
        Typeface otTypeFaceMap;
        C c = this.j.g;
        TextView textView = c0025a.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            textView.setTextSize(Float.parseFloat(c.a.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(c0025a.a, this.j.g.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.j.g.a;
        TextView textView2 = c0025a.a;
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
        return this.h.length() + 3;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Typeface otTypeFaceMap;
        Typeface otTypeFaceMap2;
        C0025a c0025a = (C0025a) viewHolder;
        c0025a.setIsRecyclable(false);
        try {
            if (i == this.h.length() + 2) {
                c0025a.a.setVisibility(8);
                c0025a.c.setVisibility(8);
                c0025a.b.setVisibility(8);
                this.g.a(c0025a.d, this.a);
                return;
            }
            if (i > 1) {
                c0025a.a.setText(this.h.getJSONObject(i - 2).getString(OTVendorListMode.GENERAL.equalsIgnoreCase(this.k) ? "Name" : "name"));
                c0025a.a.setTextColor(Color.parseColor(this.i));
                TextView textView = c0025a.a;
                String str = this.i;
                for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                    }
                }
                if (this.j != null) {
                    a(c0025a);
                    return;
                }
                return;
            }
            if (i == 0) {
                c0025a.a.setVisibility(8);
                c0025a.c.setVisibility(8);
                c0025a.d.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.e)) {
                    c0025a.b.setVisibility(8);
                    return;
                }
                c0025a.b.setVisibility(0);
                com.onetrust.otpublishers.headless.UI.Helper.n.b(this.f, c0025a.b, this.e);
                c0025a.b.setTextColor(Color.parseColor(this.i));
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.d.g.a;
                TextView textView2 = c0025a.b;
                OTConfiguration oTConfiguration = this.a;
                String str2 = iVar.d;
                if (com.onetrust.otpublishers.headless.Internal.d.d(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                    int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView2, iVar.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                        textView2.setTypeface(Typeface.create(textView2.getTypeface(), iA));
                    } else {
                        textView2.setTypeface(Typeface.create(iVar.a, iA));
                    }
                } else {
                    textView2.setTypeface(otTypeFaceMap2);
                }
                com.onetrust.otpublishers.headless.UI.Helper.n.a(c0025a.b, this.d.g.b);
                C c = this.d.g;
                TextView textView3 = c0025a.b;
                if (com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
                    return;
                }
                textView3.setTextSize(Float.parseFloat(c.a.b));
                return;
            }
            if (i == 1) {
                c0025a.a.setVisibility(8);
                c0025a.b.setVisibility(8);
                c0025a.d.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.d.d(this.b)) {
                    c0025a.c.setVisibility(8);
                    return;
                }
                c0025a.c.setVisibility(0);
                c0025a.c.setText(this.b);
                c0025a.c.setTextColor(this.c);
                ViewCompat.setAccessibilityHeading(c0025a.c, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.d.f.a;
                TextView textView4 = c0025a.c;
                OTConfiguration oTConfiguration2 = this.a;
                String str3 = iVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.d.d(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                    int iA2 = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView4, iVar2.c);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(iVar2.a)) {
                        textView4.setTypeface(Typeface.create(textView4.getTypeface(), iA2));
                    } else {
                        textView4.setTypeface(Typeface.create(iVar2.a, iA2));
                    }
                } else {
                    textView4.setTypeface(otTypeFaceMap);
                }
                com.onetrust.otpublishers.headless.UI.Helper.n.a(c0025a.c, this.d.f.b);
                C c2 = this.d.f;
                TextView textView5 = c0025a.c;
                if (com.onetrust.otpublishers.headless.Internal.d.d(c2.a.b)) {
                    return;
                }
                textView5.setTextSize(Float.parseFloat(c2.a.b));
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0025a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_general_vendor_details_purpose_item, viewGroup, false));
    }
}
