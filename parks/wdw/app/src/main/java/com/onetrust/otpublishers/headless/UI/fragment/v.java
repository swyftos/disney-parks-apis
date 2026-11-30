package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class v extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public Context a;
    public TextView b;
    public TextView c;
    public Button d;
    public Button e;
    public ImageView f;
    public com.google.android.material.bottomsheet.a g;
    public RelativeLayout h;
    public TextView i;
    public com.onetrust.otpublishers.headless.UI.Helper.m j;
    public OTConfiguration k;
    public OTPublishersHeadlessSDK l;
    public com.onetrust.otpublishers.headless.UI.UIProperty.u m;
    public OTConsentUICallback n;

    public static /* synthetic */ boolean l0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return true;
    }

    public final void a() {
        String proxyDomainURLString;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.m;
        if (uVar != null) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(uVar.d)) {
                this.h.setBackgroundColor(androidx.core.content.a.getColor(this.a, mi0.a.whiteOT));
            } else {
                this.h.setBackgroundColor(Color.parseColor(this.m.d));
            }
            int color = androidx.core.content.a.getColor(this.a, mi0.a.groupItemSelectedBGOT);
            int color2 = androidx.core.content.a.getColor(this.a, mi0.a.whiteOT);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.m.e;
            k0(this.b, cVar, !com.onetrust.otpublishers.headless.Internal.d.v(cVar.c) ? cVar.c : "");
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.m.f;
            k0(this.c, cVar2, com.onetrust.otpublishers.headless.Internal.d.v(cVar2.c) ? "" : cVar2.c);
            j0(this.d, this.m.g, color, color2);
            j0(this.e, this.m.h, color, color2);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.m;
            if (!uVar2.b) {
                this.f.getLayoutParams().height = 20;
                return;
            }
            String str = uVar2.c;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                this.f.setImageResource(mi0.c.ic_ag);
                return;
            }
            try {
                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.AgeGateLogo(new URL(str)));
            } catch (MalformedURLException e) {
                OTLogger.a("OTAgeGateFragment", 6, "Error while fetching age gate logo using proxy" + e.getMessage());
                proxyDomainURLString = null;
            }
            com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ag, 10000, this.f, proxyDomainURLString, str, "Age Gate Prompt");
        }
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        this.g = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.j;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.g;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.g.setCancelable(false);
        this.g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return v.l0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void j0(Button button, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, int i, int i2) {
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = hVar.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.j;
        OTConfiguration oTConfiguration = this.k;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.p(button, nVar, oTConfiguration);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            button.setTextSize(Float.parseFloat(nVar.b));
        }
        button.setText(hVar.e());
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.f())) {
            button.setTextColor(Color.parseColor(hVar.f()));
        } else if (button.equals(this.e)) {
            button.setTextColor(androidx.core.content.a.getColor(this.a, mi0.a.blackOT));
        } else {
            button.setTextColor(i2);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.b)) {
            com.onetrust.otpublishers.headless.UI.Helper.m.k(this.a, button, hVar, hVar.b, hVar.d);
            return;
        }
        if (!button.equals(this.e)) {
            button.setBackgroundColor(i);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt("3"), androidx.core.content.a.getColor(this.a, mi0.a.blackOT));
        gradientDrawable.setColor(androidx.core.content.a.getColor(this.a, mi0.a.whiteOT));
        button.setBackground(gradientDrawable);
    }

    public final void k0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar, String str) {
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        textView.setText(cVar.e);
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2 = cVar.a;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.j;
        OTConfiguration oTConfiguration = this.k;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.r(textView, nVar2, oTConfiguration);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            textView.setTextSize(Float.parseFloat(nVar.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            textView.setTextColor(androidx.core.content.a.getColor(this.a, mi0.a.blackOT));
        } else {
            textView.setTextColor(Color.parseColor(str));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        com.onetrust.otpublishers.headless.Internal.Helper.t tVar = new com.onetrust.otpublishers.headless.Internal.Helper.t(this.a);
        if (id == mi0.d.btn_accept) {
            tVar.a("OPT_IN");
            dismiss();
            OTLogger.a("OTAgeGateFragment", 3, "Age-Gate Consent Status: " + this.l.getAgeGatePromptValue());
            OTConsentUICallback oTConsentUICallback = this.n;
            if (oTConsentUICallback != null) {
                oTConsentUICallback.onCompletion();
                return;
            }
            return;
        }
        if (id == mi0.d.btn_not_now) {
            tVar.a("OPT_OUT");
            dismiss();
            OTLogger.a("OTAgeGateFragment", 3, "Age-Gate Consent Status: " + this.l.getAgeGatePromptValue());
            OTConsentUICallback oTConsentUICallback2 = this.n;
            if (oTConsentUICallback2 != null) {
                oTConsentUICallback2.onCompletion();
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.j;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.g;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        this.l = new OTPublishersHeadlessSDK(getContext().getApplicationContext());
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.a = getContext();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.a, this.k);
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (!eVar.k(iA, this.a, this.l)) {
                dismiss();
                return null;
            }
        }
        this.j = new com.onetrust.otpublishers.headless.UI.Helper.m();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(this.a, layoutInflater, viewGroup, mi0.e.fragment_ot_age_gate);
        this.d = (Button) viewD.findViewById(mi0.d.btn_accept);
        this.e = (Button) viewD.findViewById(mi0.d.btn_not_now);
        this.h = (RelativeLayout) viewD.findViewById(mi0.d.age_gate_parent_layout);
        this.b = (TextView) viewD.findViewById(mi0.d.age_gate_title);
        this.c = (TextView) viewD.findViewById(mi0.d.age_gate_description);
        this.f = (ImageView) viewD.findViewById(mi0.d.age_gate_logo);
        this.i = (TextView) viewD.findViewById(mi0.d.view_powered_by_logo);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        try {
            this.m = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(this.a).b();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in ui property object, error message = "), 6, "OTAgeGateFragment");
        }
        try {
            a();
            eVar.d(this.i, this.k);
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("error while populating Age-Gate UI "), 6, "OTAgeGateFragment");
        }
        return viewD;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        dismiss();
    }
}
