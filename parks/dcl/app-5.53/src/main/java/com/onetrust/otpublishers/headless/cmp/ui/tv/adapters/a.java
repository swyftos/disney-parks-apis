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
@SourceDebugExtension({"SMAP\nOTCMPTVGoogleVendorsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVGoogleVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVGoogleVendorsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1002#2,2:297\n1549#2:299\n1620#2,3:300\n1#3:303\n*S KotlinDebug\n*F\n+ 1 OTCMPTVGoogleVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVGoogleVendorsAdapter\n*L\n87#1:297,2\n88#1:299\n88#1:300,3\n*E\n"})
public final class a extends RecyclerView.Adapter<b> {
    public OTVendorUtils a;
    public final a0 b;
    public final OTPublishersHeadlessSDK c;
    public final FragmentActivity d;
    public int e;
    public JSONObject f;
    public ArrayList<JSONObject> g;
    public ArrayList<String> h;
    public u i;
    public boolean j;
    public a0.c k;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a$a, reason: collision with other inner class name */
    public static final class C0073a {
        public final String a;
        public final JSONObject b;

        public C0073a(String str, JSONObject jSONObject) {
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
            if (!(obj instanceof C0073a)) {
                return false;
            }
            C0073a c0073a = (C0073a) obj;
            return Intrinsics.areEqual(this.a, c0073a.a) && Intrinsics.areEqual(this.b, c0073a.b);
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

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OTCMPTVGoogleVendorsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVGoogleVendorsAdapter\n*L\n1#1,328:1\n87#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((C0073a) t).a, ((C0073a) t2).a);
        }
    }

    public a(OTVendorUtils oTVendorUtils, a0 a0Var, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(oTVendorUtils, "otVendorUtils");
        Intrinsics.checkNotNullParameter(a0Var, "mListener");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.a = oTVendorUtils;
        this.b = a0Var;
        this.c = oTPublishersHeadlessSDK;
        this.d = fragmentActivity;
        this.g = new ArrayList<>();
        this.a.refreshList(OTVendorListMode.GOOGLE);
        this.a.setVendorsListObject(OTVendorListMode.GOOGLE, a(), false);
    }

    public final void a(final b bVar) {
        n nVarT;
        Intrinsics.checkNotNullParameter(bVar, "holder");
        final int adapterPosition = bVar.getAdapterPosition();
        JSONObject jSONObject = this.f;
        final String str = "";
        if ((jSONObject != null ? jSONObject.names() : null) != null) {
            try {
                bVar.setIsRecyclable(false);
                JSONObject jSONObject2 = this.g.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "get(...)");
                JSONObject jSONObject3 = jSONObject2;
                String strOptString = jSONObject3.optString(DistributedTracing.NR_ID_ATTRIBUTE);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                try {
                    bVar.b().setText(jSONObject3.getString("name"));
                    if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.d)) {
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
        u uVar = this.i;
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
                String str2 = strA.length() > 0 ? strA : null;
                if (str2 != null) {
                    bVar.a().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
                }
            }
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.d(this.d)) {
            View view = ((RecyclerView.ViewHolder) bVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, R$id.vl_accessibility_focus_bridge_left);
            if (bVar.getAdapterPosition() == this.g.size() - 1) {
                if (this.j) {
                    ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusDownId(R$id.vl_accessibility_focus_bridge_down);
                } else {
                    View view2 = ((RecyclerView.ViewHolder) bVar).itemView;
                    view2.setNextFocusDownId(view2.getId());
                }
                View view3 = ((RecyclerView.ViewHolder) bVar).itemView;
                view3.setNextFocusForwardId(view3.getId());
            }
            if (bVar.getAdapterPosition() == 0) {
                ((RecyclerView.ViewHolder) bVar).itemView.setNextFocusUpId(R$id.vl_list_filter_accessibility_focus_bridge);
            }
        }
        ((RecyclerView.ViewHolder) bVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                a.a(this.f$0, str, adapterPosition, bVar, view4, z);
            }
        });
        ((RecyclerView.ViewHolder) bVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view4, int i, KeyEvent keyEvent) {
                return a.a(this.f$0, bVar, view4, i, keyEvent);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cc A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #0 {Exception -> 0x0067, blocks: (B:25:0x005a, B:27:0x0062, B:33:0x006f, B:35:0x0079, B:38:0x0087, B:44:0x00a0, B:49:0x00af, B:54:0x00be, B:59:0x00cc), top: B:74:0x005a }] */
    public final ArrayList<JSONObject> b() {
        JSONObject jSONObject;
        this.a.setVendorsListObject(OTVendorListMode.GOOGLE, a(), false);
        JSONObject vendorsListObject = this.a.getVendorsListObject(OTVendorListMode.GOOGLE);
        if (vendorsListObject == null) {
            vendorsListObject = new JSONObject();
        }
        this.f = vendorsListObject;
        this.g = new ArrayList<>();
        ArrayList<String> arrayList = this.h;
        JSONObject jSONObject2 = this.f;
        JSONArray jSONArrayNames = jSONObject2 != null ? jSONObject2.names() : null;
        if (jSONArrayNames == null || ((jSONObject = this.f) != null && jSONObject.length() == 0)) {
            OTLogger.c("TVGoogleVendors", "setVendorListObject: Vendor data is empty");
            return this.g;
        }
        ArrayList arrayList2 = new ArrayList();
        boolean z = arrayList == null || arrayList.isEmpty();
        int length = jSONArrayNames.length();
        for (int i = 0; i < length; i++) {
            try {
                String strOptString = jSONArrayNames.optString(i);
                JSONObject jSONObject3 = this.f;
                JSONObject jSONObjectOptJSONObject = jSONObject3 != null ? jSONObject3.optJSONObject(strOptString) : null;
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("name", "");
                    if (z) {
                        Intrinsics.checkNotNull(strOptString2);
                        String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        arrayList2.add(new C0073a(lowerCase, jSONObjectOptJSONObject));
                    } else {
                        Intrinsics.checkNotNull(strOptString2);
                        Intrinsics.checkNotNull(arrayList);
                        if (strOptString2.length() != 0) {
                            char lowerCase2 = Character.toLowerCase(strOptString2.charAt(0));
                            if ((arrayList.contains("A_F") && 'a' <= lowerCase2 && lowerCase2 < 'g') || ((arrayList.contains("G_L") && 'g' <= lowerCase2 && lowerCase2 < 'm') || ((arrayList.contains("M_R") && 'm' <= lowerCase2 && lowerCase2 < 's') || (arrayList.contains("S_Z") && 's' <= lowerCase2 && lowerCase2 < '{')))) {
                                Intrinsics.checkNotNull(strOptString2);
                                String lowerCase3 = strOptString2.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                arrayList2.add(new C0073a(lowerCase3, jSONObjectOptJSONObject));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                OTLogger.c("TVGoogleVendors", "error while constructing VL json object lists,err : " + e);
            }
        }
        if (arrayList2.size() > 1) {
            CollectionsKt.sortWith(arrayList2, new c());
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C0073a) it.next()).a());
        }
        ArrayList<JSONObject> arrayList4 = new ArrayList<>(arrayList3);
        this.g = arrayList4;
        return arrayList4;
    }

    public final int getItemCount() {
        return this.g.size();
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
        if (bVar.getAdapterPosition() == this.e) {
            ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
        }
    }

    public static final void a(a aVar, String str, int i, b bVar, View view, boolean z) {
        n nVar;
        String str2;
        n nVar2;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$finalVendorId");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        if (z) {
            aVar.b.a(i, str);
            u uVar = aVar.i;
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
            if (bVar.getAdapterPosition() == -1 || bVar.getAdapterPosition() == aVar.e) {
                return;
            }
            aVar.e = bVar.getAdapterPosition();
            return;
        }
        u uVar2 = aVar.i;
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

    public static final boolean a(a aVar, b bVar, View view, int i, KeyEvent keyEvent) {
        n nVar;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 22) {
            aVar.e = bVar.getAdapterPosition();
            aVar.b.h();
            u uVar = aVar.i;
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
            aVar.b.e();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 23) {
            aVar.b.getClass();
            return true;
        }
        if (bVar.getAdapterPosition() != aVar.g.size() - 1 || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 26) {
            return false;
        }
        if (aVar.j) {
            a0.c cVar = aVar.k;
            if (cVar != null) {
                cVar.invoke();
            }
            return true;
        }
        ((RecyclerView.ViewHolder) bVar).itemView.requestFocus();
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
