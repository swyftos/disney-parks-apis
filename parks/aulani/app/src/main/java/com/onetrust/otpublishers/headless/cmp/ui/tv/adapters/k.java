package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class k extends RecyclerView.Adapter<a> {
    public OTVendorUtils a;
    public final s0 b;
    public final OTPublishersHeadlessSDK c;
    public boolean d;
    public final String e;
    public final FragmentActivity f;
    public HashMap g;
    public int h;
    public JSONObject i;
    public ArrayList<JSONObject> j;
    public ArrayList<String> k;
    public u l;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (LinearLayout) viewFindViewById2;
        }

        public final LinearLayout a() {
            return this.b;
        }

        public final TextView b() {
            return this.a;
        }
    }

    public static final class b implements Comparator<JSONObject> {
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            return a(jSONObject, jSONObject2);
        }

        public static int a(JSONObject jSONObject, JSONObject jSONObject2) {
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
                    OTLogger.c("TVVendorlist", "error while sorting VL json object lists,err : " + e);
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
                    OTLogger.c("TVVendorlist", "error while sorting VL json object lists,err : " + e);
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
    }

    public k(OTVendorUtils oTVendorUtils, s0 s0Var, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, HashMap map, FragmentActivity fragmentActivity, String str) {
        Intrinsics.checkNotNullParameter(s0Var, "mListener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.a = oTVendorUtils;
        this.b = s0Var;
        this.c = oTPublishersHeadlessSDK;
        this.d = z;
        this.e = str;
        this.g = new HashMap();
        this.j = new ArrayList<>();
        this.g = map;
        this.f = fragmentActivity;
        OTVendorUtils oTVendorUtils2 = this.a;
        if (oTVendorUtils2 != null) {
            oTVendorUtils2.refreshList(OTVendorListMode.IAB);
        }
        JSONObject jSONObjectA = a();
        OTVendorUtils oTVendorUtils3 = this.a;
        if (oTVendorUtils3 != null) {
            oTVendorUtils3.setVendorsListObject(OTVendorListMode.IAB, jSONObjectA, false);
        }
    }

    public final void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "selectedMap");
        this.g = map;
    }

    public final void b() {
        this.h = 0;
    }

    public final ArrayList<JSONObject> c() {
        JSONObject jSONObjectA = a();
        OTVendorUtils oTVendorUtils = this.a;
        if (oTVendorUtils != null) {
            oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, jSONObjectA, false);
        }
        this.i = new JSONObject();
        OTVendorUtils oTVendorUtils2 = this.a;
        this.i = oTVendorUtils2 != null ? oTVendorUtils2.getVendorsListObject(OTVendorListMode.IAB) : null;
        this.j = new ArrayList<>();
        if (this.k == null) {
            this.k = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(this.i)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", this.e);
            this.j.add(jSONObject);
            JSONObject jSONObject2 = this.i;
            if (jSONObject2 != null) {
                jSONObject2.put(EndpointInfo.UNPERSONALIZED_ENDPOINT_ID, jSONObject);
            }
            return this.j;
        }
        JSONObject jSONObject3 = this.i;
        JSONArray jSONArrayNames = jSONObject3 != null ? jSONObject3.names() : null;
        if (jSONArrayNames == null) {
            OTLogger.c("TVVendorlist", "setVendorListObject: Vendor data is empty");
            return this.j;
        }
        JSONObject jSONObject4 = this.i;
        int length = jSONObject4 != null ? jSONObject4.length() : 0;
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject5 = this.i;
                JSONObject jSONObject6 = jSONObject5 != null ? jSONObject5.getJSONObject(jSONArrayNames.get(i).toString()) : null;
                ArrayList<String> arrayList = this.k;
                if (arrayList == null || !arrayList.isEmpty()) {
                    if (jSONObject6 != null) {
                        a(this.j, jSONObject6);
                    }
                } else if (jSONObject6 != null) {
                    this.j.add(jSONObject6);
                }
            } catch (JSONException e) {
                OTLogger.c("TVVendorlist", "error while constructing VL json object lists,err : " + e);
            }
        }
        Collections.sort(this.j, new b());
        return this.j;
    }

    public final int getItemCount() {
        return this.j.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.h) {
            ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        }
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final void a(ArrayList<JSONObject> arrayList, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        ArrayList<String> arrayList2 = this.k;
        if (arrayList2 != null && arrayList2.contains("A_F") && new Regex("(a|b|c|d|e|f).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList3 = this.k;
        if (arrayList3 != null && arrayList3.contains("G_L") && new Regex("(g|h|i|j|k|l).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList4 = this.k;
        if (arrayList4 != null && arrayList4.contains("M_R") && new Regex("(m|n|o|p|q|r).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList5 = this.k;
        if (arrayList5 != null && arrayList5.contains("S_Z") && new Regex("(s|t|u|v|w|x|y|z).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
    }

    public final void a(final a aVar) {
        n nVarS;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        OTLogger.e("TVVendorlist", "filtered vendors count " + this.j.size());
        JSONObject jSONObject = this.i;
        final String str = "";
        if ((jSONObject != null ? jSONObject.names() : null) != null) {
            try {
                aVar.setIsRecyclable(false);
                JSONObject jSONObject2 = this.j.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "get(...)");
                JSONObject jSONObject3 = jSONObject2;
                String strOptString = jSONObject3.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                try {
                    aVar.b().setText(jSONObject3.getString("name"));
                    if (I.b(this.f)) {
                        aVar.b().setTextAlignment(5);
                    }
                    str = strOptString;
                } catch (JSONException e) {
                    e = e;
                    str = strOptString;
                    OTLogger.c("OneTrust", "exception thrown when rendering vendors, err : " + e.getMessage());
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }
        u uVar = this.l;
        if (uVar != null && (nVarS = uVar.s()) != null) {
            String strB = nVarS.b();
            if (strB != null) {
                Intrinsics.checkNotNull(strB);
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    aVar.b().setTextColor(Color.parseColor(strB));
                }
            }
            String strA = nVarS.a();
            if (strA != null) {
                Intrinsics.checkNotNull(strA);
                String str2 = strA.length() > 0 ? strA : null;
                if (str2 != null) {
                    aVar.a().setBackgroundColor(Color.parseColor(str2));
                }
            }
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.f)) {
            View view = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, R.id.vl_accessibility_focus_bridge_left);
            if (aVar.getAdapterPosition() == this.j.size() - 1) {
                View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
                view2.setNextFocusDownId(view2.getId());
                View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
                view3.setNextFocusForwardId(view3.getId());
            }
            if (aVar.getAdapterPosition() == 0) {
                ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusUpId(R.id.vl_list_filter_accessibility_focus_bridge);
            }
        }
        ((RecyclerView.ViewHolder) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                k.a(this.f$0, str, adapterPosition, aVar, view4, z);
            }
        });
        ((RecyclerView.ViewHolder) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view4, int i, KeyEvent keyEvent) {
                return k.a(this.f$0, aVar, view4, i, keyEvent);
            }
        });
    }

    public static final void a(k kVar, String str, int i, a aVar, View view, boolean z) {
        n nVar;
        String str2;
        n nVar2;
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$finalVendorId");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        if (z) {
            kVar.b.a(i, str);
            u uVar = kVar.l;
            if (uVar != null && (nVar2 = uVar.Q) != null) {
                String str3 = nVar2.d;
                if (str3 != null) {
                    Intrinsics.checkNotNull(str3);
                    if (str3.length() <= 0) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        aVar.a.setTextColor(Color.parseColor(str3));
                    }
                }
                String str4 = nVar2.c;
                if (str4 != null) {
                    Intrinsics.checkNotNull(str4);
                    str2 = str4.length() > 0 ? str4 : null;
                    if (str2 != null) {
                        aVar.b.setBackgroundColor(Color.parseColor(str2));
                    }
                }
            }
            if (aVar.getAdapterPosition() == -1 || aVar.getAdapterPosition() == kVar.h) {
                return;
            }
            kVar.h = aVar.getAdapterPosition();
            return;
        }
        u uVar2 = kVar.l;
        if (uVar2 == null || (nVar = uVar2.Q) == null) {
            return;
        }
        String str5 = nVar.b;
        if (str5 != null) {
            Intrinsics.checkNotNull(str5);
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 != null) {
                aVar.a.setTextColor(Color.parseColor(str5));
            }
        }
        String str6 = nVar.a;
        if (str6 != null) {
            Intrinsics.checkNotNull(str6);
            str2 = str6.length() > 0 ? str6 : null;
            if (str2 != null) {
                aVar.b.setBackgroundColor(Color.parseColor(str2));
            }
        }
    }

    public static final boolean a(k kVar, a aVar, View view, int i, KeyEvent keyEvent) {
        n nVar;
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            kVar.h = aVar.getAdapterPosition();
            kVar.b.f();
            u uVar = kVar.l;
            if (uVar != null && (nVar = uVar.Q) != null) {
                String str = nVar.f;
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        aVar.a.setTextColor(Color.parseColor(str));
                    }
                }
                String str2 = nVar.e;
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
        if (aVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 25) {
            kVar.b.d();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 23) {
            kVar.b.getClass();
            return true;
        }
        if (aVar.getAdapterPosition() != kVar.j.size() - 1 || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    public final JSONObject a() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (this.d) {
            HashMap map = this.g;
            if (map != null) {
                OTVendorUtils oTVendorUtils = this.a;
                jSONObject = oTVendorUtils != null ? oTVendorUtils.getVendorsByPurpose(map, this.c.getVendorListUI(OTVendorListMode.IAB)) : null;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
            OTLogger.a("TVVendorlist", "Total vendors count with filtered purpose : " + jSONObject.length());
            return jSONObject;
        }
        JSONObject vendorListUI = this.c.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            jSONObject2 = vendorListUI;
        }
        OTLogger.a("TVVendorlist", "Total IAB vendors count without filter : " + jSONObject2.length());
        return jSONObject2;
    }
}
