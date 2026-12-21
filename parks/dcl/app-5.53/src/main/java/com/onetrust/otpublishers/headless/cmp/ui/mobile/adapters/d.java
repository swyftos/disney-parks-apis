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
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0103k;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0104l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class d extends RecyclerView.Adapter<b> implements com.onetrust.otpublishers.headless.UI.a {
    public static JSONObject m = new JSONObject();
    public final Context a;
    public final OTPublishersHeadlessSDK b;
    public final com.onetrust.otpublishers.headless.Internal.Event.a c;
    public final ViewOnClickListenerC0104l d;
    public final OTConfiguration e;
    public final JSONArray f;
    public final com.onetrust.otpublishers.headless.cmp.ui.datamodels.f g;
    public ViewOnClickListenerC0103k h;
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
            View viewFindViewById = view.findViewById(R$id.group_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.group_vendor_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.alwaysActiveText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (TextView) viewFindViewById3;
            SwitchCompat switchCompatFindViewById = view.findViewById(R$id.consent_switch);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.d = switchCompatFindViewById;
            View viewFindViewById4 = view.findViewById(R$id.show_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.e = (ImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R$id.view3);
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

    public d(Context context, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Internal.Event.a aVar, ViewOnClickListenerC0104l viewOnClickListenerC0104l, OTConfiguration oTConfiguration, JSONArray jSONArray, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(jSONArray, "groupMap");
        Intrinsics.checkNotNullParameter(fVar, "pcData");
        this.a = context;
        this.b = oTPublishersHeadlessSDK;
        this.c = aVar;
        this.d = viewOnClickListenerC0104l;
        this.e = oTConfiguration;
        this.f = jSONArray;
        this.g = fVar;
        this.l = fVar.k;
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
            JSONArray jSONArrayB = new com.onetrust.otpublishers.headless.Internal.Helper.l(dVar.a).b(str);
            int length = jSONArrayB.length();
            for (int i = 0; i < length; i++) {
                dVar.b.updateSDKConsentStatus(jSONArrayB.get(i).toString(), zIsChecked2);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error in setting subgroup consent parent " + e.getMessage());
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void b(TextView textView, C c, String str) {
        Typeface otTypeFaceMap;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(this.a, textView, str);
        String str3 = c.c;
        if (str3 != null && str3.length() != 0) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c.a.b) && (str2 = c.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.e;
        String str4 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str4) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str4)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
        } else {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        }
    }

    public final int getItemCount() {
        return this.f.length();
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_preference_center_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public final void onBindViewHolder(final b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        try {
            final int adapterPosition = bVar.getAdapterPosition();
            final JSONObject jSONObject = this.f.getJSONObject(adapterPosition);
            this.i = this.l.K();
            this.j = this.l.J();
            this.k = this.l.I();
            String strB = this.l.B();
            if (!com.onetrust.otpublishers.headless.Internal.d.a(strB) && strB != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar.f(), strB);
            }
            final String string = jSONObject.getString("groupId");
            C cB = this.l.b();
            Intrinsics.checkNotNullExpressionValue(cB, "getAlwaysActiveTextProperty(...)");
            a(bVar.a(), cB, cB.b());
            TextView textViewC = bVar.c();
            String string2 = jSONObject.getString("groupName");
            C cX = this.l.x();
            Intrinsics.checkNotNullExpressionValue(cX, "getPurposeItemTextProperty(...)");
            a(textViewC, cX, string2);
            String strOptString = jSONObject.optString("vendorsLinkedInfo", "");
            if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                bVar.d().setText("");
                bVar.d().setVisibility(8);
            } else {
                bVar.d().setVisibility(0);
                TextView textViewD = bVar.d();
                Intrinsics.checkNotNull(strOptString);
                C cE = this.l.E();
                Intrinsics.checkNotNullExpressionValue(cE, "getSummaryTitleDescriptionTextProperty(...)");
                b(textViewD, cE, strOptString);
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(bVar.e(), this.l.q());
            if (bVar.getAdapterPosition() == 0) {
                OTLogger.a("OT_Automation", "setLineBreakColor PC List: " + this.l.q());
            }
            a(bVar, adapterPosition);
            bVar.b().setOnCheckedChangeListener(null);
            bVar.b().setOnClickListener(null);
            bVar.b().setContentDescription(this.l.g());
            bVar.c().setLabelFor(R$id.consent_switch);
            bVar.b().setChecked(this.b.getPurposeConsentLocal(string) == 1);
            if (this.b.getPurposeConsentLocal(string) == 1) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.a, bVar.b(), this.i, this.j);
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.a, bVar.b(), this.i, this.k);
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
            int i2 = ViewOnClickListenerC0103k.$r8$clinit;
            ViewOnClickListenerC0103k viewOnClickListenerC0103kA = ViewOnClickListenerC0103k.a.a(this.c, this.e, this.g);
            this.h = viewOnClickListenerC0103kA;
            viewOnClickListenerC0103kA.a(this);
            ViewOnClickListenerC0103k viewOnClickListenerC0103k = this.h;
            if (viewOnClickListenerC0103k != null) {
                viewOnClickListenerC0103k.a(this.b);
            }
            ((RecyclerView.ViewHolder) bVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.a(this.f$0, adapterPosition, jSONObject, view);
                }
            });
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(((RecyclerView.ViewHolder) bVar).itemView, this.l.v());
            bVar.e().setVisibility(com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(i != this.f.length() - 1));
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
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar2, dVar.c);
            if (z) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(dVar.a, bVar.b(), dVar.i, dVar.j);
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(dVar.a, bVar.b(), dVar.i, dVar.k);
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while updating parent " + e.getMessage());
        }
    }

    public static final void a(d dVar, int i, JSONObject jSONObject, View view) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNull(jSONObject);
        ViewOnClickListenerC0103k viewOnClickListenerC0103k = dVar.h;
        if (viewOnClickListenerC0103k == null || !viewOnClickListenerC0103k.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putString("SUBGROUP_ARRAY", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.optJSONArray("children"))) {
                bundle.putInt("PARENT_POSITION", i);
            }
            ViewOnClickListenerC0103k viewOnClickListenerC0103k2 = dVar.h;
            if (viewOnClickListenerC0103k2 != null) {
                viewOnClickListenerC0103k2.setArguments(bundle);
            }
            ViewOnClickListenerC0103k viewOnClickListenerC0103k3 = dVar.h;
            if (viewOnClickListenerC0103k3 != null) {
                viewOnClickListenerC0103k3.a = m;
            }
            if (viewOnClickListenerC0103k3 != null) {
                FragmentActivity fragmentActivity = dVar.a;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                viewOnClickListenerC0103k3.show(fragmentActivity.getSupportFragmentManager().beginTransaction().remove(viewOnClickListenerC0103k3), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            }
        }
    }

    public final void a(TextView textView, C c, String str) {
        Typeface otTypeFaceMap;
        String str2;
        textView.setText(str);
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, c.c));
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c.a.b) && (str2 = c.a.b) != null) {
            textView.setTextSize(Float.parseFloat(str2));
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
        textView.setVisibility(c.f);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.e;
        String str3 = iVar.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str3) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
            textView.setTypeface(Typeface.create(iVar.a, iA));
        } else {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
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
        ViewOnClickListenerC0104l viewOnClickListenerC0104l = this.d;
        if (viewOnClickListenerC0104l != null) {
            viewOnClickListenerC0104l.a(i);
        }
    }
}
