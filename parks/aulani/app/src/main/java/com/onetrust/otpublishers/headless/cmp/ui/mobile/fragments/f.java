package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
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
import androidx.core.os.BundleKt;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.i;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.UI.UIProperty.E;
import com.onetrust.otpublishers.headless.UI.UIProperty.j;
import com.onetrust.otpublishers.headless.UI.UIProperty.l;
import com.onetrust.otpublishers.headless.UI.UIProperty.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.s;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.adapter.h;
import com.onetrust.otpublishers.headless.UI.fragment.C0206b;
import com.onetrust.otpublishers.headless.UI.fragment.C0215k;
import com.onetrust.otpublishers.headless.cmp.g;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/f;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/onetrust/otpublishers/headless/UI/a;", "Lcom/onetrust/otpublishers/headless/UI/adapter/h;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class f extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, h {
    public static final /* synthetic */ int W = 0;
    public C0215k A;
    public C0206b B;
    public OTConfiguration D;
    public n E;
    public s F;
    public u G;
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
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a U;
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
    public com.onetrust.otpublishers.headless.UI.fragment.u z;
    public com.onetrust.otpublishers.headless.Internal.Event.a C = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public JSONObject T = new JSONObject();

    public static final class a {
        public static void a(TextView textView, s sVar) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (sVar == null) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            } else if (sVar.a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
    }

    public static final class b implements OTCallback {
        public final /* synthetic */ SharedPreferences b;
        public final /* synthetic */ View c;

        public b(SharedPreferences sharedPreferences, View view) {
            this.b = sharedPreferences;
            this.c = view;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onFailure(OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "otErrorResponse");
            f fVar = f.this;
            int i = f.W;
            fVar.getClass();
            LinearLayout linearLayout = f.this.V;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            f.this.dismiss();
            f fVar2 = f.this;
            Context context = fVar2.v;
            if (context != null) {
                g.a(context, fVar2);
            }
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            LinearLayout linearLayout = f.this.V;
            RelativeLayout relativeLayout = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout2 = f.this.u;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(0);
            this.b.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
            f.this.a(this.b, this.c);
        }
    }

    public final void a(TextView textView, C c) {
        textView.setVisibility(c.f);
        String str = c.e;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            c.f = 8;
        }
        if (c.f == 0) {
            if (this.E != null) {
                n.b(requireContext(), textView, c.e);
            }
            String str2 = c.c;
            if (str2 != null && str2.length() != 0) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
            }
            n.a(textView, c.b);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
                String str3 = c.a.b;
                textView.setTextSize(str3 != null ? Float.parseFloat(str3) : 12.0f);
            }
            if (this.E != null) {
                n.a(textView, c.a, this.D);
            }
        }
    }

    public final void b() {
        String proxyDomainURLString;
        ImageView imageView;
        Drawable pcLogo;
        Drawable pcLogo2;
        m mVarR;
        u uVar = this.G;
        ImageView imageView2 = null;
        m mVarR2 = uVar != null ? uVar.r() : null;
        ImageView imageView3 = this.q;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView3 = null;
        }
        imageView3.setVisibility(mVarR2 != null ? mVarR2.c() : 8);
        ImageView imageView4 = this.q;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView4 = null;
        }
        u uVar2 = this.G;
        imageView4.setContentDescription((uVar2 == null || (mVarR = uVar2.r()) == null) ? null : mVarR.a());
        if (mVarR2 == null || mVarR2.c() != 0) {
            return;
        }
        int iA = n.a((Context) requireActivity(), true);
        int iA2 = n.a((Context) requireActivity(), false) / 2;
        int i = iA / 9;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.ot_margin_very_small);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA2, i);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        ImageView imageView5 = this.q;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView5 = null;
        }
        imageView5.setLayoutParams(layoutParams);
        if (I.b(requireContext())) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA2, i);
            layoutParams2.addRule(18);
            layoutParams2.setMargins(0, dimensionPixelSize, getResources().getDimensionPixelSize(R.dimen.ot_logo_margin), 0);
            ImageView imageView6 = this.q;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
                imageView6 = null;
            }
            imageView6.setLayoutParams(layoutParams2);
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.g.a(requireContext())) {
            OTConfiguration oTConfiguration = this.D;
            if (oTConfiguration == null || (pcLogo2 = oTConfiguration.getPcLogo()) == null) {
                return;
            }
            OTLogger.a("OTCMPPC", "Loading offline logo for PC.");
            ImageView imageView7 = this.q;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            } else {
                imageView2 = imageView7;
            }
            imageView2.setImageDrawable(pcLogo2);
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.g.b(requireContext()) && !com.onetrust.otpublishers.headless.Internal.Network.f.a(requireContext())) {
            OTConfiguration oTConfiguration2 = this.D;
            if (oTConfiguration2 == null || (pcLogo = oTConfiguration2.getPcLogo()) == null) {
                return;
            }
            OTLogger.a("OTCMPPC", "Loading offline set logo for PC.");
            ImageView imageView8 = this.q;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            } else {
                imageView2 = imageView8;
            }
            imageView2.setImageDrawable(pcLogo);
            return;
        }
        String strB = mVarR2.b();
        try {
            proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strB)));
        } catch (MalformedURLException e) {
            OTLogger.c("OTCMPPC", "Error while fetching PC Logo using proxy" + e.getMessage());
            proxyDomainURLString = null;
        }
        ImageView imageView9 = this.q;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView = null;
        } else {
            imageView = imageView9;
        }
        com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ot, 10000, imageView, proxyDomainURLString, strB, "Preference Center");
    }

    /* JADX WARN: Code duplicated, block: B:231:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:233:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:234:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:237:0x0505  */
    /* JADX WARN: Code duplicated, block: B:238:0x0513  */
    public final void c() {
        int i;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        TextView textView;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar;
        String str;
        u uVar = this.G;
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
            C cE = uVar.E();
            Intrinsics.checkNotNullExpressionValue(cE, "getSummaryTitleTextProperty(...)");
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView2 = null;
            }
            a(textView2, cE);
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView3 = null;
            }
            ViewCompat.setAccessibilityHeading(textView3, true);
            C cD = uVar.D();
            Intrinsics.checkNotNullExpressionValue(cD, "getSummaryTitleDescriptionTextProperty(...)");
            TextView textView4 = this.a;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                textView4 = null;
            }
            a(textView4, cD);
            C cB = uVar.v().b();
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
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(uVar.v().a(), textView6);
            String strQ = uVar.q();
            if (strQ != null && strQ.length() != 0) {
                TextView textView7 = this.e;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                    textView7 = null;
                }
                textView7.setContentDescription(uVar.v().b().b() + ". " + uVar.q() + ". " + uVar.t());
            }
            TextView textView8 = this.e;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView8 = null;
            }
            a.a(textView8, this.F);
            C cL = uVar.L();
            Intrinsics.checkNotNullExpressionValue(cL, "getVendorSdkTitleTextProperty(...)");
            TextView textView9 = this.O;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView9 = null;
            }
            a(textView9, cL);
            TextView textView10 = this.O;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView10 = null;
            }
            ViewCompat.setAccessibilityHeading(textView10, true);
            C cB2 = uVar.K().b();
            Intrinsics.checkNotNullExpressionValue(cB2, "getLinkTextProperty(...)");
            TextView textView11 = this.d;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView11 = null;
            }
            a(textView11, cB2);
            C cB3 = uVar.C().b();
            Intrinsics.checkNotNullExpressionValue(cB3, "getLinkTextProperty(...)");
            TextView textView12 = this.P;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView12 = null;
            }
            a(textView12, cB3);
            C cX = uVar.x();
            Intrinsics.checkNotNullExpressionValue(cX, "getPurposeTitleTextProperty(...)");
            TextView textView13 = this.c;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterPreferencesText");
                textView13 = null;
            }
            a(textView13, cX);
            C cX2 = uVar.x();
            Intrinsics.checkNotNullExpressionValue(cX2, "getPurposeTitleTextProperty(...)");
            View view2 = this.K;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceListTopDivider");
                view2 = null;
            }
            view2.setVisibility(cX2.f);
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
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(uVar.u(), textView15);
            TextView textView16 = this.P;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView16 = null;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(uVar.u(), textView16);
            String strA = uVar.A();
            if (strA != null && strA.length() != 0) {
                TextView textView17 = this.d;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView17 = null;
                }
                i.a(textView17, strA);
                TextView textView18 = this.P;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                    textView18 = null;
                }
                i.a(textView18, strA);
                ImageView imageView = this.r;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("copyDsID");
                    imageView = null;
                }
                n.a(imageView, strA);
            }
            b();
            C0202c c0202cA = uVar.a();
            Intrinsics.checkNotNullExpressionValue(c0202cA, "getAcceptAllButtonProperty(...)");
            Button button = this.l;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                button = null;
            }
            a(c0202cA, button);
            C0202c c0202cZ = uVar.z();
            Intrinsics.checkNotNullExpressionValue(c0202cZ, "getRejectAllButtonProperty(...)");
            Button button2 = this.n;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                button2 = null;
            }
            a(c0202cZ, button2);
            C0202c c0202cF = uVar.f();
            Intrinsics.checkNotNullExpressionValue(c0202cF, "getConfirmMyChoiceProperty(...)");
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnConfirmChoices");
                button3 = null;
            }
            a(c0202cF, button3);
            C0202c c0202cA2 = uVar.a();
            Intrinsics.checkNotNullExpressionValue(c0202cA2, "getAcceptAllButtonProperty(...)");
            C0202c c0202cZ2 = uVar.z();
            Intrinsics.checkNotNullExpressionValue(c0202cZ2, "getRejectAllButtonProperty(...)");
            C0202c c0202cF2 = uVar.f();
            Intrinsics.checkNotNullExpressionValue(c0202cF2, "getConfirmMyChoiceProperty(...)");
            a(c0202cA2, c0202cZ2, c0202cF2);
            C0203d c0203dE = uVar.e();
            Intrinsics.checkNotNullExpressionValue(c0203dE, "getCloseButtonProperty(...)");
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
            imageView2.setVisibility(c0203dE.h.c);
            imageView2.setContentDescription(c0203dE.h.b());
            button4.setVisibility(c0203dE.i.f());
            j jVar = c0203dE.h;
            if (jVar.c == 0 && (str = jVar.a) != null && str.length() != 0) {
                imageView2.getDrawable().setTint(Color.parseColor(c0203dE.h.a));
            } else if (c0203dE.g) {
                textView19.setVisibility(0);
                textView19.setText(c0203dE.i.d());
                textView19.setTextColor(Color.parseColor(c0203dE.i.e()));
                a.a(textView19, this.F);
                String strD3 = c0203dE.i.d();
                u uVar2 = this.G;
                textView19.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(strD3, uVar2 != null ? uVar2.d0 : null));
            } else if (c0203dE.i.f() == 0) {
                button4.setVisibility(c0203dE.i.f());
                C0202c c0202c = c0203dE.i;
                Intrinsics.checkNotNullExpressionValue(c0202c, "getButtonProperty(...)");
                button4.setText(c0202c.d());
                String strE = c0202c.e();
                if (strE != null && strE.length() != 0) {
                    button4.setTextColor(Color.parseColor(c0202c.e()));
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.a.b)) {
                    String str2 = c0202c.a.b;
                    button4.setTextSize(str2 != null ? Float.parseFloat(str2) : 16.0f);
                }
                if (this.E != null) {
                    n.a(button4, c0202c.a, this.D);
                }
                n.a(requireContext(), button4, c0202c, c0202c.b, c0202c.d);
            }
            View view3 = this.L;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navDivider");
                view3 = null;
            }
            view3.setVisibility((!c0203dE.g && c0203dE.f == 8 && c0203dE.i.f() == 8) ? 8 : 0);
            Context context = this.v;
            if (context != null) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                if (oTPublishersHeadlessSDK != null) {
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
                    OTConfiguration oTConfiguration = this.D;
                    JSONArray jSONArrayD = new com.onetrust.otpublishers.headless.cmp.a(context).d();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.U;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                        aVar3 = null;
                    }
                    i = 8;
                    dVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d(context, oTPublishersHeadlessSDK, aVar2, this, oTConfiguration, jSONArrayD, aVar3);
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
            d();
            u uVar3 = this.G;
            if (uVar3 != null && uVar3.a0) {
                View view4 = this.M;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
                    view4 = null;
                }
                n.a(view4);
                View view5 = this.H;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorListTopDivider");
                    view5 = null;
                }
                n.a(view5);
                View view6 = this.I;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButtonTopDivider");
                    view6 = null;
                }
                n.a(view6);
                View view7 = this.J;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
                    view7 = null;
                }
                n.a(view7);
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
            Intrinsics.checkNotNull(contextRequireContext);
            SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = g.a;
            if (z2) {
                if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(contextRequireContext, sharedPreferences, string);
                    z = true;
                } else {
                    if (g.a) {
                        z = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z = false;
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                    }
                }
                hVar = null;
            } else {
                if (g.a) {
                    z = false;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z = false;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String strA2 = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA2 != null && strA2.length() != 0) {
                new JSONObject(strA2);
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
            if (StringsKt.equals(uVar.X, "true", true)) {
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

    public final void d() {
        u uVar = this.G;
        View view = null;
        String strP = uVar != null ? uVar.p() : null;
        OTLogger.a("OT_Automation", "setSectionDividerColor PC: " + strP);
        View view2 = this.H;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorListTopDivider");
            view2 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view2);
        View view3 = this.I;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButtonTopDivider");
            view3 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view3);
        View view4 = this.Q;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionLineBreak");
            view4 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view4);
        View view5 = this.R;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorListLinkLineBreak");
            view5 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view5);
        View view6 = this.J;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
            view6 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view6);
        View view7 = this.K;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceListTopDivider");
            view7 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view7);
        View view8 = this.M;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
        } else {
            view = view8;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.b(strP, view);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01dd  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        l lVar;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        boolean z = true;
        if (id == R.id.btn_allow_all) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            }
            if (this.E != null) {
                n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(8), this.C);
            }
            a(OTConsentInteractionType.PC_ALLOW_ALL);
            a(1, false);
            return;
        }
        if (id == R.id.btn_confirm_choices) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            }
            if (this.E != null) {
                n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(10), this.C);
            }
            a(OTConsentInteractionType.PC_CONFIRM);
            a(1, false);
            return;
        }
        if (id == R.id.close_pc || id == R.id.close_pc_text || id == R.id.close_pc_button) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.y;
            if (oTPublishersHeadlessSDK3 != null) {
                oTPublishersHeadlessSDK3.resetUpdatedConsent();
            }
            if (this.E != null) {
                n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6), this.C);
            }
            a(2, true);
            return;
        }
        if (id == R.id.btn_reject_PC) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.y;
            if (oTPublishersHeadlessSDK4 != null) {
                oTPublishersHeadlessSDK4.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            }
            if (this.E != null) {
                n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(9), this.C);
            }
            a(OTConsentInteractionType.PC_REJECT_ALL);
            a(1, false);
            return;
        }
        if (id == R.id.view_all_vendors) {
            com.onetrust.otpublishers.headless.UI.fragment.u uVar = this.z;
            if ((uVar != null && uVar.isAdded()) || getActivity() == null) {
                OTLogger.a("OTCMPPC", 6, "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            com.onetrust.otpublishers.headless.UI.fragment.u uVar2 = this.z;
            if (uVar2 != null) {
                uVar2.setArguments(bundle);
            }
            com.onetrust.otpublishers.headless.UI.fragment.u uVar3 = this.z;
            if (uVar3 != null) {
                uVar3.f = this;
            }
            if (uVar3 != null) {
                uVar3.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(uVar3), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            }
            if (this.E != null) {
                n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.C);
                return;
            }
            return;
        }
        if (id == R.id.cookie_policy_link) {
            u uVar4 = this.G;
            if (uVar4 == null || (lVar = uVar4.S) == null || (str = lVar.b) == null) {
                return;
            }
            com.onetrust.otpublishers.headless.Internal.d.a(requireContext(), str);
            return;
        }
        if (id == R.id.text_copy) {
            Context contextRequireContext = requireContext();
            TextView textView = this.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dsId");
                textView = null;
            }
            u uVar5 = this.G;
            n.a(contextRequireContext, textView, uVar5 != null ? uVar5.s : null);
            return;
        }
        if (id == R.id.view_all_sdks) {
            C0215k c0215k = this.A;
            if ((c0215k != null && c0215k.isAdded()) || getActivity() == null) {
                OTLogger.a("OTCMPPC", 6, "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            Context context = this.v;
            if (context != null) {
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z2 = g.a;
                if (z2) {
                    if (C0158h.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            hVar = null;
                        }
                    }
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(jSONArray).isEmpty();
                bundle2.putString("OT_GROUP_ID_LIST", com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(jSONArray).toString());
            }
            u uVar6 = this.G;
            bundle2.putString("sdkLevelOptOutShow", uVar6 != null ? uVar6.i : null);
            u uVar7 = this.G;
            C c = uVar7 != null ? uVar7.J : null;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", c != null ? c.e : null);
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", c != null ? c.c : null);
            C0215k c0215k2 = this.A;
            if (c0215k2 != null) {
                c0215k2.setArguments(bundle2);
                c0215k2.show(requireActivity().getSupportFragmentManager().beginTransaction().remove(c0215k2), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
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
            n.a(activity, bottomSheetDialog);
        }
    }

    public final void onCreate(Bundle bundle) {
        Context applicationContext;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.y == null) {
            this.y = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                f.a(this.f$0, dialogOnCreateDialog, dialogInterface);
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
        this.E = new n();
        View viewA = n.a(requireContext(), layoutInflater, viewGroup, R.layout.fragment_ot_pc);
        if (viewA != null) {
            RecyclerView recyclerViewFindViewById = viewA.findViewById(R.id.preferences_list);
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
            View viewFindViewById = viewA.findViewById(R.id.pc_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.u = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = viewA.findViewById(R.id.footer_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.w = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = viewA.findViewById(R.id.allow_all_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.x = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = viewA.findViewById(R.id.main_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.b = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewA.findViewById(R.id.preferences_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.c = (TextView) viewFindViewById5;
            View viewFindViewById6 = viewA.findViewById(R.id.btn_confirm_choices);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.m = (Button) viewFindViewById6;
            View viewFindViewById7 = viewA.findViewById(R.id.main_info_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.a = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewA.findViewById(R.id.close_pc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.p = (ImageView) viewFindViewById8;
            View viewFindViewById9 = viewA.findViewById(R.id.close_pc_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.s = (TextView) viewFindViewById9;
            View viewFindViewById10 = viewA.findViewById(R.id.close_pc_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.t = (Button) viewFindViewById10;
            View viewFindViewById11 = viewA.findViewById(R.id.ot_pc_vendor_sdk_list_section_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.O = (TextView) viewFindViewById11;
            View viewFindViewById12 = viewA.findViewById(R.id.view_all_sdks);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.P = (TextView) viewFindViewById12;
            View viewFindViewById13 = viewA.findViewById(R.id.ot_pc_vendor_sdk_list_header_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.Q = viewFindViewById13;
            View viewFindViewById14 = viewA.findViewById(R.id.ot_pc_vendor_list_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.R = viewFindViewById14;
            View viewFindViewById15 = viewA.findViewById(R.id.view_all_vendors);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.d = (TextView) viewFindViewById15;
            View viewFindViewById16 = viewA.findViewById(R.id.btn_reject_PC);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            this.n = (Button) viewFindViewById16;
            View viewFindViewById17 = viewA.findViewById(R.id.btn_allow_all);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            this.l = (Button) viewFindViewById17;
            View viewFindViewById18 = viewA.findViewById(R.id.cookie_policy_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            this.e = (TextView) viewFindViewById18;
            View viewFindViewById19 = viewA.findViewById(R.id.pc_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
            this.q = (ImageView) viewFindViewById19;
            View viewFindViewById20 = viewA.findViewById(R.id.text_copy);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
            this.r = (ImageView) viewFindViewById20;
            View viewFindViewById21 = viewA.findViewById(R.id.ot_pc_vendor_sdk_list_section_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
            this.H = viewFindViewById21;
            View viewFindViewById22 = viewA.findViewById(R.id.dsId_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
            this.M = viewFindViewById22;
            View viewFindViewById23 = viewA.findViewById(R.id.ot_pc_allow_all_layout_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
            this.I = viewFindViewById23;
            View viewFindViewById24 = viewA.findViewById(R.id.ot_pc_preferences_header_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
            this.J = viewFindViewById24;
            View viewFindViewById25 = viewA.findViewById(R.id.ot_pc_preferences_list_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
            this.K = viewFindViewById25;
            View viewFindViewById26 = viewA.findViewById(R.id.pc_title_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
            this.L = viewFindViewById26;
            View viewFindViewById27 = viewA.findViewById(R.id.dsid_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
            this.f = (TextView) viewFindViewById27;
            View viewFindViewById28 = viewA.findViewById(R.id.dsid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
            this.g = (TextView) viewFindViewById28;
            View viewFindViewById29 = viewA.findViewById(R.id.time_stamp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
            this.h = (TextView) viewFindViewById29;
            View viewFindViewById30 = viewA.findViewById(R.id.time_stamp_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
            this.i = (TextView) viewFindViewById30;
            View viewFindViewById31 = viewA.findViewById(R.id.dsid_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
            this.j = (TextView) viewFindViewById31;
            View viewFindViewById32 = viewA.findViewById(R.id.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
            this.N = (TextView) viewFindViewById32;
            View viewFindViewById33 = viewA.findViewById(R.id.progress_circular_pc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
            this.V = (LinearLayout) viewFindViewById33;
            if (this.E != null) {
                LinearLayout linearLayout = this.w;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout = null;
                }
                n.a(linearLayout, requireContext());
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

    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:14:0x005f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0065  */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    public final void onViewCreated(View view, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = this.v;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = g.a;
            boolean z2 = true;
            RelativeLayout relativeLayout = null;
            if (z) {
                if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            if (g.i(context)) {
                b bVar = new b(sharedPreferences, view);
                LinearLayout linearLayout = this.V;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    linearLayout = null;
                }
                linearLayout.setVisibility(0);
                RelativeLayout relativeLayout2 = this.u;
                if (relativeLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                } else {
                    relativeLayout = relativeLayout2;
                }
                relativeLayout.setVisibility(8);
                com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(context);
                String str = g.b;
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                Intrinsics.checkNotNullParameter(bVar, "callback");
                Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
                aVar2.a(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.i(aVar2, str, oTPublishersHeadlessSDK, bVar));
            } else {
                LinearLayout linearLayout2 = this.V;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
                RelativeLayout relativeLayout3 = this.u;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                } else {
                    relativeLayout = relativeLayout3;
                }
                relativeLayout.setVisibility(0);
                a(sharedPreferences, view);
            }
        }
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
    }

    public final View a(SharedPreferences sharedPreferences, View view) {
        C0215k c0215k;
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
        com.onetrust.otpublishers.headless.UI.fragment.u.a aVar = com.onetrust.otpublishers.headless.UI.fragment.u.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
        OTConfiguration oTConfiguration = this.D;
        aVar.getClass();
        com.onetrust.otpublishers.headless.UI.fragment.u uVarA = com.onetrust.otpublishers.headless.UI.fragment.u.a.a(aVar2, oTConfiguration);
        this.z = uVarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            uVarA.g = oTPublishersHeadlessSDK;
        }
        OTConfiguration oTConfiguration2 = this.D;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        C0215k c0215k2 = new C0215k();
        c0215k2.setArguments(bundleBundleOf);
        c0215k2.d = oTConfiguration2;
        this.A = c0215k2;
        Intrinsics.checkNotNullParameter(this, "listener");
        c0215k2.f = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
        if (oTPublishersHeadlessSDK2 != null && (c0215k = this.A) != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
            c0215k.c = oTPublishersHeadlessSDK2;
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(this.v, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            this.S = n.a(requireContext(), this.D);
            String string = sharedPreferences.getString("OT_CMP_PC_DATA", "");
            if (string != null && string.length() != 0) {
                this.T = new JSONObject(string);
                Context contextRequireContext = requireContext();
                E e = new E(contextRequireContext);
                new o(contextRequireContext);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                int i = this.S;
                Context context = this.v;
                JSONObject jSONObject = this.T;
                u uVarD = e.d();
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = new com.onetrust.otpublishers.headless.cmp.e(i, context).a(jSONObject, true);
                u uVarA2 = com.onetrust.otpublishers.headless.UI.UIProperty.f.a(uVarD, aVarA.k, e.b());
                Intrinsics.checkNotNullParameter(uVarA2, "<set-?>");
                aVarA.k = uVarA2;
                Intrinsics.checkNotNullExpressionValue(aVarA, "getOTPCProperty(...)");
                this.U = aVarA;
                this.G = aVarA.k;
                com.onetrust.otpublishers.headless.cmp.ui.a.a("OTCMPPC", aVarA.a, view);
                this.F = e.b();
                c();
            }
        }
        return view;
    }

    public static final void a(final f fVar, Dialog dialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        fVar.o = (BottomSheetDialog) dialogInterface;
        Dialog dialog2 = null;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) fVar.getActivity(), "OT_PConCreateDialog") && fVar.E != null) {
            FragmentActivity fragmentActivityRequireActivity = fVar.requireActivity();
            BottomSheetDialog bottomSheetDialog = fVar.o;
            if (bottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                bottomSheetDialog = null;
            }
            n.a(fragmentActivityRequireActivity, bottomSheetDialog);
        }
        BottomSheetDialog bottomSheetDialog2 = fVar.o;
        if (bottomSheetDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog2 = null;
        }
        bottomSheetDialog2.setCancelable(false);
        BottomSheetDialog bottomSheetDialog3 = fVar.o;
        if (bottomSheetDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            bottomSheetDialog3 = null;
        }
        bottomSheetDialog3.setCanceledOnTouchOutside(false);
        u uVar = fVar.G;
        if (uVar != null) {
            Dialog dialog3 = fVar.o;
            if (dialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                dialog3 = null;
            }
            dialog3.setTitle(uVar.l);
        }
        View viewFindViewById = dialog.findViewById(com.google.android.material.R.id.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) viewFindViewById).setBackgroundColor(Color.parseColor("#00000000"));
        Dialog dialog4 = fVar.o;
        if (dialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            dialog2 = dialog4;
        }
        dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return f.a(this.f$0, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean a(f fVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (fVar.E != null) {
            n.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6), fVar.C);
        }
        fVar.a(2, true);
        return true;
    }

    public final void a(String str) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar.d = str;
        if (this.E != null) {
            n.a(bVar, this.C);
        }
    }

    public final void a(C0202c c0202c, C0202c c0202c2, C0202c c0202c3) {
        int iB = c0202c.b();
        int iB2 = c0202c2.b();
        int iB3 = c0202c3.b();
        if ((iB != 0 && iB != -1) || ((iB2 != 0 && iB2 != -1) || (iB3 != 0 && iB3 != -1))) {
            LinearLayout linearLayout = null;
            try {
                OTLogger.a("OTCMPPC", "Reordering PC buttons as per admin configuration");
                HashMap map = new HashMap();
                Integer numValueOf = Integer.valueOf(iB);
                Button button = this.l;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                    button = null;
                }
                map.put(numValueOf, button);
                Integer numValueOf2 = Integer.valueOf(iB2);
                Button button2 = this.n;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                    button2 = null;
                }
                map.put(numValueOf2, button2);
                Integer numValueOf3 = Integer.valueOf(iB3);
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
                if (iB > 10 || iB2 > 10 || iB3 > 10) {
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

    public final void a(C0202c c0202c, Button button) {
        button.setText(c0202c.d());
        button.setVisibility(c0202c.f());
        String strE = c0202c.e();
        if (strE != null && strE.length() != 0) {
            button.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.e()));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.a.b)) {
            String str = c0202c.a.b;
            button.setTextSize(str != null ? Float.parseFloat(str) : 16.0f);
        }
        if (this.E != null) {
            n.a(button, c0202c.a, this.D);
        }
        n.a(requireContext(), button, c0202c, c0202c.b, c0202c.d);
    }

    public final void a(u uVar, TextView textView) {
        TextView textView2 = this.f;
        ImageView imageView = null;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dsIdTitle");
            textView2 = null;
        }
        if (Intrinsics.areEqual(textView, textView2)) {
            C c = uVar.B;
            Intrinsics.checkNotNullExpressionValue(c, "getDsIdTitleTextProperty(...)");
            a(textView, c);
        } else {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dsIdDescription");
                textView3 = null;
            }
            if (Intrinsics.areEqual(textView, textView3)) {
                C c2 = uVar.G;
                Intrinsics.checkNotNullExpressionValue(c2, "getDsIdDescriptionTextProperty(...)");
                a(textView, c2);
            } else {
                TextView textView4 = this.g;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsId");
                    textView4 = null;
                }
                if (Intrinsics.areEqual(textView, textView4)) {
                    C c3 = uVar.C;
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
                        C c4 = uVar.D;
                        Intrinsics.checkNotNullExpressionValue(c4, "getTimeStampTitleTextProperty(...)");
                        a(textView, c4);
                    } else {
                        TextView textView7 = this.h;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timeStamp");
                            textView7 = null;
                        }
                        if (Intrinsics.areEqual(textView, textView7)) {
                            C c5 = uVar.E;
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
        imageView.setContentDescription(uVar.V.b());
    }

    public final void a(int i, boolean z) {
        dismiss();
        C0206b c0206b = this.B;
        if (c0206b != null) {
            c0206b.a(i);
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
            com.onetrust.otpublishers.headless.UI.fragment.u.a aVar = com.onetrust.otpublishers.headless.UI.fragment.u.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            OTConfiguration oTConfiguration = this.D;
            aVar.getClass();
            com.onetrust.otpublishers.headless.UI.fragment.u uVarA = com.onetrust.otpublishers.headless.UI.fragment.u.a.a(aVar2, oTConfiguration);
            this.z = uVarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            if (oTPublishersHeadlessSDK != null) {
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                uVarA.g = oTPublishersHeadlessSDK;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0085  */
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ab  */
    @Override // com.onetrust.otpublishers.headless.UI.adapter.h
    public final void a() {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        RecyclerView recyclerView = this.k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() != null) {
            RecyclerView recyclerView2 = this.k;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d dVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.d) recyclerView2.getAdapter();
            if (dVar != null) {
                Context context = dVar.a;
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z = g.a;
                boolean z2 = true;
                if (z) {
                    if (z) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (g.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            hVar = null;
                            z2 = false;
                        }
                    }
                } else {
                    if (g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z2 = false;
                    }
                }
                if (g.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = hVar;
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
                dVar.f = jSONArray;
                dVar.notifyItemRangeChanged(0, jSONArray.length());
            }
        }
    }
}
