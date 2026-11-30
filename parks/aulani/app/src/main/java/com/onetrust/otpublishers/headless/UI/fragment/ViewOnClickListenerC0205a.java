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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0151a;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnClickListenerC0205a extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public Context a;
    public TextView b;
    public TextView c;
    public Button d;
    public Button e;
    public ImageView f;
    public BottomSheetDialog g;
    public RelativeLayout h;
    public TextView i;
    public com.onetrust.otpublishers.headless.UI.Helper.n j;
    public OTConfiguration k;
    public OTPublishersHeadlessSDK l;
    public com.onetrust.otpublishers.headless.UI.UIProperty.p m;
    public OTConsentUICallback n;

    public static /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return true;
    }

    public final void a(Button button, C0202c c0202c, int i, int i2) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c0202c.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.j;
        OTConfiguration oTConfiguration = this.k;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(button, iVar, oTConfiguration);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            button.setTextSize(Float.parseFloat(iVar.b));
        }
        button.setText(c0202c.d());
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.e())) {
            button.setTextColor(Color.parseColor(c0202c.e()));
        } else if (button.equals(this.e)) {
            button.setTextColor(ContextCompat.getColor(this.a, R.color.blackOT));
        } else {
            button.setTextColor(i2);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.b)) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.a, button, c0202c, c0202c.b, c0202c.d);
            return;
        }
        if (!button.equals(this.e)) {
            button.setBackgroundColor(i);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(Integer.parseInt("3"), ContextCompat.getColor(this.a, R.color.blackOT));
        gradientDrawable.setColor(ContextCompat.getColor(this.a, R.color.whiteOT));
        button.setBackground(gradientDrawable);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        C0151a c0151a = new C0151a(this.a);
        if (id == R.id.btn_accept) {
            c0151a.a("OPT_IN");
            dismiss();
            OTLogger.a("OTAgeGateFragment", 3, "Age-Gate Consent Status: " + this.l.getAgeGatePromptValue());
            OTConsentUICallback oTConsentUICallback = this.n;
            if (oTConsentUICallback != null) {
                oTConsentUICallback.onCompletion();
                return;
            }
            return;
        }
        if (id == R.id.btn_not_now) {
            c0151a.a("OPT_OUT");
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
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.j;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.g;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        this.l = new OTPublishersHeadlessSDK(getContext().getApplicationContext());
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.a = getContext();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.a, this.k);
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            if (!eVar.a(iA, this.a, this.l)) {
                dismiss();
                return null;
            }
        }
        this.j = new com.onetrust.otpublishers.headless.UI.Helper.n();
        View viewA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.a, layoutInflater, viewGroup, R.layout.fragment_ot_age_gate);
        this.d = (Button) viewA.findViewById(R.id.btn_accept);
        this.e = (Button) viewA.findViewById(R.id.btn_not_now);
        this.h = (RelativeLayout) viewA.findViewById(R.id.age_gate_parent_layout);
        this.b = (TextView) viewA.findViewById(R.id.age_gate_title);
        this.c = (TextView) viewA.findViewById(R.id.age_gate_description);
        this.f = (ImageView) viewA.findViewById(R.id.age_gate_logo);
        this.i = (TextView) viewA.findViewById(R.id.view_powered_by_logo);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        try {
            this.m = new com.onetrust.otpublishers.headless.UI.UIProperty.y(this.a).a();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in ui property object, error message = "), 6, "OTAgeGateFragment");
        }
        try {
            a();
            eVar.a(this.i, this.k);
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("error while populating Age-Gate UI "), 6, "OTAgeGateFragment");
        }
        return viewA;
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c, String str) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c.a;
        textView.setText(c.e);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = c.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.j;
        OTConfiguration oTConfiguration = this.k;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, iVar2, oTConfiguration);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
            textView.setTextSize(Float.parseFloat(iVar.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, c.b);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            textView.setTextColor(Color.parseColor(str));
        } else {
            textView.setTextColor(ContextCompat.getColor(this.a, R.color.blackOT));
        }
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        this.g = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.j;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.g;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.g.setCancelable(false);
        this.g.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return ViewOnClickListenerC0205a.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void a() {
        String proxyDomainURLString;
        com.onetrust.otpublishers.headless.UI.UIProperty.p pVar = this.m;
        if (pVar != null) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(pVar.d)) {
                this.h.setBackgroundColor(Color.parseColor(this.m.d));
            } else {
                this.h.setBackgroundColor(ContextCompat.getColor(this.a, R.color.whiteOT));
            }
            int color = ContextCompat.getColor(this.a, R.color.groupItemSelectedBGOT);
            int color2 = ContextCompat.getColor(this.a, R.color.whiteOT);
            com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.m.e;
            a(this.b, c, !com.onetrust.otpublishers.headless.Internal.d.d(c.c) ? c.c : "");
            com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = this.m.f;
            a(this.c, c2, com.onetrust.otpublishers.headless.Internal.d.d(c2.c) ? "" : c2.c);
            a(this.d, this.m.g, color, color2);
            a(this.e, this.m.h, color, color2);
            com.onetrust.otpublishers.headless.UI.UIProperty.p pVar2 = this.m;
            if (pVar2.b) {
                String str = pVar2.c;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                    try {
                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.AgeGateLogo(new URL(str)));
                    } catch (MalformedURLException e) {
                        OTLogger.a("OTAgeGateFragment", 6, "Error while fetching age gate logo using proxy" + e.getMessage());
                        proxyDomainURLString = null;
                    }
                    com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ag, 10000, this.f, proxyDomainURLString, str, "Age Gate Prompt");
                    return;
                }
                this.f.setImageResource(R.drawable.ic_ag);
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
