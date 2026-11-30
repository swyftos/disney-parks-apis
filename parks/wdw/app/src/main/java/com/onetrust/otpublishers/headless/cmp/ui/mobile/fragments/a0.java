package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.annotation.SuppressLint;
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
import androidx.core.view.r0;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import com.onetrust.otpublishers.headless.UI.fragment.i0;
import com.onetrust.otpublishers.headless.UI.fragment.r1;
import com.onetrust.otpublishers.headless.UI.fragment.v2;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/a0;", "Lcom/google/android/material/bottomsheet/b;", "Landroid/view/View$OnClickListener;", "Lcom/onetrust/otpublishers/headless/UI/a;", "Lcom/onetrust/otpublishers/headless/UI/adapter/t;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPPCFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPPCFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/mobile/fragments/OTCMPPCFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,947:1\n1#2:948\n*E\n"})
public final class a0 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a, com.onetrust.otpublishers.headless.UI.adapter.t {
    public static final /* synthetic */ int Y = 0;

    @Nullable
    public r1 A;

    @Nullable
    public i0 B;

    @Nullable
    public OTConfiguration D;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.Helper.m E;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.x F;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.z G;
    public View H;
    public View I;
    public View J;
    public View K;
    public View L;
    public View M;
    public TextView N;
    public TextView O;
    public TextView Q;
    public View R;
    public View S;
    public int T;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a W;
    public LinearLayout X;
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
    public com.google.android.material.bottomsheet.a o;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public TextView s;
    public Button t;
    public RelativeLayout u;

    @Nullable
    public Context v;
    public LinearLayout w;
    public LinearLayout x;

    @Nullable
    public OTPublishersHeadlessSDK y;

    @Nullable
    public v2 z;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a C = new com.onetrust.otpublishers.headless.Internal.Event.a();

    @NotNull
    public JSONObject V = new JSONObject();

    public static final class a {
        public static void a(@NotNull TextView textView, @Nullable com.onetrust.otpublishers.headless.UI.UIProperty.x xVar) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            if (xVar == null) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            } else if (xVar.a) {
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
        public final void onFailure(@NotNull OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "otErrorResponse");
            a0 a0Var = a0.this;
            int i = a0.Y;
            a0Var.getClass();
            LinearLayout linearLayout = a0.this.X;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            a0.this.dismiss();
            a0 a0Var2 = a0.this;
            Context context = a0Var2.v;
            if (context != null) {
                com.onetrust.otpublishers.headless.cmp.h.j(context, a0Var2);
            }
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public final void onSuccess(@NotNull OTResponse oTResponse) {
            Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
            LinearLayout linearLayout = a0.this.X;
            RelativeLayout relativeLayout = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            RelativeLayout relativeLayout2 = a0.this.u;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(0);
            this.b.edit().putBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false).apply();
            a0.this.h0(this.b, this.c);
        }
    }

    public static final void p0(final a0 a0Var, Dialog dialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        a0Var.o = (com.google.android.material.bottomsheet.a) dialogInterface;
        Dialog dialog2 = null;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(a0Var.getActivity(), "OT_PConCreateDialog") && a0Var.E != null) {
            androidx.fragment.app.r rVarRequireActivity = a0Var.requireActivity();
            com.google.android.material.bottomsheet.a aVar = a0Var.o;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                aVar = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.u(rVarRequireActivity, aVar);
        }
        com.google.android.material.bottomsheet.a aVar2 = a0Var.o;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            aVar2 = null;
        }
        aVar2.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar3 = a0Var.o;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
            aVar3 = null;
        }
        aVar3.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = a0Var.G;
        if (zVar != null) {
            Dialog dialog3 = a0Var.o;
            if (dialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                dialog3 = null;
            }
            dialog3.setTitle(zVar.l);
        }
        View viewFindViewById = dialog.findViewById(qa0.g.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) viewFindViewById).setBackgroundColor(Color.parseColor("#00000000"));
        Dialog dialog4 = a0Var.o;
        if (dialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
        } else {
            dialog2 = dialog4;
        }
        dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.z
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                return a0.r0(this.a, dialogInterface2, i, keyEvent);
            }
        });
    }

    public static final boolean r0(a0 a0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (a0Var.E != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(6), a0Var.C);
        }
        a0Var.j0(2, true);
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            j0(i, false);
        }
        if (i == 3) {
            v2.a aVar = v2.p;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
            OTConfiguration oTConfiguration = this.D;
            aVar.getClass();
            v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
            this.z = v2VarA;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            if (oTPublishersHeadlessSDK != null) {
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                v2VarA.g = oTPublishersHeadlessSDK;
            }
        }
    }

    public final View h0(SharedPreferences sharedPreferences, View view) {
        r1 r1Var;
        LinearLayout linearLayout = this.X;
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
        v2.a aVar = v2.p;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
        OTConfiguration oTConfiguration = this.D;
        aVar.getClass();
        v2 v2VarA = v2.a.a(aVar2, oTConfiguration);
        this.z = v2VarA;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            v2VarA.g = oTPublishersHeadlessSDK;
        }
        OTConfiguration oTConfiguration2 = this.D;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleA = t4.e.a(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)});
        r1 r1Var2 = new r1();
        r1Var2.setArguments(bundleA);
        r1Var2.d = oTConfiguration2;
        this.A = r1Var2;
        Intrinsics.checkNotNullParameter(this, "listener");
        r1Var2.f = this;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
        if (oTPublishersHeadlessSDK2 != null && (r1Var = this.A) != null) {
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK2, "otPublishersHeadlessSDK");
            r1Var.c = oTPublishersHeadlessSDK2;
        }
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(this.v, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            this.T = com.onetrust.otpublishers.headless.UI.Helper.m.a(requireContext(), this.D);
            String string = sharedPreferences.getString("OT_CMP_PC_DATA", "");
            if (string != null && string.length() != 0) {
                this.V = new JSONObject(string);
                Context contextRequireContext = requireContext();
                com.onetrust.otpublishers.headless.UI.UIProperty.e eVar = new com.onetrust.otpublishers.headless.UI.UIProperty.e(contextRequireContext);
                new com.onetrust.otpublishers.headless.UI.UIProperty.t(contextRequireContext);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                int i = this.T;
                Context context = this.v;
                JSONObject jSONObject = this.V;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVarH = eVar.h();
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarF = new com.onetrust.otpublishers.headless.cmp.e(i, context).f(jSONObject, true);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVarL = com.onetrust.otpublishers.headless.UI.UIProperty.k.l(zVarH, aVarF.k, eVar.d());
                Intrinsics.checkNotNullParameter(zVarL, "<set-?>");
                aVarF.k = zVarL;
                Intrinsics.checkNotNullExpressionValue(aVarF, "getOTPCProperty(...)");
                this.W = aVarF;
                this.G = aVarF.k;
                com.onetrust.otpublishers.headless.cmp.ui.a.b("OTCMPPC", aVarF.a, view);
                this.F = eVar.d();
                t0();
            }
        }
        return view;
    }

    public final void j0(int i, boolean z) {
        dismiss();
        i0 i0Var = this.B;
        if (i0Var != null) {
            i0Var.a(i);
        } else if (z) {
            q0(OTConsentInteractionType.PC_CLOSE);
        }
    }

    public final void k0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        textView.setVisibility(cVar.f);
        String str = cVar.e;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            cVar.f = 8;
        }
        if (cVar.f == 0) {
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.z(requireContext(), textView, cVar.e);
            }
            String str2 = cVar.c;
            if (str2 != null && str2.length() != 0) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, cVar.c));
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.s(textView, cVar.b);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.a.b)) {
                String str3 = cVar.a.b;
                textView.setTextSize(str3 != null ? Float.parseFloat(str3) : 12.0f);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.r(textView, cVar.a, this.D);
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void l0(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, Button button) {
        button.setText(hVar.e());
        button.setVisibility(hVar.g());
        String strF = hVar.f();
        if (strF != null && strF.length() != 0) {
            button.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.f()));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.a.b)) {
            String str = hVar.a.b;
            button.setTextSize(str != null ? Float.parseFloat(str) : 16.0f);
        }
        if (this.E != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.p(button, hVar.a, this.D);
        }
        com.onetrust.otpublishers.headless.UI.Helper.m.k(requireContext(), button, hVar, hVar.b, hVar.d);
    }

    public final void m0(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3) {
        int iC = hVar.c();
        int iC2 = hVar2.c();
        int iC3 = hVar3.c();
        if ((iC == 0 || iC == -1) && ((iC2 == 0 || iC2 == -1) && (iC3 == 0 || iC3 == -1))) {
            OTLogger.c("OTCMPPC", "Reordering PC buttons not required");
            return;
        }
        LinearLayout linearLayout = null;
        try {
            OTLogger.c("OTCMPPC", "Reordering PC buttons as per admin configuration");
            HashMap map = new HashMap();
            Integer numValueOf = Integer.valueOf(iC);
            Button button = this.l;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                button = null;
            }
            map.put(numValueOf, button);
            Integer numValueOf2 = Integer.valueOf(iC2);
            Button button2 = this.n;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                button2 = null;
            }
            map.put(numValueOf2, button2);
            Integer numValueOf3 = Integer.valueOf(iC3);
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
            if (iC > 10 || iC2 > 10 || iC3 > 10) {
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
        } catch (Exception e) {
            OTLogger.g("OTCMPPC", "Reordering PC buttons failed, falling back to default:" + e);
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
        }
    }

    public final void o0(com.onetrust.otpublishers.headless.UI.UIProperty.z zVar, TextView textView) {
        TextView textView2 = this.f;
        ImageView imageView = null;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dsIdTitle");
            textView2 = null;
        }
        if (Intrinsics.areEqual(textView, textView2)) {
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar.B;
            Intrinsics.checkNotNullExpressionValue(cVar, "getDsIdTitleTextProperty(...)");
            k0(textView, cVar);
        } else {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dsIdDescription");
                textView3 = null;
            }
            if (Intrinsics.areEqual(textView, textView3)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = zVar.G;
                Intrinsics.checkNotNullExpressionValue(cVar2, "getDsIdDescriptionTextProperty(...)");
                k0(textView, cVar2);
            } else {
                TextView textView4 = this.g;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsId");
                    textView4 = null;
                }
                if (Intrinsics.areEqual(textView, textView4)) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = zVar.C;
                    Intrinsics.checkNotNullExpressionValue(cVar3, "getDsIdTextProperty(...)");
                    k0(textView, cVar3);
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
                        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = zVar.D;
                        Intrinsics.checkNotNullExpressionValue(cVar4, "getTimeStampTitleTextProperty(...)");
                        k0(textView, cVar4);
                    } else {
                        TextView textView7 = this.h;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timeStamp");
                            textView7 = null;
                        }
                        if (Intrinsics.areEqual(textView, textView7)) {
                            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = zVar.E;
                            Intrinsics.checkNotNullExpressionValue(cVar5, "getTimeStampTextProperty(...)");
                            k0(textView, cVar5);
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
        imageView.setContentDescription(zVar.V.b());
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x01db  */
    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        boolean z = true;
        if (id == mi0.d.btn_allow_all) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
            if (oTPublishersHeadlessSDK != null) {
                oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.PC_ALLOW_ALL);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(8), this.C);
            }
            q0(OTConsentInteractionType.PC_ALLOW_ALL);
            j0(1, false);
            return;
        }
        if (id == mi0.d.btn_confirm_choices) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.y;
            if (oTPublishersHeadlessSDK2 != null) {
                oTPublishersHeadlessSDK2.saveConsent(OTConsentInteractionType.PC_CONFIRM);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(10), this.C);
            }
            q0(OTConsentInteractionType.PC_CONFIRM);
            j0(1, false);
            return;
        }
        if (id == mi0.d.close_pc || id == mi0.d.close_pc_text || id == mi0.d.close_pc_button) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.y;
            if (oTPublishersHeadlessSDK3 != null) {
                oTPublishersHeadlessSDK3.resetUpdatedConsent();
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(6), this.C);
            }
            j0(2, true);
            return;
        }
        if (id == mi0.d.btn_reject_PC) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.y;
            if (oTPublishersHeadlessSDK4 != null) {
                oTPublishersHeadlessSDK4.saveConsent(OTConsentInteractionType.PC_REJECT_ALL);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(9), this.C);
            }
            q0(OTConsentInteractionType.PC_REJECT_ALL);
            j0(1, false);
            return;
        }
        if (id == mi0.d.view_all_vendors) {
            v2 v2Var = this.z;
            if ((v2Var != null && v2Var.isAdded()) || getActivity() == null) {
                OTLogger.a("OTCMPPC", 6, "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            v2 v2Var2 = this.z;
            if (v2Var2 != null) {
                v2Var2.setArguments(bundle);
            }
            v2 v2Var3 = this.z;
            if (v2Var3 != null) {
                v2Var3.f = this;
            }
            if (v2Var3 != null) {
                v2Var3.show(requireActivity().getSupportFragmentManager().r().u(v2Var3), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            }
            if (this.E != null) {
                com.onetrust.otpublishers.headless.UI.Helper.m.v(new com.onetrust.otpublishers.headless.Internal.Event.b(12), this.C);
                return;
            }
            return;
        }
        if (id == mi0.d.cookie_policy_link) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.G;
            if (zVar == null || (qVar = zVar.S) == null || (str = qVar.b) == null) {
                return;
            }
            com.onetrust.otpublishers.headless.Internal.d.g(requireContext(), str);
            return;
        }
        if (id == mi0.d.text_copy) {
            Context contextRequireContext = requireContext();
            TextView textView = this.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dsId");
                textView = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.G;
            com.onetrust.otpublishers.headless.UI.Helper.m.l(contextRequireContext, textView, zVar2 != null ? zVar2.s : null);
            return;
        }
        if (id == mi0.d.view_all_sdks) {
            r1 r1Var = this.A;
            if ((r1Var != null && r1Var.isAdded()) || getActivity() == null) {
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
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            hVar = null;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.G;
            bundle2.putString("sdkLevelOptOutShow", zVar3 != null ? zVar3.i : null);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.G;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = zVar4 != null ? zVar4.J : null;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", cVar != null ? cVar.e : null);
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", cVar != null ? cVar.c : null);
            r1 r1Var2 = this.A;
            if (r1Var2 != null) {
                r1Var2.setArguments(bundle2);
                r1Var2.show(requireActivity().getSupportFragmentManager().r().u(r1Var2), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            }
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.E != null) {
            androidx.fragment.app.r activity = getActivity();
            com.google.android.material.bottomsheet.a aVar = this.o;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDialog");
                aVar = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.u(activity, aVar);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Context applicationContext;
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.y == null) {
            this.y = new OTPublishersHeadlessSDK(applicationContext);
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.y
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                a0.p0(this.a, dialogOnCreateDialog, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        this.v = context;
        if (context == null) {
            return getView();
        }
        this.E = new com.onetrust.otpublishers.headless.UI.Helper.m();
        View viewD = com.onetrust.otpublishers.headless.UI.Helper.m.d(requireContext(), layoutInflater, viewGroup, mi0.e.fragment_ot_pc);
        if (viewD != null) {
            RecyclerView recyclerViewFindViewById = viewD.findViewById(mi0.d.preferences_list);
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
            View viewFindViewById = viewD.findViewById(mi0.d.pc_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.u = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = viewD.findViewById(mi0.d.footer_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.w = (LinearLayout) viewFindViewById2;
            View viewFindViewById3 = viewD.findViewById(mi0.d.allow_all_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.x = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = viewD.findViewById(mi0.d.main_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.b = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewD.findViewById(mi0.d.preferences_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.c = (TextView) viewFindViewById5;
            View viewFindViewById6 = viewD.findViewById(mi0.d.btn_confirm_choices);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.m = (Button) viewFindViewById6;
            View viewFindViewById7 = viewD.findViewById(mi0.d.main_info_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.a = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewD.findViewById(mi0.d.close_pc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.p = (ImageView) viewFindViewById8;
            View viewFindViewById9 = viewD.findViewById(mi0.d.close_pc_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.s = (TextView) viewFindViewById9;
            View viewFindViewById10 = viewD.findViewById(mi0.d.close_pc_button);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.t = (Button) viewFindViewById10;
            View viewFindViewById11 = viewD.findViewById(mi0.d.ot_pc_vendor_sdk_list_section_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.O = (TextView) viewFindViewById11;
            View viewFindViewById12 = viewD.findViewById(mi0.d.view_all_sdks);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.Q = (TextView) viewFindViewById12;
            View viewFindViewById13 = viewD.findViewById(mi0.d.ot_pc_vendor_sdk_list_header_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.R = viewFindViewById13;
            View viewFindViewById14 = viewD.findViewById(mi0.d.ot_pc_vendor_list_line_break);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.S = viewFindViewById14;
            View viewFindViewById15 = viewD.findViewById(mi0.d.view_all_vendors);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.d = (TextView) viewFindViewById15;
            View viewFindViewById16 = viewD.findViewById(mi0.d.btn_reject_PC);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
            this.n = (Button) viewFindViewById16;
            View viewFindViewById17 = viewD.findViewById(mi0.d.btn_allow_all);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
            this.l = (Button) viewFindViewById17;
            View viewFindViewById18 = viewD.findViewById(mi0.d.cookie_policy_link);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
            this.e = (TextView) viewFindViewById18;
            View viewFindViewById19 = viewD.findViewById(mi0.d.pc_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
            this.q = (ImageView) viewFindViewById19;
            View viewFindViewById20 = viewD.findViewById(mi0.d.text_copy);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
            this.r = (ImageView) viewFindViewById20;
            View viewFindViewById21 = viewD.findViewById(mi0.d.ot_pc_vendor_sdk_list_section_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
            this.H = viewFindViewById21;
            View viewFindViewById22 = viewD.findViewById(mi0.d.dsId_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
            this.M = viewFindViewById22;
            View viewFindViewById23 = viewD.findViewById(mi0.d.ot_pc_allow_all_layout_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
            this.I = viewFindViewById23;
            View viewFindViewById24 = viewD.findViewById(mi0.d.ot_pc_preferences_header_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
            this.J = viewFindViewById24;
            View viewFindViewById25 = viewD.findViewById(mi0.d.ot_pc_preferences_list_top_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
            this.K = viewFindViewById25;
            View viewFindViewById26 = viewD.findViewById(mi0.d.pc_title_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
            this.L = viewFindViewById26;
            View viewFindViewById27 = viewD.findViewById(mi0.d.dsid_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
            this.f = (TextView) viewFindViewById27;
            View viewFindViewById28 = viewD.findViewById(mi0.d.dsid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
            this.g = (TextView) viewFindViewById28;
            View viewFindViewById29 = viewD.findViewById(mi0.d.time_stamp);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
            this.h = (TextView) viewFindViewById29;
            View viewFindViewById30 = viewD.findViewById(mi0.d.time_stamp_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
            this.i = (TextView) viewFindViewById30;
            View viewFindViewById31 = viewD.findViewById(mi0.d.dsid_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
            this.j = (TextView) viewFindViewById31;
            View viewFindViewById32 = viewD.findViewById(mi0.d.view_powered_by_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
            this.N = (TextView) viewFindViewById32;
            View viewFindViewById33 = viewD.findViewById(mi0.d.progress_circular_pc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
            this.X = (LinearLayout) viewFindViewById33;
            if (this.E != null) {
                LinearLayout linearLayout = this.w;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.o(linearLayout, requireContext());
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
            TextView textView4 = this.Q;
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
        return viewD;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
        this.C = null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = this.v;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
            boolean z2 = true;
            RelativeLayout relativeLayout = null;
            if (z) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            if (com.onetrust.otpublishers.headless.cmp.h.v(context)) {
                b bVar = new b(sharedPreferences, view);
                LinearLayout linearLayout = this.X;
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
                com.onetrust.otpublishers.headless.cmp.api.b bVar2 = new com.onetrust.otpublishers.headless.cmp.api.b(context);
                String str = com.onetrust.otpublishers.headless.cmp.h.b;
                e0 viewLifecycleOwner = getViewLifecycleOwner();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                Intrinsics.checkNotNullParameter(bVar, "callback");
                Intrinsics.checkNotNullParameter(str, "environment");
                bVar2.e(context, viewLifecycleOwner, new com.onetrust.otpublishers.headless.cmp.api.j(bVar2, str, oTPublishersHeadlessSDK, bVar));
            } else {
                LinearLayout linearLayout2 = this.X;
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
                h0(sharedPreferences, view);
            }
        }
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
    }

    public final void q0(String str) {
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(17);
        bVar.d = str;
        if (this.E != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, this.C);
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void s0() {
        String proxyDomainURLString;
        ImageView imageView;
        Drawable pcLogo;
        Drawable pcLogo2;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVarE;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.G;
        ImageView imageView2 = null;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVarE2 = zVar != null ? zVar.E() : null;
        ImageView imageView3 = this.q;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView3 = null;
        }
        imageView3.setVisibility(rVarE2 != null ? rVarE2.c() : 8);
        ImageView imageView4 = this.q;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView4 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.G;
        imageView4.setContentDescription((zVar2 == null || (rVarE = zVar2.E()) == null) ? null : rVarE.a());
        if (rVarE2 == null || rVarE2.c() != 0) {
            return;
        }
        int iB = com.onetrust.otpublishers.headless.UI.Helper.m.b(requireActivity(), true);
        int iB2 = com.onetrust.otpublishers.headless.UI.Helper.m.b(requireActivity(), false) / 2;
        int i = iB / 9;
        int dimensionPixelSize = getResources().getDimensionPixelSize(mi0.b.ot_margin_very_small);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB2, i);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        ImageView imageView5 = this.q;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView5 = null;
        }
        imageView5.setLayoutParams(layoutParams);
        if (com.onetrust.otpublishers.headless.Internal.Helper.j.e(requireContext())) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iB2, i);
            layoutParams2.addRule(18);
            layoutParams2.setMargins(0, dimensionPixelSize, getResources().getDimensionPixelSize(mi0.b.ot_logo_margin), 0);
            ImageView imageView6 = this.q;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
                imageView6 = null;
            }
            imageView6.setLayoutParams(layoutParams2);
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.n.b(requireContext())) {
            OTConfiguration oTConfiguration = this.D;
            if (oTConfiguration == null || (pcLogo2 = oTConfiguration.getPcLogo()) == null) {
                return;
            }
            OTLogger.c("OTCMPPC", "Loading offline logo for PC.");
            ImageView imageView7 = this.q;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            } else {
                imageView2 = imageView7;
            }
            imageView2.setImageDrawable(pcLogo2);
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.n.c(requireContext()) && !com.onetrust.otpublishers.headless.Internal.Network.m.a(requireContext())) {
            OTConfiguration oTConfiguration2 = this.D;
            if (oTConfiguration2 == null || (pcLogo = oTConfiguration2.getPcLogo()) == null) {
                return;
            }
            OTLogger.c("OTCMPPC", "Loading offline set logo for PC.");
            ImageView imageView8 = this.q;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            } else {
                imageView2 = imageView8;
            }
            imageView2.setImageDrawable(pcLogo);
            return;
        }
        String strB = rVarE2.b();
        try {
            proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strB)));
        } catch (MalformedURLException e) {
            OTLogger.g("OTCMPPC", "Error while fetching PC Logo using proxy" + e.getMessage());
            proxyDomainURLString = null;
        }
        ImageView imageView9 = this.q;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcLogo");
            imageView = null;
        } else {
            imageView = imageView9;
        }
        com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ot, 10000, imageView, proxyDomainURLString, strB, "Preference Center");
    }

    /* JADX WARN: Code duplicated, block: B:232:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:234:0x04da  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:238:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:239:0x04ff  */
    @SuppressLint({"WrongConstant"})
    public final void t0() {
        int i;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        TextView textView;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n nVar;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.G;
        if (zVar != null) {
            String strQ = zVar.q();
            if (strQ != null && strQ.length() != 0) {
                String strQ2 = zVar.q();
                RelativeLayout relativeLayout = this.u;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceCenter");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strQ2));
                View view = this.k;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    view = null;
                }
                view.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strQ2));
                LinearLayout linearLayout = this.w;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("footerLayout");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-1, strQ2));
                OTLogger.c("OT_Automation", "BG color PC: " + strQ2);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarE = zVar.e();
            Intrinsics.checkNotNullExpressionValue(cVarE, "getSummaryTitleTextProperty(...)");
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView2 = null;
            }
            k0(textView2, cVarE);
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView3 = null;
            }
            r0.o0(textView3, true);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD = zVar.d();
            Intrinsics.checkNotNullExpressionValue(cVarD, "getSummaryTitleDescriptionTextProperty(...)");
            TextView textView4 = this.a;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                textView4 = null;
            }
            k0(textView4, cVarD);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB = zVar.I().b();
            Intrinsics.checkNotNullExpressionValue(cVarB, "getLinkTextProperty(...)");
            TextView textView5 = this.e;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView5 = null;
            }
            k0(textView5, cVarB);
            TextView textView6 = this.e;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView6 = null;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(zVar.I().a(), textView6);
            String strD = zVar.D();
            if (strD != null && strD.length() != 0) {
                TextView textView7 = this.e;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                    textView7 = null;
                }
                textView7.setContentDescription(zVar.I().b().c() + ". " + zVar.D() + ". " + zVar.G());
            }
            TextView textView8 = this.e;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cookiePolicyLink");
                textView8 = null;
            }
            a.a(textView8, this.F);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarL = zVar.l();
            Intrinsics.checkNotNullExpressionValue(cVarL, "getVendorSdkTitleTextProperty(...)");
            TextView textView9 = this.O;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView9 = null;
            }
            k0(textView9, cVarL);
            TextView textView10 = this.O;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionTitle");
                textView10 = null;
            }
            r0.o0(textView10, true);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2 = zVar.k().b();
            Intrinsics.checkNotNullExpressionValue(cVarB2, "getLinkTextProperty(...)");
            TextView textView11 = this.d;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView11 = null;
            }
            k0(textView11, cVarB2);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB3 = zVar.c().b();
            Intrinsics.checkNotNullExpressionValue(cVarB3, "getLinkTextProperty(...)");
            TextView textView12 = this.Q;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView12 = null;
            }
            k0(textView12, cVarB3);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarK = zVar.K();
            Intrinsics.checkNotNullExpressionValue(cVarK, "getPurposeTitleTextProperty(...)");
            TextView textView13 = this.c;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterPreferencesText");
                textView13 = null;
            }
            k0(textView13, cVarK);
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVarK2 = zVar.K();
            Intrinsics.checkNotNullExpressionValue(cVarK2, "getPurposeTitleTextProperty(...)");
            View view2 = this.K;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceListTopDivider");
                view2 = null;
            }
            view2.setVisibility(cVarK2.f);
            TextView textView14 = this.c;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterPreferencesText");
                textView14 = null;
            }
            r0.o0(textView14, true);
            TextView textView15 = this.d;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView15 = null;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(zVar.H(), textView15);
            TextView textView16 = this.Q;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView16 = null;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.g(zVar.H(), textView16);
            String strA = zVar.a();
            if (strA != null && strA.length() != 0) {
                TextView textView17 = this.d;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                    textView17 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.d(textView17, strA);
                TextView textView18 = this.Q;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                    textView18 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.d(textView18, strA);
                ImageView imageView = this.r;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("copyDsID");
                    imageView = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.q(imageView, strA);
            }
            s0();
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarN = zVar.n();
            Intrinsics.checkNotNullExpressionValue(hVarN, "getAcceptAllButtonProperty(...)");
            Button button = this.l;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAllowAll");
                button = null;
            }
            l0(hVarN, button);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarM = zVar.M();
            Intrinsics.checkNotNullExpressionValue(hVarM, "getRejectAllButtonProperty(...)");
            Button button2 = this.n;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectAll");
                button2 = null;
            }
            l0(hVarM, button2);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS = zVar.s();
            Intrinsics.checkNotNullExpressionValue(hVarS, "getConfirmMyChoiceProperty(...)");
            Button button3 = this.m;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnConfirmChoices");
                button3 = null;
            }
            l0(hVarS, button3);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarN2 = zVar.n();
            Intrinsics.checkNotNullExpressionValue(hVarN2, "getAcceptAllButtonProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarM2 = zVar.M();
            Intrinsics.checkNotNullExpressionValue(hVarM2, "getRejectAllButtonProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS2 = zVar.s();
            Intrinsics.checkNotNullExpressionValue(hVarS2, "getConfirmMyChoiceProperty(...)");
            m0(hVarN2, hVarM2, hVarS2);
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVarR = zVar.r();
            Intrinsics.checkNotNullExpressionValue(iVarR, "getCloseButtonProperty(...)");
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
            imageView2.setVisibility(iVarR.h.c);
            imageView2.setContentDescription(iVarR.h.b());
            button4.setVisibility(iVarR.i.g());
            com.onetrust.otpublishers.headless.UI.UIProperty.o oVar = iVarR.h;
            if (oVar.c == 0 && (str = oVar.a) != null && str.length() != 0) {
                imageView2.getDrawable().setTint(Color.parseColor(iVarR.h.a));
            } else if (iVarR.g) {
                textView19.setVisibility(0);
                textView19.setText(iVarR.i.e());
                textView19.setTextColor(Color.parseColor(iVarR.i.f()));
                a.a(textView19, this.F);
                String strE = iVarR.i.e();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.G;
                textView19.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.b(strE, zVar2 != null ? zVar2.d0 : null));
            } else if (iVarR.i.g() == 0) {
                button4.setVisibility(iVarR.i.g());
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = iVarR.i;
                Intrinsics.checkNotNullExpressionValue(hVar2, "getButtonProperty(...)");
                button4.setText(hVar2.e());
                String strF = hVar2.f();
                if (strF != null && strF.length() != 0) {
                    button4.setTextColor(Color.parseColor(hVar2.f()));
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar2.a.b)) {
                    String str2 = hVar2.a.b;
                    button4.setTextSize(str2 != null ? Float.parseFloat(str2) : 16.0f);
                }
                if (this.E != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.p(button4, hVar2.a, this.D);
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.k(requireContext(), button4, hVar2, hVar2.b, hVar2.d);
            }
            View view3 = this.L;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navDivider");
                view3 = null;
            }
            view3.setVisibility((!iVarR.g && iVarR.f == 8 && iVarR.i.g() == 8) ? 8 : 0);
            Context context = this.v;
            if (context != null) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.y;
                if (oTPublishersHeadlessSDK != null) {
                    com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.C;
                    OTConfiguration oTConfiguration = this.D;
                    JSONArray jSONArrayT = new com.onetrust.otpublishers.headless.cmp.a(context).t();
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.W;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcDataObj");
                        aVar3 = null;
                    }
                    i = 8;
                    nVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n(context, oTPublishersHeadlessSDK, aVar2, this, oTConfiguration, jSONArrayT, aVar3);
                } else {
                    i = 8;
                    nVar = null;
                }
                JSONObject jSONObject = com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n.m;
                com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n.a.a(this.V);
                RecyclerView recyclerView = this.k;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView = null;
                }
                recyclerView.setAdapter(nVar);
            } else {
                i = 8;
            }
            u0();
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.G;
            if (zVar3 != null && zVar3.a0) {
                View view4 = this.M;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
                    view4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.n(view4);
                View view5 = this.H;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorListTopDivider");
                    view5 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.n(view5);
                View view6 = this.I;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("acceptButtonTopDivider");
                    view6 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.n(view6);
                View view7 = this.J;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
                    view7 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.n(view7);
            }
            TextView textView20 = this.d;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showVendorsList");
                textView20 = null;
            }
            if (textView20.getVisibility() != 0) {
                View view8 = this.S;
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
                View view9 = this.R;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionLineBreak");
                    view9 = null;
                }
                view9.setVisibility(i);
            }
            TextView textView22 = this.Q;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showSdkList");
                textView22 = null;
            }
            if (textView22.getVisibility() == i) {
                View view10 = this.S;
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
                    View view11 = this.R;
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
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z2 = true;
                        aVar = null;
                    } else {
                        z2 = z;
                        aVar = null;
                    }
                }
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    z = false;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z = false;
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(contextRequireContext, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    z2 = z;
                    aVar = null;
                    hVar = null;
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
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
                TextView textView25 = this.Q;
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
            if (StringsKt.equals(zVar.X, "true", true)) {
                TextView textView27 = this.f;
                if (textView27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdTitle");
                    textView27 = null;
                }
                o0(zVar, textView27);
                TextView textView28 = this.j;
                if (textView28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsIdDescription");
                    textView28 = null;
                }
                o0(zVar, textView28);
                TextView textView29 = this.g;
                if (textView29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dsId");
                    textView29 = null;
                }
                o0(zVar, textView29);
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
            o0(zVar, textView33);
            TextView textView34 = this.h;
            if (textView34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeStamp");
                textView = null;
            } else {
                textView = textView34;
            }
            o0(zVar, textView);
        }
    }

    public final void u0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.G;
        View view = null;
        String strC = zVar != null ? zVar.C() : null;
        OTLogger.c("OT_Automation", "setSectionDividerColor PC: " + strC);
        View view2 = this.H;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorListTopDivider");
            view2 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view2);
        View view3 = this.I;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("acceptButtonTopDivider");
            view3 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view3);
        View view4 = this.R;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorSdkListSectionLineBreak");
            view4 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view4);
        View view5 = this.S;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vendorListLinkLineBreak");
            view5 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view5);
        View view6 = this.J;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceListTitleTopDivider");
            view6 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view6);
        View view7 = this.K;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferenceListTopDivider");
            view7 = null;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view7);
        View view8 = this.M;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dsIdDivider");
        } else {
            view = view8;
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.l(strC, view);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    @Override // com.onetrust.otpublishers.headless.UI.adapter.t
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
            com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n nVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.n) recyclerView2.getAdapter();
            if (nVar != null) {
                Context context = nVar.a;
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
                boolean z2 = true;
                if (z) {
                    if (z) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            hVar = null;
                            z2 = false;
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z2 = false;
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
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
                nVar.f = jSONArray;
                nVar.notifyItemRangeChanged(0, jSONArray.length());
            }
        }
    }
}
