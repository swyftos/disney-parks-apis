package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import com.onetrust.otpublishers.headless.UI.adapter.j0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class p extends RecyclerView.h<b> {
    public static final /* synthetic */ int f = 0;
    public final JSONObject a;
    public final OTConfiguration b;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;
    public final e0 d;
    public final JSONObject e;

    public static final class a {
        public static final void a(b bVar, e0 e0Var) {
            int i = p.f;
            String str = e0Var.g.b;
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.b, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.f, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.e, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.g, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.d, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.i, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.c, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.h, str);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(bVar.a, str);
        }
    }

    public static final class b extends RecyclerView.f0 {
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
            View viewFindViewById = view.findViewById(nh0.d.t1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.n1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.q1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(nh0.d.k1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(nh0.d.w1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(nh0.d.p1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(nh0.d.y1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(nh0.d.s1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.h = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(nh0.d.m1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.i = (TextView) viewFindViewById9;
            RecyclerView recyclerViewFindViewById = view.findViewById(nh0.d.u1);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.j = recyclerViewFindViewById;
        }

        public final TextView f() {
            return this.d;
        }

        public final TextView g() {
            return this.i;
        }

        public final TextView h() {
            return this.b;
        }

        public final TextView i() {
            return this.f;
        }

        public final TextView j() {
            return this.c;
        }

        public final TextView k() {
            return this.h;
        }

        public final TextView l() {
            return this.a;
        }

        public final TextView m() {
            return this.e;
        }

        public final TextView n() {
            return this.g;
        }
    }

    public p(JSONObject jSONObject, e0 e0Var, JSONObject jSONObject2, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "disclosureObj");
        Intrinsics.checkNotNullParameter(e0Var, "detailsUIProperty");
        Intrinsics.checkNotNullParameter(jSONObject2, "finalTranslatedPurposeArray");
        this.a = jSONObject;
        this.b = oTConfiguration;
        this.c = cVar;
        this.d = e0Var;
        this.e = jSONObject2;
    }

    public final void I(b bVar) {
        String strB;
        String strE;
        try {
            String str = "";
            e0 e0Var = this.d;
            if (e0Var != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = e0Var.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getDetailsSummaryDescriptionTextProperty(...)");
                if (!com.onetrust.otpublishers.headless.Internal.d.v(cVarD.e()) && (strE = cVarD.e()) != null) {
                    str = strE;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(this.d.d().a().b()) && (strB = this.d.d().a().b()) != null) {
                    float f2 = Float.parseFloat(strB);
                    bVar.h().setTextSize(f2);
                    bVar.i().setTextSize(f2);
                    bVar.m().setTextSize(f2);
                    bVar.n().setTextSize(f2);
                    bVar.f().setTextSize(f2);
                    bVar.g().setTextSize(f2);
                    bVar.j().setTextSize(f2);
                    bVar.k().setTextSize(f2);
                    bVar.l().setTextSize(f2);
                }
                a.a(bVar, this.d);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = this.d.d().a();
                Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.h(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.i(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.m(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.n(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.f(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.g(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.j(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.k(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.l(), nVarA, this.b);
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                return;
            }
            bVar.h().setTextColor(Color.parseColor(str));
            bVar.i().setTextColor(Color.parseColor(str));
            bVar.m().setTextColor(Color.parseColor(str));
            bVar.n().setTextColor(Color.parseColor(str));
            bVar.f().setTextColor(Color.parseColor(str));
            bVar.g().setTextColor(Color.parseColor(str));
            bVar.j().setTextColor(Color.parseColor(str));
            bVar.k().setTextColor(Color.parseColor(str));
            bVar.l().setTextColor(Color.parseColor(str));
        } catch (Exception e) {
            OTLogger.g("OneTrust", "Error while applying styles to Vendor disclosures, err : " + e.getMessage());
        }
    }

    public final void J(b bVar, JSONArray jSONArray) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        String str;
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray) || com.onetrust.otpublishers.headless.Internal.a.d(this.e)) {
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
        e0 e0Var = this.d;
        if (e0Var != null && (cVar = e0Var.g) != null) {
            String str2 = (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c) || (str = cVar.c) == null) ? "" : str;
            Intrinsics.checkNotNull(str2);
            bVar.j.setAdapter(new j0(jSONArray2, str2, this.d, this.b, null, null));
        }
        RecyclerView recyclerView = bVar.j;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        try {
            JSONArray jSONArray = this.a.getJSONArray("disclosures");
            if (this.c != null) {
                I(bVar);
                bVar.h().setText(this.c.t());
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                    bVar.i().setVisibility(8);
                    bVar.h().setVisibility(8);
                    bVar.n().setVisibility(8);
                    bVar.m().setVisibility(8);
                    bVar.f().setVisibility(8);
                    bVar.g().setVisibility(8);
                    bVar.k().setVisibility(8);
                    bVar.j().setVisibility(8);
                    return;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject.optString("identifier"))) {
                    bVar.i().setText(jSONObjectOptJSONObject.optString("identifier"));
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject.optString("name"))) {
                    bVar.i().setVisibility(8);
                    bVar.h().setVisibility(8);
                } else {
                    bVar.i().setText(jSONObjectOptJSONObject.optString("name"));
                }
                bVar.m().setText(this.c.u());
                if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE))) {
                    bVar.n().setVisibility(8);
                    bVar.m().setVisibility(8);
                } else {
                    bVar.n().setText(jSONObjectOptJSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE));
                }
                bVar.f().setText(this.c.s());
                if (jSONObjectOptJSONObject.has("domain")) {
                    bVar.g().setText(jSONObjectOptJSONObject.optString("domain"));
                } else {
                    bVar.f().setVisibility(8);
                    bVar.g().setVisibility(8);
                }
                bVar.j().setText(this.c.p());
                bVar.k().setText(com.onetrust.otpublishers.headless.cmp.h.b(jSONObjectOptJSONObject.optLong("maxAgeSeconds"), this.c));
                bVar.l().setText(this.c.v());
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("purposes");
                if (jSONArrayOptJSONArray != null) {
                    J(bVar, jSONArrayOptJSONArray);
                }
            }
        } catch (Exception e) {
            OTLogger.g("OneTrust", "Error on populating disclosures, err : " + e.getMessage());
        }
    }

    public final int getItemCount() {
        try {
            return this.a.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.a("OneTrust", 6, "Error on populating disclosures");
            return 0;
        }
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.W, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}
