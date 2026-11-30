package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class L extends BottomSheetDialogFragment implements View.OnClickListener {
    public OTPublishersHeadlessSDK A;
    public JSONObject B;
    public SwitchCompat C;
    public SwitchCompat D;
    public RecyclerView E;
    public RecyclerView F;
    public RecyclerView G;
    public RecyclerView H;
    public RecyclerView I;
    public RecyclerView J;
    public RecyclerView K;
    public RelativeLayout L;
    public RelativeLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public String P;
    public b Q;
    public View R;
    public View S;
    public String T;
    public String U;
    public String V;
    public String W;
    public String X;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z Y;
    public OTConfiguration Z;
    public String a;
    public com.onetrust.otpublishers.headless.UI.UIProperty.s a0;
    public String b;
    public com.onetrust.otpublishers.headless.UI.Helper.n b0;
    public TextView c;
    public com.onetrust.otpublishers.headless.Internal.Event.a c0;
    public TextView d;
    public TextView d0;
    public TextView e;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e e0;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public RecyclerView v;
    public RelativeLayout w;
    public BottomSheetDialog x;
    public ImageView y;
    public Context z;

    public interface a {
        void a(JSONObject jSONObject);
    }

    public interface b {
        void a();
    }

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.x = (BottomSheetDialog) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.x;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
        this.x.setCancelable(false);
        BottomSheetDialog bottomSheetDialog2 = this.x;
        if (bottomSheetDialog2 != null && (jSONObject = this.B) != null) {
            bottomSheetDialog2.setTitle(jSONObject.optString("name"));
        }
        this.x.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final /* synthetic */ void b(CompoundButton compoundButton, boolean z) {
        this.A.updateVendorLegitInterest(OTVendorListMode.IAB, this.P, z);
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
            Context context = this.z;
            SwitchCompat switchCompat = this.D;
            String str = this.X;
            String str2 = this.V;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(context, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.b0;
        Context context2 = this.z;
        SwitchCompat switchCompat2 = this.D;
        String str3 = this.X;
        String str4 = this.W;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, switchCompat2, str3, str4);
    }

    public final void c() {
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
            }
        });
        this.D.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.b(compoundButton, z);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(view);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(view);
            }
        });
    }

    public final void d() {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.Y.e.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
        TextView textView = this.c;
        OTConfiguration oTConfiguration = this.Z;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView, iVar, oTConfiguration);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.Y.j.a.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.b0;
        TextView textView2 = this.d;
        OTConfiguration oTConfiguration2 = this.Z;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView2, iVar2, oTConfiguration2);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.b0;
        TextView textView3 = this.e;
        OTConfiguration oTConfiguration3 = this.Z;
        nVar3.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView3, iVar2, oTConfiguration3);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = this.Y.f.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.b0;
        TextView textView4 = this.f;
        OTConfiguration oTConfiguration4 = this.Z;
        nVar4.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView4, iVar3, oTConfiguration4);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar5 = this.b0;
        TextView textView5 = this.g;
        OTConfiguration oTConfiguration5 = this.Z;
        nVar5.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView5, iVar3, oTConfiguration5);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar6 = this.b0;
        TextView textView6 = this.h;
        OTConfiguration oTConfiguration6 = this.Z;
        nVar6.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView6, iVar3, oTConfiguration6);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar7 = this.b0;
        TextView textView7 = this.j;
        OTConfiguration oTConfiguration7 = this.Z;
        nVar7.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView7, iVar3, oTConfiguration7);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar8 = this.b0;
        TextView textView8 = this.l;
        OTConfiguration oTConfiguration8 = this.Z;
        nVar8.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView8, iVar3, oTConfiguration8);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar9 = this.b0;
        TextView textView9 = this.m;
        OTConfiguration oTConfiguration9 = this.Z;
        nVar9.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView9, iVar3, oTConfiguration9);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar10 = this.b0;
        TextView textView10 = this.k;
        OTConfiguration oTConfiguration10 = this.Z;
        nVar10.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView10, iVar3, oTConfiguration10);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar11 = this.b0;
        TextView textView11 = this.q;
        OTConfiguration oTConfiguration11 = this.Z;
        nVar11.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView11, iVar3, oTConfiguration11);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar12 = this.b0;
        TextView textView12 = this.t;
        OTConfiguration oTConfiguration12 = this.Z;
        nVar12.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView12, iVar3, oTConfiguration12);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar13 = this.b0;
        TextView textView13 = this.u;
        OTConfiguration oTConfiguration13 = this.Z;
        nVar13.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView13, iVar3, oTConfiguration13);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar4 = this.Y.g.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar14 = this.b0;
        TextView textView14 = this.r;
        OTConfiguration oTConfiguration14 = this.Z;
        nVar14.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView14, iVar4, oTConfiguration14);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar15 = this.b0;
        TextView textView15 = this.s;
        OTConfiguration oTConfiguration15 = this.Z;
        nVar15.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView15, iVar4, oTConfiguration15);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar16 = this.b0;
        TextView textView16 = this.i;
        OTConfiguration oTConfiguration16 = this.Z;
        nVar16.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView16, iVar4, oTConfiguration16);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar5 = this.Y.h.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar17 = this.b0;
        TextView textView17 = this.o;
        OTConfiguration oTConfiguration17 = this.Z;
        nVar17.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView17, iVar5, oTConfiguration17);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar6 = this.Y.i.a;
        com.onetrust.otpublishers.headless.UI.Helper.n nVar18 = this.b0;
        TextView textView18 = this.p;
        OTConfiguration oTConfiguration18 = this.Z;
        nVar18.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(textView18, iVar6, oTConfiguration18);
    }

    public final void e() {
        String str = this.Y.c;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            this.W = this.Y.c;
        }
        String str2 = this.Y.b;
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            this.V = this.Y.b;
        }
        String str3 = this.Y.d;
        if (str3 == null || com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
            return;
        }
        this.X = this.Y.d;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == R.id.vendor_detail_back) {
            dismiss();
            b bVar = this.Q;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        if (id == R.id.VD_vendors_privacy_notice) {
            com.onetrust.otpublishers.headless.Internal.d.a(this.z, this.a);
        } else if (id == R.id.VD_vendors_li_privacy_notice) {
            com.onetrust.otpublishers.headless.Internal.d.a(this.z, this.b);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
        FragmentActivity activity = getActivity();
        BottomSheetDialog bottomSheetDialog = this.x;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(activity, bottomSheetDialog);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.A == null && getActivity() != null) {
            this.A = new OTPublishersHeadlessSDK(getActivity());
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.z = getContext();
        this.e0 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
        if (!this.e0.a(com.onetrust.otpublishers.headless.UI.Helper.n.a(this.z, this.Z), this.z, this.A)) {
            dismiss();
            return null;
        }
        Context context = this.z;
        int i = R.layout.ot_vendors_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.c = (TextView) viewInflate.findViewById(R.id.VD_vendor_name);
        this.d = (TextView) viewInflate.findViewById(R.id.VD_vendors_privacy_notice);
        this.e = (TextView) viewInflate.findViewById(R.id.VD_vendors_li_privacy_notice);
        this.L = (RelativeLayout) viewInflate.findViewById(R.id.vendor_detail_header);
        this.M = (RelativeLayout) viewInflate.findViewById(R.id.vendor_detail_RL);
        this.n = (TextView) viewInflate.findViewById(R.id.VD_page_title);
        this.y = (ImageView) viewInflate.findViewById(R.id.vendor_detail_back);
        this.C = viewInflate.findViewById(R.id.VD_consent_switch);
        this.D = viewInflate.findViewById(R.id.VD_LI_switch);
        this.N = (LinearLayout) viewInflate.findViewById(R.id.vd_linearLyt);
        this.o = (TextView) viewInflate.findViewById(R.id.VD_consent_title);
        this.p = (TextView) viewInflate.findViewById(R.id.VD_LISwitch_title);
        this.R = viewInflate.findViewById(R.id.name_view);
        this.S = viewInflate.findViewById(R.id.consent_title_view);
        this.E = viewInflate.findViewById(R.id.vd_purpose_rv);
        this.F = viewInflate.findViewById(R.id.vd_declaration_rv);
        this.G = viewInflate.findViewById(R.id.vd_liPurpose_rv);
        this.H = viewInflate.findViewById(R.id.vd_feature_rv);
        this.I = viewInflate.findViewById(R.id.vd_spFeature_rv);
        this.J = viewInflate.findViewById(R.id.vd_SpPurpose_rv);
        this.f = (TextView) viewInflate.findViewById(R.id.VD_purpose_title);
        this.g = (TextView) viewInflate.findViewById(R.id.VD_declaration_title);
        this.h = (TextView) viewInflate.findViewById(R.id.VD_retention_title);
        this.i = (TextView) viewInflate.findViewById(R.id.VD_standard_retention_title);
        this.j = (TextView) viewInflate.findViewById(R.id.VD_LIPurpose_title);
        this.k = (TextView) viewInflate.findViewById(R.id.VD_Feature_title);
        this.m = (TextView) viewInflate.findViewById(R.id.VD_SpFeature_title);
        this.l = (TextView) viewInflate.findViewById(R.id.VD_SpPurpose_title);
        this.q = (TextView) viewInflate.findViewById(R.id.VD_lifespan_label);
        this.r = (TextView) viewInflate.findViewById(R.id.VD_lifespan_value);
        this.s = (TextView) viewInflate.findViewById(R.id.VD_lifespan_desc);
        this.w = (RelativeLayout) viewInflate.findViewById(R.id.disclosure_RL);
        this.t = (TextView) viewInflate.findViewById(R.id.VD_disclosure_title);
        this.K = viewInflate.findViewById(R.id.VD_disclosure_rv);
        this.O = (LinearLayout) viewInflate.findViewById(R.id.scrollable_content);
        this.d0 = (TextView) viewInflate.findViewById(R.id.view_powered_by_logo);
        this.u = (TextView) viewInflate.findViewById(R.id.VD_domain_used_title);
        this.v = viewInflate.findViewById(R.id.VD_domains_rv);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a("VendorDetail", this.z, viewInflate);
        this.b0 = new com.onetrust.otpublishers.headless.UI.Helper.n();
        c();
        try {
            JSONObject legacyPreferenceCenterData = this.A.getLegacyPreferenceCenterData();
            b(legacyPreferenceCenterData);
            String strOptString = legacyPreferenceCenterData.optString("BConsentText");
            this.o.setText(strOptString);
            this.C.setContentDescription(strOptString);
            String strOptString2 = legacyPreferenceCenterData.optString("BLegitInterestText");
            this.p.setText(strOptString2);
            this.D.setContentDescription(strOptString2);
            if (legacyPreferenceCenterData.has("PCenterViewPrivacyPolicyText")) {
                this.d.setText(legacyPreferenceCenterData.getString("PCenterViewPrivacyPolicyText"));
                if (legacyPreferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    ViewCompat.setAccessibilityDelegate(this.d, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel")));
                }
            }
            if (legacyPreferenceCenterData.has("PCIABVendorLegIntClaimText")) {
                this.e.setText(legacyPreferenceCenterData.getString("PCIABVendorLegIntClaimText"));
                if (legacyPreferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    ViewCompat.setAccessibilityDelegate(this.e, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel")));
                }
            }
            if (legacyPreferenceCenterData.has("PCenterBackText")) {
                this.y.setContentDescription(legacyPreferenceCenterData.optString("PCenterBackText"));
            }
            if (getArguments() != null) {
                String string = getArguments().getString("vendorId");
                this.P = string;
                JSONObject vendorDetails = this.A.getVendorDetails(OTVendorListMode.IAB, string);
                this.B = vendorDetails;
                if (vendorDetails != null) {
                    String string2 = vendorDetails.getString("name");
                    JSONObject jSONObjectOptJSONObject = this.B.optJSONObject("dataRetention");
                    this.c.setText(string2);
                    ViewCompat.setAccessibilityHeading(this.c, true);
                    if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.z)) {
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.z, string2, this.N, R.id.VD_consent_switch);
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.z, string2, this.N, R.id.VD_LI_switch);
                    }
                    String str = this.e0.M;
                    JSONObject jSONObject = this.B;
                    String strA = com.onetrust.otpublishers.headless.Internal.d.e(str) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(legacyPreferenceCenterData, jSONObject, false) : jSONObject.optString("policyUrl");
                    this.a = strA;
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                        this.d.setVisibility(8);
                    }
                    String strA2 = com.onetrust.otpublishers.headless.Internal.d.e(this.e0.M) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(legacyPreferenceCenterData, this.B, true) : "";
                    this.b = strA2;
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strA2)) {
                        this.e.setVisibility(0);
                    }
                    this.q.setText(legacyPreferenceCenterData.optString("PCenterVendorListLifespan") + ":");
                    this.s.setText(legacyPreferenceCenterData.optString("PCenterVendorListNonCookieUsage"));
                    this.r.setText(com.onetrust.otpublishers.headless.UI.Helper.n.a(this.B.optLong("cookieMaxAgeSeconds"), legacyPreferenceCenterData));
                    c(legacyPreferenceCenterData);
                    a(legacyPreferenceCenterData, jSONObjectOptJSONObject);
                    b(jSONObjectOptJSONObject, legacyPreferenceCenterData);
                }
            }
            this.e0.a(this.d0, this.Z);
            return viewInflate;
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while populating Vendor Detail fields"), 6, "VendorDetail");
            return viewInflate;
        }
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        JSONObject jSONObject = this.B;
        if (jSONObject == null) {
            return;
        }
        try {
            int i = jSONObject.getInt(OTVendorUtils.CONSENT_TYPE);
            int i2 = this.B.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (i == 0) {
                this.C.setChecked(false);
                com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
                Context context = this.z;
                SwitchCompat switchCompat = this.C;
                String str = this.X;
                String str2 = this.W;
                nVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(context, switchCompat, str, str2);
            } else if (i != 1) {
                this.C.setVisibility(8);
                this.o.setVisibility(8);
                this.R.setVisibility(8);
            } else {
                this.C.setChecked(true);
                com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.b0;
                Context context2 = this.z;
                SwitchCompat switchCompat2 = this.C;
                String str3 = this.X;
                String str4 = this.V;
                nVar2.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, switchCompat2, str3, str4);
            }
            if (i2 == 0) {
                this.D.setChecked(false);
                com.onetrust.otpublishers.headless.UI.Helper.n nVar3 = this.b0;
                Context context3 = this.z;
                SwitchCompat switchCompat3 = this.D;
                String str5 = this.X;
                String str6 = this.W;
                nVar3.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.n.a(context3, switchCompat3, str5, str6);
                return;
            }
            if (i2 != 1) {
                this.D.setVisibility(8);
                this.p.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            this.D.setChecked(true);
            com.onetrust.otpublishers.headless.UI.Helper.n nVar4 = this.b0;
            Context context4 = this.z;
            SwitchCompat switchCompat4 = this.D;
            String str7 = this.X;
            String str8 = this.V;
            nVar4.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(context4, switchCompat4, str7, str8);
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while setting toggle values"), 6, "VendorDetail");
        }
    }

    public final void b(View view) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
        bVar.b = this.P;
        bVar.c = this.D.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.c0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        dismiss();
        b bVar = this.Q;
        if (bVar == null) {
            return false;
        }
        bVar.a();
        return false;
    }

    public final /* synthetic */ void a(CompoundButton compoundButton, boolean z) {
        this.A.updateVendorConsent(OTVendorListMode.IAB, this.P, z);
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
            Context context = this.z;
            SwitchCompat switchCompat = this.C;
            String str = this.X;
            String str2 = this.V;
            nVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.n.a(context, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.n nVar2 = this.b0;
        Context context2 = this.z;
        SwitchCompat switchCompat2 = this.C;
        String str3 = this.X;
        String str4 = this.W;
        nVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, switchCompat2, str3, str4);
    }

    public final void a(View view) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = this.P;
        bVar.c = this.C.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.c0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.e = OTVendorListMode.IAB;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.c0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (com.onetrust.otpublishers.headless.Internal.d.e(this.e0.M)) {
            this.h.setText(jSONObject2.optString("PCVListDataRetentionText", getString(R.string.ot_vd_data_retention_title)));
            this.h.setVisibility(0);
            ViewCompat.setAccessibilityHeading(this.h, true);
            if (jSONObject == null || !jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.getString("stdRetention"))) {
                return;
            }
            String string = jSONObject.getString("stdRetention");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string) || Integer.parseInt(string) < 0) {
                return;
            }
            this.i.setVisibility(0);
            this.i.setText(jSONObject2.optString("PCVListStdRetentionText", getString(R.string.ot_vd_standard_data_retention)) + " (" + string + " " + jSONObject2.optString("PCenterVendorListLifespanDays") + ")");
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x008c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0090  */
    /* JADX WARN: Code duplicated, block: B:15:0x0097  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:32:0x0109  */
    /* JADX WARN: Code duplicated, block: B:35:0x011c  */
    public final void c(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        if (this.B.has("deviceStorageDisclosureUrl")) {
            this.t.setVisibility(8);
            this.t.setText(jSONObject.optString("PCenterVendorListDisclosure") + ":");
            String string = this.B.getString("deviceStorageDisclosureUrl");
            Context context = this.z;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z2) {
                if (z2) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                    z = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        z = false;
                    }
                }
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    z = false;
                    hVar = null;
                }
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z3) {
                if (z3) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string4 = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                jSONObject2 = new JSONObject(string4);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject2.has("purposes")) {
                jSONObject3 = jSONObject2.getJSONObject("purposes");
            }
            a(string, jSONObject, jSONObject3);
            return;
        }
        this.w.setVisibility(8);
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = null;
        if (this.B.getJSONArray("purposes").length() > 0) {
            this.f.setVisibility(0);
            TextView textView = this.f;
            textView.setText(jSONObject.optString("BConsentPurposesText", getString(R.string.ot_vd_purposes_consent_title)));
            ViewCompat.setAccessibilityHeading(textView, true);
            this.E.setVisibility(0);
            this.E.setLayoutManager(new LinearLayoutManager(this.z));
            this.E.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("purposes"), this.T, this.Y, this.Z, (jSONObject2 == null || !jSONObject2.has("purposes")) ? null : jSONObject2.getJSONObject("purposes"), jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.E.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("legIntPurposes").length() > 0) {
            this.j.setVisibility(0);
            TextView textView2 = this.j;
            textView2.setText(jSONObject.optString("BLegitimateInterestPurposesText", getString(R.string.ot_vd_LIPurposes_consent_title)));
            ViewCompat.setAccessibilityHeading(textView2, true);
            this.G.setVisibility(0);
            this.G.setLayoutManager(new LinearLayoutManager(this.z));
            this.G.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("legIntPurposes"), this.T, this.Y, this.Z, null, null));
            this.G.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("features").length() > 0) {
            this.k.setVisibility(0);
            TextView textView3 = this.k;
            textView3.setText(jSONObject.optString("BFeaturesText", getString(R.string.ot_vd_feature_consent_title)));
            ViewCompat.setAccessibilityHeading(textView3, true);
            this.H.setVisibility(0);
            this.H.setLayoutManager(new LinearLayoutManager(this.z));
            this.H.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("features"), this.T, this.Y, this.Z, null, null));
            this.H.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("specialFeatures").length() > 0) {
            this.m.setVisibility(0);
            TextView textView4 = this.m;
            textView4.setText(jSONObject.optString("BSpecialFeaturesText", getString(R.string.ot_vd_SpFeature_consent_title)));
            ViewCompat.setAccessibilityHeading(textView4, true);
            this.I.setVisibility(0);
            this.I.setLayoutManager(new LinearLayoutManager(this.z));
            this.I.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("specialFeatures"), this.T, this.Y, this.Z, null, null));
            this.I.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("specialPurposes").length() > 0) {
            this.l.setVisibility(0);
            TextView textView5 = this.l;
            textView5.setText(jSONObject.optString("BSpecialPurposesText", getString(R.string.ot_vd_SpPurposes_consent_title)));
            ViewCompat.setAccessibilityHeading(textView5, true);
            this.J.setVisibility(0);
            this.J.setLayoutManager(new LinearLayoutManager(this.z));
            if (jSONObject2 != null && jSONObject2.has("purposes")) {
                jSONObject3 = jSONObject2.getJSONObject("specialPurposes");
            }
            this.J.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("specialPurposes"), this.T, this.Y, this.Z, jSONObject3, jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.J.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("dataDeclaration").length() > 0) {
            this.g.setText(jSONObject.optString("PCVListDataDeclarationText", getString(R.string.ot_vd_data_declaration_title)));
            this.g.setVisibility(0);
            ViewCompat.setAccessibilityHeading(this.g, true);
            this.F.setVisibility(0);
            this.F.setLayoutManager(new LinearLayoutManager(this.z));
            this.F.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("dataDeclaration"), this.T, this.Y, this.Z, null, null));
            this.F.setNestedScrollingEnabled(false);
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.n.a(this.z, this.Z);
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = new com.onetrust.otpublishers.headless.UI.UIProperty.y(iA, this.z);
            this.Y = yVar.d();
            this.a0 = yVar.a.b();
            a(jSONObject);
            String str = this.Y.f.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            String str3 = this.Y.h.c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    str3 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str3 = strOptString2;
                }
            }
            String str4 = this.Y.i.c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString3)) {
                    str4 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str4 = strOptString3;
                }
            }
            String str5 = this.Y.a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString4)) {
                    str5 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str5 = strOptString4;
                }
            }
            String str6 = this.Y.k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str6)) {
                str2 = str6;
            } else if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString5)) {
                str2 = strOptString5;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            e();
            com.onetrust.otpublishers.headless.UI.Helper.n nVar = this.b0;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.Y.j.a;
            String strOptString6 = jSONObject.optString("PcLinksTextColor");
            nVar.getClass();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
                strOptString6 = c.c;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.a0;
            if (sVar != null) {
                if (sVar.a) {
                    TextView textView = this.d;
                    textView.setPaintFlags(textView.getPaintFlags() | 8);
                    TextView textView2 = this.e;
                    textView2.setPaintFlags(textView2.getPaintFlags() | 8);
                }
            } else {
                TextView textView3 = this.d;
                textView3.setPaintFlags(textView3.getPaintFlags() | 8);
                TextView textView4 = this.e;
                textView4.setPaintFlags(textView4.getPaintFlags() | 8);
            }
            a();
            b();
            d();
            a(str5, str3, str4, str, str2, strOptString6);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while applying styles to Vendor details, err : "), 6, "OneTrust");
        }
    }

    public final void a(String str, final JSONObject jSONObject, final JSONObject jSONObject2) {
        a aVar = new a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.L$$ExternalSyntheticLambda6
            @Override // com.onetrust.otpublishers.headless.UI.fragment.L.a
            public final void a(JSONObject jSONObject3) {
                this.f$0.a(jSONObject2, jSONObject, jSONObject3);
            }
        };
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.z, "OTT_DEFAULT_USER");
        OTLogger.a("NetworkRequestHandler", 3, "IAB Vendor Disclosure API called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new com.onetrust.otpublishers.headless.Internal.Network.e(new JSONObject[1], aVar));
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        com.onetrust.otpublishers.headless.UI.adapter.q qVar = new com.onetrust.otpublishers.headless.UI.adapter.q(jSONObject3, this.A, this.Y, jSONObject, this.Z);
        try {
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                this.w.setVisibility(8);
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3) && jSONObject3.has("disclosures") && jSONObject3.getJSONArray("disclosures").length() > 0) {
                this.w.setVisibility(0);
                this.t.setVisibility(0);
                this.K.setLayoutManager(new LinearLayoutManager(this.z));
                this.K.setAdapter(qVar);
            }
            JSONArray jSONArray = new JSONArray();
            if (jSONObject3.has("domains")) {
                jSONArray = jSONObject3.getJSONArray("domains");
            }
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                return;
            }
            this.w.setVisibility(0);
            this.u.setVisibility(0);
            this.u.setText(jSONObject2.optString("PCVLSDomainsUsed"));
            com.onetrust.otpublishers.headless.UI.adapter.r rVar = new com.onetrust.otpublishers.headless.UI.adapter.r(jSONArray, jSONObject2, this.Y, this.Z);
            this.v.setLayoutManager(new LinearLayoutManager(this.z));
            this.v.setAdapter(rVar);
        } catch (JSONException e) {
            C0164n.a("showVendorDisclosureDetails: ", e, 6, "VendorDetail");
        }
    }

    public final void b() {
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.c, this.Y.e.b);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.o, this.Y.h.b);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.p, this.Y.i.b);
        String str = this.Y.f.b;
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.f, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.g, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.h, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.k, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.m, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.l, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.j, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.q, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.t, str);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.u, str);
        String str2 = this.Y.g.b;
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.r, str2);
        com.onetrust.otpublishers.headless.UI.Helper.n.a(this.s, str2);
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6) {
        this.c.setTextColor(Color.parseColor(this.U));
        this.n.setTextColor(Color.parseColor(this.U));
        this.o.setTextColor(Color.parseColor(str2));
        this.p.setTextColor(Color.parseColor(str3));
        this.M.setBackgroundColor(Color.parseColor(str));
        this.L.setBackgroundColor(Color.parseColor(str));
        this.O.setBackgroundColor(Color.parseColor(str));
        this.N.setBackgroundColor(Color.parseColor(str));
        this.y.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        this.d.setTextColor(Color.parseColor(str6));
        this.e.setTextColor(Color.parseColor(str6));
        this.f.setTextColor(Color.parseColor(str4));
        this.g.setTextColor(Color.parseColor(str4));
        this.h.setTextColor(Color.parseColor(str4));
        this.l.setTextColor(Color.parseColor(str4));
        this.m.setTextColor(Color.parseColor(str4));
        this.k.setTextColor(Color.parseColor(str4));
        this.j.setTextColor(Color.parseColor(str4));
        this.q.setTextColor(Color.parseColor(str4));
        this.s.setTextColor(Color.parseColor(this.T));
        this.i.setTextColor(Color.parseColor(this.T));
        this.r.setTextColor(Color.parseColor(this.T));
        this.t.setTextColor(Color.parseColor(str4));
        this.u.setTextColor(Color.parseColor(str4));
    }

    public final void a(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c = this.Y.e;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.c)) {
            this.U = c.c;
        } else {
            this.U = jSONObject.optString("PcTextColor");
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = this.Y.g;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c2.c)) {
            this.T = c2.c;
        } else {
            this.T = jSONObject.optString("PcTextColor");
        }
    }

    public final void a() {
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.Y.e.a.b)) {
            this.c.setTextSize(Float.parseFloat(this.Y.e.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.Y.h.a.b)) {
            this.o.setTextSize(Float.parseFloat(this.Y.h.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.Y.i.a.b)) {
            this.p.setTextSize(Float.parseFloat(this.Y.i.a.b));
        }
        String str = this.Y.j.a.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            this.d.setTextSize(Float.parseFloat(str));
            this.e.setTextSize(Float.parseFloat(str));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.Y.f.a.b)) {
            float f = Float.parseFloat(this.Y.f.a.b);
            this.f.setTextSize(f);
            this.g.setTextSize(f);
            this.h.setTextSize(f);
            this.j.setTextSize(f);
            this.l.setTextSize(f);
            this.m.setTextSize(f);
            this.k.setTextSize(f);
            this.q.setTextSize(f);
            this.t.setTextSize(f);
            this.u.setTextSize(f);
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.Y.g.a.b)) {
            return;
        }
        float f2 = Float.parseFloat(this.Y.g.a.b);
        this.r.setTextSize(f2);
        this.s.setTextSize(f2);
        this.i.setTextSize(f2);
    }
}
