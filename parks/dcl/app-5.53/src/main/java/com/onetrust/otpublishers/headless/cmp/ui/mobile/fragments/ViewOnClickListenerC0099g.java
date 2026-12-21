package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$color;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/g;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPGeneralVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPGeneralVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPGeneralVendorDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,510:1\n1#2:511\n*E\n"})
public final class ViewOnClickListenerC0099g extends BottomSheetDialogFragment implements View.OnClickListener {
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.k A;
    public TextView B;
    public boolean C;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f a;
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
    public K q;
    public View r;
    public String s;
    public String t;
    public String u;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z v;
    public OTConfiguration w;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s x;
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l y;
    public com.onetrust.otpublishers.headless.Internal.Event.a z;

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c) {
        String str;
        Typeface otTypeFaceMap;
        textView.setText(c.e);
        String str2 = c.c;
        if (str2 != null && str2.length() != 0) {
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, c.c));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i iVar = c.a;
        Intrinsics.checkNotNullExpressionValue(iVar, "getFontProperty(...)");
        OTConfiguration oTConfiguration = this.w;
        String str3 = iVar.d;
        if (com.onetrust.otpublishers.headless.Internal.d.a(str3) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
            int iA = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.i.a(textView, iVar.c);
            if (com.onetrust.otpublishers.headless.Internal.d.a(iVar.a)) {
                textView.setTypeface(Typeface.create(textView.getTypeface(), iA));
            } else {
                textView.setTypeface(Typeface.create(iVar.a, iA));
            }
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(iVar.b) && (str = iVar.b) != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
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
        view.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.g$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewOnClickListenerC0099g.a(this.f$0, view3);
            }
        });
    }

    public final void c() {
        try {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.A;
            if (kVar != null && !kVar.j()) {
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
        if (id != R$id.general_vendor_detail_back) {
            if (id != R$id.general_vendors_privacy_notice || (str = this.b) == null) {
                return;
            }
            com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str);
            return;
        }
        dismiss();
        K k = this.q;
        if (k != null) {
            ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) k.a.b.getValue()).h();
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
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null && this.j == null) {
            OTLogger.a("VendorDetail", 6, "Fragment restored after process death without data — dismissing");
            this.C = true;
            dismissAllowingStateLoss();
        } else {
            setRetainInstance(true);
            if (this.j == null) {
                dismiss();
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (this.C) {
            dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.g$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ViewOnClickListenerC0099g.a(dialogInterface);
                }
            });
            return dialogOnCreateDialog;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.g$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ViewOnClickListenerC0099g.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        Context context;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        String str;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        String str3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar2;
        String str4;
        String str5;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5;
        String str6;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c6;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        TextView textView = null;
        if (this.C || (context = getContext()) == null) {
            return null;
        }
        this.i = context;
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.w);
        Context contextRequireContext = requireContext();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D d = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D(contextRequireContext);
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        this.x = d.b();
        Context contextRequireContext2 = requireContext();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVarC = d.c();
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVarA = new com.onetrust.otpublishers.headless.cmp.f(iA, contextRequireContext2).a();
        if (kVarA != null) {
            kVarA.C = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(zVarC, kVarA.C, d.b());
        }
        this.A = kVarA;
        if (kVarA == null) {
            return null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar3 = kVarA.C;
        if (zVar3 != null) {
            this.v = zVar3;
        }
        this.x = d.b();
        Context contextRequireContext3 = requireContext();
        int i = R$layout.ot_general_vendors_details_fragment;
        boolean z = false;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(contextRequireContext3) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext3, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R$id.general_vendor_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.general_vendors_privacy_notice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.d = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.general_vendor_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.m = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.general_vendor_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.n = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.general_vendor_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.h = (ImageView) viewFindViewById5;
        SwitchCompat switchCompatFindViewById = viewInflate.findViewById(R$id.general_consent_switch);
        Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
        this.l = switchCompatFindViewById;
        View viewFindViewById6 = viewInflate.findViewById(R$id.gvd_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.o = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.general_consent_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.e = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.general_vendor_name_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.r = viewFindViewById8;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.general_vendor_sdk_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.f = recyclerViewFindViewById;
        View viewFindViewById9 = viewInflate.findViewById(R$id.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.B = (TextView) viewFindViewById9;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar = this.A;
        if (kVar != null && kVar.a) {
            z = true;
        }
        com.onetrust.otpublishers.headless.cmp.ui.a.a("VendorDetail", z, viewInflate);
        this.y = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar4 = this.v;
        if (zVar4 != null && (c6 = zVar4.e) != null) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView2 = null;
            }
            a(textView2, c6);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.a;
        if (fVar != null && (uVar2 = fVar.k) != null && (c5 = uVar2.G) != null && (str6 = c5.c) != null && str6.length() > 0) {
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                textView3 = null;
            }
            textView3.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str6));
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar5 = this.v;
        if (zVar5 != null && (c4 = zVar5.h) != null) {
            TextView textView4 = this.e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentSwitchTitle");
                textView4 = null;
            }
            a(textView4, c4);
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar6 = this.v;
        if (zVar6 != null && (lVar2 = zVar6.j) != null && (c3 = lVar2.a) != null) {
            TextView textView5 = this.d;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView5 = null;
            }
            a(textView5, c3);
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar7 = this.v;
        if (zVar7 != null && (str5 = zVar7.a) != null) {
            if (str5.length() <= 0) {
                str5 = null;
            }
            if (str5 != null) {
                int iA2 = com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, str5);
                RelativeLayout relativeLayout = this.n;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailContent");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(iA2);
                RelativeLayout relativeLayout2 = this.m;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailHeader");
                    relativeLayout2 = null;
                }
                relativeLayout2.setBackgroundColor(iA2);
                LinearLayout linearLayout = this.o;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(iA2);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar8 = this.v;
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
                imageView.setColorFilter(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, str4));
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar9 = this.v;
        this.t = zVar9 != null ? zVar9.c : null;
        this.s = zVar9 != null ? zVar9.b : null;
        this.u = zVar9 != null ? zVar9.d : null;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar = this.x;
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar10 = this.v;
        if (zVar10 != null && (c2 = zVar10.h) != null && (str3 = c2.e) != null) {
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
                ViewCompat.setAccessibilityHeading(textView11, true);
                TextView textView12 = this.c;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorsName");
                    textView12 = null;
                }
                textView12.setLabelFor(R$id.general_consent_switch);
                this.b = jSONObject.optString("privacyPolicyUrl", "");
                String strOptString2 = jSONObject.optString("description", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sdks");
                Context context2 = this.i;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                JSONArray jSONArrayA = com.onetrust.otpublishers.headless.cmp.h.a(context2, jSONArrayOptJSONArray);
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayA) || !com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar2 = this.A;
                    String str7 = kVar2 != null ? kVar2.z : null;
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
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar11 = this.v;
                    if (zVar11 == null || (c = zVar11.g) == null || (str2 = c.c) == null) {
                        str2 = "#000000";
                    }
                    String str8 = str2;
                    Intrinsics.checkNotNull(str8);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar12 = this.v;
                    OTConfiguration oTConfiguration = this.w;
                    if (zVar12 == null) {
                        zVar = zVar12;
                        zVar2 = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z();
                    } else {
                        zVar = zVar12;
                        zVar2 = zVar;
                    }
                    recyclerView2.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.a(contextRequireContext4, jSONArray, str8, zVar, oTConfiguration, str, zVar2, strOptString2));
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar3 = this.A;
            if (com.onetrust.otpublishers.headless.Internal.d.a(kVar3 != null ? kVar3.A : null) || com.onetrust.otpublishers.headless.Internal.d.a(this.b)) {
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
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar4 = this.A;
                textView14.setText(kVar4 != null ? kVar4.A : null);
                TextView textView15 = this.d;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                    textView15 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.k kVar5 = this.A;
                String str9 = kVar5 != null ? kVar5.A : null;
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.a;
                textView15.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str9, (fVar2 == null || (uVar = fVar2.k) == null) ? null : uVar.b0));
            }
            TextView textView16 = this.d;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("policyURLTextView");
                textView16 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar13 = this.v;
            ViewCompat.setAccessibilityDelegate(textView16, new com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((zVar13 == null || (lVar = zVar13.j) == null) ? null : lVar.a()));
            ImageView imageView2 = this.h;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailBack");
                imageView2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar14 = this.v;
            imageView2.setContentDescription((zVar14 == null || (jVar = zVar14.l) == null) ? null : jVar.b());
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = this.a;
        if (fVar3 != null) {
            TextView textView17 = this.B;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otLogoTextView");
            } else {
                textView = textView17;
            }
            com.onetrust.otpublishers.headless.cmp.ui.a.a(textView, this.w, fVar3.k);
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
            switchCompat.getTrackDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, this.u));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(requireContext(), R$color.light_greyOT));
        }
        String str2 = this.s;
        if (str2 != null && str2.length() != 0) {
            switchCompat.getThumbDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, this.s));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(requireContext(), R$color.colorPrimaryOT));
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
    public static final void a(final ViewOnClickListenerC0099g viewOnClickListenerC0099g, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0099g, "this$0");
        Intrinsics.checkNotNull((Object) dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        viewOnClickListenerC0099g.g = (BottomSheetDialog) dialogInterface;
        ?? r0 = 0;
        if (viewOnClickListenerC0099g.y != null) {
            FragmentActivity activity = viewOnClickListenerC0099g.getActivity();
            BottomSheetDialog bottomSheetDialog = viewOnClickListenerC0099g.g;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        }
        BottomSheetDialog bottomSheetDialog2 = viewOnClickListenerC0099g.g;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setCancelable(false);
        JSONObject jSONObject = viewOnClickListenerC0099g.k;
        if (jSONObject != null) {
            AppCompatDialog appCompatDialog = viewOnClickListenerC0099g.g;
            if (appCompatDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                appCompatDialog = null;
            }
            appCompatDialog.setTitle(jSONObject.optString("Name"));
        }
        BottomSheetDialog bottomSheetDialog3 = viewOnClickListenerC0099g.g;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            r0 = bottomSheetDialog3;
        }
        r0.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.g$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return ViewOnClickListenerC0099g.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean a(ViewOnClickListenerC0099g viewOnClickListenerC0099g, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0099g, "this$0");
        if (!com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(i, keyEvent)) {
            return false;
        }
        viewOnClickListenerC0099g.dismiss();
        K k = viewOnClickListenerC0099g.q;
        if (k == null) {
            return false;
        }
        ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c) k.a.b.getValue()).h();
        return false;
    }

    public static final void a(ViewOnClickListenerC0099g viewOnClickListenerC0099g, View view) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0099g, "this$0");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = viewOnClickListenerC0099g.j;
        CompoundButton compoundButton = null;
        if (oTPublishersHeadlessSDK != null) {
            String str = viewOnClickListenerC0099g.p;
            if (str == null) {
                str = "";
            }
            CompoundButton compoundButton2 = viewOnClickListenerC0099g.l;
            if (compoundButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                compoundButton2 = null;
            }
            oTPublishersHeadlessSDK.updateVendorConsent(OTVendorListMode.GENERAL, str, compoundButton2.isChecked());
        }
        CompoundButton compoundButton3 = viewOnClickListenerC0099g.l;
        if (compoundButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            compoundButton3 = null;
        }
        if (compoundButton3.isChecked()) {
            SwitchCompat switchCompat = viewOnClickListenerC0099g.l;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat = null;
            }
            viewOnClickListenerC0099g.b(switchCompat);
        } else {
            SwitchCompat switchCompat2 = viewOnClickListenerC0099g.l;
            if (switchCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
                switchCompat2 = null;
            }
            viewOnClickListenerC0099g.a(switchCompat2);
        }
        JSONObject jSONObject = viewOnClickListenerC0099g.k;
        String strOptString = jSONObject != null ? jSONObject.optString("VendorCustomId") : null;
        if (strOptString != null) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = strOptString;
            CompoundButton compoundButton4 = viewOnClickListenerC0099g.l;
            if (compoundButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vdConsentToggle");
            } else {
                compoundButton = compoundButton4;
            }
            bVar.c = compoundButton.isChecked() ? 1 : 0;
            bVar.e = OTVendorListMode.GENERAL;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = viewOnClickListenerC0099g.z;
            if (aVar != null) {
                aVar.a(bVar);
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
            switchCompat.getTrackDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, this.u));
        } else {
            switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(requireContext(), R$color.light_greyOT));
        }
        String str2 = this.t;
        if (str2 != null && str2.length() != 0) {
            switchCompat.getThumbDrawable().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, this.t));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(requireContext(), R$color.contentTextColorOT));
        }
    }
}
