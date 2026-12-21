package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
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
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$string;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/i;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPIABVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPIABVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIABVendorDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,946:1\n1#2:947\n1855#3,2:948\n*S KotlinDebug\n*F\n+ 1 OTCMPIABVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIABVendorDetailFragment\n*L\n358#1:948,2\n*E\n"})
public final class ViewOnClickListenerC0101i extends BottomSheetDialogFragment implements View.OnClickListener {
    public JSONObject A;
    public SwitchCompat B;
    public SwitchCompat C;
    public RecyclerView D;
    public RecyclerView E;
    public RecyclerView F;
    public RecyclerView G;
    public RecyclerView H;
    public RecyclerView I;
    public RecyclerView J;
    public RelativeLayout K;
    public RelativeLayout L;
    public LinearLayout M;
    public LinearLayout N;
    public String O;
    public L P;
    public View Q;
    public View R;
    public String S;
    public String T;
    public String U;
    public String V;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z W;
    public OTConfiguration X;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s Y;
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l Z;
    public String a;
    public com.onetrust.otpublishers.headless.Internal.Event.a a0;
    public String b;
    public TextView b0;
    public TextView c;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.k c0;
    public TextView d;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f d0;
    public TextView e;
    public boolean e0;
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
    public RecyclerView u;
    public RelativeLayout v;
    public BottomSheetDialog w;
    public ImageView x;
    public Context y;
    public OTPublishersHeadlessSDK z;

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c) {
        Typeface otTypeFaceMap;
        textView.setText(c.e);
        String str = c.c;
        if (str != null && str.length() != 0) {
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, c.c));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.X;
        String str2 = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.a(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        String str3 = iVar.b;
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                textView.setTextSize(Float.parseFloat(str3));
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.vendor_detail_back) {
            dismiss();
            L l = this.P;
            if (l != null) {
                ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) l.a.b.getValue()).h();
                return;
            }
            return;
        }
        if (id == R$id.VD_vendors_privacy_notice) {
            String str2 = this.a;
            if (str2 != null) {
                com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str2);
                return;
            }
            return;
        }
        if (id != R$id.VD_vendors_li_privacy_notice || (str = this.b) == null) {
            return;
        }
        com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.Z != null) {
            FragmentActivity activity = getActivity();
            BottomSheetDialog bottomSheetDialog = this.w;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null && this.d0 == null) {
            OTLogger.a("VendorDetail", 6, "Fragment restored after process death without data — dismissing");
            this.e0 = true;
            dismissAllowingStateLoss();
        } else {
            setRetainInstance(true);
            if (this.z == null && getActivity() != null) {
                this.z = new OTPublishersHeadlessSDK(requireActivity());
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (this.e0) {
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ViewOnClickListenerC0101i.a(dialogInterface);
                }
            });
            return dialogOnCreateDialog;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ViewOnClickListenerC0101i.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        if (this.e0) {
            return null;
        }
        this.y = getContext();
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.X);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y yVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(iA, requireContext());
        this.Y = yVar.b();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVarA = yVar.a(iA, requireContext());
        this.c0 = kVarA;
        if (kVarA == null) {
            return null;
        }
        this.W = kVarA.y();
        View viewA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), layoutInflater, viewGroup, R$layout.ot_vendors_details_fragment);
        Intrinsics.checkNotNullExpressionValue(viewA, "getOTView(...)");
        View viewFindViewById = viewA.findViewById(R$id.VD_vendor_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewA.findViewById(R$id.VD_vendors_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewA.findViewById(R$id.VD_vendors_li_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewA.findViewById(R$id.vendor_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.K = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewA.findViewById(R$id.vendor_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.L = (RelativeLayout) viewFindViewById5;
        View viewFindViewById6 = viewA.findViewById(R$id.VD_page_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        View viewFindViewById7 = viewA.findViewById(R$id.vendor_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.x = (ImageView) viewFindViewById7;
        SwitchCompat switchCompatFindViewById = viewA.findViewById(R$id.VD_consent_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.B = switchCompatFindViewById;
        SwitchCompat switchCompatFindViewById2 = viewA.findViewById(R$id.VD_LI_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
        this.C = switchCompatFindViewById2;
        View viewFindViewById8 = viewA.findViewById(R$id.vd_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.M = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = viewA.findViewById(R$id.VD_consent_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.n = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewA.findViewById(R$id.VD_LISwitch_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.o = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewA.findViewById(R$id.name_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.Q = viewFindViewById11;
        View viewFindViewById12 = viewA.findViewById(R$id.consent_title_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.R = viewFindViewById12;
        RecyclerView recyclerViewFindViewById = viewA.findViewById(R$id.vd_purpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.D = recyclerViewFindViewById;
        RecyclerView recyclerViewFindViewById2 = viewA.findViewById(R$id.vd_declaration_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById2, "findViewById(...)");
        this.E = recyclerViewFindViewById2;
        RecyclerView recyclerViewFindViewById3 = viewA.findViewById(R$id.vd_liPurpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById3, "findViewById(...)");
        this.F = recyclerViewFindViewById3;
        RecyclerView recyclerViewFindViewById4 = viewA.findViewById(R$id.vd_feature_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById4, "findViewById(...)");
        this.G = recyclerViewFindViewById4;
        RecyclerView recyclerViewFindViewById5 = viewA.findViewById(R$id.vd_spFeature_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById5, "findViewById(...)");
        this.H = recyclerViewFindViewById5;
        RecyclerView recyclerViewFindViewById6 = viewA.findViewById(R$id.vd_SpPurpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById6, "findViewById(...)");
        this.I = recyclerViewFindViewById6;
        View viewFindViewById13 = viewA.findViewById(R$id.VD_purpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.f = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewA.findViewById(R$id.VD_declaration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.g = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewA.findViewById(R$id.VD_retention_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.h = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewA.findViewById(R$id.VD_standard_retention_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.i = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewA.findViewById(R$id.VD_LIPurpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.j = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewA.findViewById(R$id.VD_Feature_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.k = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewA.findViewById(R$id.VD_SpFeature_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.m = (TextView) viewFindViewById19;
        View viewFindViewById20 = viewA.findViewById(R$id.VD_SpPurpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.l = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewA.findViewById(R$id.VD_lifespan_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.p = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewA.findViewById(R$id.VD_lifespan_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.q = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewA.findViewById(R$id.VD_lifespan_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.r = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewA.findViewById(R$id.disclosure_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.v = (RelativeLayout) viewFindViewById24;
        View viewFindViewById25 = viewA.findViewById(R$id.VD_disclosure_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.s = (TextView) viewFindViewById25;
        RecyclerView recyclerViewFindViewById7 = viewA.findViewById(R$id.VD_disclosure_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById7, "findViewById(...)");
        this.J = recyclerViewFindViewById7;
        View viewFindViewById26 = viewA.findViewById(R$id.scrollable_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.N = (LinearLayout) viewFindViewById26;
        View viewFindViewById27 = viewA.findViewById(R$id.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.b0 = (TextView) viewFindViewById27;
        View viewFindViewById28 = viewA.findViewById(R$id.VD_domain_used_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.t = (TextView) viewFindViewById28;
        RecyclerView recyclerViewFindViewById8 = viewA.findViewById(R$id.VD_domains_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById8, "findViewById(...)");
        this.u = recyclerViewFindViewById8;
        com.onetrust.otpublishers.headless.cmp.ui.a.a("VendorDetail", kVarA.x(), viewA);
        this.Z = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        a();
        try {
            c();
            return viewA;
        } catch (Exception e) {
            OTLogger.c("VendorDetail", "Rendering Vendor detail UI with OT data failed - " + e);
            return viewA;
        }
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        b();
    }

    public static final void b(ViewOnClickListenerC0101i viewOnClickListenerC0101i, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0101i, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnClickListenerC0101i.z;
        if (oTPublishersHeadlessSDK != null) {
            String str = viewOnClickListenerC0101i.O;
            if (str == null) {
                str = "";
            }
            oTPublishersHeadlessSDK.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
        }
        SwitchCompat switchCompat = null;
        if (z) {
            if (viewOnClickListenerC0101i.Z != null) {
                Context contextRequireContext = viewOnClickListenerC0101i.requireContext();
                SwitchCompat switchCompat2 = viewOnClickListenerC0101i.C;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                } else {
                    switchCompat = switchCompat2;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, viewOnClickListenerC0101i.V, viewOnClickListenerC0101i.T);
                return;
            }
            return;
        }
        if (viewOnClickListenerC0101i.Z != null) {
            Context contextRequireContext2 = viewOnClickListenerC0101i.requireContext();
            SwitchCompat switchCompat3 = viewOnClickListenerC0101i.C;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            } else {
                switchCompat = switchCompat3;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat, viewOnClickListenerC0101i.V, viewOnClickListenerC0101i.U);
        }
    }

    /* JADX WARN: Code duplicated, block: B:346:0x0570  */
    /* JADX WARN: Code duplicated, block: B:510:0x07e1  */
    public final void c() throws JSONException {
        String str;
        String str2;
        JSONObject vendorDetails;
        String strOptString;
        String strOptString2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        JSONArray jSONArray3;
        String str3;
        String str4;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        String str5;
        JSONArray jSONArray6;
        JSONArray jSONArray7;
        String str6;
        JSONArray jSONArray8;
        JSONArray jSONArray9;
        String str7;
        JSONArray jSONArray10;
        JSONObject jSONObject2;
        JSONArray jSONArray11;
        String str8;
        String str9;
        JSONArray jSONArray12;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4;
        String str10;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar = this.W;
        String str11 = "cookieLifespanLabel";
        if (zVar != null) {
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView = null;
            }
            str = "vendorDetailBack";
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5 = zVar.e;
            str2 = "cookieLifespanValue";
            Intrinsics.checkNotNullExpressionValue(c5, "getTitleTextProperty(...)");
            a(textView, c5);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.d0;
            if (fVar != null && (uVar3 = fVar.k) != null && (c4 = uVar3.G) != null && (str10 = c4.c) != null) {
                Intrinsics.checkNotNull(str10);
                if (str10.length() > 0) {
                    TextView textView2 = this.c;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                        textView2 = null;
                    }
                    textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str10));
                }
            }
            TextView textView3 = this.n;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                textView3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c6 = zVar.h;
            Intrinsics.checkNotNullExpressionValue(c6, "getConsentTitleTextProperty(...)");
            a(textView3, c6);
            TextView textView4 = this.o;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntSwitchTitle");
                textView4 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c7 = zVar.i;
            Intrinsics.checkNotNullExpressionValue(c7, "getLegitInterestTitleTextProperty(...)");
            a(textView4, c7);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c8 = zVar.j.a;
            Intrinsics.checkNotNullExpressionValue(c8, "getLinkTextProperty(...)");
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView5 = null;
            }
            a(textView5, c8);
            TextView textView6 = this.e;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                textView6 = null;
            }
            a(textView6, c8);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c9 = zVar.f;
            Intrinsics.checkNotNullExpressionValue(c9, "getDetailsSummaryTitleTextProperty(...)");
            TextView textView7 = this.f;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                textView7 = null;
            }
            a(textView7, c9);
            TextView textView8 = this.g;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView8 = null;
            }
            a(textView8, c9);
            TextView textView9 = this.h;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
                textView9 = null;
            }
            a(textView9, c9);
            TextView textView10 = this.j;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                textView10 = null;
            }
            a(textView10, c9);
            TextView textView11 = this.l;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                textView11 = null;
            }
            a(textView11, c9);
            TextView textView12 = this.m;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                textView12 = null;
            }
            a(textView12, c9);
            TextView textView13 = this.k;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                textView13 = null;
            }
            a(textView13, c9);
            TextView textView14 = this.p;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanLabel");
                textView14 = null;
            }
            a(textView14, c9);
            TextView textView15 = this.s;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                textView15 = null;
            }
            a(textView15, c9);
            TextView textView16 = this.t;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                textView16 = null;
            }
            a(textView16, c9);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c10 = zVar.g;
            Intrinsics.checkNotNullExpressionValue(c10, "getDetailsSummaryDescriptionTextProperty(...)");
            TextView textView17 = this.q;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str2);
                textView17 = null;
            }
            a(textView17, c10);
            TextView textView18 = this.r;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                textView18 = null;
            }
            a(textView18, c10);
            TextView textView19 = this.i;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
                textView19 = null;
            }
            a(textView19, c10);
            String str12 = zVar.a;
            String str13 = zVar.l.a;
            Intrinsics.checkNotNullExpressionValue(str13, "getColor(...)");
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar = this.Y;
            if (sVar == null) {
                TextView textView20 = this.d;
                if (textView20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView20 = null;
                }
                TextView textView21 = this.d;
                if (textView21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView21 = null;
                }
                textView20.setPaintFlags(textView21.getPaintFlags() | 8);
                TextView textView22 = this.e;
                if (textView22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView22 = null;
                }
                TextView textView23 = this.e;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView23 = null;
                }
                textView22.setPaintFlags(textView23.getPaintFlags() | 8);
            } else if (sVar.a) {
                TextView textView24 = this.d;
                if (textView24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView24 = null;
                }
                TextView textView25 = this.d;
                if (textView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView25 = null;
                }
                textView24.setPaintFlags(textView25.getPaintFlags() | 8);
                TextView textView26 = this.e;
                if (textView26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView26 = null;
                }
                TextView textView27 = this.e;
                if (textView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                    textView27 = null;
                }
                textView26.setPaintFlags(textView27.getPaintFlags() | 8);
            }
            if (str12 != null && str12.length() != 0) {
                RelativeLayout relativeLayout = this.L;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailContent");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str12));
                RelativeLayout relativeLayout2 = this.K;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailHeader");
                    relativeLayout2 = null;
                }
                relativeLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str12));
                LinearLayout linearLayout = this.N;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollablePurposes");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str12));
                LinearLayout linearLayout2 = this.M;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                    linearLayout2 = null;
                }
                linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str12));
            }
            if (str13 != null && str13.length() != 0) {
                ImageView imageView = this.x;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                    imageView = null;
                }
                imageView.setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str13), PorterDuff.Mode.SRC_IN);
            }
        } else {
            str = "vendorDetailBack";
            str2 = "cookieLifespanValue";
            str11 = "cookieLifespanLabel";
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar2 = this.W;
        String str14 = (zVar2 == null || (c3 = zVar2.h) == null) ? null : c3.e;
        View view = this.B;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            view = null;
        }
        view.setContentDescription(str14);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar3 = this.W;
        String str15 = (zVar3 == null || (c2 = zVar3.i) == null) ? null : c2.e;
        View view2 = this.C;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            view2 = null;
        }
        view2.setContentDescription(str15);
        TextView textView28 = this.d;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView28 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.c0;
        textView28.setText(kVar2 != null ? kVar2.c : null);
        TextView textView29 = this.e;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView29 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar3 = this.c0;
        textView29.setText(kVar3 != null ? kVar3.d : null);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.d0;
        String strA = (fVar2 == null || (uVar2 = fVar2.k) == null || (lVar = uVar2.Q) == null) ? null : lVar.a();
        TextView textView30 = this.d;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView30 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView30, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(strA));
        TextView textView31 = this.e;
        if (textView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView31 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView31, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(strA));
        TextView textView32 = this.d;
        if (textView32 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView32 = null;
        }
        TextView textView33 = this.e;
        if (textView33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView33 = null;
        }
        for (TextView textView34 : CollectionsKt.listOf(new TextView[]{textView32, textView33})) {
            String string = textView34.getText().toString();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = this.d0;
            textView34.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(string, (fVar3 == null || (uVar = fVar3.k) == null) ? null : uVar.b0));
        }
        ImageView imageView2 = this.x;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            imageView2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar4 = this.W;
        imageView2.setContentDescription((zVar4 == null || (jVar = zVar4.l) == null) ? null : jVar.b());
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String string2 = arguments != null ? arguments.getString("vendorId") : null;
            this.O = string2;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.z;
            if (oTPublishersHeadlessSDK != null) {
                if (string2 == null) {
                    string2 = "";
                }
                vendorDetails = oTPublishersHeadlessSDK.getVendorDetails(OTVendorListMode.IAB, string2);
            } else {
                vendorDetails = null;
            }
            this.A = vendorDetails;
            if (vendorDetails != null) {
                String string3 = vendorDetails.getString("name");
                JSONObject jSONObject3 = this.A;
                JSONObject jSONObjectOptJSONObject = jSONObject3 != null ? jSONObject3.optJSONObject("dataRetention") : null;
                TextView textView35 = this.c;
                if (textView35 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView35 = null;
                }
                textView35.setText(string3);
                TextView textView36 = this.c;
                if (textView36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView36 = null;
                }
                ViewCompat.setAccessibilityHeading(textView36, true);
                if (string3 != null && string3.length() != 0 && com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(requireContext())) {
                    Context contextRequireContext = requireContext();
                    LinearLayout linearLayout3 = this.M;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout3 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext, string3, linearLayout3, R$id.VD_consent_switch);
                    Context contextRequireContext2 = requireContext();
                    LinearLayout linearLayout4 = this.M;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout4 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(contextRequireContext2, string3, linearLayout4, R$id.VD_LI_switch);
                }
                JSONObject jSONObject4 = this.A;
                JSONObject jSONObjectOptJSONObject2 = jSONObject4 != null ? jSONObject4.optJSONObject("urls") : null;
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) || jSONObjectOptJSONObject2 == null) {
                    strOptString = "";
                } else {
                    strOptString = jSONObjectOptJSONObject2.optString("privacy");
                    Intrinsics.checkNotNull(strOptString);
                }
                this.a = strOptString;
                if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString)) {
                    TextView textView37 = this.d;
                    if (textView37 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                        textView37 = null;
                    }
                    textView37.setVisibility(8);
                }
                JSONObject jSONObject5 = this.A;
                JSONObject jSONObjectOptJSONObject3 = jSONObject5 != null ? jSONObject5.optJSONObject("urls") : null;
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3) || jSONObjectOptJSONObject3 == null) {
                    strOptString2 = "";
                } else {
                    strOptString2 = jSONObjectOptJSONObject3.optString("legIntClaim");
                    Intrinsics.checkNotNull(strOptString2);
                }
                this.b = strOptString2;
                if (!com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                    TextView textView38 = this.e;
                    if (textView38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                        textView38 = null;
                    }
                    textView38.setVisibility(0);
                }
                TextView textView39 = this.p;
                if (textView39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str11);
                    textView39 = null;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar4 = this.c0;
                String str16 = String.format("%s:", Arrays.copyOf(new Object[]{kVar4 != null ? kVar4.j : null}, 1));
                Intrinsics.checkNotNullExpressionValue(str16, "format(format, *args)");
                textView39.setText(str16);
                TextView textView40 = this.r;
                if (textView40 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                    textView40 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar5 = this.c0;
                textView40.setText(kVar5 != null ? kVar5.p : null);
                TextView textView41 = this.r;
                if (textView41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                    textView41 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar6 = this.c0;
                textView41.setText(kVar6 != null ? kVar6.p : null);
                JSONObject jSONObject6 = this.A;
                if (jSONObject6 != null && (kVar = this.c0) != null) {
                    TextView textView42 = this.q;
                    if (textView42 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                        textView42 = null;
                    }
                    textView42.setText(com.onetrust.otpublishers.headless.cmp.h.a(jSONObject6.optLong("cookieMaxAgeSeconds"), kVar));
                }
                d();
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar5 = this.W;
                String str17 = (zVar5 == null || (c = zVar5.g) == null) ? null : c.c;
                this.S = str17;
                if (str17 == null || str17.length() == 0) {
                    str17 = null;
                }
                String str18 = str17 == null ? "#000000" : str17;
                JSONObject jSONObject7 = this.A;
                if (((jSONObject7 == null || (jSONArray12 = jSONObject7.getJSONArray("purposes")) == null) ? 0 : jSONArray12.length()) > 0) {
                    TextView textView43 = this.f;
                    if (textView43 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                        textView43 = null;
                    }
                    textView43.setVisibility(0);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar7 = this.c0;
                    if (kVar7 != null && (str9 = kVar7.e) != null) {
                        TextView textView44 = this.f;
                        if (textView44 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                            textView44 = null;
                        }
                        textView44.setText(str9);
                        ViewCompat.setAccessibilityHeading(textView44, true);
                        Unit unit = Unit.INSTANCE;
                    }
                    View view3 = this.D;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                        view3 = null;
                    }
                    view3.setVisibility(0);
                    RecyclerView recyclerView = this.D;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                        recyclerView = null;
                    }
                    recyclerView.setLayoutManager(new LinearLayoutManager(this.y));
                    RecyclerView recyclerView2 = this.D;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                        recyclerView2 = null;
                    }
                    recyclerView2.setNestedScrollingEnabled(false);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObject2 = null;
                    } else {
                        JSONObject jSONObject8 = jSONObjectOptJSONObject.has("purposes") ? jSONObjectOptJSONObject : null;
                        if (jSONObject8 != null) {
                            jSONObject2 = jSONObject8.getJSONObject("purposes");
                        } else {
                            jSONObject2 = null;
                        }
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar8 = this.c0;
                    String str19 = (kVar8 == null || (str8 = kVar8.l) == null) ? "" : str8;
                    RecyclerView recyclerView3 = this.D;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                        recyclerView3 = null;
                    }
                    JSONObject jSONObject9 = this.A;
                    recyclerView3.setAdapter((jSONObject9 == null || (jSONArray11 = jSONObject9.getJSONArray("purposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray11, str18, this.W, this.X, jSONObject2, str19));
                }
                JSONObject jSONObject10 = this.A;
                if (((jSONObject10 == null || (jSONArray10 = jSONObject10.getJSONArray("legIntPurposes")) == null) ? 0 : jSONArray10.length()) > 0) {
                    TextView textView45 = this.j;
                    if (textView45 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                        textView45 = null;
                    }
                    textView45.setVisibility(0);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar9 = this.c0;
                    if (kVar9 != null && (str7 = kVar9.f) != null) {
                        TextView textView46 = this.j;
                        if (textView46 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                            textView46 = null;
                        }
                        textView46.setText(str7);
                        ViewCompat.setAccessibilityHeading(textView46, true);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    View view4 = this.F;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                        view4 = null;
                    }
                    view4.setVisibility(0);
                    RecyclerView recyclerView4 = this.F;
                    if (recyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                        recyclerView4 = null;
                    }
                    recyclerView4.setLayoutManager(new LinearLayoutManager(this.y));
                    RecyclerView recyclerView5 = this.F;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                        recyclerView5 = null;
                    }
                    recyclerView5.setNestedScrollingEnabled(false);
                    RecyclerView recyclerView6 = this.F;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                        recyclerView6 = null;
                    }
                    JSONObject jSONObject11 = this.A;
                    recyclerView6.setAdapter((jSONObject11 == null || (jSONArray9 = jSONObject11.getJSONArray("legIntPurposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray9, str18, this.W, this.X, null, null));
                }
                JSONObject jSONObject12 = this.A;
                if (((jSONObject12 == null || (jSONArray8 = jSONObject12.getJSONArray("features")) == null) ? 0 : jSONArray8.length()) > 0) {
                    TextView textView47 = this.k;
                    if (textView47 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                        textView47 = null;
                    }
                    textView47.setVisibility(0);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar10 = this.c0;
                    if (kVar10 != null && (str6 = kVar10.i) != null) {
                        TextView textView48 = this.k;
                        if (textView48 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                            textView48 = null;
                        }
                        textView48.setText(str6);
                        ViewCompat.setAccessibilityHeading(textView48, true);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    View view5 = this.G;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                        view5 = null;
                    }
                    view5.setVisibility(0);
                    RecyclerView recyclerView7 = this.G;
                    if (recyclerView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                        recyclerView7 = null;
                    }
                    recyclerView7.setLayoutManager(new LinearLayoutManager(this.y));
                    RecyclerView recyclerView8 = this.G;
                    if (recyclerView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                        recyclerView8 = null;
                    }
                    recyclerView8.setNestedScrollingEnabled(false);
                    RecyclerView recyclerView9 = this.G;
                    if (recyclerView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                        recyclerView9 = null;
                    }
                    JSONObject jSONObject13 = this.A;
                    recyclerView9.setAdapter((jSONObject13 == null || (jSONArray7 = jSONObject13.getJSONArray("features")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray7, str18, this.W, this.X, null, null));
                }
                JSONObject jSONObject14 = this.A;
                if (((jSONObject14 == null || (jSONArray6 = jSONObject14.getJSONArray("specialFeatures")) == null) ? 0 : jSONArray6.length()) > 0) {
                    TextView textView49 = this.m;
                    if (textView49 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                        textView49 = null;
                    }
                    textView49.setVisibility(0);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar11 = this.c0;
                    if (kVar11 != null && (str5 = kVar11.h) != null) {
                        TextView textView50 = this.m;
                        if (textView50 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                            textView50 = null;
                        }
                        textView50.setText(str5);
                        ViewCompat.setAccessibilityHeading(textView50, true);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    View view6 = this.H;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                        view6 = null;
                    }
                    view6.setVisibility(0);
                    RecyclerView recyclerView10 = this.H;
                    if (recyclerView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                        recyclerView10 = null;
                    }
                    recyclerView10.setLayoutManager(new LinearLayoutManager(this.y));
                    RecyclerView recyclerView11 = this.H;
                    if (recyclerView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                        recyclerView11 = null;
                    }
                    recyclerView11.setNestedScrollingEnabled(false);
                    RecyclerView recyclerView12 = this.H;
                    if (recyclerView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                        recyclerView12 = null;
                    }
                    JSONObject jSONObject15 = this.A;
                    recyclerView12.setAdapter((jSONObject15 == null || (jSONArray5 = jSONObject15.getJSONArray("specialFeatures")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray5, str18, this.W, this.X, null, null));
                }
                JSONObject jSONObject16 = this.A;
                if (((jSONObject16 == null || (jSONArray4 = jSONObject16.getJSONArray("specialPurposes")) == null) ? 0 : jSONArray4.length()) > 0) {
                    TextView textView51 = this.l;
                    if (textView51 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                        textView51 = null;
                    }
                    textView51.setVisibility(0);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar12 = this.c0;
                    if (kVar12 != null && (str4 = kVar12.g) != null) {
                        TextView textView52 = this.l;
                        if (textView52 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                            textView52 = null;
                        }
                        textView52.setText(str4);
                        ViewCompat.setAccessibilityHeading(textView52, true);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    View view7 = this.I;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                        view7 = null;
                    }
                    view7.setVisibility(0);
                    RecyclerView recyclerView13 = this.I;
                    if (recyclerView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                        recyclerView13 = null;
                    }
                    recyclerView13.setLayoutManager(new LinearLayoutManager(this.y));
                    RecyclerView recyclerView14 = this.I;
                    if (recyclerView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                        recyclerView14 = null;
                    }
                    recyclerView14.setNestedScrollingEnabled(false);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObject = null;
                    } else {
                        JSONObject jSONObject17 = jSONObjectOptJSONObject.has("purposes") ? jSONObjectOptJSONObject : null;
                        if (jSONObject17 != null) {
                            jSONObject = jSONObject17.getJSONObject("specialPurposes");
                        } else {
                            jSONObject = null;
                        }
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar13 = this.c0;
                    String str20 = (kVar13 == null || (str3 = kVar13.l) == null) ? "" : str3;
                    RecyclerView recyclerView15 = this.I;
                    if (recyclerView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                        recyclerView15 = null;
                    }
                    JSONObject jSONObject18 = this.A;
                    recyclerView15.setAdapter((jSONObject18 == null || (jSONArray3 = jSONObject18.getJSONArray("specialPurposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray3, str18, this.W, this.X, jSONObject, str20));
                }
                JSONObject jSONObject19 = this.A;
                if (((jSONObject19 == null || (jSONArray2 = jSONObject19.getJSONArray("dataDeclaration")) == null) ? 0 : jSONArray2.length()) > 0) {
                    TextView textView53 = this.g;
                    if (textView53 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                        textView53 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar14 = this.c0;
                    textView53.setText(kVar14 != null ? kVar14.v : null);
                    TextView textView54 = this.g;
                    if (textView54 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                        textView54 = null;
                    }
                    textView54.setVisibility(0);
                    TextView textView55 = this.g;
                    if (textView55 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                        textView55 = null;
                    }
                    boolean z = true;
                    ViewCompat.setAccessibilityHeading(textView55, true);
                    View view8 = this.E;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                        view8 = null;
                    }
                    view8.setVisibility(0);
                    RecyclerView recyclerView16 = this.E;
                    if (recyclerView16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                        recyclerView16 = null;
                    }
                    recyclerView16.setLayoutManager(new LinearLayoutManager(this.y));
                    String str21 = this.S;
                    if (str21 != null && str21.length() != 0) {
                        z = false;
                    }
                    if (z) {
                        str21 = null;
                    }
                    String str22 = str21 != null ? str21 : "#000000";
                    RecyclerView recyclerView17 = this.E;
                    if (recyclerView17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                        recyclerView17 = null;
                    }
                    JSONObject jSONObject20 = this.A;
                    recyclerView17.setAdapter((jSONObject20 == null || (jSONArray = jSONObject20.getJSONArray("dataDeclaration")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.m(jSONArray, str22, this.W, this.X));
                    RecyclerView recyclerView18 = this.E;
                    if (recyclerView18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                        recyclerView18 = null;
                    }
                    recyclerView18.setNestedScrollingEnabled(false);
                }
                a(jSONObjectOptJSONObject);
            }
        }
        TextView textView56 = this.b0;
        if (textView56 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
            textView56 = null;
        }
        OTConfiguration oTConfiguration = this.X;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar4 = this.d0;
        com.onetrust.otpublishers.headless.cmp.ui.a.a(textView56, oTConfiguration, fVar4 != null ? fVar4.k : null);
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0431 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0433  */
    /* JADX WARN: Code duplicated, block: B:201:0x0483  */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:71:0x0177  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x0204  */
    /* JADX WARN: Code duplicated, block: B:98:0x020f  */
    public final void d() throws JSONException {
        RelativeLayout relativeLayout;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar3;
        boolean z3;
        String str;
        String str2;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar4;
        boolean z4;
        JSONObject[] jSONObjectArr;
        Call<String> callB;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        String syncProfile;
        JSONObject jSONObject = this.A;
        if (jSONObject == null || !jSONObject.has("deviceStorageDisclosureUrl")) {
            RelativeLayout relativeLayout2 = this.v;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                relativeLayout = null;
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(8);
            return;
        }
        TextView textView = this.s;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
            textView = null;
        }
        textView.setVisibility(8);
        TextView textView2 = this.s;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
            textView2 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.c0;
        String str4 = String.format("%s:", Arrays.copyOf(new Object[]{kVar != null ? kVar.o : null}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
        textView2.setText(str4);
        TextView textView3 = this.s;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
            textView3 = null;
        }
        ViewCompat.setAccessibilityHeading(textView3, true);
        JSONObject jSONObject2 = this.A;
        String string = jSONObject2 != null ? jSONObject2.getString("deviceStorageDisclosureUrl") : null;
        Context contextRequireContext = requireContext();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z5) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext, sharedPreferences, string2);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            gVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String string3 = sharedPreferences.getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
        JSONObject jSONObject3 = new JSONObject();
        if (string3 != null && string3.length() != 0) {
            jSONObject3 = new JSONObject(string3);
        }
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject3.has("purposes")) {
            jSONObject4 = jSONObject3.getJSONObject("purposes");
            Intrinsics.checkNotNullExpressionValue(jSONObject4, "getJSONObject(...)");
        }
        if (string == null || string.length() == 0) {
            return;
        }
        C0100h c0100h = new C0100h(this, jSONObject4);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext2, "requestContext");
        SharedPreferences sharedPreferences2 = contextRequireContext2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z6) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext2, sharedPreferences2, string4);
                gVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    z2 = false;
                    aVar2 = null;
                    gVar2 = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                z2 = false;
                aVar2 = null;
                gVar2 = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
        List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
        SharedPreferences sharedPreferences3 = contextRequireContext2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z7 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z7) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z7 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext2, sharedPreferences3, string5);
                gVar3 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                } else {
                    aVar3 = null;
                    gVar3 = null;
                    z3 = false;
                }
            }
            z3 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar3 = null;
                z3 = true;
            } else {
                aVar3 = null;
                gVar3 = null;
                z3 = false;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z3) {
            sharedPreferences3 = aVar3;
        } else if (z3) {
            sharedPreferences3 = gVar3;
        }
        String string6 = sharedPreferences3.getString("OTT_REGION_CODE", null);
        String string7 = sharedPreferences3.getString("OTT_COUNTRY_CODE", null);
        String string8 = sharedPreferences3.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        String str5 = string;
        String string9 = sharedPreferences3.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        String string10 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
        String string11 = sharedPreferences3.getString("OTT_IDENTIFIER_TYPE", null);
        String string12 = sharedPreferences3.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
        String string13 = sharedPreferences3.getString("OTT_PROFILE_TENANT_ID", null);
        String string14 = sharedPreferences3.getString("OTT_PROFILE_SYNC_GROUP_ID", null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        if (string9 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfile(string9);
        }
        if (string10 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifier(string10);
        }
        if (string11 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifierType(string11);
        }
        if (string12 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfileAuth(string12);
        }
        if (string13 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setTenantId(string13);
        }
        if (string14 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncGroupId(string14);
        }
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuilderNewInstance.build());
        if (string8 != null) {
            profileSyncParams = profileSyncParams.shouldCreateProfile(string8);
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4 = null;
        String string15 = sharedPreferences3.getString("OTT_SDK_API_VERSION", null);
        if (string15 != null) {
            profileSyncParams = profileSyncParams.setAPIVersion(string15);
        }
        if (string6 != null) {
            profileSyncParams = profileSyncParams.setOTRegionCode(string6);
        }
        if (string7 != null) {
            profileSyncParams = profileSyncParams.setOTCountryCode(string7);
        }
        OTSdkParams oTSdkParamsBuild = profileSyncParams.build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "getSDKParams(...)");
        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_BLOBLOCATION", ""));
        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_DOMAIN", ""));
        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_LANG_CODE", ""));
        com.onetrust.otpublishers.headless.cmp.h.j(contextRequireContext2);
        String string16 = contextRequireContext2.getString(R$string.ot_sdk_version_name);
        String oTSdkAPIVersion = oTSdkParamsBuild.getOTSdkAPIVersion();
        if (com.onetrust.otpublishers.headless.Internal.d.a(oTSdkAPIVersion) || string16.equals(oTSdkAPIVersion)) {
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("SDK api version not overridden, using SDK version = ", 4, string16, "NetworkRequestHandler");
        } else {
            OTLogger.a("OneTrust", 5, "API version has been overridden. This feature is for testing only. Do not go live with an overridden API version.");
            string16 = oTSdkAPIVersion;
        }
        Intrinsics.checkNotNullExpressionValue(string16, "getSDKVersion(...)");
        oTSdkParamsBuild.getOTCountryCode();
        oTSdkParamsBuild.getOTRegionCode();
        sharedPreferences2.getString("OT_CMP_OT_CONSENT_STR", "");
        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
        String string17 = sharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        if (string17 == null || string17.length() == 0) {
            sharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
        }
        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
        sharedPreferences2.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
        sharedPreferences2.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        OTProfileSyncParams otProfileSyncParams = oTSdkParamsBuild.getOtProfileSyncParams();
        if (otProfileSyncParams != null) {
            String syncProfileAuth = otProfileSyncParams.getSyncProfileAuth();
            if (syncProfileAuth != null && syncProfileAuth.length() != 0) {
                otProfileSyncParams.getSyncProfileAuth();
            }
            String identifier = otProfileSyncParams.getIdentifier();
            if (identifier != null && identifier.length() != 0) {
                otProfileSyncParams.getIdentifier();
            }
            String identifierType = otProfileSyncParams.getIdentifierType();
            if (identifierType != null && identifierType.length() != 0) {
                otProfileSyncParams.getIdentifierType();
            }
        }
        if (otProfileSyncParams == null || (syncProfile = otProfileSyncParams.getSyncProfile()) == null || syncProfile.length() == 0 || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
            OTLogger.a("NetworkRequestHandler", 4, "OT Profile Sync params not set, sending syncProfile false.");
        }
        String uCPurposeFlowEnabled = oTSdkParamsBuild.getUCPurposeFlowEnabled();
        if (uCPurposeFlowEnabled != null && uCPurposeFlowEnabled.length() > 0) {
            Boolean.parseBoolean(oTSdkParamsBuild.getUCPurposeFlowEnabled());
        }
        Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
        SharedPreferences sharedPreferences4 = contextRequireContext2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z8 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z8) {
            if (z8) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0);
                str2 = "OTT_DEFAULT_USER";
            } else {
                str2 = "OTT_DEFAULT_USER";
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, str2, 0);
            }
            str = "OT_ENABLE_MULTI_PROFILE";
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), str)) {
                String string18 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                str3 = "OTCMP";
                OTLogger.a(str3, 3, "activeprofileId = " + string18);
                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext2, sharedPreferences4, string18);
                gVar4 = null;
            }
            z4 = true;
            if (!com.onetrust.otpublishers.headless.cmp.h.a && z4) {
                sharedPreferences4 = aVar4;
            } else if (z4) {
                sharedPreferences4 = gVar4;
            }
            sharedPreferences4.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
            Intrinsics.checkNotNullParameter(str5, "disclosureUrl");
            Intrinsics.checkNotNullParameter(c0100h, "disclosureCallback");
            jSONObjectArr = new JSONObject[1];
            OTLogger.a(str3, 3, "IAB Vendor Disclosure API called ");
            callB = ((com.onetrust.otpublishers.headless.cmp.api.q) new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.cmp.api.q.class)).b(str5);
            if (callB != null) {
                callB.enqueue(new com.onetrust.otpublishers.headless.cmp.api.o(jSONObjectArr, c0100h));
            }
        }
        str = "OT_ENABLE_MULTI_PROFILE";
        str2 = "OTT_DEFAULT_USER";
        str3 = "OTCMP";
        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext2, str2, 0)).b(), str)) {
            gVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z4 = true;
        } else {
            gVar4 = null;
            z4 = false;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (z4) {
                sharedPreferences4 = gVar4;
            }
        } else if (z4) {
            sharedPreferences4 = gVar4;
        }
        sharedPreferences4.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
        Intrinsics.checkNotNullParameter(str5, "disclosureUrl");
        Intrinsics.checkNotNullParameter(c0100h, "disclosureCallback");
        jSONObjectArr = new JSONObject[1];
        OTLogger.a(str3, 3, "IAB Vendor Disclosure API called ");
        callB = ((com.onetrust.otpublishers.headless.cmp.api.q) new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.cmp.api.q.class)).b(str5);
        if (callB != null) {
            callB.enqueue(new com.onetrust.otpublishers.headless.cmp.api.o(jSONObjectArr, c0100h));
        }
    }

    public static final void b(ViewOnClickListenerC0101i viewOnClickListenerC0101i, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0101i, "this$0");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
        String str = viewOnClickListenerC0101i.O;
        if (str == null) {
            str = "";
        }
        bVar.b = str;
        CompoundButton compoundButton = viewOnClickListenerC0101i.C;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            compoundButton = null;
        }
        bVar.c = compoundButton.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = viewOnClickListenerC0101i.a0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static final void a(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.DialogInterface, java.lang.Object] */
    public static final void a(final ViewOnClickListenerC0101i viewOnClickListenerC0101i, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0101i, "this$0");
        Intrinsics.checkNotNull((Object) dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        viewOnClickListenerC0101i.w = (BottomSheetDialog) dialogInterface;
        ?? r0 = 0;
        if (viewOnClickListenerC0101i.Z != null) {
            FragmentActivity activity = viewOnClickListenerC0101i.getActivity();
            BottomSheetDialog bottomSheetDialog = viewOnClickListenerC0101i.w;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        }
        BottomSheetDialog bottomSheetDialog2 = viewOnClickListenerC0101i.w;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setCancelable(false);
        JSONObject jSONObject = viewOnClickListenerC0101i.A;
        if (jSONObject != null) {
            AppCompatDialog appCompatDialog = viewOnClickListenerC0101i.w;
            if (appCompatDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                appCompatDialog = null;
            }
            appCompatDialog.setTitle(jSONObject.optString("name"));
        }
        BottomSheetDialog bottomSheetDialog3 = viewOnClickListenerC0101i.w;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            r0 = bottomSheetDialog3;
        }
        r0.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return ViewOnClickListenerC0101i.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void b() {
        JSONObject jSONObject = this.A;
        if (jSONObject == null) {
            return;
        }
        try {
            int i = jSONObject.getInt("consentStatus");
            JSONObject jSONObject2 = this.A;
            SwitchCompat switchCompat = null;
            Integer numValueOf = jSONObject2 != null ? Integer.valueOf(jSONObject2.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) : null;
            if (i == 1) {
                SwitchCompat switchCompat2 = this.B;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat2 = null;
                }
                switchCompat2.setChecked(true);
                if (this.Z != null) {
                    Context contextRequireContext = requireContext();
                    SwitchCompat switchCompat3 = this.B;
                    if (switchCompat3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                        switchCompat3 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat3, this.V, this.T);
                }
            } else if (i == 0) {
                SwitchCompat switchCompat4 = this.B;
                if (switchCompat4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat4 = null;
                }
                switchCompat4.setChecked(false);
                if (this.Z != null) {
                    Context contextRequireContext2 = requireContext();
                    SwitchCompat switchCompat5 = this.B;
                    if (switchCompat5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                        switchCompat5 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat5, this.V, this.U);
                }
            } else {
                View view = this.B;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    view = null;
                }
                view.setVisibility(8);
                TextView textView = this.n;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                    textView = null;
                }
                textView.setVisibility(8);
                View view2 = this.Q;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consentView");
                    view2 = null;
                }
                view2.setVisibility(8);
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                SwitchCompat switchCompat6 = this.C;
                if (switchCompat6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    switchCompat6 = null;
                }
                switchCompat6.setChecked(true);
                if (this.Z != null) {
                    Context contextRequireContext3 = requireContext();
                    SwitchCompat switchCompat7 = this.C;
                    if (switchCompat7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    } else {
                        switchCompat = switchCompat7;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext3, switchCompat, this.V, this.T);
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                SwitchCompat switchCompat8 = this.C;
                if (switchCompat8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    switchCompat8 = null;
                }
                switchCompat8.setChecked(false);
                if (this.Z != null) {
                    Context contextRequireContext4 = requireContext();
                    SwitchCompat switchCompat9 = this.C;
                    if (switchCompat9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                    } else {
                        switchCompat = switchCompat9;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext4, switchCompat, this.V, this.U);
                    return;
                }
                return;
            }
            View view3 = this.C;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                view3 = null;
            }
            view3.setVisibility(8);
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntSwitchTitle");
                textView2 = null;
            }
            textView2.setVisibility(8);
            SwitchCompat switchCompat10 = this.R;
            if (switchCompat10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
            } else {
                switchCompat = switchCompat10;
            }
            switchCompat.setVisibility(8);
        } catch (Exception e) {
            OTLogger.c("VendorDetail", "error while setting toggle values" + e.getMessage());
        }
    }

    public static final boolean a(ViewOnClickListenerC0101i viewOnClickListenerC0101i, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0101i, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        viewOnClickListenerC0101i.dismiss();
        L l = viewOnClickListenerC0101i.P;
        if (l == null) {
            return false;
        }
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) l.a.b.getValue()).h();
        return false;
    }

    public final void a() {
        TextView textView = this.d;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView = null;
        }
        textView.setOnClickListener(this);
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView2 = null;
        }
        textView2.setOnClickListener(this);
        ImageView imageView = this.x;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar = this.W;
        this.V = zVar != null ? zVar.d : null;
        this.T = zVar != null ? zVar.b : null;
        this.U = zVar != null ? zVar.c : null;
        CompoundButton compoundButton = this.B;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton = null;
        }
        compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                ViewOnClickListenerC0101i.a(this.f$0, compoundButton2, z);
            }
        });
        CompoundButton compoundButton2 = this.C;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            compoundButton2 = null;
        }
        compoundButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                ViewOnClickListenerC0101i.b(this.f$0, compoundButton3, z);
            }
        });
        View view2 = this.B;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewOnClickListenerC0101i.a(this.f$0, view3);
            }
        });
        View view3 = this.C;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.i$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewOnClickListenerC0101i.b(this.f$0, view4);
            }
        });
    }

    public static final void a(ViewOnClickListenerC0101i viewOnClickListenerC0101i, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0101i, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnClickListenerC0101i.z;
        if (oTPublishersHeadlessSDK != null) {
            String str = viewOnClickListenerC0101i.O;
            if (str == null) {
                str = "";
            }
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.IAB, str, z);
        }
        SwitchCompat switchCompat = null;
        if (z) {
            if (viewOnClickListenerC0101i.Z != null) {
                Context contextRequireContext = viewOnClickListenerC0101i.requireContext();
                SwitchCompat switchCompat2 = viewOnClickListenerC0101i.B;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                } else {
                    switchCompat = switchCompat2;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, switchCompat, viewOnClickListenerC0101i.V, viewOnClickListenerC0101i.T);
                return;
            }
            return;
        }
        if (viewOnClickListenerC0101i.Z != null) {
            Context contextRequireContext2 = viewOnClickListenerC0101i.requireContext();
            SwitchCompat switchCompat3 = viewOnClickListenerC0101i.B;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            } else {
                switchCompat = switchCompat3;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext2, switchCompat, viewOnClickListenerC0101i.V, viewOnClickListenerC0101i.U);
        }
    }

    public static final void a(ViewOnClickListenerC0101i viewOnClickListenerC0101i, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0101i, "this$0");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        String str = viewOnClickListenerC0101i.O;
        if (str == null) {
            str = "";
        }
        bVar.b = str;
        CompoundButton compoundButton = viewOnClickListenerC0101i.B;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton = null;
        }
        bVar.c = compoundButton.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = viewOnClickListenerC0101i.a0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.e = OTVendorListMode.IAB;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = viewOnClickListenerC0101i.a0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.c0;
        if (kVar == null || !kVar.A()) {
            return;
        }
        TextView textView = this.h;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
            textView = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.c0;
        textView.setText(kVar2 != null ? kVar2.d() : null);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
            textView3 = null;
        }
        ViewCompat.setAccessibilityHeading(textView3, true);
        if (jSONObject == null || !jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.a(jSONObject.getString("stdRetention"))) {
            return;
        }
        String string = jSONObject.getString("stdRetention");
        if (com.onetrust.otpublishers.headless.Internal.d.a(string)) {
            return;
        }
        Intrinsics.checkNotNull(string);
        if (Integer.parseInt(string) >= 0) {
            TextView textView4 = this.i;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
                textView4 = null;
            }
            textView4.setVisibility(0);
            TextView textView5 = this.h;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
                textView5 = null;
            }
            textView5.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar3 = this.c0;
            String strE = kVar3 != null ? kVar3.e() : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar4 = this.c0;
            String str = strE + " (" + string + " " + (kVar4 != null ? kVar4.n() : null) + ")";
            TextView textView6 = this.i;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
            } else {
                textView2 = textView6;
            }
            textView2.setText(str);
        }
    }
}
