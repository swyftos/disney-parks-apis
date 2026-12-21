package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class f extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final JSONObject a;
    public final OTConfiguration b;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.k c;
    public final z d;
    public final JSONObject e;

    public static final class a {
        public static final void a(b bVar, z zVar) {
            int i = f.$r8$clinit;
            String str = zVar.g.b;
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.b, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.f, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.e, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.g, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.d, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.i, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.c, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.h, str);
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.a, str);
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final TextView f;
        public final TextView g;
        public final TextView h;
        public final TextView i;
        public final RecyclerView j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.disclosure_purpose_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.disclosure_id_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.disclosure_ls_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.disclosure_domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.disclosure_type_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R$id.disclosure_id_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R$id.disclosure_type_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R$id.disclosure_ls_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.h = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R$id.disclosure_domain_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.i = (TextView) viewFindViewById9;
            RecyclerView recyclerViewFindViewById = view.findViewById(R$id.disclosure_purpose_listview);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.j = recyclerViewFindViewById;
        }

        public final TextView a() {
            return this.d;
        }

        public final TextView b() {
            return this.i;
        }

        public final TextView c() {
            return this.b;
        }

        public final TextView d() {
            return this.f;
        }

        public final TextView e() {
            return this.c;
        }

        public final TextView f() {
            return this.h;
        }

        public final TextView g() {
            return this.a;
        }

        public final TextView h() {
            return this.e;
        }

        public final TextView i() {
            return this.g;
        }
    }

    public f(JSONObject jSONObject, z zVar, JSONObject jSONObject2, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "disclosureObj");
        Intrinsics.checkNotNullParameter(zVar, "detailsUIProperty");
        Intrinsics.checkNotNullParameter(jSONObject2, "finalTranslatedPurposeArray");
        this.a = jSONObject;
        this.b = oTConfiguration;
        this.c = kVar;
        this.d = zVar;
        this.e = jSONObject2;
    }

    public final void a(b bVar, JSONArray jSONArray) {
        C c;
        String str;
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) || com.onetrust.otpublishers.headless.Internal.a.a(this.e)) {
            bVar.a.setVisibility(8);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject = this.e;
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (jSONArray.getInt(i) <= 10) {
                jSONArray2.put(jSONObject.getJSONObject(jSONArray.get(i).toString()));
            }
        }
        z zVar = this.d;
        if (zVar != null && (c = zVar.g) != null) {
            String str2 = "";
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c.c) && (str = c.c) != null) {
                str2 = str;
            }
            Intrinsics.checkNotNull(str2);
            bVar.j.setAdapter(new m(jSONArray2, str2, this.d, this.b));
        }
        RecyclerView recyclerView = bVar.j;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    public final int getItemCount() {
        try {
            return this.a.getJSONArray("disclosures").length();
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error on populating disclosures - " + e);
            return 0;
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_vendor_disclosure_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void onBindViewHolder(b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        try {
            JSONArray jSONArray = this.a.getJSONArray("disclosures");
            if (this.c != null) {
                a(bVar);
                bVar.c().setText(this.c.u());
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
                    bVar.d().setVisibility(8);
                    bVar.c().setVisibility(8);
                    bVar.i().setVisibility(8);
                    bVar.h().setVisibility(8);
                    bVar.a().setVisibility(8);
                    bVar.b().setVisibility(8);
                    bVar.f().setVisibility(8);
                    bVar.e().setVisibility(8);
                    return;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.a(jSONObjectOptJSONObject.optString("identifier"))) {
                    bVar.d().setText(jSONObjectOptJSONObject.optString("identifier"));
                } else if (com.onetrust.otpublishers.headless.Internal.d.a(jSONObjectOptJSONObject.optString("name"))) {
                    bVar.d().setVisibility(8);
                    bVar.c().setVisibility(8);
                } else {
                    bVar.d().setText(jSONObjectOptJSONObject.optString("name"));
                }
                bVar.h().setText(this.c.v());
                if (com.onetrust.otpublishers.headless.Internal.d.a(jSONObjectOptJSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE))) {
                    bVar.i().setVisibility(8);
                    bVar.h().setVisibility(8);
                } else {
                    bVar.i().setText(jSONObjectOptJSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE));
                }
                bVar.a().setText(this.c.t());
                if (jSONObjectOptJSONObject.has("domain")) {
                    bVar.b().setText(jSONObjectOptJSONObject.optString("domain"));
                } else {
                    bVar.a().setVisibility(8);
                    bVar.b().setVisibility(8);
                }
                bVar.e().setText(this.c.q());
                bVar.f().setText(com.onetrust.otpublishers.headless.cmp.h.a(jSONObjectOptJSONObject.optLong("maxAgeSeconds"), this.c));
                bVar.g().setText(this.c.w());
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("purposes");
                if (jSONArrayOptJSONArray != null) {
                    a(bVar, jSONArrayOptJSONArray);
                }
            }
        } catch (Exception e) {
            OTLogger.c("OneTrust", "Error on populating disclosures, err : " + e.getMessage());
        }
    }

    public final void a(b bVar) {
        String strA;
        String strC;
        try {
            String str = "";
            z zVar = this.d;
            if (zVar != null) {
                C cD = zVar.d();
                Intrinsics.checkNotNullExpressionValue(cD, "getDetailsSummaryDescriptionTextProperty(...)");
                if (!com.onetrust.otpublishers.headless.Internal.d.a(cD.c()) && (strC = cD.c()) != null) {
                    str = strC;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.a(this.d.d().a().a()) && (strA = this.d.d().a().a()) != null) {
                    float f = Float.parseFloat(strA);
                    bVar.c().setTextSize(f);
                    bVar.d().setTextSize(f);
                    bVar.h().setTextSize(f);
                    bVar.i().setTextSize(f);
                    bVar.a().setTextSize(f);
                    bVar.b().setTextSize(f);
                    bVar.e().setTextSize(f);
                    bVar.f().setTextSize(f);
                    bVar.g().setTextSize(f);
                }
                a.a(bVar, this.d);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVarA = this.d.d().a();
                Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.c(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.d(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.h(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.i(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.a(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.b(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.e(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.f(), iVarA, this.b);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.g(), iVarA, this.b);
            }
            int iA = com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str);
            bVar.c().setTextColor(iA);
            bVar.d().setTextColor(iA);
            bVar.h().setTextColor(iA);
            bVar.i().setTextColor(iA);
            bVar.a().setTextColor(iA);
            bVar.b().setTextColor(iA);
            bVar.e().setTextColor(iA);
            bVar.f().setTextColor(iA);
            bVar.g().setTextColor(iA);
        } catch (Exception e) {
            OTLogger.c("OneTrust", "Error while applying styles to Vendor disclosures, err : " + e.getMessage());
        }
    }
}
