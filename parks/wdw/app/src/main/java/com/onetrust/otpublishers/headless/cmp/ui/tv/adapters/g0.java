package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.z3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorsAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1#2:358\n*E\n"})
public final class g0 extends RecyclerView.h<a> {

    @Nullable
    public OTVendorUtils a;

    @NotNull
    public final z3 b;

    @NotNull
    public final OTPublishersHeadlessSDK c;
    public boolean d;

    @NotNull
    public final androidx.fragment.app.r e;

    @Nullable
    public HashMap f;
    public int g;

    @Nullable
    public JSONObject h;

    @NotNull
    public ArrayList<JSONObject> i;

    @Nullable
    public ArrayList<String> j;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.z k;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (LinearLayout) viewFindViewById2;
        }

        @NotNull
        public final LinearLayout c() {
            return this.b;
        }

        @NotNull
        public final TextView d() {
            return this.a;
        }
    }

    public static final class b implements Comparator<JSONObject> {
        public static int a(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
            String string;
            JSONException e;
            String lowerCase;
            String string2 = null;
            String str = "";
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("name");
                } catch (JSONException e2) {
                    e = e2;
                    lowerCase = "";
                    OTLogger.g("TVVendorlist", "error while sorting VL json object lists,err : " + e);
                    return lowerCase.compareTo(str);
                }
            } else {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            Locale locale = Locale.ROOT;
            lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (jSONObject2 != null) {
                try {
                    string2 = jSONObject2.getString("name");
                } catch (JSONException e3) {
                    e = e3;
                    OTLogger.g("TVVendorlist", "error while sorting VL json object lists,err : " + e);
                }
            }
            if (string2 == null) {
                string2 = "";
            }
            String lowerCase2 = string2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            str = lowerCase2;
            return lowerCase.compareTo(str);
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            return a(jSONObject, jSONObject2);
        }
    }

    public g0(@Nullable OTVendorUtils oTVendorUtils, @NotNull z3 z3Var, @NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, @Nullable HashMap map, @NotNull androidx.fragment.app.r rVar) {
        Intrinsics.checkNotNullParameter(z3Var, "mListener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(rVar, "context");
        this.a = oTVendorUtils;
        this.b = z3Var;
        this.c = oTPublishersHeadlessSDK;
        this.d = z;
        this.f = new HashMap();
        this.i = new ArrayList<>();
        this.f = map;
        this.e = rVar;
        OTVendorUtils oTVendorUtils2 = this.a;
        if (oTVendorUtils2 != null) {
            oTVendorUtils2.refreshList(OTVendorListMode.IAB);
        }
        JSONObject jSONObjectB0 = b0();
        OTVendorUtils oTVendorUtils3 = this.a;
        if (oTVendorUtils3 != null) {
            oTVendorUtils3.setVendorsListObject(OTVendorListMode.IAB, jSONObjectB0, false);
        }
    }

    public static final void d0(g0 g0Var, String str, int i, a aVar, View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar;
        String str2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(str, "$finalVendorId");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        if (!z) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = g0Var.k;
            if (zVar == null || (sVar = zVar.Q) == null) {
                return;
            }
            String str3 = sVar.b;
            if (str3 != null) {
                Intrinsics.checkNotNull(str3);
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    aVar.a.setTextColor(Color.parseColor(str3));
                }
            }
            String str4 = sVar.a;
            if (str4 != null) {
                Intrinsics.checkNotNull(str4);
                str2 = str4.length() > 0 ? str4 : null;
                if (str2 != null) {
                    aVar.b.setBackgroundColor(Color.parseColor(str2));
                    return;
                }
                return;
            }
            return;
        }
        g0Var.b.h0(i, str);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = g0Var.k;
        if (zVar2 != null && (sVar2 = zVar2.Q) != null) {
            String str5 = sVar2.d;
            if (str5 != null) {
                Intrinsics.checkNotNull(str5);
                if (str5.length() <= 0) {
                    str5 = null;
                }
                if (str5 != null) {
                    aVar.a.setTextColor(Color.parseColor(str5));
                }
            }
            String str6 = sVar2.c;
            if (str6 != null) {
                Intrinsics.checkNotNull(str6);
                str2 = str6.length() > 0 ? str6 : null;
                if (str2 != null) {
                    aVar.b.setBackgroundColor(Color.parseColor(str2));
                }
            }
        }
        if (aVar.getAdapterPosition() == -1 || aVar.getAdapterPosition() == g0Var.g) {
            return;
        }
        g0Var.g = aVar.getAdapterPosition();
    }

    public static final boolean h0(g0 g0Var, a aVar, View view, int i, KeyEvent keyEvent) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar;
        Intrinsics.checkNotNullParameter(g0Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 22) {
            if (aVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 25) {
                g0Var.b.M0();
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 23) {
                g0Var.b.getClass();
                return true;
            }
            if (aVar.getAdapterPosition() != g0Var.i.size() - 1 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 26) {
                return false;
            }
            ((RecyclerView.g0) aVar).itemView.requestFocus();
            return true;
        }
        g0Var.g = aVar.getAdapterPosition();
        g0Var.b.S0();
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = g0Var.k;
        if (zVar != null && (sVar = zVar.Q) != null) {
            String str = sVar.f;
            if (str != null) {
                Intrinsics.checkNotNull(str);
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    aVar.a.setTextColor(Color.parseColor(str));
                }
            }
            String str2 = sVar.e;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                String str3 = str2.length() > 0 ? str2 : null;
                if (str3 != null) {
                    aVar.b.setBackgroundColor(Color.parseColor(str3));
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    public final JSONObject b0() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (!this.d) {
            JSONObject vendorListUI = this.c.getVendorListUI(OTVendorListMode.IAB);
            if (vendorListUI != null) {
                jSONObject2 = vendorListUI;
            }
            OTLogger.c("TVVendorlist", "Total IAB vendors count without filter : " + jSONObject2.length());
            return jSONObject2;
        }
        HashMap map = this.f;
        if (map == null) {
            jSONObject = new JSONObject();
        } else {
            OTVendorUtils oTVendorUtils = this.a;
            jSONObject = oTVendorUtils != null ? oTVendorUtils.getVendorsByPurpose(map, this.c.getVendorListUI(OTVendorListMode.IAB)) : null;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
        }
        OTLogger.c("TVVendorlist", "Total vendors count with filtered purpose : " + jSONObject.length());
        return jSONObject;
    }

    public final void c0(@NotNull final a aVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVarF;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        OTLogger.i("TVVendorlist", "filtered vendors count " + this.i.size());
        JSONObject jSONObject = this.h;
        final String str = "";
        if ((jSONObject != null ? jSONObject.names() : null) != null) {
            try {
                aVar.setIsRecyclable(false);
                JSONObject jSONObject2 = this.i.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "get(...)");
                JSONObject jSONObject3 = jSONObject2;
                String strOptString = jSONObject3.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                try {
                    aVar.d().setText(jSONObject3.getString("name"));
                    str = strOptString;
                } catch (JSONException e) {
                    e = e;
                    str = strOptString;
                    OTLogger.g("OneTrust", "exception thrown when rendering vendors, err : " + e.getMessage());
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.k;
        if (zVar != null && (sVarF = zVar.F()) != null) {
            String strB = sVarF.b();
            if (strB != null) {
                Intrinsics.checkNotNull(strB);
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    aVar.d().setTextColor(Color.parseColor(strB));
                }
            }
            String strA = sVarF.a();
            if (strA != null) {
                Intrinsics.checkNotNull(strA);
                String str2 = strA.length() > 0 ? strA : null;
                if (str2 != null) {
                    aVar.c().setBackgroundColor(Color.parseColor(str2));
                }
            }
        }
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.e)) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusRightId(mi0.d.vl_accessibility_focus_bridge_left);
            if (aVar.getAdapterPosition() == this.i.size() - 1) {
                View view = ((RecyclerView.g0) aVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.g0) aVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (aVar.getAdapterPosition() == 0) {
                ((RecyclerView.g0) aVar).itemView.setNextFocusUpId(mi0.d.vl_list_filter_accessibility_focus_bridge);
            }
        }
        ((RecyclerView.g0) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.e0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                g0.d0(this.a, str, adapterPosition, aVar, view3, z);
            }
        });
        ((RecyclerView.g0) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                return g0.h0(this.a, aVar, view3, i, keyEvent);
            }
        });
    }

    public final void e0(ArrayList<JSONObject> arrayList, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        ArrayList<String> arrayList2 = this.j;
        if (arrayList2 != null && arrayList2.contains("A_F") && new Regex("(a|b|c|d|e|f).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList3 = this.j;
        if (arrayList3 != null && arrayList3.contains("G_L") && new Regex("(g|h|i|j|k|l).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList4 = this.j;
        if (arrayList4 != null && arrayList4.contains("M_R") && new Regex("(m|n|o|p|q|r).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList5 = this.j;
        if (arrayList5 != null && arrayList5.contains("S_Z") && new Regex("(s|t|u|v|w|x|y|z).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
    }

    public final void f0(@NotNull HashMap map) {
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        this.f = map;
    }

    public final void g0(boolean z) {
        this.d = z;
    }

    public final int getItemCount() {
        return this.i.size();
    }

    public final void i0() {
        this.g = 0;
    }

    @NotNull
    public final ArrayList<JSONObject> j0() {
        JSONObject jSONObjectB0 = b0();
        OTVendorUtils oTVendorUtils = this.a;
        if (oTVendorUtils != null) {
            oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, jSONObjectB0, false);
        }
        this.h = new JSONObject();
        OTVendorUtils oTVendorUtils2 = this.a;
        this.h = oTVendorUtils2 != null ? oTVendorUtils2.getVendorsListObject(OTVendorListMode.IAB) : null;
        this.i = new ArrayList<>();
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.d(this.h)) {
            OTLogger.g("TVVendorlist", "setVendorListObject: Empty data found for Vendors");
            return this.i;
        }
        JSONObject jSONObject = this.h;
        JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
        if (jSONArrayNames == null) {
            OTLogger.g("TVVendorlist", "setVendorListObject: Vendor data is empty");
            return this.i;
        }
        JSONObject jSONObject2 = this.h;
        int length = jSONObject2 != null ? jSONObject2.length() : 0;
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject3 = this.h;
                JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject(jSONArrayNames.get(i).toString()) : null;
                ArrayList<String> arrayList = this.j;
                if (arrayList == null || !arrayList.isEmpty()) {
                    if (jSONObject4 != null) {
                        e0(this.i, jSONObject4);
                    }
                } else if (jSONObject4 != null) {
                    this.i.add(jSONObject4);
                }
            } catch (JSONException e) {
                OTLogger.g("TVVendorlist", "error while constructing VL json object lists,err : " + e);
            }
        }
        Collections.sort(this.i, new b());
        return this.i;
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.g0 g0Var) {
        a aVar = (a) g0Var;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.g) {
            ((RecyclerView.g0) aVar).itemView.requestFocus();
        }
    }
}
