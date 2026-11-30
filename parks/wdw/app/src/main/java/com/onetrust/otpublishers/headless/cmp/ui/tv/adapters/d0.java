package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.n1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorDetailPurposesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorDetailPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorDetailPurposesAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,522:1\n1#2:523\n*E\n"})
public final class d0 extends RecyclerView.h<RecyclerView.g0> {
    public static final /* synthetic */ int f = 0;

    @NotNull
    public final Context a;

    @Nullable
    public JSONObject b;

    @Nullable
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c;

    @NotNull
    public final n1 d;

    @Nullable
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

        @NotNull
        public final LinearLayout k;

        @NotNull
        public final LinearLayout l;

        @NotNull
        public final LinearLayout m;

        @NotNull
        public final LinearLayout n;

        @NotNull
        public final LinearLayout o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.disclosure_id_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.disclosure_type_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.disclosure_ls_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.disclosure_domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(mi0.d.disclosure_purpose_label);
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
            View viewFindViewById10 = view.findViewById(mi0.d.disclosure_id_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.k = (LinearLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(mi0.d.disclosure_type_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.l = (LinearLayout) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(mi0.d.disclosure_ls_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.m = (LinearLayout) viewFindViewById12;
            View viewFindViewById13 = view.findViewById(mi0.d.disclosure_domain_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.n = (LinearLayout) viewFindViewById13;
            View viewFindViewById14 = view.findViewById(mi0.d.disclosure_purpose_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.o = (LinearLayout) viewFindViewById14;
        }

        @NotNull
        public final TextView c() {
            return this.i;
        }

        @NotNull
        public final TextView d() {
            return this.d;
        }

        @NotNull
        public final LinearLayout e() {
            return this.n;
        }

        @NotNull
        public final TextView f() {
            return this.f;
        }

        @NotNull
        public final TextView g() {
            return this.a;
        }

        @NotNull
        public final LinearLayout h() {
            return this.k;
        }

        @NotNull
        public final TextView i() {
            return this.h;
        }

        @NotNull
        public final TextView j() {
            return this.c;
        }

        @NotNull
        public final LinearLayout k() {
            return this.m;
        }

        @NotNull
        public final RecyclerView l() {
            return this.j;
        }

        @NotNull
        public final TextView m() {
            return this.e;
        }

        @NotNull
        public final LinearLayout n() {
            return this.o;
        }

        @NotNull
        public final TextView o() {
            return this.g;
        }

        @NotNull
        public final TextView p() {
            return this.b;
        }

        @NotNull
        public final LinearLayout q() {
            return this.l;
        }
    }

    public static final class c extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final TextView b;

        @NotNull
        public final TextView c;

        @NotNull
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.domain_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.used_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.used_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        @NotNull
        public final TextView c() {
            return this.a;
        }

        @NotNull
        public final TextView d() {
            return this.b;
        }

        @NotNull
        public final TextView e() {
            return this.c;
        }

        @NotNull
        public final TextView f() {
            return this.d;
        }
    }

    public static final class d extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_vd_purpose_item);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class e extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_vd_purpose_title);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class f extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
        }
    }

    public static final class g extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
            jVar.E0(true);
        }
    }

    public static final class h extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
        }
    }

    public static final class i extends androidx.core.view.a {
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull y4.j jVar) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(jVar, "info");
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            jVar.t0((Object) null);
        }
    }

    public d0(@NotNull JSONObject jSONObject, @NotNull n1 n1Var, @NotNull Context context, @Nullable com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, @Nullable String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "itemList");
        Intrinsics.checkNotNullParameter(n1Var, "itemListener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = jSONObject;
        this.d = n1Var;
        this.a = context;
        this.c = cVar;
        this.e = str;
    }

    public static final boolean g0(d0 d0Var, b bVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.v0();
            return true;
        }
        if (bVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.g0) bVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.r0();
        ((RecyclerView.g0) bVar).itemView.setFocusable(false);
        return true;
    }

    public static final boolean h0(d0 d0Var, c cVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.v0();
            return true;
        }
        if (cVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.g0) cVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.r0();
        ((RecyclerView.g0) cVar).itemView.setFocusable(false);
        return true;
    }

    public static final boolean i0(d0 d0Var, d dVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.v0();
            return true;
        }
        if (dVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.g0) dVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.r0();
        ((RecyclerView.g0) dVar).itemView.setFocusable(false);
        return true;
    }

    public static final boolean j0(d0 d0Var, e eVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(d0Var, "this$0");
        Intrinsics.checkNotNullParameter(eVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            d0Var.d.v0();
            return true;
        }
        if (eVar.getAdapterPosition() == d0Var.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
            ((RecyclerView.g0) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
            return false;
        }
        d0Var.d.r0();
        ((RecyclerView.g0) eVar).itemView.setFocusable(false);
        return true;
    }

    public final void b0(final b bVar, int i2) {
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
        ((RecyclerView.g0) bVar).itemView.setFocusable(true);
        r0.n0(((RecyclerView.g0) bVar).itemView, new h());
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            long jOptLong = jSONObject2.optLong("maxAgeSeconds");
            String strE = new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).e();
            if (com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                bVar.n().setVisibility(8);
            } else {
                JSONObject jSONObject3 = strE != null ? new JSONObject(strE) : null;
                JSONObject jSONObject4 = (jSONObject3 == null || !jSONObject3.has("purposes")) ? null : jSONObject3.getJSONObject("purposes");
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("purposes");
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray) && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject4)) {
                    JSONArray jSONArray = new JSONArray();
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.e(jSONArrayOptJSONArray, jSONArray, jSONObject4);
                    if (str != null && str.length() != 0) {
                        y yVar = new y(this.a, str, jSONArray);
                        TextView textViewM = bVar.m();
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.c;
                        textViewM.setText(cVar != null ? cVar.v() : null);
                        bVar.m().setTextColor(Color.parseColor(str));
                        bVar.l().setLayoutManager(new LinearLayoutManager(bVar.l().getContext()));
                        bVar.l().setAdapter(yVar);
                    }
                }
            }
            TextView textViewG = bVar.g();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c;
            String str2 = "";
            if (cVar2 == null || (strT = cVar2.t()) == null) {
                strT = "";
            }
            TextView textViewF = bVar.f();
            String strB2 = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.b(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strB2, "getDisclosureIdValue(...)");
            a.a(textViewG, strT, textViewF, strB2, bVar.h());
            TextView textViewP = bVar.p();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c;
            if (cVar3 == null || (strU = cVar3.u()) == null) {
                strU = "";
            }
            TextView textViewO = bVar.o();
            String strOptString2 = jSONObject2.optString("type");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            a.a(textViewP, strU, textViewO, strOptString2, bVar.q());
            TextView textViewD = bVar.d();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.c;
            if (cVar4 == null || (strS = cVar4.s()) == null) {
                strS = "";
            }
            TextView textViewC = bVar.c();
            String strOptString3 = jSONObject2.optString("domain");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            a.a(textViewD, strS, textViewC, strOptString3, bVar.e());
            TextView textViewJ = bVar.j();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.c;
            String str3 = (cVar5 != null ? cVar5.p() : null) + " :";
            TextView textViewI = bVar.i();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = this.c;
            if (cVar6 != null && (strB = com.onetrust.otpublishers.headless.cmp.h.b(jOptLong, cVar6)) != null) {
                str2 = strB;
            }
            a.a(textViewJ, str3, textViewI, str2, bVar.k());
            bVar.m().setTextColor(Color.parseColor(str));
            bVar.g().setTextColor(Color.parseColor(str));
            bVar.d().setTextColor(Color.parseColor(str));
            bVar.j().setTextColor(Color.parseColor(str));
            bVar.p().setTextColor(Color.parseColor(str));
            bVar.f().setTextColor(Color.parseColor(str));
            bVar.c().setTextColor(Color.parseColor(str));
            bVar.i().setTextColor(Color.parseColor(str));
            bVar.o().setTextColor(Color.parseColor(str));
            ((RecyclerView.g0) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.b0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return d0.g0(this.a, bVar, view, i3, keyEvent);
                }
            });
        } catch (JSONException e2) {
            OTLogger.g("OneTrust", "exception thrown while populating disclosure items, err : " + e2);
        }
    }

    public final void c0(final c cVar, int i2) {
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONArrayNames.optString(i2));
            r0.n0(((RecyclerView.g0) cVar).itemView, new f());
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                if (!jSONObject2.has("domain") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("domain"))) {
                    cVar.c().setVisibility(8);
                    cVar.d().setVisibility(8);
                } else {
                    TextView textViewC = cVar.c();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c;
                    String str = (cVar2 != null ? cVar2.s() : null) + " :";
                    String str2 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                        textViewC.setText(str);
                    }
                    textViewC.setTextColor(Color.parseColor(str2));
                    TextView textViewD = cVar.d();
                    String strOptString = jSONObject2.optString("domain");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String str3 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                        textViewD.setText(strOptString);
                    }
                    textViewD.setTextColor(Color.parseColor(str3));
                }
                if (!jSONObject2.has("use") || com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("use"))) {
                    cVar.e().setVisibility(8);
                    cVar.f().setVisibility(8);
                } else {
                    TextView textViewE = cVar.e();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c;
                    String str4 = (cVar3 != null ? cVar3.g() : null) + " :";
                    String str5 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                        textViewE.setText(str4);
                    }
                    textViewE.setTextColor(Color.parseColor(str5));
                    TextView textViewF = cVar.f();
                    String strOptString2 = jSONObject2.optString("use");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String str6 = this.e;
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                        textViewF.setText(strOptString2);
                    }
                    textViewF.setTextColor(Color.parseColor(str6));
                }
            }
            ((RecyclerView.g0) cVar).itemView.setFocusable(true);
            ((RecyclerView.g0) cVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.z
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return d0.h0(this.a, cVar, view, i3, keyEvent);
                }
            });
        } catch (Exception e2) {
            OTLogger.g("OneTrust", "Error on populating disclosures, err : " + e2.getMessage());
        }
    }

    public final void d0(final d dVar, int i2) {
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        dVar.a.setText(jSONArrayNames.optString(i2));
        r0.n0(((RecyclerView.g0) dVar).itemView, new i());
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
        ((RecyclerView.g0) dVar).itemView.setFocusable(true);
        ((RecyclerView.g0) dVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return d0.i0(this.a, dVar, view, i3, keyEvent);
            }
        });
    }

    public final void e0(final e eVar, int i2) {
        JSONObject jSONObject = this.b;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.a.setText(jSONArrayNames.optString(i2));
        r0.n0(((RecyclerView.g0) eVar).itemView, new g());
        eVar.a.setTextColor(Color.parseColor(this.e));
        ((RecyclerView.g0) eVar).itemView.setFocusable(true);
        ((RecyclerView.g0) eVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return d0.j0(this.a, eVar, view, i3, keyEvent);
            }
        });
    }

    public final void f0(@NotNull JSONObject jSONObject) {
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

    public final void onBindViewHolder(@NotNull RecyclerView.g0 g0Var, int i2) {
        Intrinsics.checkNotNullParameter(g0Var, "holder");
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            g0Var.itemView.setNextFocusRightId(mi0.d.tv_btn_vl_confirm);
            g0Var.itemView.setNextFocusLeftId(mi0.d.vl_focus_redirector);
            if (g0Var.getAdapterPosition() == getItemCount() - 1) {
                View view = g0Var.itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = g0Var.itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
        }
        int itemViewType = g0Var.getItemViewType();
        if (itemViewType == 1) {
            e0((e) g0Var, i2);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                b0((b) g0Var, i2);
                return;
            } else if (itemViewType == 4) {
                c0((c) g0Var, i2);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        d0((d) g0Var, i2);
    }

    @NotNull
    public final RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i2 == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_purpose_title_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate);
            return new e(viewInflate);
        }
        if (i2 == 2) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_purpose_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new d(viewInflate2);
        }
        if (i2 == 3) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_disclosure_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new b(viewInflate3);
        }
        if (i2 == 4) {
            View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_domains_used_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new c(viewInflate4);
        }
        if (i2 != 5) {
            throw new RuntimeException("Invalid view type found");
        }
        View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_vendor_details_standard_retention_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate5);
        return new d(viewInflate5);
    }
}
