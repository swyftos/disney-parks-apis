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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnClickListenerC0211g extends BottomSheetDialogFragment implements View.OnClickListener {
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public BottomSheetDialog d;
    public ImageView e;
    public Context f;
    public OTPublishersHeadlessSDK g;
    public RelativeLayout h;
    public RelativeLayout i;
    public LinearLayout j;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z k;
    public OTConfiguration l;
    public com.onetrust.otpublishers.headless.UI.Helper.n m;
    public String n;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e o;
    public JSONObject p;

    public final void a(DialogInterface dialogInterface) {
        this.d = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.m;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.d.setCancelable(false);
        BottomSheetDialog bottomSheetDialog2 = this.d;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setTitle(this.o.N);
            this.d.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return this.f$0.a(dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.f, this.l);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVarD = new com.onetrust.otpublishers.headless.UI.UIProperty.y(iA, this.f).d();
            this.k = zVarD;
            String str = zVarD.g.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            this.n = str;
            String str3 = this.k.a;
            String strOptString2 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    str3 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str3 = strOptString2;
                }
            }
            String str4 = this.k.k;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                str2 = str4;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                str2 = strOptString3;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            this.i.setBackgroundColor(Color.parseColor(str3));
            this.h.setBackgroundColor(Color.parseColor(str3));
            this.j.setBackgroundColor(Color.parseColor(str3));
            this.e.setColorFilter(Color.parseColor(str2));
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = this.o;
            com.onetrust.otpublishers.headless.UI.Helper.c cVar = eVar.a;
            com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = eVar.x;
            TextView textView = this.a;
            textView.setTextColor(Color.parseColor(cVar.e()));
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, cVar.p);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.q)) {
                textView.setTextSize(Float.parseFloat(cVar.q));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.m;
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = cVar.a;
            OTConfiguration oTConfiguration = this.l;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, iVar, oTConfiguration);
            TextView textView2 = this.b;
            textView2.setTextColor(Color.parseColor(cVar2.e()));
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView2, cVar2.p);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar2.q)) {
                textView2.setTextSize(Float.parseFloat(cVar2.q));
            }
            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.m;
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = cVar2.a;
            OTConfiguration oTConfiguration2 = this.l;
            nVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(textView2, iVar2, oTConfiguration2);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while applying styles to Vendor details, err : "), 6, "OneTrust");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.iab_illustration_detail_back) {
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.m;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.d;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.g == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.g$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f = getContext();
        this.o = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (!this.o.a(com.onetrust.otpublishers.headless.UI.Helper.n.a(this.f, this.l), this.f, this.g) || this.p == null) {
            dismiss();
            return null;
        }
        Context context = this.f;
        int i = R.layout.ot_iab_illustrations_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(R.id.iab_illustration_title);
        this.b = (TextView) viewInflate.findViewById(R.id.iab_group_name);
        this.h = (RelativeLayout) viewInflate.findViewById(R.id.iab_illustration_detail_header);
        this.i = (RelativeLayout) viewInflate.findViewById(R.id.iab_illustration_detail_RL);
        this.e = (ImageView) viewInflate.findViewById(R.id.iab_illustration_detail_back);
        this.j = (LinearLayout) viewInflate.findViewById(R.id.iab_illustration_linearLyt);
        this.c = viewInflate.findViewById(R.id.iab_illustration_details_list);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("IabIllustrations", this.f, viewInflate);
        this.m = new com.onetrust.otpublishers.headless.UI.Helper.n();
        try {
            JSONObject legacyPreferenceCenterData = this.g.getLegacyPreferenceCenterData();
            if (legacyPreferenceCenterData != null) {
                b(legacyPreferenceCenterData);
                a(this.p);
                if (legacyPreferenceCenterData.has("PCenterBackText")) {
                    this.e.setContentDescription(legacyPreferenceCenterData.optString("PCenterBackText"));
                }
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while populating Vendor Detail fields"), 6, "IabIllustrations");
        }
        this.e.setOnClickListener(this);
        return viewInflate;
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(i, keyEvent)) {
            return false;
        }
        dismiss();
        return false;
    }

    public final void a(JSONObject jSONObject) {
        this.m.getClass();
        String strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(jSONObject);
        this.a.setText(this.o.N);
        ViewCompat.setAccessibilityHeading(this.a, true);
        this.b.setText(strA);
        ViewCompat.setAccessibilityHeading(this.b, true);
        JSONArray jSONArray = jSONObject.has("IabIllustrations") ? jSONObject.getJSONArray("IabIllustrations") : null;
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) && com.onetrust.otpublishers.headless.Internal.d.d("") && !this.o.u.j) {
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
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.k;
        recyclerView.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.b(context, jSONArray2, str, zVar, this.l, zVar, this.o));
    }
}
