package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1002#2,2:333\n1549#2:335\n1620#2,3:336\n1#3:339\n*S KotlinDebug\n*F\n+ 1 OTCMPTVVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorsAdapter\n*L\n109#1:333,2\n110#1:335\n110#1:336,3\n*E\n"})
public final class k extends RecyclerView.Adapter<b> {
    public OTVendorUtils a;
    public final a0 b;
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
    public boolean m;
    public a0.e n;
    public a0.d o;

    public static final class a {
        public final String a;
        public final JSONObject b;

        public a(String str, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(str, "lowerName");
            Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
            this.a = str;
            this.b = jSONObject;
        }

        public final JSONObject a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        public final String toString() {
            return "SortItem(lowerName=" + this.a + ", jsonObject=" + this.b + ")";
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_grp_layout);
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

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OTCMPTVVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVVendorsAdapter\n*L\n1#1,328:1\n109#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((a) t).a, ((a) t2).a);
        }
    }

    public k(OTVendorUtils oTVendorUtils, a0 a0Var, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z, HashMap map, FragmentActivity fragmentActivity, String str) {
        Intrinsics.checkNotNullParameter(a0Var, "mListener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.a = oTVendorUtils;
        this.b = a0Var;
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

    /* JADX WARN: Code duplicated, block: B:64:0x00ce A[Catch: Exception -> 0x006b, TRY_LEAVE, TryCatch #0 {Exception -> 0x006b, blocks: (B:30:0x005e, B:32:0x0066, B:38:0x0073, B:40:0x007b, B:43:0x0089, B:49:0x00a2, B:54:0x00b1, B:59:0x00c0, B:64:0x00ce), top: B:82:0x005e }] */
    public final ArrayList<JSONObject> c() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObjectA = a();
        OTVendorUtils oTVendorUtils = this.a;
        if (oTVendorUtils != null) {
            oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, jSONObjectA, false);
        }
        OTVendorUtils oTVendorUtils2 = this.a;
        if (oTVendorUtils2 == null || (jSONObject = oTVendorUtils2.getVendorsListObject(OTVendorListMode.IAB)) == null) {
            jSONObject = new JSONObject();
        }
        this.i = jSONObject;
        this.j = new ArrayList<>();
        ArrayList<String> arrayList = this.k;
        JSONObject jSONObject3 = this.i;
        JSONArray jSONArrayNames = jSONObject3 != null ? jSONObject3.names() : null;
        if (jSONArrayNames == null || ((jSONObject2 = this.i) != null && jSONObject2.length() == 0)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("name", this.e);
            this.j.add(jSONObject4);
            JSONObject jSONObject5 = this.i;
            if (jSONObject5 != null) {
                jSONObject5.put("0", jSONObject4);
            }
            return this.j;
        }
        ArrayList arrayList2 = new ArrayList();
        boolean z = arrayList == null || arrayList.isEmpty();
        int length = jSONArrayNames.length();
        for (int i = 0; i < length; i++) {
            try {
                String strOptString = jSONArrayNames.optString(i);
                JSONObject jSONObject6 = this.i;
                JSONObject jSONObjectOptJSONObject = jSONObject6 != null ? jSONObject6.optJSONObject(strOptString) : null;
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("name", "");
                    if (z) {
                        Intrinsics.checkNotNull(strOptString2);
                        String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        arrayList2.add(new a(lowerCase, jSONObjectOptJSONObject));
                    } else {
                        Intrinsics.checkNotNull(strOptString2);
                        Intrinsics.checkNotNull(arrayList);
                        if (strOptString2.length() != 0) {
                            char lowerCase2 = Character.toLowerCase(strOptString2.charAt(0));
                            if ((arrayList.contains("A_F") && 'a' <= lowerCase2 && lowerCase2 < 'g') || ((arrayList.contains("G_L") && 'g' <= lowerCase2 && lowerCase2 < 'm') || ((arrayList.contains("M_R") && 'm' <= lowerCase2 && lowerCase2 < 's') || (arrayList.contains("S_Z") && 's' <= lowerCase2 && lowerCase2 < '{')))) {
                                Intrinsics.checkNotNull(strOptString2);
                                String lowerCase3 = strOptString2.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                arrayList2.add(new a(lowerCase3, jSONObjectOptJSONObject));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                OTLogger.c("TVVendorlist", "error while constructing VL json object lists,err : " + e);
            }
        }
        if (arrayList2.size() > 1) {
            CollectionsKt.sortWith(arrayList2, new c());
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((a) it.next()).a());
        }
        ArrayList<JSONObject> arrayList4 = new ArrayList<>(arrayList3);
        this.j = arrayList4;
        return arrayList4;
    }

    public final int getItemCount() {
        return this.j.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        b bVar = (b) viewHolder;
        Intrinsics.checkNotNullParameter(bVar, "holder");
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.h) {
            ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
        }
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final void a(final b bVar) {
        n nVarT;
        Intrinsics.checkNotNullParameter(bVar, "holder");
        final int adapterPosition = bVar.getAdapterPosition();
        OTLogger.e("TVVendorlist", "filtered vendors count " + this.j.size());
        JSONObject jSONObject = this.i;
        final String str = "";
        if ((jSONObject != null ? jSONObject.names() : null) != null) {
            try {
                bVar.setIsRecyclable(false);
                JSONObject jSONObject2 = this.j.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "get(...)");
                JSONObject jSONObject3 = jSONObject2;
                String strOptString = jSONObject3.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                try {
                    bVar.b().setText(jSONObject3.getString("name"));
                    if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.f)) {
                        bVar.b().setTextAlignment(5);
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
        if (uVar != null && (nVarT = uVar.t()) != null) {
            String strB = nVarT.b();
            if (strB != null) {
                Intrinsics.checkNotNull(strB);
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    bVar.b().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, strB));
                }
            }
            String strA = nVarT.a();
            if (strA != null) {
                Intrinsics.checkNotNull(strA);
                if (strA.length() <= 0) {
                    strA = null;
                }
                if (strA != null) {
                    bVar.a().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, strA));
                }
            }
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.d(this.f)) {
            View view = ((RecyclerView.ViewHolder) bVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, R$id.vl_accessibility_focus_bridge_left);
            if (bVar.getAdapterPosition() == this.j.size() - 1) {
                if (this.m) {
                    ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusDownId(R$id.vl_accessibility_focus_bridge_down);
                } else {
                    View view2 = ((RecyclerView.ViewHolder) bVar).itemView;
                    view2.setNextFocusDownId(view2.getId());
                }
                View view3 = ((RecyclerView.ViewHolder) bVar).itemView;
                view3.setNextFocusForwardId(view3.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                View view4 = ((RecyclerView.ViewHolder) bVar).itemView;
                a0.d dVar = this.o;
                Integer numA = dVar != null ? dVar.a() : null;
                Intrinsics.checkNotNull(numA);
                view4.setNextFocusUpId(numA.intValue());
            }
        }
        ((RecyclerView.ViewHolder) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z) {
                k.a(this.f$0, str, adapterPosition, bVar, view5, z);
            }
        });
        ((RecyclerView.ViewHolder) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view5, int i, KeyEvent keyEvent) {
                return k.a(this.f$0, bVar, view5, i, keyEvent);
            }
        });
    }

    public static final void a(k kVar, String str, int i, b bVar, View view, boolean z) {
        n nVar;
        String str2;
        n nVar2;
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$finalVendorId");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        if (z) {
            kVar.b.a(i, str);
            u uVar = kVar.l;
            if (uVar != null && (nVar2 = uVar.O) != null) {
                String str3 = nVar2.d;
                if (str3 != null) {
                    Intrinsics.checkNotNull(str3);
                    if (str3.length() <= 0) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str3));
                    }
                }
                String str4 = nVar2.c;
                if (str4 != null) {
                    Intrinsics.checkNotNull(str4);
                    str2 = str4.length() > 0 ? str4 : null;
                    if (str2 != null) {
                        bVar.b.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
                    }
                }
            }
            if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == kVar.h) {
                return;
            }
            kVar.h = bVar.getAdapterPosition();
            return;
        }
        u uVar2 = kVar.l;
        if (uVar2 == null || (nVar = uVar2.O) == null) {
            return;
        }
        String str5 = nVar.b;
        if (str5 != null) {
            Intrinsics.checkNotNull(str5);
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 != null) {
                bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str5));
            }
        }
        String str6 = nVar.a;
        if (str6 != null) {
            Intrinsics.checkNotNull(str6);
            str2 = str6.length() > 0 ? str6 : null;
            if (str2 != null) {
                bVar.b.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
            }
        }
    }

    public static final boolean a(k kVar, b bVar, View view, int i, KeyEvent keyEvent) {
        n nVar;
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 22) {
            kVar.h = bVar.getAdapterPosition();
            kVar.b.h();
            u uVar = kVar.l;
            if (uVar != null && (nVar = uVar.O) != null) {
                String str = nVar.f;
                if (str != null) {
                    Intrinsics.checkNotNull(str);
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str));
                    }
                }
                String str2 = nVar.e;
                if (str2 != null) {
                    Intrinsics.checkNotNull(str2);
                    String str3 = str2.length() > 0 ? str2 : null;
                    if (str3 != null) {
                        bVar.b.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                    }
                }
            }
            return true;
        }
        if (bVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 25) {
            kVar.b.e();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 23) {
            kVar.b.getClass();
            return true;
        }
        if (bVar.getAdapterPosition() != kVar.j.size() - 1 || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 26) {
            return false;
        }
        if (kVar.m) {
            a0.e eVar = kVar.n;
            if (eVar != null) {
                eVar.invoke();
            }
            return true;
        }
        ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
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
