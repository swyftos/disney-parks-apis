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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class e2 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public RelativeLayout a;
    public TextView b;
    public TextView c;
    public TextView d;
    public View e;
    public View f;
    public Button g;
    public RecyclerView h;
    public com.google.android.material.bottomsheet.a i;
    public ImageView j;
    public TextView k;
    public Context l;
    public OTPublishersHeadlessSDK m;
    public JSONObject n;
    public com.onetrust.otpublishers.headless.UI.UIProperty.c0 o;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z p;
    public com.onetrust.otpublishers.headless.UI.Helper.m q;
    public com.onetrust.otpublishers.headless.Internal.Helper.p r;

    public final /* synthetic */ void R(DialogInterface dialogInterface) {
        this.i = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.q;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.i;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.i.setCancelable(false);
        this.i.setCanceledOnTouchOutside(false);
        this.i.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.d2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.U(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void S(View view) {
        RecyclerView recyclerViewFindViewById = view.findViewById(tg0.d.S0);
        this.h = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.h.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.d = (TextView) view.findViewById(tg0.d.H5);
        this.g = (Button) view.findViewById(tg0.d.A0);
        this.c = (TextView) view.findViewById(tg0.d.W0);
        this.b = (TextView) view.findViewById(tg0.d.R0);
        this.j = (ImageView) view.findViewById(tg0.d.N0);
        this.e = view.findViewById(tg0.d.h2);
        this.f = view.findViewById(tg0.d.z4);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.V(view2);
            }
        });
        this.k = (TextView) view.findViewById(tg0.d.U7);
        this.a = (RelativeLayout) view.findViewById(tg0.d.g7);
    }

    public final void T(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        String strOptString = cVar.c;
        if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
            strOptString = this.n.optString("PcTextColor");
        }
        textView.setTextColor(Color.parseColor(strOptString));
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(cVar.a.b));
    }

    public final boolean U(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            dismiss();
        }
        return true;
    }

    public final /* synthetic */ void V(View view) {
        dismiss();
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == tg0.d.A0) {
            this.m.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        } else if (id == tg0.d.N0) {
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.q;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.i;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.m == null) {
            this.m = new OTPublishersHeadlessSDK(applicationContext);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.m;
        if (oTPublishersHeadlessSDK != null) {
            this.r = oTPublishersHeadlessSDK.getUcpHandler();
        }
        this.q = new com.onetrust.otpublishers.headless.UI.Helper.m();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.c2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.R(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        this.l = context;
        int i = tg0.e.h;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, tg0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.l, null);
        S(viewInflate);
        this.g.setOnClickListener(this);
        this.j.setOnClickListener(this);
        Context context2 = this.l;
        try {
            this.n = this.m.getLegacyPreferenceCenterData();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in PC data initialization. Error msg = "), 6, "OTUCPurposesFragment");
        }
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.d0 d0Var = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(context2);
            this.o = d0Var.d(this.r, iA);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVarH = d0Var.a.h();
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVarG = d0Var.b.g(iA);
            com.onetrust.otpublishers.headless.UI.UIProperty.k kVar = d0Var.d;
            com.onetrust.otpublishers.headless.UI.UIProperty.x xVarD = d0Var.a.d();
            kVar.getClass();
            this.p = com.onetrust.otpublishers.headless.UI.UIProperty.k.l(zVarH, zVarG, xVarD);
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("Error in ui property object, error message = "), 6, "OTUCPurposesFragment");
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.c0 c0Var = this.o;
        if (c0Var != null && this.p != null) {
            this.d.setText(c0Var.c);
            String strOptString = this.p.a;
            if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString)) {
                strOptString = this.n.optString("PcBackgroundColor");
            }
            this.a.setBackgroundColor(Color.parseColor(strOptString));
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.o.e;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.p.z;
            String strOptString2 = cVar2.c;
            if (strOptString2 == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                strOptString2 = this.n.optString("PcTextColor");
            }
            this.d.setTextColor(Color.parseColor(strOptString2));
            T(this.c, cVar2);
            TextView textView = this.c;
            cVar.getClass();
            textView.setVisibility(String.valueOf(true).equalsIgnoreCase(cVar.d) ? 0 : 8);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.q;
            Context context3 = this.l;
            TextView textView2 = this.c;
            String str = cVar.e;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.z(context3, textView2, str);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = this.o.f;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = this.p.A;
            T(this.b, cVar4);
            TextView textView3 = this.b;
            cVar3.getClass();
            textView3.setVisibility(String.valueOf(true).equalsIgnoreCase(cVar3.d) ? 0 : 8);
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.q;
            Context context4 = this.l;
            TextView textView4 = this.b;
            String str2 = cVar3.e;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.z(context4, textView4, str2);
            this.k.setVisibility(this.o.d ? 0 : 8);
            T(this.k, cVar4);
            this.k.setText(requireContext().getString(tg0.f.d));
            if (this.o.h.size() == 0) {
                this.e.setVisibility(8);
            }
            String str3 = this.p.b;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                this.e.setBackgroundColor(Color.parseColor(str3));
                this.f.setBackgroundColor(Color.parseColor(str3));
            }
            this.h.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.x(this.l, this.o, this.p, this.n.optString("PcTextColor"), this, this.r));
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.o.g;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.p.N;
            Button button = this.g;
            button.setText(hVar2.e());
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = hVar2.a;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
                button.setTextSize(Float.parseFloat(nVar.b));
            }
            button.setTextColor(Color.parseColor(!com.onetrust.otpublishers.headless.Internal.d.v(hVar2.f()) ? hVar2.f() : this.n.optString("PcButtonTextColor")));
            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.l, button, hVar2, !com.onetrust.otpublishers.headless.Internal.d.v(hVar2.b) ? hVar2.b : this.n.optString("PcButtonColor"), hVar2.d);
            this.g.setText(hVar.e());
            String strOptString3 = this.p.O.e;
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString3) && ((strOptString3 = this.p.A.c) == null || com.onetrust.otpublishers.headless.Internal.d.v(strOptString3))) {
                strOptString3 = this.n.optString("PcTextColor");
            }
            this.j.setColorFilter(Color.parseColor(strOptString3));
        }
        return viewInflate;
    }
}
