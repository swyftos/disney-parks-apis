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
import androidx.appcompat.view.ContextThemeWrapper;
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
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/j;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPIllustrationDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPIllustrationDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPIllustrationDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
public final class ViewOnClickListenerC0102j extends BottomSheetDialogFragment implements View.OnClickListener {
    public static com.onetrust.otpublishers.headless.cmp.ui.datamodels.f q;
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public BottomSheetDialog d;
    public ImageView e;
    public Context f;
    public OTPublishersHeadlessSDK g;
    public RelativeLayout h;
    public RelativeLayout i;
    public LinearLayout j;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z k;
    public OTConfiguration l;
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l m;
    public String n;
    public JSONObject o;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u p;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.j$a */
    public static final class a {
        public static ViewOnClickListenerC0102j a(OTConfiguration oTConfiguration, JSONObject jSONObject, com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG, "string");
            Intrinsics.checkNotNullParameter(jSONObject, "groupJSON");
            Intrinsics.checkNotNullParameter(fVar, "pcData");
            ViewOnClickListenerC0102j viewOnClickListenerC0102j = new ViewOnClickListenerC0102j();
            Bundle bundle = new Bundle();
            bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            viewOnClickListenerC0102j.setArguments(bundle);
            viewOnClickListenerC0102j.l = oTConfiguration;
            viewOnClickListenerC0102j.o = jSONObject;
            ViewOnClickListenerC0102j.q = fVar;
            return viewOnClickListenerC0102j;
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c) {
        String str;
        if (textView == null || (str = c.c) == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
            String str2 = c.a.b;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                String str3 = str2.length() > 0 ? str2 : null;
                if (str3 != null) {
                    Intrinsics.checkNotNull(str3);
                    textView.setTextSize(Float.parseFloat(str3));
                }
            }
            if (this.m != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.a, this.l);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R$id.iab_illustration_detail_back) {
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m != null) {
            FragmentActivity activity = getActivity();
            BottomSheetDialog bottomSheetDialog = this.d;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.g == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.j$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ViewOnClickListenerC0102j.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006a  */
    /* JADX WARN: Code duplicated, block: B:12:0x006e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0074  */
    /* JADX WARN: Code duplicated, block: B:16:0x0085  */
    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2;
        String str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.f = getContext();
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.l);
        Context contextRequireContext = requireContext();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        ImageView imageView = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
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
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
        if (string2 != null && string2.length() > 0) {
            JSONObject jSONObject = new JSONObject(string2);
            Context contextRequireContext2 = requireContext();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D d = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.D(contextRequireContext2);
            Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
            Context context = this.f;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = q;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVarC = d.c();
            com.onetrust.otpublishers.headless.cmp.f fVar4 = new com.onetrust.otpublishers.headless.cmp.f(iA, context);
            Intrinsics.checkNotNullParameter(jSONObject, "vendorDetailApiUIData");
            Intrinsics.checkNotNullParameter(fVar3, "pcData");
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVarA = fVar4.a(jSONObject, true, fVar3);
            fVar3.m = zVarA;
            fVar3.m = com.onetrust.otpublishers.headless.cmp.ui.uiproperty.f.a(zVarC, zVarA, d.b());
            Intrinsics.checkNotNullExpressionValue(fVar3, "getIllustrationsUIProperty(...)");
            this.k = fVar3.m;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar5 = q;
            if (fVar5 != null && (uVar = fVar5.k) != null) {
                this.p = uVar;
            }
        }
        Context contextRequireContext3 = requireContext();
        int i = R$layout.ot_iab_illustrations_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(contextRequireContext3) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext3, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R$id.iab_illustration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iab_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iab_illustration_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.h = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iab_illustration_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.iab_illustration_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iab_illustration_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.j = (LinearLayout) viewFindViewById6;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.iab_illustration_details_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.c = recyclerViewFindViewById;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar6 = q;
        if (fVar6 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.a.a("IabIllustrations", fVar6.a, viewInflate);
        }
        this.m = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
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
            ViewCompat.setAccessibilityHeading(textView2, true);
            JSONArray jSONArray = jSONObject2.has("iabIllustrations") ? jSONObject2.getJSONArray("iabIllustrations") : null;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar7 = q;
            if (fVar7 != null && (str = fVar7.e) != null) {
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
                ViewCompat.setAccessibilityHeading(textView4, true);
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) || ((fVar2 = q) != null && fVar2.j)) {
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                JSONArray jSONArray2 = jSONArray;
                Context context2 = this.f;
                if (context2 != null && (zVar = this.k) != null && (fVar = q) != null) {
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
                    recyclerView2.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.b(context2, jSONArray2, str2, this.k, this.l, zVar, fVar));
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static final void a(final ViewOnClickListenerC0102j viewOnClickListenerC0102j, DialogInterface dialogInterface) {
        String str;
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0102j, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        viewOnClickListenerC0102j.d = bottomSheetDialog;
        ?? r2 = bottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            r2 = 0;
        }
        if (viewOnClickListenerC0102j.m != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(viewOnClickListenerC0102j.getActivity(), (BottomSheetDialog) r2);
        }
        r2.setCancelable(false);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = q;
        if (fVar != null && (str = fVar.e) != null) {
            r2.setTitle(str);
        }
        r2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.j$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return ViewOnClickListenerC0102j.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean a(ViewOnClickListenerC0102j viewOnClickListenerC0102j, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0102j, "this$0");
        if (!com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(i, keyEvent)) {
            return false;
        }
        viewOnClickListenerC0102j.dismiss();
        return false;
    }

    public final void a() {
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.z zVar = this.k;
            if (zVar != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cD = zVar.d();
                Intrinsics.checkNotNullExpressionValue(cD, "getDetailsSummaryDescriptionTextProperty(...)");
                String strC = cD.c();
                if (strC != null) {
                    this.n = strC;
                }
                String strB = zVar.b();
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVarA = zVar.a();
                if (jVarA != null) {
                    String strA = jVarA.a();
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
                    imageView2.setContentDescription(jVarA.b());
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.p;
                if (uVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
                    uVar = null;
                }
                if (uVar != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cF = uVar.F();
                    Intrinsics.checkNotNullExpressionValue(cF, "getSummaryTitleTextProperty(...)");
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cX = uVar.x();
                    Intrinsics.checkNotNullExpressionValue(cX, "getPurposeItemTextProperty(...)");
                    TextView textView2 = this.a;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationTitle");
                        textView2 = null;
                    }
                    a(textView2, cF);
                    TextView textView3 = this.b;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationGroupName");
                    } else {
                        textView = textView3;
                    }
                    a(textView, cX);
                }
            }
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "Error while applying styles to Illustration details, err : " + e.getMessage());
        }
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.g = oTPublishersHeadlessSDK;
    }
}
