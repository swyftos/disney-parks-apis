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
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a extends RecyclerView.Adapter<C0035a> {
    public OTVendorUtils a;
    public final s0 b;
    public final OTPublishersHeadlessSDK c;
    public final FragmentActivity d;
    public int e;
    public JSONObject f;
    public ArrayList<JSONObject> g;
    public ArrayList<String> h;
    public u i;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a$a, reason: collision with other inner class name */
    public static final class C0035a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0035a(View view) {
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
                    OTLogger.c("TVGoogleVendors", "error while sorting VL json object lists,err : " + e);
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
                    OTLogger.c("TVGoogleVendors", "error while sorting VL json object lists,err : " + e);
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

    public a(OTVendorUtils oTVendorUtils, s0 s0Var, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(oTVendorUtils, "otVendorUtils");
        Intrinsics.checkNotNullParameter(s0Var, "mListener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.a = oTVendorUtils;
        this.b = s0Var;
        this.c = oTPublishersHeadlessSDK;
        this.d = fragmentActivity;
        this.g = new ArrayList<>();
        this.a.refreshList(OTVendorListMode.GOOGLE);
        this.a.setVendorsListObject(OTVendorListMode.GOOGLE, a(), false);
    }

    public final void a(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        ArrayList<String> arrayList2 = this.h;
        if (arrayList2 != null && arrayList2.contains("A_F") && new Regex("(a|b|c|d|e|f]).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList3 = this.h;
        if (arrayList3 != null && arrayList3.contains("G_L") && new Regex("(g|h|i|j|k|l]).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList4 = this.h;
        if (arrayList4 != null && arrayList4.contains("M_R") && new Regex("(m|n|o|p|q|r]).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList5 = this.h;
        if (arrayList5 != null && arrayList5.contains("S_Z") && new Regex("(s|t|u|v|w|x|y|z]).*").matches(lowerCase)) {
            arrayList.add(jSONObject);
        }
    }

    public final ArrayList<JSONObject> b() {
        this.a.setVendorsListObject(OTVendorListMode.GOOGLE, a(), false);
        this.f = new JSONObject();
        this.f = this.a.getVendorsListObject(OTVendorListMode.GOOGLE);
        this.g = new ArrayList<>();
        if (this.h == null) {
            this.h = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(this.f)) {
            OTLogger.c("TVGoogleVendors", "setVendorListObject: Empty data found for Vendors");
            return this.g;
        }
        JSONObject jSONObject = this.f;
        JSONArray jSONArrayNames = jSONObject != null ? jSONObject.names() : null;
        if (jSONArrayNames == null) {
            OTLogger.c("TVGoogleVendors", "setVendorListObject: Vendor data is empty");
            return this.g;
        }
        JSONObject jSONObject2 = this.f;
        int length = jSONObject2 != null ? jSONObject2.length() : 0;
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject3 = this.f;
                JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject(jSONArrayNames.get(i).toString()) : null;
                ArrayList<String> arrayList = this.h;
                if (arrayList == null || !arrayList.isEmpty()) {
                    if (jSONObject4 != null) {
                        a(this.g, jSONObject4);
                    }
                } else if (jSONObject4 != null) {
                    this.g.add(jSONObject4);
                }
            } catch (JSONException e) {
                OTLogger.c("TVGoogleVendors", "error while constructing VL json object lists,err : " + e);
            }
        }
        Collections.sort(this.g, new b());
        return this.g;
    }

    public final int getItemCount() {
        return this.g.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((C0035a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0035a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C0035a c0035a = (C0035a) viewHolder;
        Intrinsics.checkNotNullParameter(c0035a, "holder");
        super.onViewAttachedToWindow(c0035a);
        if (c0035a.getAdapterPosition() == this.e) {
            ((RecyclerView.ViewHolder) c0035a).itemView.requestFocus();
        }
    }

    public final void a(final C0035a c0035a) {
        n nVarS;
        Intrinsics.checkNotNullParameter(c0035a, "holder");
        final int adapterPosition = c0035a.getAdapterPosition();
        JSONObject jSONObject = this.f;
        final String str = "";
        if ((jSONObject != null ? jSONObject.names() : null) != null) {
            try {
                c0035a.setIsRecyclable(false);
                JSONObject jSONObject2 = this.g.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "get(...)");
                JSONObject jSONObject3 = jSONObject2;
                String strOptString = jSONObject3.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                try {
                    c0035a.b().setText(jSONObject3.getString("name"));
                    if (I.b(this.d)) {
                        c0035a.b().setTextAlignment(5);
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
        u uVar = this.i;
        if (uVar != null && (nVarS = uVar.s()) != null) {
            String strB = nVarS.b();
            if (strB != null) {
                Intrinsics.checkNotNull(strB);
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    c0035a.b().setTextColor(Color.parseColor(strB));
                }
            }
            String strA = nVarS.a();
            if (strA != null) {
                Intrinsics.checkNotNull(strA);
                String str2 = strA.length() > 0 ? strA : null;
                if (str2 != null) {
                    c0035a.a().setBackgroundColor(Color.parseColor(str2));
                }
            }
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.d)) {
            View view = ((RecyclerView.ViewHolder) c0035a).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, R.id.vl_accessibility_focus_bridge_left);
            if (c0035a.getAdapterPosition() == this.g.size() - 1) {
                View view2 = ((RecyclerView.ViewHolder) c0035a).itemView;
                view2.setNextFocusDownId(view2.getId());
                View view3 = ((RecyclerView.ViewHolder) c0035a).itemView;
                view3.setNextFocusForwardId(view3.getId());
            }
            if (c0035a.getAdapterPosition() == 0) {
                ((RecyclerView.ViewHolder) c0035a).itemView.setNextFocusUpId(R.id.vl_list_filter_accessibility_focus_bridge);
            }
        }
        ((RecyclerView.ViewHolder) c0035a).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                a.a(this.f$0, str, adapterPosition, c0035a, view4, z);
            }
        });
        ((RecyclerView.ViewHolder) c0035a).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view4, int i, KeyEvent keyEvent) {
                return a.a(this.f$0, c0035a, view4, i, keyEvent);
            }
        });
    }

    public static final void a(a aVar, String str, int i, C0035a c0035a, View view, boolean z) {
        n nVar;
        String str2;
        n nVar2;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$finalVendorId");
        Intrinsics.checkNotNullParameter(c0035a, "$holder");
        if (z) {
            aVar.b.a(i, str);
            u uVar = aVar.i;
            if (uVar != null && (nVar2 = uVar.Q) != null) {
                String str3 = nVar2.d;
                if (str3 != null) {
                    Intrinsics.checkNotNull(str3);
                    if (str3.length() <= 0) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        c0035a.a.setTextColor(Color.parseColor(str3));
                    }
                }
                String str4 = nVar2.c;
                if (str4 != null) {
                    Intrinsics.checkNotNull(str4);
                    str2 = str4.length() > 0 ? str4 : null;
                    if (str2 != null) {
                        c0035a.b.setBackgroundColor(Color.parseColor(str2));
                    }
                }
            }
            if (c0035a.getAdapterPosition() == -1 || c0035a.getAdapterPosition() == aVar.e) {
                return;
            }
            aVar.e = c0035a.getAdapterPosition();
            return;
        }
        u uVar2 = aVar.i;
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
                c0035a.a.setTextColor(Color.parseColor(str5));
            }
        }
        String str6 = nVar.a;
        if (str6 != null) {
            Intrinsics.checkNotNull(str6);
            str2 = str6.length() > 0 ? str6 : null;
            if (str2 != null) {
                c0035a.b.setBackgroundColor(Color.parseColor(str2));
            }
        }
    }

    public static final boolean a(a aVar, C0035a c0035a, View view, int i, KeyEvent keyEvent) {
        n nVar;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(c0035a, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            aVar.e = c0035a.getAdapterPosition();
            aVar.b.f();
            u uVar = aVar.i;
            if (uVar != null && (nVar = uVar.Q) != null) {
                String str = nVar.f;
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        c0035a.a.setTextColor(Color.parseColor(str));
                    }
                }
                String str2 = nVar.e;
                if (str2 != null) {
                    Intrinsics.checkNotNull(str2);
                    String str3 = str2.length() > 0 ? str2 : null;
                    if (str3 != null) {
                        c0035a.b.setBackgroundColor(Color.parseColor(str3));
                    }
                }
            }
            return true;
        }
        if (c0035a.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 25) {
            aVar.b.d();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 23) {
            aVar.b.getClass();
            return true;
        }
        if (c0035a.getAdapterPosition() != aVar.g.size() - 1 || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 26) {
            return false;
        }
        ((RecyclerView.ViewHolder) c0035a).itemView.requestFocus();
        return true;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject vendorListUI = this.c.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a("TVGoogleVendors", "Total Google vendors count: " + jSONObject.length());
        return jSONObject;
    }
}
