package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class j extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int g = 0;
    public final int a;
    public final Context b;
    public JSONObject c;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c d;
    public final a0 e;
    public final String f;

    public static final class a {
        public static final void a(TextView textView, String str, TextView textView2, String str2, LinearLayout linearLayout) {
            int i = j.g;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                linearLayout.setVisibility(8);
            } else {
                textView.setText(str);
                textView2.setText(str2);
            }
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
        public final LinearLayout k;
        public final LinearLayout l;
        public final LinearLayout m;
        public final LinearLayout n;
        public final LinearLayout o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.disclosure_id_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.disclosure_type_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.disclosure_ls_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.disclosure_domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.disclosure_purpose_label);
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
            View viewFindViewById10 = view.findViewById(R.id.disclosure_id_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.k = (LinearLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(R.id.disclosure_type_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.l = (LinearLayout) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(R.id.disclosure_ls_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.m = (LinearLayout) viewFindViewById12;
            View viewFindViewById13 = view.findViewById(R.id.disclosure_domain_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.n = (LinearLayout) viewFindViewById13;
            View viewFindViewById14 = view.findViewById(R.id.disclosure_purpose_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.o = (LinearLayout) viewFindViewById14;
        }

        public final TextView a() {
            return this.i;
        }

        public final TextView b() {
            return this.d;
        }

        public final LinearLayout c() {
            return this.n;
        }

        public final TextView d() {
            return this.f;
        }

        public final TextView e() {
            return this.a;
        }

        public final LinearLayout f() {
            return this.k;
        }

        public final TextView g() {
            return this.h;
        }

        public final TextView h() {
            return this.c;
        }

        public final LinearLayout i() {
            return this.m;
        }

        public final RecyclerView j() {
            return this.j;
        }

        public final TextView k() {
            return this.e;
        }

        public final LinearLayout l() {
            return this.o;
        }

        public final TextView m() {
            return this.g;
        }

        public final TextView n() {
            return this.b;
        }

        public final LinearLayout o() {
            return this.l;
        }
    }

    public static final class c extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.domain_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.used_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.used_val);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
        }

        public final TextView a() {
            return this.a;
        }

        public final TextView b() {
            return this.b;
        }

        public final TextView c() {
            return this.c;
        }

        public final TextView d() {
            return this.d;
        }
    }

    public static final class d extends RecyclerView.ViewHolder {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_vd_purpose_item);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class e extends RecyclerView.ViewHolder {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_vd_purpose_title);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class f extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public static final class g extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
            accessibilityNodeInfoCompat.setHeading(true);
        }
    }

    public static final class h extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public static final class i extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public j(JSONObject jSONObject, a0 a0Var, Context context, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, String str, int i2) {
        Intrinsics.checkNotNullParameter(jSONObject, "itemList");
        Intrinsics.checkNotNullParameter(a0Var, "itemListener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i2;
        this.c = jSONObject;
        this.e = a0Var;
        this.b = context;
        this.d = cVar;
        this.f = str;
    }

    public final void a(final c cVar, int i2) {
        JSONObject jSONObject = this.c;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONArrayNames.optString(i2));
            ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) cVar).itemView, new f());
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
                if (!jSONObject2.has("domain") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject2.optString("domain"))) {
                    cVar.a().setVisibility(8);
                    cVar.b().setVisibility(8);
                } else {
                    TextView textViewA = cVar.a();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.d;
                    a(textViewA, (cVar2 != null ? cVar2.t() : null) + " :");
                    TextView textViewB = cVar.b();
                    String strOptString = jSONObject2.optString("domain");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    a(textViewB, strOptString);
                }
                if (!jSONObject2.has("use") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject2.optString("use"))) {
                    cVar.c().setVisibility(8);
                    cVar.d().setVisibility(8);
                } else {
                    TextView textViewC = cVar.c();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.d;
                    a(textViewC, (cVar3 != null ? cVar3.g() : null) + " :");
                    TextView textViewD = cVar.d();
                    String strOptString2 = jSONObject2.optString("use");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    a(textViewD, strOptString2);
                }
            }
            ((RecyclerView.ViewHolder) cVar).itemView.setFocusable(true);
            ((RecyclerView.ViewHolder) cVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return j.a(this.f$0, cVar, view, i3, keyEvent);
                }
            });
        } catch (Exception e2) {
            OTLogger.c("OneTrust", "Error on populating disclosures, err : " + e2.getMessage());
        }
    }

    public final int getItemCount() {
        JSONObject jSONObject = this.c;
        if (jSONObject == null || jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    public final int getItemViewType(int i2) {
        try {
            JSONObject jSONObject = this.c;
            JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
            if (jSONArrayNames == null) {
                return 0;
            }
            JSONObject jSONObject2 = this.c;
            if (jSONObject2 != null) {
                return jSONObject2.getInt(jSONArrayNames.get(i2).toString());
            }
            return -1;
        } catch (Exception e2) {
            OTLogger.c("OneTrust", "error while getting view type " + e2.getMessage());
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.b)) {
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            int i3 = this.a;
            if (i3 == -1) {
                i3 = R.id.tv_btn_vl_confirm;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, i3);
            View view2 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.a(view2, R.id.vl_focus_redirector);
            if (viewHolder.getAdapterPosition() == getItemCount() - 1) {
                View view3 = viewHolder.itemView;
                view3.setNextFocusDownId(view3.getId());
                View view4 = viewHolder.itemView;
                view4.setNextFocusForwardId(view4.getId());
            }
        }
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == 1) {
            a((e) viewHolder, i2);
            return;
        }
        if (itemViewType != 2) {
            if (itemViewType == 3) {
                a((b) viewHolder, i2);
                return;
            } else if (itemViewType == 4) {
                a((c) viewHolder, i2);
                return;
            } else if (itemViewType != 5) {
                return;
            }
        }
        a((d) viewHolder, i2);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i2 == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_purpose_title_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate);
            return new e(viewInflate);
        }
        if (i2 == 2) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_purpose_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new d(viewInflate2);
        }
        if (i2 == 3) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_disclosure_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new b(viewInflate3);
        }
        if (i2 == 4) {
            View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_domains_used_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new c(viewInflate4);
        }
        if (i2 != 5) {
            throw new RuntimeException("Invalid view type found");
        }
        View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_tv_vendor_details_standard_retention_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate5);
        return new d(viewInflate5);
    }

    public static final boolean a(j jVar, c cVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            jVar.e.c();
            return true;
        }
        if (cVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) cVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) cVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(TextView textView, String str) {
        String str2 = this.f;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(str2));
        if (I.b(this.b)) {
            textView.setTextAlignment(5);
        }
    }

    public final void a(final b bVar, int i2) {
        String strU;
        String strV;
        String strT;
        String strA;
        JSONObject jSONObject = this.c;
        JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString = jSONArrayNames.optString(i2);
        String str = this.f;
        ((RecyclerView.ViewHolder) bVar).itemView.setFocusable(true);
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) bVar).itemView, new h());
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            long jOptLong = jSONObject2.optLong("maxAgeSeconds");
            String strB = new com.onetrust.otpublishers.headless.cmp.preference.a(this.b).b();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strB)) {
                JSONObject jSONObject3 = strB != null ? new JSONObject(strB) : null;
                JSONObject jSONObject4 = (jSONObject3 == null || !jSONObject3.has("purposes")) ? null : jSONObject3.getJSONObject("purposes");
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("purposes");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject4)) {
                    JSONArray jSONArray = new JSONArray();
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONArrayOptJSONArray, jSONArray, jSONObject4);
                    if (str != null && str.length() != 0) {
                        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i iVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i(jSONArray, str, this.b, this.a);
                        TextView textViewK = bVar.k();
                        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.d;
                        textViewK.setText(cVar != null ? cVar.w() : null);
                        if (I.b(this.b)) {
                            bVar.k().setTextAlignment(5);
                        }
                        bVar.k().setTextColor(Color.parseColor(str));
                        bVar.j().setLayoutManager(new LinearLayoutManager(bVar.j().getContext()));
                        bVar.j().setAdapter(iVar);
                    }
                }
            } else {
                bVar.l().setVisibility(8);
            }
            TextView textViewE = bVar.e();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.d;
            String str2 = "";
            if (cVar2 == null || (strU = cVar2.u()) == null) {
                strU = "";
            }
            TextView textViewD = bVar.d();
            String strA2 = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strA2, "getDisclosureIdValue(...)");
            a.a(textViewE, strU, textViewD, strA2, bVar.f());
            TextView textViewN = bVar.n();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.d;
            if (cVar3 == null || (strV = cVar3.v()) == null) {
                strV = "";
            }
            TextView textViewM = bVar.m();
            String strOptString2 = jSONObject2.optString("type");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            a.a(textViewN, strV, textViewM, strOptString2, bVar.o());
            TextView textViewB = bVar.b();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.d;
            if (cVar4 == null || (strT = cVar4.t()) == null) {
                strT = "";
            }
            TextView textViewA = bVar.a();
            String strOptString3 = jSONObject2.optString("domain");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            a.a(textViewB, strT, textViewA, strOptString3, bVar.c());
            TextView textViewH = bVar.h();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.d;
            String str3 = (cVar5 != null ? cVar5.q() : null) + " :";
            TextView textViewG = bVar.g();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = this.d;
            if (cVar6 != null && (strA = com.onetrust.otpublishers.headless.cmp.g.a(jOptLong, cVar6)) != null) {
                str2 = strA;
            }
            a.a(textViewH, str3, textViewG, str2, bVar.i());
            bVar.k().setTextColor(Color.parseColor(str));
            bVar.e().setTextColor(Color.parseColor(str));
            bVar.b().setTextColor(Color.parseColor(str));
            bVar.h().setTextColor(Color.parseColor(str));
            bVar.n().setTextColor(Color.parseColor(str));
            bVar.d().setTextColor(Color.parseColor(str));
            bVar.a().setTextColor(Color.parseColor(str));
            bVar.g().setTextColor(Color.parseColor(str));
            bVar.m().setTextColor(Color.parseColor(str));
            ((RecyclerView.ViewHolder) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return j.a(this.f$0, bVar, view, i3, keyEvent);
                }
            });
        } catch (JSONException e2) {
            OTLogger.c("OneTrust", "exception thrown while populating disclosure items, err : " + e2);
        }
    }

    public static final boolean a(j jVar, b bVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            jVar.e.c();
            return true;
        }
        if (bVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) bVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(final e eVar, int i2) {
        JSONObject jSONObject = this.c;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.a.setText(jSONArrayNames.optString(i2));
        if (I.b(this.b)) {
            eVar.a.setTextAlignment(5);
        }
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) eVar).itemView, new g());
        eVar.a.setTextColor(Color.parseColor(this.f));
        ((RecyclerView.ViewHolder) eVar).itemView.setFocusable(true);
        ((RecyclerView.ViewHolder) eVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return j.a(this.f$0, eVar, view, i3, keyEvent);
            }
        });
    }

    public static final boolean a(j jVar, e eVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(eVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            jVar.e.c();
            return true;
        }
        if (eVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) eVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(final d dVar, int i2) {
        JSONObject jSONObject = this.c;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        dVar.a.setText(jSONArrayNames.optString(i2));
        if (I.b(this.b)) {
            dVar.a.setTextAlignment(5);
        }
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) dVar).itemView, new i());
        String str = this.f;
        if (str != null && str.length() != 0) {
            dVar.a.setTextColor(Color.parseColor(this.f));
        }
        String str2 = this.f;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(dVar.a, str2);
            }
        }
        ((RecyclerView.ViewHolder) dVar).itemView.setFocusable(true);
        ((RecyclerView.ViewHolder) dVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return j.a(this.f$0, dVar, view, i3, keyEvent);
            }
        });
    }

    public static final boolean a(j jVar, d dVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            jVar.e.c();
            return true;
        }
        if (dVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            ((RecyclerView.ViewHolder) dVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) dVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        this.c = jSONObject;
    }
}
