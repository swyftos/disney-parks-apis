package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$color;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ViewOnClickListenerC0093a extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public Context a;
    public TextView b;
    public TextView c;
    public Button d;
    public Button e;
    public ImageView f;
    public BottomSheetDialog g;
    public RelativeLayout h;
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l i;
    public OTConfiguration j;
    public OTPublishersHeadlessSDK k;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.p l;
    public OTConsentUICallback m;

    public static /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return true;
    }

    public final void a(Button button, C0150c c0150c, int i, int i2) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c0150c.a;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.i;
        OTConfiguration oTConfiguration = this.j;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(button, iVar, oTConfiguration);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
            button.setTextSize(Float.parseFloat(iVar.b));
        }
        button.setText(c0150c.g);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.c)) {
            button.setTextColor(Color.parseColor(c0150c.c));
        } else if (button.equals(this.e)) {
            button.setTextColor(ContextCompat.getColor(this.a, R$color.blackOT));
        } else {
            button.setTextColor(i2);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.b)) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(this.a, button, c0150c, c0150c.b, c0150c.d);
            return;
        }
        if (!button.equals(this.e)) {
            button.setBackgroundColor(i);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt("3"), ContextCompat.getColor(this.a, R$color.blackOT));
        gradientDrawable.setColor(ContextCompat.getColor(this.a, R$color.whiteOT));
        button.setBackground(gradientDrawable);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        com.onetrust.otpublishers.headless.Internal.Helper.a aVar = new com.onetrust.otpublishers.headless.Internal.Helper.a(this.a);
        if (id == R$id.btn_accept) {
            aVar.a("OPT_IN");
            dismiss();
            OTLogger.a("OTAgeGateFragment", 3, "Age-Gate Consent Status: " + this.k.getAgeGatePromptValue());
            OTConsentUICallback oTConsentUICallback = this.m;
            if (oTConsentUICallback != null) {
                oTConsentUICallback.onCompletion();
                return;
            }
            return;
        }
        if (id == R$id.btn_not_now) {
            aVar.a("OPT_OUT");
            dismiss();
            OTLogger.a("OTAgeGateFragment", 3, "Age-Gate Consent Status: " + this.k.getAgeGatePromptValue());
            OTConsentUICallback oTConsentUICallback2 = this.m;
            if (oTConsentUICallback2 != null) {
                oTConsentUICallback2.onCompletion();
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.i;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.g;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        this.k = new OTPublishersHeadlessSDK(getContext().getApplicationContext());
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        this.a = context;
        this.i = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        View viewA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(context, layoutInflater, viewGroup, R$layout.fragment_ot_age_gate);
        this.d = (Button) viewA.findViewById(R$id.btn_accept);
        this.e = (Button) viewA.findViewById(R$id.btn_not_now);
        this.h = (RelativeLayout) viewA.findViewById(R$id.age_gate_parent_layout);
        this.b = (TextView) viewA.findViewById(R$id.age_gate_title);
        this.c = (TextView) viewA.findViewById(R$id.age_gate_description);
        this.f = (ImageView) viewA.findViewById(R$id.age_gate_logo);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        try {
            this.l = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(this.a).a();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error in ui property object, error message = "), 6, "OTAgeGateFragment");
        }
        try {
            a();
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e2, new StringBuilder("error while populating Age-Gate UI "), 6, "OTAgeGateFragment");
        }
        return viewA;
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c, String str) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        textView.setText(c.e);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar2 = c.a;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.i;
        OTConfiguration oTConfiguration = this.j;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, iVar2, oTConfiguration);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            textView.setTextColor(Color.parseColor(str));
        } else {
            textView.setTextColor(ContextCompat.getColor(this.a, R$color.blackOT));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        this.g = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l lVar = this.i;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.g;
        lVar.getClass();
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        this.g.setCancelable(false);
        this.g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return ViewOnClickListenerC0093a.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void a() {
        String proxyDomainURLString;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.p pVar = this.l;
        if (pVar != null) {
            if (!com.onetrust.otpublishers.headless.Internal.d.a(pVar.d)) {
                this.h.setBackgroundColor(Color.parseColor(this.l.d));
            } else {
                this.h.setBackgroundColor(ContextCompat.getColor(this.a, R$color.whiteOT));
            }
            int color = ContextCompat.getColor(this.a, R$color.groupItemSelectedBGOT);
            int color2 = ContextCompat.getColor(this.a, R$color.whiteOT);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = this.l.e;
            a(this.b, c, !com.onetrust.otpublishers.headless.Internal.d.a(c.c) ? c.c : "");
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2 = this.l.f;
            a(this.c, c2, com.onetrust.otpublishers.headless.Internal.d.a(c2.c) ? "" : c2.c);
            a(this.d, this.l.g, color, color2);
            a(this.e, this.l.h, color, color2);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.p pVar2 = this.l;
            if (pVar2.b) {
                String str = pVar2.c;
                if (!com.onetrust.otpublishers.headless.Internal.d.a(str)) {
                    try {
                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.AgeGateLogo(new URL(str)));
                    } catch (MalformedURLException e) {
                        OTLogger.a("OTAgeGateFragment", 6, "Error while fetching age gate logo using proxy" + e.getMessage());
                        proxyDomainURLString = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ag, 10000, this.f, proxyDomainURLString, str, "Age Gate Prompt");
                    return;
                }
                this.f.setImageResource(R$drawable.ic_ag);
                return;
            }
            this.f.getLayoutParams().height = 20;
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        dismiss();
    }
}
