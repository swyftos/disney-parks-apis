package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.fragment.b1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends RecyclerView.h<a> {
    public final OTConfiguration a;
    public final JSONObject b;
    public final JSONArray c;
    public String d;
    public final Boolean e;
    public final Boolean f;
    public final Boolean g;
    public final OTPublishersHeadlessSDK h;
    public final Context i;
    public final b1 j;
    public final boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final com.onetrust.otpublishers.headless.Internal.Event.a o = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public String p;
    public final String q;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.y r;
    public JSONObject s;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.f t;
    public final String u;
    public final String v;
    public final String w;
    public final boolean x;

    public static class a extends RecyclerView.g0 {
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

        public a(View view) {
            super(view);
            this.d = (TextView) view.findViewById(mi0.d.sub_group_name);
            this.e = (TextView) view.findViewById(mi0.d.pc_details_group_vendor_count);
            this.f = (TextView) view.findViewById(mi0.d.sub_group_desc);
            this.a = (TextView) view.findViewById(mi0.d.view_iab_illustration);
            this.i = view.findViewById(mi0.d.consent_toggle);
            this.j = view.findViewById(mi0.d.legitInt_toggle);
            this.b = (TextView) view.findViewById(mi0.d.tv_consent);
            this.c = (TextView) view.findViewById(mi0.d.tv_legit_Int);
            this.g = (TextView) view.findViewById(mi0.d.alwaysActiveTextChild);
            this.h = (TextView) view.findViewById(mi0.d.alwaysActiveText_non_iab);
            this.k = view.findViewById(mi0.d.consent_toggle_non_iab);
            this.l = view.findViewById(mi0.d.item_divider);
            this.m = (LinearLayout) view.findViewById(mi0.d.group_name_layout);
        }
    }

    public j(b1 b1Var, Context context, int i, boolean z, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject) {
        this.t = fVar;
        this.c = fVar.a.optJSONArray("SubGroups");
        this.e = Boolean.valueOf(z);
        this.f = Boolean.valueOf(fVar.f);
        this.g = Boolean.valueOf(fVar.e);
        this.k = fVar.g;
        this.h = oTPublishersHeadlessSDK;
        this.i = context;
        this.j = b1Var;
        this.q = fVar.k;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = fVar.l;
        this.r = yVar;
        this.a = oTConfiguration;
        this.u = yVar.e;
        this.v = yVar.c;
        this.w = yVar.d;
        this.b = jSONObject;
        com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = fVar.m;
        if (xVar == null) {
            this.x = true;
        } else if (xVar.a) {
            this.x = true;
        } else {
            this.x = false;
        }
    }

    public final void b0(int i, a aVar, View view) {
        try {
            i0(this.c.getJSONObject(i).getString("Parent"), this.c.getJSONObject(i).optString("CustomGroupId", ""), aVar.i.isChecked(), false);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while setting parent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void c0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        textView.setText(cVar.e);
        textView.setTextColor(Color.parseColor(cVar.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        OTConfiguration oTConfiguration = this.a;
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
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            textView.setTextSize(Float.parseFloat(nVar.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
    }

    public final void d0(a aVar) {
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.r;
            if (yVar != null) {
                c0(aVar.d, yVar.l);
                c0(aVar.f, this.r.m);
                n0(aVar.e, this.r.m);
                c0(aVar.b, this.r.n);
                c0(aVar.c, this.r.o);
                c0(aVar.g, this.r.p);
                c0(aVar.h, this.r.p);
                String str = this.r.b;
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(str, aVar.l);
                if (aVar.getAdapterPosition() == 0) {
                    OTLogger.a("OT_Automation", 3, "setLineBreakColor PC Detail Subgroups List: " + str);
                }
                String str2 = this.r.n.e;
                aVar.i.setContentDescription(str2);
                aVar.k.setContentDescription(str2);
                aVar.j.setContentDescription(this.r.o.e);
            }
        } catch (IllegalArgumentException e) {
            OTLogger.a("OneTrust", 6, "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
    }

    public final void e0(final a aVar, final int i, final JSONObject jSONObject) {
        aVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.j0(jSONObject, i, aVar, view);
            }
        });
        aVar.j.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.l0(jSONObject, aVar, compoundButton, z);
            }
        });
    }

    public final void f0(a aVar, JSONObject jSONObject) {
        if (aVar.j.getVisibility() == 0) {
            aVar.j.setChecked(this.h.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) == 1);
            if (this.h.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.j, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.j, this.u, this.w);
            }
        }
    }

    public final void g0(a aVar, JSONObject jSONObject, String str) {
        if (this.s != null) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                aVar.f.setVisibility(8);
            } else {
                aVar.f.setVisibility(0);
            }
            if (this.q.equalsIgnoreCase("user_friendly")) {
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.i, aVar.f, str);
                return;
            }
            if (this.q.equalsIgnoreCase("legal")) {
                if (jSONObject.getString(LSEventsConstantsKt.TYPE).equals("COOKIE")) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(this.i, aVar.f, str);
                    return;
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(this.i, aVar.f, this.p);
                    return;
                }
            }
            if (this.s.isNull(this.q) || com.onetrust.otpublishers.headless.Internal.d.v(this.q)) {
                com.onetrust.otpublishers.headless.UI.Helper.m.z(this.i, aVar.f, str);
            }
        }
    }

    public final int getItemCount() {
        JSONArray jSONArray = this.c;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    public final void h0(a aVar, JSONObject jSONObject, boolean z) {
        if (!this.g.booleanValue()) {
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
        String strOptString = jSONObject.optString(LSEventsConstantsKt.TYPE);
        if (!jSONObject.optString("Status").contains("always") && !com.onetrust.otpublishers.headless.Internal.d.B(strOptString) && !com.onetrust.otpublishers.headless.Internal.d.z(strOptString)) {
            if (this.l && ((this.d.equals("IAB2_PURPOSE") || this.d.equals("IAB2V2_PURPOSE")) && this.e.booleanValue())) {
                aVar.j.setVisibility(0);
                aVar.c.setVisibility(0);
            } else {
                aVar.j.setVisibility(8);
                aVar.c.setVisibility(8);
            }
            if (this.t.a.getString("Status").contains("always") && jSONObject.getString(LSEventsConstantsKt.TYPE).equals("COOKIE")) {
                if (this.m) {
                    aVar.i.setVisibility(8);
                    aVar.g.setVisibility(0);
                } else {
                    aVar.i.setVisibility(8);
                    aVar.g.setVisibility(8);
                    aVar.h.setVisibility(0);
                    aVar.b.setVisibility(8);
                }
            } else if (!this.n) {
                aVar.i.setVisibility(8);
                aVar.b.setVisibility(8);
                aVar.g.setVisibility(8);
                aVar.h.setVisibility(8);
            } else if (this.m) {
                aVar.i.setVisibility(0);
                aVar.g.setVisibility(8);
            } else {
                aVar.i.setVisibility(8);
                aVar.g.setVisibility(8);
                aVar.k.setVisibility(0);
                aVar.h.setVisibility(8);
                aVar.b.setVisibility(8);
            }
        } else if (this.m) {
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
        if (!this.f.booleanValue()) {
            aVar.i.setVisibility(8);
            aVar.j.setVisibility(8);
            aVar.c.setVisibility(8);
            aVar.b.setVisibility(8);
            aVar.g.setVisibility(8);
            aVar.h.setVisibility(8);
            aVar.k.setVisibility(8);
        } else if (z) {
            String strOptString2 = jSONObject.optString("CustomGroupId", "");
            List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
            if ((strOptString2.startsWith("IABV2_") || strOptString2.startsWith("IAB2V2_")) && this.e.booleanValue()) {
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
        try {
            Context context = this.i;
            JSONObject jSONObject2 = this.b;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar = this.t;
            String strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context, jSONObject2, jSONObject, fVar.j, fVar.i);
            if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                aVar.e.setVisibility(8);
            } else {
                aVar.e.setText(strF);
                aVar.e.setVisibility(0);
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error on displaying vendor count on pc details page. Error = "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void i0(String str, String str2, boolean z, boolean z2) {
        int purposeLegitInterestLocal;
        if (z) {
            int length = this.c.length();
            int i = 0;
            for (int i2 = 0; i2 < this.c.length(); i2++) {
                if (z2) {
                    if (this.h.getPurposeLegitInterestLocal(this.c.getJSONObject(i2).optString("CustomGroupId", "")) >= 0) {
                        purposeLegitInterestLocal = this.h.getPurposeLegitInterestLocal(this.c.getJSONObject(i2).optString("CustomGroupId", ""));
                    } else {
                        length--;
                    }
                } else {
                    purposeLegitInterestLocal = this.h.getPurposeConsentLocal(this.c.getJSONObject(i2).optString("CustomGroupId", ""));
                }
                i += purposeLegitInterestLocal;
            }
            if (z2) {
                if (i == length) {
                    this.j.q0(str, true, true);
                }
            } else if (this.c.length() == i) {
                this.j.q0(str, true, false);
            }
        } else {
            this.j.q0(str, false, z2);
        }
        JSONArray jSONArrayH = new com.onetrust.otpublishers.headless.Internal.Helper.l(this.i).h(str2);
        OTLogger.a("OTPCDetailsAdapter", 4, "SDK Ids of  : " + str2 + " is " + jSONArrayH);
        for (int i3 = 0; i3 < jSONArrayH.length(); i3++) {
            try {
                this.h.updateSDKConsentStatus(jSONArrayH.get(i3).toString(), z);
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
            }
        }
    }

    public final void j0(JSONObject jSONObject, int i, a aVar, View view) {
        try {
            i0(jSONObject.getString("Parent"), this.c.getJSONObject(i).optString("CustomGroupId", ""), aVar.j.isChecked(), true);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while updating parent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void k0(JSONObject jSONObject, View view) {
        OTConfiguration oTConfiguration = this.a;
        com.onetrust.otpublishers.headless.UI.fragment.s0 s0Var = new com.onetrust.otpublishers.headless.UI.fragment.s0();
        Bundle bundle = new Bundle();
        bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        s0Var.setArguments(bundle);
        s0Var.l = oTConfiguration;
        s0Var.p = jSONObject;
        s0Var.g = this.h;
        if (s0Var.isAdded()) {
            return;
        }
        s0Var.show(this.i.getSupportFragmentManager().r().u(s0Var), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    public final void l0(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.h.updatePurposeLegitInterest(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.o;
            if (aVar2 != null) {
                aVar2.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.j, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.j, this.u, this.w);
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while updating LI status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void m0(int i, a aVar, View view) {
        try {
            i0(this.c.getJSONObject(i).getString("Parent"), this.c.getJSONObject(i).optString("CustomGroupId", ""), aVar.k.isChecked(), false);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while setting parent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void n0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        textView.setTextColor(Color.parseColor(cVar.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        OTConfiguration oTConfiguration = this.a;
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
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            textView.setTextSize(Float.parseFloat(nVar.b));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.b)) {
            return;
        }
        textView.setTextAlignment(Integer.parseInt(cVar.b));
    }

    public final void o0(final a aVar, final int i, final JSONObject jSONObject) {
        aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.b0(i, aVar, view);
            }
        });
        aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.m0(i, aVar, view);
            }
        });
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.k0(jSONObject, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0078 A[Catch: JSONException -> 0x0227, TryCatch #0 {JSONException -> 0x0227, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00af, B:27:0x00bb, B:31:0x00c9, B:33:0x00d1, B:38:0x00dd, B:40:0x010b, B:42:0x0117, B:44:0x0123, B:47:0x0132, B:49:0x013c, B:52:0x014b, B:53:0x014f, B:55:0x0162, B:56:0x017d, B:58:0x0189, B:59:0x018f, B:61:0x01b7, B:63:0x01c3, B:65:0x01d8, B:67:0x01de, B:68:0x01e4, B:70:0x01ef, B:72:0x01f7, B:74:0x0201, B:76:0x0207, B:77:0x020d, B:79:0x021c, B:62:0x01be, B:43:0x011e, B:8:0x003f, B:13:0x0078, B:15:0x007c, B:17:0x0089, B:19:0x009d, B:16:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x007c A[Catch: JSONException -> 0x0227, TryCatch #0 {JSONException -> 0x0227, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00af, B:27:0x00bb, B:31:0x00c9, B:33:0x00d1, B:38:0x00dd, B:40:0x010b, B:42:0x0117, B:44:0x0123, B:47:0x0132, B:49:0x013c, B:52:0x014b, B:53:0x014f, B:55:0x0162, B:56:0x017d, B:58:0x0189, B:59:0x018f, B:61:0x01b7, B:63:0x01c3, B:65:0x01d8, B:67:0x01de, B:68:0x01e4, B:70:0x01ef, B:72:0x01f7, B:74:0x0201, B:76:0x0207, B:77:0x020d, B:79:0x021c, B:62:0x01be, B:43:0x011e, B:8:0x003f, B:13:0x0078, B:15:0x007c, B:17:0x0089, B:19:0x009d, B:16:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0083 A[Catch: JSONException -> 0x0227, TryCatch #0 {JSONException -> 0x0227, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00af, B:27:0x00bb, B:31:0x00c9, B:33:0x00d1, B:38:0x00dd, B:40:0x010b, B:42:0x0117, B:44:0x0123, B:47:0x0132, B:49:0x013c, B:52:0x014b, B:53:0x014f, B:55:0x0162, B:56:0x017d, B:58:0x0189, B:59:0x018f, B:61:0x01b7, B:63:0x01c3, B:65:0x01d8, B:67:0x01de, B:68:0x01e4, B:70:0x01ef, B:72:0x01f7, B:74:0x0201, B:76:0x0207, B:77:0x020d, B:79:0x021c, B:62:0x01be, B:43:0x011e, B:8:0x003f, B:13:0x0078, B:15:0x007c, B:17:0x0089, B:19:0x009d, B:16:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x009d A[Catch: JSONException -> 0x0227, TryCatch #0 {JSONException -> 0x0227, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00af, B:27:0x00bb, B:31:0x00c9, B:33:0x00d1, B:38:0x00dd, B:40:0x010b, B:42:0x0117, B:44:0x0123, B:47:0x0132, B:49:0x013c, B:52:0x014b, B:53:0x014f, B:55:0x0162, B:56:0x017d, B:58:0x0189, B:59:0x018f, B:61:0x01b7, B:63:0x01c3, B:65:0x01d8, B:67:0x01de, B:68:0x01e4, B:70:0x01ef, B:72:0x01f7, B:74:0x0201, B:76:0x0207, B:77:0x020d, B:79:0x021c, B:62:0x01be, B:43:0x011e, B:8:0x003f, B:13:0x0078, B:15:0x007c, B:17:0x0089, B:19:0x009d, B:16:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ac  */
    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        a aVar2 = (a) g0Var;
        aVar2.setIsRecyclable(false);
        try {
            this.s = this.h.getLegacyPreferenceCenterData();
            Context context = this.i;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            String str = "";
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    z = false;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string2 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(string2)) {
                str = string2;
            }
            this.m = "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
            d0(aVar2);
            JSONObject jSONObject = this.c.getJSONObject(aVar2.getAdapterPosition());
            this.l = jSONObject.optBoolean("HasLegIntOptOut", false);
            this.n = jSONObject.optBoolean("HasConsentOptOut", false);
            this.d = jSONObject.getString(LSEventsConstantsKt.TYPE);
            boolean zOptBoolean = jSONObject.optBoolean("HasLegIntOptOut", false);
            if (this.m && jSONObject.getString(LSEventsConstantsKt.TYPE).contains("IAB")) {
                aVar2.c.setVisibility(0);
            } else {
                aVar2.c.setVisibility(8);
            }
            Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
            String strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupNameMobile" : "GroupNameMobile");
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
                strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.h.a ? "groupName" : "GroupName");
            }
            aVar2.d.setText(strOptString);
            androidx.core.view.r0.o0(aVar2.d, true);
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(this.i)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.i, strOptString, aVar2.m, mi0.d.consent_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.i, strOptString, aVar2.m, mi0.d.legitInt_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.i, strOptString, aVar2.m, mi0.d.consent_toggle_non_iab);
            }
            String strOptString2 = jSONObject.optString("GroupDescription");
            if (jSONObject.has("DescriptionLegal")) {
                this.p = jSONObject.getString("DescriptionLegal");
            }
            String str2 = this.r.p.e;
            aVar2.g.setText(str2);
            aVar2.h.setText(str2);
            g0(aVar2, jSONObject, strOptString2);
            p0(aVar2, jSONObject);
            o0(aVar2, i, jSONObject);
            r0(aVar2, jSONObject);
            f0(aVar2, jSONObject);
            e0(aVar2, i, jSONObject);
            if (this.k) {
                aVar2.f.setVisibility(0);
            } else {
                aVar2.f.setVisibility(8);
            }
            h0(aVar2, jSONObject, zOptBoolean);
            TextView textView = aVar2.g;
            TextView textView2 = aVar2.b;
            if (jSONObject.optString("Status").contains("always") && com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
            if (this.s.optBoolean("IsIabEnabled", false) && jSONObject.optBoolean("IsIabPurpose", false) && com.onetrust.otpublishers.headless.Internal.d.x(this.t.j) && com.onetrust.otpublishers.headless.UI.Helper.m.B(jSONObject)) {
                aVar2.a.setVisibility(0);
            }
            c0(aVar2.a, this.r.s.a);
            if (this.x) {
                TextView textView3 = aVar2.a;
                textView3.setPaintFlags(textView3.getPaintFlags() | 8);
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_preference_center_details_item, viewGroup, false));
    }

    public final void p0(a aVar, JSONObject jSONObject) {
        if (this.m) {
            aVar.i.setChecked(this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1);
            if (this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.i, this.u, this.v);
                return;
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.i, this.u, this.w);
                return;
            }
        }
        aVar.k.setChecked(this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1);
        if (this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1) {
            com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.k, this.u, this.v);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.k, this.u, this.w);
        }
    }

    public final void q0(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.h.updatePurposeConsent(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.o;
            if (aVar2 != null) {
                aVar2.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.i, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.i, this.u, this.w);
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while updating consent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void r0(final a aVar, final JSONObject jSONObject) {
        aVar.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.q0(jSONObject, aVar, compoundButton, z);
            }
        });
        aVar.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.s0(jSONObject, aVar, compoundButton, z);
            }
        });
    }

    public final void s0(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.h.updatePurposeConsent(string, z);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
            bVar.b = string;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.o;
            if (aVar2 != null) {
                aVar2.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z) {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.k, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.m.m(this.i, aVar.k, this.u, this.w);
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while updating consent status "), 6, "OTPCDetailsAdapter");
        }
    }
}
