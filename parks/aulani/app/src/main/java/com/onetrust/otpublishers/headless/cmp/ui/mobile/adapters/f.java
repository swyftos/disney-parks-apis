package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.UI.adapter.o;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int f = 0;
    public final JSONObject a;
    public final OTConfiguration b;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;
    public final z d;
    public final JSONObject e;

    public static final class a {
        public static final void a(b bVar, z zVar) {
            int i = f.f;
            String str = zVar.g.b;
            n.a(bVar.b, str);
            n.a(bVar.f, str);
            n.a(bVar.e, str);
            n.a(bVar.g, str);
            n.a(bVar.d, str);
            n.a(bVar.i, str);
            n.a(bVar.c, str);
            n.a(bVar.h, str);
            n.a(bVar.a, str);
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
            View viewFindViewById = view.findViewById(R.id.disclosure_purpose_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.disclosure_id_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.disclosure_ls_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.disclosure_domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.disclosure_type_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.disclosure_id_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.disclosure_type_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.disclosure_ls_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.h = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.disclosure_domain_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.i = (TextView) viewFindViewById9;
            RecyclerView recyclerViewFindViewById = view.findViewById(R.id.disclosure_purpose_listview);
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

    public f(JSONObject jSONObject, z zVar, JSONObject jSONObject2, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "disclosureObj");
        Intrinsics.checkNotNullParameter(zVar, "detailsUIProperty");
        Intrinsics.checkNotNullParameter(jSONObject2, "finalTranslatedPurposeArray");
        this.a = jSONObject;
        this.b = oTConfiguration;
        this.c = cVar;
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
            String str2 = (com.onetrust.otpublishers.headless.Internal.d.d(c.c) || (str = c.c) == null) ? "" : str;
            Intrinsics.checkNotNull(str2);
            bVar.j.setAdapter(new o(jSONArray2, str2, this.d, this.b, null, null));
        }
        bVar.j.setLayoutManager(new LinearLayoutManager(bVar.j.getContext()));
    }

    public final int getItemCount() {
        try {
            return this.a.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.a("OneTrust", 6, "Error on populating disclosures");
            return 0;
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_vendor_disclosure_item, viewGroup, false);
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
                if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObjectOptJSONObject.optString("identifier"))) {
                    bVar.d().setText(jSONObjectOptJSONObject.optString("identifier"));
                } else if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObjectOptJSONObject.optString("name"))) {
                    bVar.d().setVisibility(8);
                    bVar.c().setVisibility(8);
                } else {
                    bVar.d().setText(jSONObjectOptJSONObject.optString("name"));
                }
                bVar.h().setText(this.c.v());
                if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObjectOptJSONObject.optString("type"))) {
                    bVar.i().setVisibility(8);
                    bVar.h().setVisibility(8);
                } else {
                    bVar.i().setText(jSONObjectOptJSONObject.optString("type"));
                }
                bVar.a().setText(this.c.t());
                if (jSONObjectOptJSONObject.has("domain")) {
                    bVar.b().setText(jSONObjectOptJSONObject.optString("domain"));
                } else {
                    bVar.a().setVisibility(8);
                    bVar.b().setVisibility(8);
                }
                bVar.e().setText(this.c.q());
                bVar.f().setText(com.onetrust.otpublishers.headless.cmp.g.a(jSONObjectOptJSONObject.optLong("maxAgeSeconds"), this.c));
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
                if (!com.onetrust.otpublishers.headless.Internal.d.d(cD.c()) && (strC = cD.c()) != null) {
                    str = strC;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(this.d.d().a().a()) && (strA = this.d.d().a().a()) != null) {
                    float f2 = Float.parseFloat(strA);
                    bVar.c().setTextSize(f2);
                    bVar.d().setTextSize(f2);
                    bVar.h().setTextSize(f2);
                    bVar.i().setTextSize(f2);
                    bVar.a().setTextSize(f2);
                    bVar.b().setTextSize(f2);
                    bVar.e().setTextSize(f2);
                    bVar.f().setTextSize(f2);
                    bVar.g().setTextSize(f2);
                }
                a.a(bVar, this.d);
                i iVarA = this.d.d().a();
                Intrinsics.checkNotNullExpressionValue(iVarA, "getFontProperty(...)");
                n.a(bVar.c(), iVarA, this.b);
                n.a(bVar.d(), iVarA, this.b);
                n.a(bVar.h(), iVarA, this.b);
                n.a(bVar.i(), iVarA, this.b);
                n.a(bVar.a(), iVarA, this.b);
                n.a(bVar.b(), iVarA, this.b);
                n.a(bVar.e(), iVarA, this.b);
                n.a(bVar.f(), iVarA, this.b);
                n.a(bVar.g(), iVarA, this.b);
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                return;
            }
            bVar.c().setTextColor(Color.parseColor(str));
            bVar.d().setTextColor(Color.parseColor(str));
            bVar.h().setTextColor(Color.parseColor(str));
            bVar.i().setTextColor(Color.parseColor(str));
            bVar.a().setTextColor(Color.parseColor(str));
            bVar.b().setTextColor(Color.parseColor(str));
            bVar.e().setTextColor(Color.parseColor(str));
            bVar.f().setTextColor(Color.parseColor(str));
            bVar.g().setTextColor(Color.parseColor(str));
        } catch (Exception e) {
            OTLogger.c("OneTrust", "Error while applying styles to Vendor disclosures, err : " + e.getMessage());
        }
    }
}
