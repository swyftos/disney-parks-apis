package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends RecyclerView.Adapter<a> {
    public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e a;
    public final Context b;
    public final OTConfiguration c;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a d;
    public final OTPublishersHeadlessSDK e;
    public final JSONArray f;
    public String g;
    public Boolean h;
    public Boolean i;
    public Boolean j;
    public boolean k;
    public final boolean l;
    public boolean m;
    public final com.onetrust.otpublishers.headless.Internal.Event.a n;
    public String o;
    public final String p;
    public final t q;
    public final String r;
    public final String s;
    public final String t;
    public final boolean u;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b v;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final TextView f;
        public final TextView g;
        public final TextView h;
        public final SwitchCompat i;
        public final SwitchCompat j;
        public final SwitchCompat k;
        public final View l;
        public final LinearLayout m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.view_iab_illustration);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_consent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_legit_Int);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.sub_group_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.pc_details_group_vendor_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.sub_group_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.alwaysActiveTextChild);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.alwaysActiveText_non_iab);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.h = (TextView) viewFindViewById8;
            SwitchCompat switchCompatFindViewById = view.findViewById(R.id.consent_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.i = switchCompatFindViewById;
            SwitchCompat switchCompatFindViewById2 = view.findViewById(R.id.legitInt_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
            this.j = switchCompatFindViewById2;
            SwitchCompat switchCompatFindViewById3 = view.findViewById(R.id.consent_toggle_non_iab);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById3, "findViewById(...)");
            this.k = switchCompatFindViewById3;
            View viewFindViewById9 = view.findViewById(R.id.item_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.l = viewFindViewById9;
            View viewFindViewById10 = view.findViewById(R.id.group_name_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.m = (LinearLayout) viewFindViewById10;
        }

        public final TextView a() {
            return this.g;
        }

        public final TextView b() {
            return this.h;
        }

        public final TextView c() {
            return this.b;
        }

        public final TextView d() {
            return this.e;
        }

        public final TextView e() {
            return this.a;
        }

        public final View f() {
            return this.l;
        }

        public final TextView g() {
            return this.c;
        }

        public final LinearLayout h() {
            return this.m;
        }

        public final SwitchCompat i() {
            return this.i;
        }

        public final SwitchCompat j() {
            return this.k;
        }

        public final TextView k() {
            return this.f;
        }

        public final SwitchCompat l() {
            return this.j;
        }

        public final TextView m() {
            return this.d;
        }
    }

    public c(com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar, Context context, int i, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eVar, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "pcDetailDataConfig");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(jSONObject, "groupJson");
        this.a = eVar;
        this.b = context;
        this.c = oTConfiguration;
        this.d = aVar;
        this.e = oTPublishersHeadlessSDK;
        this.f = jSONObject.optJSONArray("children");
        this.l = aVar.b;
        this.n = new com.onetrust.otpublishers.headless.Internal.Event.a();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = aVar.n;
        this.p = bVar != null ? bVar.b : null;
        t tVar = aVar.l;
        this.q = tVar;
        this.r = tVar != null ? tVar.e : null;
        this.s = tVar != null ? tVar.c : null;
        this.t = tVar != null ? tVar.d : null;
        this.u = true;
    }

    public static final void c(JSONObject jSONObject, c cVar, a aVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            cVar.e.updatePurposeConsent(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.a(string);
            bVar.a(z ? 1 : 0);
            n.a(bVar, cVar.n);
            if (z) {
                n.a(cVar.b, aVar.k, cVar.r, cVar.s);
            } else {
                n.a(cVar.b, aVar.k, cVar.r, cVar.t);
            }
        } catch (JSONException e) {
            OTLogger.c("OTPCDetailsAdapter", "Error while updating consent status " + e.getMessage());
        }
    }

    public final void a(TextView textView, C c) {
        String str;
        Typeface otTypeFaceMap;
        if (c.f == 0) {
            textView.setText(c.e);
            String str2 = c.c;
            if (str2 != null && str2.length() != 0) {
                textView.setTextColor(Color.parseColor(c.c));
            }
            i iVar = c.a;
            Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
            OTConfiguration oTConfiguration = this.c;
            String str3 = iVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
                int iA = i.a(textView, iVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                    l.a(textView, iA);
                } else {
                    textView.setTypeface(Typeface.create(iVar.a, iA));
                }
            } else {
                textView.setTypeface(otTypeFaceMap);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b) && (str = iVar.b) != null) {
                textView.setTextSize(Float.parseFloat(str));
            }
            n.a(textView, c.b);
        }
    }

    public final void b(TextView textView, C c) {
        Typeface otTypeFaceMap;
        textView.setTextColor(Color.parseColor(c.c));
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.c;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                l.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        String str2 = iVar.b;
        if (str2 != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        String str3 = c.b;
        if (str3 != null) {
            Integer intOrNull = StringsKt.toIntOrNull(str3);
            textView.setTextAlignment(intOrNull != null ? intOrNull.intValue() : textView.getTextAlignment());
        }
    }

    public final int getItemCount() {
        JSONArray jSONArray = this.f;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_preference_center_details_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onBindViewHolder(a aVar, int i) {
        long j;
        u uVarB;
        u uVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarF;
        C cB;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar;
        String str;
        C cB2;
        String strB;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2;
        Boolean bool;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            b(aVar);
            com.onetrust.otpublishers.headless.cmp.constants.a.a(this.f, "subGroupsArray");
            JSONArray jSONArray = this.f;
            JSONObject jSONObjectOptJSONObject = jSONArray != null ? jSONArray.optJSONObject(aVar.getAdapterPosition()) : null;
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVarA = com.onetrust.otpublishers.headless.cmp.f.a(jSONObjectOptJSONObject);
            this.v = bVarA;
            boolean zC = bVarA.c();
            this.k = zC;
            this.h = Boolean.valueOf(zC);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.v;
            Boolean boolValueOf = bVar3 != null ? Boolean.valueOf(bVar3.a()) : null;
            String str2 = "";
            if (boolValueOf == null) {
                OTLogger.c("SafeUnWrapUtil", "Unexpected null: purposeData.hasConsentOptOut is null");
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                j = 0;
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    boolValueOf = (Boolean) "";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    boolValueOf = (Boolean) 0;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf = Boolean.FALSE;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    boolValueOf = (Boolean) Double.valueOf(0.0d);
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    boolValueOf = (Boolean) Float.valueOf(0.0f);
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        throw new IllegalStateException("No default value for type: " + Reflection.getOrCreateKotlinClass(Boolean.class));
                    }
                    boolValueOf = (Boolean) 0L;
                }
            } else {
                j = 0;
            }
            boolean zBooleanValue = boolValueOf.booleanValue();
            this.m = zBooleanValue;
            this.i = Boolean.valueOf(this.k || zBooleanValue);
            JSONArray jSONArray2 = this.f;
            this.j = Boolean.valueOf((jSONArray2 != null ? jSONArray2.length() : 0) != 0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.v;
            String strE = bVar4 != null ? bVar4.e() : null;
            if (strE == null) {
                OTLogger.c("SafeUnWrapUtil", "Unexpected null: purposeData.type is null");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strE = "";
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    strE = (String) 0;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    strE = (String) Boolean.FALSE;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    strE = (String) Double.valueOf(0.0d);
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    strE = (String) Float.valueOf(0.0f);
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        throw new IllegalStateException("No default value for type: " + Reflection.getOrCreateKotlinClass(String.class));
                    }
                    strE = (String) Long.valueOf(j);
                }
            }
            this.g = strE;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.v;
            Boolean boolValueOf2 = bVar5 != null ? Boolean.valueOf(bVar5.c()) : null;
            if (boolValueOf2 == null) {
                OTLogger.c("SafeUnWrapUtil", "Unexpected null: purposeData.hasLegIntOptOut is null");
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    bool = (Boolean) "";
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    bool = (Boolean) 0;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    bool = Boolean.FALSE;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    bool = (Boolean) Double.valueOf(0.0d);
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    bool = (Boolean) Float.valueOf(0.0f);
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        throw new IllegalStateException("No default value for type: " + Reflection.getOrCreateKotlinClass(Boolean.class));
                    }
                    bool = (Boolean) Long.valueOf(j);
                }
                boolValueOf2 = bool;
            }
            boolean zBooleanValue2 = boolValueOf2.booleanValue();
            if (this.l && (bVar2 = this.v) != null && bVar2.f) {
                aVar.c.setVisibility(0);
            } else {
                aVar.c.setVisibility(8);
            }
            String strOptString = jSONObjectOptJSONObject.optString("groupName");
            aVar.m().setText(strOptString);
            ViewCompat.setAccessibilityHeading(aVar.m(), true);
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.b)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.b, strOptString, aVar.h(), R.id.consent_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.b, strOptString, aVar.h(), R.id.legitInt_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.b, strOptString, aVar.h(), R.id.consent_toggle_non_iab);
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("groupDescription");
            if (jSONObjectOptJSONObject.has("descriptionLegal")) {
                this.o = jSONObjectOptJSONObject.getString("descriptionLegal");
            }
            t tVar = this.q;
            if (tVar != null && (cB2 = tVar.b()) != null && (strB = cB2.b()) != null) {
                str2 = strB;
            }
            aVar.a().setText(str2);
            aVar.b().setText(str2);
            Intrinsics.checkNotNull(strOptString2);
            a(aVar, strOptString2);
            a(aVar);
            c(aVar, jSONObjectOptJSONObject);
            b(aVar, jSONObjectOptJSONObject);
            if (aVar.j.getVisibility() == 0 && (bVar = this.v) != null && (str = bVar.h) != null) {
                boolean z = this.e.getPurposeLegitInterestLocal(str) == 1;
                aVar.j.setChecked(z);
                n.a(this.b, aVar.j, this.r, z ? this.s : this.t);
            }
            a(aVar, jSONObjectOptJSONObject);
            String strOptString3 = jSONObjectOptJSONObject.optString("groupDescription");
            if (strOptString3 == null || strOptString3.length() == 0) {
                aVar.f.setVisibility(8);
            } else {
                aVar.f.setVisibility(0);
            }
            a(aVar, jSONObjectOptJSONObject, zBooleanValue2);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.v;
            if (bVar6 != null) {
                boolean zF = bVar6.f();
                TextView textViewA = aVar.a();
                TextView textViewC = aVar.c();
                if (zF && str2.length() == 0) {
                    textViewA.setVisibility(8);
                    textViewC.setVisibility(8);
                }
            }
            if (this.l) {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar7 = this.v;
                if (bVar7 != null && bVar7.g()) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar8 = this.v;
                    if (bVar8 != null && bVar8.b()) {
                        aVar.e().setVisibility(0);
                    }
                }
            }
            t tVar2 = this.q;
            if (tVar2 != null && (lVarF = tVar2.f()) != null && (cB = lVarF.b()) != null) {
                a(aVar.e(), cB);
            }
            if (this.u) {
                aVar.e().setPaintFlags(aVar.e().getPaintFlags() | 8);
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.d;
            String strU = (aVar2 == null || (uVarB2 = aVar2.b()) == null) ? null : uVarB2.u();
            if (!(strU == null || strU.length() == 0)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(strU, aVar.e());
            }
            TextView textViewE = aVar.e();
            String string = aVar.e().getText().toString();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.d;
            textViewE.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(string, (aVar3 == null || (uVarB = aVar3.b()) == null) ? null : uVarB.t()));
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }

    public static final void c(c cVar, JSONObject jSONObject, a aVar, View view) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("parent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = jSONObject.optString("groupId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            cVar.a(string, strOptString, aVar.j().isChecked(), false);
        } catch (JSONException e) {
            OTLogger.c("OTPCDetailsAdapter", "Error while setting parent status " + e.getMessage());
        }
    }

    public static final void b(JSONObject jSONObject, c cVar, a aVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            cVar.e.updatePurposeConsent(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.a(string);
            bVar.a(z ? 1 : 0);
            n.a(bVar, cVar.n);
            if (z) {
                n.a(cVar.b, aVar.i(), cVar.r, cVar.s);
            } else {
                n.a(cVar.b, aVar.i(), cVar.r, cVar.t);
            }
        } catch (JSONException e) {
            OTLogger.c("OTPCDetailsAdapter", "Error while updating consent status " + e.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    public final void a(a aVar, JSONObject jSONObject, boolean z) {
        Boolean bool = this.j;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            TextView textView = aVar.d;
            View view = aVar.l;
            textView.setVisibility(0);
            if (view != null) {
                view.setVisibility(0);
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.v;
            if (bVar != null && bVar.a) {
                if (this.l) {
                    aVar.i.setVisibility(8);
                    aVar.j.setVisibility(8);
                    aVar.b.setVisibility(0);
                    aVar.c.setVisibility(8);
                    aVar.g.setVisibility(0);
                } else {
                    aVar.i.setVisibility(8);
                    aVar.g.setVisibility(8);
                    aVar.h.setVisibility(0);
                    aVar.b.setVisibility(8);
                }
            } else {
                if (this.k && ((Intrinsics.areEqual(this.g, "IAB2_PURPOSE") || Intrinsics.areEqual(this.g, "IAB2V2_PURPOSE")) && Intrinsics.areEqual(this.h, bool2))) {
                    aVar.j.setVisibility(0);
                    aVar.c.setVisibility(0);
                } else {
                    aVar.j.setVisibility(8);
                    aVar.c.setVisibility(8);
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.v;
                if (bVar2 != null && bVar2.a && Intrinsics.areEqual(bVar2.k, "COOKIE")) {
                    if (this.l) {
                        aVar.i.setVisibility(8);
                        aVar.g.setVisibility(0);
                    } else {
                        aVar.i.setVisibility(8);
                        aVar.g.setVisibility(8);
                        aVar.h.setVisibility(0);
                        aVar.b.setVisibility(8);
                    }
                } else if (this.m) {
                    if (this.l) {
                        aVar.i.setVisibility(0);
                        aVar.g.setVisibility(8);
                    } else {
                        aVar.i.setVisibility(8);
                        aVar.g.setVisibility(8);
                        aVar.k.setVisibility(0);
                        aVar.h.setVisibility(8);
                        aVar.b.setVisibility(8);
                    }
                } else {
                    aVar.i.setVisibility(8);
                    aVar.b.setVisibility(8);
                    aVar.g.setVisibility(8);
                    aVar.h.setVisibility(8);
                }
            }
            if (!Intrinsics.areEqual(this.i, bool2)) {
                aVar.i.setVisibility(8);
                aVar.j.setVisibility(8);
                aVar.c.setVisibility(8);
                aVar.b.setVisibility(8);
                aVar.g.setVisibility(8);
                aVar.h.setVisibility(8);
                aVar.k.setVisibility(8);
            } else if (z) {
                String strOptString = jSONObject.optString("groupId", "");
                List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
                if ((strOptString.startsWith("IABV2_") || strOptString.startsWith("IAB2V2_")) && Intrinsics.areEqual(this.h, bool2)) {
                    aVar.j.setVisibility(0);
                    aVar.c.setVisibility(0);
                } else {
                    aVar.j.setVisibility(8);
                    aVar.c.setVisibility(8);
                }
            } else {
                aVar.j.setVisibility(8);
                aVar.c.setVisibility(8);
            }
            String strOptString2 = jSONObject.optString("vendorsLinkedInfo");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                n.b(this.b, aVar.e, strOptString2);
                aVar.e.setVisibility(0);
                return;
            } else {
                aVar.e.setVisibility(8);
                return;
            }
        }
        aVar.d.setVisibility(8);
        aVar.f.setVisibility(8);
        aVar.i.setVisibility(8);
        aVar.j.setVisibility(8);
        aVar.c.setVisibility(8);
        aVar.b.setVisibility(8);
        aVar.g.setVisibility(8);
        aVar.h.setVisibility(8);
        aVar.k.setVisibility(8);
    }

    public final void c(final a aVar, final JSONObject jSONObject) {
        aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.b(this.f$0, jSONObject, aVar, view);
            }
        });
        aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.c(this.f$0, jSONObject, aVar, view);
            }
        });
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.a(this.f$0, jSONObject, view);
            }
        });
    }

    public static final void b(c cVar, JSONObject jSONObject, a aVar, View view) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("parent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = jSONObject.optString("groupId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            cVar.a(string, strOptString, aVar.i().isChecked(), false);
        } catch (JSONException e) {
            OTLogger.c("OTPCDetailsAdapter", "Error while setting parent status " + e.getMessage());
        }
    }

    public final void b(a aVar) {
        try {
            if (this.q != null) {
                TextView textViewM = aVar.m();
                C cM = this.q.m();
                Intrinsics.checkNotNullExpressionValue(cM, "getSubTitleTextProperty(...)");
                a(textViewM, cM);
                TextView textViewK = aVar.k();
                C cN = this.q.n();
                Intrinsics.checkNotNullExpressionValue(cN, "getSummaryTitleDescriptionTextProperty(...)");
                a(textViewK, cN);
                TextView textViewD = aVar.d();
                C cN2 = this.q.n();
                Intrinsics.checkNotNullExpressionValue(cN2, "getSummaryTitleDescriptionTextProperty(...)");
                b(textViewD, cN2);
                TextView textViewC = aVar.c();
                C cE = this.q.e();
                Intrinsics.checkNotNullExpressionValue(cE, "getConsentTitleTextProperty(...)");
                a(textViewC, cE);
                TextView textViewG = aVar.g();
                C cI = this.q.i();
                Intrinsics.checkNotNullExpressionValue(cI, "getLegitInterestTitleTextProperty(...)");
                a(textViewG, cI);
                TextView textViewA = aVar.a();
                C cB = this.q.b();
                Intrinsics.checkNotNullExpressionValue(cB, "getAlwaysActiveTextProperty(...)");
                a(textViewA, cB);
                TextView textViewB = aVar.b();
                C cB2 = this.q.b();
                Intrinsics.checkNotNullExpressionValue(cB2, "getAlwaysActiveTextProperty(...)");
                a(textViewB, cB2);
                String strJ = this.q.j();
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strJ, aVar.f());
                if (aVar.getAdapterPosition() == 0) {
                    OTLogger.a("OT_Automation", "setLineBreakColor PC Detail Subgroups List: " + strJ);
                }
                String strB = this.q.e().b();
                aVar.i().setContentDescription(strB);
                aVar.j().setContentDescription(strB);
                aVar.l().setContentDescription(this.q.i().b());
            }
        } catch (IllegalArgumentException e) {
            OTLogger.c("OneTrust", "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
    }

    public final void b(final a aVar, final JSONObject jSONObject) {
        aVar.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                c.b(jSONObject, this, aVar, compoundButton, z);
            }
        });
        aVar.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                c.c(jSONObject, this, aVar, compoundButton, z);
            }
        });
    }

    public static final void a(c cVar, JSONObject jSONObject, a aVar, View view) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("parent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = jSONObject.optString("groupId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            cVar.a(string, strOptString, aVar.l().isChecked(), true);
        } catch (JSONException e) {
            OTLogger.c("OTPCDetailsAdapter", "Error while updating parent status " + e.getMessage());
        }
    }

    public static final void a(JSONObject jSONObject, c cVar, a aVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            cVar.e.updatePurposeLegitInterest(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.a(string);
            bVar.a(z ? 1 : 0);
            n.a(bVar, cVar.n);
            if (z) {
                n.a(cVar.b, aVar.l(), cVar.r, cVar.s);
            } else {
                n.a(cVar.b, aVar.l(), cVar.r, cVar.t);
            }
        } catch (JSONException e) {
            OTLogger.c("OTPCDetailsAdapter", "Error while updating LI status " + e.getMessage());
        }
    }

    public static final void a(c cVar, JSONObject jSONObject, View view) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d.q;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d dVarA = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d.a.a(cVar.c, jSONObject, cVar.d);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.e;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        dVarA.g = oTPublishersHeadlessSDK;
        if (dVarA.isAdded()) {
            return;
        }
        FragmentActivity fragmentActivity = cVar.b;
        FragmentActivity fragmentActivity2 = fragmentActivity instanceof FragmentActivity ? fragmentActivity : null;
        if (fragmentActivity2 != null) {
            dVarA.show(fragmentActivity2.getSupportFragmentManager().beginTransaction().remove(dVarA), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
    }

    public final void a(String str, boolean z) {
        JSONArray jSONArrayB = new K(this.b).b(str);
        OTLogger.d("OTPCDetailsAdapter", "SDK Ids of  : " + str + " is " + jSONArrayB);
        int length = jSONArrayB.length();
        for (int i = 0; i < length; i++) {
            try {
                this.e.updateSDKConsentStatus(jSONArrayB.get(i).toString(), z);
            } catch (JSONException e) {
                OTLogger.c("OneTrust", "Error in setting group sdk status " + e.getMessage());
            }
        }
    }

    public final void a(a aVar) {
        String str;
        com.onetrust.otpublishers.headless.cmp.constants.a.a(this.v, "purposeData");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.v;
        if (bVar == null || (str = bVar.h) == null) {
            return;
        }
        boolean z = this.e.getPurposeConsentLocal(str) == 1;
        if (this.l) {
            aVar.i.setChecked(z);
            n.a(this.b, aVar.i, this.r, z ? this.s : this.t);
        } else {
            aVar.k.setChecked(z);
            n.a(this.b, aVar.k, this.r, z ? this.s : this.t);
        }
    }

    public final void a(a aVar, String str) {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            aVar.f.setVisibility(0);
        } else {
            aVar.f.setVisibility(8);
        }
        n.b(this.b, aVar.f, str);
        if (StringsKt.equals(this.p, "legal", true)) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.v;
            if (Intrinsics.areEqual(bVar != null ? bVar.k : null, "COOKIE")) {
                n.b(this.b, aVar.f, str);
            } else {
                n.b(this.b, aVar.f, this.o);
            }
        }
    }

    public final void a(String str, String str2, boolean z, boolean z2) throws JSONException {
        int purposeConsentLocal;
        if (!z) {
            this.a.a(str, false, z2);
        } else {
            JSONArray jSONArray = this.f;
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = this.f.getJSONObject(i).getString("groupId");
                    if (z2) {
                        purposeConsentLocal = this.e.getPurposeLegitInterestLocal(string);
                    } else {
                        purposeConsentLocal = this.e.getPurposeConsentLocal(string);
                    }
                    if (purposeConsentLocal != 0) {
                    }
                }
                this.a.a(str, true, z2);
            }
        }
        a(str2, z);
    }

    public final void a(final a aVar, final JSONObject jSONObject) {
        aVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.a(this.f$0, jSONObject, aVar, view);
            }
        });
        aVar.j.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                c.a(jSONObject, this, aVar, compoundButton, z);
            }
        });
    }
}
