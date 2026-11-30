package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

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
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.z;
import com.onetrust.otpublishers.headless.cmp.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/d;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class d extends BottomSheetDialogFragment implements View.OnClickListener {
    public static com.onetrust.otpublishers.headless.cmp.ui.datamodels.a q;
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
    public z k;
    public OTConfiguration l;
    public n m;
    public String n;
    public JSONObject o;
    public u p;

    public static final class a {
        public static d a(OTConfiguration oTConfiguration, JSONObject jSONObject, com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG, LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING);
            Intrinsics.checkNotNullParameter(jSONObject, "groupJSON");
            Intrinsics.checkNotNullParameter(aVar, "pcData");
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putString(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            dVar.setArguments(bundle);
            dVar.l = oTConfiguration;
            dVar.o = jSONObject;
            d.q = aVar;
            return dVar;
        }
    }

    public final void a(TextView textView, C c) {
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
            n.a(textView, c.b);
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
                n.a(textView, c.a, this.l);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.iab_illustration_detail_back) {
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
            n.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (this.g == null) {
            dismiss();
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                d.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006b  */
    /* JADX WARN: Code duplicated, block: B:12:0x006f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0075  */
    /* JADX WARN: Code duplicated, block: B:16:0x0086  */
    /* JADX WARN: Code duplicated, block: B:17:0x0092  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        z zVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3;
        String str;
        u uVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.f = getContext();
        int iA = n.a(requireContext(), this.l);
        Context contextRequireContext = requireContext();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        ImageView imageView = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
        if (string2 != null && string2.length() > 0) {
            JSONObject jSONObject = new JSONObject(string2);
            Context contextRequireContext2 = requireContext();
            E e = new E(contextRequireContext2);
            new o(iA, contextRequireContext2);
            Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
            Context context = this.f;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = q;
            z zVarF = e.f();
            com.onetrust.otpublishers.headless.cmp.e eVar2 = new com.onetrust.otpublishers.headless.cmp.e(iA, context);
            Intrinsics.checkNotNullParameter(jSONObject, "vendorDetailApiUIData");
            Intrinsics.checkNotNullParameter(aVar4, "pcData");
            z zVarA = eVar2.a(jSONObject, true, aVar4);
            aVar4.m = zVarA;
            aVar4.m = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(zVarF, zVarA, e.b());
            Intrinsics.checkNotNullExpressionValue(aVar4, "getIllustrationsUIProperty(...)");
            this.k = aVar4.m;
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = q;
            if (aVar5 != null && (uVar = aVar5.k) != null) {
                this.p = uVar;
            }
        }
        Context contextRequireContext3 = requireContext();
        int i = R.layout.ot_iab_illustrations_details_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(contextRequireContext3) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext3, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.iab_illustration_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.iab_group_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.iab_illustration_detail_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.h = (RelativeLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.iab_illustration_detail_RL);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.iab_illustration_detail_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.iab_illustration_linearLyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.j = (LinearLayout) viewFindViewById6;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.iab_illustration_details_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.c = recyclerViewFindViewById;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = q;
        if (aVar6 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.a.a("IabIllustrations", aVar6.a, viewInflate);
        }
        this.m = new n();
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
                ViewCompat.setAccessibilityHeading(textView4, true);
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) || ((aVar3 = q) != null && aVar3.j)) {
                if (jSONArray == null) {
                    jSONArray = new JSONArray();
                }
                JSONArray jSONArray2 = jSONArray;
                Context context2 = this.f;
                if (context2 != null && (zVar = this.k) != null && (aVar2 = q) != null) {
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
                    recyclerView2.setAdapter(new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.b(context2, jSONArray2, str2, this.k, this.l, zVar, aVar2));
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

    public static final void a(final d dVar, DialogInterface dialogInterface) {
        String str;
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        dVar.d = bottomSheetDialog;
        if (bottomSheetDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog = null;
        }
        if (dVar.m != null) {
            n.a(dVar.getActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = q;
        if (aVar != null && (str = aVar.e) != null) {
            bottomSheetDialog.setTitle(str);
        }
        bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.d$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return d.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean a(d dVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(i, keyEvent)) {
            return false;
        }
        dVar.dismiss();
        return false;
    }

    public final void a() {
        try {
            z zVar = this.k;
            if (zVar != null) {
                C cD = zVar.d();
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
                j jVarA = zVar.a();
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
                u uVar = this.p;
                if (uVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcUIProperty");
                    uVar = null;
                }
                if (uVar != null) {
                    C cE = uVar.E();
                    Intrinsics.checkNotNullExpressionValue(cE, "getSummaryTitleTextProperty(...)");
                    C cW = uVar.w();
                    Intrinsics.checkNotNullExpressionValue(cW, "getPurposeItemTextProperty(...)");
                    TextView textView2 = this.a;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationTitle");
                        textView2 = null;
                    }
                    a(textView2, cE);
                    TextView textView3 = this.b;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("iabIllustrationGroupName");
                    } else {
                        textView = textView3;
                    }
                    a(textView, cW);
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
