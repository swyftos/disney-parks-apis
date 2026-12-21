package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/A;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/c$a;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVPCSubGroupDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVPCSubGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCSubGroupDetailFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1125:1\n260#2:1126\n1#3:1127\n*S KotlinDebug\n*F\n+ 1 OTCMPTVPCSubGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCSubGroupDetailFragment\n*L\n477#1:1126\n*E\n"})
public final class A extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a, View.OnKeyListener, View.OnFocusChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Button A;
    public Button B;
    public LinearLayout C;
    public Button D;
    public String E;
    public TextView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.f K;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.g L;
    public boolean N;
    public boolean O;
    public boolean P;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public Context g;
    public TextView h;
    public OTPublishersHeadlessSDK i;
    public JSONObject j;
    public LinearLayout k;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.d l;
    public boolean m;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c n;
    public View o;
    public LinearLayout p;
    public LinearLayout q;
    public TextView r;
    public CheckBox s;
    public CheckBox t;
    public CheckBox u;
    public CheckBox v;
    public ImageButton w;
    public int x;
    public LinearLayout y;
    public LinearLayout z;
    public final String F = "#00FFFFFF";
    public boolean M = true;

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a() {
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i, boolean z, boolean z2) {
    }

    public final void b(boolean z) {
        this.N = z;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:267:0x051d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    public final void c() {
        boolean z;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA;
        JSONObject jSONObject;
        String strOptString;
        String str;
        int i;
        String str2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVarC;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        boolean z2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVar3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cN;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarF;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA5;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarP;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA6;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarF2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA7;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarP2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cB4;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA8;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.t tVarA9;
        JSONObject jSONObject2 = this.j;
        String strL = null;
        this.L = jSONObject2 != null ? com.onetrust.otpublishers.headless.cmp.g.a(jSONObject2) : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar2 = this.K;
        if (fVar2 == null || !fVar2.d()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar3 = this.K;
            String strH = (fVar3 == null || (tVarA = fVar3.a()) == null) ? null : tVarA.h();
            if (strH == null || strH.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        this.M = z;
        Context contextRequireContext = requireContext();
        TextView textView = this.a;
        Intrinsics.checkNotNull(textView);
        JSONObject jSONObject3 = this.j;
        com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext, textView, jSONObject3 != null ? jSONObject3.optString("groupName") : null);
        if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
            TextView textView2 = this.a;
            Intrinsics.checkNotNull(textView2);
            textView2.setTextAlignment(5);
        }
        TextView textView3 = this.d;
        Intrinsics.checkNotNull(textView3);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar4 = this.K;
        textView3.setText((fVar4 == null || (tVarA9 = fVar4.a()) == null) ? null : tVarA9.a());
        TextView textView4 = this.e;
        Intrinsics.checkNotNull(textView4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar5 = this.K;
        textView4.setText((fVar5 == null || (tVarA8 = fVar5.a()) == null) ? null : tVarA8.g());
        TextView textView5 = this.h;
        Intrinsics.checkNotNull(textView5);
        textView5.setVisibility(8);
        TextView textView6 = this.b;
        Intrinsics.checkNotNull(textView6);
        textView6.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar = this.L;
        Boolean boolValueOf = gVar != null ? Boolean.valueOf(gVar.g()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject jSONObject4 = this.j;
            Intrinsics.checkNotNull(jSONObject4);
            if (com.onetrust.otpublishers.headless.Internal.d.a(jSONObject4.optString("descriptionLegal"))) {
                TextView textView7 = this.b;
                Intrinsics.checkNotNull(textView7);
                textView7.setVisibility(0);
                Context contextRequireContext2 = requireContext();
                TextView textView8 = this.b;
                Intrinsics.checkNotNull(textView8);
                jSONObject = this.j;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("groupDescription");
                } else {
                    strOptString = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext2, textView8, strOptString);
                if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
                    TextView textView9 = this.b;
                    Intrinsics.checkNotNull(textView9);
                    textView9.setTextAlignment(5);
                }
            } else {
                TextView textView10 = this.h;
                Intrinsics.checkNotNull(textView10);
                textView10.setVisibility(0);
                Context contextRequireContext3 = requireContext();
                TextView textView11 = this.h;
                Intrinsics.checkNotNull(textView11);
                JSONObject jSONObject5 = this.j;
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext3, textView11, jSONObject5 != null ? jSONObject5.optString("descriptionLegal") : null);
                if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
                    TextView textView12 = this.h;
                    Intrinsics.checkNotNull(textView12);
                    textView12.setTextAlignment(5);
                }
            }
        } else {
            TextView textView13 = this.b;
            Intrinsics.checkNotNull(textView13);
            textView13.setVisibility(0);
            Context contextRequireContext4 = requireContext();
            TextView textView14 = this.b;
            Intrinsics.checkNotNull(textView14);
            jSONObject = this.j;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("groupDescription");
            } else {
                strOptString = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext4, textView14, strOptString);
            if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
                TextView textView15 = this.b;
                Intrinsics.checkNotNull(textView15);
                textView15.setTextAlignment(5);
            }
        }
        Button button = this.A;
        Intrinsics.checkNotNull(button);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar6 = this.K;
        button.setText((fVar6 == null || (tVarA7 = fVar6.a()) == null || (lVarP2 = tVarA7.p()) == null || (cB4 = lVarP2.b()) == null) ? null : cB4.b());
        Button button2 = this.B;
        Intrinsics.checkNotNull(button2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar7 = this.K;
        button2.setText((fVar7 == null || (tVarA6 = fVar7.a()) == null || (lVarF2 = tVarA6.f()) == null || (cB3 = lVarF2.b()) == null) ? null : cB3.b());
        LinearLayout linearLayout = this.y;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.z;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar2 = this.L;
        Boolean boolValueOf2 = gVar2 != null ? Boolean.valueOf(gVar2.g()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar8 = this.K;
            String strB = (fVar8 == null || (tVarA5 = fVar8.a()) == null || (lVarP = tVarA5.p()) == null || (cB2 = lVarP.b()) == null) ? null : cB2.b();
            if (strB != null && strB.length() != 0) {
                LinearLayout linearLayout3 = this.y;
                Intrinsics.checkNotNull(linearLayout3);
                linearLayout3.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar3 = this.L;
        Boolean boolValueOf3 = gVar3 != null ? Boolean.valueOf(gVar3.b()) : null;
        Intrinsics.checkNotNull(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar9 = this.K;
            String strB2 = (fVar9 == null || (tVarA4 = fVar9.a()) == null || (lVarF = tVarA4.f()) == null || (cB = lVarF.b()) == null) ? null : cB.b();
            if (strB2 != null && strB2.length() != 0) {
                LinearLayout linearLayout4 = this.z;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.setVisibility(0);
            }
        }
        ImageButton imageButton = this.w;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setVisibility(0);
        try {
            JSONObject jSONObject6 = this.j;
            String strOptString2 = jSONObject6 != null ? jSONObject6.optString("vendorsLinkedInfo") : null;
            if (com.onetrust.otpublishers.headless.Internal.d.a(strOptString2)) {
                TextView textView16 = this.G;
                Intrinsics.checkNotNull(textView16);
                textView16.setVisibility(8);
            } else {
                Context contextRequireContext5 = requireContext();
                TextView textView17 = this.G;
                Intrinsics.checkNotNull(textView17);
                com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(contextRequireContext5, textView17, strOptString2);
                if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(requireContext())) {
                    TextView textView18 = this.G;
                    Intrinsics.checkNotNull(textView18);
                    textView18.setTextAlignment(5);
                }
                TextView textView19 = this.G;
                Intrinsics.checkNotNull(textView19);
                textView19.setVisibility(0);
                TextView textView20 = this.G;
                Intrinsics.checkNotNull(textView20);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar10 = this.K;
                String strC = (fVar10 == null || (tVarA3 = fVar10.a()) == null || (cN = tVarA3.n()) == null) ? null : cN.c();
                Intrinsics.checkNotNull(strC);
                textView20.setTextColor(Color.parseColor(strC));
            }
        } catch (JSONException e) {
            OTLogger.c("TVPCDetail", "json exception on vendor count calculation" + e.getMessage());
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar11 = this.K;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB = fVar11 != null ? fVar11.b() : null;
        Intrinsics.checkNotNull(uVarB);
        String str3 = uVarB.a;
        Intrinsics.checkNotNull(str3);
        this.E = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str3);
        String str4 = uVarB.y.c;
        String str5 = "#696969";
        if (str4 == null || str4.length() <= 0) {
            str = "#696969";
        } else {
            str = uVarB.y.c;
            Intrinsics.checkNotNull(str);
        }
        TextView textView21 = this.b;
        Intrinsics.checkNotNull(textView21);
        textView21.setTextColor(Color.parseColor(str));
        TextView textView22 = this.a;
        Intrinsics.checkNotNull(textView22);
        textView22.setTextColor(Color.parseColor(str));
        LinearLayout linearLayout5 = this.k;
        Intrinsics.checkNotNull(linearLayout5);
        linearLayout5.setBackgroundColor(Color.parseColor(this.E));
        View view = this.o;
        Intrinsics.checkNotNull(view);
        view.setBackgroundColor(Color.parseColor(str));
        TextView textView23 = this.c;
        Intrinsics.checkNotNull(textView23);
        textView23.setTextColor(Color.parseColor(str));
        TextView textView24 = this.h;
        Intrinsics.checkNotNull(textView24);
        textView24.setTextColor(Color.parseColor(str));
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, this.A, uVarB.L);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, this.B, uVarB.L);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, this.D, uVarB.L);
        a(str, this.F);
        b(str, this.F);
        ImageView imageView = this.H;
        Intrinsics.checkNotNull(imageView);
        imageView.getDrawable().setTint(Color.parseColor(str));
        ImageView imageView2 = this.J;
        Intrinsics.checkNotNull(imageView2);
        imageView2.getDrawable().setTint(Color.parseColor(str));
        ImageView imageView3 = this.I;
        Intrinsics.checkNotNull(imageView3);
        imageView3.getDrawable().setTint(Color.parseColor(str));
        String str6 = uVarB.y.c;
        if (str6 != null && str6.length() != 0) {
            str5 = uVarB.y.c;
            Intrinsics.checkNotNull(str5);
        }
        C0150c c0150c = uVarB.L;
        ImageButton imageButton2 = this.w;
        Intrinsics.checkNotNull(imageButton2);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, (ImageView) imageButton2, str5);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar4 = this.L;
        Intrinsics.checkNotNull(gVar4);
        Intrinsics.checkNotNullParameter(gVar4, "purposeData");
        boolean z3 = gVar4.e;
        LinearLayout linearLayout6 = this.p;
        Intrinsics.checkNotNull(linearLayout6);
        linearLayout6.setVisibility(8);
        LinearLayout linearLayout7 = this.q;
        Intrinsics.checkNotNull(linearLayout7);
        linearLayout7.setVisibility(8);
        if (gVar4.a || gVar4.d) {
            LinearLayout linearLayout8 = this.p;
            Intrinsics.checkNotNull(linearLayout8);
            linearLayout8.setVisibility(0);
        }
        if (gVar4.f) {
            if (gVar4.d) {
                LinearLayout linearLayout9 = this.p;
                Intrinsics.checkNotNull(linearLayout9);
                linearLayout9.setVisibility(0);
            }
            if (gVar4.c) {
                LinearLayout linearLayout10 = this.q;
                Intrinsics.checkNotNull(linearLayout10);
                linearLayout10.setVisibility(0);
            }
        }
        LinearLayout linearLayout11 = this.p;
        Intrinsics.checkNotNull(linearLayout11);
        if (linearLayout11.getVisibility() == 0) {
            ImageButton imageButton3 = this.w;
            Intrinsics.checkNotNull(imageButton3);
            imageButton3.setNextFocusDownId(R$id.tv_sg_card_on);
        } else {
            ImageButton imageButton4 = this.w;
            Intrinsics.checkNotNull(imageButton4);
            imageButton4.setNextFocusDownId(R$id.tv_category_desc);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar5 = this.L;
        Intrinsics.checkNotNull(gVar5);
        if (gVar5.f) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar12 = this.K;
            String str7 = (fVar12 == null || (tVar3 = fVar12.l) == null || (lVar2 = tVar3.r) == null || (c2 = lVar2.a) == null) ? null : c2.e;
            if (str7 != null && str7.length() != 0) {
                LinearLayout linearLayout12 = this.y;
                Intrinsics.checkNotNull(linearLayout12);
                linearLayout12.setVisibility(0);
            }
        }
        if (gVar5.l) {
            LinearLayout linearLayout13 = this.z;
            Intrinsics.checkNotNull(linearLayout13);
            linearLayout13.setVisibility(0);
        }
        LinearLayout linearLayout14 = this.C;
        Intrinsics.checkNotNull(linearLayout14);
        Intrinsics.checkNotNullParameter(gVar5, "purposeData");
        linearLayout14.setVisibility((gVar5.i && (z2 = gVar5.m) && z2) ? 0 : 8);
        Button button3 = this.D;
        Intrinsics.checkNotNull(button3);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar13 = this.K;
        button3.setText((fVar13 == null || (tVar2 = fVar13.l) == null || (lVar = tVar2.q) == null || (c = lVar.a) == null) ? null : c.e);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar6 = this.L;
        if (gVar6 == null || !gVar6.f()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.g gVar7 = this.L;
            Intrinsics.checkNotNull(gVar7);
            if (this.M) {
                CheckBox checkBox = this.u;
                Intrinsics.checkNotNull(checkBox);
                checkBox.setVisibility(8);
                CheckBox checkBox2 = this.v;
                Intrinsics.checkNotNull(checkBox2);
                checkBox2.setVisibility(8);
                TextView textView25 = this.d;
                if (textView25 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar14 = this.K;
                    if (fVar14 == null || !fVar14.b) {
                        str2 = (fVar14 == null || (tVar = fVar14.l) == null) ? null : tVar.h;
                    } else {
                        str2 = fVar14.c;
                    }
                    textView25.setText(str2);
                }
                TextView textView26 = this.e;
                Intrinsics.checkNotNull(textView26);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar15 = this.K;
                Intrinsics.checkNotNull(fVar15);
                textView26.setText(fVar15.d);
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
                JSONObject jSONObject7 = this.j;
                Intrinsics.checkNotNull(jSONObject7);
                int purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject7.optString("groupId"));
                if (gVar7.c) {
                    JSONObject jSONObject8 = this.j;
                    Intrinsics.checkNotNull(jSONObject8);
                    if (jSONObject8.has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                } else {
                    i = 8;
                }
                LinearLayout linearLayout15 = this.q;
                Intrinsics.checkNotNull(linearLayout15);
                linearLayout15.setVisibility(i);
                CheckBox checkBox3 = this.t;
                Intrinsics.checkNotNull(checkBox3);
                checkBox3.setVisibility(i);
                CheckBox checkBox4 = this.s;
                Intrinsics.checkNotNull(checkBox4);
                checkBox4.setVisibility(0);
                a(i, purposeLegitInterestLocal);
            } else {
                CheckBox checkBox5 = this.u;
                if (checkBox5 != null) {
                    checkBox5.setVisibility(0);
                }
                CheckBox checkBox6 = this.v;
                if (checkBox6 != null) {
                    checkBox6.setVisibility(0);
                }
                CheckBox checkBox7 = this.s;
                if (checkBox7 != null) {
                    checkBox7.setVisibility(8);
                }
                CheckBox checkBox8 = this.t;
                if (checkBox8 != null) {
                    checkBox8.setVisibility(8);
                }
                JSONObject jSONObject9 = this.j;
                int i2 = (jSONObject9 == null || jSONObject9.optInt("consentToggleStatus") != -1) ? 0 : 8;
                if (!this.M && !gVar7.a) {
                    LinearLayout linearLayout16 = this.p;
                    if (linearLayout16 != null) {
                        linearLayout16.setVisibility(i2);
                    }
                    LinearLayout linearLayout17 = this.q;
                    if (linearLayout17 != null) {
                        linearLayout17.setVisibility(i2);
                    }
                }
            }
        } else {
            Intrinsics.checkNotNull(this.L);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar16 = this.K;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVarB2 = fVar16 != null ? fVar16.b() : null;
            Intrinsics.checkNotNull(uVarB2);
            String str8 = uVarB2.H.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.a(str8)) {
                LinearLayout linearLayout18 = this.p;
                if (linearLayout18 != null) {
                    linearLayout18.setVisibility(8);
                }
                LinearLayout linearLayout19 = this.q;
                if (linearLayout19 != null) {
                    linearLayout19.setVisibility(8);
                }
                TextView textView27 = this.r;
                if (textView27 != null) {
                    textView27.setVisibility(0);
                }
                TextView textView28 = this.r;
                if (textView28 != null) {
                    textView28.setText(str8);
                }
                TextView textView29 = this.r;
                if (textView29 != null) {
                    textView29.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, uVarB2.y.c));
                }
            }
        }
        TextView textView30 = this.c;
        Intrinsics.checkNotNull(textView30);
        textView30.setVisibility(8);
        View view2 = this.o;
        Intrinsics.checkNotNull(view2);
        LinearLayout linearLayout20 = this.y;
        Intrinsics.checkNotNull(linearLayout20);
        view2.setVisibility(linearLayout20.getVisibility());
        View view3 = this.o;
        Intrinsics.checkNotNull(view3);
        LinearLayout linearLayout21 = this.z;
        Intrinsics.checkNotNull(linearLayout21);
        view3.setVisibility(linearLayout21.getVisibility());
        if (this.m || (fVar = this.K) == null || (gVarC = fVar.c()) == null || !gVarC.d()) {
            View view4 = this.o;
            Intrinsics.checkNotNull(view4);
            view4.setVisibility(8);
            return;
        }
        JSONObject jSONObject10 = this.j;
        Intrinsics.checkNotNull(jSONObject10);
        JSONArray jSONArrayOptJSONArray = jSONObject10.optJSONArray("children");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "requireNonNull(...)");
        Context contextRequireContext6 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar17 = this.K;
        Intrinsics.checkNotNull(fVar17);
        this.n = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c(jSONArrayOptJSONArray, contextRequireContext6, oTPublishersHeadlessSDK2, this, fVar17, 0, this.N, 160);
        RecyclerView recyclerView = this.f;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setAdapter(this.n);
        TextView textView31 = this.c;
        Intrinsics.checkNotNull(textView31);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar18 = this.K;
        if (fVar18 != null && (tVarA2 = fVar18.a()) != null) {
            strL = tVarA2.l();
        }
        textView31.setText(strL);
        TextView textView32 = this.c;
        Intrinsics.checkNotNull(textView32);
        textView32.setVisibility(0);
        View view5 = this.o;
        Intrinsics.checkNotNull(view5);
        LinearLayout linearLayout22 = this.q;
        Intrinsics.checkNotNull(linearLayout22);
        view5.setVisibility(linearLayout22.getVisibility());
    }

    public final void d() {
        ViewOnFocusChangeListenerC0134l viewOnFocusChangeListenerC0134l;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("right_docked_dialog");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
            JSONObject jSONObject = this.j;
            if (jSONObject != null) {
                int i = ViewOnFocusChangeListenerC0134l.h;
                Intrinsics.checkNotNullParameter("GroupDetails", "fragmentTag");
                Intrinsics.checkNotNullParameter(jSONObject, "groupData");
                viewOnFocusChangeListenerC0134l = new ViewOnFocusChangeListenerC0134l();
                Bundle bundle = new Bundle();
                bundle.putString("TVIllustration", "GroupDetails");
                viewOnFocusChangeListenerC0134l.setArguments(bundle);
                Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                boolean z = viewOnFocusChangeListenerC0134l.f != null;
                viewOnFocusChangeListenerC0134l.f = jSONObject;
                if (z) {
                    viewOnFocusChangeListenerC0134l.a();
                }
            } else {
                viewOnFocusChangeListenerC0134l = null;
            }
            if (viewOnFocusChangeListenerC0134l != null) {
                viewOnFocusChangeListenerC0134l.g = this.K;
            }
            if (viewOnFocusChangeListenerC0134l != null) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(viewOnFocusChangeListenerC0134l, childFragmentManager, "");
            }
        }
    }

    public final void e() {
        H h;
        String strOptString;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
            OTLogger.a("TVPCDetail", 3, "SDK list fragment already showing, ignoring duplicate request");
            return;
        }
        if (this.P) {
            OTLogger.a("TVPCDetail", 3, "SDK list launch already in progress, ignoring duplicate request");
            return;
        }
        this.P = true;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONObject jSONObject = this.j;
        if (jSONObject != null && (strOptString = jSONObject.optString("groupId")) != null) {
            arrayList.add(strOptString);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            h = new H();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            h.setArguments(bundle);
            h.b = null;
            h.j = arrayList;
            h.x = oTPublishersHeadlessSDK;
            h.y = null;
            h.B = null;
        } else {
            h = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.K;
        H.V = fVar != null ? fVar.k : null;
        H.W = fVar != null && fVar.b;
        H.X = fVar;
        if (h != null) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(h, getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    A.a(this.f$0);
                }
            }, 500L);
        }
    }

    public final void f() {
        String strOptString;
        JSONObject jSONObject;
        String strOptString2;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
            OTLogger.a("TVPCDetail", 3, "Vendor list fragment already showing, ignoring duplicate request");
            return;
        }
        if (this.O) {
            OTLogger.a("TVPCDetail", 3, "Vendor list launch already in progress, ignoring duplicate request");
            return;
        }
        this.O = true;
        HashMap map = new HashMap();
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("groupId")) != null && (jSONObject = this.j) != null && (strOptString2 = jSONObject.optString(AnalyticsAttribute.TYPE_ATTRIBUTE)) != null) {
            Intrinsics.checkNotNull(strOptString2);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        a0 a0Var = null;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            a0 a0Var2 = new a0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            a0Var2.setArguments(bundle);
            a0Var2.d = null;
            a0Var2.c = null;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            a0Var2.b = oTPublishersHeadlessSDK;
            a0Var2.l = oTPublishersHeadlessSDK.getOtVendorUtils();
            Intrinsics.checkNotNullParameter(map, "purposeMap");
            a0Var2.k = true;
            a0Var2.j = map;
            a0Var2.C = OTVendorListMode.IAB;
            a0Var2.E = null;
            a0Var = a0Var2;
        }
        if (a0Var != null) {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(a0Var, getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    A.b(this.f$0);
                }
            }, 500L);
        }
    }

    public final void g() {
        LinearLayout linearLayout = this.p;
        if (linearLayout != null) {
            Intrinsics.checkNotNull(linearLayout);
            if (linearLayout.getVisibility() == 0) {
                LinearLayout linearLayout2 = this.p;
                Intrinsics.checkNotNull(linearLayout2);
                linearLayout2.requestFocus();
                new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        A.c(this.f$0);
                    }
                }, 100L);
                return;
            }
        }
        LinearLayout linearLayout3 = this.q;
        if (linearLayout3 != null) {
            Intrinsics.checkNotNull(linearLayout3);
            if (linearLayout3.getVisibility() == 0) {
                LinearLayout linearLayout4 = this.q;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.requestFocus();
                new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        A.d(this.f$0);
                    }
                }, 100L);
                return;
            }
        }
        TextView textView = this.b;
        if (textView != null) {
            Intrinsics.checkNotNull(textView);
            textView.requestFocus();
            TextView textView2 = this.b;
            Intrinsics.checkNotNull(textView2);
            textView2.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
        }
    }

    public final void h() {
        this.m = true;
    }

    public final void i() {
        if (this.M) {
            CheckBox checkBox = this.t;
            if (checkBox != null) {
                checkBox.setChecked(!checkBox.isChecked());
                return;
            }
            return;
        }
        CheckBox checkBox2 = this.v;
        if (checkBox2 == null || checkBox2.isChecked()) {
            return;
        }
        a(false);
        CheckBox checkBox3 = this.u;
        if (checkBox3 != null) {
            checkBox3.setChecked(false);
        }
        checkBox2.setChecked(true);
        this.x = 1;
    }

    public final void j() {
        if (this.M) {
            CheckBox checkBox = this.s;
            Intrinsics.checkNotNull(checkBox);
            boolean z = !checkBox.isChecked();
            CheckBox checkBox2 = this.s;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(z);
            a(z);
            this.x = this.x > 1 ? 3 : 1;
            return;
        }
        CheckBox checkBox3 = this.u;
        if (checkBox3 == null || checkBox3.isChecked()) {
            return;
        }
        a(true);
        checkBox3.setChecked(true);
        CheckBox checkBox4 = this.v;
        if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
        this.x = 1;
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setStyle(0, R$style.OTRightSlideSheetStyle);
        this.g = getContext();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                A.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return A.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context contextRequireContext = requireContext();
        int i = R$layout.ot_pc_subgroupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(contextRequireContext) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        a(viewInflate);
        c();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
        Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
        Object systemService = contextRequireContext2.getSystemService("accessibility");
        String strB = null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return viewInflate;
        }
        TextView textView = this.a;
        Intrinsics.checkNotNull(textView);
        ViewCompat.setAccessibilityHeading(textView, true);
        TextView textView2 = this.c;
        Intrinsics.checkNotNull(textView2);
        ViewCompat.setAccessibilityHeading(textView2, true);
        ImageButton imageButton = this.w;
        Intrinsics.checkNotNull(imageButton);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.K;
        if (fVar != null && (uVar = fVar.k) != null && (jVar = uVar.Z) != null) {
            strB = jVar.b();
        }
        Intrinsics.checkNotNull(strB);
        imageButton.setContentDescription(strB);
        LinearLayout linearLayout = this.p;
        Intrinsics.checkNotNull(linearLayout);
        ViewCompat.setAccessibilityDelegate(linearLayout, new C0141t(this));
        LinearLayout linearLayout2 = this.q;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setAccessibilityDelegate(new C0142u(this));
        Button button = this.B;
        Intrinsics.checkNotNull(button);
        button.setAccessibilityDelegate(new C0143v(this));
        Button button2 = this.A;
        Intrinsics.checkNotNull(button2);
        button2.setAccessibilityDelegate(new C0144w(this));
        Button button3 = this.D;
        Intrinsics.checkNotNull(button3);
        button3.setAccessibilityDelegate(new C0145x(this));
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.K;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = fVar != null ? fVar.k : null;
        Intrinsics.checkNotNull(uVar);
        String str2 = uVar.y.c;
        String str3 = "#696969";
        if (str2 == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            str = uVar.y.c;
            Intrinsics.checkNotNull(str);
        }
        if (view.getId() == R$id.tv_sg_card_on) {
            if (z) {
                String str4 = uVar.L.j;
                Intrinsics.checkNotNull(str4);
                String str5 = uVar.L.i;
                Intrinsics.checkNotNull(str5);
                a(str4, str5);
            } else {
                a(str, this.F);
            }
        }
        if (view.getId() == R$id.tv_sg_card_off) {
            if (z) {
                String str6 = uVar.L.j;
                Intrinsics.checkNotNull(str6);
                String str7 = uVar.L.i;
                Intrinsics.checkNotNull(str7);
                b(str6, str7);
            } else {
                b(str, this.F);
            }
        }
        if (view.getId() == R$id.list_of_partners_tv) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, this.A, uVar.L);
        }
        if (view.getId() == R$id.list_of_policy_link_tv) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, this.B, uVar.L);
        }
        if (view.getId() == R$id.list_of_sdks_sg_tv) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, this.D, uVar.L);
        }
        if (view.getId() == R$id.tv_sub_grp_back) {
            String str8 = uVar.y.c;
            if (str8 != null && str8.length() != 0) {
                str3 = uVar.y.c;
                Intrinsics.checkNotNull(str3);
            }
            C0150c c0150c = uVar.L;
            ImageButton imageButton = this.w;
            Intrinsics.checkNotNull(imageButton);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton, str3);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (!this.M) {
            if (view.getId() == R$id.tv_sg_card_on && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.u;
                Intrinsics.checkNotNull(checkBox);
                if (!checkBox.isChecked()) {
                    a(true);
                    CheckBox checkBox2 = this.u;
                    Intrinsics.checkNotNull(checkBox2);
                    checkBox2.setChecked(true);
                    CheckBox checkBox3 = this.v;
                    Intrinsics.checkNotNull(checkBox3);
                    checkBox3.setChecked(false);
                    this.x = 1;
                }
            } else if (view.getId() == R$id.tv_sg_card_off && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
                CheckBox checkBox4 = this.v;
                Intrinsics.checkNotNull(checkBox4);
                if (!checkBox4.isChecked()) {
                    a(false);
                    CheckBox checkBox5 = this.u;
                    Intrinsics.checkNotNull(checkBox5);
                    checkBox5.setChecked(false);
                    CheckBox checkBox6 = this.v;
                    Intrinsics.checkNotNull(checkBox6);
                    checkBox6.setChecked(true);
                    this.x = 1;
                }
            }
            TextView textView = this.d;
            Intrinsics.checkNotNull(textView);
            ViewCompat.setAccessibilityDelegate(textView, new C0146y(this));
            TextView textView2 = this.e;
            Intrinsics.checkNotNull(textView2);
            ViewCompat.setAccessibilityDelegate(textView2, new C0147z(this));
            TextView textView3 = this.d;
            Intrinsics.checkNotNull(textView3);
            textView3.sendAccessibilityEvent(2048);
        } else if (view.getId() == R$id.tv_sg_card_on && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            CheckBox checkBox7 = this.s;
            Intrinsics.checkNotNull(checkBox7);
            boolean z = !checkBox7.isChecked();
            CheckBox checkBox8 = this.s;
            Intrinsics.checkNotNull(checkBox8);
            checkBox8.setChecked(z);
            a(z);
        } else if (view.getId() == R$id.tv_sg_card_off && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            CheckBox checkBox9 = this.t;
            Intrinsics.checkNotNull(checkBox9);
            CheckBox checkBox10 = this.t;
            Intrinsics.checkNotNull(checkBox10);
            checkBox9.setChecked(!checkBox10.isChecked());
        }
        if (view.getId() == R$id.list_of_partners_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            f();
            return true;
        }
        if (view.getId() == R$id.list_of_policy_link_tv && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            d();
            return true;
        }
        if (view.getId() == R$id.tv_sub_grp_back && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            b();
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            b();
        }
        if (view.getId() != R$id.list_of_sdks_sg_tv || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        e();
        return true;
    }

    public final void onResume() {
        Integer numValueOf;
        super/*androidx.fragment.app.Fragment*/.onResume();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        JSONObject jSONObject = this.j;
        Intrinsics.checkNotNull(jSONObject);
        int purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject.optString("groupId"));
        int i = purposeLegitInterestLocal != -1 ? 0 : 8;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.K;
        if (fVar != null && fVar.b) {
            a(i, purposeLegitInterestLocal);
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        if (oTPublishersHeadlessSDK2 != null) {
            JSONObject jSONObject2 = this.j;
            Intrinsics.checkNotNull(jSONObject2);
            numValueOf = Integer.valueOf(oTPublishersHeadlessSDK2.getPurposeConsentLocal(jSONObject2.optString("groupId")));
        } else {
            numValueOf = null;
        }
        boolean z = numValueOf != null && numValueOf.intValue() == 1;
        if (this.M) {
            CheckBox checkBox = this.s;
            if (checkBox != null) {
                checkBox.setChecked(z);
                return;
            }
            return;
        }
        if (z) {
            CheckBox checkBox2 = this.u;
            if (checkBox2 != null) {
                checkBox2.setChecked(true);
            }
            CheckBox checkBox3 = this.v;
            if (checkBox3 != null) {
                checkBox3.setChecked(false);
                return;
            }
            return;
        }
        CheckBox checkBox4 = this.v;
        if (checkBox4 != null) {
            checkBox4.setChecked(true);
        }
        CheckBox checkBox5 = this.u;
        if (checkBox5 != null) {
            checkBox5.setChecked(false);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final void onStart() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (getDialog() == null) {
            return;
        }
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a ? 8388611 : 8388613;
            attributes.width = getResources().getDimensionPixelSize(R$dimen.ot_detail_dialog_width);
            attributes.height = -1;
            window.setAttributes(attributes);
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(window);
            View decorView = window.getDecorView();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar = this.K;
            String str = (fVar == null || (uVar = fVar.k) == null) ? null : uVar.a;
            Intrinsics.checkNotNull(str);
            decorView.setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str)));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, this.g);
        ImageButton imageButton = this.w;
        if (imageButton == null) {
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton, R$id.tv_sub_grp_back);
    }

    public static final boolean b(A a, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        a.i();
        return true;
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.i = oTPublishersHeadlessSDK;
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "pcData");
        this.K = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    public static final void a(A a, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        ?? r3 = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) a.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(a.requireActivity(), (BottomSheetDialog) r3);
        }
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        JSONObject jSONObject = a.j;
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject);
            r3.setTitle(jSONObject.optString("groupName"));
        }
    }

    public static final void b(A a) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        a.O = false;
    }

    public final void b() {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        JSONObject jSONObject = this.j;
        Intrinsics.checkNotNull(jSONObject);
        boolean z = oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONObject.optString("groupId")) == 1;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        JSONObject jSONObject2 = this.j;
        Intrinsics.checkNotNull(jSONObject2);
        boolean z2 = oTPublishersHeadlessSDK2.getPurposeLegitInterestLocal(jSONObject2.optString("groupId")) == 1;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.d dVar = this.l;
        if (dVar != null) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.this.d.a(this.x, z, z2);
        }
        dismiss();
    }

    public static final boolean a(A a, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            a.b();
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        Button button = a.B;
        Intrinsics.checkNotNull(button);
        if (button.hasFocus()) {
            Context contextRequireContext = a.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext) != null) {
                a.d();
                return true;
            }
        }
        LinearLayout linearLayout = a.p;
        Intrinsics.checkNotNull(linearLayout);
        if (linearLayout.hasFocus()) {
            Context contextRequireContext2 = a.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext2) != null) {
                a.j();
                return true;
            }
        }
        LinearLayout linearLayout2 = a.q;
        Intrinsics.checkNotNull(linearLayout2);
        if (linearLayout2.hasFocus()) {
            Context contextRequireContext3 = a.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext3) != null) {
                a.i();
                return true;
            }
        }
        Button button2 = a.A;
        Intrinsics.checkNotNull(button2);
        if (!button2.hasFocus()) {
            return false;
        }
        a.f();
        return true;
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.t;
        Intrinsics.checkNotNull(checkBox);
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.v;
        Intrinsics.checkNotNull(checkBox2);
        CompoundButtonCompat.setButtonTintList(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.e;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(Color.parseColor(str));
        LinearLayout linearLayout = this.q;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundColor(Color.parseColor(str2));
        TextView textView2 = this.e;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(textView2, str);
    }

    public static final void d(A a) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        LinearLayout linearLayout = a.q;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.performAccessibilityAction(64, null);
    }

    public final void a(View view) {
        this.a = (TextView) view.findViewById(R$id.tv_category_title);
        this.b = (TextView) view.findViewById(R$id.tv_category_desc);
        this.f = view.findViewById(R$id.tv_subgroup_list);
        this.c = (TextView) view.findViewById(R$id.subgroup_list_title);
        this.o = view.findViewById(R$id.ot_grp_dtl_sg_div);
        this.k = (LinearLayout) view.findViewById(R$id.tv_grp_detail_lyt);
        this.p = (LinearLayout) view.findViewById(R$id.tv_sg_card_on);
        this.q = (LinearLayout) view.findViewById(R$id.tv_sg_card_off);
        this.u = (CheckBox) view.findViewById(R$id.tv_consent_on_sg_cb);
        this.v = (CheckBox) view.findViewById(R$id.tv_consent_off_sg_cb);
        this.d = (TextView) view.findViewById(R$id.group_status_on_tv);
        this.e = (TextView) view.findViewById(R$id.group_status_off_tv);
        this.h = (TextView) view.findViewById(R$id.ot_iab_legal_desc_tv);
        this.r = (TextView) view.findViewById(R$id.always_active_status_iab);
        this.s = (CheckBox) view.findViewById(R$id.tv_consent_cb);
        this.t = (CheckBox) view.findViewById(R$id.tv_li_cb);
        this.w = (ImageButton) view.findViewById(R$id.tv_sub_grp_back);
        this.G = (TextView) view.findViewById(R$id.sg_tv_vendor_count);
        RecyclerView recyclerView = this.f;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.f;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        LinearLayout linearLayout = this.p;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setOnFocusChangeListener(this);
        LinearLayout linearLayout2 = this.q;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setOnFocusChangeListener(this);
        ImageButton imageButton = this.w;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setOnKeyListener(this);
        TextView textView = this.h;
        Intrinsics.checkNotNull(textView);
        textView.setOnKeyListener(this);
        ImageButton imageButton2 = this.w;
        Intrinsics.checkNotNull(imageButton2);
        imageButton2.setOnFocusChangeListener(this);
        this.C = (LinearLayout) view.findViewById(R$id.card_list_of_sdks_sg);
        this.D = (Button) view.findViewById(R$id.list_of_sdks_sg_tv);
        this.H = (ImageView) view.findViewById(R$id.ot_list_of_partners_arrow);
        this.I = (ImageView) view.findViewById(R$id.ot_list_of_policy_arrow);
        this.J = (ImageView) view.findViewById(R$id.ot_sdk_list_arrow);
        CheckBox checkBox = this.t;
        Intrinsics.checkNotNull(checkBox);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                A.a(this.f$0, compoundButton, z);
            }
        });
        this.y = (LinearLayout) view.findViewById(R$id.card_list_of_partners);
        this.A = (Button) view.findViewById(R$id.list_of_partners_tv);
        this.z = (LinearLayout) view.findViewById(R$id.card_list_of_policy_link);
        this.B = (Button) view.findViewById(R$id.list_of_policy_link_tv);
        Button button = this.A;
        Intrinsics.checkNotNull(button);
        button.setOnKeyListener(this);
        Button button2 = this.A;
        Intrinsics.checkNotNull(button2);
        button2.setOnFocusChangeListener(this);
        Button button3 = this.B;
        Intrinsics.checkNotNull(button3);
        button3.setOnKeyListener(this);
        Button button4 = this.B;
        Intrinsics.checkNotNull(button4);
        button4.setOnFocusChangeListener(this);
        Button button5 = this.D;
        Intrinsics.checkNotNull(button5);
        button5.setOnKeyListener(this);
        Button button6 = this.D;
        Intrinsics.checkNotNull(button6);
        button6.setOnFocusChangeListener(this);
        LinearLayout linearLayout3 = this.p;
        Intrinsics.checkNotNull(linearLayout3);
        linearLayout3.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return A.a(this.f$0, view2, i, keyEvent);
            }
        });
        LinearLayout linearLayout4 = this.q;
        Intrinsics.checkNotNull(linearLayout4);
        linearLayout4.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return A.b(this.f$0, view2, i, keyEvent);
            }
        });
        ImageButton imageButton3 = this.w;
        Intrinsics.checkNotNull(imageButton3);
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                A.a(this.f$0, view2);
            }
        });
    }

    public static final boolean a(A a, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        a.j();
        return true;
    }

    public static final void a(A a, View view) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        a.b();
    }

    public final void a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
        boolean z = this.j != null;
        this.j = jSONObject;
        if (z) {
            c();
        }
    }

    public final void a(int i, int i2) {
        Integer numValueOf;
        boolean z = false;
        if (i == 0) {
            CheckBox checkBox = this.t;
            Intrinsics.checkNotNull(checkBox);
            checkBox.setChecked(i2 == 1);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        if (oTPublishersHeadlessSDK != null) {
            JSONObject jSONObject = this.j;
            Intrinsics.checkNotNull(jSONObject);
            numValueOf = Integer.valueOf(oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONObject.optString("groupId")));
        } else {
            numValueOf = null;
        }
        CheckBox checkBox2 = this.s;
        Intrinsics.checkNotNull(checkBox2);
        if (numValueOf != null && numValueOf.intValue() == 1) {
            z = true;
        }
        checkBox2.setChecked(z);
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "actionListener");
        this.l = dVar;
    }

    public static final void a(A a) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        a.P = false;
    }

    public final void a(boolean z) {
        JSONObject jSONObject = this.j;
        Intrinsics.checkNotNull(jSONObject);
        String strOptString = jSONObject.optString("groupId");
        Intrinsics.checkNotNull(strOptString);
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.updatePurposeConsent(strOptString, z);
        JSONObject jSONObject2 = this.j;
        Intrinsics.checkNotNull(jSONObject2);
        if (jSONObject2.optBoolean("isIabPurpose")) {
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Helper.l lVar = new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext());
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        lVar.a(oTPublishersHeadlessSDK2, strOptString, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0050  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    public static final void a(A a, CompoundButton compoundButton, boolean z) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(a, "this$0");
        JSONObject jSONObject3 = a.j;
        Intrinsics.checkNotNull(jSONObject3);
        String strOptString = jSONObject3.optString("groupId");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = a.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.updatePurposeLegitInterest(strOptString, z);
        Intrinsics.checkNotNull(strOptString);
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        JSONObject jSONObject4 = a.j;
        Intrinsics.checkNotNull(jSONObject4);
        if (jSONObject4.has("children")) {
            JSONObject jSONObject5 = a.j;
            Intrinsics.checkNotNull(jSONObject5);
            if (com.onetrust.otpublishers.headless.Internal.d.a(jSONObject5.optString("parent"))) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = a.i;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
                JSONObject jSONObject6 = a.j;
                Intrinsics.checkNotNull(jSONObject6);
                a(oTPublishersHeadlessSDK2, jSONObject6, z);
            } else {
                jSONObject = a.j;
                Intrinsics.checkNotNull(jSONObject);
                if (!jSONObject.has("children")) {
                    jSONObject2 = a.j;
                    Intrinsics.checkNotNull(jSONObject2);
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(jSONObject2.optString("parent"))) {
                        JSONObject jSONObject7 = a.j;
                        Intrinsics.checkNotNull(jSONObject7);
                        String strOptString2 = jSONObject7.optString("parent");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        a.a(strOptString2, z);
                    }
                }
            }
        } else {
            jSONObject = a.j;
            Intrinsics.checkNotNull(jSONObject);
            if (!jSONObject.has("children")) {
                jSONObject2 = a.j;
                Intrinsics.checkNotNull(jSONObject2);
                if (!com.onetrust.otpublishers.headless.Internal.d.a(jSONObject2.optString("parent"))) {
                    JSONObject jSONObject8 = a.j;
                    Intrinsics.checkNotNull(jSONObject8);
                    String strOptString3 = jSONObject8.optString("parent");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    a.a(strOptString3, z);
                }
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = a.n;
        if (cVar != null) {
            Intrinsics.checkNotNull(cVar);
            cVar.notifyDataSetChanged();
        }
        int i = a.x;
        int i2 = 2;
        if (i != 0 && i != 2) {
            i2 = 3;
        }
        a.x = i2;
    }

    public final void a(String str, boolean z) {
        if (!z) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            oTPublishersHeadlessSDK.updatePurposeLegitInterest(str, false);
            return;
        }
        try {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
            oTPublishersHeadlessSDK2.updatePurposeLegitInterest(str, true);
        } catch (JSONException e) {
            OTLogger.c("TVPCDetail", "error while updating parent LI status on TV, err: " + e.getMessage());
        }
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.s;
        Intrinsics.checkNotNull(checkBox);
        CompoundButtonCompat.setButtonTintList(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.u;
        Intrinsics.checkNotNull(checkBox2);
        CompoundButtonCompat.setButtonTintList(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.r;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(Color.parseColor(str));
        TextView textView2 = this.d;
        Intrinsics.checkNotNull(textView2);
        textView2.setTextColor(Color.parseColor(str));
        LinearLayout linearLayout = this.p;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundColor(Color.parseColor(str2));
        TextView textView3 = this.d;
        Intrinsics.checkNotNull(textView3);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(textView3, str);
    }

    public static void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        try {
            int length = jSONObject.getJSONArray("children").length();
            for (int i = 0; i < length; i++) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("children").getJSONObject(i).optString("groupId"), z);
            }
        } catch (Exception e) {
            OTLogger.c("TVPCDetail", "error while updating subgroup LI status on TV, err : " + e.getMessage());
        }
    }

    public static final void c(A a) {
        Intrinsics.checkNotNullParameter(a, "this$0");
        LinearLayout linearLayout = a.p;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.performAccessibilityAction(64, null);
    }
}
