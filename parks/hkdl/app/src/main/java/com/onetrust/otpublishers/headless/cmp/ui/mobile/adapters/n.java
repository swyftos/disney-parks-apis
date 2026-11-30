package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class n extends RecyclerView.h<b> implements com.onetrust.otpublishers.headless.UI.a {
    public static JSONObject m = new JSONObject();
    public final Context a;
    public final OTPublishersHeadlessSDK b;
    public final com.onetrust.otpublishers.headless.Internal.Event.a c;
    public final a0 d;
    public final OTConfiguration e;
    public JSONArray f;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a g;
    public x h;
    public String i;
    public String j;
    public String k;
    public final z l;

    public static final class a {
        public static void a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
            n.m = jSONObject;
        }
    }

    public static final class b extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final TextView c;
        public final SwitchCompat d;
        public final ImageView e;
        public final View f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.X1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.d2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.J);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            SwitchCompat switchCompatFindViewById = view.findViewById(nh0.d.X0);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.d = switchCompatFindViewById;
            View viewFindViewById4 = view.findViewById(nh0.d.s5);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.e = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(nh0.d.L7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.f = viewFindViewById5;
        }

        public final TextView f() {
            return this.c;
        }

        public final SwitchCompat g() {
            return this.d;
        }

        public final TextView h() {
            return this.a;
        }

        public final TextView i() {
            return this.b;
        }

        public final View j() {
            return this.f;
        }

        public final ImageView k() {
            return this.e;
        }
    }

    public n(Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Internal.Event.a aVar, a0 a0Var, OTConfiguration oTConfiguration, JSONArray jSONArray, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(jSONArray, "groupMap");
        Intrinsics.checkNotNullParameter(aVar2, "pcData");
        this.a = context;
        this.b = oTPublishersHeadlessSDK;
        this.c = aVar;
        this.d = a0Var;
        this.e = oTConfiguration;
        this.f = jSONArray;
        this.g = aVar2;
        this.l = aVar2.k;
    }

    public static final void K(n nVar, int i, JSONObject jSONObject, View view) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNull(jSONObject);
        x xVar = nVar.h;
        if (xVar == null || !xVar.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putString("SUBGROUP_ARRAY", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONObject.optJSONArray("children"))) {
                bundle.putInt("PARENT_POSITION", i);
            }
            x xVar2 = nVar.h;
            if (xVar2 != null) {
                xVar2.setArguments(bundle);
            }
            x xVar3 = nVar.h;
            if (xVar3 != null) {
                xVar3.a = m;
            }
            if (xVar3 != null) {
                r rVar = nVar.a;
                Intrinsics.checkNotNull(rVar, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                xVar3.show(rVar.getSupportFragmentManager().r().u(xVar3), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            }
        }
    }

    public static final void L(JSONObject jSONObject, n nVar, b bVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            nVar.b.updatePurposeConsent(string, z);
            OTLogger.c("OTCMP", "updated consent of group : " + string + ":" + nVar.b.getPurposeConsentLocal(string));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar2.b(string);
            bVar2.a(z ? 1 : 0);
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar2, nVar.c);
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(nVar.a, bVar.g(), nVar.i, nVar.j);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(nVar.a, bVar.g(), nVar.i, nVar.k);
            }
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error while updating parent " + e.getMessage());
        }
    }

    public static final void M(JSONObject jSONObject, n nVar, b bVar, String str, View view) {
        Intrinsics.checkNotNullParameter(nVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        try {
            if (jSONObject.has("children")) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                boolean zIsChecked = bVar.g().isChecked();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = nVar.b;
                if (oTPublishersHeadlessSDK != null) {
                    new com.onetrust.otpublishers.headless.cmp.consent.a(nVar.a).f(jSONArray, zIsChecked, false, oTPublishersHeadlessSDK);
                }
            }
            boolean zIsChecked2 = bVar.g().isChecked();
            Intrinsics.checkNotNull(str);
            JSONArray jSONArrayH = new com.onetrust.otpublishers.headless.Internal.Helper.l(nVar.a).h(str);
            int length = jSONArrayH.length();
            for (int i = 0; i < length; i++) {
                nVar.b.updateSDKConsentStatus(jSONArrayH.get(i).toString(), zIsChecked2);
            }
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error in setting subgroup consent parent " + e.getMessage());
        }
    }

    public final void I(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str) {
        Typeface otTypeFaceMap;
        String str2;
        textView.setText(str);
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, cVar.c));
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b) && (str2 = cVar.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
        textView.setVisibility(cVar.f);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.e;
        String str3 = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    public final void J(b bVar, int i) {
        if (this.f.getJSONObject(i).getInt("consentToggleStatus") == 2) {
            bVar.d.setVisibility(8);
            bVar.c.setVisibility(0);
            return;
        }
        bVar.c.setVisibility(4);
        if (this.f.getJSONObject(i).getInt("consentToggleStatus") > -1) {
            bVar.d.setVisibility(0);
        } else {
            bVar.d.setVisibility(8);
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void N(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str) {
        Typeface otTypeFaceMap;
        String str2;
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.a, textView, str);
        String str3 = cVar.c;
        if (str3 != null && str3.length() != 0) {
            textView.setTextColor(Color.parseColor(cVar.c));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b) && (str2 = cVar.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.e;
        String str4 = nVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str4) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str4)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
            com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(nVar.a, iA));
        }
    }

    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        try {
            final int adapterPosition = bVar.getAdapterPosition();
            final JSONObject jSONObject = this.f.getJSONObject(adapterPosition);
            this.i = this.l.j();
            this.j = this.l.i();
            this.k = this.l.h();
            String strA = this.l.a();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(strA) && strA != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.q(bVar.k(), strA);
            }
            final String string = jSONObject.getString("groupId");
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarO = this.l.o();
            Intrinsics.checkNotNullExpressionValue(cVarO, "getAlwaysActiveTextProperty(...)");
            I(bVar.f(), cVarO, cVarO.c());
            TextView textViewH = bVar.h();
            String string2 = jSONObject.getString("groupName");
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarJ = this.l.J();
            Intrinsics.checkNotNullExpressionValue(cVarJ, "getPurposeItemTextProperty(...)");
            I(textViewH, cVarJ, string2);
            String strOptString = jSONObject.optString("vendorsLinkedInfo", "");
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                bVar.i().setText("");
                bVar.i().setVisibility(8);
            } else {
                bVar.i().setVisibility(0);
                TextView textViewI = bVar.i();
                Intrinsics.checkNotNull(strOptString);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = this.l.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getSummaryTitleDescriptionTextProperty(...)");
                N(textViewI, cVarD, strOptString);
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(this.l.C(), bVar.j());
            if (bVar.getAdapterPosition() == 0) {
                OTLogger.c("OT_Automation", "setLineBreakColor PC List: " + this.l.C());
            }
            J(bVar, adapterPosition);
            bVar.g().setOnCheckedChangeListener(null);
            bVar.g().setOnClickListener(null);
            bVar.g().setContentDescription(this.l.t());
            bVar.h().setLabelFor(nh0.d.X0);
            bVar.g().setChecked(this.b.getPurposeConsentLocal(string) == 1);
            if (this.b.getPurposeConsentLocal(string) == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.a, bVar.g(), this.i, this.j);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.a, bVar.g(), this.i, this.k);
            }
            bVar.g().setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.M(jSONObject, this, bVar, string, view);
                }
            });
            bVar.g().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.l
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    n.L(jSONObject, this, bVar, compoundButton, z);
                }
            });
            int i2 = x.D0;
            x xVarA = x.a.a(this.c, this.e, this.g);
            this.h = xVarA;
            xVarA.t2(this);
            x xVar = this.h;
            if (xVar != null) {
                xVar.s2(this.b);
            }
            ((RecyclerView.f0) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n.K(this.a, adapterPosition, jSONObject, view);
                }
            });
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(this.l.H(), ((RecyclerView.f0) bVar).itemView);
            bVar.j().setVisibility(com.onetrust.otpublishers.headless.UI.Helper.m.c(i != this.f.length() - 1));
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error in rendering groups " + e.getMessage());
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 4) {
            notifyItemRangeChanged(0, this.f.length());
        }
        a0 a0Var = this.d;
        if (a0Var != null) {
            a0Var.a(i);
        }
    }

    public final int getItemCount() {
        return this.f.length();
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.B, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}
