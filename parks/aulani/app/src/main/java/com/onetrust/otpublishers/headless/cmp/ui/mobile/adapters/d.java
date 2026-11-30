package com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters;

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
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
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
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d extends RecyclerView.Adapter<b> implements com.onetrust.otpublishers.headless.UI.a {
    public static JSONObject m = new JSONObject();
    public final Context a;
    public final OTPublishersHeadlessSDK b;
    public final com.onetrust.otpublishers.headless.Internal.Event.a c;
    public final com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f d;
    public final OTConfiguration e;
    public JSONArray f;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.a g;
    public com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e h;
    public String i;
    public String j;
    public String k;
    public final u l;

    public static final class a {
        public static void a(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
            d.m = jSONObject;
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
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
            View viewFindViewById = view.findViewById(R.id.group_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.group_vendor_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.alwaysActiveText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            SwitchCompat switchCompatFindViewById = view.findViewById(R.id.consent_switch);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.d = switchCompatFindViewById;
            View viewFindViewById4 = view.findViewById(R.id.show_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.e = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.view3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.f = viewFindViewById5;
        }

        public final TextView a() {
            return this.c;
        }

        public final SwitchCompat b() {
            return this.d;
        }

        public final TextView c() {
            return this.a;
        }

        public final TextView d() {
            return this.b;
        }

        public final View e() {
            return this.f;
        }

        public final ImageView f() {
            return this.e;
        }
    }

    public d(Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Internal.Event.a aVar, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f fVar, OTConfiguration oTConfiguration, JSONArray jSONArray, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(jSONArray, "groupMap");
        Intrinsics.checkNotNullParameter(aVar2, "pcData");
        this.a = context;
        this.b = oTPublishersHeadlessSDK;
        this.c = aVar;
        this.d = fVar;
        this.e = oTConfiguration;
        this.f = jSONArray;
        this.g = aVar2;
        this.l = aVar2.k;
    }

    public static final void a(JSONObject jSONObject, d dVar, b bVar, String str, View view) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        try {
            if (jSONObject.has("children")) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                boolean zIsChecked = bVar.b().isChecked();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVar.b;
                if (oTPublishersHeadlessSDK != null) {
                    new com.onetrust.otpublishers.headless.cmp.consent.a(dVar.a).a(jSONArray, zIsChecked, false, oTPublishersHeadlessSDK);
                }
            }
            boolean zIsChecked2 = bVar.b().isChecked();
            Intrinsics.checkNotNull(str);
            JSONArray jSONArrayB = new K(dVar.a).b(str);
            int length = jSONArrayB.length();
            for (int i = 0; i < length; i++) {
                dVar.b.updateSDKConsentStatus(jSONArrayB.get(i).toString(), zIsChecked2);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error in setting subgroup consent parent " + e.getMessage());
        }
    }

    public final void b(TextView textView, C c, String str) {
        Typeface otTypeFaceMap;
        String str2;
        n.b(this.a, textView, str);
        String str3 = c.c;
        if (str3 != null && str3.length() != 0) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b) && (str2 = c.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        n.a(textView, c.b);
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.e;
        String str4 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str4) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str4)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = i.a(textView, iVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            l.a(textView, iA);
        } else {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        }
    }

    public final int getItemCount() {
        return this.f.length();
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_preference_center_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void onBindViewHolder(final b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        try {
            final int adapterPosition = bVar.getAdapterPosition();
            final JSONObject jSONObject = this.f.getJSONObject(adapterPosition);
            this.i = this.l.J();
            this.j = this.l.I();
            this.k = this.l.H();
            String strA = this.l.A();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(strA) && strA != null) {
                n.a(bVar.f(), strA);
            }
            final String string = jSONObject.getString("groupId");
            C cB = this.l.b();
            Intrinsics.checkNotNullExpressionValue(cB, "getAlwaysActiveTextProperty(...)");
            a(bVar.a(), cB, cB.b());
            TextView textViewC = bVar.c();
            String string2 = jSONObject.getString("groupName");
            C cW = this.l.w();
            Intrinsics.checkNotNullExpressionValue(cW, "getPurposeItemTextProperty(...)");
            a(textViewC, cW, string2);
            String strOptString = jSONObject.optString("vendorsLinkedInfo", "");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                bVar.d().setText("");
                bVar.d().setVisibility(8);
            } else {
                bVar.d().setVisibility(0);
                TextView textViewD = bVar.d();
                Intrinsics.checkNotNull(strOptString);
                C cD = this.l.D();
                Intrinsics.checkNotNullExpressionValue(cD, "getSummaryTitleDescriptionTextProperty(...)");
                b(textViewD, cD, strOptString);
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.l.p(), bVar.e());
            if (bVar.getAdapterPosition() == 0) {
                OTLogger.a("OT_Automation", "setLineBreakColor PC List: " + this.l.p());
            }
            a(bVar, adapterPosition);
            bVar.b().setOnCheckedChangeListener(null);
            bVar.b().setOnClickListener(null);
            bVar.b().setContentDescription(this.l.g());
            bVar.c().setLabelFor(R.id.consent_switch);
            bVar.b().setChecked(this.b.getPurposeConsentLocal(string) == 1);
            if (this.b.getPurposeConsentLocal(string) == 1) {
                n.a(this.a, bVar.b(), this.i, this.j);
            } else {
                n.a(this.a, bVar.b(), this.i, this.k);
            }
            bVar.b().setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a(jSONObject, this, bVar, string, view);
                }
            });
            bVar.b().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d$$ExternalSyntheticLambda1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    d.a(jSONObject, this, bVar, compoundButton, z);
                }
            });
            int i2 = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e.q0;
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVarA = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e.a.a(this.c, this.e, this.g);
            this.h = eVarA;
            eVarA.a(this);
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar = this.h;
            if (eVar != null) {
                eVar.a(this.b);
            }
            ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a(this.f$0, adapterPosition, jSONObject, view);
                }
            });
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.l.u(), ((RecyclerView.ViewHolder) bVar).itemView);
            bVar.e().setVisibility(n.a(i != this.f.length() - 1));
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error in rendering groups " + e.getMessage());
        }
    }

    public static final void a(JSONObject jSONObject, d dVar, b bVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        try {
            String string = jSONObject.getString("groupId");
            dVar.b.updatePurposeConsent(string, z);
            OTLogger.a("OTCMP", "updated consent of group : " + string + ":" + dVar.b.getPurposeConsentLocal(string));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar2.a(string);
            bVar2.a(z ? 1 : 0);
            n.a(bVar2, dVar.c);
            if (z) {
                n.a(dVar.a, bVar.b(), dVar.i, dVar.j);
            } else {
                n.a(dVar.a, bVar.b(), dVar.i, dVar.k);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while updating parent " + e.getMessage());
        }
    }

    public static final void a(d dVar, int i, JSONObject jSONObject, View view) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNull(jSONObject);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar = dVar.h;
        if (eVar == null || !eVar.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putString("SUBGROUP_ARRAY", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("children"))) {
                bundle.putInt("PARENT_POSITION", i);
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar2 = dVar.h;
            if (eVar2 != null) {
                eVar2.setArguments(bundle);
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar3 = dVar.h;
            if (eVar3 != null) {
                eVar3.a = m;
            }
            if (eVar3 != null) {
                FragmentActivity fragmentActivity = dVar.a;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                eVar3.show(fragmentActivity.getSupportFragmentManager().beginTransaction().remove(eVar3), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            }
        }
    }

    public final void a(TextView textView, C c, String str) {
        Typeface otTypeFaceMap;
        String str2;
        textView.setText(str);
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, c.c));
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b) && (str2 = c.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        n.a(textView, c.b);
        textView.setVisibility(c.f);
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.e;
        String str3 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            l.a(textView, iA);
        }
    }

    public final void a(b bVar, int i) {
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

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 4) {
            notifyItemRangeChanged(0, this.f.length());
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f fVar = this.d;
        if (fVar != null) {
            fVar.a(i);
        }
    }
}
