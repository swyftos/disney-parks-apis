package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.q0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.n1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorDetailPurposesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorDetailPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorDetailPurposesAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,522:1\n1#2:523\n*E\n"})
public final class d0 extends RecyclerView.h<RecyclerView.f0> {
    public static final /* synthetic */ int f = 0;
    public final Context a;
    public JSONObject b;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;
    public final n1 d;
    public final String e;

    public static final class a {
        public static final void a(TextView textView, String str, TextView textView2, String str2, LinearLayout linearLayout) {
            int i = d0.f;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                linearLayout.setVisibility(8);
            } else {
                textView.setText(str);
                textView2.setText(str2);
            }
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
        public final LinearLayout k;
        public final LinearLayout l;
        public final LinearLayout m;
        public final LinearLayout n;
        public final LinearLayout o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.n1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.w1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.q1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(nh0.d.k1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(nh0.d.t1);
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
            View viewFindViewById10 = view.findViewById(nh0.d.o1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.k = (LinearLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(nh0.d.x1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.l = (LinearLayout) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(nh0.d.r1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.m = (LinearLayout) viewFindViewById12;
            View viewFindViewById13 = view.findViewById(nh0.d.l1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.n = (LinearLayout) viewFindViewById13;
            View viewFindViewById14 = view.findViewById(nh0.d.v1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.o = (LinearLayout) viewFindViewById14;
        }

        public final TextView f() {
            return this.i;
        }

        public final TextView g() {
            return this.d;
        }

        public final LinearLayout h() {
            return this.n;
        }

        public final TextView i() {
            return this.f;
        }

        public final TextView j() {
            return this.a;
        }

        public final LinearLayout k() {
            return this.k;
        }

        public final TextView l() {
            return this.h;
        }

        public final TextView m() {
            return this.c;
        }

        public final LinearLayout n() {
            return this.m;
        }

        public final RecyclerView o() {
            return this.j;
        }

        public final TextView p() {
            return this.e;
        }

        public final LinearLayout q() {
            return this.o;
        }

        public final TextView r() {
            return this.g;
        }

        public final TextView s() {
            return this.b;
        }

        public final LinearLayout t() {
            return this.l;
        }
    }

    public static final class c extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.z1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.A1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.h7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(nh0.d.i7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView f() {
            return this.a;
        }

        public final TextView g() {
            return this.b;
        }

        public final TextView h() {
            return this.c;
        }

        public final TextView i() {
            return this.d;
        }
    }

    public static final class d extends RecyclerView.f0 {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.X6);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class e extends RecyclerView.f0 {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.Y6);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class f extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.r0((Object) null);
        }
    }

    public static final class g extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.r0((Object) null);
            jVar.C0(true);
        }
    }

    public static final class h extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.r0((Object) null);
        }
    }

    public static final class i extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.r0((Object) null);
        }
    }

    public d0(JSONObject jSONObject, n1 n1Var, Context context, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "itemList");
        Intrinsics.checkNotNullParameter(n1Var, "itemListener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = jSONObject;
        this.d = n1Var;
        this.a = context;
        this.c = cVar;
        this.e = str;
    }

    public static final boolean N(d0 d0Var, b bVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.B2();
            return true;
        }
        if (bVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.f0) bVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.x2();
        ((RecyclerView.f0) bVar).itemView.setFocusable(false);
        return true;
    }

    public static final boolean O(d0 d0Var, c cVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.B2();
            return true;
        }
        if (cVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.f0) cVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.x2();
        ((RecyclerView.f0) cVar).itemView.setFocusable(false);
        return true;
    }

    public static final boolean P(d0 d0Var, d dVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.B2();
            return true;
        }
        if (dVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.f0) dVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.x2();
        ((RecyclerView.f0) dVar).itemView.setFocusable(false);
        return true;
    }

    public static final boolean Q(d0 d0Var, e eVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(eVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.B2();
            return true;
        }
        if (eVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.f0) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.x2();
        ((RecyclerView.f0) eVar).itemView.setFocusable(false);
        return true;
    }

    public final void I(final b bVar, int i2) {
        String strT;
        String strU;
        String strS;
        String strB;
        JSONObject jSONObject = this.b;
        JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString = jSONArrayNames.optString(i2);
        String str = this.e;
        ((RecyclerView.f0) bVar).itemView.setFocusable(true);
        q0.l0(((RecyclerView.f0) bVar).itemView, new h());
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            long jOptLong = jSONObject2.optLong("maxAgeSeconds");
            String strE = new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).e();
            if (com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                bVar.q().setVisibility(8);
            } else {
                JSONObject jSONObject3 = strE != null ? new JSONObject(strE) : null;
                JSONObject jSONObject4 = (jSONObject3 == null || !jSONObject3.has("purposes")) ? null : jSONObject3.getJSONObject("purposes");
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("purposes");
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray) && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject4)) {
                    JSONArray jSONArray = new JSONArray();
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.e(jSONArrayOptJSONArray, jSONArray, jSONObject4);
                    if (str != null && str.length() != 0) {
                        y yVar = new y(this.a, str, jSONArray);
                        TextView textViewP = bVar.p();
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.c;
                        textViewP.setText(cVar != null ? cVar.v() : null);
                        bVar.p().setTextColor(Color.parseColor(str));
                        bVar.o().setLayoutManager(new LinearLayoutManager(bVar.o().getContext()));
                        bVar.o().setAdapter(yVar);
                    }
                }
            }
            TextView textViewJ = bVar.j();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c;
            String str2 = "";
            if (cVar2 == null || (strT = cVar2.t()) == null) {
                strT = "";
            }
            TextView textViewI = bVar.i();
            String strB2 = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.b(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strB2, "getDisclosureIdValue(...)");
            a.a(textViewJ, strT, textViewI, strB2, bVar.k());
            TextView textViewS = bVar.s();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c;
            if (cVar3 == null || (strU = cVar3.u()) == null) {
                strU = "";
            }
            TextView textViewR = bVar.r();
            String strOptString2 = jSONObject2.optString(AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            a.a(textViewS, strU, textViewR, strOptString2, bVar.t());
            TextView textViewG = bVar.g();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.c;
            if (cVar4 == null || (strS = cVar4.s()) == null) {
                strS = "";
            }
            TextView textViewF = bVar.f();
            String strOptString3 = jSONObject2.optString("domain");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            a.a(textViewG, strS, textViewF, strOptString3, bVar.h());
            TextView textViewM = bVar.m();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.c;
            String str3 = (cVar5 != null ? cVar5.p() : null) + " :";
            TextView textViewL = bVar.l();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = this.c;
            if (cVar6 != null && (strB = com.onetrust.otpublishers.headless.cmp.h.b(jOptLong, cVar6)) != null) {
                str2 = strB;
            }
            a.a(textViewM, str3, textViewL, str2, bVar.n());
            bVar.p().setTextColor(Color.parseColor(str));
            bVar.j().setTextColor(Color.parseColor(str));
            bVar.g().setTextColor(Color.parseColor(str));
            bVar.m().setTextColor(Color.parseColor(str));
            bVar.s().setTextColor(Color.parseColor(str));
            bVar.i().setTextColor(Color.parseColor(str));
            bVar.f().setTextColor(Color.parseColor(str));
            bVar.l().setTextColor(Color.parseColor(str));
            bVar.r().setTextColor(Color.parseColor(str));
            ((RecyclerView.f0) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return d0.N(this.a, bVar, view, i3, keyEvent);
                }
            });
        } catch (JSONException e2) {
            OTLogger.g("OneTrust", "exception thrown while populating disclosure items, err : " + e2);
        }
    }

    public final void J(final c cVar, int i2) {
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONArrayNames.optString(i2));
            q0.l0(((RecyclerView.f0) cVar).itemView, new f());
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                if (!jSONObject2.has("domain") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("domain"))) {
                    cVar.f().setVisibility(8);
                    cVar.g().setVisibility(8);
                } else {
                    TextView textViewF = cVar.f();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c;
                    String str = (cVar2 != null ? cVar2.s() : null) + " :";
                    String str2 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                        textViewF.setText(str);
                    }
                    textViewF.setTextColor(Color.parseColor(str2));
                    TextView textViewG = cVar.g();
                    String strOptString = jSONObject2.optString("domain");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String str3 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                        textViewG.setText(strOptString);
                    }
                    textViewG.setTextColor(Color.parseColor(str3));
                }
                if (!jSONObject2.has("use") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("use"))) {
                    cVar.h().setVisibility(8);
                    cVar.i().setVisibility(8);
                } else {
                    TextView textViewH = cVar.h();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c;
                    String str4 = (cVar3 != null ? cVar3.g() : null) + " :";
                    String str5 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                        textViewH.setText(str4);
                    }
                    textViewH.setTextColor(Color.parseColor(str5));
                    TextView textViewI = cVar.i();
                    String strOptString2 = jSONObject2.optString("use");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String str6 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        textViewI.setText(strOptString2);
                    }
                    textViewI.setTextColor(Color.parseColor(str6));
                }
            }
            ((RecyclerView.f0) cVar).itemView.setFocusable(true);
            ((RecyclerView.f0) cVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.z
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return d0.O(this.a, cVar, view, i3, keyEvent);
                }
            });
        } catch (Exception e2) {
            OTLogger.g("OneTrust", "Error on populating disclosures, err : " + e2.getMessage());
        }
    }

    public final void K(final d dVar, int i2) {
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        dVar.a.setText(jSONArrayNames.optString(i2));
        q0.l0(((RecyclerView.f0) dVar).itemView, new i());
        String str = this.e;
        if (str != null && str.length() != 0) {
            dVar.a.setTextColor(Color.parseColor(this.e));
        }
        String str2 = this.e;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.j.d(dVar.a, str2);
            }
        }
        ((RecyclerView.f0) dVar).itemView.setFocusable(true);
        ((RecyclerView.f0) dVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return d0.P(this.a, dVar, view, i3, keyEvent);
            }
        });
    }

    public final void L(final e eVar, int i2) {
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.a.setText(jSONArrayNames.optString(i2));
        q0.l0(((RecyclerView.f0) eVar).itemView, new g());
        eVar.a.setTextColor(Color.parseColor(this.e));
        ((RecyclerView.f0) eVar).itemView.setFocusable(true);
        ((RecyclerView.f0) eVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return d0.Q(this.a, eVar, view, i3, keyEvent);
            }
        });
    }

    public final void M(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        this.b = jSONObject;
    }

    public final int getItemCount() {
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    public final int getItemViewType(int i2) {
        try {
            JSONObject jSONObject = this.b;
            JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
            if (jSONArrayNames == null) {
                return 0;
            }
            JSONObject jSONObject2 = this.b;
            if (jSONObject2 != null) {
                return jSONObject2.getInt(jSONArrayNames.get(i2).toString());
            }
            return -1;
        } catch (Exception e2) {
            OTLogger.g("OneTrust", "error while getting view type " + e2.getMessage());
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.f0 f0Var, int i2) {
        Intrinsics.checkNotNullParameter(f0Var, "holder");
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            f0Var.itemView.setNextFocusRightId(nh0.d.U5);
            f0Var.itemView.setNextFocusLeftId(nh0.d.X7);
            if (f0Var.getAdapterPosition() == getItemCount() - 1) {
                View view = f0Var.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = f0Var.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
        int itemViewType = f0Var.getItemViewType();
        if (itemViewType == 1) {
            L((e) f0Var, i2);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                I((b) f0Var, i2);
                return;
            } else if (itemViewType == 4) {
                J((c) f0Var, i2);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        K((d) f0Var, i2);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i2 == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.M, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate);
            return new e(viewInflate);
        }
        if (i2 == 2) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.L, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new d(viewInflate2);
        }
        if (i2 == 3) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.O, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new b(viewInflate3);
        }
        if (i2 == 4) {
            View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.P, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new c(viewInflate4);
        }
        if (i2 != 5) {
            throw new RuntimeException("Invalid view type found");
        }
        View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.N, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate5);
        return new d(viewInflate5);
    }
}
