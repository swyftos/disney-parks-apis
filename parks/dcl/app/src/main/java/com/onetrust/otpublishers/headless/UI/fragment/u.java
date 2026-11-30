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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$string;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
public class u extends BottomSheetDialogFragment implements View.OnClickListener {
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
    public y Y;
    public OTConfiguration Z;
    public String a;
    public com.onetrust.otpublishers.headless.UI.UIProperty.r a0;
    public String b;
    public com.onetrust.otpublishers.headless.UI.Helper.f b0;
    public TextView c;
    public com.onetrust.otpublishers.headless.Internal.Event.a c0;
    public TextView d;
    public TextView d0;
    public TextView e;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.c e0;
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.x = (BottomSheetDialog) dialogInterface;
        this.b0.a(getActivity(), this.x);
        this.x.setCancelable(false);
        BottomSheetDialog bottomSheetDialog = this.x;
        if (bottomSheetDialog != null && (jSONObject = this.B) != null) {
            bottomSheetDialog.setTitle(jSONObject.optString("name"));
        }
        this.x.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface2, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CompoundButton compoundButton, boolean z) {
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        this.A.updateVendorConsent(OTVendorListMode.IAB, this.P, z);
        com.onetrust.otpublishers.headless.UI.Helper.f fVar = this.b0;
        if (z) {
            context = this.z;
            switchCompat = this.C;
            str = this.X;
            str2 = this.V;
        } else {
            context = this.z;
            switchCompat = this.C;
            str = this.X;
            str2 = this.W;
        }
        fVar.a(context, switchCompat, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(CompoundButton compoundButton, boolean z) {
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        this.A.updateVendorLegitInterest(OTVendorListMode.IAB, this.P, z);
        com.onetrust.otpublishers.headless.UI.Helper.f fVar = this.b0;
        if (z) {
            context = this.z;
            switchCompat = this.D;
            str = this.X;
            str2 = this.V;
        } else {
            context = this.z;
            switchCompat = this.D;
            str = this.X;
            str2 = this.W;
        }
        fVar.a(context, switchCompat, str, str2);
    }

    public final void a() {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.e.a.b)) {
            this.c.setTextSize(Float.parseFloat(this.Y.e.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.h.a.b)) {
            this.o.setTextSize(Float.parseFloat(this.Y.h.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.i.a.b)) {
            this.p.setTextSize(Float.parseFloat(this.Y.i.a.b));
        }
        String str = this.Y.j.a.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            this.d.setTextSize(Float.parseFloat(str));
            this.e.setTextSize(Float.parseFloat(str));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.f.a.b)) {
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
        if (com.onetrust.otpublishers.headless.Internal.b.c(this.Y.g.a.b)) {
            return;
        }
        float f2 = Float.parseFloat(this.Y.g.a.b);
        this.r.setTextSize(f2);
        this.s.setTextSize(f2);
        this.i.setTextSize(f2);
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

    public final void b() {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.e.b)) {
            this.c.setTextAlignment(Integer.parseInt(this.Y.e.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.h.b)) {
            this.o.setTextAlignment(Integer.parseInt(this.Y.h.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.i.b)) {
            this.p.setTextAlignment(Integer.parseInt(this.Y.i.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(this.Y.f.b)) {
            int i = Integer.parseInt(this.Y.f.b);
            this.f.setTextAlignment(i);
            this.g.setTextAlignment(i);
            this.h.setTextAlignment(i);
            this.k.setTextAlignment(i);
            this.m.setTextAlignment(i);
            this.l.setTextAlignment(i);
            this.j.setTextAlignment(i);
            this.q.setTextAlignment(i);
            this.t.setTextAlignment(i);
            this.u.setTextAlignment(i);
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(this.Y.g.b)) {
            return;
        }
        int i2 = Integer.parseInt(this.Y.g.b);
        this.r.setTextAlignment(i2);
        this.s.setTextAlignment(i2);
    }

    public final void c() {
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
            }
        });
        this.D.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.b(compoundButton, z);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(view);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(view);
            }
        });
    }

    public final void c(final JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Preferences.f fVar;
        if (!this.B.has("deviceStorageDisclosureUrl")) {
            this.w.setVisibility(8);
            return;
        }
        this.t.setVisibility(8);
        this.t.setText(String.format("%s:", jSONObject.optString("PCenterVendorListDisclosure")));
        String string = this.B.getString("deviceStorageDisclosureUrl");
        Context context = this.z;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (com.onetrust.otpublishers.headless.Internal.Helper.u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new com.onetrust.otpublishers.headless.Internal.Preferences.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        String string2 = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
        JSONObject jSONObject2 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            jSONObject2 = new JSONObject(string2);
        }
        final JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2.has("purposes")) {
            jSONObject3 = jSONObject2.getJSONObject("purposes");
        }
        com.onetrust.otpublishers.headless.Internal.Network.b bVar = new com.onetrust.otpublishers.headless.Internal.Network.b(this.z);
        a aVar = new a() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda5
            @Override // com.onetrust.otpublishers.headless.UI.fragment.u.a
            public final void a(JSONObject jSONObject4) {
                this.f$0.a(jSONObject3, jSONObject, jSONObject4);
            }
        };
        OTLogger.a(3, "NetworkRequestHandler", "IAB Vendor Disclosure API called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(string).enqueue(new com.onetrust.otpublishers.headless.Internal.Network.c(bVar, new JSONObject[1], aVar));
    }

    public final void d() {
        this.b0.a(this.c, this.Y.e.a, this.Z);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = this.Y.j.a.a;
        this.b0.a(this.d, iVar, this.Z);
        this.b0.a(this.e, iVar, this.Z);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = this.Y.f.a;
        this.b0.a(this.f, iVar2, this.Z);
        this.b0.a(this.g, iVar2, this.Z);
        this.b0.a(this.h, iVar2, this.Z);
        this.b0.a(this.j, iVar2, this.Z);
        this.b0.a(this.l, iVar2, this.Z);
        this.b0.a(this.m, iVar2, this.Z);
        this.b0.a(this.k, iVar2, this.Z);
        this.b0.a(this.q, iVar2, this.Z);
        this.b0.a(this.t, iVar2, this.Z);
        this.b0.a(this.u, iVar2, this.Z);
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar3 = this.Y.g.a;
        this.b0.a(this.r, iVar3, this.Z);
        this.b0.a(this.s, iVar3, this.Z);
        this.b0.a(this.o, this.Y.h.a, this.Z);
        this.b0.a(this.p, this.Y.i.a, this.Z);
    }

    public final void e() {
        String str = this.Y.c;
        if (str != null && !com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            this.W = this.Y.c;
        }
        String str2 = this.Y.b;
        if (str2 != null && !com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            this.V = this.Y.b;
        }
        String str3 = this.Y.d;
        if (str3 == null || com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
            return;
        }
        this.X = this.Y.d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        String str;
        int id = view.getId();
        if (id == R$id.vendor_detail_back) {
            dismiss();
            b bVar = this.Q;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        if (id == R$id.VD_vendors_privacy_notice) {
            context = this.z;
            str = this.a;
        } else {
            if (id != R$id.VD_vendors_li_privacy_notice) {
                return;
            }
            context = this.z;
            str = this.b;
        }
        com.onetrust.otpublishers.headless.Internal.b.b(context, str);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.b0.a(getActivity(), this.x);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.A == null && getActivity() != null) {
            this.A = new OTPublishersHeadlessSDK(getActivity());
        }
        FragmentActivity activity = getActivity();
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(activity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, R$style.OTSDKTheme);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.z = getContext();
        this.e0 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.c();
        if (!this.e0.a(this.A, this.z, com.onetrust.otpublishers.headless.UI.Helper.f.a(this.z, this.Z))) {
            dismiss();
            return null;
        }
        Context context = this.z;
        int i = R$layout.ot_vendors_details_fragment;
        if (new com.onetrust.otpublishers.headless.Internal.b().h(context)) {
            layoutInflater = layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar));
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, false);
        this.c = (TextView) viewInflate.findViewById(R$id.VD_vendor_name);
        this.d = (TextView) viewInflate.findViewById(R$id.VD_vendors_privacy_notice);
        this.e = (TextView) viewInflate.findViewById(R$id.VD_vendors_li_privacy_notice);
        this.L = (RelativeLayout) viewInflate.findViewById(R$id.vendor_detail_header);
        this.M = (RelativeLayout) viewInflate.findViewById(R$id.vendor_detail_RL);
        this.n = (TextView) viewInflate.findViewById(R$id.VD_page_title);
        this.y = (ImageView) viewInflate.findViewById(R$id.vendor_detail_back);
        this.C = (SwitchCompat) viewInflate.findViewById(R$id.VD_consent_switch);
        this.D = (SwitchCompat) viewInflate.findViewById(R$id.VD_LI_switch);
        this.N = (LinearLayout) viewInflate.findViewById(R$id.vd_linearLyt);
        this.o = (TextView) viewInflate.findViewById(R$id.VD_consent_title);
        this.p = (TextView) viewInflate.findViewById(R$id.VD_LISwitch_title);
        this.R = viewInflate.findViewById(R$id.name_view);
        this.S = viewInflate.findViewById(R$id.consent_title_view);
        this.E = (RecyclerView) viewInflate.findViewById(R$id.vd_purpose_rv);
        this.F = (RecyclerView) viewInflate.findViewById(R$id.vd_declaration_rv);
        this.G = (RecyclerView) viewInflate.findViewById(R$id.vd_liPurpose_rv);
        this.H = (RecyclerView) viewInflate.findViewById(R$id.vd_feature_rv);
        this.I = (RecyclerView) viewInflate.findViewById(R$id.vd_spFeature_rv);
        this.J = (RecyclerView) viewInflate.findViewById(R$id.vd_SpPurpose_rv);
        this.f = (TextView) viewInflate.findViewById(R$id.VD_purpose_title);
        this.g = (TextView) viewInflate.findViewById(R$id.VD_declaration_title);
        this.h = (TextView) viewInflate.findViewById(R$id.VD_retention_title);
        this.i = (TextView) viewInflate.findViewById(R$id.VD_standard_retention_title);
        this.j = (TextView) viewInflate.findViewById(R$id.VD_LIPurpose_title);
        this.k = (TextView) viewInflate.findViewById(R$id.VD_Feature_title);
        this.m = (TextView) viewInflate.findViewById(R$id.VD_SpFeature_title);
        this.l = (TextView) viewInflate.findViewById(R$id.VD_SpPurpose_title);
        this.q = (TextView) viewInflate.findViewById(R$id.VD_lifespan_label);
        this.r = (TextView) viewInflate.findViewById(R$id.VD_lifespan_value);
        this.s = (TextView) viewInflate.findViewById(R$id.VD_lifespan_desc);
        this.w = (RelativeLayout) viewInflate.findViewById(R$id.disclosure_RL);
        this.t = (TextView) viewInflate.findViewById(R$id.VD_disclosure_title);
        this.K = (RecyclerView) viewInflate.findViewById(R$id.VD_disclosure_rv);
        this.O = (LinearLayout) viewInflate.findViewById(R$id.scrollable_content);
        this.d0 = (TextView) viewInflate.findViewById(R$id.view_powered_by_logo);
        this.u = (TextView) viewInflate.findViewById(R$id.VD_domain_used_title);
        this.v = (RecyclerView) viewInflate.findViewById(R$id.VD_domains_rv);
        this.b0 = new com.onetrust.otpublishers.headless.UI.Helper.f();
        c();
        try {
            JSONObject preferenceCenterData = this.A.getPreferenceCenterData();
            b(preferenceCenterData);
            String strOptString = preferenceCenterData.optString("BConsentText");
            this.o.setText(strOptString);
            this.C.setContentDescription(strOptString);
            String strOptString2 = preferenceCenterData.optString("BLegitInterestText");
            this.p.setText(strOptString2);
            this.D.setContentDescription(strOptString2);
            if (preferenceCenterData.has("PCenterViewPrivacyPolicyText")) {
                this.d.setText(preferenceCenterData.getString("PCenterViewPrivacyPolicyText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(this.d, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCIABVendorLegIntClaimText")) {
                this.e.setText(preferenceCenterData.getString("PCIABVendorLegIntClaimText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(this.e, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCenterBackText")) {
                this.y.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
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
                    if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(this.z)) {
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(this.z, string2, this.N, R$id.VD_consent_switch);
                        com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(this.z, string2, this.N, R$id.VD_LI_switch);
                    }
                    String str = this.e0.M;
                    JSONObject jSONObject = this.B;
                    String strA = com.onetrust.otpublishers.headless.Internal.b.d(str) ? com.onetrust.otpublishers.headless.UI.b.b.e.a(preferenceCenterData, jSONObject, false) : jSONObject.optString("policyUrl");
                    this.a = strA;
                    if (com.onetrust.otpublishers.headless.Internal.b.c(strA)) {
                        this.d.setVisibility(8);
                    }
                    String strA2 = com.onetrust.otpublishers.headless.Internal.b.d(this.e0.M) ? com.onetrust.otpublishers.headless.UI.b.b.e.a(preferenceCenterData, this.B, true) : "";
                    this.b = strA2;
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(strA2)) {
                        this.e.setVisibility(0);
                    }
                    this.q.setText(String.format("%s:", preferenceCenterData.optString("PCenterVendorListLifespan")));
                    this.s.setText(preferenceCenterData.optString("PCenterVendorListNonCookieUsage"));
                    this.r.setText(new com.onetrust.otpublishers.headless.UI.Helper.f().a(this.B.optLong("cookieMaxAgeSeconds"), preferenceCenterData));
                    c(preferenceCenterData);
                    a(preferenceCenterData, jSONObjectOptJSONObject);
                    b(jSONObjectOptJSONObject, preferenceCenterData);
                }
            }
            this.e0.a(this.d0, this.Z);
            return viewInflate;
        } catch (Exception e) {
            OTLogger.a(6, "VendorDetail", "error while populating Vendor Detail fields" + e.getMessage());
            return viewInflate;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0051 A[Catch: JSONException -> 0x0084, TryCatch #0 {JSONException -> 0x0084, blocks: (B:3:0x0003, B:6:0x001b, B:12:0x0051, B:14:0x0061, B:16:0x0080, B:15:0x0071, B:7:0x002b, B:9:0x004a, B:8:0x003b), top: B:21:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0061 A[Catch: JSONException -> 0x0084, TryCatch #0 {JSONException -> 0x0084, blocks: (B:3:0x0003, B:6:0x001b, B:12:0x0051, B:14:0x0061, B:16:0x0080, B:15:0x0071, B:7:0x002b, B:9:0x004a, B:8:0x003b), top: B:21:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0071 A[Catch: JSONException -> 0x0084, TryCatch #0 {JSONException -> 0x0084, blocks: (B:3:0x0003, B:6:0x001b, B:12:0x0051, B:14:0x0061, B:16:0x0080, B:15:0x0071, B:7:0x002b, B:9:0x004a, B:8:0x003b), top: B:21:0x0003 }] */
    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        com.onetrust.otpublishers.headless.UI.Helper.f fVar;
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.UI.Helper.f fVar2;
        Context context2;
        SwitchCompat switchCompat2;
        String str3;
        String str4;
        super.onResume();
        try {
            int i = this.B.getInt(OTVendorUtils.CONSENT_TYPE);
            int i2 = this.B.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (i != 0) {
                if (i != 1) {
                    this.C.setVisibility(8);
                    this.o.setVisibility(8);
                    this.R.setVisibility(8);
                } else {
                    this.C.setChecked(true);
                    fVar = this.b0;
                    context = this.z;
                    switchCompat = this.C;
                    str = this.X;
                    str2 = this.V;
                }
                if (i2 != 0) {
                    this.D.setChecked(false);
                    fVar2 = this.b0;
                    context2 = this.z;
                    switchCompat2 = this.D;
                    str3 = this.X;
                    str4 = this.W;
                } else if (i2 != 1) {
                    this.D.setVisibility(8);
                    this.p.setVisibility(8);
                    this.S.setVisibility(8);
                    return;
                } else {
                    this.D.setChecked(true);
                    fVar2 = this.b0;
                    context2 = this.z;
                    switchCompat2 = this.D;
                    str3 = this.X;
                    str4 = this.V;
                }
                fVar2.a(context2, switchCompat2, str3, str4);
            }
            this.C.setChecked(false);
            fVar = this.b0;
            context = this.z;
            switchCompat = this.C;
            str = this.X;
            str2 = this.W;
            fVar.a(context, switchCompat, str, str2);
            if (i2 != 0) {
                this.D.setChecked(false);
                fVar2 = this.b0;
                context2 = this.z;
                switchCompat2 = this.D;
                str3 = this.X;
                str4 = this.W;
            } else if (i2 != 1) {
                this.D.setVisibility(8);
                this.p.setVisibility(8);
                this.S.setVisibility(8);
                return;
            } else {
                this.D.setChecked(true);
                fVar2 = this.b0;
                context2 = this.z;
                switchCompat2 = this.D;
                str3 = this.X;
                str4 = this.V;
            }
            fVar2.a(context2, switchCompat2, str3, str4);
        } catch (JSONException e) {
            OTLogger.a(6, "VendorDetail", "error while setting toggle values" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(View view) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
        bVar.b = this.P;
        bVar.c = this.D.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.c0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void b(JSONObject jSONObject, JSONObject jSONObject2) {
        if (com.onetrust.otpublishers.headless.Internal.b.d(this.e0.M)) {
            this.h.setText(jSONObject2.optString("PCVListDataRetentionText", getString(R$string.ot_vd_data_retention_title)));
            this.h.setVisibility(0);
            ViewCompat.setAccessibilityHeading(this.h, true);
            if (jSONObject == null || !jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.b.c(jSONObject.getString("stdRetention"))) {
                return;
            }
            String string = jSONObject.getString("stdRetention");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string) || Integer.parseInt(string) < 0) {
                return;
            }
            this.i.setVisibility(0);
            this.i.setText(jSONObject2.optString("PCVListStdRetentionText", getString(R$string.ot_vd_standard_data_retention)) + " (" + string + " " + jSONObject2.optString("PCenterVendorListLifespanDays") + ")");
        }
    }

    public final void b(JSONObject jSONObject) {
        try {
            int iA = com.onetrust.otpublishers.headless.UI.Helper.f.a(this.z, this.Z);
            x xVar = new x(this.z, iA);
            this.Y = xVar.c();
            this.a0 = xVar.a.b();
            a(jSONObject);
            String str = this.Y.f.c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString)) {
                    str = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str = strOptString;
                }
            }
            String str3 = this.Y.h.c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.b.c(str3)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString2)) {
                    str3 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str3 = strOptString2;
                }
            }
            String str4 = this.Y.i.c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString3)) {
                    str4 = iA == 11 ? "#FFFFFF" : "#696969";
                } else {
                    str4 = strOptString3;
                }
            }
            String str5 = this.Y.a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (com.onetrust.otpublishers.headless.Internal.b.c(str5)) {
                if (com.onetrust.otpublishers.headless.Internal.b.c(strOptString4)) {
                    str5 = iA == 11 ? "#2F2F2F" : "#FFFFFF";
                } else {
                    str5 = strOptString4;
                }
            }
            String str6 = this.Y.k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str6)) {
                str2 = str6;
            } else if (!com.onetrust.otpublishers.headless.Internal.b.c(strOptString5)) {
                str2 = strOptString5;
            } else if (iA == 11) {
                str2 = "#FFFFFF";
            }
            e();
            String strA = this.b0.a(this.Y.j.a, jSONObject.optString("PcLinksTextColor"));
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.a0;
            if (rVar == null || rVar.a) {
                TextView textView = this.d;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
                TextView textView2 = this.e;
                textView2.setPaintFlags(textView2.getPaintFlags() | 8);
            }
            a();
            b();
            d();
            a(str5, str3, str4, str, str2, strA);
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        bVar.b = this.P;
        bVar.c = this.C.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.c0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.e = OTVendorListMode.IAB;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.c0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        com.onetrust.otpublishers.headless.UI.adapter.q qVar = new com.onetrust.otpublishers.headless.UI.adapter.q(jSONObject3, this.A, this.Y, jSONObject);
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
            com.onetrust.otpublishers.headless.UI.adapter.r rVar = new com.onetrust.otpublishers.headless.UI.adapter.r(jSONArray, jSONObject2, this.Y);
            this.v.setLayoutManager(new LinearLayoutManager(this.z));
            this.v.setAdapter(rVar);
        } catch (JSONException e) {
            OTLogger.a(6, "VendorDetail", "showVendorDisclosureDetails: " + e);
        }
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = null;
        if (this.B.getJSONArray("purposes").length() > 0) {
            this.f.setVisibility(0);
            TextView textView = this.f;
            textView.setText(jSONObject.optString("BConsentPurposesText", getString(R$string.ot_vd_purposes_consent_title)));
            ViewCompat.setAccessibilityHeading(textView, true);
            this.E.setVisibility(0);
            this.E.setLayoutManager(new LinearLayoutManager(this.z));
            this.E.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("purposes"), this.T, this.Y, this.Z, OTVendorListMode.IAB, (jSONObject2 == null || !jSONObject2.has("purposes")) ? null : jSONObject2.getJSONObject("purposes"), jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.E.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("legIntPurposes").length() > 0) {
            this.j.setVisibility(0);
            TextView textView2 = this.j;
            textView2.setText(jSONObject.optString("BLegitimateInterestPurposesText", getString(R$string.ot_vd_LIPurposes_consent_title)));
            ViewCompat.setAccessibilityHeading(textView2, true);
            this.G.setVisibility(0);
            this.G.setLayoutManager(new LinearLayoutManager(this.z));
            this.G.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("legIntPurposes"), this.T, this.Y, this.Z, OTVendorListMode.IAB, null, null));
            this.G.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("features").length() > 0) {
            this.k.setVisibility(0);
            TextView textView3 = this.k;
            textView3.setText(jSONObject.optString("BFeaturesText", getString(R$string.ot_vd_feature_consent_title)));
            ViewCompat.setAccessibilityHeading(textView3, true);
            this.H.setVisibility(0);
            this.H.setLayoutManager(new LinearLayoutManager(this.z));
            this.H.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("features"), this.T, this.Y, this.Z, OTVendorListMode.IAB, null, null));
            this.H.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("specialFeatures").length() > 0) {
            this.m.setVisibility(0);
            TextView textView4 = this.m;
            textView4.setText(jSONObject.optString("BSpecialFeaturesText", getString(R$string.ot_vd_SpFeature_consent_title)));
            ViewCompat.setAccessibilityHeading(textView4, true);
            this.I.setVisibility(0);
            this.I.setLayoutManager(new LinearLayoutManager(this.z));
            this.I.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("specialFeatures"), this.T, this.Y, this.Z, OTVendorListMode.IAB, null, null));
            this.I.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("specialPurposes").length() > 0) {
            this.l.setVisibility(0);
            TextView textView5 = this.l;
            textView5.setText(jSONObject.optString("BSpecialPurposesText", getString(R$string.ot_vd_SpPurposes_consent_title)));
            ViewCompat.setAccessibilityHeading(textView5, true);
            this.J.setVisibility(0);
            this.J.setLayoutManager(new LinearLayoutManager(this.z));
            if (jSONObject2 != null && jSONObject2.has("purposes")) {
                jSONObject3 = jSONObject2.getJSONObject("specialPurposes");
            }
            this.J.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("specialPurposes"), this.T, this.Y, this.Z, OTVendorListMode.IAB, jSONObject3, jSONObject.optString("PCenterVendorListLifespanDays", "Days")));
            this.J.setNestedScrollingEnabled(false);
        }
        if (this.B.getJSONArray("dataDeclaration").length() > 0) {
            this.g.setText(jSONObject.optString("PCVListDataDeclarationText", getString(R$string.ot_vd_data_declaration_title)));
            this.g.setVisibility(0);
            ViewCompat.setAccessibilityHeading(this.g, true);
            this.F.setVisibility(0);
            this.F.setLayoutManager(new LinearLayoutManager(this.z));
            this.F.setAdapter(new com.onetrust.otpublishers.headless.UI.adapter.o(this.B.getJSONArray("dataDeclaration"), this.T, this.Y, this.Z, OTVendorListMode.IAB, null, null));
            this.F.setNestedScrollingEnabled(false);
        }
    }

    public final void a(JSONObject jSONObject) {
        b0 b0Var = this.Y.e;
        this.U = !com.onetrust.otpublishers.headless.Internal.b.c(b0Var.c) ? b0Var.c : jSONObject.optString("PcTextColor");
        b0 b0Var2 = this.Y.g;
        this.T = !com.onetrust.otpublishers.headless.Internal.b.c(b0Var2.c) ? b0Var2.c : jSONObject.optString("PcTextColor");
    }
}
