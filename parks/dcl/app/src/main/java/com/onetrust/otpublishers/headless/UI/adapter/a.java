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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<C0261a> {
    public final OTConfiguration a;
    public final String b;
    public final int c;
    public final y d;
    public final String e;
    public final Context f;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.c g;
    public JSONArray h;
    public String i;
    public y j;
    public String k;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.adapter.a$a, reason: collision with other inner class name */
    public static class C0261a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        public C0261a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.vd_purpose_item);
            this.b = (TextView) view.findViewById(R$id.general_vendor_description);
            this.c = (TextView) view.findViewById(R$id.general_vendor_sdk_list_title);
            this.d = (TextView) view.findViewById(R$id.view_powered_by_logo);
        }
    }

    public a(Context context, JSONArray jSONArray, String str, y yVar, OTConfiguration oTConfiguration, String str2, String str3, OTConfiguration oTConfiguration2, int i, y yVar2, String str4, com.onetrust.otpublishers.headless.UI.mobiledatautils.c cVar) {
        this.f = context;
        this.h = jSONArray;
        this.i = str;
        this.j = yVar;
        this.a = oTConfiguration;
        this.k = str2;
        this.b = str3;
        this.c = i;
        this.d = yVar2;
        this.e = str4;
        this.g = cVar;
    }

    public final void a(b0 b0Var, TextView textView) {
        if (com.onetrust.otpublishers.headless.Internal.b.c(b0Var.a.b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(b0Var.a.b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.length() + 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        Typeface typeface;
        b0 b0Var;
        TextView textView2;
        Typeface otTypeFaceMap;
        Typeface typeface2;
        Typeface otTypeFaceMap2;
        C0261a c0261a = (C0261a) viewHolder;
        c0261a.setIsRecyclable(false);
        try {
            if (i == this.h.length() + 2) {
                c0261a.a.setVisibility(8);
                c0261a.c.setVisibility(8);
                c0261a.b.setVisibility(8);
                this.g.a(c0261a.d, this.a);
                return;
            }
            if (i > 1) {
                c0261a.a.setText(this.h.getJSONObject(i - 2).getString(OTVendorListMode.GENERAL.equalsIgnoreCase(this.k) ? "Name" : "name"));
                c0261a.a.setTextColor(Color.parseColor(this.i));
                TextView textView3 = c0261a.a;
                String str = this.i;
                for (Drawable drawable : textView3.getCompoundDrawablesRelative()) {
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                    }
                }
                if (this.j != null) {
                    a(c0261a);
                    return;
                }
                return;
            }
            if (i == 0) {
                c0261a.a.setVisibility(8);
                c0261a.c.setVisibility(8);
                c0261a.d.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.e)) {
                    textView = c0261a.b;
                    textView.setVisibility(8);
                    return;
                }
                c0261a.b.setVisibility(0);
                new com.onetrust.otpublishers.headless.UI.Helper.f().a(this.f, c0261a.b, this.e);
                c0261a.b.setTextColor(Color.parseColor(this.i));
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.d.g.a;
                TextView textView4 = c0261a.b;
                OTConfiguration oTConfiguration = this.a;
                String str2 = iVar.d;
                if (com.onetrust.otpublishers.headless.Internal.b.c(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                    int style = iVar.c;
                    if (style == -1 && (typeface2 = textView4.getTypeface()) != null) {
                        style = typeface2.getStyle();
                    }
                    textView4.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(textView4.getTypeface(), style));
                } else {
                    textView4.setTypeface(otTypeFaceMap2);
                }
                b0 b0Var2 = this.d.g;
                TextView textView5 = c0261a.b;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.b)) {
                    textView5.setTextAlignment(Integer.parseInt(b0Var2.b));
                }
                b0Var = this.d.g;
                textView2 = c0261a.b;
                a(b0Var, textView2);
            }
            if (i == 1) {
                c0261a.a.setVisibility(8);
                c0261a.b.setVisibility(8);
                c0261a.d.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.b)) {
                    textView = c0261a.c;
                    textView.setVisibility(8);
                    return;
                }
                c0261a.c.setVisibility(0);
                c0261a.c.setText(this.b);
                c0261a.c.setTextColor(this.c);
                ViewCompat.setAccessibilityHeading(c0261a.c, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.d.f.a;
                TextView textView6 = c0261a.c;
                OTConfiguration oTConfiguration2 = this.a;
                String str3 = iVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.b.c(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                    int style2 = iVar2.c;
                    if (style2 == -1 && (typeface = textView6.getTypeface()) != null) {
                        style2 = typeface.getStyle();
                    }
                    textView6.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.a) ? Typeface.create(iVar2.a, style2) : Typeface.create(textView6.getTypeface(), style2));
                } else {
                    textView6.setTypeface(otTypeFaceMap);
                }
                b0 b0Var3 = this.d.f;
                TextView textView7 = c0261a.c;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.b)) {
                    textView7.setTextAlignment(Integer.parseInt(b0Var3.b));
                }
                b0Var = this.d.f;
                textView2 = c0261a.c;
                a(b0Var, textView2);
            }
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0261a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_general_vendor_details_purpose_item, viewGroup, false));
    }

    public final void a(C0261a c0261a) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        a(this.j.g, c0261a.a);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.j.g.b)) {
            c0261a.a.setTextAlignment(Integer.parseInt(this.j.g.b));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.j.g.a;
        TextView textView = c0261a.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = iVar.c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(textView.getTypeface(), style));
    }
}
