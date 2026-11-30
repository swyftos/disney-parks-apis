package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.l;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.i;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.UI.fragment.J;
import com.onetrust.otpublishers.headless.cmp.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/a;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class a extends BottomSheetDialogFragment implements View.OnClickListener {
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.c A;
    public TextView B;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a a;
    public String b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public BottomSheetDialog g;
    public ImageView h;
    public Context i;
    public OTPublishersHeadlessSDK j;
    public JSONObject k;
    public SwitchCompat l;
    public RelativeLayout m;
    public RelativeLayout n;
    public LinearLayout o;
    public String p;
    public J q;
    public View r;
    public String s;
    public String t;
    public String u;
    public z v;
    public OTConfiguration w;
    public s x;
    public n y;
    public com.onetrust.otpublishers.headless.Internal.Event.a z;

    public final void a(TextView textView, C c) {
        String str;
        Typeface otTypeFaceMap;
        textView.setText(c.e);
        String str2 = c.c;
        if (str2 != null && str2.length() != 0) {
            textView.setTextColor(Color.parseColor(c.c));
        }
        i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.w;
        String str3 = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str3) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
            int iA = i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.d(iVar.a)) {
                l.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(iVar.b) && (str = iVar.b) != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        n.a(textView, c.b);
    }

    public final void b() {
        TextView textView = this.d;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
            textView = null;
        }
        textView.setOnClickListener(this);
        ImageView imageView = this.h;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        View view2 = this.l;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                a.a(this.f$0, view3);
            }
        });
    }

    public final void c() {
        try {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.A;
            if (cVar != null && !cVar.j()) {
                a();
                return;
            }
            JSONObject jSONObject = this.k;
            SwitchCompat switchCompat = null;
            Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("toggleStatus", -1)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                SwitchCompat switchCompat2 = this.l;
                if (switchCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat2 = null;
                }
                switchCompat2.setChecked(true);
                SwitchCompat switchCompat3 = this.l;
                if (switchCompat3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                } else {
                    switchCompat = switchCompat3;
                }
                b(switchCompat);
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                SwitchCompat switchCompat4 = this.l;
                if (switchCompat4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat4 = null;
                }
                switchCompat4.setChecked(false);
                SwitchCompat switchCompat5 = this.l;
                if (switchCompat5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                } else {
                    switchCompat = switchCompat5;
                }
                a(switchCompat);
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                SwitchCompat switchCompat6 = this.l;
                if (switchCompat6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat6 = null;
                }
                switchCompat6.setChecked(true);
                SwitchCompat switchCompat7 = this.l;
                if (switchCompat7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    switchCompat7 = null;
                }
                b(switchCompat7);
                View view = this.l;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                    view = null;
                }
                view.setEnabled(false);
                SwitchCompat switchCompat8 = this.l;
                if (switchCompat8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                } else {
                    switchCompat = switchCompat8;
                }
                switchCompat.setAlpha(0.5f);
                return;
            }
            a();
        } catch (JSONException e) {
            OTLogger.c("VendorDetail", "error while setting toggle values" + e.getMessage());
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != R.id.general_vendor_detail_back) {
            if (id != R.id.general_vendors_privacy_notice || (str = this.b) == null) {
                return;
            }
            com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str);
            return;
        }
        dismiss();
        J j = this.q;
        if (j != null) {
            ((com.onetrust.otpublishers.headless.UI.viewmodel.c) j.a.b.getValue()).h();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.y != null) {
            FragmentActivity activity = getActivity();
            BottomSheetDialog bottomSheetDialog = this.g;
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
        if (this.j == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                a.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        j jVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar;
        u uVar;
        String str;
        String str2;
        z zVar;
        z zVar2;
        C c;
        C c2;
        String str3;
        j jVar2;
        String str4;
        String str5;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar2;
        C c3;
        C c4;
        u uVar2;
        C c5;
        String str6;
        C c6;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        TextView textView = null;
        if (context == null) {
            return null;
        }
        this.i = context;
        int iA = n.a(requireContext(), this.w);
        Context contextRequireContext = requireContext();
        E e = new E(contextRequireContext);
        new o(iA, contextRequireContext);
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        this.x = e.b();
        Context contextRequireContext2 = requireContext();
        z zVarF = e.f();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarA = new com.onetrust.otpublishers.headless.cmp.e(iA, contextRequireContext2).a();
        if (cVarA != null) {
            cVarA.C = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(zVarF, cVarA.C, e.b());
        }
        this.A = cVarA;
        if (cVarA == null) {
            return null;
        }
        z zVar3 = cVarA.C;
        if (zVar3 != null) {
            this.v = zVar3;
        }
        this.x = e.b();
        Context contextRequireContext3 = requireContext();
        int i = R.layout.ot_general_vendors_details_fragment;
        boolean z = false;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(contextRequireContext3) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext3, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.general_vendor_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.general_vendors_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.general_vendor_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.m = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.general_vendor_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.n = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.general_vendor_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.h = (ImageView) viewFindViewById5;
        SwitchCompat switchCompatFindViewById = viewInflate.findViewById(R.id.general_consent_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.l = switchCompatFindViewById;
        View viewFindViewById6 = viewInflate.findViewById(R.id.gvd_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.o = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.general_consent_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.e = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.general_vendor_name_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.r = viewFindViewById8;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.general_vendor_sdk_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.f = recyclerViewFindViewById;
        View viewFindViewById9 = viewInflate.findViewById(R.id.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.B = (TextView) viewFindViewById9;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = this.A;
        if (cVar != null && cVar.a) {
            z = true;
        }
        com.onetrust.otpublishers.headless.cmp.ui.a.a("VendorDetail", z, viewInflate);
        this.y = new n();
        z zVar4 = this.v;
        if (zVar4 != null && (c6 = zVar4.e) != null) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView2 = null;
            }
            a(textView2, c6);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.a;
        if (aVar != null && (uVar2 = aVar.k) != null && (c5 = uVar2.I) != null && (str6 = c5.c) != null && str6.length() > 0) {
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView3 = null;
            }
            textView3.setTextColor(Color.parseColor(str6));
        }
        z zVar5 = this.v;
        if (zVar5 != null && (c4 = zVar5.h) != null) {
            TextView textView4 = this.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                textView4 = null;
            }
            a(textView4, c4);
        }
        z zVar6 = this.v;
        if (zVar6 != null && (lVar2 = zVar6.j) != null && (c3 = lVar2.a) != null) {
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView5 = null;
            }
            a(textView5, c3);
        }
        z zVar7 = this.v;
        if (zVar7 != null && (str5 = zVar7.a) != null) {
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 != null) {
                int color = Color.parseColor(str5);
                RelativeLayout relativeLayout = this.n;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailContent");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(color);
                RelativeLayout relativeLayout2 = this.m;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailHeader");
                    relativeLayout2 = null;
                }
                relativeLayout2.setBackgroundColor(color);
                LinearLayout linearLayout = this.o;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(color);
            }
        }
        z zVar8 = this.v;
        if (zVar8 != null && (jVar2 = zVar8.l) != null && (str4 = jVar2.a) != null) {
            if (str4.length() <= 0) {
                str4 = null;
            }
            if (str4 != null) {
                ImageView imageView = this.h;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
                    imageView = null;
                }
                imageView.setColorFilter(Color.parseColor(str4));
            }
        }
        z zVar9 = this.v;
        this.t = zVar9 != null ? zVar9.c : null;
        this.s = zVar9 != null ? zVar9.b : null;
        this.u = zVar9 != null ? zVar9.d : null;
        s sVar = this.x;
        if (sVar == null) {
            TextView textView6 = this.d;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView6 = null;
            }
            TextView textView7 = this.d;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView7 = null;
            }
            textView6.setPaintFlags(textView7.getPaintFlags() | 8);
        } else if (sVar.a) {
            TextView textView8 = this.d;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView8 = null;
            }
            TextView textView9 = this.d;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView9 = null;
            }
            textView8.setPaintFlags(textView9.getPaintFlags() | 8);
        }
        z zVar10 = this.v;
        if (zVar10 != null && (c2 = zVar10.h) != null && (str3 = c2.e) != null) {
            SwitchCompat switchCompat = this.l;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat = null;
            }
            switchCompat.setContentDescription(str3);
        }
        if (getArguments() != null) {
            String string = requireArguments().getString("vendorId");
            this.p = string;
            if (string != null) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.j;
                this.k = oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getVendorDetails(OTVendorListMode.GENERAL, string) : null;
            }
            JSONObject jSONObject = this.k;
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("name", "");
                TextView textView10 = this.c;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView10 = null;
                }
                textView10.setText(strOptString);
                TextView textView11 = this.c;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView11 = null;
                }
                ViewCompat.setAccessibilityHeading(textView11, true);
                TextView textView12 = this.c;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView12 = null;
                }
                textView12.setLabelFor(R.id.general_consent_switch);
                this.b = jSONObject.optString("privacyPolicyUrl", "");
                String strOptString2 = jSONObject.optString("description", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sdks");
                Context context2 = this.i;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                JSONArray jSONArrayA = g.a(context2, jSONArrayOptJSONArray);
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayA) || !com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2 = this.A;
                    String str7 = cVar2 != null ? cVar2.z : null;
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayA)) {
                        jSONArrayA = new JSONArray();
                        str = "";
                    } else {
                        str = str7;
                    }
                    JSONArray jSONArray = jSONArrayA;
                    RecyclerView recyclerView = this.f;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
                        recyclerView = null;
                    }
                    Context context3 = this.i;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = null;
                    }
                    recyclerView.setLayoutManager(new LinearLayoutManager(context3));
                    RecyclerView recyclerView2 = this.f;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
                        recyclerView2 = null;
                    }
                    Context contextRequireContext4 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    Intrinsics.checkNotNull(jSONArray);
                    z zVar11 = this.v;
                    if (zVar11 == null || (c = zVar11.g) == null || (str2 = c.c) == null) {
                        str2 = "#000000";
                    }
                    String str8 = str2;
                    Intrinsics.checkNotNull(str8);
                    z zVar12 = this.v;
                    OTConfiguration oTConfiguration = this.w;
                    if (zVar12 == null) {
                        zVar = zVar12;
                        zVar2 = new z();
                    } else {
                        zVar = zVar12;
                        zVar2 = zVar;
                    }
                    recyclerView2.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a(contextRequireContext4, jSONArray, str8, zVar, oTConfiguration, str, zVar2, strOptString2));
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3 = this.A;
            if (com.onetrust.otpublishers.headless.Internal.d.d(cVar3 != null ? cVar3.A : null) || com.onetrust.otpublishers.headless.Internal.d.d(this.b)) {
                TextView textView13 = this.d;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView13 = null;
                }
                textView13.setVisibility(8);
            } else {
                TextView textView14 = this.d;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView14 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar4 = this.A;
                textView14.setText(cVar4 != null ? cVar4.A : null);
                TextView textView15 = this.d;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView15 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar5 = this.A;
                String str9 = cVar5 != null ? cVar5.A : null;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.a;
                textView15.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str9, (aVar2 == null || (uVar = aVar2.k) == null) ? null : uVar.d0));
            }
            TextView textView16 = this.d;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView16 = null;
            }
            z zVar13 = this.v;
            ViewCompat.setAccessibilityDelegate(textView16, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c((zVar13 == null || (lVar = zVar13.j) == null) ? null : lVar.a()));
            ImageView imageView2 = this.h;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
                imageView2 = null;
            }
            z zVar14 = this.v;
            imageView2.setContentDescription((zVar14 == null || (jVar = zVar14.l) == null) ? null : jVar.b());
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.a;
        if (aVar3 != null) {
            TextView textView17 = this.B;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otLogoTextView");
            } else {
                textView = textView17;
            }
            com.onetrust.otpublishers.headless.cmp.ui.a.a(textView, this.w, aVar3.k);
        }
        b();
        return viewInflate;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        c();
    }

    public final void b(SwitchCompat switchCompat) {
        String str = this.u;
        if (str != null && str.length() != 0) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(requireContext(), R.color.light_greyOT));
        }
        String str2 = this.s;
        if (str2 != null && str2.length() != 0) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.s));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(requireContext(), R.color.colorPrimaryOT));
        }
    }

    public static final void a(final a aVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        aVar.g = (BottomSheetDialog) dialogInterface;
        Dialog dialog = null;
        if (aVar.y != null) {
            FragmentActivity activity = aVar.getActivity();
            BottomSheetDialog bottomSheetDialog = aVar.g;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            n.a(activity, bottomSheetDialog);
        }
        BottomSheetDialog bottomSheetDialog2 = aVar.g;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setCancelable(false);
        JSONObject jSONObject = aVar.k;
        if (jSONObject != null) {
            Dialog dialog2 = aVar.g;
            if (dialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                dialog2 = null;
            }
            dialog2.setTitle(jSONObject.optString("Name"));
        }
        Dialog dialog3 = aVar.g;
        if (dialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            dialog = dialog3;
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return a.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean a(a aVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(i, keyEvent)) {
            return false;
        }
        aVar.dismiss();
        J j = aVar.q;
        if (j == null) {
            return false;
        }
        ((com.onetrust.otpublishers.headless.UI.viewmodel.c) j.a.b.getValue()).h();
        return false;
    }

    public static final void a(a aVar, View view) {
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = aVar.j;
        CompoundButton compoundButton = null;
        if (oTPublishersHeadlessSDK != null) {
            String str = aVar.p;
            if (str == null) {
                str = "";
            }
            CompoundButton compoundButton2 = aVar.l;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                compoundButton2 = null;
            }
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.GENERAL, str, compoundButton2.isChecked());
        }
        CompoundButton compoundButton3 = aVar.l;
        if (compoundButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton3 = null;
        }
        if (compoundButton3.isChecked()) {
            SwitchCompat switchCompat = aVar.l;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat = null;
            }
            aVar.b(switchCompat);
        } else {
            SwitchCompat switchCompat2 = aVar.l;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat2 = null;
            }
            aVar.a(switchCompat2);
        }
        JSONObject jSONObject = aVar.k;
        String strOptString = jSONObject != null ? jSONObject.optString("VendorCustomId") : null;
        if (strOptString != null) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = strOptString;
            CompoundButton compoundButton4 = aVar.l;
            if (compoundButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            } else {
                compoundButton = compoundButton4;
            }
            bVar.c = compoundButton.isChecked() ? 1 : 0;
            bVar.e = OTVendorListMode.GENERAL;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = aVar.z;
            if (aVar2 != null) {
                aVar2.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public final void a() {
        View view = this.l;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            view = null;
        }
        view.setVisibility(8);
        TextView textView = this.e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
            textView = null;
        }
        textView.setVisibility(8);
        View view3 = this.r;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentView");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
    }

    public final void a(SwitchCompat switchCompat) {
        String str = this.u;
        if (str != null && str.length() != 0) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(requireContext(), R.color.light_greyOT));
        }
        String str2 = this.t;
        if (str2 != null && str2.length() != 0) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.t));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(requireContext(), R.color.contentTextColorOT));
        }
    }
}
