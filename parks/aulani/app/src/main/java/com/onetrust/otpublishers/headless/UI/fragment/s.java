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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class s extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public RelativeLayout a;
    public TextView b;
    public TextView c;
    public TextView d;
    public View e;
    public View f;
    public Button g;
    public RecyclerView h;
    public BottomSheetDialog i;
    public ImageView j;
    public TextView k;
    public Context l;
    public OTPublishersHeadlessSDK m;
    public JSONObject n;
    public com.onetrust.otpublishers.headless.UI.UIProperty.x o;
    public com.onetrust.otpublishers.headless.UI.UIProperty.u p;
    public com.onetrust.otpublishers.headless.UI.Helper.n q;
    public O r;

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
        String strOptString = c.c;
        if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
            strOptString = this.n.optString("PcTextColor");
        }
        textView.setTextColor(Color.parseColor(strOptString));
        if (com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(c.a.b));
    }

    public final /* synthetic */ void b(View view) {
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_save_consent_preferences) {
            this.m.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        } else if (id == R.id.close_cp) {
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.q;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.i;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.m == null) {
            this.m = new OTPublishersHeadlessSDK(applicationContext);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.m;
        if (oTPublishersHeadlessSDK != null) {
            this.r = oTPublishersHeadlessSDK.getUcpHandler();
        }
        this.q = new com.onetrust.otpublishers.headless.UI.Helper.n();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        this.l = context;
        int i = R.layout.fragment_ot_uc_purposes;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.l, (OTConfiguration) null);
        a(viewInflate);
        this.g.setOnClickListener(this);
        this.j.setOnClickListener(this);
        Context context2 = this.l;
        try {
            this.n = this.m.getLegacyPreferenceCenterData();
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in PC data initialization. Error msg = "), 6, "OTUCPurposesFragment");
        }
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = new com.onetrust.otpublishers.headless.UI.UIProperty.y(context2);
            this.o = yVar.a(this.r, iA);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVarD = yVar.a.d();
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVarA = yVar.b.a(iA);
            com.onetrust.otpublishers.headless.UI.UIProperty.f fVar = yVar.d;
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVarB = yVar.a.b();
            fVar.getClass();
            this.p = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(uVarD, uVarA, sVarB);
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Error in ui property object, error message = "), 6, "OTUCPurposesFragment");
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.o;
        if (xVar != null && this.p != null) {
            this.d.setText(xVar.c);
            String strOptString = this.p.a;
            if (strOptString == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                strOptString = this.n.optString("PcBackgroundColor");
            }
            this.a.setBackgroundColor(Color.parseColor(strOptString));
            com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.o.e;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = this.p.z;
            String strOptString2 = c2.c;
            if (strOptString2 == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                strOptString2 = this.n.optString("PcTextColor");
            }
            this.d.setTextColor(Color.parseColor(strOptString2));
            a(this.c, c2);
            TextView textView = this.c;
            c.getClass();
            textView.setVisibility(String.valueOf(true).equalsIgnoreCase(c.d) ? 0 : 8);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.q;
            Context context3 = this.l;
            TextView textView2 = this.c;
            String str = c.e;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.b(context3, textView2, str);
            com.onetrust.otpublishers.headless.UI.UIProperty.C c3 = this.o.f;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c4 = this.p.A;
            a(this.b, c4);
            TextView textView3 = this.b;
            c3.getClass();
            textView3.setVisibility(String.valueOf(true).equalsIgnoreCase(c3.d) ? 0 : 8);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.q;
            Context context4 = this.l;
            TextView textView4 = this.b;
            String str2 = c3.e;
            nVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.b(context4, textView4, str2);
            this.k.setVisibility(this.o.d ? 0 : 8);
            a(this.k, c4);
            this.k.setText(requireContext().getString(R.string.ot_powered_by_one_trust));
            if (this.o.h.size() == 0) {
                this.e.setVisibility(8);
            }
            String str3 = this.p.b;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                this.e.setBackgroundColor(Color.parseColor(str3));
                this.f.setBackgroundColor(Color.parseColor(str3));
            }
            this.h.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.j(this.l, this.o, this.p, this.n.optString("PcTextColor"), this, this.r));
            C0202c c0202c = this.o.g;
            C0202c c0202c2 = this.p.N;
            Button button = this.g;
            button.setText(c0202c2.d());
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = c0202c2.a;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b)) {
                button.setTextSize(Float.parseFloat(iVar.b));
            }
            button.setTextColor(Color.parseColor(!com.onetrust.otpublishers.headless.Internal.d.d(c0202c2.e()) ? c0202c2.e() : this.n.optString("PcButtonTextColor")));
            com.onetrust.otpublishers.headless.UI.Helper.n.a(this.l, button, c0202c2, !com.onetrust.otpublishers.headless.Internal.d.d(c0202c2.b) ? c0202c2.b : this.n.optString("PcButtonColor"), c0202c2.d);
            this.g.setText(c0202c.d());
            String strOptString3 = this.p.O.e;
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3) && ((strOptString3 = this.p.A.c) == null || com.onetrust.otpublishers.headless.Internal.d.d(strOptString3))) {
                strOptString3 = this.n.optString("PcTextColor");
            }
            this.j.setColorFilter(Color.parseColor(strOptString3));
        }
        return viewInflate;
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        this.i = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.q;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.i;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.i.setCancelable(false);
        this.i.setCanceledOnTouchOutside(false);
        this.i.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            dismiss();
        }
        return true;
    }

    public final void a(View view) {
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.consent_preferences_list);
        this.h = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.h.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.d = (TextView) view.findViewById(R.id.title);
        this.g = (Button) view.findViewById(R.id.btn_save_consent_preferences);
        this.c = (TextView) view.findViewById(R.id.consent_preferences_title);
        this.b = (TextView) view.findViewById(R.id.consent_preferences_description);
        this.j = (ImageView) view.findViewById(R.id.close_cp);
        this.e = view.findViewById(R.id.header_rv_divider);
        this.f = view.findViewById(R.id.pc_title_divider);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.s$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.b(view2);
            }
        });
        this.k = (TextView) view.findViewById(R.id.view_powered_by_logo);
        this.a = (RelativeLayout) view.findViewById(R.id.uc_purpose_layout);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
        }
    }
}
