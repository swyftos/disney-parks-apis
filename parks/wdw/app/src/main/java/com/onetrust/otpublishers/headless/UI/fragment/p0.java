package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class p0 extends com.google.android.material.bottomsheet.b implements View.OnClickListener {
    public String A;
    public com.onetrust.otpublishers.headless.Internal.Event.a B;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e C;
    public String a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public com.google.android.material.bottomsheet.a f;
    public ImageView g;
    public Context h;
    public OTPublishersHeadlessSDK i;
    public JSONObject j;
    public SwitchCompat k;
    public RelativeLayout l;
    public RelativeLayout m;
    public LinearLayout n;
    public String o;
    public a p;
    public View q;
    public String r;
    public String s;
    public String t;
    public String u;
    public com.onetrust.otpublishers.headless.UI.UIProperty.e0 v;
    public OTConfiguration w;
    public com.onetrust.otpublishers.headless.UI.UIProperty.x x;
    public com.onetrust.otpublishers.headless.UI.Helper.m y;
    public String z;

    public interface a {
        void a();
    }

    public final void a() {
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.v.e.a.b)) {
            this.b.setTextSize(Float.parseFloat(this.v.e.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(this.v.h.a.b)) {
            this.d.setTextSize(Float.parseFloat(this.v.h.a.b));
        }
        String str = this.v.j.a.a.b;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        this.c.setTextSize(Float.parseFloat(str));
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.y;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.f.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar2 = this.f;
        if (aVar2 != null && (jSONObject = this.j) != null) {
            aVar2.setTitle(jSONObject.optString("Name"));
        }
        this.f.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.o0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.m0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void j0(View view) {
        this.i.updateVendorConsent(OTVendorListMode.GENERAL, this.o, this.k.isChecked());
        if (this.k.isChecked()) {
            k0(this.k);
        } else {
            SwitchCompat switchCompat = this.k;
            if (this.u != null) {
                switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
            } else {
                switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.h, mi0.a.light_greyOT));
            }
            if (this.t != null) {
                switchCompat.getThumbDrawable().setTint(Color.parseColor(this.t));
            } else {
                switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(this.h, mi0.a.contentTextColorOT));
            }
        }
        String strOptString = this.j.optString("VendorCustomId");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = strOptString;
        bVar.c = this.k.isChecked() ? 1 : 0;
        bVar.e = OTVendorListMode.GENERAL;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.B;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void k0(SwitchCompat switchCompat) {
        if (this.u != null) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
        } else {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.h, mi0.a.light_greyOT));
        }
        if (this.s != null) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.s));
        } else {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(this.h, mi0.a.colorPrimaryOT));
        }
    }

    public final void l0(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 != null) {
            this.b.setText(jSONObject2.getString("Name"));
            androidx.core.view.r0.o0(this.b, true);
            this.b.setLabelFor(mi0.d.general_consent_switch);
            this.a = this.j.getString("PrivacyPolicyUrl");
            String string = this.j.getString("Description");
            JSONArray jSONArray = this.j.getJSONArray("Sdks");
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray) && com.onetrust.otpublishers.headless.Internal.d.v(string) && !this.C.u.j) {
                return;
            }
            String strOptString = jSONObject.optString("PCenterCookiesListText");
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
                jSONArray = new JSONArray();
                strOptString = "";
            }
            JSONArray jSONArray2 = jSONArray;
            this.e.setLayoutManager(new LinearLayoutManager(this.h));
            this.e.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.a(this.h, jSONArray2, this.z, this.v, this.w, strOptString, Color.parseColor(this.A), this.v, string, this.C));
        }
    }

    public final boolean m0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.h(i, keyEvent)) {
            return false;
        }
        dismiss();
        this.p.a();
        return false;
    }

    public final void o0() {
        this.c.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.j0(view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == mi0.d.general_vendor_detail_back) {
            dismiss();
            this.p.a();
        } else if (id == mi0.d.general_vendors_privacy_notice) {
            com.onetrust.otpublishers.headless.Internal.d.g(this.h, this.a);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.y;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.i == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.n0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.h = getContext();
        this.C = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (!this.C.k(com.onetrust.otpublishers.headless.UI.Helper.m.a(this.h, this.w), this.h, this.i)) {
            dismiss();
            return null;
        }
        Context context = this.h;
        int i = mi0.e.ot_general_vendors_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.b = (TextView) viewInflate.findViewById(mi0.d.general_vendor_name);
        this.c = (TextView) viewInflate.findViewById(mi0.d.general_vendors_privacy_notice);
        this.l = (RelativeLayout) viewInflate.findViewById(mi0.d.general_vendor_detail_header);
        this.m = (RelativeLayout) viewInflate.findViewById(mi0.d.general_vendor_detail_RL);
        this.g = (ImageView) viewInflate.findViewById(mi0.d.general_vendor_detail_back);
        this.k = viewInflate.findViewById(mi0.d.general_consent_switch);
        this.n = (LinearLayout) viewInflate.findViewById(mi0.d.gvd_linearLyt);
        this.d = (TextView) viewInflate.findViewById(mi0.d.general_consent_title);
        this.q = viewInflate.findViewById(mi0.d.general_vendor_name_view);
        this.e = viewInflate.findViewById(mi0.d.general_vendor_sdk_list);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("VendorDetail", this.h, viewInflate);
        this.y = new com.onetrust.otpublishers.headless.UI.Helper.m();
        try {
            JSONObject legacyPreferenceCenterData = this.i.getLegacyPreferenceCenterData();
            if (legacyPreferenceCenterData != null) {
                p0(legacyPreferenceCenterData);
                String strOptString = legacyPreferenceCenterData.optString("BConsentText");
                this.d.setText(strOptString);
                this.k.setContentDescription(strOptString);
                com.onetrust.otpublishers.headless.Internal.Helper.s0 s0VarB = new com.onetrust.otpublishers.headless.Internal.Helper.s0(this.h).b();
                if (getArguments() != null) {
                    String string = getArguments().getString("vendorId");
                    this.o = string;
                    this.j = this.i.getVendorDetails(OTVendorListMode.GENERAL, string);
                    l0(legacyPreferenceCenterData);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(s0VarB.c) || com.onetrust.otpublishers.headless.Internal.d.v(this.a)) {
                        this.c.setVisibility(8);
                    } else {
                        this.c.setText(s0VarB.c);
                    }
                    if (legacyPreferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                        androidx.core.view.r0.n0(this.c, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel")));
                    }
                    if (legacyPreferenceCenterData.has("PCenterBackText")) {
                        this.g.setContentDescription(legacyPreferenceCenterData.optString("PCenterBackText"));
                    }
                }
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while populating Vendor Detail fields"), 6, "VendorDetail");
        }
        o0();
        return viewInflate;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005d A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0061 A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0067 A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0080 A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f7 A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00fb A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0102 A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x011c A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0132  */
    /* JADX WARN: Code duplicated, block: B:42:0x0133 A[Catch: JSONException -> 0x01fe, TryCatch #0 {JSONException -> 0x01fe, blocks: (B:3:0x0005, B:7:0x0024, B:9:0x002f, B:11:0x0043, B:21:0x008f, B:24:0x009b, B:26:0x00a6, B:28:0x00ba, B:32:0x00e5, B:44:0x0148, B:50:0x0153, B:52:0x015e, B:54:0x016e, B:60:0x017e, B:62:0x018e, B:64:0x01a7, B:66:0x01b3, B:68:0x01bf, B:70:0x01dc, B:72:0x01e0, B:74:0x01ee, B:69:0x01cd, B:31:0x00e1, B:25:0x00a1, B:33:0x00f7, B:35:0x00fb, B:37:0x0108, B:39:0x011c, B:43:0x0137, B:42:0x0133, B:36:0x0102, B:8:0x002a, B:13:0x005d, B:15:0x0061, B:17:0x006c, B:19:0x0080, B:16:0x0067), top: B:79:0x0005 }] */
    public final void onResume() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        super/*androidx.fragment.app.Fragment*/.onResume();
        try {
            Context context = this.h;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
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
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        z = false;
                        aVar = null;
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
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strP2 = dVar2.p(string2);
                    if (strP2 == null) {
                        strP2 = dVar2.o();
                    }
                    sb.append(strP2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb.toString(), 0));
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strP = dVar.p(string3);
                        if (strP != null) {
                            strP = dVar.o();
                        }
                        sb2.append(strP);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb2.toString(), 0));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strP = dVar.p(string4);
                    if (strP != null) {
                        strP = dVar.o();
                    }
                    sb3.append(strP);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(sb3.toString(), 0));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            if (!sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                this.k.setVisibility(8);
                this.d.setVisibility(8);
                this.q.setVisibility(8);
                return;
            }
            int i = this.j.getInt(OTVendorUtils.CONSENT_TYPE);
            if (i == 0) {
                this.k.setChecked(false);
                SwitchCompat switchCompat = this.k;
                if (this.u != null) {
                    switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
                } else {
                    switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.h, mi0.a.light_greyOT));
                }
                if (this.t != null) {
                    switchCompat.getThumbDrawable().setTint(Color.parseColor(this.t));
                    return;
                } else {
                    switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(this.h, mi0.a.contentTextColorOT));
                    return;
                }
            }
            if (i == 1) {
                this.k.setChecked(true);
                k0(this.k);
            } else if (i != 2) {
                this.k.setVisibility(8);
                this.d.setVisibility(8);
                this.q.setVisibility(8);
            } else {
                this.k.setChecked(true);
                k0(this.k);
                this.k.setEnabled(false);
                this.k.setAlpha(0.5f);
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while setting toggle values"), 6, "VendorDetail");
        }
    }

    public final void p0(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.h, this.w);
            com.onetrust.otpublishers.headless.UI.UIProperty.d0 d0Var = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(iA, this.h);
            this.v = d0Var.i();
            this.x = d0Var.a.d();
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.v.e;
            if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                this.r = jSONObject.optString("PcTextColor");
            } else {
                this.r = cVar.c;
            }
            String str = this.v.g.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            this.z = str;
            String str3 = this.v.f.c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    str3 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str3 = strOptString2;
                }
            }
            this.A = str3;
            String str4 = this.v.h.c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                    str4 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str4 = strOptString3;
                }
            }
            String str5 = this.v.a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString4)) {
                    str5 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str5 = strOptString4;
                }
            }
            String str6 = this.v.k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str6)) {
                str2 = str6;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString5)) {
                str2 = strOptString5;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            q0();
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.y;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.v.j.a;
            String strOptString6 = jSONObject.optString("PcLinksTextColor");
            mVar.getClass();
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar2.c)) {
                strOptString6 = cVar2.c;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.x;
            if (xVar == null) {
                TextView textView = this.c;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            } else if (xVar.a) {
                TextView textView2 = this.c;
                textView2.setPaintFlags(textView2.getPaintFlags() | 8);
            }
            a();
            com.onetrust.otpublishers.headless.UI.Helper.m.s(this.b, this.v.e.b);
            com.onetrust.otpublishers.headless.UI.Helper.m.s(this.d, this.v.h.b);
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = this.v.e.a;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.y;
            TextView textView3 = this.b;
            OTConfiguration oTConfiguration = this.w;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.r(textView3, nVar, oTConfiguration);
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = this.v.j.a.a;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.y;
            TextView textView4 = this.c;
            OTConfiguration oTConfiguration2 = this.w;
            mVar3.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.r(textView4, nVar2, oTConfiguration2);
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar3 = this.v.h.a;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.y;
            TextView textView5 = this.d;
            OTConfiguration oTConfiguration3 = this.w;
            mVar4.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.r(textView5, nVar3, oTConfiguration3);
            this.b.setTextColor(Color.parseColor(this.r));
            this.d.setTextColor(Color.parseColor(str4));
            this.m.setBackgroundColor(Color.parseColor(str5));
            this.l.setBackgroundColor(Color.parseColor(str5));
            this.n.setBackgroundColor(Color.parseColor(str5));
            this.g.setColorFilter(Color.parseColor(str2));
            this.c.setTextColor(Color.parseColor(strOptString6));
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while applying styles to Vendor details, err : "), 6, "OneTrust");
        }
    }

    public final void q0() {
        String str = this.v.c;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            this.t = this.v.c;
        }
        String str2 = this.v.b;
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            this.s = this.v.b;
        }
        String str3 = this.v.d;
        if (str3 == null || com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
            return;
        }
        this.u = this.v.d;
    }
}
