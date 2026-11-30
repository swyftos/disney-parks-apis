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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class b extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final String b;
    public final int c;
    public final y d;
    public final String e;
    public final Context f;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.c g;
    public final JSONArray h;
    public final String i;
    public final y j;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final RelativeLayout b;
        public final View c;
        public final TextView d;
        public final TextView e;
        public final TextView f;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.iab_illustration_purpose_item);
            this.b = (RelativeLayout) view.findViewById(R$id.iab_illustration_item_header);
            this.c = view.findViewById(R$id.iab_illustration_purpose_item_divider);
            this.d = (TextView) view.findViewById(R$id.general_vendor_description);
            this.e = (TextView) view.findViewById(R$id.general_vendor_sdk_list_title);
            this.f = (TextView) view.findViewById(R$id.view_powered_by_logo);
        }
    }

    public b(Context context, JSONArray jSONArray, String str, y yVar, OTConfiguration oTConfiguration, String str2, int i, y yVar2, String str3, com.onetrust.otpublishers.headless.UI.mobiledatautils.c cVar) {
        this.f = context;
        this.h = jSONArray;
        this.i = str;
        this.j = yVar;
        this.a = oTConfiguration;
        this.b = str2;
        this.c = i;
        this.d = yVar2;
        this.e = str3;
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
        a aVar = (a) viewHolder;
        aVar.setIsRecyclable(false);
        try {
            if (i == this.h.length() + 2) {
                aVar.a.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.d.setVisibility(8);
                this.g.a(aVar.f, this.a);
                return;
            }
            if (i > 1) {
                if (i == 2) {
                    aVar.c.setVisibility(8);
                }
                aVar.b.setVisibility(0);
                new com.onetrust.otpublishers.headless.UI.Helper.f().a(this.f, aVar.a, this.h.getString(i - 2));
                aVar.a.setTextColor(Color.parseColor(this.i));
                if (this.j != null) {
                    a(aVar);
                    return;
                }
                return;
            }
            if (i == 0) {
                aVar.a.setVisibility(8);
                aVar.e.setVisibility(8);
                aVar.f.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.e)) {
                    textView = aVar.d;
                    textView.setVisibility(8);
                    return;
                }
                aVar.d.setVisibility(0);
                new com.onetrust.otpublishers.headless.UI.Helper.f().a(this.f, aVar.d, this.e);
                aVar.d.setTextColor(Color.parseColor(this.i));
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.d.g.a;
                TextView textView3 = aVar.d;
                OTConfiguration oTConfiguration = this.a;
                String str = iVar.d;
                if (com.onetrust.otpublishers.headless.Internal.b.c(str) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str)) == null) {
                    int style = iVar.c;
                    if (style == -1 && (typeface2 = textView3.getTypeface()) != null) {
                        style = typeface2.getStyle();
                    }
                    textView3.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar.a) ? Typeface.create(iVar.a, style) : Typeface.create(textView3.getTypeface(), style));
                } else {
                    textView3.setTypeface(otTypeFaceMap2);
                }
                b0 b0Var2 = this.d.g;
                TextView textView4 = aVar.d;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.b)) {
                    textView4.setTextAlignment(Integer.parseInt(b0Var2.b));
                }
                b0Var = this.d.g;
                textView2 = aVar.d;
                a(b0Var, textView2);
            }
            if (i == 1) {
                aVar.a.setVisibility(8);
                aVar.d.setVisibility(8);
                aVar.f.setVisibility(8);
                if (com.onetrust.otpublishers.headless.Internal.b.c(this.b)) {
                    textView = aVar.e;
                    textView.setVisibility(8);
                    return;
                }
                aVar.e.setVisibility(0);
                aVar.e.setText(this.b);
                aVar.e.setTextColor(this.c);
                ViewCompat.setAccessibilityHeading(aVar.e, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.d.f.a;
                TextView textView5 = aVar.e;
                OTConfiguration oTConfiguration2 = this.a;
                String str2 = iVar2.d;
                if (com.onetrust.otpublishers.headless.Internal.b.c(str2) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str2)) == null) {
                    int style2 = iVar2.c;
                    if (style2 == -1 && (typeface = textView5.getTypeface()) != null) {
                        style2 = typeface.getStyle();
                    }
                    textView5.setTypeface(!com.onetrust.otpublishers.headless.Internal.b.c(iVar2.a) ? Typeface.create(iVar2.a, style2) : Typeface.create(textView5.getTypeface(), style2));
                } else {
                    textView5.setTypeface(otTypeFaceMap);
                }
                b0 b0Var3 = this.d.f;
                TextView textView6 = aVar.e;
                if (!com.onetrust.otpublishers.headless.Internal.b.c(b0Var3.b)) {
                    textView6.setTextAlignment(Integer.parseInt(b0Var3.b));
                }
                b0Var = this.d.f;
                textView2 = aVar.e;
                a(b0Var, textView2);
            }
        } catch (Exception e) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_iab_illustration_details_purpose_item, viewGroup, false));
    }

    public final void a(a aVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        a(this.j.g, aVar.a);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.j.g.b)) {
            aVar.a.setTextAlignment(Integer.parseInt(this.j.g.b));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.j.g.a;
        TextView textView = aVar.a;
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
