package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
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
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.T;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorDetailPurposesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorDetailPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorDetailPurposesAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,648:1\n1#2:649\n*E\n"})
public final class j extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int a;
    public final Context b;
    public JSONObject c;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.k d;
    public final T e;
    public final String f;
    public boolean g;
    public List<Integer> h;

    public static final class a {
        public static final void a(TextView textView, String str, TextView textView2, String str2, LinearLayout linearLayout) {
            int i = j.$r8$clinit;
            if (com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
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
            View viewFindViewById = view.findViewById(R$id.disclosure_id_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.disclosure_type_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.disclosure_ls_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.disclosure_domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.disclosure_purpose_label);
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
            View viewFindViewById10 = view.findViewById(R$id.disclosure_id_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.k = (LinearLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(R$id.disclosure_type_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.l = (LinearLayout) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(R$id.disclosure_ls_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.m = (LinearLayout) viewFindViewById12;
            View viewFindViewById13 = view.findViewById(R$id.disclosure_domain_lyt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.n = (LinearLayout) viewFindViewById13;
            View viewFindViewById14 = view.findViewById(R$id.disclosure_purpose_lyt);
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
            View viewFindViewById = view.findViewById(R$id.domain_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.domain_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.used_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R$id.used_val);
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
            View viewFindViewById = view.findViewById(R$id.tv_vd_purpose_item);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
        }
    }

    public static final class e extends RecyclerView.ViewHolder {
        public final TextView a;
        public final RecyclerView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.tv_vd_purpose_title);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.a = (TextView) viewFindViewById;
            RecyclerView recyclerViewFindViewById = view.findViewById(R$id.ot_vd_purpose_listview);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.b = recyclerViewFindViewById;
        }
    }

    public static final class f extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public static final class g extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
            accessibilityNodeInfoCompat.setHeading(true);
        }
    }

    public static final class h extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public static final class i extends AccessibilityDelegateCompat {
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo((Object) null);
        }
    }

    public j(JSONObject jSONObject, T t, Context context, com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar, String str, int i2) {
        Intrinsics.checkNotNullParameter(jSONObject, "itemList");
        Intrinsics.checkNotNullParameter(t, "itemListener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i2;
        this.c = jSONObject;
        this.e = t;
        this.b = context;
        this.d = kVar;
        this.f = str;
        this.h = a();
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final int getItemCount() {
        List<Integer> list = this.h;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final int getItemViewType(int i2) {
        int iIntValue;
        try {
            List<Integer> list = this.h;
            if (list != null) {
                iIntValue = ((i2 < 0 || i2 > CollectionsKt.getLastIndex(list)) ? -1 : list.get(i2)).intValue();
            } else {
                iIntValue = -1;
            }
            JSONObject jSONObject = this.c;
            JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
            if (iIntValue < 0 || jSONArrayNames == null) {
                return 0;
            }
            JSONObject jSONObject2 = this.c;
            if (jSONObject2 != null) {
                return jSONObject2.getInt(jSONArrayNames.get(iIntValue).toString());
            }
            return -1;
        } catch (Exception e2) {
            OTLogger.c("OneTrust", "error while getting view type " + e2.getMessage());
            return 0;
        }
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        if (com.onetrust.otpublishers.headless.accessibility.a.d(this.b)) {
            if (this.g) {
                View view = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, viewHolder.itemView.getId());
            } else {
                View view2 = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                int i3 = this.a;
                if (i3 == -1) {
                    i3 = R$id.tv_btn_vl_confirm;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, i3);
            }
            View view3 = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "itemView");
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view3, R$id.vl_focus_redirector);
            if (viewHolder.getAdapterPosition() == getItemCount() - 1) {
                if (this.g) {
                    int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                    View view4 = viewHolder.itemView;
                    if (iC == -1) {
                        iC = R$id.tv_btn_confirm;
                    }
                    view4.setNextFocusDownId(iC);
                } else {
                    View view5 = viewHolder.itemView;
                    view5.setNextFocusDownId(view5.getId());
                }
                View view6 = viewHolder.itemView;
                view6.setNextFocusForwardId(view6.getId());
            }
        }
        List<Integer> list = this.h;
        if (list != null) {
            i2 = ((i2 < 0 || i2 > CollectionsKt.getLastIndex(list)) ? Integer.valueOf(i2) : list.get(i2)).intValue();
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

    public final List<Integer> a() {
        JSONObject jSONObject = this.c;
        JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
        if (jSONArrayNames == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayNames.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = this.c;
            if ((jSONObject2 != null ? jSONObject2.optInt(jSONArrayNames.optString(i2), -1) : -1) != 2) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i2 == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_purpose_title_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate);
            return new e(viewInflate);
        }
        if (i2 == 2) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_purpose_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new d(viewInflate2);
        }
        if (i2 == 3) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_disclosure_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new b(viewInflate3);
        }
        if (i2 == 4) {
            View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_domains_used_item, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new c(viewInflate4);
        }
        if (i2 != 5) {
            throw new RuntimeException("Invalid view type found");
        }
        View viewInflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_vendor_details_standard_retention_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate5);
        return new d(viewInflate5);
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
                if (jSONObject2.has("domain") && !com.onetrust.otpublishers.headless.Internal.d.a(jSONObject2.optString("domain"))) {
                    TextView textViewA = cVar.a();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.d;
                    a(textViewA, (kVar != null ? kVar.t() : null) + " :");
                    TextView textViewB = cVar.b();
                    String strOptString = jSONObject2.optString("domain");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    a(textViewB, strOptString);
                } else {
                    cVar.a().setVisibility(8);
                    cVar.b().setVisibility(8);
                }
                if (jSONObject2.has("use") && !com.onetrust.otpublishers.headless.Internal.d.a(jSONObject2.optString("use"))) {
                    TextView textViewC = cVar.c();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.d;
                    a(textViewC, (kVar2 != null ? kVar2.g() : null) + " :");
                    TextView textViewD = cVar.d();
                    String strOptString2 = jSONObject2.optString("use");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    a(textViewD, strOptString2);
                } else {
                    cVar.c().setVisibility(8);
                    cVar.d().setVisibility(8);
                }
            }
            ((RecyclerView.ViewHolder) cVar).itemView.setFocusable(true);
            if (cVar.getAdapterPosition() == getItemCount() - 1 && !this.g) {
                View view = ((RecyclerView.ViewHolder) cVar).itemView;
                view.setNextFocusDownId(view.getId());
            } else {
                ((RecyclerView.ViewHolder) cVar).itemView.setNextFocusDownId(-1);
            }
            ((RecyclerView.ViewHolder) cVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                    return j.a(this.f$0, cVar, view2, i3, keyEvent);
                }
            });
        } catch (Exception e2) {
            OTLogger.c("OneTrust", "Error on populating disclosures, err : " + e2.getMessage());
        }
    }

    public static final boolean a(j jVar, c cVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 22) {
            jVar.e.a(22);
            return true;
        }
        if (cVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 26) {
            if (jVar.g) {
                jVar.e.a(26);
                return true;
            }
            ((RecyclerView.ViewHolder) cVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) cVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(TextView textView, String str) {
        String str2 = this.f;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            textView.setText(str);
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str2));
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.b)) {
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
        boolean z = true;
        ((RecyclerView.ViewHolder) bVar).itemView.setFocusable(true);
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) bVar).itemView, new h());
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            long jOptLong = jSONObject2.optLong("maxAgeSeconds");
            String strC = new com.onetrust.otpublishers.headless.cmp.preference.a(this.b).c();
            if (bVar.getAdapterPosition() == getItemCount() - 1 && !this.g) {
                View view = ((RecyclerView.ViewHolder) bVar).itemView;
                view.setNextFocusDownId(view.getId());
            } else {
                ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusDownId(-1);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strC)) {
                if (!this.g) {
                    ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusDownId(-1);
                }
                JSONObject jSONObject3 = strC != null ? new JSONObject(strC) : null;
                JSONObject jSONObject4 = (jSONObject3 == null || !jSONObject3.has("purposes")) ? null : jSONObject3.getJSONObject("purposes");
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("purposes");
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject4)) {
                    JSONArray jSONArray = new JSONArray();
                    com.onetrust.otpublishers.headless.cmp.h.a(jSONArrayOptJSONArray, jSONArray, jSONObject4);
                    TextView textViewK = bVar.k();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.d;
                    textViewK.setText(kVar != null ? kVar.w() : null);
                    if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.b)) {
                        bVar.k().setTextAlignment(5);
                    }
                    bVar.k().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
                    RecyclerView recyclerViewJ = bVar.j();
                    if (bVar.getAdapterPosition() != getItemCount() - 1) {
                        z = false;
                    }
                    a(recyclerViewJ, jSONArray, z, -1);
                }
            } else {
                bVar.l().setVisibility(8);
            }
            TextView textViewE = bVar.e();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.d;
            String str2 = "";
            if (kVar2 == null || (strU = kVar2.u()) == null) {
                strU = "";
            }
            a.a(textViewE, strU, bVar.d(), com.onetrust.otpublishers.headless.cmp.h.a(jSONObject2), bVar.f());
            TextView textViewN = bVar.n();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar3 = this.d;
            if (kVar3 == null || (strV = kVar3.v()) == null) {
                strV = "";
            }
            TextView textViewM = bVar.m();
            String strOptString2 = jSONObject2.optString(AnalyticsAttribute.TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            a.a(textViewN, strV, textViewM, strOptString2, bVar.o());
            TextView textViewB = bVar.b();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar4 = this.d;
            if (kVar4 == null || (strT = kVar4.t()) == null) {
                strT = "";
            }
            TextView textViewA = bVar.a();
            String strOptString3 = jSONObject2.optString("domain");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            a.a(textViewB, strT, textViewA, strOptString3, bVar.c());
            TextView textViewH = bVar.h();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar5 = this.d;
            String str3 = (kVar5 != null ? kVar5.q() : null) + " :";
            TextView textViewG = bVar.g();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar6 = this.d;
            if (kVar6 != null && (strA = com.onetrust.otpublishers.headless.cmp.h.a(jOptLong, kVar6)) != null) {
                str2 = strA;
            }
            a.a(textViewH, str3, textViewG, str2, bVar.i());
            bVar.k().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.e().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.b().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.h().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.n().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.d().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.a().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.g().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            bVar.m().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
            ((RecyclerView.ViewHolder) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda2
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                    return j.a(this.f$0, bVar, view2, i3, keyEvent);
                }
            });
        } catch (JSONException e2) {
            OTLogger.c("OneTrust", "exception thrown while populating disclosure items, err : " + e2);
        }
    }

    public static final boolean a(j jVar, b bVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 22) {
            jVar.e.a(22);
            return true;
        }
        if (bVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 26) {
            if (jVar.g) {
                jVar.e.a(26);
                return true;
            }
            ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) bVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(RecyclerView recyclerView, JSONArray jSONArray, boolean z, int i2) {
        String str = this.f;
        if (str == null) {
            return;
        }
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i iVar = adapter instanceof com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i ? (com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i) adapter : null;
        if (iVar != null) {
            Intrinsics.checkNotNullParameter(jSONArray, "newArray");
            iVar.a = jSONArray;
            iVar.notifyDataSetChanged();
            return;
        }
        recyclerView.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.i(jSONArray, str, this.b, this.a, this.g, i2, z));
    }

    public final void a(final e eVar, int i2) throws JSONException {
        JSONObject jSONObject = this.c;
        Intrinsics.checkNotNull(jSONObject);
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.a.setText(jSONArrayNames.optString(i2));
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.b)) {
            eVar.a.setTextAlignment(5);
        }
        ViewCompat.setImportantForAccessibility(((RecyclerView.ViewHolder) eVar).itemView, 2);
        ViewCompat.setAccessibilityDelegate(eVar.a, new g());
        JSONArray jSONArray = new JSONArray();
        for (int i3 = i2 + 1; i3 < jSONArrayNames.length(); i3++) {
            JSONObject jSONObject2 = this.c;
            Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.optInt(jSONArrayNames.optString(i3), -1)) : null;
            if (numValueOf == null || numValueOf.intValue() != 2) {
                break;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", jSONArrayNames.optString(i3));
            jSONArray.put(jSONObject3);
        }
        if (eVar.getAdapterPosition() == getItemCount() - 1 && !this.g) {
            View view = ((RecyclerView.ViewHolder) eVar).itemView;
            view.setNextFocusDownId(view.getId());
        } else {
            ((RecyclerView.ViewHolder) eVar).itemView.setNextFocusDownId(-1);
        }
        if (jSONArray.length() > 0) {
            if (!this.g) {
                ((RecyclerView.ViewHolder) eVar).itemView.setNextFocusDownId(-1);
            }
            a(eVar.b, jSONArray, eVar.getAdapterPosition() == getItemCount() - 1, R$id.tv_vd_purpose_title);
            eVar.b.setVisibility(0);
        } else {
            eVar.b.setVisibility(8);
        }
        eVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, this.f));
        ((RecyclerView.ViewHolder) eVar).itemView.setFocusable(true);
        ((RecyclerView.ViewHolder) eVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i4, KeyEvent keyEvent) {
                return j.a(this.f$0, eVar, view2, i4, keyEvent);
            }
        });
    }

    public static final boolean a(j jVar, e eVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(eVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 22) {
            jVar.e.a(22);
            return true;
        }
        if (eVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 26) {
            if (jVar.g) {
                jVar.e.a(26);
                return true;
            }
            ((RecyclerView.ViewHolder) eVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 23) {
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
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.b)) {
            dVar.a.setTextAlignment(5);
        }
        ViewCompat.setAccessibilityDelegate(((RecyclerView.ViewHolder) dVar).itemView, new i());
        dVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, this.f));
        String str = this.f;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(dVar.a, str);
            }
        }
        ((RecyclerView.ViewHolder) dVar).itemView.setFocusable(true);
        if (dVar.getAdapterPosition() == getItemCount() - 1 && !this.g) {
            View view = ((RecyclerView.ViewHolder) dVar).itemView;
            view.setNextFocusDownId(view.getId());
        } else {
            ((RecyclerView.ViewHolder) dVar).itemView.setNextFocusDownId(-1);
        }
        ((RecyclerView.ViewHolder) dVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j$$ExternalSyntheticLambda3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                return j.a(this.f$0, dVar, view2, i3, keyEvent);
            }
        });
    }

    public static final boolean a(j jVar, d dVar, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 22) {
            jVar.e.a(22);
            return true;
        }
        if (dVar.getAdapterPosition() == jVar.getItemCount() - 1 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) == 26) {
            if (jVar.g) {
                jVar.e.a(26);
                return true;
            }
            ((RecyclerView.ViewHolder) dVar).itemView.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 24 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i2, keyEvent) != 23) {
            return false;
        }
        jVar.e.b();
        ((RecyclerView.ViewHolder) dVar).itemView.setFocusable(false);
        return true;
    }

    public final void a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        this.c = jSONObject;
        this.h = a();
    }
}
