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
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0211g;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0212h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends RecyclerView.Adapter<a> {
    public final OTConfiguration a;
    public final JSONObject b;
    public final JSONArray c;
    public String d;
    public final Boolean e;
    public final Boolean f;
    public final Boolean g;
    public final OTPublishersHeadlessSDK h;
    public final Context i;
    public final ViewOnClickListenerC0212h j;
    public final boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final com.onetrust.otpublishers.headless.Internal.Event.a o = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public String p;
    public final String q;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.t r;
    public JSONObject s;
    public final com.onetrust.otpublishers.headless.UI.mobiledatautils.f t;
    public final String u;
    public final String v;
    public final String w;
    public final boolean x;

    public static class a extends RecyclerView.ViewHolder {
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
            this.d = (TextView) view.findViewById(R.id.sub_group_name);
            this.e = (TextView) view.findViewById(R.id.pc_details_group_vendor_count);
            this.f = (TextView) view.findViewById(R.id.sub_group_desc);
            this.a = (TextView) view.findViewById(R.id.view_iab_illustration);
            this.i = view.findViewById(R.id.consent_toggle);
            this.j = view.findViewById(R.id.legitInt_toggle);
            this.b = (TextView) view.findViewById(R.id.tv_consent);
            this.c = (TextView) view.findViewById(R.id.tv_legit_Int);
            this.g = (TextView) view.findViewById(R.id.alwaysActiveTextChild);
            this.h = (TextView) view.findViewById(R.id.alwaysActiveText_non_iab);
            this.k = view.findViewById(R.id.consent_toggle_non_iab);
            this.l = view.findViewById(R.id.item_divider);
            this.m = (LinearLayout) view.findViewById(R.id.group_name_layout);
        }
    }

    public c(ViewOnClickListenerC0212h viewOnClickListenerC0212h, Context context, int i, boolean z, OTConfiguration oTConfiguration, com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject) {
        this.t = fVar;
        this.c = fVar.a.optJSONArray("SubGroups");
        this.e = Boolean.valueOf(z);
        this.f = Boolean.valueOf(fVar.f);
        this.g = Boolean.valueOf(fVar.e);
        this.k = fVar.g;
        this.h = oTPublishersHeadlessSDK;
        this.i = context;
        this.j = viewOnClickListenerC0212h;
        this.q = fVar.k;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = fVar.l;
        this.r = tVar;
        this.a = oTConfiguration;
        this.u = tVar.e;
        this.v = tVar.c;
        this.w = tVar.d;
        this.b = jSONObject;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = fVar.m;
        if (sVar == null) {
            this.x = true;
        } else if (sVar.a) {
            this.x = true;
        } else {
            this.x = false;
        }
    }

    public final void a(TextView textView, C c) {
        Typeface otTypeFaceMap;
        textView.setText(c.e);
        textView.setTextColor(Color.parseColor(c.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
    }

    public final void b(TextView textView, C c) {
        Typeface otTypeFaceMap;
        textView.setTextColor(Color.parseColor(c.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
        OTConfiguration oTConfiguration = this.a;
        String str = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.l.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.b)) {
            return;
        }
        textView.setTextAlignment(Integer.parseInt(c.b));
    }

    public final void c(final a aVar, final JSONObject jSONObject) {
        aVar.i.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.b(jSONObject, aVar, compoundButton, z);
            }
        });
        aVar.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.c(jSONObject, aVar, compoundButton, z);
            }
        });
    }

    public final int getItemCount() {
        JSONArray jSONArray = this.c;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0078 A[Catch: JSONException -> 0x0228, TryCatch #0 {JSONException -> 0x0228, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00b0, B:27:0x00bc, B:31:0x00ca, B:33:0x00d2, B:38:0x00de, B:40:0x010c, B:42:0x0118, B:44:0x0124, B:47:0x0133, B:49:0x013d, B:52:0x014c, B:53:0x0150, B:55:0x0163, B:56:0x017e, B:58:0x018a, B:59:0x0190, B:61:0x01b8, B:63:0x01c4, B:65:0x01d9, B:67:0x01df, B:68:0x01e5, B:70:0x01f0, B:72:0x01f8, B:74:0x0202, B:76:0x0208, B:77:0x020e, B:79:0x021d, B:62:0x01bf, B:43:0x011f, B:8:0x003f, B:12:0x0078, B:14:0x007c, B:16:0x0089, B:18:0x009d, B:15:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x007c A[Catch: JSONException -> 0x0228, TryCatch #0 {JSONException -> 0x0228, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00b0, B:27:0x00bc, B:31:0x00ca, B:33:0x00d2, B:38:0x00de, B:40:0x010c, B:42:0x0118, B:44:0x0124, B:47:0x0133, B:49:0x013d, B:52:0x014c, B:53:0x0150, B:55:0x0163, B:56:0x017e, B:58:0x018a, B:59:0x0190, B:61:0x01b8, B:63:0x01c4, B:65:0x01d9, B:67:0x01df, B:68:0x01e5, B:70:0x01f0, B:72:0x01f8, B:74:0x0202, B:76:0x0208, B:77:0x020e, B:79:0x021d, B:62:0x01bf, B:43:0x011f, B:8:0x003f, B:12:0x0078, B:14:0x007c, B:16:0x0089, B:18:0x009d, B:15:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0083 A[Catch: JSONException -> 0x0228, TryCatch #0 {JSONException -> 0x0228, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00b0, B:27:0x00bc, B:31:0x00ca, B:33:0x00d2, B:38:0x00de, B:40:0x010c, B:42:0x0118, B:44:0x0124, B:47:0x0133, B:49:0x013d, B:52:0x014c, B:53:0x0150, B:55:0x0163, B:56:0x017e, B:58:0x018a, B:59:0x0190, B:61:0x01b8, B:63:0x01c4, B:65:0x01d9, B:67:0x01df, B:68:0x01e5, B:70:0x01f0, B:72:0x01f8, B:74:0x0202, B:76:0x0208, B:77:0x020e, B:79:0x021d, B:62:0x01bf, B:43:0x011f, B:8:0x003f, B:12:0x0078, B:14:0x007c, B:16:0x0089, B:18:0x009d, B:15:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x009d A[Catch: JSONException -> 0x0228, TryCatch #0 {JSONException -> 0x0228, blocks: (B:3:0x0014, B:7:0x0038, B:9:0x0045, B:11:0x0059, B:21:0x00b0, B:27:0x00bc, B:31:0x00ca, B:33:0x00d2, B:38:0x00de, B:40:0x010c, B:42:0x0118, B:44:0x0124, B:47:0x0133, B:49:0x013d, B:52:0x014c, B:53:0x0150, B:55:0x0163, B:56:0x017e, B:58:0x018a, B:59:0x0190, B:61:0x01b8, B:63:0x01c4, B:65:0x01d9, B:67:0x01df, B:68:0x01e5, B:70:0x01f0, B:72:0x01f8, B:74:0x0202, B:76:0x0208, B:77:0x020e, B:79:0x021d, B:62:0x01bf, B:43:0x011f, B:8:0x003f, B:12:0x0078, B:14:0x007c, B:16:0x0089, B:18:0x009d, B:15:0x0083), top: B:84:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        a aVar2 = (a) viewHolder;
        aVar2.setIsRecyclable(false);
        try {
            this.s = this.h.getLegacyPreferenceCenterData();
            Context context = this.i;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            String str = "";
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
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
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string2 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                str = string2;
            }
            this.m = "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
            a(aVar2);
            JSONObject jSONObject = this.c.getJSONObject(aVar2.getAdapterPosition());
            this.l = jSONObject.optBoolean("HasLegIntOptOut", false);
            this.n = jSONObject.optBoolean("HasConsentOptOut", false);
            this.d = jSONObject.getString("Type");
            boolean zOptBoolean = jSONObject.optBoolean("HasLegIntOptOut", false);
            if (this.m && jSONObject.getString("Type").contains("IAB")) {
                aVar2.c.setVisibility(0);
            } else {
                aVar2.c.setVisibility(8);
            }
            Intrinsics.checkNotNullParameter("GroupNameMobile", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("groupNameMobile", "cmpKeyName");
            String strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupNameMobile" : "GroupNameMobile");
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                Intrinsics.checkNotNullParameter("GroupName", "nonCMPKeyName");
                Intrinsics.checkNotNullParameter("groupName", "cmpKeyName");
                strOptString = jSONObject.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupName" : "GroupName");
            }
            aVar2.d.setText(strOptString);
            ViewCompat.setAccessibilityHeading(aVar2.d, true);
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.i)) {
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.i, strOptString, aVar2.m, R.id.consent_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.i, strOptString, aVar2.m, R.id.legitInt_toggle);
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.i, strOptString, aVar2.m, R.id.consent_toggle_non_iab);
            }
            String strOptString2 = jSONObject.optString("GroupDescription");
            if (jSONObject.has("DescriptionLegal")) {
                this.p = jSONObject.getString("DescriptionLegal");
            }
            String str2 = this.r.p.e;
            aVar2.g.setText(str2);
            aVar2.h.setText(str2);
            a(aVar2, jSONObject, strOptString2);
            b(aVar2, jSONObject);
            b(aVar2, i, jSONObject);
            c(aVar2, jSONObject);
            a(aVar2, jSONObject);
            a(aVar2, i, jSONObject);
            if (this.k) {
                aVar2.f.setVisibility(0);
            } else {
                aVar2.f.setVisibility(8);
            }
            a(aVar2, jSONObject, zOptBoolean);
            TextView textView = aVar2.g;
            TextView textView2 = aVar2.b;
            if (jSONObject.optString("Status").contains("always") && com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
            if (this.s.optBoolean("IsIabEnabled", false) && jSONObject.optBoolean("IsIabPurpose", false) && com.onetrust.otpublishers.headless.Internal.d.e(this.t.j) && com.onetrust.otpublishers.headless.UI.Helper.n.b(jSONObject)) {
                aVar2.a.setVisibility(0);
            }
            a(aVar2.a, this.r.s.a);
            if (this.x) {
                TextView textView3 = aVar2.a;
                textView3.setPaintFlags(textView3.getPaintFlags() | 8);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while rendering purpose items in Vendor detail screen "), 6, "OneTrust");
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_preference_center_details_item, viewGroup, false));
    }

    public final void c(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z) {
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
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.k, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.k, this.u, this.w);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while updating consent status "), 6, "OTPCDetailsAdapter");
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    public final void a(a aVar, JSONObject jSONObject, boolean z) {
        if (this.g.booleanValue()) {
            TextView textView = aVar.d;
            View view = aVar.l;
            textView.setVisibility(0);
            if (view != null) {
                view.setVisibility(0);
            }
            String strOptString = jSONObject.optString("Type");
            if (!jSONObject.optString("Status").contains("always") && !com.onetrust.otpublishers.headless.Internal.d.g(strOptString) && !com.onetrust.otpublishers.headless.Internal.d.f(strOptString)) {
                if (this.l && ((this.d.equals("IAB2_PURPOSE") || this.d.equals("IAB2V2_PURPOSE")) && this.e.booleanValue())) {
                    aVar.j.setVisibility(0);
                    aVar.c.setVisibility(0);
                } else {
                    aVar.j.setVisibility(8);
                    aVar.c.setVisibility(8);
                }
                if (this.t.a.getString("Status").contains("always") && jSONObject.getString("Type").equals("COOKIE")) {
                    if (this.m) {
                        aVar.i.setVisibility(8);
                        aVar.g.setVisibility(0);
                    } else {
                        aVar.i.setVisibility(8);
                        aVar.g.setVisibility(8);
                        aVar.h.setVisibility(0);
                        aVar.b.setVisibility(8);
                    }
                } else if (this.n) {
                    if (this.m) {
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
                String strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context, jSONObject2, jSONObject, fVar.j, fVar.i);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                    aVar.e.setText(strA);
                    aVar.e.setVisibility(0);
                    return;
                } else {
                    aVar.e.setVisibility(8);
                    return;
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on displaying vendor count on pc details page. Error = "), 6, "OTPCDetailsAdapter");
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

    public final void b(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z) {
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
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.i, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.i, this.u, this.w);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while updating consent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void b(final a aVar, final int i, final JSONObject jSONObject) {
        aVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(i, aVar, view);
            }
        });
        aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(i, aVar, view);
            }
        });
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(jSONObject, view);
            }
        });
    }

    public final void b(int i, a aVar, View view) {
        try {
            a(this.c.getJSONObject(i).getString("Parent"), this.c.getJSONObject(i).optString("CustomGroupId", ""), aVar.k.isChecked(), false);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while setting parent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void a(final a aVar, final int i, final JSONObject jSONObject) {
        aVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(jSONObject, i, aVar, view);
            }
        });
        aVar.j.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(jSONObject, aVar, compoundButton, z);
            }
        });
    }

    public final void a(JSONObject jSONObject, int i, a aVar, View view) {
        try {
            a(jSONObject.getString("Parent"), this.c.getJSONObject(i).optString("CustomGroupId", ""), aVar.j.isChecked(), true);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while updating parent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void a(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z) {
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
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.j, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.j, this.u, this.w);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while updating LI status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void b(a aVar, JSONObject jSONObject) {
        if (this.m) {
            aVar.i.setChecked(this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1);
            if (this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.i, this.u, this.v);
                return;
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.i, this.u, this.w);
                return;
            }
        }
        aVar.k.setChecked(this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1);
        if (this.h.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", "")) == 1) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.k, this.u, this.v);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.k, this.u, this.w);
        }
    }

    public final void a(int i, a aVar, View view) {
        try {
            a(this.c.getJSONObject(i).getString("Parent"), this.c.getJSONObject(i).optString("CustomGroupId", ""), aVar.i.isChecked(), false);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while setting parent status "), 6, "OTPCDetailsAdapter");
        }
    }

    public final void a(JSONObject jSONObject, View view) {
        OTConfiguration oTConfiguration = this.a;
        ViewOnClickListenerC0211g viewOnClickListenerC0211g = new ViewOnClickListenerC0211g();
        Bundle bundle = new Bundle();
        bundle.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        viewOnClickListenerC0211g.setArguments(bundle);
        viewOnClickListenerC0211g.l = oTConfiguration;
        viewOnClickListenerC0211g.p = jSONObject;
        viewOnClickListenerC0211g.g = this.h;
        if (viewOnClickListenerC0211g.isAdded()) {
            return;
        }
        viewOnClickListenerC0211g.show(this.i.getSupportFragmentManager().beginTransaction().remove(viewOnClickListenerC0211g), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    public final void a(a aVar, JSONObject jSONObject) {
        if (aVar.j.getVisibility() == 0) {
            aVar.j.setChecked(this.h.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) == 1);
            if (this.h.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) == 1) {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.j, this.u, this.v);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.n.a(this.i, aVar.j, this.u, this.w);
            }
        }
    }

    public final void a(a aVar, JSONObject jSONObject, String str) {
        if (this.s != null) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                aVar.f.setVisibility(0);
            } else {
                aVar.f.setVisibility(8);
            }
            if (this.q.equalsIgnoreCase("user_friendly")) {
                com.onetrust.otpublishers.headless.UI.Helper.n.b(this.i, aVar.f, str);
                return;
            }
            if (this.q.equalsIgnoreCase("legal")) {
                if (jSONObject.getString("Type").equals("COOKIE")) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.b(this.i, aVar.f, str);
                    return;
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.n.b(this.i, aVar.f, this.p);
                    return;
                }
            }
            if (this.s.isNull(this.q) || com.onetrust.otpublishers.headless.Internal.d.d(this.q)) {
                com.onetrust.otpublishers.headless.UI.Helper.n.b(this.i, aVar.f, str);
            }
        }
    }

    public final void a(a aVar) {
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.t tVar = this.r;
            if (tVar != null) {
                a(aVar.d, tVar.l);
                a(aVar.f, this.r.m);
                b(aVar.e, this.r.m);
                a(aVar.b, this.r.n);
                a(aVar.c, this.r.o);
                a(aVar.g, this.r.p);
                a(aVar.h, this.r.p);
                String str = this.r.b;
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(str, aVar.l);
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

    public final void a(String str, String str2, boolean z, boolean z2) {
        int purposeLegitInterestLocal;
        if (!z) {
            this.j.a(str, false, z2);
        } else {
            int length = this.c.length();
            int i = 0;
            for (int i2 = 0; i2 < this.c.length(); i2++) {
                if (!z2) {
                    purposeLegitInterestLocal = this.h.getPurposeConsentLocal(this.c.getJSONObject(i2).optString("CustomGroupId", ""));
                } else {
                    if (this.h.getPurposeLegitInterestLocal(this.c.getJSONObject(i2).optString("CustomGroupId", "")) >= 0) {
                        purposeLegitInterestLocal = this.h.getPurposeLegitInterestLocal(this.c.getJSONObject(i2).optString("CustomGroupId", ""));
                    } else {
                        length--;
                    }
                }
                i += purposeLegitInterestLocal;
            }
            if (z2) {
                if (i == length) {
                    this.j.a(str, true, true);
                }
            } else if (this.c.length() == i) {
                this.j.a(str, true, false);
            }
        }
        JSONArray jSONArrayB = new K(this.i).b(str2);
        OTLogger.a("OTPCDetailsAdapter", 4, "SDK Ids of  : " + str2 + " is " + jSONArrayB);
        for (int i3 = 0; i3 < jSONArrayB.length(); i3++) {
            try {
                this.h.updateSDKConsentStatus(jSONArrayB.get(i3).toString(), z);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
            }
        }
    }
}
