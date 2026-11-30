package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class s0 extends com.google.android.material.bottomsheet.b implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public com.google.android.material.bottomsheet.a d;
    public ImageView e;
    public Context f;
    public OTPublishersHeadlessSDK g;
    public RelativeLayout h;
    public RelativeLayout i;
    public LinearLayout j;
    public com.onetrust.otpublishers.headless.UI.UIProperty.e0 k;
    public OTConfiguration l;
    public com.onetrust.otpublishers.headless.UI.Helper.m m;
    public String n;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e o;
    public JSONObject p;

    public final void h0(DialogInterface dialogInterface) {
        this.d = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.m;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.d.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.setTitle(this.o.N);
            this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.r0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return this.a.k0(dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public final void j0(JSONObject jSONObject) {
        this.m.getClass();
        String strI = com.onetrust.otpublishers.headless.UI.Helper.m.i(jSONObject);
        this.a.setText(this.o.N);
        androidx.core.view.r0.o0(this.a, true);
        this.b.setText(strI);
        androidx.core.view.r0.o0(this.b, true);
        JSONArray jSONArray = jSONObject.has("IabIllustrations") ? jSONObject.getJSONArray("IabIllustrations") : null;
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray) && com.onetrust.otpublishers.headless.Internal.d.v("") && !this.o.u.j) {
            return;
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        JSONArray jSONArray2 = jSONArray;
        this.c.setLayoutManager(new LinearLayoutManager(this.f));
        RecyclerView recyclerView = this.c;
        Context context = this.f;
        String str = this.n;
        com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0Var = this.k;
        recyclerView.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.b(context, jSONArray2, str, e0Var, this.l, e0Var, this.o));
    }

    public final boolean k0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.h(i, keyEvent)) {
            return false;
        }
        dismiss();
        return false;
    }

    public final void l0(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.f, this.l);
            com.onetrust.otpublishers.headless.UI.UIProperty.e0 e0VarI = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(iA, this.f).i();
            this.k = e0VarI;
            String str = e0VarI.g.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            this.n = str;
            String str3 = this.k.a;
            String strOptString2 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    str3 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str3 = strOptString2;
                }
            }
            String str4 = this.k.k;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                str2 = str4;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.v(strOptString3)) {
                str2 = strOptString3;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            this.i.setBackgroundColor(Color.parseColor(str3));
            this.h.setBackgroundColor(Color.parseColor(str3));
            this.j.setBackgroundColor(Color.parseColor(str3));
            this.e.setColorFilter(Color.parseColor(str2));
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = this.o;
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = eVar.a;
            com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = eVar.x;
            TextView textView = this.a;
            textView.setTextColor(Color.parseColor(dVar.f()));
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, dVar.p);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.q)) {
                textView.setTextSize(Float.parseFloat(dVar.q));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.m;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = dVar.a;
            OTConfiguration oTConfiguration = this.l;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.r(textView, nVar, oTConfiguration);
            TextView textView2 = this.b;
            textView2.setTextColor(Color.parseColor(dVar2.f()));
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView2, dVar2.p);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar2.q)) {
                textView2.setTextSize(Float.parseFloat(dVar2.q));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.m;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = dVar2.a;
            OTConfiguration oTConfiguration2 = this.l;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.r(textView2, nVar2, oTConfiguration2);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while applying styles to Vendor details, err : "), 6, "OneTrust");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == mi0.d.iab_illustration_detail_back) {
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.m;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.d;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.g == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.q0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f = getContext();
        this.o = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (!this.o.k(com.onetrust.otpublishers.headless.UI.Helper.m.a(this.f, this.l), this.f, this.g) || this.p == null) {
            dismiss();
            return null;
        }
        Context context = this.f;
        int i = mi0.e.ot_iab_illustrations_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(mi0.d.iab_illustration_title);
        this.b = (TextView) viewInflate.findViewById(mi0.d.iab_group_name);
        this.h = (RelativeLayout) viewInflate.findViewById(mi0.d.iab_illustration_detail_header);
        this.i = (RelativeLayout) viewInflate.findViewById(mi0.d.iab_illustration_detail_RL);
        this.e = (ImageView) viewInflate.findViewById(mi0.d.iab_illustration_detail_back);
        this.j = (LinearLayout) viewInflate.findViewById(mi0.d.iab_illustration_linearLyt);
        this.c = viewInflate.findViewById(mi0.d.iab_illustration_details_list);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("IabIllustrations", this.f, viewInflate);
        this.m = new com.onetrust.otpublishers.headless.UI.Helper.m();
        try {
            JSONObject legacyPreferenceCenterData = this.g.getLegacyPreferenceCenterData();
            if (legacyPreferenceCenterData != null) {
                l0(legacyPreferenceCenterData);
                j0(this.p);
                if (legacyPreferenceCenterData.has("PCenterBackText")) {
                    this.e.setContentDescription(legacyPreferenceCenterData.optString("PCenterBackText"));
                }
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while populating Vendor Detail fields"), 6, "IabIllustrations");
        }
        this.e.setOnClickListener(this);
        return viewInflate;
    }
}
