package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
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
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.UI.adapter.o;
import com.onetrust.otpublishers.headless.UI.fragment.K;
import com.onetrust.otpublishers.headless.cmp.g;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/c;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class c extends BottomSheetDialogFragment implements View.OnClickListener {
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
    public K P;
    public View Q;
    public View R;
    public String S;
    public String T;
    public String U;
    public String V;
    public z W;
    public OTConfiguration X;
    public s Y;
    public n Z;
    public String a;
    public com.onetrust.otpublishers.headless.Internal.Event.a a0;
    public String b;
    public TextView b0;
    public TextView c;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.c c0;
    public TextView d;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a d0;
    public TextView e;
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

    public final void a(TextView textView, C c) {
        Typeface otTypeFaceMap;
        textView.setText(c.e);
        String str = c.c;
        if (str != null && str.length() != 0) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.X;
        String str2 = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int iA = i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                l.a(textView, iA);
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
        n.a(textView, c.b);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R.id.vendor_detail_back) {
            dismiss();
            K k = this.P;
            if (k != null) {
                ((com.onetrust.otpublishers.headless.UI.viewmodel.c) k.a.b.getValue()).h();
                return;
            }
            return;
        }
        if (id == R.id.VD_vendors_privacy_notice) {
            String str2 = this.a;
            if (str2 != null) {
                com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str2);
                return;
            }
            return;
        }
        if (id != R.id.VD_vendors_li_privacy_notice || (str = this.b) == null) {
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
            n.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.z == null && getActivity() != null) {
            this.z = new OTPublishersHeadlessSDK(requireActivity());
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                c.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.y = getContext();
        int iA = n.a(requireContext(), this.X);
        y yVar = new y(iA, requireContext());
        this.Y = yVar.b();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarA = yVar.a(iA, requireContext());
        this.c0 = cVarA;
        if (cVarA == null) {
            return null;
        }
        this.W = cVarA.y();
        View viewA = n.a(requireContext(), layoutInflater, viewGroup, R.layout.ot_vendors_details_fragment);
        Intrinsics.checkNotNullExpressionValue(viewA, "getOTView(...)");
        View viewFindViewById = viewA.findViewById(R.id.VD_vendor_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewA.findViewById(R.id.VD_vendors_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewA.findViewById(R.id.VD_vendors_li_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.e = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewA.findViewById(R.id.vendor_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.K = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewA.findViewById(R.id.vendor_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.L = (RelativeLayout) viewFindViewById5;
        View viewFindViewById6 = viewA.findViewById(R.id.VD_page_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        View viewFindViewById7 = viewA.findViewById(R.id.vendor_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.x = (ImageView) viewFindViewById7;
        SwitchCompat switchCompatFindViewById = viewA.findViewById(R.id.VD_consent_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.B = switchCompatFindViewById;
        SwitchCompat switchCompatFindViewById2 = viewA.findViewById(R.id.VD_LI_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById2, "findViewById(...)");
        this.C = switchCompatFindViewById2;
        View viewFindViewById8 = viewA.findViewById(R.id.vd_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.M = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = viewA.findViewById(R.id.VD_consent_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.n = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewA.findViewById(R.id.VD_LISwitch_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.o = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewA.findViewById(R.id.name_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.Q = viewFindViewById11;
        View viewFindViewById12 = viewA.findViewById(R.id.consent_title_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.R = viewFindViewById12;
        RecyclerView recyclerViewFindViewById = viewA.findViewById(R.id.vd_purpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.D = recyclerViewFindViewById;
        RecyclerView recyclerViewFindViewById2 = viewA.findViewById(R.id.vd_declaration_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById2, "findViewById(...)");
        this.E = recyclerViewFindViewById2;
        RecyclerView recyclerViewFindViewById3 = viewA.findViewById(R.id.vd_liPurpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById3, "findViewById(...)");
        this.F = recyclerViewFindViewById3;
        RecyclerView recyclerViewFindViewById4 = viewA.findViewById(R.id.vd_feature_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById4, "findViewById(...)");
        this.G = recyclerViewFindViewById4;
        RecyclerView recyclerViewFindViewById5 = viewA.findViewById(R.id.vd_spFeature_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById5, "findViewById(...)");
        this.H = recyclerViewFindViewById5;
        RecyclerView recyclerViewFindViewById6 = viewA.findViewById(R.id.vd_SpPurpose_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById6, "findViewById(...)");
        this.I = recyclerViewFindViewById6;
        View viewFindViewById13 = viewA.findViewById(R.id.VD_purpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.f = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewA.findViewById(R.id.VD_declaration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.g = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewA.findViewById(R.id.VD_retention_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.h = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewA.findViewById(R.id.VD_standard_retention_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.i = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewA.findViewById(R.id.VD_LIPurpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.j = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewA.findViewById(R.id.VD_Feature_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.k = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewA.findViewById(R.id.VD_SpFeature_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.m = (TextView) viewFindViewById19;
        View viewFindViewById20 = viewA.findViewById(R.id.VD_SpPurpose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.l = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewA.findViewById(R.id.VD_lifespan_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.p = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewA.findViewById(R.id.VD_lifespan_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.q = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewA.findViewById(R.id.VD_lifespan_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.r = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewA.findViewById(R.id.disclosure_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.v = (RelativeLayout) viewFindViewById24;
        View viewFindViewById25 = viewA.findViewById(R.id.VD_disclosure_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.s = (TextView) viewFindViewById25;
        RecyclerView recyclerViewFindViewById7 = viewA.findViewById(R.id.VD_disclosure_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById7, "findViewById(...)");
        this.J = recyclerViewFindViewById7;
        View viewFindViewById26 = viewA.findViewById(R.id.scrollable_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.N = (LinearLayout) viewFindViewById26;
        View viewFindViewById27 = viewA.findViewById(R.id.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.b0 = (TextView) viewFindViewById27;
        View viewFindViewById28 = viewA.findViewById(R.id.VD_domain_used_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.t = (TextView) viewFindViewById28;
        RecyclerView recyclerViewFindViewById8 = viewA.findViewById(R.id.VD_domains_rv);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById8, "findViewById(...)");
        this.u = recyclerViewFindViewById8;
        com.onetrust.otpublishers.headless.cmp.ui.a.a("VendorDetail", cVarA.x(), viewA);
        this.Z = new n();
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

    public static final void b(c cVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.z;
        if (oTPublishersHeadlessSDK != null) {
            String str = cVar.O;
            if (str == null) {
                str = "";
            }
            oTPublishersHeadlessSDK.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
        }
        SwitchCompat switchCompat = null;
        if (z) {
            if (cVar.Z != null) {
                Context contextRequireContext = cVar.requireContext();
                SwitchCompat switchCompat2 = cVar.C;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
                } else {
                    switchCompat = switchCompat2;
                }
                n.a(contextRequireContext, switchCompat, cVar.V, cVar.T);
                return;
            }
            return;
        }
        if (cVar.Z != null) {
            Context contextRequireContext2 = cVar.requireContext();
            SwitchCompat switchCompat3 = cVar.C;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            } else {
                switchCompat = switchCompat3;
            }
            n.a(contextRequireContext2, switchCompat, cVar.V, cVar.U);
        }
    }

    /* JADX WARN: Code duplicated, block: B:324:0x051a  */
    /* JADX WARN: Code duplicated, block: B:326:0x051e  */
    /* JADX WARN: Code duplicated, block: B:327:0x0525  */
    /* JADX WARN: Code duplicated, block: B:330:0x0537  */
    /* JADX WARN: Code duplicated, block: B:331:0x0543  */
    /* JADX WARN: Code duplicated, block: B:360:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:362:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:363:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:366:0x0600  */
    /* JADX WARN: Code duplicated, block: B:367:0x060b  */
    /* JADX WARN: Code duplicated, block: B:440:0x075a  */
    /* JADX WARN: Code duplicated, block: B:442:0x075e  */
    /* JADX WARN: Code duplicated, block: B:443:0x0765  */
    /* JADX WARN: Code duplicated, block: B:446:0x0777  */
    /* JADX WARN: Code duplicated, block: B:447:0x0783  */
    public final void c() throws JSONException {
        JSONObject vendorDetails;
        String strOptString;
        String strOptString2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        h hVar3;
        String syncProfile;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar;
        j jVar;
        u uVar;
        u uVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar;
        C c;
        C c2;
        u uVar3;
        C c3;
        String str;
        z zVar = this.W;
        if (zVar != null) {
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView = null;
            }
            C c4 = zVar.e;
            Intrinsics.checkNotNullExpressionValue(c4, "getTitleTextProperty(...)");
            a(textView, c4);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = this.d0;
            if (aVar4 != null && (uVar3 = aVar4.k) != null && (c3 = uVar3.I) != null && (str = c3.c) != null) {
                Intrinsics.checkNotNull(str);
                if (str.length() > 0) {
                    TextView textView2 = this.c;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                        textView2 = null;
                    }
                    textView2.setTextColor(Color.parseColor(str));
                }
            }
            TextView textView3 = this.n;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                textView3 = null;
            }
            C c5 = zVar.h;
            Intrinsics.checkNotNullExpressionValue(c5, "getConsentTitleTextProperty(...)");
            a(textView3, c5);
            TextView textView4 = this.o;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legIntSwitchTitle");
                textView4 = null;
            }
            C c6 = zVar.i;
            Intrinsics.checkNotNullExpressionValue(c6, "getLegitInterestTitleTextProperty(...)");
            a(textView4, c6);
            C c7 = zVar.j.a;
            Intrinsics.checkNotNullExpressionValue(c7, "getLinkTextProperty(...)");
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView5 = null;
            }
            a(textView5, c7);
            TextView textView6 = this.e;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                textView6 = null;
            }
            a(textView6, c7);
            C c8 = zVar.f;
            Intrinsics.checkNotNullExpressionValue(c8, "getDetailsSummaryTitleTextProperty(...)");
            TextView textView7 = this.f;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                textView7 = null;
            }
            a(textView7, c8);
            TextView textView8 = this.g;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView8 = null;
            }
            a(textView8, c8);
            TextView textView9 = this.h;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
                textView9 = null;
            }
            a(textView9, c8);
            TextView textView10 = this.j;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                textView10 = null;
            }
            a(textView10, c8);
            TextView textView11 = this.l;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                textView11 = null;
            }
            a(textView11, c8);
            TextView textView12 = this.m;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                textView12 = null;
            }
            a(textView12, c8);
            TextView textView13 = this.k;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                textView13 = null;
            }
            a(textView13, c8);
            TextView textView14 = this.p;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanLabel");
                textView14 = null;
            }
            a(textView14, c8);
            TextView textView15 = this.s;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                textView15 = null;
            }
            a(textView15, c8);
            TextView textView16 = this.t;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("domainUsedTitle");
                textView16 = null;
            }
            a(textView16, c8);
            C c9 = zVar.g;
            Intrinsics.checkNotNullExpressionValue(c9, "getDetailsSummaryDescriptionTextProperty(...)");
            TextView textView17 = this.q;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanValue");
                textView17 = null;
            }
            a(textView17, c9);
            TextView textView18 = this.r;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                textView18 = null;
            }
            a(textView18, c9);
            TextView textView19 = this.i;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
                textView19 = null;
            }
            a(textView19, c9);
            String str2 = zVar.a;
            String str3 = zVar.l.a;
            Intrinsics.checkNotNullExpressionValue(str3, "getColor(...)");
            s sVar = this.Y;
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
            if (str2 != null && str2.length() != 0) {
                RelativeLayout relativeLayout = this.L;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailContent");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(Color.parseColor(str2));
                RelativeLayout relativeLayout2 = this.K;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailHeader");
                    relativeLayout2 = null;
                }
                relativeLayout2.setBackgroundColor(Color.parseColor(str2));
                LinearLayout linearLayout = this.N;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollablePurposes");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(Color.parseColor(str2));
                LinearLayout linearLayout2 = this.M;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                    linearLayout2 = null;
                }
                linearLayout2.setBackgroundColor(Color.parseColor(str2));
            }
            if (str3 != null && str3.length() != 0) {
                ImageView imageView = this.x;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
                    imageView = null;
                }
                imageView.setColorFilter(Color.parseColor(str3), PorterDuff.Mode.SRC_IN);
            }
        }
        z zVar2 = this.W;
        String str4 = (zVar2 == null || (c2 = zVar2.h) == null) ? null : c2.e;
        SwitchCompat switchCompat = this.B;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            switchCompat = null;
        }
        switchCompat.setContentDescription(str4);
        z zVar3 = this.W;
        String str5 = (zVar3 == null || (c = zVar3.i) == null) ? null : c.e;
        SwitchCompat switchCompat2 = this.C;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            switchCompat2 = null;
        }
        switchCompat2.setContentDescription(str5);
        TextView textView28 = this.d;
        if (textView28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView28 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c0;
        textView28.setText(cVar2 != null ? cVar2.c : null);
        TextView textView29 = this.e;
        if (textView29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView29 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c0;
        textView29.setText(cVar3 != null ? cVar3.d : null);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = this.d0;
        String strA = (aVar5 == null || (uVar2 = aVar5.k) == null || (lVar = uVar2.S) == null) ? null : lVar.a();
        TextView textView30 = this.d;
        if (textView30 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView30 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView30, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(strA));
        TextView textView31 = this.e;
        if (textView31 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
            textView31 = null;
        }
        ViewCompat.setAccessibilityDelegate(textView31, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c(strA));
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = this.d0;
            textView34.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(string, (aVar6 == null || (uVar = aVar6.k) == null) ? null : uVar.d0));
        }
        ImageView imageView2 = this.x;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
            imageView2 = null;
        }
        z zVar4 = this.W;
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
                JSONObject jSONObject = this.A;
                JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("dataRetention") : null;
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
                if (string3 != null && string3.length() != 0 && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(requireContext())) {
                    Context contextRequireContext = requireContext();
                    LinearLayout linearLayout3 = this.M;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout3 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext, string3, linearLayout3, R.id.VD_consent_switch);
                    Context contextRequireContext2 = requireContext();
                    LinearLayout linearLayout4 = this.M;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout4 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(contextRequireContext2, string3, linearLayout4, R.id.VD_LI_switch);
                }
                JSONObject jSONObject2 = this.A;
                JSONObject jSONObjectOptJSONObject2 = jSONObject2 != null ? jSONObject2.optJSONObject("urls") : null;
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2) || jSONObjectOptJSONObject2 == null) {
                    strOptString = "";
                } else {
                    strOptString = jSONObjectOptJSONObject2.optString("privacy");
                    Intrinsics.checkNotNull(strOptString);
                }
                this.a = strOptString;
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    TextView textView37 = this.d;
                    if (textView37 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                        textView37 = null;
                    }
                    textView37.setVisibility(8);
                }
                JSONObject jSONObject3 = this.A;
                JSONObject jSONObjectOptJSONObject3 = jSONObject3 != null ? jSONObject3.optJSONObject("urls") : null;
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3) || jSONObjectOptJSONObject3 == null) {
                    strOptString2 = "";
                } else {
                    strOptString2 = jSONObjectOptJSONObject3.optString("legIntClaim");
                    Intrinsics.checkNotNull(strOptString2);
                }
                this.b = strOptString2;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    TextView textView38 = this.e;
                    if (textView38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liPolicyURLTextView");
                        textView38 = null;
                    }
                    textView38.setVisibility(0);
                }
                TextView textView39 = this.p;
                if (textView39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanLabel");
                    textView39 = null;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.c0;
                String str6 = String.format("%s:", Arrays.copyOf(new Object[]{cVar4 != null ? cVar4.j : null}, 1));
                Intrinsics.checkNotNullExpressionValue(str6, "format(format, *args)");
                textView39.setText(str6);
                TextView textView40 = this.r;
                if (textView40 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                    textView40 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.c0;
                textView40.setText(cVar5 != null ? cVar5.p : null);
                TextView textView41 = this.r;
                if (textView41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanDesc");
                    textView41 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = this.c0;
                textView41.setText(cVar6 != null ? cVar6.p : null);
                JSONObject jSONObject4 = this.A;
                if (jSONObject4 != null && (cVar = this.c0) != null) {
                    TextView textView42 = this.q;
                    if (textView42 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cookieLifespanValue");
                        textView42 = null;
                    }
                    textView42.setText(g.a(jSONObject4.optLong("cookieMaxAgeSeconds"), cVar));
                }
                JSONObject jSONObject5 = this.A;
                if (jSONObject5 == null || !jSONObject5.has("deviceStorageDisclosureUrl")) {
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                    RelativeLayout relativeLayout3 = this.v;
                    if (relativeLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLyt");
                        relativeLayout3 = null;
                    }
                    relativeLayout3.setVisibility(8);
                } else {
                    TextView textView43 = this.s;
                    if (textView43 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                        textView43 = null;
                    }
                    textView43.setVisibility(8);
                    TextView textView44 = this.s;
                    if (textView44 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                        textView44 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar7 = this.c0;
                    String str7 = String.format("%s:", Arrays.copyOf(new Object[]{cVar7 != null ? cVar7.o : null}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(format, *args)");
                    textView44.setText(str7);
                    TextView textView45 = this.s;
                    if (textView45 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disclosureLabel");
                        textView45 = null;
                    }
                    ViewCompat.setAccessibilityHeading(textView45, true);
                    JSONObject jSONObject6 = this.A;
                    String string4 = jSONObject6 != null ? jSONObject6.getString("deviceStorageDisclosureUrl") : null;
                    Context contextRequireContext3 = requireContext();
                    SharedPreferences sharedPreferences = contextRequireContext3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z4 = g.a;
                    if (z4) {
                        if (C0158h.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string5 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext3, sharedPreferences, string5);
                            z = true;
                        } else {
                            if (g.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar = new h(contextRequireContext3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z = true;
                                aVar = null;
                            } else {
                                z = false;
                                aVar = null;
                            }
                        }
                        hVar = null;
                    } else {
                        if (g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new h(contextRequireContext3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z = true;
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            hVar = null;
                        }
                    }
                    if (g.a && z) {
                        sharedPreferences = aVar;
                    } else if (z) {
                        sharedPreferences = hVar;
                    }
                    String string6 = sharedPreferences.getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
                    JSONObject jSONObject7 = new JSONObject();
                    if (string6 != null && string6.length() != 0) {
                        jSONObject7 = new JSONObject(string6);
                    }
                    JSONObject jSONObject8 = new JSONObject();
                    if (jSONObject7.has("purposes")) {
                        jSONObject8 = jSONObject7.getJSONObject("purposes");
                        Intrinsics.checkNotNullExpressionValue(jSONObject8, "getJSONObject(...)");
                    }
                    if (string4 != null && string4.length() != 0) {
                        b bVar = new b(this, jSONObject8);
                        Context contextRequireContext4 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(contextRequireContext4, "requestContext");
                        SharedPreferences sharedPreferences2 = contextRequireContext4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        boolean z5 = g.a;
                        if (!z5) {
                            if (g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new h(contextRequireContext4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z2 = true;
                            } else {
                                z2 = false;
                                hVar2 = null;
                            }
                            aVar2 = null;
                        } else if (C0158h.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext4, sharedPreferences2, string7);
                            z2 = true;
                            hVar2 = null;
                        } else {
                            if (g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new h(contextRequireContext4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z2 = true;
                            } else {
                                z2 = false;
                                hVar2 = null;
                            }
                            aVar2 = null;
                        }
                        if (g.a && z2) {
                            sharedPreferences2 = aVar2;
                        } else if (z2) {
                            sharedPreferences2 = hVar2;
                        }
                        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                        OTSdkParams oTSdkParamsD = com.onetrust.otpublishers.headless.Internal.d.d(contextRequireContext4);
                        Intrinsics.checkNotNullExpressionValue(oTSdkParamsD, "getSDKParams(...)");
                        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_BLOBLOCATION", ""));
                        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_DOMAIN", ""));
                        Intrinsics.checkNotNull(sharedPreferences2.getString("OTT_LANG_CODE", ""));
                        g.j(contextRequireContext4);
                        Intrinsics.checkNotNullExpressionValue(com.onetrust.otpublishers.headless.Internal.Network.c.a(contextRequireContext4.getString(R.string.ot_sdk_version_name), oTSdkParamsD), "getSDKVersion(...)");
                        String oTCountryCode = oTSdkParamsD.getOTCountryCode();
                        if (oTCountryCode != null) {
                            oTCountryCode.length();
                        }
                        String oTRegionCode = oTSdkParamsD.getOTRegionCode();
                        if (oTRegionCode != null) {
                            oTRegionCode.length();
                        }
                        String string8 = sharedPreferences2.getString("OT_CMP_OT_CONSENT_STR", "");
                        if (string8 != null) {
                            string8.length();
                        }
                        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                        String string9 = sharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                        if (string9 == null || string9.length() == 0) {
                            string9 = sharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                        }
                        if (string9 != null) {
                            string9.length();
                        }
                        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                        String string10 = sharedPreferences2.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
                        if (string10 != null) {
                            string10.length();
                        }
                        Intrinsics.checkNotNullParameter(sharedPreferences2, "sharedPreferences");
                        String string11 = sharedPreferences2.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
                        if (string11 != null) {
                            string11.length();
                        }
                        OTProfileSyncParams otProfileSyncParams = oTSdkParamsD.getOtProfileSyncParams();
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
                        String uCPurposeFlowEnabled = oTSdkParamsD.getUCPurposeFlowEnabled();
                        if (uCPurposeFlowEnabled != null && uCPurposeFlowEnabled.length() > 0) {
                            Boolean.parseBoolean(oTSdkParamsD.getUCPurposeFlowEnabled());
                        }
                        Intrinsics.checkNotNullParameter(contextRequireContext4, "context");
                        SharedPreferences sharedPreferences3 = contextRequireContext4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        boolean z6 = g.a;
                        if (z6) {
                            if (C0158h.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string12 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext4, sharedPreferences3, string12);
                                z3 = true;
                            } else {
                                if (g.a) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new h(contextRequireContext4, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z3 = true;
                                    aVar3 = null;
                                } else {
                                    z3 = false;
                                    aVar3 = null;
                                }
                            }
                            hVar3 = null;
                        } else {
                            if (g.a) {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext4, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new h(contextRequireContext4, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z3 = true;
                                aVar3 = null;
                            } else {
                                z3 = false;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        }
                        if (g.a && z3) {
                            sharedPreferences3 = aVar3;
                        } else if (z3) {
                            sharedPreferences3 = hVar3;
                        }
                        sharedPreferences3.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
                        Intrinsics.checkNotNullParameter(string4, "disclosureUrl");
                        Intrinsics.checkNotNullParameter(bVar, "disclosureCallback");
                        OTLogger.a("OTCMP", 3, "IAB Vendor Disclosure API called ");
                        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(string4).enqueue(new com.onetrust.otpublishers.headless.cmp.api.n(new JSONObject[1], bVar));
                    }
                    a(jSONObjectOptJSONObject);
                    b(jSONObjectOptJSONObject);
                }
                jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                a(jSONObjectOptJSONObject);
                b(jSONObjectOptJSONObject);
            }
        }
        TextView textView46 = this.b0;
        if (textView46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
            textView46 = null;
        }
        OTConfiguration oTConfiguration = this.X;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = this.d0;
        com.onetrust.otpublishers.headless.cmp.ui.a.a(textView46, oTConfiguration, aVar7 != null ? aVar7.k : null);
    }

    public static final void b(c cVar, View view) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(16);
        String str = cVar.O;
        if (str == null) {
            str = "";
        }
        bVar.b = str;
        CompoundButton compoundButton = cVar.C;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            compoundButton = null;
        }
        bVar.c = compoundButton.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = cVar.a0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public static final void a(final c cVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        cVar.w = (BottomSheetDialog) dialogInterface;
        Dialog dialog = null;
        if (cVar.Z != null) {
            FragmentActivity activity = cVar.getActivity();
            BottomSheetDialog bottomSheetDialog = cVar.w;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            n.a(activity, bottomSheetDialog);
        }
        BottomSheetDialog bottomSheetDialog2 = cVar.w;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setCancelable(false);
        JSONObject jSONObject = cVar.A;
        if (jSONObject != null) {
            Dialog dialog2 = cVar.w;
            if (dialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                dialog2 = null;
            }
            dialog2.setTitle(jSONObject.optString("name"));
        }
        Dialog dialog3 = cVar.w;
        if (dialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            dialog = dialog3;
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return c.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public final void b(JSONObject jSONObject) throws JSONException {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.c0;
        if (cVar == null || !cVar.A()) {
            return;
        }
        TextView textView = this.h;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
            textView = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c0;
        textView.setText(cVar2 != null ? cVar2.d() : null);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retentionTitle");
            textView3 = null;
        }
        ViewCompat.setAccessibilityHeading(textView3, true);
        if (jSONObject == null || !jSONObject.has("stdRetention") || com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.getString("stdRetention"))) {
            return;
        }
        String string = jSONObject.getString("stdRetention");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c0;
            String strE = cVar3 != null ? cVar3.e() : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.c0;
            String str = strE + " (" + string + " " + (cVar4 != null ? cVar4.n() : null) + ")";
            TextView textView6 = this.i;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standardRetentionDetail");
            } else {
                textView2 = textView6;
            }
            textView2.setText(str);
        }
    }

    public static final boolean a(c cVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (keyEvent.getAction() != 1 || i != 4) {
            return false;
        }
        cVar.dismiss();
        K k = cVar.P;
        if (k == null) {
            return false;
        }
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) k.a.b.getValue()).h();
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
        z zVar = this.W;
        this.V = zVar != null ? zVar.d : null;
        this.T = zVar != null ? zVar.b : null;
        this.U = zVar != null ? zVar.c : null;
        CompoundButton compoundButton = this.B;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton = null;
        }
        compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                c.a(this.f$0, compoundButton2, z);
            }
        });
        CompoundButton compoundButton2 = this.C;
        if (compoundButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
            compoundButton2 = null;
        }
        compoundButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton3, boolean z) {
                c.b(this.f$0, compoundButton3, z);
            }
        });
        View view2 = this.B;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                c.a(this.f$0, view3);
            }
        });
        View view3 = this.C;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdLIToggle");
        } else {
            view = view3;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                c.b(this.f$0, view4);
            }
        });
    }

    public final void b() {
        JSONObject jSONObject = this.A;
        if (jSONObject == null) {
            return;
        }
        try {
            Integer numValueOf = Integer.valueOf(jSONObject.getInt("consentStatus"));
            JSONObject jSONObject2 = this.A;
            SwitchCompat switchCompat = null;
            Integer numValueOf2 = jSONObject2 != null ? Integer.valueOf(jSONObject2.getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) : null;
            if (numValueOf.intValue() == 1) {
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
                    n.a(contextRequireContext, switchCompat3, this.V, this.T);
                }
            } else if (numValueOf.intValue() == 0) {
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
                    n.a(contextRequireContext2, switchCompat5, this.V, this.U);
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
            if (numValueOf2 != null && numValueOf2.intValue() == 1) {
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
                    n.a(contextRequireContext3, switchCompat, this.V, this.T);
                    return;
                }
                return;
            }
            if (numValueOf2 != null && numValueOf2.intValue() == 0) {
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
                    n.a(contextRequireContext4, switchCompat, this.V, this.U);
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

    public static final void a(c cVar, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = cVar.z;
        if (oTPublishersHeadlessSDK != null) {
            String str = cVar.O;
            if (str == null) {
                str = "";
            }
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.IAB, str, z);
        }
        SwitchCompat switchCompat = null;
        if (z) {
            if (cVar.Z != null) {
                Context contextRequireContext = cVar.requireContext();
                SwitchCompat switchCompat2 = cVar.B;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                } else {
                    switchCompat = switchCompat2;
                }
                n.a(contextRequireContext, switchCompat, cVar.V, cVar.T);
                return;
            }
            return;
        }
        if (cVar.Z != null) {
            Context contextRequireContext2 = cVar.requireContext();
            SwitchCompat switchCompat3 = cVar.B;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            } else {
                switchCompat = switchCompat3;
            }
            n.a(contextRequireContext2, switchCompat, cVar.V, cVar.U);
        }
    }

    public static final void a(c cVar, View view) {
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
        String str = cVar.O;
        if (str == null) {
            str = "";
        }
        bVar.b = str;
        CompoundButton compoundButton = cVar.B;
        if (compoundButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton = null;
        }
        bVar.c = compoundButton.isChecked() ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = cVar.a0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.e = OTVendorListMode.IAB;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = cVar.a0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:217:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    public final void a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject2;
        JSONArray jSONArray3;
        String str;
        String str2;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        String str3;
        JSONArray jSONArray6;
        JSONArray jSONArray7;
        String str4;
        JSONArray jSONArray8;
        JSONArray jSONArray9;
        String str5;
        JSONArray jSONArray10;
        JSONObject jSONObject3;
        JSONArray jSONArray11;
        String str6;
        String str7;
        JSONArray jSONArray12;
        C c;
        z zVar = this.W;
        RecyclerView recyclerView = null;
        String str8 = (zVar == null || (c = zVar.g) == null) ? null : c.c;
        this.S = str8;
        if (str8 == null || str8.length() == 0) {
            str8 = null;
        }
        String str9 = str8 == null ? "#000000" : str8;
        JSONObject jSONObject4 = this.A;
        boolean z = true;
        if (((jSONObject4 == null || (jSONArray12 = jSONObject4.getJSONArray("purposes")) == null) ? 0 : jSONArray12.length()) > 0) {
            TextView textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                textView = null;
            }
            textView.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.c0;
            if (cVar != null && (str7 = cVar.e) != null) {
                TextView textView2 = this.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("purposeTitle");
                    textView2 = null;
                }
                textView2.setText(str7);
                ViewCompat.setAccessibilityHeading(textView2, true);
                Unit unit = Unit.INSTANCE;
            }
            View view = this.D;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView2 = this.D;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView3 = this.D;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                recyclerView3 = null;
            }
            recyclerView3.setNestedScrollingEnabled(false);
            if (jSONObject == null) {
                jSONObject3 = null;
            } else {
                JSONObject jSONObject5 = jSONObject.has("purposes") ? jSONObject : null;
                if (jSONObject5 != null) {
                    jSONObject3 = jSONObject5.getJSONObject("purposes");
                } else {
                    jSONObject3 = null;
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.c0;
            String str10 = (cVar2 == null || (str6 = cVar2.l) == null) ? "" : str6;
            RecyclerView recyclerView4 = this.D;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeRv");
                recyclerView4 = null;
            }
            JSONObject jSONObject6 = this.A;
            recyclerView4.setAdapter((jSONObject6 == null || (jSONArray11 = jSONObject6.getJSONArray("purposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray11, str9, this.W, this.X, jSONObject3, str10));
        }
        JSONObject jSONObject7 = this.A;
        if (((jSONObject7 == null || (jSONArray10 = jSONObject7.getJSONArray("legIntPurposes")) == null) ? 0 : jSONArray10.length()) > 0) {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                textView3 = null;
            }
            textView3.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.c0;
            if (cVar3 != null && (str5 = cVar3.f) != null) {
                TextView textView4 = this.j;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liPurposeTitle");
                    textView4 = null;
                }
                textView4.setText(str5);
                ViewCompat.setAccessibilityHeading(textView4, true);
                Unit unit2 = Unit.INSTANCE;
            }
            View view2 = this.F;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                view2 = null;
            }
            view2.setVisibility(0);
            RecyclerView recyclerView5 = this.F;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                recyclerView5 = null;
            }
            recyclerView5.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView6 = this.F;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                recyclerView6 = null;
            }
            recyclerView6.setNestedScrollingEnabled(false);
            RecyclerView recyclerView7 = this.F;
            if (recyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liPurposeRv");
                recyclerView7 = null;
            }
            JSONObject jSONObject8 = this.A;
            recyclerView7.setAdapter((jSONObject8 == null || (jSONArray9 = jSONObject8.getJSONArray("legIntPurposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray9, str9, this.W, this.X, null, null));
        }
        JSONObject jSONObject9 = this.A;
        if (((jSONObject9 == null || (jSONArray8 = jSONObject9.getJSONArray("features")) == null) ? 0 : jSONArray8.length()) > 0) {
            TextView textView5 = this.k;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                textView5 = null;
            }
            textView5.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.c0;
            if (cVar4 != null && (str4 = cVar4.i) != null) {
                TextView textView6 = this.k;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("featureTitle");
                    textView6 = null;
                }
                textView6.setText(str4);
                ViewCompat.setAccessibilityHeading(textView6, true);
                Unit unit3 = Unit.INSTANCE;
            }
            View view3 = this.G;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                view3 = null;
            }
            view3.setVisibility(0);
            RecyclerView recyclerView8 = this.G;
            if (recyclerView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                recyclerView8 = null;
            }
            recyclerView8.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView9 = this.G;
            if (recyclerView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                recyclerView9 = null;
            }
            recyclerView9.setNestedScrollingEnabled(false);
            RecyclerView recyclerView10 = this.G;
            if (recyclerView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("featureRv");
                recyclerView10 = null;
            }
            JSONObject jSONObject10 = this.A;
            recyclerView10.setAdapter((jSONObject10 == null || (jSONArray7 = jSONObject10.getJSONArray("features")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray7, str9, this.W, this.X, null, null));
        }
        JSONObject jSONObject11 = this.A;
        if (((jSONObject11 == null || (jSONArray6 = jSONObject11.getJSONArray("specialFeatures")) == null) ? 0 : jSONArray6.length()) > 0) {
            TextView textView7 = this.m;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                textView7 = null;
            }
            textView7.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.c0;
            if (cVar5 != null && (str3 = cVar5.h) != null) {
                TextView textView8 = this.m;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("spFeatureTitle");
                    textView8 = null;
                }
                textView8.setText(str3);
                ViewCompat.setAccessibilityHeading(textView8, true);
                Unit unit4 = Unit.INSTANCE;
            }
            View view4 = this.H;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                view4 = null;
            }
            view4.setVisibility(0);
            RecyclerView recyclerView11 = this.H;
            if (recyclerView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                recyclerView11 = null;
            }
            recyclerView11.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView12 = this.H;
            if (recyclerView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                recyclerView12 = null;
            }
            recyclerView12.setNestedScrollingEnabled(false);
            RecyclerView recyclerView13 = this.H;
            if (recyclerView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spFeatureRv");
                recyclerView13 = null;
            }
            JSONObject jSONObject12 = this.A;
            recyclerView13.setAdapter((jSONObject12 == null || (jSONArray5 = jSONObject12.getJSONArray("specialFeatures")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray5, str9, this.W, this.X, null, null));
        }
        JSONObject jSONObject13 = this.A;
        if (((jSONObject13 == null || (jSONArray4 = jSONObject13.getJSONArray("specialPurposes")) == null) ? 0 : jSONArray4.length()) > 0) {
            TextView textView9 = this.l;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                textView9 = null;
            }
            textView9.setVisibility(0);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar6 = this.c0;
            if (cVar6 != null && (str2 = cVar6.g) != null) {
                TextView textView10 = this.l;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("spPurposeTitle");
                    textView10 = null;
                }
                textView10.setText(str2);
                ViewCompat.setAccessibilityHeading(textView10, true);
                Unit unit5 = Unit.INSTANCE;
            }
            View view5 = this.I;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                view5 = null;
            }
            view5.setVisibility(0);
            RecyclerView recyclerView14 = this.I;
            if (recyclerView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                recyclerView14 = null;
            }
            recyclerView14.setLayoutManager(new LinearLayoutManager(this.y));
            RecyclerView recyclerView15 = this.I;
            if (recyclerView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                recyclerView15 = null;
            }
            recyclerView15.setNestedScrollingEnabled(false);
            if (jSONObject == null) {
                jSONObject2 = null;
            } else {
                if (!jSONObject.has("purposes")) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject2 = jSONObject.getJSONObject("specialPurposes");
                } else {
                    jSONObject2 = null;
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar7 = this.c0;
            String str11 = (cVar7 == null || (str = cVar7.l) == null) ? "" : str;
            RecyclerView recyclerView16 = this.I;
            if (recyclerView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("spPurposeRv");
                recyclerView16 = null;
            }
            JSONObject jSONObject14 = this.A;
            recyclerView16.setAdapter((jSONObject14 == null || (jSONArray3 = jSONObject14.getJSONArray("specialPurposes")) == null) ? null : new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.e(jSONArray3, str9, this.W, this.X, jSONObject2, str11));
        }
        JSONObject jSONObject15 = this.A;
        if (((jSONObject15 == null || (jSONArray2 = jSONObject15.getJSONArray("dataDeclaration")) == null) ? 0 : jSONArray2.length()) > 0) {
            TextView textView11 = this.g;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView11 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar8 = this.c0;
            textView11.setText(cVar8 != null ? cVar8.v : null);
            TextView textView12 = this.g;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView12 = null;
            }
            textView12.setVisibility(0);
            TextView textView13 = this.g;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationTitle");
                textView13 = null;
            }
            ViewCompat.setAccessibilityHeading(textView13, true);
            View view6 = this.E;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                view6 = null;
            }
            view6.setVisibility(0);
            RecyclerView recyclerView17 = this.E;
            if (recyclerView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                recyclerView17 = null;
            }
            recyclerView17.setLayoutManager(new LinearLayoutManager(this.y));
            String str12 = this.S;
            if (str12 != null && str12.length() != 0) {
                z = false;
            }
            if (z) {
                str12 = null;
            }
            String str13 = str12 == null ? "#000000" : str12;
            RecyclerView recyclerView18 = this.E;
            if (recyclerView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
                recyclerView18 = null;
            }
            JSONObject jSONObject16 = this.A;
            recyclerView18.setAdapter((jSONObject16 == null || (jSONArray = jSONObject16.getJSONArray("dataDeclaration")) == null) ? null : new o(jSONArray, str13, this.W, this.X, null, null));
            RecyclerView recyclerView19 = this.E;
            if (recyclerView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("declarationRv");
            } else {
                recyclerView = recyclerView19;
            }
            recyclerView.setNestedScrollingEnabled(false);
        }
    }
}
