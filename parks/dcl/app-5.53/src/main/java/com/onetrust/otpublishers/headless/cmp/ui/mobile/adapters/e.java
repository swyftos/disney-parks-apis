package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class e extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final JSONArray a;
    public final String b;
    public final z c;
    public final OTConfiguration d;
    public final String e;
    public final JSONObject f;
    public final String g;

    public static final class a {
        public static final void a(TextView textView, String str) {
            int i = e.$r8$clinit;
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
            for (Drawable drawable : compoundDrawablesRelative) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str), PorterDuff.Mode.SRC_IN));
                }
            }
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.vd_purpose_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
        }

        public final TextView a() {
            return this.a;
        }
    }

    public e(JSONArray jSONArray, String str, z zVar, OTConfiguration oTConfiguration, JSONObject jSONObject, String str2) {
        Intrinsics.checkNotNullParameter(jSONArray, "jsonArray");
        Intrinsics.checkNotNullParameter(str, OTUXParamsKeys.OT_UX_TEXT_COLOR);
        Intrinsics.checkNotNullParameter(OTVendorListMode.IAB, "vendorMode");
        this.a = jSONArray;
        this.b = str;
        this.c = zVar;
        this.d = oTConfiguration;
        this.e = OTVendorListMode.IAB;
        this.f = jSONObject;
        this.g = str2;
    }

    public final String a(b bVar, String str) throws JSONException {
        String string = this.a.getJSONObject(bVar.getAdapterPosition()).getString(str);
        if (this.f != null) {
            String strOptString = this.f.optString(this.a.getJSONObject(bVar.getAdapterPosition()).getString(DistributedTracing.NR_ID_ATTRIBUTE));
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                Intrinsics.checkNotNull(strOptString);
                if (Integer.parseInt(strOptString) >= 0) {
                    string = string + " (" + strOptString + " " + this.g + ")";
                }
            }
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final void b(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        bVar.setIsRecyclable(false);
        try {
            bVar.a().setText(a(bVar, StringsKt.equals(OTVendorListMode.GENERAL, this.e, true) ? "Name" : "name"));
            bVar.a().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, this.b));
            a.a(bVar.a(), this.b);
            if (this.c != null) {
                a(bVar);
            }
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        b((b) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_vendor_details_purpose_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void a(b bVar) {
        C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar;
        Typeface otTypeFaceMap;
        C c2;
        String str;
        C c3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar2;
        String str2;
        z zVar = this.c;
        if (zVar != null && (c3 = zVar.g) != null && (iVar2 = c3.a) != null && (str2 = iVar2.b) != null && !com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            bVar.a.setTextSize(Float.parseFloat(str2));
        }
        z zVar2 = this.c;
        if (zVar2 != null && (c2 = zVar2.g) != null && (str = c2.b) != null && !com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.a, str);
        }
        z zVar3 = this.c;
        if (zVar3 == null || (c = zVar3.g) == null || (iVar = c.a) == null) {
            return;
        }
        TextView textView = bVar.a;
        OTConfiguration oTConfiguration = this.d;
        String str3 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
        }
    }
}
