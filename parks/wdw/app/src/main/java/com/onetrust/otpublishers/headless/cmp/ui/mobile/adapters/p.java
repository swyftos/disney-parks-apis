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
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import com.onetrust.otpublishers.headless.UI.adapter.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends RecyclerView.h<b> {
    public static final /* synthetic */ int f = 0;

    @NotNull
    public final JSONObject a;

    @Nullable
    public final OTConfiguration b;

    @Nullable
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;

    @Nullable
    public final e0 d;

    @NotNull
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

    public static final class b extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final TextView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final TextView d;

        @NotNull
        public final TextView e;

        @NotNull
        public final TextView f;

        @NotNull
        public final TextView g;

        @NotNull
        public final TextView h;

        @NotNull
        public final TextView i;

        @NotNull
        public final RecyclerView j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.disclosure_purpose_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.disclosure_id_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.disclosure_ls_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.disclosure_domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(mi0.d.disclosure_type_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(mi0.d.disclosure_id_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(mi0.d.disclosure_type_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(mi0.d.disclosure_ls_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.h = (TextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(mi0.d.disclosure_domain_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.i = (TextView) viewFindViewById9;
            RecyclerView recyclerViewFindViewById = view.findViewById(mi0.d.disclosure_purpose_listview);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.j = recyclerViewFindViewById;
        }

        @NotNull
        public final TextView c() {
            return this.d;
        }

        @NotNull
        public final TextView d() {
            return this.i;
        }

        @NotNull
        public final TextView e() {
            return this.b;
        }

        @NotNull
        public final TextView f() {
            return this.f;
        }

        @NotNull
        public final TextView g() {
            return this.c;
        }

        @NotNull
        public final TextView h() {
            return this.h;
        }

        @NotNull
        public final TextView i() {
            return this.a;
        }

        @NotNull
        public final TextView j() {
            return this.e;
        }

        @NotNull
        public final TextView k() {
            return this.g;
        }
    }

    public p(@NotNull JSONObject jSONObject, @NotNull e0 e0Var, @NotNull JSONObject jSONObject2, @Nullable OTConfiguration oTConfiguration, @Nullable com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar) {
        Intrinsics.checkNotNullParameter(jSONObject, "disclosureObj");
        Intrinsics.checkNotNullParameter(e0Var, "detailsUIProperty");
        Intrinsics.checkNotNullParameter(jSONObject2, "finalTranslatedPurposeArray");
        this.a = jSONObject;
        this.b = oTConfiguration;
        this.c = cVar;
        this.d = e0Var;
        this.e = jSONObject2;
    }

    public final void b0(b bVar) {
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
                    bVar.e().setTextSize(f2);
                    bVar.f().setTextSize(f2);
                    bVar.j().setTextSize(f2);
                    bVar.k().setTextSize(f2);
                    bVar.c().setTextSize(f2);
                    bVar.d().setTextSize(f2);
                    bVar.g().setTextSize(f2);
                    bVar.h().setTextSize(f2);
                    bVar.i().setTextSize(f2);
                }
                a.a(bVar, this.d);
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVarA = this.d.d().a();
                Intrinsics.checkNotNullExpressionValue(nVarA, "getFontProperty(...)");
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.e(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.f(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.j(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.k(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.c(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.d(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.g(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.h(), nVarA, this.b);
                com.onetrust.otpublishers.headless.UI.Helper.m.r(bVar.i(), nVarA, this.b);
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                return;
            }
            bVar.e().setTextColor(Color.parseColor(str));
            bVar.f().setTextColor(Color.parseColor(str));
            bVar.j().setTextColor(Color.parseColor(str));
            bVar.k().setTextColor(Color.parseColor(str));
            bVar.c().setTextColor(Color.parseColor(str));
            bVar.d().setTextColor(Color.parseColor(str));
            bVar.g().setTextColor(Color.parseColor(str));
            bVar.h().setTextColor(Color.parseColor(str));
            bVar.i().setTextColor(Color.parseColor(str));
        } catch (Exception e) {
            OTLogger.g("OneTrust", "Error while applying styles to Vendor disclosures, err : " + e.getMessage());
        }
    }

    public final void c0(b bVar, JSONArray jSONArray) {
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

    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        try {
            JSONArray jSONArray = this.a.getJSONArray("disclosures");
            if (this.c != null) {
                b0(bVar);
                bVar.e().setText(this.c.t());
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObjectOptJSONObject)) {
                    bVar.f().setVisibility(8);
                    bVar.e().setVisibility(8);
                    bVar.k().setVisibility(8);
                    bVar.j().setVisibility(8);
                    bVar.c().setVisibility(8);
                    bVar.d().setVisibility(8);
                    bVar.h().setVisibility(8);
                    bVar.g().setVisibility(8);
                    return;
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject.optString("identifier"))) {
                    bVar.f().setText(jSONObjectOptJSONObject.optString("identifier"));
                } else if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject.optString("name"))) {
                    bVar.f().setVisibility(8);
                    bVar.e().setVisibility(8);
                } else {
                    bVar.f().setText(jSONObjectOptJSONObject.optString("name"));
                }
                bVar.j().setText(this.c.u());
                if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObjectOptJSONObject.optString("type"))) {
                    bVar.k().setVisibility(8);
                    bVar.j().setVisibility(8);
                } else {
                    bVar.k().setText(jSONObjectOptJSONObject.optString("type"));
                }
                bVar.c().setText(this.c.s());
                if (jSONObjectOptJSONObject.has("domain")) {
                    bVar.d().setText(jSONObjectOptJSONObject.optString("domain"));
                } else {
                    bVar.c().setVisibility(8);
                    bVar.d().setVisibility(8);
                }
                bVar.g().setText(this.c.p());
                bVar.h().setText(com.onetrust.otpublishers.headless.cmp.h.b(jSONObjectOptJSONObject.optLong("maxAgeSeconds"), this.c));
                bVar.i().setText(this.c.v());
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("purposes");
                if (jSONArrayOptJSONArray != null) {
                    c0(bVar, jSONArrayOptJSONArray);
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

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_vendor_disclosure_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}
