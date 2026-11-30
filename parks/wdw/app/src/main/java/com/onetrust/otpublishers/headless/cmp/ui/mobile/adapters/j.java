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
import androidx.core.view.r0;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPPCDetailsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCDetailsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTCMPPCDetailsAdapter\n+ 2 SafeUnWrapUtil.kt\ncom/onetrust/otpublishers/headless/cmp/constants/SafeUnWrapUtil\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,787:1\n58#2,14:788\n58#2,14:802\n58#2,14:816\n58#2,14:830\n1#3:844\n*S KotlinDebug\n*F\n+ 1 OTCMPPCDetailsAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/adapters/OTCMPPCDetailsAdapter\n*L\n108#1:788,14\n110#1:802,14\n113#1:816,14\n114#1:830,14\n*E\n"})
public final class j extends RecyclerView.h<a> {

    @NotNull
    public final x a;

    @NotNull
    public final Context b;

    @Nullable
    public final OTConfiguration c;

    @NotNull
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a d;

    @NotNull
    public final OTPublishersHeadlessSDK e;

    @Nullable
    public final JSONArray f;

    @Nullable
    public String g;

    @Nullable
    public Boolean h;

    @Nullable
    public Boolean i;

    @Nullable
    public Boolean j;
    public boolean k;
    public final boolean l;
    public boolean m;

    @NotNull
    public final com.onetrust.otpublishers.headless.Internal.Event.a n;

    @Nullable
    public String o;

    @Nullable
    public final String p;

    @Nullable
    public final y q;

    @Nullable
    public final String r;

    @Nullable
    public final String s;

    @Nullable
    public final String t;
    public final boolean u;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b v;

    public static final class a extends RecyclerView.g0 {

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
        public final SwitchCompat i;

        @NotNull
        public final SwitchCompat j;

        @NotNull
        public final SwitchCompat k;

        @NotNull
        public final View l;

        @NotNull
        public final LinearLayout m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.view_iab_illustration);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.tv_consent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.tv_legit_Int);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(mi0.d.sub_group_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.d = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(mi0.d.pc_details_group_vendor_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.e = (TextView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(mi0.d.sub_group_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.f = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(mi0.d.alwaysActiveTextChild);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.g = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(mi0.d.alwaysActiveText_non_iab);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.h = (TextView) viewFindViewById8;
            SwitchCompat switchCompatFindViewById = view.findViewById(mi0.d.consent_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.i = switchCompatFindViewById;
            SwitchCompat switchCompatFindViewById2 = view.findViewById(mi0.d.legitInt_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
            this.j = switchCompatFindViewById2;
            SwitchCompat switchCompatFindViewById3 = view.findViewById(mi0.d.consent_toggle_non_iab);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById3, "findViewById(...)");
            this.k = switchCompatFindViewById3;
            View viewFindViewById9 = view.findViewById(mi0.d.item_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.l = viewFindViewById9;
            View viewFindViewById10 = view.findViewById(mi0.d.group_name_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.m = (LinearLayout) viewFindViewById10;
        }

        @NotNull
        public final TextView c() {
            return this.g;
        }

        @NotNull
        public final TextView d() {
            return this.h;
        }

        @NotNull
        public final TextView e() {
            return this.b;
        }

        @NotNull
        public final TextView f() {
            return this.e;
        }

        @NotNull
        public final TextView g() {
            return this.a;
        }

        @NotNull
        public final View h() {
            return this.l;
        }

        @NotNull
        public final TextView i() {
            return this.c;
        }

        @NotNull
        public final LinearLayout j() {
            return this.m;
        }

        @NotNull
        public final SwitchCompat k() {
            return this.i;
        }

        @NotNull
        public final SwitchCompat l() {
            return this.k;
        }

        @NotNull
        public final TextView m() {
            return this.f;
        }

        @NotNull
        public final SwitchCompat n() {
            return this.j;
        }

        @NotNull
        public final TextView o() {
            return this.d;
        }
    }

    public j(@NotNull x xVar, @NotNull Context context, int i, @Nullable OTConfiguration oTConfiguration, @NotNull com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar, @NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(xVar, "listener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "pcDetailDataConfig");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(jSONObject, "groupJson");
        this.a = xVar;
        this.b = context;
        this.c = oTConfiguration;
        this.d = aVar;
        this.e = oTPublishersHeadlessSDK;
        this.f = jSONObject.optJSONArray("children");
        this.l = aVar.b;
        this.n = new com.onetrust.otpublishers.headless.Internal.Event.a();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = aVar.n;
        this.p = bVar != null ? bVar.b : null;
        y yVar = aVar.l;
        this.q = yVar;
        this.r = yVar != null ? yVar.e : null;
        this.s = yVar != null ? yVar.c : null;
        this.t = yVar != null ? yVar.d : null;
        this.u = true;
    }

    public static final void g0(j jVar, JSONObject jSONObject, View view) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o.q;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o oVarA = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.o.a.a(jVar.c, jSONObject, jVar.d);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = jVar.e;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        oVarA.g = oTPublishersHeadlessSDK;
        if (oVarA.isAdded()) {
            return;
        }
        r rVar = jVar.b;
        r rVar2 = rVar instanceof r ? rVar : null;
        if (rVar2 != null) {
            oVarA.show(rVar2.getSupportFragmentManager().r().u(oVarA), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
    }

    public static final void h0(j jVar, JSONObject jSONObject, a aVar, View view) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("parent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = jSONObject.optString("groupId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            jVar.i0(string, strOptString, aVar.n().isChecked(), true);
        } catch (JSONException e) {
            OTLogger.g("OTPCDetailsAdapter", "Error while updating parent status " + e.getMessage());
        }
    }

    public static final void k0(JSONObject jSONObject, j jVar, a aVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            jVar.e.updatePurposeLegitInterest(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b(string);
            bVar.a(z ? 1 : 0);
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, jVar.n);
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(jVar.b, aVar.n(), jVar.r, jVar.s);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(jVar.b, aVar.n(), jVar.r, jVar.t);
            }
        } catch (JSONException e) {
            OTLogger.g("OTPCDetailsAdapter", "Error while updating LI status " + e.getMessage());
        }
    }

    public static final void o0(j jVar, JSONObject jSONObject, a aVar, View view) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("parent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = jSONObject.optString("groupId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            jVar.i0(string, strOptString, aVar.k().isChecked(), false);
        } catch (JSONException e) {
            OTLogger.g("OTPCDetailsAdapter", "Error while setting parent status " + e.getMessage());
        }
    }

    public static final void p0(JSONObject jSONObject, j jVar, a aVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            jVar.e.updatePurposeConsent(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.b(string);
            bVar.a(z ? 1 : 0);
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, jVar.n);
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(jVar.b, aVar.k(), jVar.r, jVar.s);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(jVar.b, aVar.k(), jVar.r, jVar.t);
            }
        } catch (JSONException e) {
            OTLogger.g("OTPCDetailsAdapter", "Error while updating consent status " + e.getMessage());
        }
    }

    public static final void r0(j jVar, JSONObject jSONObject, a aVar, View view) {
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("parent");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = jSONObject.optString("groupId", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            jVar.i0(string, strOptString, aVar.l().isChecked(), false);
        } catch (JSONException e) {
            OTLogger.g("OTPCDetailsAdapter", "Error while setting parent status " + e.getMessage());
        }
    }

    public static final void s0(JSONObject jSONObject, j jVar, a aVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "$subGroupsArrayJSONObject");
        Intrinsics.checkNotNullParameter(jVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            jVar.e.updatePurposeConsent(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.b(string);
            bVar.a(z ? 1 : 0);
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, jVar.n);
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(jVar.b, aVar.k, jVar.r, jVar.s);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(jVar.b, aVar.k, jVar.r, jVar.t);
            }
        } catch (JSONException e) {
            OTLogger.g("OTPCDetailsAdapter", "Error while updating consent status " + e.getMessage());
        }
    }

    public final void b0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        String str;
        Typeface otTypeFaceMap;
        if (cVar.f == 0) {
            textView.setText(cVar.e);
            String str2 = cVar.c;
            if (str2 != null && str2.length() != 0) {
                textView.setTextColor(Color.parseColor(cVar.c));
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
            Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
            OTConfiguration oTConfiguration = this.c;
            String str3 = nVar.d;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
                int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
                if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                    com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
                } else {
                    textView.setTypeface(Typeface.create(nVar.a, iA));
                }
            } else {
                textView.setTypeface(otTypeFaceMap);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b) && (str = nVar.b) != null) {
                textView.setTextSize(Float.parseFloat(str));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
        }
    }

    public final void c0(a aVar) {
        String str;
        com.onetrust.otpublishers.headless.cmp.constants.a.a(this.v, "purposeData");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.v;
        if (bVar == null || (str = bVar.h) == null) {
            return;
        }
        boolean z = this.e.getPurposeConsentLocal(str) == 1;
        if (this.l) {
            aVar.i.setChecked(z);
            com.onetrust.otpublishers.headless.UI.Helper.m.m(this.b, aVar.i, this.r, z ? this.s : this.t);
        } else {
            aVar.k.setChecked(z);
            com.onetrust.otpublishers.headless.UI.Helper.m.m(this.b, aVar.k, this.r, z ? this.s : this.t);
        }
    }

    public final void d0(a aVar, String str) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            aVar.f.setVisibility(8);
        } else {
            aVar.f.setVisibility(0);
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.b, aVar.f, str);
        if (StringsKt.equals(this.p, "legal", true)) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.v;
            if (Intrinsics.areEqual(bVar != null ? bVar.k : null, "COOKIE")) {
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.b, aVar.f, str);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.b, aVar.f, this.o);
            }
        }
    }

    public final void e0(final a aVar, final JSONObject jSONObject) {
        aVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.h0(this.a, jSONObject, aVar, view);
            }
        });
        aVar.j.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                j.k0(jSONObject, this, aVar, compoundButton, z);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    public final void f0(a aVar, JSONObject jSONObject, boolean z) {
        Boolean bool = this.j;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            aVar.d.setVisibility(8);
            aVar.f.setVisibility(8);
            aVar.i.setVisibility(8);
            aVar.j.setVisibility(8);
            aVar.c.setVisibility(8);
            aVar.b.setVisibility(8);
            aVar.g.setVisibility(8);
            aVar.h.setVisibility(8);
            aVar.k.setVisibility(8);
            return;
        }
        TextView textView = aVar.d;
        View view = aVar.l;
        textView.setVisibility(0);
        if (view != null) {
            view.setVisibility(0);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.v;
        if (bVar == null || !bVar.a) {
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
            } else if (!this.m) {
                aVar.i.setVisibility(8);
                aVar.b.setVisibility(8);
                aVar.g.setVisibility(8);
                aVar.h.setVisibility(8);
            } else if (this.l) {
                aVar.i.setVisibility(0);
                aVar.g.setVisibility(8);
            } else {
                aVar.i.setVisibility(8);
                aVar.g.setVisibility(8);
                aVar.k.setVisibility(0);
                aVar.h.setVisibility(8);
                aVar.b.setVisibility(8);
            }
        } else if (this.l) {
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
        if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
            aVar.e.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.m.z(this.b, aVar.e, strOptString2);
            aVar.e.setVisibility(0);
        }
    }

    public final int getItemCount() {
        JSONArray jSONArray = this.f;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public final void i0(String str, String str2, boolean z, boolean z2) throws JSONException {
        boolean z3 = false;
        if (z) {
            JSONArray jSONArray = this.f;
            if (jSONArray != null) {
                int length = jSONArray.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z3 = true;
                        break;
                    }
                    String string = this.f.getJSONObject(i).getString("groupId");
                    if ((z2 ? this.e.getPurposeLegitInterestLocal(string) : this.e.getPurposeConsentLocal(string)) == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (z3) {
                    this.a.t0(str, true, z2);
                }
            }
        } else {
            this.a.t0(str, false, z2);
        }
        j0(str2, z);
    }

    public final void j0(String str, boolean z) {
        JSONArray jSONArrayH = new com.onetrust.otpublishers.headless.Internal.Helper.l(this.b).h(str);
        OTLogger.h("OTPCDetailsAdapter", "SDK Ids of  : " + str + " is " + jSONArrayH);
        int length = jSONArrayH.length();
        for (int i = 0; i < length; i++) {
            try {
                this.e.updateSDKConsentStatus(jSONArrayH.get(i).toString(), z);
            } catch (JSONException e) {
                OTLogger.g("OneTrust", "Error in setting group sdk status " + e.getMessage());
            }
        }
    }

    public final void l0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        textView.setTextColor(Color.parseColor(cVar.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.c;
        String str = nVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        String str2 = nVar.b;
        if (str2 != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        String str3 = cVar.b;
        if (str3 != null) {
            Integer intOrNull = StringsKt.toIntOrNull(str3);
            textView.setTextAlignment(intOrNull != null ? intOrNull.intValue() : textView.getTextAlignment());
        }
    }

    public final void m0(a aVar) {
        try {
            if (this.q != null) {
                TextView textViewO = aVar.o();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM = this.q.m();
                Intrinsics.checkNotNullExpressionValue(cVarM, "getSubTitleTextProperty(...)");
                b0(textViewO, cVarM);
                TextView textViewM = aVar.m();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarN = this.q.n();
                Intrinsics.checkNotNullExpressionValue(cVarN, "getSummaryTitleDescriptionTextProperty(...)");
                b0(textViewM, cVarN);
                TextView textViewF = aVar.f();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarN2 = this.q.n();
                Intrinsics.checkNotNullExpressionValue(cVarN2, "getSummaryTitleDescriptionTextProperty(...)");
                l0(textViewF, cVarN2);
                TextView textViewE = aVar.e();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = this.q.e();
                Intrinsics.checkNotNullExpressionValue(cVarE, "getConsentTitleTextProperty(...)");
                b0(textViewE, cVarE);
                TextView textViewI = aVar.i();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarI = this.q.i();
                Intrinsics.checkNotNullExpressionValue(cVarI, "getLegitInterestTitleTextProperty(...)");
                b0(textViewI, cVarI);
                TextView textViewC = aVar.c();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB = this.q.b();
                Intrinsics.checkNotNullExpressionValue(cVarB, "getAlwaysActiveTextProperty(...)");
                b0(textViewC, cVarB);
                TextView textViewD = aVar.d();
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2 = this.q.b();
                Intrinsics.checkNotNullExpressionValue(cVarB2, "getAlwaysActiveTextProperty(...)");
                b0(textViewD, cVarB2);
                String strJ = this.q.j();
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strJ, aVar.h());
                if (aVar.getAdapterPosition() == 0) {
                    OTLogger.c("OT_Automation", "setLineBreakColor PC Detail Subgroups List: " + strJ);
                }
                String strC = this.q.e().c();
                aVar.k().setContentDescription(strC);
                aVar.l().setContentDescription(strC);
                aVar.n().setContentDescription(this.q.i().c());
            }
        } catch (IllegalArgumentException e) {
            OTLogger.g("OneTrust", "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
    }

    public final void n0(final a aVar, final JSONObject jSONObject) {
        aVar.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                j.p0(jSONObject, this, aVar, compoundButton, z);
            }
        });
        aVar.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                j.s0(jSONObject, this, aVar, compoundButton, z);
            }
        });
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_preference_center_details_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void q0(final a aVar, final JSONObject jSONObject) {
        aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.o0(this.a, jSONObject, aVar, view);
            }
        });
        aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.r0(this.a, jSONObject, aVar, view);
            }
        });
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.g0(this.a, jSONObject, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0391  */
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull a aVar, int i) {
        String strC;
        boolean z;
        z zVarB;
        z zVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarF;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2;
        Boolean bool;
        Object objValueOf = Float.valueOf(0.0f);
        Object objValueOf2 = Double.valueOf(0.0d);
        Intrinsics.checkNotNullParameter(aVar, "holder");
        aVar.setIsRecyclable(false);
        try {
            m0(aVar);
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
            Class cls = Long.TYPE;
            Class cls2 = Float.TYPE;
            Class cls3 = Double.TYPE;
            Class cls4 = Boolean.TYPE;
            Class cls5 = Integer.TYPE;
            if (boolValueOf == null) {
                OTLogger.g("SafeUnWrapUtil", "Unexpected null: purposeData.hasConsentOptOut is null");
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    boolValueOf = (Boolean) "";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls5))) {
                    boolValueOf = (Boolean) 0;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                    boolValueOf = Boolean.FALSE;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                    boolValueOf = (Boolean) objValueOf2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                    boolValueOf = (Boolean) objValueOf;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                        throw new IllegalStateException("No default value for type: " + Reflection.getOrCreateKotlinClass(Boolean.class));
                    }
                    boolValueOf = (Boolean) 0L;
                }
            }
            boolean zBooleanValue = boolValueOf.booleanValue();
            this.m = zBooleanValue;
            this.i = Boolean.valueOf(this.k || zBooleanValue);
            JSONArray jSONArray2 = this.f;
            this.j = Boolean.valueOf((jSONArray2 != null ? jSONArray2.length() : 0) != 0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.v;
            String strE = bVar4 != null ? bVar4.e() : null;
            if (strE == null) {
                OTLogger.g("SafeUnWrapUtil", "Unexpected null: purposeData.type is null");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    strE = "";
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls5))) {
                    strE = (String) 0;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                    strE = (String) Boolean.FALSE;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                    strE = (String) objValueOf2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                    strE = (String) objValueOf;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                        throw new IllegalStateException("No default value for type: " + Reflection.getOrCreateKotlinClass(String.class));
                    }
                    strE = (String) 0L;
                }
            }
            this.g = strE;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.v;
            Boolean boolValueOf2 = bVar5 != null ? Boolean.valueOf(bVar5.c()) : null;
            if (boolValueOf2 == null) {
                OTLogger.g("SafeUnWrapUtil", "Unexpected null: purposeData.hasLegIntOptOut is null");
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    bool = (Boolean) "";
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls5))) {
                    boolValueOf2 = (Boolean) 0;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls4))) {
                    bool = Boolean.FALSE;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                    boolValueOf2 = (Boolean) objValueOf2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls2))) {
                    bool = (Boolean) objValueOf;
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                        throw new IllegalStateException("No default value for type: " + Reflection.getOrCreateKotlinClass(Boolean.class));
                    }
                    bool = (Boolean) 0L;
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
            aVar.o().setText(strOptString);
            r0.o0(aVar.o(), true);
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(this.b)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.b, strOptString, aVar.j(), mi0.d.consent_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.b, strOptString, aVar.j(), mi0.d.legitInt_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.b, strOptString, aVar.j(), mi0.d.consent_toggle_non_iab);
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("groupDescription");
            if (jSONObjectOptJSONObject.has("descriptionLegal")) {
                this.o = jSONObjectOptJSONObject.getString("descriptionLegal");
            }
            y yVar = this.q;
            if (yVar == null || (cVarB2 = yVar.b()) == null || (strC = cVarB2.c()) == null) {
                strC = "";
            }
            aVar.c().setText(strC);
            aVar.d().setText(strC);
            Intrinsics.checkNotNull(strOptString2);
            d0(aVar, strOptString2);
            c0(aVar);
            q0(aVar, jSONObjectOptJSONObject);
            n0(aVar, jSONObjectOptJSONObject);
            if (aVar.j.getVisibility() == 0 && (bVar = this.v) != null && (str = bVar.h) != null) {
                boolean z2 = this.e.getPurposeLegitInterestLocal(str) == 1;
                aVar.j.setChecked(z2);
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.b, aVar.j, this.r, z2 ? this.s : this.t);
            }
            e0(aVar, jSONObjectOptJSONObject);
            String strOptString3 = jSONObjectOptJSONObject.optString("groupDescription");
            if (strOptString3 == null || strOptString3.length() == 0) {
                aVar.f.setVisibility(8);
            } else {
                aVar.f.setVisibility(0);
            }
            f0(aVar, jSONObjectOptJSONObject, zBooleanValue2);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.v;
            if (bVar6 != null) {
                boolean zF = bVar6.f();
                TextView textViewC = aVar.c();
                TextView textViewE = aVar.e();
                if (zF && strC.length() == 0) {
                    textViewC.setVisibility(8);
                    textViewE.setVisibility(8);
                }
            }
            if (this.l) {
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar7 = this.v;
                if (bVar7 != null && bVar7.g()) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar8 = this.v;
                    if (bVar8 != null && bVar8.b()) {
                        z = false;
                        aVar.g().setVisibility(0);
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            y yVar2 = this.q;
            if (yVar2 != null && (qVarF = yVar2.f()) != null && (cVarB = qVarF.b()) != null) {
                b0(aVar.g(), cVarB);
            }
            if (this.u) {
                aVar.g().setPaintFlags(aVar.g().getPaintFlags() | 8);
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.d;
            String strH = (aVar2 == null || (zVarB2 = aVar2.b()) == null) ? null : zVarB2.H();
            if (!((strH == null || strH.length() == 0) ? true : z)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(strH, aVar.g());
            }
            TextView textViewG = aVar.g();
            String string = aVar.g().getText().toString();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.d;
            textViewG.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(string, (aVar3 == null || (zVarB = aVar3.b()) == null) ? null : zVarB.G()));
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error while rendering purpose items in Vendor detail screen " + e.getMessage());
        }
    }
}
