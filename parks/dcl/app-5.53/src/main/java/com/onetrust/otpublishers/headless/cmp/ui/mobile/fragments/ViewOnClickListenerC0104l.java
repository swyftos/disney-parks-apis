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
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/l;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPPCFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1000:1\n1#2:1001\n*E\n"})
public final class ViewOnClickListenerC0104l extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public static final /* synthetic */ int $r8$clinit = 0;
    public n A;
    public C0094b B;
    public OTConfiguration D;
    public com.onetrust.otpublishers.headless.cmp.ui.helper.l E;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s F;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u G;
    public View H;
    public View I;
    public View J;
    public View K;
    public View L;
    public View M;
    public TextView N;
    public TextView O;
    public TextView P;
    public View Q;
    public View R;
    public int S;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f U;
    public LinearLayout V;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public RecyclerView k;
    public Button l;
    public Button m;
    public Button n;
    public BottomSheetDialog o;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public TextView s;
    public Button t;
    public RelativeLayout u;
    public Context v;
    public LinearLayout w;
    public LinearLayout x;
    public OTPublishersHeadlessSDK y;
    public v z;
    public com.onetrust.otpublishers.headless.Internal.Event.a C = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public JSONObject T = new JSONObject();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l$a */
    public static final class a {
        public static void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.s sVar) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (sVar == null) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            } else if (sVar.a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l$b */
    @SourceDebugExtension({"SMAP\nOTCMPPCFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCFragment$onViewCreated$1$callback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1000:1\n1#2:1001\n*E\n"})
    public static final class b implements OTCallback {
        public final /* synthetic */ SharedPreferences b;
        public final /* synthetic */ Context c;

        public b(SharedPreferences sharedPreferences, Context context) {
            this.b = sharedPreferences;
            this.c = context;
        }

        public static final void a(ViewOnClickListenerC0104l viewOnClickListenerC0104l) {
            Intrinsics.checkNotNullParameter(viewOnClickListenerC0104l, "this$0");
            Context context = viewOnClickListenerC0104l.v;
            if (context != null) {
                com.onetrust.otpublishers.headless.cmp.h.a(context, viewOnClickListenerC0104l);
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0086  */
        /* JADX WARN: Code duplicated, block: B:18:0x008a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0090  */
        /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:23:0x00ac  */
        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(OTResponse oTResponse) {
            FragmentActivity activity;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
            Intrinsics.checkNotNullParameter(oTResponse, "otErrorResponse");
            if (!ViewOnClickListenerC0104l.this.isAdded() || (activity = ViewOnClickListenerC0104l.this.getActivity()) == null || activity.isFinishing()) {
                OTLogger.a("OTCMP", 3, "OTCMPPCFragment: Fragment not in valid state, skipping error handling");
                return;
            }
            Context context = this.c;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
            boolean z2 = true;
            View view = null;
            if (z) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    gVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        gVar = null;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    gVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = gVar;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            Intrinsics.checkNotNull(sharedPreferences);
            String string3 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
            JSONObject jSONObject = (string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3);
            String string4 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
            String str = string4 != null ? string4 : "";
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) || str.length() == 0) {
                OTLogger.a("OTCMP", 5, "OTCMPPCFragment: Network fetch failed and no cached data available.");
                ViewOnClickListenerC0104l.this.getClass();
                if (ViewOnClickListenerC0104l.this.getView() != null) {
                    LinearLayout linearLayout = ViewOnClickListenerC0104l.this.V;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    } else {
                        view = linearLayout;
                    }
                    view.setVisibility(8);
                }
                ViewOnClickListenerC0104l.this.dismissAllowingStateLoss();
                View view2 = ViewOnClickListenerC0104l.this.getView();
                if (view2 != null) {
                    final ViewOnClickListenerC0104l viewOnClickListenerC0104l = ViewOnClickListenerC0104l.this;
                    view2.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewOnClickListenerC0104l.b.a(viewOnClickListenerC0104l);
                        }
                    });
                    return;
                }
                return;
            }
            OTLogger.a("OTCMP", 4, "OTCMPPCFragment: Network fetch failed. Falling back to cached/offline PC data.");
            View view3 = ViewOnClickListenerC0104l.this.getView();
            if (view3 == null) {
                return;
            }
            LinearLayout linearLayout2 = ViewOnClickListenerC0104l.this.V;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            RelativeLayout relativeLayout = ViewOnClickListenerC0104l.this.u;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
            } else {
                view = relativeLayout;
            }
            view.setVisibility(0);
            ViewOnClickListenerC0104l.this.a(this.b, view3);
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(OTResponse oTResponse) {
            FragmentActivity activity;
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            if (!ViewOnClickListenerC0104l.this.isAdded() || !ViewOnClickListenerC0104l.this.isResumed() || (activity = ViewOnClickListenerC0104l.this.getActivity()) == null || activity.isFinishing()) {
                OTLogger.a("OTCMP", 3, "OTCMPPCFragment: Fragment not in valid state, skipping UI update");
                return;
            }
            View view = ViewOnClickListenerC0104l.this.getView();
            if (view == null) {
                return;
            }
            LinearLayout linearLayout = ViewOnClickListenerC0104l.this.V;
            RelativeLayout relativeLayout = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout2 = ViewOnClickListenerC0104l.this.u;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(0);
            this.b.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
            ViewOnClickListenerC0104l.this.a(this.b, view);
        }
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c) {
        textView.setVisibility(c.f);
        String str = c.e;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            c.f = 8;
        }
        if (c.f == 0) {
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(requireContext(), textView, c.e);
            }
            String str2 = c.c;
            if (str2 != null && str2.length() != 0) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.b);
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c.a.b)) {
                String str3 = c.a.b;
                textView.setTextSize(str3 != null ? Float.parseFloat(str3) : 12.0f);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(textView, c.a, this.D);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:232:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:234:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:235:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:238:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:239:0x04f6  */
    @SuppressLint({"WrongConstant"})
    public final void b() {
        int i;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        TextView textView;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar;
        String str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
        if (uVar != null) {
            String strD = uVar.d();
            if (strD != null && strD.length() != 0) {
                String strD2 = uVar.d();
                RelativeLayout relativeLayout = this.u;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strD2));
                View view = this.k;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    view = null;
                }
                view.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strD2));
                LinearLayout linearLayout = this.w;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-1, strD2));
                OTLogger.a("OT_Automation", "BG color PC: " + strD2);
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cF = uVar.F();
            Intrinsics.checkNotNullExpressionValue(cF, "getSummaryTitleTextProperty(...)");
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView2 = null;
            }
            a(textView2, cF);
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView3 = null;
            }
            ViewCompat.setAccessibilityHeading(textView3, true);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE = uVar.E();
            Intrinsics.checkNotNullExpressionValue(cE, "getSummaryTitleDescriptionTextProperty(...)");
            TextView textView4 = this.a;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                textView4 = null;
            }
            a(textView4, cE);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB = uVar.w().b();
            Intrinsics.checkNotNullExpressionValue(cB, "getLinkTextProperty(...)");
            TextView textView5 = this.e;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView5 = null;
            }
            a(textView5, cB);
            TextView textView6 = this.e;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView6 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView6, uVar.w().a());
            String strR = uVar.r();
            if (strR != null && strR.length() != 0) {
                TextView textView7 = this.e;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                    textView7 = null;
                }
                textView7.setContentDescription(uVar.w().b().b() + ". " + uVar.r() + ". " + uVar.u());
            }
            TextView textView8 = this.e;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView8 = null;
            }
            a.a(textView8, this.F);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cM = uVar.M();
            Intrinsics.checkNotNullExpressionValue(cM, "getVendorSdkTitleTextProperty(...)");
            TextView textView9 = this.O;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView9 = null;
            }
            a(textView9, cM);
            TextView textView10 = this.O;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView10 = null;
            }
            ViewCompat.setAccessibilityHeading(textView10, true);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB2 = uVar.L().b();
            Intrinsics.checkNotNullExpressionValue(cB2, "getLinkTextProperty(...)");
            TextView textView11 = this.d;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView11 = null;
            }
            a(textView11, cB2);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB3 = uVar.D().b();
            Intrinsics.checkNotNullExpressionValue(cB3, "getLinkTextProperty(...)");
            TextView textView12 = this.P;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView12 = null;
            }
            a(textView12, cB3);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cY = uVar.y();
            Intrinsics.checkNotNullExpressionValue(cY, "getPurposeTitleTextProperty(...)");
            TextView textView13 = this.c;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterPreferencesText");
                textView13 = null;
            }
            a(textView13, cY);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cY2 = uVar.y();
            Intrinsics.checkNotNullExpressionValue(cY2, "getPurposeTitleTextProperty(...)");
            View view2 = this.K;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceListTopDivider");
                view2 = null;
            }
            view2.setVisibility(cY2.f);
            TextView textView14 = this.c;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterPreferencesText");
                textView14 = null;
            }
            ViewCompat.setAccessibilityHeading(textView14, true);
            TextView textView15 = this.d;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView15 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView15, uVar.v());
            TextView textView16 = this.P;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView16 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(textView16, uVar.v());
            String strB = uVar.B();
            if (strB != null && strB.length() != 0) {
                TextView textView17 = this.d;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView17 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(textView17, strB);
                TextView textView18 = this.P;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                    textView18 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(textView18, strB);
                ImageView imageView = this.r;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("copyDsID");
                    imageView = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(imageView, strB);
            }
            a();
            C0150c c0150cA = uVar.a();
            Intrinsics.checkNotNullExpressionValue(c0150cA, "getAcceptAllButtonProperty(...)");
            Button button = this.l;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                button = null;
            }
            a(c0150cA, button);
            C0150c c0150cA2 = uVar.A();
            Intrinsics.checkNotNullExpressionValue(c0150cA2, "getRejectAllButtonProperty(...)");
            Button button2 = this.n;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                button2 = null;
            }
            a(c0150cA2, button2);
            C0150c c0150cF = uVar.f();
            Intrinsics.checkNotNullExpressionValue(c0150cF, "getConfirmMyChoiceProperty(...)");
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnConfirmChoices");
                button3 = null;
            }
            a(c0150cF, button3);
            C0150c c0150cA3 = uVar.a();
            Intrinsics.checkNotNullExpressionValue(c0150cA3, "getAcceptAllButtonProperty(...)");
            C0150c c0150cA4 = uVar.A();
            Intrinsics.checkNotNullExpressionValue(c0150cA4, "getRejectAllButtonProperty(...)");
            C0150c c0150cF2 = uVar.f();
            Intrinsics.checkNotNullExpressionValue(c0150cF2, "getConfirmMyChoiceProperty(...)");
            a(c0150cA3, c0150cA4, c0150cF2);
            C0151d c0151dE = uVar.e();
            Intrinsics.checkNotNullExpressionValue(c0151dE, "getCloseButtonProperty(...)");
            ImageView imageView2 = this.p;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closePrefCenter");
                imageView2 = null;
            }
            TextView textView19 = this.s;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeTextView");
                textView19 = null;
            }
            Button button4 = this.t;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeTextButtonView");
                button4 = null;
            }
            imageView2.setVisibility(c0151dE.h.c);
            imageView2.setContentDescription(c0151dE.h.b());
            button4.setVisibility(c0151dE.i.l);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar = c0151dE.h;
            if (jVar.c == 0 && (str = jVar.a) != null && str.length() != 0) {
                imageView2.getDrawable().setTint(Color.parseColor(c0151dE.h.a));
            } else if (c0151dE.g) {
                textView19.setVisibility(0);
                textView19.setText(c0151dE.i.g);
                textView19.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-12303292, c0151dE.i.c));
                a.a(textView19, this.F);
                String str2 = c0151dE.i.g;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
                textView19.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, uVar2 != null ? uVar2.b0 : null));
            } else {
                int i2 = c0151dE.i.l;
                if (i2 == 0) {
                    button4.setVisibility(i2);
                    C0150c c0150c = c0151dE.i;
                    Intrinsics.checkNotNullExpressionValue(c0150c, "getButtonProperty(...)");
                    button4.setText(c0150c.g);
                    String str3 = c0150c.c;
                    if (str3 != null && str3.length() != 0) {
                        button4.setTextColor(Color.parseColor(c0150c.c));
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.a.b)) {
                        String str4 = c0150c.a.b;
                        button4.setTextSize(str4 != null ? Float.parseFloat(str4) : 16.0f);
                    }
                    if (this.E != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(button4, c0150c.a, this.D);
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), button4, c0150c, c0150c.b, c0150c.d);
                }
            }
            View view3 = this.L;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navDivider");
                view3 = null;
            }
            view3.setVisibility((!c0151dE.g && c0151dE.f == 8 && c0151dE.i.l == 8) ? 8 : 0);
            Context context = this.v;
            if (context != null) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                if (oTPublishersHeadlessSDK != null) {
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
                    OTConfiguration oTConfiguration = this.D;
                    JSONArray jSONArrayG = new com.onetrust.otpublishers.headless.cmp.b(context).g();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.U;
                    if (fVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                        fVar = null;
                    }
                    i = 8;
                    dVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d(context, oTPublishersHeadlessSDK, aVar2, this, oTConfiguration, jSONArrayG, fVar);
                } else {
                    i = 8;
                    dVar = null;
                }
                JSONObject jSONObject = com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d.m;
                com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d.a.a(this.T);
                RecyclerView recyclerView = this.k;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                recyclerView.setAdapter(dVar);
            } else {
                i = 8;
            }
            c();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.G;
            if (uVar3 != null && uVar3.Y) {
                View view4 = this.M;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
                    view4 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(view4);
                View view5 = this.H;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorListTopDivider");
                    view5 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(view5);
                View view6 = this.I;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButtonTopDivider");
                    view6 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(view6);
                View view7 = this.J;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
                    view7 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(view7);
            }
            TextView textView20 = this.d;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView20 = null;
            }
            if (textView20.getVisibility() != 0) {
                View view8 = this.R;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorListLinkLineBreak");
                    view8 = null;
                }
                view8.setVisibility(i);
            }
            TextView textView21 = this.O;
            if (textView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView21 = null;
            }
            if (textView21.getVisibility() == i) {
                View view9 = this.Q;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionLineBreak");
                    view9 = null;
                }
                view9.setVisibility(i);
            }
            TextView textView22 = this.P;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView22 = null;
            }
            if (textView22.getVisibility() == i) {
                View view10 = this.R;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorListLinkLineBreak");
                    view10 = null;
                }
                view10.setVisibility(i);
                TextView textView23 = this.d;
                if (textView23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView23 = null;
                }
                if (textView23.getVisibility() != 0) {
                    TextView textView24 = this.O;
                    if (textView24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                        textView24 = null;
                    }
                    textView24.setVisibility(i);
                    View view11 = this.Q;
                    if (view11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionLineBreak");
                        view11 = null;
                    }
                    view11.setVisibility(i);
                    View view12 = this.J;
                    if (view12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
                        view12 = null;
                    }
                    view12.setVisibility(i);
                }
            }
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Intrinsics.checkNotNullParameter(contextRequireContext, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(contextRequireContext));
            Intrinsics.checkNotNull(contextRequireContext);
            SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext, sharedPreferences, string);
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        z = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar = null;
                    } else {
                        z2 = z;
                        aVar = null;
                    }
                }
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z = false;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z = false;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    z2 = z;
                    aVar = null;
                    gVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = gVar;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            JSONArray jSONArray = new JSONArray();
            String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
            if (string3 != null && string3.length() != 0) {
                jSONArray = new JSONArray(string3);
            }
            if (jSONArray.length() == 0) {
                TextView textView25 = this.P;
                if (textView25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                    textView25 = null;
                }
                textView25.setVisibility(i);
            }
            TextView textView26 = this.N;
            if (textView26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
                textView26 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.a.a(textView26, this.D, this.G);
            if (StringsKt.equals(uVar.V, "true", true)) {
                TextView textView27 = this.f;
                if (textView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdTitle");
                    textView27 = null;
                }
                a(uVar, textView27);
                TextView textView28 = this.j;
                if (textView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDescription");
                    textView28 = null;
                }
                a(uVar, textView28);
                TextView textView29 = this.g;
                if (textView29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsId");
                    textView29 = null;
                }
                a(uVar, textView29);
            } else {
                TextView textView30 = this.f;
                if (textView30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdTitle");
                    textView30 = null;
                }
                textView30.setVisibility(i);
                TextView textView31 = this.g;
                if (textView31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsId");
                    textView31 = null;
                }
                textView31.setVisibility(i);
                TextView textView32 = this.j;
                if (textView32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDescription");
                    textView32 = null;
                }
                textView32.setVisibility(i);
                ImageView imageView3 = this.r;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("copyDsID");
                    imageView3 = null;
                }
                imageView3.setVisibility(i);
                View view13 = this.M;
                if (view13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
                    view13 = null;
                }
                view13.setVisibility(i);
            }
            TextView textView33 = this.i;
            if (textView33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeStampTitle");
                textView33 = null;
            }
            a(uVar, textView33);
            TextView textView34 = this.h;
            if (textView34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeStamp");
                textView = null;
            } else {
                textView = textView34;
            }
            a(uVar, textView);
        }
    }

    public final void c() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
        View view = null;
        String strQ = uVar != null ? uVar.q() : null;
        OTLogger.a("OT_Automation", "setSectionDividerColor PC: " + strQ);
        View view2 = this.H;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorListTopDivider");
            view2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view2, strQ);
        View view3 = this.I;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButtonTopDivider");
            view3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view3, strQ);
        View view4 = this.Q;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionLineBreak");
            view4 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view4, strQ);
        View view5 = this.R;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorListLinkLineBreak");
            view5 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view5, strQ);
        View view6 = this.J;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
            view6 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view6, strQ);
        View view7 = this.K;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceListTopDivider");
            view7 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view7, strQ);
        View view8 = this.M;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
        } else {
            view = view8;
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.b(view, strQ);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01be  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e4  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        boolean z = true;
        if (id == R$id.btn_allow_all) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(8), this.C);
            }
            a(OTConsentInteractionType.PC_ALLOW_ALL);
            a(1, false);
            return;
        }
        if (id == R$id.btn_confirm_choices) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(10), this.C);
            }
            a(OTConsentInteractionType.PC_CONFIRM);
            a(1, false);
            return;
        }
        if (id == R$id.close_pc || id == R$id.close_pc_text || id == R$id.close_pc_button) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.y;
            if (oTPublishersHeadlessSDK3 != null) {
                oTPublishersHeadlessSDK3.resetUpdatedConsent();
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6), this.C);
            }
            a(2, true);
            return;
        }
        if (id == R$id.btn_reject_PC) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.y;
            if (oTPublishersHeadlessSDK4 != null) {
                oTPublishersHeadlessSDK4.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(9), this.C);
            }
            a(OTConsentInteractionType.PC_REJECT_ALL);
            a(1, false);
            return;
        }
        if (id == R$id.view_all_vendors) {
            v vVar = this.z;
            if ((vVar != null && vVar.isAdded()) || getActivity() == null) {
                OTLogger.a("OTCMPPC", 6, "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            v vVar2 = this.z;
            if (vVar2 != null) {
                vVar2.setArguments(bundle);
            }
            v vVar3 = this.z;
            if (vVar3 != null) {
                vVar3.f = this;
            }
            if (vVar3 != null) {
                vVar3.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(vVar3), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.C);
                return;
            }
            return;
        }
        if (id == R$id.cookie_policy_link) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
            if (uVar == null || (lVar = uVar.Q) == null || (str = lVar.b) == null) {
                return;
            }
            com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str);
            return;
        }
        if (id == R$id.text_copy) {
            Context contextRequireContext = requireContext();
            TextView textView = this.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dsId");
                textView = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(contextRequireContext, textView, uVar2 != null ? uVar2.q : null);
            return;
        }
        if (id == R$id.view_all_sdks) {
            n nVar = this.A;
            if ((nVar != null && nVar.isAdded()) || getActivity() == null) {
                OTLogger.a("OTCMPPC", 6, "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            Context context = this.v;
            if (context != null) {
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        gVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            gVar = null;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
                String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
                if (strA != null && strA.length() != 0) {
                    new JSONObject(strA);
                }
                if (string2 != null && string2.length() != 0) {
                    new JSONObject(string2);
                }
                JSONArray jSONArray = new JSONArray();
                String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
                if (string3 != null && string3.length() != 0) {
                    jSONArray = new JSONArray(string3);
                }
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.a(jSONArray).isEmpty();
                bundle2.putString("OT_GROUP_ID_LIST", com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.a(jSONArray).toString());
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.G;
            bundle2.putString("sdkLevelOptOutShow", uVar3 != null ? uVar3.h : null);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.G;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = uVar4 != null ? uVar4.H : null;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", c != null ? c.e : null);
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", c != null ? c.c : null);
            n nVar2 = this.A;
            if (nVar2 != null) {
                nVar2.setArguments(bundle2);
                nVar2.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(nVar2), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.E != null) {
            FragmentActivity activity = getActivity();
            BottomSheetDialog bottomSheetDialog = this.o;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        Context applicationContext;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.y == null) {
            this.y = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ViewOnClickListenerC0104l.a(this.f$0, dialogOnCreateDialog, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        this.v = context;
        if (context == null) {
            return getView();
        }
        this.E = new com.onetrust.otpublishers.headless.cmp.ui.helper.l();
        View viewA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), layoutInflater, viewGroup, R$layout.fragment_ot_pc);
        if (viewA != null) {
            RecyclerView recyclerViewFindViewById = viewA.findViewById(R$id.preferences_list);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            RecyclerView recyclerView = recyclerViewFindViewById;
            this.k = recyclerView;
            ImageView imageView = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setHasFixedSize(true);
            RecyclerView recyclerView2 = this.k;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
            RecyclerView recyclerView3 = this.k;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setNestedScrollingEnabled(false);
            View viewFindViewById = viewA.findViewById(R$id.pc_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.u = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = viewA.findViewById(R$id.footer_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.w = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = viewA.findViewById(R$id.allow_all_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.x = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = viewA.findViewById(R$id.main_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.b = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewA.findViewById(R$id.preferences_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.c = (TextView) viewFindViewById5;
            View viewFindViewById6 = viewA.findViewById(R$id.btn_confirm_choices);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.m = (Button) viewFindViewById6;
            View viewFindViewById7 = viewA.findViewById(R$id.main_info_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.a = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewA.findViewById(R$id.close_pc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.p = (ImageView) viewFindViewById8;
            View viewFindViewById9 = viewA.findViewById(R$id.close_pc_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.s = (TextView) viewFindViewById9;
            View viewFindViewById10 = viewA.findViewById(R$id.close_pc_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.t = (Button) viewFindViewById10;
            View viewFindViewById11 = viewA.findViewById(R$id.ot_pc_vendor_sdk_list_section_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.O = (TextView) viewFindViewById11;
            View viewFindViewById12 = viewA.findViewById(R$id.view_all_sdks);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.P = (TextView) viewFindViewById12;
            View viewFindViewById13 = viewA.findViewById(R$id.ot_pc_vendor_sdk_list_header_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.Q = viewFindViewById13;
            View viewFindViewById14 = viewA.findViewById(R$id.ot_pc_vendor_list_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.R = viewFindViewById14;
            View viewFindViewById15 = viewA.findViewById(R$id.view_all_vendors);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.d = (TextView) viewFindViewById15;
            View viewFindViewById16 = viewA.findViewById(R$id.btn_reject_PC);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            this.n = (Button) viewFindViewById16;
            View viewFindViewById17 = viewA.findViewById(R$id.btn_allow_all);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            this.l = (Button) viewFindViewById17;
            View viewFindViewById18 = viewA.findViewById(R$id.cookie_policy_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            this.e = (TextView) viewFindViewById18;
            View viewFindViewById19 = viewA.findViewById(R$id.pc_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
            this.q = (ImageView) viewFindViewById19;
            View viewFindViewById20 = viewA.findViewById(R$id.text_copy);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
            this.r = (ImageView) viewFindViewById20;
            View viewFindViewById21 = viewA.findViewById(R$id.ot_pc_vendor_sdk_list_section_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
            this.H = viewFindViewById21;
            View viewFindViewById22 = viewA.findViewById(R$id.dsId_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
            this.M = viewFindViewById22;
            View viewFindViewById23 = viewA.findViewById(R$id.ot_pc_allow_all_layout_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
            this.I = viewFindViewById23;
            View viewFindViewById24 = viewA.findViewById(R$id.ot_pc_preferences_header_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
            this.J = viewFindViewById24;
            View viewFindViewById25 = viewA.findViewById(R$id.ot_pc_preferences_list_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
            this.K = viewFindViewById25;
            View viewFindViewById26 = viewA.findViewById(R$id.pc_title_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
            this.L = viewFindViewById26;
            View viewFindViewById27 = viewA.findViewById(R$id.dsid_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
            this.f = (TextView) viewFindViewById27;
            View viewFindViewById28 = viewA.findViewById(R$id.dsid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
            this.g = (TextView) viewFindViewById28;
            View viewFindViewById29 = viewA.findViewById(R$id.time_stamp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
            this.h = (TextView) viewFindViewById29;
            View viewFindViewById30 = viewA.findViewById(R$id.time_stamp_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
            this.i = (TextView) viewFindViewById30;
            View viewFindViewById31 = viewA.findViewById(R$id.dsid_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
            this.j = (TextView) viewFindViewById31;
            View viewFindViewById32 = viewA.findViewById(R$id.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
            this.N = (TextView) viewFindViewById32;
            View viewFindViewById33 = viewA.findViewById(R$id.progress_circular_pc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
            this.V = (LinearLayout) viewFindViewById33;
            if (this.E != null) {
                LinearLayout linearLayout = this.w;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(linearLayout, requireContext());
            }
            Button button = this.l;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                button = null;
            }
            button.setOnClickListener(this);
            ImageView imageView2 = this.p;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closePrefCenter");
                imageView2 = null;
            }
            imageView2.setOnClickListener(this);
            TextView textView = this.s;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeTextView");
                textView = null;
            }
            textView.setOnClickListener(this);
            Button button2 = this.t;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeTextButtonView");
                button2 = null;
            }
            button2.setOnClickListener(this);
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnConfirmChoices");
                button3 = null;
            }
            button3.setOnClickListener(this);
            Button button4 = this.n;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                button4 = null;
            }
            button4.setOnClickListener(this);
            TextView textView2 = this.e;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView2 = null;
            }
            textView2.setOnClickListener(this);
            TextView textView3 = this.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView3 = null;
            }
            textView3.setOnClickListener(this);
            TextView textView4 = this.P;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView4 = null;
            }
            textView4.setOnClickListener(this);
            ImageView imageView3 = this.r;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("copyDsID");
            } else {
                imageView = imageView3;
            }
            imageView.setOnClickListener(this);
        }
        return viewA;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        this.C = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    public final void onResume() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        super/*androidx.fragment.app.Fragment*/.onResume();
        Context context = this.v;
        if (context == null) {
            return;
        }
        LinearLayout linearLayout = this.V;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0 || com.onetrust.otpublishers.headless.cmp.h.i(context)) {
            return;
        }
        OTLogger.a("OTCMP", 3, "OTCMPPCFragment: Recovering from background - data available, hiding progress bar");
        LinearLayout linearLayout2 = this.V;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        RelativeLayout relativeLayout = this.u;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
            relativeLayout = null;
        }
        boolean z = false;
        relativeLayout.setVisibility(0);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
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
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                aVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        View view = getView();
        if (view != null) {
            a(sharedPreferences, view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x017c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0183  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    public final void onViewCreated(View view, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        boolean z2;
        LinearLayout linearLayout;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = this.v;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    gVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        gVar = null;
                    }
                }
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            if (com.onetrust.otpublishers.headless.cmp.h.i(context)) {
                String string2 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
                boolean z4 = string2 == null || string2.length() == 0;
                if (bundle != null && !z4) {
                    OTLogger.a("OTCMP", 3, "OTCMPPCFragment: Restored with cached PC data — skipping network call");
                    LinearLayout linearLayout2 = this.V;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(8);
                    RelativeLayout relativeLayout4 = this.u;
                    if (relativeLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                        relativeLayout3 = null;
                    } else {
                        relativeLayout3 = relativeLayout4;
                    }
                    relativeLayout3.setVisibility(0);
                    a(sharedPreferences, view);
                    super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
                    return;
                }
                b bVar = new b(sharedPreferences, context);
                LinearLayout linearLayout3 = this.V;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    linearLayout3 = null;
                }
                linearLayout3.setVisibility(0);
                RelativeLayout relativeLayout5 = this.u;
                if (relativeLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                    relativeLayout2 = null;
                } else {
                    relativeLayout2 = relativeLayout5;
                }
                relativeLayout2.setVisibility(8);
                com.onetrust.otpublishers.headless.cmp.api.a aVar3 = new com.onetrust.otpublishers.headless.cmp.api.a(context);
                String str = com.onetrust.otpublishers.headless.cmp.h.b;
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                Intrinsics.checkNotNullParameter(bVar, "callback");
                Intrinsics.checkNotNullParameter(str, "environment");
                aVar3.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar3, str, oTPublishersHeadlessSDK, bVar));
            } else {
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z5) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
                        gVar2 = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                        } else {
                            aVar2 = null;
                            gVar2 = null;
                            z2 = false;
                        }
                    }
                    z2 = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z2 = true;
                    } else {
                        aVar2 = null;
                        gVar2 = null;
                        z2 = false;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences2 = aVar2;
                } else if (z2) {
                    sharedPreferences2 = gVar2;
                }
                String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences2, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences2);
                String string4 = sharedPreferences2.getString("OT_CMP_LI_STATUS_MAP", null);
                if (strA != null && strA.length() != 0) {
                    new JSONObject(strA);
                }
                if (string4 != null && string4.length() != 0) {
                    new JSONObject(string4);
                }
                Intrinsics.checkNotNull(sharedPreferences2);
                String string5 = sharedPreferences2.getString("OT_CMP_PC_DATA", "");
                JSONObject jSONObject = (string5 == null || string5.length() == 0) ? new JSONObject() : new JSONObject(string5);
                String string6 = sharedPreferences2.getString("OT_CMP_VENDOR_DATA", "");
                String str2 = string6 != null ? string6 : "";
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) || str2.length() == 0) {
                    OTLogger.a("OTCMP", 5, "OTCMPPCFragment: No PC/Vendor data available. Dismissing UI.");
                    LinearLayout linearLayout4 = this.V;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        linearLayout = null;
                    } else {
                        linearLayout = linearLayout4;
                    }
                    linearLayout.setVisibility(8);
                    dismissAllowingStateLoss();
                } else {
                    OTLogger.a("OTCMP", 3, "OTCMPPCFragment: PC data available. Rendering UI.");
                    LinearLayout linearLayout5 = this.V;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                        linearLayout5 = null;
                    }
                    linearLayout5.setVisibility(8);
                    RelativeLayout relativeLayout6 = this.u;
                    if (relativeLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                        relativeLayout = null;
                    } else {
                        relativeLayout = relativeLayout6;
                    }
                    relativeLayout.setVisibility(0);
                    a(sharedPreferences, view);
                }
            }
        }
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
    }

    @SuppressLint({"WrongConstant"})
    public final void a(C0150c c0150c, Button button) {
        button.setText(c0150c.g);
        button.setVisibility(c0150c.l);
        String str = c0150c.c;
        if (str != null && str.length() != 0) {
            button.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.c));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.a.b)) {
            String str2 = c0150c.a.b;
            button.setTextSize(str2 != null ? Float.parseFloat(str2) : 16.0f);
        }
        if (this.E != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(button, c0150c.a, this.D);
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), button, c0150c, c0150c.b, c0150c.d);
    }

    public final View a(SharedPreferences sharedPreferences, View view) {
        LinearLayout linearLayout = this.V;
        RelativeLayout relativeLayout = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = this.u;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setVisibility(0);
        v.a aVar = v.n;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
        OTConfiguration oTConfiguration = this.D;
        aVar.getClass();
        v vVarA = v.a.a(aVar2, oTConfiguration);
        this.z = vVarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            vVarA.g = oTPublishersHeadlessSDK;
        }
        OTConfiguration oTConfiguration2 = this.D;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        n nVar = new n();
        nVar.setArguments(bundleBundleOf);
        nVar.d = oTConfiguration2;
        this.A = nVar;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
        if (oTPublishersHeadlessSDK2 != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
            nVar.c = oTPublishersHeadlessSDK2;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(this.v, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            this.S = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(requireContext(), this.D);
            String string = sharedPreferences.getString("OT_CMP_PC_DATA", "");
            if (string != null && string.length() != 0) {
                this.T = new JSONObject(string);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y yVar = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y(requireContext());
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = yVar.a(this.S, this.v, this.T);
                Intrinsics.checkNotNullExpressionValue(fVarA, "getOTPCProperty(...)");
                this.U = fVarA;
                this.G = fVarA.k;
                com.onetrust.otpublishers.headless.cmp.ui.a.a("OTCMPPC", fVarA.a, view);
                this.F = yVar.a.b();
                b();
            }
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.DialogInterface, java.lang.Object] */
    public static final void a(final ViewOnClickListenerC0104l viewOnClickListenerC0104l, Dialog dialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0104l, "this$0");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        Intrinsics.checkNotNull((Object) dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        viewOnClickListenerC0104l.o = (BottomSheetDialog) dialogInterface;
        ?? r0 = 0;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) viewOnClickListenerC0104l.getActivity(), "OT_PConCreateDialog") && viewOnClickListenerC0104l.E != null) {
            FragmentActivity fragmentActivityRequireActivity = viewOnClickListenerC0104l.requireActivity();
            BottomSheetDialog bottomSheetDialog = viewOnClickListenerC0104l.o;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(fragmentActivityRequireActivity, bottomSheetDialog);
        }
        BottomSheetDialog bottomSheetDialog2 = viewOnClickListenerC0104l.o;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setCancelable(false);
        BottomSheetDialog bottomSheetDialog3 = viewOnClickListenerC0104l.o;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog3 = null;
        }
        bottomSheetDialog3.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = viewOnClickListenerC0104l.G;
        if (uVar != null) {
            AppCompatDialog appCompatDialog = viewOnClickListenerC0104l.o;
            if (appCompatDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                appCompatDialog = null;
            }
            appCompatDialog.setTitle(uVar.j);
        }
        View viewFindViewById = dialog.findViewById(com.google.android.material.R$id.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) viewFindViewById).setBackgroundColor(Color.parseColor("#00000000"));
        BottomSheetDialog bottomSheetDialog4 = viewOnClickListenerC0104l.o;
        if (bottomSheetDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            r0 = bottomSheetDialog4;
        }
        r0.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.l$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return ViewOnClickListenerC0104l.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean a(ViewOnClickListenerC0104l viewOnClickListenerC0104l, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(viewOnClickListenerC0104l, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (viewOnClickListenerC0104l.E != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6), viewOnClickListenerC0104l.C);
        }
        viewOnClickListenerC0104l.a(2, true);
        return true;
    }

    public final void a(String str) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar.d = str;
        if (this.E != null) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(bVar, this.C);
        }
    }

    public final void a(C0150c c0150c, C0150c c0150c2, C0150c c0150c3) {
        int iA = c0150c.a();
        int iA2 = c0150c2.a();
        int iA3 = c0150c3.a();
        if ((iA != 0 && iA != -1) || ((iA2 != 0 && iA2 != -1) || (iA3 != 0 && iA3 != -1))) {
            LinearLayout linearLayout = null;
            try {
                OTLogger.a("OTCMPPC", "Reordering PC buttons as per admin configuration");
                HashMap map = new HashMap();
                Integer numValueOf = Integer.valueOf(iA);
                Button button = this.l;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                    button = null;
                }
                map.put(numValueOf, button);
                Integer numValueOf2 = Integer.valueOf(iA2);
                Button button2 = this.n;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                    button2 = null;
                }
                map.put(numValueOf2, button2);
                Integer numValueOf3 = Integer.valueOf(iA3);
                Button button3 = this.m;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnConfirmChoices");
                    button3 = null;
                }
                map.put(numValueOf3, button3);
                TreeMap treeMap = new TreeMap(map);
                LinearLayout linearLayout2 = this.x;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topButtonLyt");
                    linearLayout2 = null;
                }
                linearLayout2.removeAllViews();
                LinearLayout linearLayout3 = this.w;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout3 = null;
                }
                linearLayout3.removeAllViews();
                for (Map.Entry entry : treeMap.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    View view = (View) entry.getValue();
                    Intrinsics.checkNotNull(num);
                    if (num.intValue() < 10) {
                        LinearLayout linearLayout4 = this.x;
                        if (linearLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("topButtonLyt");
                            linearLayout4 = null;
                        }
                        linearLayout4.addView(view);
                    } else {
                        LinearLayout linearLayout5 = this.w;
                        if (linearLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                            linearLayout5 = null;
                        }
                        linearLayout5.addView(view);
                    }
                }
                if (iA > 10 || iA2 > 10 || iA3 > 10) {
                    return;
                }
                LinearLayout linearLayout6 = this.w;
                if (linearLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout6 = null;
                }
                linearLayout6.setVisibility(4);
                LinearLayout linearLayout7 = this.w;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout7 = null;
                }
                linearLayout7.setElevation(0.0f);
                LinearLayout linearLayout8 = this.w;
                if (linearLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout8 = null;
                }
                linearLayout8.setBackgroundColor(0);
                LinearLayout linearLayout9 = this.w;
                if (linearLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout9 = null;
                }
                linearLayout9.setPaddingRelative(0, 0, 0, 0);
                return;
            } catch (Exception e) {
                OTLogger.c("OTCMPPC", "Reordering PC buttons failed, falling back to default:" + e);
                LinearLayout linearLayout10 = this.x;
                if (linearLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topButtonLyt");
                    linearLayout10 = null;
                }
                linearLayout10.removeAllViews();
                LinearLayout linearLayout11 = this.w;
                if (linearLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout11 = null;
                }
                linearLayout11.removeAllViews();
                LinearLayout linearLayout12 = this.x;
                if (linearLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topButtonLyt");
                    linearLayout12 = null;
                }
                Button button4 = this.l;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                    button4 = null;
                }
                linearLayout12.addView(button4);
                LinearLayout linearLayout13 = this.x;
                if (linearLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topButtonLyt");
                    linearLayout13 = null;
                }
                Button button5 = this.n;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                    button5 = null;
                }
                linearLayout13.addView(button5);
                LinearLayout linearLayout14 = this.w;
                if (linearLayout14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout14 = null;
                }
                Button button6 = this.m;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnConfirmChoices");
                    button6 = null;
                }
                linearLayout14.addView(button6);
                LinearLayout linearLayout15 = this.w;
                if (linearLayout15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                } else {
                    linearLayout = linearLayout15;
                }
                linearLayout.setVisibility(0);
                return;
            }
        }
        OTLogger.a("OTCMPPC", "Reordering PC buttons not required");
    }

    @SuppressLint({"WrongConstant"})
    public final void a() {
        String proxyDomainURLString;
        ImageView imageView;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m mVarS;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.G;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m mVarS2 = uVar != null ? uVar.s() : null;
        ImageView imageView2 = this.q;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView2 = null;
        }
        imageView2.setVisibility(mVarS2 != null ? mVarS2.c() : 8);
        ImageView imageView3 = this.q;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.G;
        imageView3.setContentDescription((uVar2 == null || (mVarS = uVar2.s()) == null) ? null : mVarS.a());
        if (mVarS2 == null || mVarS2.c() != 0) {
            return;
        }
        int iA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a((Context) requireActivity(), true);
        int iA2 = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a((Context) requireActivity(), false) / 2;
        int i = iA / 9;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.ot_margin_very_small);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA2, i);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        ImageView imageView4 = this.q;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView4 = null;
        }
        imageView4.setLayoutParams(layoutParams);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA2, i);
            layoutParams2.addRule(18);
            layoutParams2.setMargins(0, dimensionPixelSize, getResources().getDimensionPixelSize(R$dimen.ot_logo_margin), 0);
            ImageView imageView5 = this.q;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
                imageView5 = null;
            }
            imageView5.setLayoutParams(layoutParams2);
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.b.a(requireContext())) {
            String strB = mVarS2.b();
            try {
                proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strB)));
            } catch (MalformedURLException e) {
                OTLogger.c("OTCMPPC", "Error while fetching PC Logo using proxy" + e.getMessage());
                proxyDomainURLString = null;
            }
            ImageView imageView6 = this.q;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
                imageView = null;
            } else {
                imageView = imageView6;
            }
            com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ot, 10000, imageView, proxyDomainURLString, strB, "Preference Center");
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.c.a(requireContext()) || com.onetrust.otpublishers.headless.Internal.Network.c.b(requireContext())) {
            OTConfiguration oTConfiguration = this.D;
            if ((oTConfiguration != null ? oTConfiguration.getPcLogo() : null) != null) {
                OTLogger.a("OTCMPPC", "Device offline. Loading offline logo for PC.");
                ImageView imageView7 = this.q;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
                    imageView7 = null;
                }
                OTConfiguration oTConfiguration2 = this.D;
                imageView7.setImageDrawable(oTConfiguration2 != null ? oTConfiguration2.getPcLogo() : null);
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar, TextView textView) {
        TextView textView2 = this.f;
        ImageView imageView = null;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dsIdTitle");
            textView2 = null;
        }
        if (Intrinsics.areEqual(textView, textView2)) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = uVar.z;
            Intrinsics.checkNotNullExpressionValue(c, "getDsIdTitleTextProperty(...)");
            a(textView, c);
        } else {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dsIdDescription");
                textView3 = null;
            }
            if (Intrinsics.areEqual(textView, textView3)) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2 = uVar.E;
                Intrinsics.checkNotNullExpressionValue(c2, "getDsIdDescriptionTextProperty(...)");
                a(textView, c2);
            } else {
                TextView textView4 = this.g;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsId");
                    textView4 = null;
                }
                if (Intrinsics.areEqual(textView, textView4)) {
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3 = uVar.A;
                    Intrinsics.checkNotNullExpressionValue(c3, "getDsIdTextProperty(...)");
                    a(textView, c3);
                    TextView textView5 = this.g;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dsId");
                        textView5 = null;
                    }
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                    textView5.setText(oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getCurrentActiveProfile() : null);
                } else {
                    TextView textView6 = this.i;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("timeStampTitle");
                        textView6 = null;
                    }
                    if (Intrinsics.areEqual(textView, textView6)) {
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4 = uVar.B;
                        Intrinsics.checkNotNullExpressionValue(c4, "getTimeStampTitleTextProperty(...)");
                        a(textView, c4);
                    } else {
                        TextView textView7 = this.h;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timeStamp");
                            textView7 = null;
                        }
                        if (Intrinsics.areEqual(textView, textView7)) {
                            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5 = uVar.C;
                            Intrinsics.checkNotNullExpressionValue(c5, "getTimeStampTextProperty(...)");
                            a(textView, c5);
                        }
                    }
                }
            }
        }
        ImageView imageView2 = this.r;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("copyDsID");
        } else {
            imageView = imageView2;
        }
        imageView.setContentDescription(uVar.T.b());
    }

    public final void a(int i, boolean z) {
        dismiss();
        C0094b c0094b = this.B;
        if (c0094b != null) {
            c0094b.a(i);
        } else if (z) {
            a(OTConsentInteractionType.PC_CLOSE);
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            a(i, false);
        }
        if (i == 3) {
            v.a aVar = v.n;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            OTConfiguration oTConfiguration = this.D;
            aVar.getClass();
            v vVarA = v.a.a(aVar2, oTConfiguration);
            this.z = vVarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            if (oTPublishersHeadlessSDK != null) {
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                vVarA.g = oTPublishersHeadlessSDK;
            }
        }
    }
}
