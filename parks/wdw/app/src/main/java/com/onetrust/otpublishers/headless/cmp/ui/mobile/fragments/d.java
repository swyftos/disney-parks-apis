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
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.UI.UIProperty.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/d;", "Lcom/google/android/material/bottomsheet/b;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPGeneralVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPGeneralVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPGeneralVendorDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,496:1\n1#2:497\n*E\n"})
public final class d extends com.google.android.material.bottomsheet.b implements View.OnClickListener {

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.c A;
    public TextView B;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a a;

    @Nullable
    public String b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public com.google.android.material.bottomsheet.a g;
    public ImageView h;
    public Context i;

    @Nullable
    public OTPublishersHeadlessSDK j;

    @Nullable
    public JSONObject k;
    public SwitchCompat l;
    public RelativeLayout m;
    public RelativeLayout n;
    public LinearLayout o;

    @Nullable
    public String p;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.fragment.j q;
    public View r;

    @Nullable
    public String s;

    @Nullable
    public String t;

    @Nullable
    public String u;

    @Nullable
    public e0 v;

    @Nullable
    public OTConfiguration w;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.x x;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.Helper.m y;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a z;

    public static final void k0(final d dVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        dVar.g = (com.google.android.material.bottomsheet.a) dialogInterface;
        Dialog dialog = null;
        if (dVar.y != null) {
            androidx.fragment.app.r activity = dVar.getActivity();
            com.google.android.material.bottomsheet.a aVar = dVar.g;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                aVar = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        }
        com.google.android.material.bottomsheet.a aVar2 = dVar.g;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            aVar2 = null;
        }
        aVar2.setCancelable(false);
        JSONObject jSONObject = dVar.k;
        if (jSONObject != null) {
            Dialog dialog2 = dVar.g;
            if (dialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                dialog2 = null;
            }
            dialog2.setTitle(jSONObject.optString("Name"));
        }
        Dialog dialog3 = dVar.g;
        if (dialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            dialog = dialog3;
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return d.m0(this.a, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final void l0(d dVar, View view) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = dVar.j;
        CompoundButton compoundButton = null;
        if (oTPublishersHeadlessSDK != null) {
            String str = dVar.p;
            if (str == null) {
                str = "";
            }
            CompoundButton compoundButton2 = dVar.l;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                compoundButton2 = null;
            }
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.GENERAL, str, compoundButton2.isChecked());
        }
        CompoundButton compoundButton3 = dVar.l;
        if (compoundButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton3 = null;
        }
        if (compoundButton3.isChecked()) {
            SwitchCompat switchCompat = dVar.l;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat = null;
            }
            dVar.p0(switchCompat);
        } else {
            SwitchCompat switchCompat2 = dVar.l;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat2 = null;
            }
            dVar.j0(switchCompat2);
        }
        JSONObject jSONObject = dVar.k;
        String strOptString = jSONObject != null ? jSONObject.optString("VendorCustomId") : null;
        if (strOptString != null) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = strOptString;
            CompoundButton compoundButton4 = dVar.l;
            if (compoundButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            } else {
                compoundButton = compoundButton4;
            }
            bVar.c = compoundButton.isChecked() ? 1 : 0;
            bVar.e = OTVendorListMode.GENERAL;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = dVar.z;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
    }

    public static final boolean m0(d dVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.h(i, keyEvent)) {
            return false;
        }
        dVar.dismiss();
        com.onetrust.otpublishers.headless.UI.fragment.j jVar = dVar.q;
        if (jVar == null) {
            return false;
        }
        ((com.onetrust.otpublishers.headless.UI.viewmodel.d) jVar.a.b.getValue()).B();
        return false;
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

    public final void h0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        String str;
        Typeface otTypeFaceMap;
        textView.setText(cVar.e);
        String str2 = cVar.c;
        if (str2 != null && str2.length() != 0) {
            textView.setTextColor(Color.parseColor(cVar.c));
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = cVar.a;
        Intrinsics.checkNotNullExpressionValue(nVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.w;
        String str3 = nVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str3) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
            int iA = com.onetrust.otpublishers.headless.UI.UIProperty.n.a(textView, nVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.v(nVar.a)) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(textView, iA);
            } else {
                textView.setTypeface(Typeface.create(nVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(nVar.b) && (str = nVar.b) != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
    }

    public final void j0(SwitchCompat switchCompat) {
        String str = this.u;
        if (str == null || str.length() == 0) {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(requireContext(), mi0.a.light_greyOT));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
        }
        String str2 = this.t;
        if (str2 == null || str2.length() == 0) {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(requireContext(), mi0.a.contentTextColorOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.t));
        }
    }

    public final void o0() {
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
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                d.l0(this.a, view3);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != mi0.d.general_vendor_detail_back) {
            if (id != mi0.d.general_vendors_privacy_notice || (str = this.b) == null) {
                return;
            }
            com.onetrust.otpublishers.headless.Internal.d.g(requireContext(), str);
            return;
        }
        dismiss();
        com.onetrust.otpublishers.headless.UI.fragment.j jVar = this.q;
        if (jVar != null) {
            ((com.onetrust.otpublishers.headless.UI.viewmodel.d) jVar.a.b.getValue()).B();
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.y != null) {
            androidx.fragment.app.r activity = getActivity();
            com.google.android.material.bottomsheet.a aVar = this.g;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                aVar = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.j == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                d.k0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        String str;
        String str2;
        e0 e0Var;
        e0 e0Var2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        String str3;
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar2;
        String str4;
        String str5;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5;
        String str6;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar6;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        TextView textView = null;
        if (context == null) {
            return null;
        }
        this.i = context;
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.w);
        Context contextRequireContext = requireContext();
        com.onetrust.otpublishers.headless.UI.UIProperty.e eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(contextRequireContext);
        new com.onetrust.otpublishers.headless.UI.UIProperty.t(iA, contextRequireContext);
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        this.x = eVar.d();
        Context contextRequireContext2 = requireContext();
        e0 e0VarK = eVar.k();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVarG = new com.onetrust.otpublishers.headless.cmp.e(iA, contextRequireContext2).g();
        if (cVarG != null) {
            cVarG.C = com.onetrust.otpublishers.headless.UI.UIProperty.k.n(e0VarK, cVarG.C, eVar.d());
        }
        this.A = cVarG;
        if (cVarG == null) {
            return null;
        }
        e0 e0Var3 = cVarG.C;
        if (e0Var3 != null) {
            this.v = e0Var3;
        }
        this.x = eVar.d();
        Context contextRequireContext3 = requireContext();
        int i = mi0.e.ot_general_vendors_details_fragment;
        boolean z = false;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(contextRequireContext3) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(contextRequireContext3, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(mi0.d.general_vendor_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.general_vendors_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.general_vendor_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.m = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.general_vendor_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.n = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.general_vendor_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.h = (ImageView) viewFindViewById5;
        SwitchCompat switchCompatFindViewById = viewInflate.findViewById(mi0.d.general_consent_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.l = switchCompatFindViewById;
        View viewFindViewById6 = viewInflate.findViewById(mi0.d.gvd_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.o = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(mi0.d.general_consent_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.e = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(mi0.d.general_vendor_name_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.r = viewFindViewById8;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.general_vendor_sdk_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.f = recyclerViewFindViewById;
        View viewFindViewById9 = viewInflate.findViewById(mi0.d.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.B = (TextView) viewFindViewById9;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar7 = this.A;
        if (cVar7 != null && cVar7.a) {
            z = true;
        }
        com.onetrust.otpublishers.headless.cmp.ui.a.b("VendorDetail", z, viewInflate);
        this.y = new com.onetrust.otpublishers.headless.UI.Helper.m();
        e0 e0Var4 = this.v;
        if (e0Var4 != null && (cVar6 = e0Var4.e) != null) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView2 = null;
            }
            h0(textView2, cVar6);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.a;
        if (aVar != null && (zVar2 = aVar.k) != null && (cVar5 = zVar2.I) != null && (str6 = cVar5.c) != null && str6.length() > 0) {
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView3 = null;
            }
            textView3.setTextColor(Color.parseColor(str6));
        }
        e0 e0Var5 = this.v;
        if (e0Var5 != null && (cVar4 = e0Var5.h) != null) {
            TextView textView4 = this.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                textView4 = null;
            }
            h0(textView4, cVar4);
        }
        e0 e0Var6 = this.v;
        if (e0Var6 != null && (qVar2 = e0Var6.j) != null && (cVar3 = qVar2.a) != null) {
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView5 = null;
            }
            h0(textView5, cVar3);
        }
        e0 e0Var7 = this.v;
        if (e0Var7 != null && (str5 = e0Var7.a) != null) {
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
        e0 e0Var8 = this.v;
        if (e0Var8 != null && (oVar2 = e0Var8.l) != null && (str4 = oVar2.a) != null) {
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
        e0 e0Var9 = this.v;
        this.t = e0Var9 != null ? e0Var9.c : null;
        this.s = e0Var9 != null ? e0Var9.b : null;
        this.u = e0Var9 != null ? e0Var9.d : null;
        com.onetrust.otpublishers.headless.UI.UIProperty.x xVar = this.x;
        if (xVar == null) {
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
        } else if (xVar.a) {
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
        e0 e0Var10 = this.v;
        if (e0Var10 != null && (cVar2 = e0Var10.h) != null && (str3 = cVar2.e) != null) {
            View view = this.l;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                view = null;
            }
            view.setContentDescription(str3);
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
                r0.o0(textView11, true);
                TextView textView12 = this.c;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView12 = null;
                }
                textView12.setLabelFor(mi0.d.general_consent_switch);
                this.b = jSONObject.optString("privacyPolicyUrl", "");
                String strOptString2 = jSONObject.optString(OTUXParamsKeys.OT_UX_DESCRIPTION, "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sdks");
                Context context2 = this.i;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                JSONArray jSONArrayF = com.onetrust.otpublishers.headless.cmp.h.f(context2, jSONArrayOptJSONArray);
                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayF) || !com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar8 = this.A;
                    String str7 = cVar8 != null ? cVar8.z : null;
                    if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayF)) {
                        jSONArrayF = new JSONArray();
                        str = "";
                    } else {
                        str = str7;
                    }
                    JSONArray jSONArray = jSONArrayF;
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
                    e0 e0Var11 = this.v;
                    if (e0Var11 == null || (cVar = e0Var11.g) == null || (str2 = cVar.c) == null) {
                        str2 = "#000000";
                    }
                    String str8 = str2;
                    Intrinsics.checkNotNull(str8);
                    e0 e0Var12 = this.v;
                    OTConfiguration oTConfiguration = this.w;
                    if (e0Var12 == null) {
                        e0Var = e0Var12;
                        e0Var2 = new e0();
                    } else {
                        e0Var = e0Var12;
                        e0Var2 = e0Var;
                    }
                    recyclerView2.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a(contextRequireContext4, jSONArray, str8, e0Var, oTConfiguration, str, e0Var2, strOptString2));
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar9 = this.A;
            if (com.onetrust.otpublishers.headless.Internal.d.v(cVar9 != null ? cVar9.A : null) || com.onetrust.otpublishers.headless.Internal.d.v(this.b)) {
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
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar10 = this.A;
                textView14.setText(cVar10 != null ? cVar10.A : null);
                TextView textView15 = this.d;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView15 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar11 = this.A;
                String str9 = cVar11 != null ? cVar11.A : null;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.a;
                textView15.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(str9, (aVar2 == null || (zVar = aVar2.k) == null) ? null : zVar.d0));
            }
            TextView textView16 = this.d;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView16 = null;
            }
            e0 e0Var13 = this.v;
            r0.n0(textView16, new com.onetrust.otpublishers.headless.UI.mobiledatautils.c((e0Var13 == null || (qVar = e0Var13.j) == null) ? null : qVar.a()));
            ImageView imageView2 = this.h;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
                imageView2 = null;
            }
            e0 e0Var14 = this.v;
            imageView2.setContentDescription((e0Var14 == null || (oVar = e0Var14.l) == null) ? null : oVar.b());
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
        o0();
        return viewInflate;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        q0();
    }

    public final void p0(SwitchCompat switchCompat) {
        String str = this.u;
        if (str == null || str.length() == 0) {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(requireContext(), mi0.a.light_greyOT));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(this.u));
        }
        String str2 = this.s;
        if (str2 == null || str2.length() == 0) {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(requireContext(), mi0.a.colorPrimaryOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.s));
        }
    }

    public final void q0() {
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
                p0(switchCompat);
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
                j0(switchCompat);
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
                p0(switchCompat7);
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
            OTLogger.g("VendorDetail", "error while setting toggle values" + e.getMessage());
        }
    }
}
