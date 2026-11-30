package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/o;", "Lcom/google/android/material/bottomsheet/b;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPIllustrationDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPIllustrationDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIllustrationDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n1#2:305\n*E\n"})
public final class o extends com.google.android.material.bottomsheet.b implements View.OnClickListener {

    @Nullable
    public static com.onetrust.otpublishers.headless.cmp.ui.datamodels.a q;
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public com.google.android.material.bottomsheet.a d;
    public ImageView e;

    @Nullable
    public Context f;

    @Nullable
    public OTPublishersHeadlessSDK g;
    public RelativeLayout h;
    public RelativeLayout i;
    public LinearLayout j;

    @Nullable
    public e0 k;

    @Nullable
    public OTConfiguration l;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.Helper.m m;

    @Nullable
    public String n;

    @Nullable
    public JSONObject o;
    public com.onetrust.otpublishers.headless.UI.UIProperty.z p;

    public static final class a {
        @NotNull
        public static o a(@Nullable OTConfiguration oTConfiguration, @NotNull JSONObject jSONObject, @NotNull com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG, "string");
            Intrinsics.checkNotNullParameter(jSONObject, "groupJSON");
            Intrinsics.checkNotNullParameter(aVar, "pcData");
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            oVar.setArguments(bundle);
            oVar.l = oTConfiguration;
            oVar.o = jSONObject;
            o.q = aVar;
            return oVar;
        }
    }

    public static final void k0(final o oVar, DialogInterface dialogInterface) {
        String str;
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        oVar.d = aVar;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            aVar = null;
        }
        if (oVar.m != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(oVar.getActivity(), aVar);
        }
        aVar.setCancelable(false);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = q;
        if (aVar2 != null && (str = aVar2.e) != null) {
            aVar.setTitle(str);
        }
        aVar.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return o.l0(this.a, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean l0(o oVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.h(i, keyEvent)) {
            return false;
        }
        oVar.dismiss();
        return false;
    }

    public final void a() {
        try {
            e0 e0Var = this.k;
            if (e0Var != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = e0Var.d();
                Intrinsics.checkNotNullExpressionValue(cVarD, "getDetailsSummaryDescriptionTextProperty(...)");
                String strE = cVarD.e();
                if (strE != null) {
                    this.n = strE;
                }
                String strB = e0Var.b();
                TextView textView = null;
                if (strB != null) {
                    int color = Color.parseColor(strB);
                    RelativeLayout relativeLayout = this.i;
                    if (relativeLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorDetailContent");
                        relativeLayout = null;
                    }
                    relativeLayout.setBackgroundColor(color);
                    RelativeLayout relativeLayout2 = this.h;
                    if (relativeLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorDetailHeader");
                        relativeLayout2 = null;
                    }
                    relativeLayout2.setBackgroundColor(color);
                    LinearLayout linearLayout = this.j;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vdLinearLyt");
                        linearLayout = null;
                    }
                    linearLayout.setBackgroundColor(color);
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.o oVarA = e0Var.a();
                if (oVarA != null) {
                    String strA = oVarA.a();
                    if (strA != null) {
                        ImageView imageView = this.e;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("illustrationDetailBack");
                            imageView = null;
                        }
                        imageView.setColorFilter(Color.parseColor(strA));
                    }
                    ImageView imageView2 = this.e;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("illustrationDetailBack");
                        imageView2 = null;
                    }
                    imageView2.setContentDescription(oVarA.b());
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.p;
                if (zVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
                    zVar = null;
                }
                if (zVar != null) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = zVar.e();
                    Intrinsics.checkNotNullExpressionValue(cVarE, "getSummaryTitleTextProperty(...)");
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVarJ = zVar.J();
                    Intrinsics.checkNotNullExpressionValue(cVarJ, "getPurposeItemTextProperty(...)");
                    TextView textView2 = this.a;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationTitle");
                        textView2 = null;
                    }
                    h0(textView2, cVarE);
                    TextView textView3 = this.b;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationGroupName");
                    } else {
                        textView = textView3;
                    }
                    h0(textView, cVarJ);
                }
            }
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "Error while applying styles to Illustration details, err : " + e.getMessage());
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void h0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        String str;
        if (textView == null || (str = cVar.c) == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
            String str2 = cVar.a.b;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                String str3 = str2.length() > 0 ? str2 : null;
                if (str3 != null) {
                    Intrinsics.checkNotNull(str3);
                    textView.setTextSize(Float.parseFloat(str3));
                }
            }
            if (this.m != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.r(textView, cVar.a, this.l);
            }
        }
    }

    public final void j0(@NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.g = oTPublishersHeadlessSDK;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == mi0.d.iab_illustration_detail_back) {
            dismiss();
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m != null) {
            androidx.fragment.app.r activity = getActivity();
            com.google.android.material.bottomsheet.a aVar = this.d;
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
        if (this.g == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                o.k0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006a  */
    /* JADX WARN: Code duplicated, block: B:12:0x006e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0074  */
    /* JADX WARN: Code duplicated, block: B:16:0x0085  */
    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        e0 e0Var;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.f = getContext();
        int iA = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.l);
        Context contextRequireContext = requireContext();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        ImageView imageView = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
        if (string2 != null && string2.length() > 0) {
            JSONObject jSONObject = new JSONObject(string2);
            Context contextRequireContext2 = requireContext();
            com.onetrust.otpublishers.headless.UI.UIProperty.e eVar2 = new com.onetrust.otpublishers.headless.UI.UIProperty.e(contextRequireContext2);
            new com.onetrust.otpublishers.headless.UI.UIProperty.t(iA, contextRequireContext2);
            Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
            Context context = this.f;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = q;
            e0 e0VarK = eVar2.k();
            com.onetrust.otpublishers.headless.cmp.e eVar3 = new com.onetrust.otpublishers.headless.cmp.e(iA, context);
            Intrinsics.checkNotNullParameter(jSONObject, "vendorDetailApiUIData");
            Intrinsics.checkNotNullParameter(aVar4, "pcData");
            e0 e0VarD = eVar3.d(jSONObject, true, aVar4);
            aVar4.m = e0VarD;
            aVar4.m = com.onetrust.otpublishers.headless.UI.UIProperty.k.n(e0VarK, e0VarD, eVar2.d());
            Intrinsics.checkNotNullExpressionValue(aVar4, "getIllustrationsUIProperty(...)");
            this.k = aVar4.m;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = q;
            if (aVar5 != null && (zVar = aVar5.k) != null) {
                this.p = zVar;
            }
        }
        Context contextRequireContext3 = requireContext();
        int i = mi0.e.ot_iab_illustrations_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(contextRequireContext3) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(contextRequireContext3, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(mi0.d.iab_illustration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.iab_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.iab_illustration_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.h = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.iab_illustration_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.iab_illustration_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(mi0.d.iab_illustration_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.j = (LinearLayout) viewFindViewById6;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.iab_illustration_details_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.c = recyclerViewFindViewById;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = q;
        if (aVar6 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.a.b("IabIllustrations", aVar6.a, viewInflate);
        }
        this.m = new com.onetrust.otpublishers.headless.UI.Helper.m();
        a();
        JSONObject jSONObject2 = this.o;
        if (jSONObject2 != null) {
            String strOptString = jSONObject2.optString("groupName");
            TextView textView = this.b;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationGroupName");
                textView = null;
            }
            textView.setText(strOptString);
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationGroupName");
                textView2 = null;
            }
            r0.o0(textView2, true);
            JSONArray jSONArray = jSONObject2.has("iabIllustrations") ? jSONObject2.getJSONArray("iabIllustrations") : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = q;
            if (aVar7 != null && (str = aVar7.e) != null) {
                TextView textView3 = this.a;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationTitle");
                    textView3 = null;
                }
                textView3.setText(str);
                TextView textView4 = this.a;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationTitle");
                    textView4 = null;
                }
                r0.o0(textView4, true);
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArray) || ((aVar3 = q) != null && aVar3.j)) {
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                JSONArray jSONArray2 = jSONArray;
                Context context2 = this.f;
                if (context2 != null && (e0Var = this.k) != null && (aVar2 = q) != null) {
                    RecyclerView recyclerView = this.c;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("illustrationDetails");
                        recyclerView = null;
                    }
                    recyclerView.setLayoutManager(new LinearLayoutManager(context2));
                    RecyclerView recyclerView2 = this.c;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("illustrationDetails");
                        recyclerView2 = null;
                    }
                    String str2 = this.n;
                    if (str2 == null) {
                        str2 = "#000000";
                    }
                    recyclerView2.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.b(context2, jSONArray2, str2, this.k, this.l, e0Var, aVar2));
                }
            }
        }
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("illustrationDetailBack");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(this);
        return viewInflate;
    }
}
