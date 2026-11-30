package com.onetrust.otpublishers.headless.UI.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.itinerary_cache.BuildConfig;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b1 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, com.onetrust.otpublishers.headless.UI.adapter.t {
    public TextView A;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.f A0;
    public com.google.android.material.bottomsheet.a B;
    public String B0;
    public com.onetrust.otpublishers.headless.UI.adapter.j C;
    public JSONObject C0;
    public Context D;
    public TextView D0;
    public OTPublishersHeadlessSDK E;
    public com.onetrust.otpublishers.headless.UI.adapter.n F;
    public SwitchCompat G;
    public SwitchCompat H;
    public SwitchCompat I;
    public SwitchCompat J;
    public SwitchCompat K;
    public SwitchCompat L;
    public RecyclerView M;
    public RelativeLayout N;
    public RelativeLayout O;
    public String Q;
    public String R;
    public String S;
    public FrameLayout T;
    public int V;
    public ImageView W;
    public TextView X;
    public v2 Y;
    public r1 Z;
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public boolean m0;
    public TextView n;
    public boolean n0;
    public TextView o;
    public boolean o0;
    public TextView p;
    public boolean p0;
    public TextView q;
    public JSONObject q0;
    public TextView r;
    public JSONObject r0;
    public TextView s;
    public String s0;
    public TextView t;
    public com.onetrust.otpublishers.headless.UI.Helper.m t0;
    public TextView u;
    public TextView v;
    public String v0;
    public TextView w;
    public com.onetrust.otpublishers.headless.UI.UIProperty.y w0;
    public TextView x;
    public OTConfiguration x0;
    public TextView y;
    public com.onetrust.otpublishers.headless.UI.UIProperty.x y0;
    public TextView z;
    public com.onetrust.otpublishers.headless.UI.mobiledatautils.e z0;
    public com.onetrust.otpublishers.headless.Internal.Event.a h0 = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public final HashMap u0 = new HashMap();

    public final /* synthetic */ void A0(String str, View view) {
        p0(str, this.K.isChecked(), this.K);
        o0(str, this.K.isChecked());
    }

    public final void B0() {
        TextView textView = this.k;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        TextView textView2 = this.o;
        textView2.setPaintFlags(textView2.getPaintFlags() | 8);
        TextView textView3 = this.p;
        textView3.setPaintFlags(textView3.getPaintFlags() | 8);
        TextView textView4 = this.D0;
        textView4.setPaintFlags(textView4.getPaintFlags() | 8);
        TextView textView5 = this.r;
        textView5.setPaintFlags(textView5.getPaintFlags() | 8);
        TextView textView6 = this.s;
        textView6.setPaintFlags(textView6.getPaintFlags() | 8);
        this.w.setPaintFlags(this.s.getPaintFlags() | 8);
        TextView textView7 = this.i;
        textView7.setPaintFlags(textView7.getPaintFlags() | 8);
        TextView textView8 = this.n;
        textView8.setPaintFlags(textView8.getPaintFlags() | 8);
        TextView textView9 = this.q;
        textView9.setPaintFlags(textView9.getPaintFlags() | 8);
        TextView textView10 = this.v;
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        TextView textView11 = this.u;
        textView11.setPaintFlags(textView11.getPaintFlags() | 8);
        TextView textView12 = this.t;
        textView12.setPaintFlags(textView12.getPaintFlags() | 8);
        TextView textView13 = this.x;
        textView13.setPaintFlags(textView13.getPaintFlags() | 8);
        TextView textView14 = this.y;
        textView14.setPaintFlags(textView14.getPaintFlags() | 8);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void C0(String str, View view) {
        boolean zIsChecked = this.J.isChecked();
        SwitchCompat switchCompat = this.J;
        this.E.updatePurposeLegitInterest(str, zIsChecked);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = str;
        bVar.c = zIsChecked ? 1 : 0;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.h0;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        l0(switchCompat, zIsChecked);
    }

    public final void D0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
        String str = yVar.n.e;
        String str2 = yVar.o.e;
        this.G.setContentDescription(str);
        this.I.setContentDescription(str);
        this.K.setContentDescription(str);
        this.L.setContentDescription(str);
        this.J.setContentDescription(str2);
        this.H.setContentDescription(str2);
    }

    public final void E0() {
        if (!this.p0 || this.S == null || !com.onetrust.otpublishers.headless.UI.mobiledatautils.f.g(this.q0)) {
            this.t.setVisibility(8);
            this.u.setVisibility(8);
            this.x.setVisibility(8);
            this.y.setVisibility(8);
            return;
        }
        if (this.S.equals("bottom")) {
            this.y.setVisibility(0);
            this.t.setVisibility(8);
            this.u.setVisibility(8);
        } else if (this.S.equals("top")) {
            this.t.setVisibility(0);
            this.u.setVisibility(0);
            this.x.setVisibility(8);
            this.y.setVisibility(8);
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
            com.onetrust.otpublishers.headless.UI.adapter.n nVar = this.F;
            if (nVar != null) {
                nVar.a(i);
            }
        }
        if (i == 3) {
            v2.a aVar = v2.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.h0;
            OTConfiguration oTConfiguration = this.x0;
            aVar.getClass();
            v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
            this.Y = v2VarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.E;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            v2VarA.g = oTPublishersHeadlessSDK;
        }
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.B = (com.google.android.material.bottomsheet.a) dialogInterface;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.B;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        this.B.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar2 = this.B;
        if (aVar2 != null && (jSONObject = this.q0) != null) {
            this.t0.getClass();
            aVar2.setTitle(com.onetrust.otpublishers.headless.UI.Helper.m.i(jSONObject));
        }
        this.B.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.a1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return this.a.r0(dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void j0(TextView textView) {
        if (!com.onetrust.otpublishers.headless.Internal.d.x(this.z0.M)) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        if (com.onetrust.otpublishers.headless.UI.Helper.m.B(this.q0)) {
            this.p.setVisibility(0);
            if (com.onetrust.otpublishers.headless.Internal.a.c(this.q0.optJSONArray("SubGroups"))) {
                return;
            }
            this.D0.setVisibility(0);
        }
    }

    public final void k0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        Typeface otTypeFaceMap;
        textView.setText(cVar.e);
        textView.setTextColor(Color.parseColor(cVar.c));
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        OTConfiguration oTConfiguration = this.x0;
        String str = nVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b)) {
            textView.setTextSize(Float.parseFloat(nVar.b));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
    }

    public final void l0(SwitchCompat switchCompat, boolean z) {
        if (z) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
            Context context = this.D;
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.A0.l;
            String str = yVar.e;
            String str2 = yVar.c;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(context, switchCompat, str, str2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.t0;
        Context context2 = this.D;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.A0.l;
        String str3 = yVar2.e;
        String str4 = yVar2.d;
        mVar2.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.m(context2, switchCompat, str3, str4);
    }

    public final void m0(String str, View view) {
        try {
            p0(str, this.G.isChecked(), this.G);
            SwitchCompat switchCompat = this.G;
            JSONArray jSONArrayOptJSONArray = this.q0.optJSONArray("FirstPartyCookies");
            if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                o0(str, switchCompat.isChecked());
            }
            t0(this.G, false);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in setting subgroup consent parent for parentGroupConsentToggle "), 6, "OneTrust");
        }
    }

    public final void o0(String str, boolean z) {
        JSONArray jSONArrayH = new com.onetrust.otpublishers.headless.Internal.Helper.l(this.D).h(str);
        for (int i = 0; i < jSONArrayH.length(); i++) {
            try {
                this.E.updateSDKConsentStatus(jSONArrayH.get(i).toString(), z);
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error while Updating consent of SDK "), 6, "OTPCDetail");
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        if (id == mi0.d.back_to_pc) {
            dismiss();
            com.onetrust.otpublishers.headless.UI.adapter.n nVar = this.F;
            if (nVar != null) {
                nVar.a(4);
                return;
            }
            return;
        }
        boolean z = false;
        if (id == mi0.d.vendors_list_link || id == mi0.d.vendors_list_link_below || id == mi0.d.vendors_list_link_parent || id == mi0.d.vendors_list_link_parent_below_combined) {
            if (this.Y.isAdded() || getActivity() == null) {
                return;
            }
            try {
                if (!this.q0.optBoolean("IsIabPurpose") && com.onetrust.otpublishers.headless.UI.mobiledatautils.f.e(this.q0)) {
                    z = true;
                }
                Bundle bundleA = z ? this.A0.a(this.u0) : this.A0.f(this.u0);
                bundleA.putBoolean("generalVendors", z);
                this.Y.setArguments(bundleA);
                v2 v2Var = this.Y;
                v2Var.f = this;
                v2Var.show(requireActivity().getSupportFragmentManager().r().u(v2Var), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
                com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(12);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.h0;
                mVar.getClass();
                com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
                return;
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.g0.a("error thrown onClick: Vendor list link ", e, 6, "OTPCDetail");
                return;
            }
        }
        if (id == mi0.d.view_legal_text) {
            com.onetrust.otpublishers.headless.Internal.d.g(this.D, this.A0.h);
            return;
        }
        if (id == mi0.d.view_legal_text_below || id == mi0.d.view_legal_text_parent || id == mi0.d.view_legal_text_parent_below_combined || id == mi0.d.view_legal_text_parent_below) {
            com.onetrust.otpublishers.headless.Internal.d.g(this.D, this.A0.h);
            return;
        }
        if (id != mi0.d.sdk_list_link && id != mi0.d.sdk_list_link_child && id != mi0.d.sdk_list_link_child_below && id != mi0.d.sdk_list_link_parent_below_combined) {
            if (id == mi0.d.view_iab_illustration || id == mi0.d.illustration_link_parent) {
                OTConfiguration oTConfiguration = this.x0;
                JSONObject jSONObject = this.q0;
                s0 s0Var = new s0();
                Bundle bundle = new Bundle();
                bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                s0Var.setArguments(bundle);
                s0Var.l = oTConfiguration;
                s0Var.p = jSONObject;
                s0Var.g = this.E;
                if (s0Var.isAdded()) {
                    return;
                }
                s0Var.show(requireActivity().getSupportFragmentManager().r().u(s0Var), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                return;
            }
            return;
        }
        if (this.Z.isAdded() || getActivity() == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject2 = this.q0;
            if (!jSONObject2.optBoolean("ShowSubgroup", false) || jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) {
                arrayList.add(jSONObject2.getString("CustomGroupId"));
            }
            if (this.q0.has("SubGroups") && this.q0.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray = this.q0.getJSONArray("SubGroups");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    if (!jSONObject3.optBoolean("ShowSubgroup", false) || jSONObject3.getJSONArray("FirstPartyCookies").length() > 0) {
                        arrayList.add(jSONObject3.getString("CustomGroupId"));
                    }
                }
            }
            bundle2.putString("OT_GROUP_ID_LIST", arrayList.toString());
            bundle2.putString("GroupName", this.q0.getString("GroupName"));
            bundle2.putString("CustomGroupId", this.q0.getString("CustomGroupId"));
            bundle2.putString("sdkLevelOptOutShow", this.B0);
            bundle2.putString("SDK_LIST_VIEW_TITLE", this.w0.q.a.e);
            bundle2.putString("ALWAYS_ACTIVE_TEXT", this.w0.p.e);
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", this.w0.p.c);
        } catch (JSONException e2) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("error in passing sdklist : "), 6, "OTPCDetail");
        }
        this.Z.setArguments(bundle2);
        r1 r1Var = this.Z;
        r1Var.show(requireActivity().getSupportFragmentManager().r().u(r1Var), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
        androidx.fragment.app.r activity = getActivity();
        com.google.android.material.bottomsheet.a aVar = this.B;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.E == null) {
            this.E = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.t0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0306  */
    /* JADX WARN: Code duplicated, block: B:93:0x0348  */
    /* JADX WARN: Code duplicated, block: B:95:0x034c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0353  */
    /* JADX WARN: Code duplicated, block: B:99:0x0366  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        this.D = getContext();
        v2.a aVar2 = v2.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar3 = this.h0;
        OTConfiguration oTConfiguration = this.x0;
        aVar2.getClass();
        v2 v2VarA = v2.a.a(aVar3, oTConfiguration);
        this.Y = v2VarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.E;
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        v2VarA.g = oTPublishersHeadlessSDK;
        OTConfiguration oTConfiguration2 = this.x0;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleA = t4.e.a(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        r1 r1Var = new r1();
        r1Var.setArguments(bundleA);
        r1Var.d = oTConfiguration2;
        this.Z = r1Var;
        Intrinsics.checkNotNullParameter(this, "listener");
        r1Var.f = this;
        r1 r1Var2 = this.Z;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.E;
        r1Var2.getClass();
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
        r1Var2.c = oTPublishersHeadlessSDK2;
        this.t0 = new com.onetrust.otpublishers.headless.UI.Helper.m();
        Bundle arguments = getArguments();
        this.A0 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.f();
        if (arguments != null) {
            string = arguments.getString("SUBGROUP_ARRAY");
            this.V = arguments.getInt("PARENT_POSITION");
            this.B0 = arguments.getString("sdkLevelOptOutShow");
        } else {
            string = "";
        }
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(this.D, this.x0);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar = this.A0;
        Context context = this.D;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.E;
        fVar.getClass();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                fVar.a = jSONObject2;
                fVar.e = jSONObject2.optBoolean("ShowSubgroup", false);
                fVar.f = fVar.a.optBoolean("ShowSubgroupToggle", false);
                fVar.g = fVar.a.optBoolean("ShowSubGroupDescription", false);
                fVar.b = fVar.a.optString(LSEventsConstantsKt.TYPE, "");
                fVar.c = fVar.a.optString(LSEventsConstantsKt.TYPE).equalsIgnoreCase("IAB2_STACK") || fVar.a.optString(LSEventsConstantsKt.TYPE).equalsIgnoreCase("IAB2V2_STACK");
                fVar.d = fVar.a.optString("CustomGroupId");
                com.onetrust.otpublishers.headless.UI.UIProperty.d0 d0Var = new com.onetrust.otpublishers.headless.UI.UIProperty.d0(iA, context);
                fVar.l = d0Var.h();
                fVar.m = d0Var.a.d();
                JSONObject legacyPreferenceCenterData = oTPublishersHeadlessSDK3.getLegacyPreferenceCenterData();
                if (legacyPreferenceCenterData != null) {
                    fVar.h = legacyPreferenceCenterData.optString("IabLegalTextUrl");
                    fVar.i = legacyPreferenceCenterData.optBoolean("IsIabEnabled");
                    fVar.j = legacyPreferenceCenterData.optString("IabType");
                    fVar.n = oTPublishersHeadlessSDK3;
                    fVar.o = context;
                    fVar.k = legacyPreferenceCenterData.optString("PCGrpDescType", "");
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = fVar.l.p;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.e)) {
                        cVar.e = legacyPreferenceCenterData.optString("AlwaysActiveText", "");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
                        String str = cVar.c;
                        String strOptString = legacyPreferenceCenterData.optString("PcLinksTextColor");
                        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                            str = !com.onetrust.otpublishers.headless.Internal.d.v(strOptString) ? strOptString : "#3860BE";
                        }
                        cVar.c = str;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = fVar.l;
                    yVar.p = cVar;
                    if (com.onetrust.otpublishers.headless.Internal.d.v(yVar.f)) {
                        fVar.l.f = legacyPreferenceCenterData.getString("PcTextColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(fVar.l.a)) {
                        fVar.l.a = legacyPreferenceCenterData.getString("PcBackgroundColor");
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(fVar.l.e)) {
                        fVar.l.e = "#d1d1d1";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(fVar.l.c)) {
                        fVar.l.c = "#67B54B";
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.v(fVar.l.d)) {
                        fVar.l.d = "#788381";
                    }
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.b(fVar.l.k, fVar.a, legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.b(fVar.l.l, fVar.a, legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = fVar.l.n;
                    String strOptString2 = legacyPreferenceCenterData.optString("BConsentText");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.c)) {
                        cVar2.c = legacyPreferenceCenterData.optString("PcTextColor");
                    }
                    cVar2.e = strOptString2;
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = fVar.l.o;
                    String strOptString3 = legacyPreferenceCenterData.optString("BLegitInterestText");
                    if (com.onetrust.otpublishers.headless.Internal.d.v(cVar3.c)) {
                        cVar3.c = legacyPreferenceCenterData.optString("PcTextColor");
                    }
                    cVar3.e = strOptString3;
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.c(fVar.l.q, legacyPreferenceCenterData.optString("ThirdPartyCookieListText", "First Party Cookies"), legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.c(fVar.l.r, legacyPreferenceCenterData.getString("VendorListText"), legacyPreferenceCenterData);
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.f.c(fVar.l.s, legacyPreferenceCenterData.optString("PCVendorFullLegalText", ""), legacyPreferenceCenterData);
                    fVar.l.t.b = legacyPreferenceCenterData.optString("PCenterBackText");
                    fVar.l.s.e = legacyPreferenceCenterData.optString("PCPrivacyLinkActionAriaLabel");
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.g0.a("No Data found to initialize PC Detail Config, ", e, 6, "PC Detail");
            }
        }
        this.q0 = this.A0.a;
        if (this.z0 == null) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar3 = new com.onetrust.otpublishers.headless.UI.mobiledatautils.e();
            this.z0 = eVar3;
            if (!eVar3.k(iA, this.D, this.E)) {
                dismiss();
                return null;
            }
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.e eVar4 = this.z0;
        if (eVar4 != null) {
            this.m0 = eVar4.o;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar2 = this.A0;
        this.w0 = fVar2.l;
        this.y0 = fVar2.m;
        Context context2 = this.D;
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string2);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string3);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string4 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string4);
        if (com.onetrust.otpublishers.headless.Internal.d.v(string4)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string4);
            } catch (JSONException e2) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("Error on getting vendor count for categories : "), 6, "OTSPUtils");
                jSONObject = new JSONObject();
            }
        }
        this.C0 = jSONObject;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
        Context context3 = this.D;
        int i = mi0.e.ot_preference_center_details_fragment;
        mVar.getClass();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(context3, layoutInflater, viewGroup, i);
        this.O = (RelativeLayout) viewD.findViewById(mi0.d.main_sub_layout);
        this.b = (TextView) viewD.findViewById(mi0.d.parent_group_name);
        this.g = (TextView) viewD.findViewById(mi0.d.parent_group_desc);
        this.f = (TextView) viewD.findViewById(mi0.d.sub_group_name);
        this.h = (TextView) viewD.findViewById(mi0.d.sub_group_desc);
        this.T = (FrameLayout) viewD.findViewById(mi0.d.group_layout);
        this.N = (RelativeLayout) viewD.findViewById(mi0.d.pc_details_main_layout);
        this.d = (TextView) viewD.findViewById(mi0.d.tv_consent);
        this.e = (TextView) viewD.findViewById(mi0.d.tv_legit_Int);
        this.G = viewD.findViewById(mi0.d.parent_group_consent_toggle);
        this.I = viewD.findViewById(mi0.d.consent_toggle);
        this.J = viewD.findViewById(mi0.d.legitInt_toggle);
        this.W = (ImageView) viewD.findViewById(mi0.d.back_to_pc);
        this.i = (TextView) viewD.findViewById(mi0.d.vendors_list_link);
        this.k = (TextView) viewD.findViewById(mi0.d.view_legal_text);
        this.c = (TextView) viewD.findViewById(mi0.d.parent_tv_consent);
        this.j = (TextView) viewD.findViewById(mi0.d.parent_tv_legit_Int);
        this.H = viewD.findViewById(mi0.d.parent_group_li_toggle);
        this.K = viewD.findViewById(mi0.d.consent_toggle_non_iab);
        this.L = viewD.findViewById(mi0.d.parent_consent_toggle_non_iab);
        this.M = viewD.findViewById(mi0.d.rv_pc_details);
        this.m = (TextView) viewD.findViewById(mi0.d.alwaysActiveText);
        this.l = (TextView) viewD.findViewById(mi0.d.alwaysActiveTextChild);
        this.z = (TextView) viewD.findViewById(mi0.d.alwaysActiveText_non_iab);
        this.n = (TextView) viewD.findViewById(mi0.d.vendors_list_link_below);
        this.o = (TextView) viewD.findViewById(mi0.d.view_legal_text_below);
        this.q = (TextView) viewD.findViewById(mi0.d.vendors_list_link_parent);
        this.r = (TextView) viewD.findViewById(mi0.d.view_legal_text_parent);
        this.s = (TextView) viewD.findViewById(mi0.d.view_legal_text_parent_below);
        this.t = (TextView) viewD.findViewById(mi0.d.sdk_list_link);
        this.u = (TextView) viewD.findViewById(mi0.d.sdk_list_link_child);
        this.x = (TextView) viewD.findViewById(mi0.d.sdk_list_link_parent_below_combined);
        this.y = (TextView) viewD.findViewById(mi0.d.sdk_list_link_child_below);
        this.v = (TextView) viewD.findViewById(mi0.d.vendors_list_link_parent_below_combined);
        this.w = (TextView) viewD.findViewById(mi0.d.view_legal_text_parent_below_combined);
        this.A = (TextView) viewD.findViewById(mi0.d.parent_alwaysActiveText_non_iab);
        this.X = (TextView) viewD.findViewById(mi0.d.view_powered_by_logo);
        this.p = (TextView) viewD.findViewById(mi0.d.view_iab_illustration);
        this.D0 = (TextView) viewD.findViewById(mi0.d.illustration_link_parent);
        this.M.setHasFixedSize(true);
        this.M.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.W.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.D0.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.y.setOnClickListener(this);
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.f("OTPCDetail", this.D, viewD);
        try {
            s0();
        } catch (JSONException e3) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e3, new StringBuilder("error in populating views with data "), 6, "OneTrust");
        }
        return viewD;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.h0 = null;
        this.F = null;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        v0();
    }

    public final void p0(String str, boolean z, SwitchCompat switchCompat) {
        com.onetrust.otpublishers.headless.Internal.Helper.x.a("Updating consent of parent :", z, 3, "OTPCDetail");
        this.E.updatePurposeConsent(str, z);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.h0;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        l0(switchCompat, z);
    }

    public final void q0(String str, boolean z, boolean z2) {
        if (z2) {
            this.H.setChecked(z);
            this.E.updatePurposeLegitInterest(str, z);
            l0(this.H, z);
        } else if (this.a) {
            this.G.setChecked(z);
            this.E.updatePurposeConsent(str, z);
            l0(this.G, z);
        } else {
            this.L.setChecked(z);
            this.E.updatePurposeConsent(str, z);
            l0(this.L, z);
        }
    }

    public final boolean r0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        dismiss();
        com.onetrust.otpublishers.headless.UI.adapter.n nVar = this.F;
        if (nVar == null) {
            return false;
        }
        nVar.a(4);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005b  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    public final void s0() throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        String str;
        String str2;
        this.r0 = this.E.getLegacyPreferenceCenterData();
        Context context = this.D;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_TEMPLATE_TYPE", "");
        String str3 = com.onetrust.otpublishers.headless.Internal.d.v(string2) ? "" : string2;
        this.a = "IAB2".equalsIgnoreCase(str3) || "IAB2V2".equalsIgnoreCase(str3);
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.w0;
            if (yVar != null) {
                this.N.setBackgroundColor(Color.parseColor(yVar.a));
                k0(this.b, this.w0.k);
                k0(this.f, this.w0.l);
                k0(this.d, this.w0.n);
                k0(this.c, this.w0.n);
                k0(this.e, this.w0.o);
                k0(this.j, this.w0.o);
                k0(this.g, this.w0.m);
                k0(this.h, this.w0.m);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.w0.p;
                k0(this.l, cVar);
                k0(this.m, cVar);
                k0(this.z, cVar);
                k0(this.A, cVar);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.w0.r.a;
                k0(this.i, cVar2);
                k0(this.n, cVar2);
                k0(this.q, cVar2);
                k0(this.v, cVar2);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = this.w0.q.a;
                k0(this.u, cVar3);
                k0(this.t, cVar3);
                k0(this.y, cVar3);
                k0(this.x, cVar3);
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = this.w0.s.a;
                k0(this.s, cVar4);
                k0(this.r, cVar4);
                k0(this.k, cVar4);
                k0(this.o, cVar4);
                k0(this.p, cVar4);
                k0(this.D0, cVar4);
                k0(this.w, cVar4);
                com.onetrust.otpublishers.headless.UI.UIProperty.q qVar = this.w0.s;
                androidx.core.view.r0.n0(this.s, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                androidx.core.view.r0.n0(this.r, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                androidx.core.view.r0.n0(this.k, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                androidx.core.view.r0.n0(this.o, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                androidx.core.view.r0.n0(this.p, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                androidx.core.view.r0.n0(this.D0, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                androidx.core.view.r0.n0(this.w, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(qVar.a()));
                D0();
                this.W.setColorFilter(Color.parseColor(this.w0.f));
                this.W.setContentDescription(this.w0.t.b());
                com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.y0;
                if (xVar == null || xVar.a) {
                    B0();
                }
            }
        } catch (IllegalArgumentException e) {
            OTLogger.a("OneTrust", 6, "Error while applying Styles to PC Details view, err : " + e.getMessage());
        }
        JSONObject jSONObject = this.r0;
        if (jSONObject != null) {
            this.v0 = this.A0.k;
            this.p0 = jSONObject.getBoolean("ShowCookieList");
            this.Q = this.q0.optString("GroupDescription");
            if (this.q0.has("DescriptionLegal")) {
                this.s0 = this.q0.getString("DescriptionLegal");
            }
            if (this.r0.has("PCGrpDescLinkPosition")) {
                String string3 = this.r0.getString("PCGrpDescLinkPosition");
                this.S = string3;
                if (com.onetrust.otpublishers.headless.Internal.d.v(string3) || BuildConfig.VERSION_NAME.equals(this.S)) {
                    this.S = "bottom";
                }
            }
            com.onetrust.otpublishers.headless.Internal.Helper.s0 s0VarB = new com.onetrust.otpublishers.headless.Internal.Helper.s0(this.D).b();
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.D);
            if (this.q0.has("SubGroups")) {
                if (com.onetrust.otpublishers.headless.UI.mobiledatautils.f.g(this.q0) && this.p0 && (str2 = this.S) != null) {
                    if (str2.equals("bottom")) {
                        this.x.setVisibility(0);
                    } else if (this.S.equals("top")) {
                        this.x.setVisibility(8);
                        this.t.setVisibility(0);
                    }
                }
                com.onetrust.otpublishers.headless.UI.mobiledatautils.f.d(this.q0, this.v, this.q, this.S, s0VarB, gVar);
            } else if (!this.q0.getBoolean("IsIabPurpose")) {
                E0();
                com.onetrust.otpublishers.headless.UI.mobiledatautils.f.d(this.q0, this.n, this.i, this.S, s0VarB, gVar);
            }
            this.N.setPadding(0, 0, 0, 80);
            if (!this.r0.optBoolean("IsIabEnabled", false) || !this.q0.optBoolean("IsIabPurpose", false) || (str = this.S) == null) {
                this.i.setVisibility(8);
                this.e.setVisibility(8);
                this.j.setVisibility(8);
                this.k.setVisibility(8);
                if (!this.q0.getBoolean("IsIabPurpose")) {
                    E0();
                }
            } else if (str.equals("bottom")) {
                this.n.setVisibility(0);
                this.e.setVisibility(0);
                this.j.setVisibility(0);
                this.i.setVisibility(8);
                j0(this.o);
                this.k.setVisibility(8);
            } else if (this.S.equals("top")) {
                this.i.setVisibility(0);
                this.e.setVisibility(0);
                this.j.setVisibility(0);
                j0(this.k);
                this.n.setVisibility(8);
                this.o.setVisibility(8);
            }
            if (this.q0.has("SubGroups")) {
                this.M.setVisibility(0);
                this.T.setVisibility(8);
                this.b.setVisibility(0);
                TextView textView = this.g;
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.Q)) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                }
                this.G.setVisibility(0);
                this.H.setVisibility(0);
                this.c.setVisibility(0);
                this.j.setVisibility(0);
                this.O.setPadding(0, 0, 0, 60);
                if (this.r0.optBoolean("IsIabEnabled", false) && this.q0.getString(LSEventsConstantsKt.TYPE).contains("IAB")) {
                    String str4 = this.S;
                    if (str4 != null) {
                        if (str4.equals("bottom")) {
                            this.v.setVisibility(0);
                            this.w.setVisibility(0);
                            this.q.setVisibility(8);
                            this.r.setVisibility(8);
                            this.N.setPadding(0, 0, 0, 80);
                        } else if (this.S.equals("top")) {
                            this.q.setVisibility(0);
                            this.r.setVisibility(0);
                            this.v.setVisibility(8);
                            this.w.setVisibility(8);
                        }
                    }
                } else {
                    JSONArray jSONArray = new JSONArray();
                    if (this.q0.has("SubGroups")) {
                        jSONArray = this.q0.getJSONArray("SubGroups");
                    }
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (jSONArray.getJSONObject(i2).getString(LSEventsConstantsKt.TYPE).contains("IAB")) {
                            if (this.S.equals("bottom")) {
                                this.v.setVisibility(0);
                                this.q.setVisibility(8);
                                if (this.v0.equalsIgnoreCase("user_friendly")) {
                                    this.w.setVisibility(0);
                                    this.r.setVisibility(8);
                                } else if (this.v0.equalsIgnoreCase("legal")) {
                                    this.w.setVisibility(8);
                                    this.r.setVisibility(8);
                                }
                                this.N.setPadding(0, 0, 0, 80);
                            } else if (this.S.equals("top")) {
                                this.q.setVisibility(0);
                                this.v.setVisibility(8);
                                if (this.v0.equalsIgnoreCase("user_friendly")) {
                                    this.w.setVisibility(8);
                                    this.r.setVisibility(0);
                                } else if (this.v0.equalsIgnoreCase("legal")) {
                                    this.w.setVisibility(8);
                                    this.r.setVisibility(8);
                                }
                            }
                        }
                    }
                }
                if (com.onetrust.otpublishers.headless.Internal.d.x(this.z0.M)) {
                    this.w.setVisibility(8);
                    this.r.setVisibility(8);
                }
                if (this.q0.getString("Status").contains("always")) {
                    this.M.setPadding(0, 60, 0, 100);
                }
                if (this.v0.equalsIgnoreCase("user_friendly")) {
                    com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
                    Context context2 = this.D;
                    TextView textView2 = this.g;
                    String str5 = this.Q;
                    mVar.getClass();
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(context2, textView2, str5);
                } else if (this.v0.equalsIgnoreCase("legal")) {
                    if (this.q0.getString(LSEventsConstantsKt.TYPE).equals("COOKIE")) {
                        this.o.setVisibility(8);
                        this.r.setVisibility(8);
                        this.k.setVisibility(8);
                        this.s.setVisibility(8);
                        String str6 = this.Q;
                        if (str6 == null || com.onetrust.otpublishers.headless.Internal.d.v(str6)) {
                            this.g.setVisibility(8);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.t0;
                            Context context3 = this.D;
                            TextView textView3 = this.g;
                            mVar2.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.m.z(context3, textView3, str6);
                            this.g.setVisibility(0);
                        }
                    } else {
                        this.o.setVisibility(8);
                        this.r.setVisibility(8);
                        this.k.setVisibility(8);
                        this.s.setVisibility(8);
                        this.w.setVisibility(8);
                        String str7 = this.s0;
                        if (str7 == null || com.onetrust.otpublishers.headless.Internal.d.v(str7)) {
                            this.g.setVisibility(8);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.m mVar3 = this.t0;
                            Context context4 = this.D;
                            TextView textView4 = this.g;
                            mVar3.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.m.z(context4, textView4, str7);
                            this.g.setVisibility(0);
                        }
                    }
                } else if (this.r0.isNull(this.v0) || com.onetrust.otpublishers.headless.Internal.d.v(this.v0)) {
                    com.onetrust.otpublishers.headless.UI.Helper.m mVar4 = this.t0;
                    Context context5 = this.D;
                    TextView textView5 = this.g;
                    String str8 = this.Q;
                    mVar4.getClass();
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(context5, textView5, str8);
                }
                i = 8;
                com.onetrust.otpublishers.headless.UI.adapter.j jVar = new com.onetrust.otpublishers.headless.UI.adapter.j(this, this.D, this.V, this.z0.o, this.x0, this.A0, this.E, this.C0);
                this.C = jVar;
                this.M.setAdapter(jVar);
                this.n0 = this.q0.optBoolean("HasLegIntOptOut", false);
                this.o0 = this.q0.optBoolean("HasConsentOptOut", false);
                this.R = this.A0.b;
                String strOptString = this.q0.optString(LSEventsConstantsKt.TYPE);
                if (this.q0.optString("Status").contains("always") || com.onetrust.otpublishers.headless.Internal.d.B(strOptString) || com.onetrust.otpublishers.headless.Internal.d.z(strOptString)) {
                    this.I.setVisibility(8);
                    this.K.setVisibility(8);
                    this.G.setVisibility(8);
                    this.L.setVisibility(8);
                    this.J.setVisibility(8);
                    this.H.setVisibility(8);
                    this.j.setVisibility(8);
                    this.e.setVisibility(8);
                    this.d.setVisibility(8);
                    if (this.a) {
                        this.c.setVisibility(0);
                        this.m.setVisibility(0);
                        this.A.setVisibility(8);
                    } else {
                        this.c.setVisibility(8);
                        this.m.setVisibility(8);
                        this.A.setVisibility(0);
                    }
                } else {
                    this.b.setPadding(0, 0, 0, 25);
                    String str9 = this.A0.b;
                    if (!this.n0 || ((!str9.equals("IAB2_PURPOSE") && !str9.equals("IAB2V2_PURPOSE")) || !this.m0)) {
                        this.J.setVisibility(8);
                        this.e.setVisibility(8);
                        this.H.setVisibility(8);
                        this.j.setVisibility(8);
                    } else if (this.a) {
                        this.J.setVisibility(0);
                        this.e.setVisibility(0);
                    } else {
                        this.J.setVisibility(8);
                        this.e.setVisibility(8);
                    }
                    if (!this.o0) {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.G.setVisibility(8);
                        this.c.setVisibility(8);
                    } else if (this.a) {
                        this.I.setVisibility(0);
                        this.d.setVisibility(0);
                        this.N.setPadding(0, 0, 0, 100);
                    } else {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.G.setVisibility(8);
                        this.c.setVisibility(8);
                        this.K.setVisibility(0);
                        this.L.setVisibility(0);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(this.Q)) {
                            this.g.setVisibility(8);
                            this.N.setPadding(0, 0, 0, 0);
                        } else {
                            this.g.setVisibility(0);
                            this.N.setPadding(0, 0, 0, 80);
                        }
                    }
                }
            } else {
                i = 8;
                this.O.setPadding(0, 0, 0, 0);
                this.t.setVisibility(8);
                this.T.setVisibility(0);
                this.M.setVisibility(8);
                this.b.setVisibility(8);
                TextView textView6 = this.h;
                if (com.onetrust.otpublishers.headless.Internal.d.v(this.Q)) {
                    textView6.setVisibility(8);
                } else {
                    textView6.setVisibility(0);
                }
                this.g.setVisibility(8);
                this.G.setVisibility(8);
                this.H.setVisibility(8);
                this.c.setVisibility(8);
                this.j.setVisibility(8);
                com.onetrust.otpublishers.headless.UI.Helper.m mVar5 = this.t0;
                JSONObject jSONObject2 = this.q0;
                mVar5.getClass();
                this.f.setText(com.onetrust.otpublishers.headless.UI.Helper.m.i(jSONObject2));
                androidx.core.view.r0.o0(this.f, true);
                androidx.core.view.r0.o0(this.b, true);
                if (this.r0 != null) {
                    if (this.v0.equalsIgnoreCase("user_friendly")) {
                        com.onetrust.otpublishers.headless.UI.Helper.m mVar6 = this.t0;
                        Context context6 = this.D;
                        TextView textView7 = this.h;
                        String str10 = this.Q;
                        mVar6.getClass();
                        com.onetrust.otpublishers.headless.UI.Helper.m.z(context6, textView7, str10);
                    } else if (this.v0.equalsIgnoreCase("legal")) {
                        if (this.q0.getString(LSEventsConstantsKt.TYPE).equals("COOKIE")) {
                            com.onetrust.otpublishers.headless.UI.Helper.m mVar7 = this.t0;
                            Context context7 = this.D;
                            TextView textView8 = this.h;
                            String str11 = this.Q;
                            mVar7.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.m.z(context7, textView8, str11);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.m mVar8 = this.t0;
                            Context context8 = this.D;
                            TextView textView9 = this.h;
                            String str12 = this.s0;
                            mVar8.getClass();
                            com.onetrust.otpublishers.headless.UI.Helper.m.z(context8, textView9, str12);
                            this.o.setVisibility(8);
                            this.r.setVisibility(8);
                            this.k.setVisibility(8);
                            this.s.setVisibility(8);
                        }
                    } else if (this.r0.isNull(this.v0) || com.onetrust.otpublishers.headless.Internal.d.v(this.v0)) {
                        com.onetrust.otpublishers.headless.UI.Helper.m mVar9 = this.t0;
                        Context context9 = this.D;
                        TextView textView10 = this.h;
                        String str13 = this.Q;
                        mVar9.getClass();
                        com.onetrust.otpublishers.headless.UI.Helper.m.z(context9, textView10, str13);
                    }
                }
                this.n0 = this.q0.optBoolean("HasLegIntOptOut", false);
                this.o0 = this.q0.optBoolean("HasConsentOptOut", false);
                this.R = this.A0.b;
                String strOptString2 = this.q0.optString(LSEventsConstantsKt.TYPE);
                if (this.q0.optString("Status").contains("always") || com.onetrust.otpublishers.headless.Internal.d.B(strOptString2) || com.onetrust.otpublishers.headless.Internal.d.z(strOptString2)) {
                    this.I.setVisibility(8);
                    this.G.setVisibility(8);
                    this.J.setVisibility(8);
                    this.H.setVisibility(8);
                    this.j.setVisibility(8);
                    this.e.setVisibility(8);
                    if (this.a) {
                        this.c.setVisibility(8);
                        this.m.setVisibility(8);
                        this.z.setVisibility(8);
                        this.d.setVisibility(0);
                        this.l.setVisibility(0);
                    } else {
                        this.d.setVisibility(8);
                        this.l.setVisibility(8);
                        this.z.setVisibility(0);
                    }
                } else {
                    if (this.n0 && ((this.R.equals("IAB2_PURPOSE") || this.R.equals("IAB2V2_PURPOSE")) && this.m0)) {
                        this.J.setVisibility(0);
                        this.e.setVisibility(0);
                    } else {
                        this.J.setVisibility(4);
                        this.e.setVisibility(8);
                        this.H.setVisibility(8);
                        this.j.setVisibility(8);
                    }
                    if (!this.o0) {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.G.setVisibility(8);
                        this.c.setVisibility(8);
                    } else if (this.a) {
                        this.I.setVisibility(0);
                        this.d.setVisibility(0);
                    } else {
                        this.I.setVisibility(8);
                        this.d.setVisibility(8);
                        this.K.setVisibility(0);
                        this.L.setVisibility(8);
                    }
                }
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = this.w0.p;
            if (this.q0.optString("Status").contains("always") && com.onetrust.otpublishers.headless.Internal.d.v(cVar5.e)) {
                this.c.setVisibility(i);
                this.m.setVisibility(i);
                this.l.setVisibility(i);
                this.d.setVisibility(i);
            }
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.i(this.D)) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar10 = this.t0;
            JSONObject jSONObject3 = this.q0;
            mVar10.getClass();
            String strI = com.onetrust.otpublishers.headless.UI.Helper.m.i(jSONObject3);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.D, strI, this.N, mi0.d.parent_group_consent_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.D, strI, this.N, mi0.d.parent_group_li_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.D, strI, this.N, mi0.d.consent_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.D, strI, this.N, mi0.d.legitInt_toggle);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.D, strI, this.N, mi0.d.consent_toggle_non_iab);
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(this.D, strI, this.N, mi0.d.parent_consent_toggle_non_iab);
        }
        this.z0.d(this.X, this.x0);
        x0();
    }

    public final void t0(SwitchCompat switchCompat, boolean z) throws JSONException {
        if (this.q0.has("SubGroups")) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.f fVar = this.A0;
            JSONArray jSONArray = this.q0.getJSONArray("SubGroups");
            boolean zIsChecked = switchCompat.isChecked();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.E;
            fVar.getClass();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                boolean zOptBoolean = jSONObject.optBoolean("HasConsentOptOut", false);
                String string = jSONObject.getString("CustomGroupId");
                if (z) {
                    if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string) >= 0) {
                        oTPublishersHeadlessSDK.updatePurposeLegitInterest(string, zIsChecked);
                    }
                } else if (zOptBoolean) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(string, zIsChecked);
                    JSONArray jSONArrayH = new com.onetrust.otpublishers.headless.Internal.Helper.l(fVar.o).h(string);
                    OTLogger.a("PC Detail", 4, "SDKs of group : " + string + " is " + jSONArrayH);
                    for (int i2 = 0; i2 < jSONArrayH.length(); i2++) {
                        try {
                            fVar.n.updateSDKConsentStatus(jSONArrayH.get(i2).toString(), zIsChecked);
                        } catch (JSONException e) {
                            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in setting group sdk status "), 6, "OneTrust");
                        }
                    }
                }
            }
            this.C.notifyDataSetChanged();
        }
    }

    public final void u0(String str, View view) {
        try {
            p0(str, this.L.isChecked(), this.L);
            SwitchCompat switchCompat = this.L;
            JSONArray jSONArrayOptJSONArray = this.q0.optJSONArray("FirstPartyCookies");
            if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                o0(str, switchCompat.isChecked());
            }
            t0(this.L, false);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in setting subgroup consent parent for parentGroupConsentToggleNonIab "), 6, "OneTrust");
        }
    }

    public final void v0() {
        String str = this.A0.d;
        boolean z = this.E.getPurposeConsentLocal(str) == 1;
        if (!this.a) {
            this.L.setChecked(z);
            l0(this.L, z);
            this.K.setChecked(z);
            l0(this.K, z);
            return;
        }
        boolean z2 = this.E.getPurposeLegitInterestLocal(str) == 1;
        this.G.setChecked(z);
        this.H.setChecked(z2);
        l0(this.G, z);
        l0(this.H, z2);
        this.I.setChecked(z);
        l0(this.I, z);
        this.J.setChecked(z2);
        l0(this.J, z2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void w0(String str, View view) {
        try {
            boolean zIsChecked = this.H.isChecked();
            SwitchCompat switchCompat = this.H;
            this.E.updatePurposeLegitInterest(str, zIsChecked);
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
            bVar.b = str;
            bVar.c = zIsChecked ? 1 : 0;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.h0;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
            l0(switchCompat, zIsChecked);
            t0(this.H, true);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error in setting subgroup consent parent for parentGroupLegitIntToggle "), 6, "OneTrust");
        }
    }

    public final void x0() {
        final String str = this.A0.d;
        this.G.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.m0(str, view);
            }
        });
        this.L.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.u0(str, view);
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.w0(str, view);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.y0(str, view);
            }
        });
        this.K.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.A0(str, view);
            }
        });
        z0();
    }

    public final /* synthetic */ void y0(String str, View view) {
        p0(str, this.I.isChecked(), this.I);
        o0(str, this.I.isChecked());
    }

    public final void z0() {
        final String str = this.A0.d;
        this.J.setChecked(this.E.getPurposeLegitInterestLocal(str) == 1);
        if (this.E.getPurposeLegitInterestLocal(str) == 1) {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = this.t0;
            Context context = this.D;
            SwitchCompat switchCompat = this.J;
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar = this.A0.l;
            String str2 = yVar.e;
            String str3 = yVar.c;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(context, switchCompat, str2, str3);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.m mVar2 = this.t0;
            Context context2 = this.D;
            SwitchCompat switchCompat2 = this.J;
            com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2 = this.A0.l;
            String str4 = yVar2.e;
            String str5 = yVar2.d;
            mVar2.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.m(context2, switchCompat2, str4, str5);
        }
        this.J.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.fragment.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.C0(str, view);
            }
        });
    }

    @Override // com.onetrust.otpublishers.headless.UI.adapter.t
    public final void a() {
        v0();
        com.onetrust.otpublishers.headless.UI.adapter.j jVar = this.C;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }
}
