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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/p;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/k$a;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVPCSubGroupDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVPCSubGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCSubGroupDetailFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1043:1\n260#2:1044\n1#3:1045\n*S KotlinDebug\n*F\n+ 1 OTCMPTVPCSubGroupDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVPCSubGroupDetailFragment\n*L\n444#1:1044\n*E\n"})
public final class p extends com.google.android.material.bottomsheet.b implements com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a, View.OnKeyListener, View.OnFocusChangeListener {
    public static final /* synthetic */ int N = 0;

    @Nullable
    public Button A;

    @Nullable
    public Button B;

    @Nullable
    public LinearLayout C;

    @Nullable
    public Button D;

    @Nullable
    public String E;

    @Nullable
    public TextView G;

    @Nullable
    public ImageView H;

    @Nullable
    public ImageView I;

    @Nullable
    public ImageView J;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a K;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b L;

    @Nullable
    public TextView a;

    @Nullable
    public TextView b;

    @Nullable
    public TextView c;

    @Nullable
    public TextView d;

    @Nullable
    public TextView e;

    @Nullable
    public RecyclerView f;

    @Nullable
    public Context g;

    @Nullable
    public TextView h;

    @Nullable
    public OTPublishersHeadlessSDK i;

    @Nullable
    public JSONObject j;

    @Nullable
    public LinearLayout k;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.d l;
    public boolean m;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k n;

    @Nullable
    public View o;

    @Nullable
    public LinearLayout p;

    @Nullable
    public LinearLayout q;

    @Nullable
    public TextView r;

    @Nullable
    public CheckBox s;

    @Nullable
    public CheckBox t;

    @Nullable
    public CheckBox u;

    @Nullable
    public CheckBox v;

    @Nullable
    public ImageButton w;
    public int x;

    @Nullable
    public LinearLayout y;

    @Nullable
    public LinearLayout z;

    @NotNull
    public final String F = "#00FFFFFF";
    public boolean M = true;

    public static final void A0(p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        LinearLayout linearLayout = pVar.q;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.performAccessibilityAction(64, null);
    }

    public static final boolean C0(p pVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        pVar.M0();
        return true;
    }

    public static void l0(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, JSONObject jSONObject, boolean z) {
        try {
            int length = jSONObject.getJSONArray("children").length();
            for (int i = 0; i < length; i++) {
                oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("children").getJSONObject(i).optString("groupId"), z);
            }
        } catch (Exception e) {
            OTLogger.g("TVPCDetail", "error while updating subgroup LI status on TV, err : " + e.getMessage());
        }
    }

    public static final void p0(p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        LinearLayout linearLayout = pVar.p;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.performAccessibilityAction(64, null);
    }

    public static final void q0(p pVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(pVar.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(pVar.requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        JSONObject jSONObject = pVar.j;
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject);
            aVar.setTitle(jSONObject.optString("groupName"));
        }
    }

    public static final void r0(p pVar, View view) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        pVar.z0();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x004f  */
    /* JADX WARN: Code duplicated, block: B:9:0x005a  */
    public static final void s0(p pVar, CompoundButton compoundButton, boolean z) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        JSONObject jSONObject3 = pVar.j;
        Intrinsics.checkNotNull(jSONObject3);
        String strOptString = jSONObject3.optString("groupId");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = pVar.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.updatePurposeLegitInterest(strOptString, z);
        Intrinsics.checkNotNull(strOptString);
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        JSONObject jSONObject4 = pVar.j;
        Intrinsics.checkNotNull(jSONObject4);
        if (jSONObject4.has("children")) {
            JSONObject jSONObject5 = pVar.j;
            Intrinsics.checkNotNull(jSONObject5);
            if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject5.optString("parent"))) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = pVar.i;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
                JSONObject jSONObject6 = pVar.j;
                Intrinsics.checkNotNull(jSONObject6);
                l0(oTPublishersHeadlessSDK2, jSONObject6, z);
            } else {
                jSONObject = pVar.j;
                Intrinsics.checkNotNull(jSONObject);
                if (!jSONObject.has("children")) {
                    jSONObject2 = pVar.j;
                    Intrinsics.checkNotNull(jSONObject2);
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("parent"))) {
                        JSONObject jSONObject7 = pVar.j;
                        Intrinsics.checkNotNull(jSONObject7);
                        String strOptString2 = jSONObject7.optString("parent");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        pVar.u0(strOptString2, z);
                    }
                }
            }
        } else {
            jSONObject = pVar.j;
            Intrinsics.checkNotNull(jSONObject);
            if (!jSONObject.has("children")) {
                jSONObject2 = pVar.j;
                Intrinsics.checkNotNull(jSONObject2);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("parent"))) {
                    JSONObject jSONObject8 = pVar.j;
                    Intrinsics.checkNotNull(jSONObject8);
                    String strOptString3 = jSONObject8.optString("parent");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    pVar.u0(strOptString3, z);
                }
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = pVar.n;
        if (kVar != null) {
            Intrinsics.checkNotNull(kVar);
            kVar.notifyDataSetChanged();
        }
        int i = pVar.x;
        int i2 = 2;
        if (i != 0 && i != 2) {
            i2 = 3;
        }
        pVar.x = i2;
    }

    public static final boolean x0(p pVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            pVar.z0();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        Button button = pVar.B;
        Intrinsics.checkNotNull(button);
        if (button.hasFocus()) {
            Context contextRequireContext = pVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.d.a(contextRequireContext) != null) {
                pVar.E0();
                return true;
            }
        }
        LinearLayout linearLayout = pVar.p;
        Intrinsics.checkNotNull(linearLayout);
        if (linearLayout.hasFocus()) {
            Context contextRequireContext2 = pVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.d.a(contextRequireContext2) != null) {
                pVar.O0();
                return true;
            }
        }
        LinearLayout linearLayout2 = pVar.q;
        Intrinsics.checkNotNull(linearLayout2);
        if (linearLayout2.hasFocus()) {
            Context contextRequireContext3 = pVar.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.d.a(contextRequireContext3) != null) {
                pVar.M0();
                return true;
            }
        }
        Button button2 = pVar.A;
        Intrinsics.checkNotNull(button2);
        if (!button2.hasFocus()) {
            return false;
        }
        pVar.G0();
        return true;
    }

    public static final boolean y0(p pVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        pVar.O0();
        return true;
    }

    public final void B0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.t;
        Intrinsics.checkNotNull(checkBox);
        androidx.core.widget.c.d(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.v;
        Intrinsics.checkNotNull(checkBox2);
        androidx.core.widget.c.d(checkBox2, new ColorStateList(iArr, iArr2));
        TextView textView = this.e;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(Color.parseColor(str));
        LinearLayout linearLayout = this.q;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundColor(Color.parseColor(str2));
        TextView textView2 = this.e;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.UI.Helper.j.d(textView2, str);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:243:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    public final void D0() {
        boolean z;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA;
        JSONObject jSONObject;
        String strOptString;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar;
        int i;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVarC;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA2;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA3;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarN;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA4;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarF;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA5;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarP;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA6;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarF2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB3;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA7;
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVarP2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarB4;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA8;
        com.onetrust.otpublishers.headless.UI.UIProperty.y yVarA9;
        JSONObject jSONObject2 = this.j;
        String strL = null;
        this.L = jSONObject2 != null ? com.onetrust.otpublishers.headless.cmp.f.a(jSONObject2) : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.K;
        if (aVar2 == null || !aVar2.d()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.K;
            String strH = (aVar3 == null || (yVarA = aVar3.a()) == null) ? null : yVarA.h();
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
        com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext, textView, jSONObject3 != null ? jSONObject3.optString("groupName") : null);
        TextView textView2 = this.d;
        Intrinsics.checkNotNull(textView2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = this.K;
        textView2.setText((aVar4 == null || (yVarA9 = aVar4.a()) == null) ? null : yVarA9.a());
        TextView textView3 = this.e;
        Intrinsics.checkNotNull(textView3);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = this.K;
        textView3.setText((aVar5 == null || (yVarA8 = aVar5.a()) == null) ? null : yVarA8.g());
        TextView textView4 = this.h;
        Intrinsics.checkNotNull(textView4);
        textView4.setVisibility(8);
        TextView textView5 = this.b;
        Intrinsics.checkNotNull(textView5);
        textView5.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.L;
        Boolean boolValueOf = bVar != null ? Boolean.valueOf(bVar.g()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject jSONObject4 = this.j;
            Intrinsics.checkNotNull(jSONObject4);
            if (com.onetrust.otpublishers.headless.Internal.d.v(jSONObject4.optString("descriptionLegal"))) {
                TextView textView6 = this.b;
                Intrinsics.checkNotNull(textView6);
                textView6.setVisibility(0);
                Context contextRequireContext2 = requireContext();
                TextView textView7 = this.b;
                Intrinsics.checkNotNull(textView7);
                jSONObject = this.j;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("groupDescription");
                } else {
                    strOptString = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext2, textView7, strOptString);
            } else {
                TextView textView8 = this.h;
                Intrinsics.checkNotNull(textView8);
                textView8.setVisibility(0);
                Context contextRequireContext3 = requireContext();
                TextView textView9 = this.h;
                Intrinsics.checkNotNull(textView9);
                JSONObject jSONObject5 = this.j;
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext3, textView9, jSONObject5 != null ? jSONObject5.optString("descriptionLegal") : null);
            }
        } else {
            TextView textView10 = this.b;
            Intrinsics.checkNotNull(textView10);
            textView10.setVisibility(0);
            Context contextRequireContext4 = requireContext();
            TextView textView11 = this.b;
            Intrinsics.checkNotNull(textView11);
            jSONObject = this.j;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("groupDescription");
            } else {
                strOptString = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext4, textView11, strOptString);
        }
        Button button = this.A;
        Intrinsics.checkNotNull(button);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = this.K;
        button.setText((aVar6 == null || (yVarA7 = aVar6.a()) == null || (qVarP2 = yVarA7.p()) == null || (cVarB4 = qVarP2.b()) == null) ? null : cVarB4.c());
        Button button2 = this.B;
        Intrinsics.checkNotNull(button2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = this.K;
        button2.setText((aVar7 == null || (yVarA6 = aVar7.a()) == null || (qVarF2 = yVarA6.f()) == null || (cVarB3 = qVarF2.b()) == null) ? null : cVarB3.c());
        LinearLayout linearLayout = this.y;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.z;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2 = this.L;
        Boolean boolValueOf2 = bVar2 != null ? Boolean.valueOf(bVar2.g()) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar8 = this.K;
            String strC = (aVar8 == null || (yVarA5 = aVar8.a()) == null || (qVarP = yVarA5.p()) == null || (cVarB2 = qVarP.b()) == null) ? null : cVarB2.c();
            if (strC != null && strC.length() != 0) {
                LinearLayout linearLayout3 = this.y;
                Intrinsics.checkNotNull(linearLayout3);
                linearLayout3.setVisibility(0);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3 = this.L;
        Boolean boolValueOf3 = bVar3 != null ? Boolean.valueOf(bVar3.b()) : null;
        Intrinsics.checkNotNull(boolValueOf3);
        if (boolValueOf3.booleanValue()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar9 = this.K;
            String strC2 = (aVar9 == null || (yVarA4 = aVar9.a()) == null || (qVarF = yVarA4.f()) == null || (cVarB = qVarF.b()) == null) ? null : cVarB.c();
            if (strC2 != null && strC2.length() != 0) {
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
            if (com.onetrust.otpublishers.headless.Internal.d.v(strOptString2)) {
                TextView textView12 = this.G;
                Intrinsics.checkNotNull(textView12);
                textView12.setVisibility(8);
            } else {
                Context contextRequireContext5 = requireContext();
                TextView textView13 = this.G;
                Intrinsics.checkNotNull(textView13);
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext5, textView13, strOptString2);
                TextView textView14 = this.G;
                Intrinsics.checkNotNull(textView14);
                textView14.setVisibility(0);
                TextView textView15 = this.G;
                Intrinsics.checkNotNull(textView15);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar10 = this.K;
                String strE = (aVar10 == null || (yVarA3 = aVar10.a()) == null || (cVarN = yVarA3.n()) == null) ? null : cVarN.e();
                Intrinsics.checkNotNull(strE);
                textView15.setTextColor(Color.parseColor(strE));
            }
        } catch (JSONException e) {
            OTLogger.g("TVPCDetail", "json exception on vendor count calculation" + e.getMessage());
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar11 = this.K;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVarB = aVar11 != null ? aVar11.b() : null;
        Intrinsics.checkNotNull(zVarB);
        String str2 = zVarB.a;
        Intrinsics.checkNotNull(str2);
        this.E = com.onetrust.otpublishers.headless.UI.Helper.j.l(str2);
        String str3 = zVarB.A.c;
        String str4 = "#696969";
        if (str3 == null || str3.length() <= 0) {
            str = "#696969";
        } else {
            str = zVarB.A.c;
            Intrinsics.checkNotNull(str);
        }
        TextView textView16 = this.b;
        Intrinsics.checkNotNull(textView16);
        textView16.setTextColor(Color.parseColor(str));
        TextView textView17 = this.a;
        Intrinsics.checkNotNull(textView17);
        textView17.setTextColor(Color.parseColor(str));
        LinearLayout linearLayout5 = this.k;
        Intrinsics.checkNotNull(linearLayout5);
        linearLayout5.setBackgroundColor(Color.parseColor(this.E));
        View view = this.o;
        Intrinsics.checkNotNull(view);
        view.setBackgroundColor(Color.parseColor(str));
        TextView textView18 = this.c;
        Intrinsics.checkNotNull(textView18);
        textView18.setTextColor(Color.parseColor(str));
        TextView textView19 = this.h;
        Intrinsics.checkNotNull(textView19);
        textView19.setTextColor(Color.parseColor(str));
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.A, zVarB.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.B, zVarB.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.D, zVarB.N);
        t0(str, this.F);
        B0(str, this.F);
        ImageView imageView = this.H;
        Intrinsics.checkNotNull(imageView);
        imageView.getDrawable().setTint(Color.parseColor(str));
        ImageView imageView2 = this.J;
        Intrinsics.checkNotNull(imageView2);
        imageView2.getDrawable().setTint(Color.parseColor(str));
        ImageView imageView3 = this.I;
        Intrinsics.checkNotNull(imageView3);
        imageView3.getDrawable().setTint(Color.parseColor(str));
        String str5 = zVarB.A.c;
        if (str5 != null && str5.length() != 0) {
            str4 = zVarB.A.c;
            Intrinsics.checkNotNull(str4);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVarB.N;
        ImageButton imageButton2 = this.w;
        Intrinsics.checkNotNull(imageButton2);
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageButton2, str4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.L;
        Intrinsics.checkNotNull(bVar4);
        Intrinsics.checkNotNullParameter(bVar4, "purposeData");
        boolean z3 = bVar4.e;
        LinearLayout linearLayout6 = this.p;
        Intrinsics.checkNotNull(linearLayout6);
        linearLayout6.setVisibility(8);
        LinearLayout linearLayout7 = this.q;
        Intrinsics.checkNotNull(linearLayout7);
        linearLayout7.setVisibility(8);
        if (bVar4.a || bVar4.d) {
            LinearLayout linearLayout8 = this.p;
            Intrinsics.checkNotNull(linearLayout8);
            linearLayout8.setVisibility(0);
        }
        if (bVar4.f) {
            if (bVar4.d) {
                LinearLayout linearLayout9 = this.p;
                Intrinsics.checkNotNull(linearLayout9);
                linearLayout9.setVisibility(0);
            }
            if (bVar4.c) {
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
            imageButton3.setNextFocusDownId(mi0.d.tv_sg_card_on);
        } else {
            ImageButton imageButton4 = this.w;
            Intrinsics.checkNotNull(imageButton4);
            imageButton4.setNextFocusDownId(mi0.d.tv_category_desc);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.L;
        Intrinsics.checkNotNull(bVar5);
        if (bVar5.f) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar12 = this.K;
            String str6 = (aVar12 == null || (yVar3 = aVar12.l) == null || (qVar2 = yVar3.r) == null || (cVar2 = qVar2.a) == null) ? null : cVar2.e;
            if (str6 != null && str6.length() != 0) {
                LinearLayout linearLayout12 = this.y;
                Intrinsics.checkNotNull(linearLayout12);
                linearLayout12.setVisibility(0);
            }
        }
        if (bVar5.l) {
            LinearLayout linearLayout13 = this.z;
            Intrinsics.checkNotNull(linearLayout13);
            linearLayout13.setVisibility(0);
        }
        LinearLayout linearLayout14 = this.C;
        Intrinsics.checkNotNull(linearLayout14);
        Intrinsics.checkNotNullParameter(bVar5, "purposeData");
        linearLayout14.setVisibility((bVar5.i && (z2 = bVar5.m) && z2) ? 0 : 8);
        Button button3 = this.D;
        Intrinsics.checkNotNull(button3);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar13 = this.K;
        button3.setText((aVar13 == null || (yVar2 = aVar13.l) == null || (qVar = yVar2.q) == null || (cVar = qVar.a) == null) ? null : cVar.e);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar6 = this.L;
        if (bVar6 == null || !bVar6.f()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar7 = this.L;
            Intrinsics.checkNotNull(bVar7);
            if (this.M) {
                CheckBox checkBox = this.u;
                Intrinsics.checkNotNull(checkBox);
                checkBox.setVisibility(8);
                CheckBox checkBox2 = this.v;
                Intrinsics.checkNotNull(checkBox2);
                checkBox2.setVisibility(8);
                if (bVar7.f) {
                    TextView textView20 = this.d;
                    Intrinsics.checkNotNull(textView20);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar14 = this.K;
                    textView20.setText(aVar14 != null ? aVar14.c : null);
                } else {
                    TextView textView21 = this.d;
                    Intrinsics.checkNotNull(textView21);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar15 = this.K;
                    textView21.setText((aVar15 == null || (yVar = aVar15.l) == null) ? null : yVar.h);
                }
                TextView textView22 = this.e;
                Intrinsics.checkNotNull(textView22);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar16 = this.K;
                Intrinsics.checkNotNull(aVar16);
                textView22.setText(aVar16.d);
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
                JSONObject jSONObject7 = this.j;
                Intrinsics.checkNotNull(jSONObject7);
                int purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject7.optString("groupId"));
                if (bVar7.c) {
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
                h0(i, purposeLegitInterestLocal);
            }
        } else {
            Intrinsics.checkNotNull(this.L);
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar17 = this.K;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVarB2 = aVar17 != null ? aVar17.b() : null;
            Intrinsics.checkNotNull(zVarB2);
            String str7 = zVarB2.J.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str7)) {
                TextView textView23 = this.r;
                Intrinsics.checkNotNull(textView23);
                textView23.setVisibility(0);
                TextView textView24 = this.r;
                Intrinsics.checkNotNull(textView24);
                textView24.setText(str7);
                TextView textView25 = this.r;
                Intrinsics.checkNotNull(textView25);
                textView25.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, zVarB2.A.c));
            }
        }
        TextView textView26 = this.c;
        Intrinsics.checkNotNull(textView26);
        textView26.setVisibility(8);
        View view2 = this.o;
        Intrinsics.checkNotNull(view2);
        LinearLayout linearLayout16 = this.y;
        Intrinsics.checkNotNull(linearLayout16);
        view2.setVisibility(linearLayout16.getVisibility());
        View view3 = this.o;
        Intrinsics.checkNotNull(view3);
        LinearLayout linearLayout17 = this.z;
        Intrinsics.checkNotNull(linearLayout17);
        view3.setVisibility(linearLayout17.getVisibility());
        if (this.m || (aVar = this.K) == null || (bVarC = aVar.c()) == null || !bVarC.d()) {
            View view4 = this.o;
            Intrinsics.checkNotNull(view4);
            view4.setVisibility(8);
            return;
        }
        JSONObject jSONObject9 = this.j;
        Intrinsics.checkNotNull(jSONObject9);
        JSONArray jSONArrayOptJSONArray = jSONObject9.optJSONArray("children");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "requireNonNull(...)");
        Context contextRequireContext6 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar18 = this.K;
        Intrinsics.checkNotNull(aVar18);
        this.n = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k(jSONArrayOptJSONArray, contextRequireContext6, oTPublishersHeadlessSDK2, this, aVar18);
        RecyclerView recyclerView = this.f;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setAdapter(this.n);
        TextView textView27 = this.c;
        Intrinsics.checkNotNull(textView27);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar19 = this.K;
        if (aVar19 != null && (yVarA2 = aVar19.a()) != null) {
            strL = yVarA2.l();
        }
        textView27.setText(strL);
        TextView textView28 = this.c;
        Intrinsics.checkNotNull(textView28);
        textView28.setVisibility(0);
        View view5 = this.o;
        Intrinsics.checkNotNull(view5);
        LinearLayout linearLayout18 = this.q;
        Intrinsics.checkNotNull(linearLayout18);
        view5.setVisibility(linearLayout18.getVisibility());
    }

    public final void E0() {
        y2 y2Var;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentP0 = childFragmentManager.p0("right_docked_dialog");
        if (fragmentP0 == null || !fragmentP0.isAdded()) {
            JSONObject jSONObject = this.j;
            if (jSONObject != null) {
                int i = y2.h;
                Intrinsics.checkNotNullParameter("GroupDetails", "fragmentTag");
                Intrinsics.checkNotNullParameter(jSONObject, "groupData");
                y2Var = new y2();
                Bundle bundle = new Bundle();
                bundle.putString("TVIllustration", "GroupDetails");
                y2Var.setArguments(bundle);
                Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                boolean z = y2Var.f != null;
                y2Var.f = jSONObject;
                if (z) {
                    y2Var.m0();
                }
            } else {
                y2Var = null;
            }
            if (y2Var != null) {
                y2Var.g = this.K;
            }
            if (y2Var != null) {
                y2Var.show(childFragmentManager, "");
            }
        }
    }

    public final void F0() {
        a1 a1Var;
        String strOptString;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONObject jSONObject = this.j;
        if (jSONObject != null && (strOptString = jSONObject.optString("groupId")) != null) {
            arrayList.add(strOptString);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            a1Var = new a1();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            a1Var.setArguments(bundle);
            a1Var.b = null;
            a1Var.g = arrayList;
            a1Var.u = oTPublishersHeadlessSDK;
            a1Var.v = null;
        } else {
            a1Var = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        a1.H = aVar != null ? aVar.k : null;
        if (a1Var != null) {
            a1Var.show(getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
    }

    public final void G0() {
        String strOptString;
        JSONObject jSONObject;
        String strOptString2;
        HashMap map = new HashMap();
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("groupId")) != null && (jSONObject = this.j) != null && (strOptString2 = jSONObject.optString("type")) != null) {
            Intrinsics.checkNotNull(strOptString2);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        androidx.fragment.app.l lVar = null;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            androidx.fragment.app.l z3Var = new z3();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            z3Var.setArguments(bundle);
            z3Var.d = null;
            z3Var.c = null;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            z3Var.b = oTPublishersHeadlessSDK;
            z3Var.l = oTPublishersHeadlessSDK.getOtVendorUtils();
            Intrinsics.checkNotNullParameter(map, "purposeMap");
            z3Var.k = true;
            z3Var.j = map;
            z3Var.E = OTVendorListMode.IAB;
            lVar = z3Var;
        }
        if (lVar != null) {
            lVar.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        }
    }

    public final void K0() {
        LinearLayout linearLayout = this.p;
        if (linearLayout != null) {
            Intrinsics.checkNotNull(linearLayout);
            if (linearLayout.getVisibility() == 0) {
                LinearLayout linearLayout2 = this.p;
                Intrinsics.checkNotNull(linearLayout2);
                linearLayout2.requestFocus();
                new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.p0(this.a);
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
                new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.A0(this.a);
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
            textView2.sendAccessibilityEvent(32768);
        }
    }

    public final void L0() {
        this.m = true;
    }

    public final void M0() {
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
        w0(false);
        CheckBox checkBox3 = this.u;
        if (checkBox3 != null) {
            checkBox3.setChecked(false);
        }
        checkBox2.setChecked(true);
        this.x = 1;
    }

    public final void O0() {
        if (this.M) {
            CheckBox checkBox = this.s;
            Intrinsics.checkNotNull(checkBox);
            boolean z = !checkBox.isChecked();
            CheckBox checkBox2 = this.s;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(z);
            w0(z);
            this.x = this.x > 1 ? 3 : 1;
            return;
        }
        CheckBox checkBox3 = this.u;
        if (checkBox3 == null || checkBox3.isChecked()) {
            return;
        }
        w0(true);
        checkBox3.setChecked(true);
        CheckBox checkBox4 = this.v;
        if (checkBox4 != null) {
            checkBox4.setChecked(false);
        }
        this.x = 1;
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a
    public final void a() {
    }

    public final void h0(int i, int i2) {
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

    public final void j0(View view) {
        this.a = (TextView) view.findViewById(mi0.d.tv_category_title);
        this.b = (TextView) view.findViewById(mi0.d.tv_category_desc);
        this.f = view.findViewById(mi0.d.tv_subgroup_list);
        this.c = (TextView) view.findViewById(mi0.d.subgroup_list_title);
        this.o = view.findViewById(mi0.d.ot_grp_dtl_sg_div);
        this.k = (LinearLayout) view.findViewById(mi0.d.tv_grp_detail_lyt);
        this.p = (LinearLayout) view.findViewById(mi0.d.tv_sg_card_on);
        this.q = (LinearLayout) view.findViewById(mi0.d.tv_sg_card_off);
        this.u = (CheckBox) view.findViewById(mi0.d.tv_consent_on_sg_cb);
        this.v = (CheckBox) view.findViewById(mi0.d.tv_consent_off_sg_cb);
        this.d = (TextView) view.findViewById(mi0.d.group_status_on_tv);
        this.e = (TextView) view.findViewById(mi0.d.group_status_off_tv);
        this.h = (TextView) view.findViewById(mi0.d.ot_iab_legal_desc_tv);
        this.r = (TextView) view.findViewById(mi0.d.always_active_status_iab);
        this.s = (CheckBox) view.findViewById(mi0.d.tv_consent_cb);
        this.t = (CheckBox) view.findViewById(mi0.d.tv_li_cb);
        this.w = (ImageButton) view.findViewById(mi0.d.tv_sub_grp_back);
        this.G = (TextView) view.findViewById(mi0.d.sg_tv_vendor_count);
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
        this.C = (LinearLayout) view.findViewById(mi0.d.card_list_of_sdks_sg);
        this.D = (Button) view.findViewById(mi0.d.list_of_sdks_sg_tv);
        this.H = (ImageView) view.findViewById(mi0.d.ot_list_of_partners_arrow);
        this.I = (ImageView) view.findViewById(mi0.d.ot_list_of_policy_arrow);
        this.J = (ImageView) view.findViewById(mi0.d.ot_sdk_list_arrow);
        CheckBox checkBox = this.t;
        Intrinsics.checkNotNull(checkBox);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                p.s0(this.a, compoundButton, z);
            }
        });
        this.y = (LinearLayout) view.findViewById(mi0.d.card_list_of_partners);
        this.A = (Button) view.findViewById(mi0.d.list_of_partners_tv);
        this.z = (LinearLayout) view.findViewById(mi0.d.card_list_of_policy_link);
        this.B = (Button) view.findViewById(mi0.d.list_of_policy_link_tv);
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
        linearLayout3.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.k
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return p.y0(this.a, view2, i, keyEvent);
            }
        });
        LinearLayout linearLayout4 = this.q;
        Intrinsics.checkNotNull(linearLayout4);
        linearLayout4.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.l
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return p.C0(this.a, view2, i, keyEvent);
            }
        });
        ImageButton imageButton3 = this.w;
        Intrinsics.checkNotNull(imageButton3);
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                p.r0(this.a, view2);
            }
        });
    }

    public final void k0(@NotNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.i = oTPublishersHeadlessSDK;
    }

    public final void m0(@NotNull com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "pcData");
        this.K = aVar;
    }

    public final void o0(@NotNull com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "actionListener");
        this.l = dVar;
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setStyle(0, mi0.g.OTRightSlideSheetStyle);
        this.g = getContext();
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                p.q0(this.a, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.i
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return p.x0(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context contextRequireContext = requireContext();
        int i = mi0.e.ot_pc_subgroupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(contextRequireContext) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(contextRequireContext, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        j0(viewInflate);
        D0();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext2, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        String strB = null;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return viewInflate;
        }
        TextView textView = this.a;
        Intrinsics.checkNotNull(textView);
        androidx.core.view.r0.o0(textView, true);
        TextView textView2 = this.c;
        Intrinsics.checkNotNull(textView2);
        androidx.core.view.r0.o0(textView2, true);
        ImageButton imageButton = this.w;
        Intrinsics.checkNotNull(imageButton);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        if (aVar != null && (zVar = aVar.k) != null && (oVar = zVar.b0) != null) {
            strB = oVar.b();
        }
        Intrinsics.checkNotNull(strB);
        imageButton.setContentDescription(strB);
        LinearLayout linearLayout = this.p;
        Intrinsics.checkNotNull(linearLayout);
        androidx.core.view.r0.n0(linearLayout, new a(this));
        LinearLayout linearLayout2 = this.q;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setAccessibilityDelegate(new b(this));
        Button button = this.B;
        Intrinsics.checkNotNull(button);
        button.setAccessibilityDelegate(new c(this));
        Button button2 = this.A;
        Intrinsics.checkNotNull(button2);
        button2.setAccessibilityDelegate(new d(this));
        Button button3 = this.D;
        Intrinsics.checkNotNull(button3);
        button3.setAccessibilityDelegate(new e(this));
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = aVar != null ? aVar.k : null;
        Intrinsics.checkNotNull(zVar);
        String str2 = zVar.A.c;
        String str3 = "#696969";
        if (str2 == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            str = zVar.A.c;
            Intrinsics.checkNotNull(str);
        }
        if (view.getId() == mi0.d.tv_sg_card_on) {
            if (z) {
                String str4 = zVar.N.j;
                Intrinsics.checkNotNull(str4);
                String str5 = zVar.N.i;
                Intrinsics.checkNotNull(str5);
                t0(str4, str5);
            } else {
                t0(str, this.F);
            }
        }
        if (view.getId() == mi0.d.tv_sg_card_off) {
            if (z) {
                String str6 = zVar.N.j;
                Intrinsics.checkNotNull(str6);
                String str7 = zVar.N.i;
                Intrinsics.checkNotNull(str7);
                B0(str6, str7);
            } else {
                B0(str, this.F);
            }
        }
        if (view.getId() == mi0.d.list_of_partners_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.A, zVar.N);
        }
        if (view.getId() == mi0.d.list_of_policy_link_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.B, zVar.N);
        }
        if (view.getId() == mi0.d.list_of_sdks_sg_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.D, zVar.N);
        }
        if (view.getId() == mi0.d.tv_sub_grp_back) {
            String str8 = zVar.A.c;
            if (str8 != null && str8.length() != 0) {
                str3 = zVar.A.c;
                Intrinsics.checkNotNull(str3);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar.N;
            ImageButton imageButton = this.w;
            Intrinsics.checkNotNull(imageButton);
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton, str3);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (!this.M) {
            if (view.getId() == mi0.d.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.u;
                Intrinsics.checkNotNull(checkBox);
                if (!checkBox.isChecked()) {
                    w0(true);
                    CheckBox checkBox2 = this.u;
                    Intrinsics.checkNotNull(checkBox2);
                    checkBox2.setChecked(true);
                    CheckBox checkBox3 = this.v;
                    Intrinsics.checkNotNull(checkBox3);
                    checkBox3.setChecked(false);
                    this.x = 1;
                }
            } else if (view.getId() == mi0.d.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox4 = this.v;
                Intrinsics.checkNotNull(checkBox4);
                if (!checkBox4.isChecked()) {
                    w0(false);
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
            androidx.core.view.r0.n0(textView, new f(this));
            TextView textView2 = this.e;
            Intrinsics.checkNotNull(textView2);
            androidx.core.view.r0.n0(textView2, new g(this));
            TextView textView3 = this.d;
            Intrinsics.checkNotNull(textView3);
            textView3.sendAccessibilityEvent(2048);
        } else if (view.getId() == mi0.d.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            CheckBox checkBox7 = this.s;
            Intrinsics.checkNotNull(checkBox7);
            boolean z = !checkBox7.isChecked();
            CheckBox checkBox8 = this.s;
            Intrinsics.checkNotNull(checkBox8);
            checkBox8.setChecked(z);
            w0(z);
        } else if (view.getId() == mi0.d.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            CheckBox checkBox9 = this.t;
            Intrinsics.checkNotNull(checkBox9);
            CheckBox checkBox10 = this.t;
            Intrinsics.checkNotNull(checkBox10);
            checkBox9.setChecked(!checkBox10.isChecked());
        }
        if (view.getId() == mi0.d.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            G0();
            return true;
        }
        if (view.getId() == mi0.d.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            E0();
            return true;
        }
        if (view.getId() == mi0.d.tv_sub_grp_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            z0();
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            z0();
        }
        if (view.getId() == mi0.d.ot_iab_legal_desc_tv && keyEvent.getKeyCode() == 20) {
            return true;
        }
        if (view.getId() != mi0.d.list_of_sdks_sg_tv || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        F0();
        return true;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        JSONObject jSONObject = this.j;
        Intrinsics.checkNotNull(jSONObject);
        int purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject.optString("groupId"));
        JSONObject jSONObject2 = this.j;
        Intrinsics.checkNotNull(jSONObject2);
        int i = jSONObject2.has(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) ? 0 : 8;
        if (!this.M) {
            h0(i, purposeLegitInterestLocal);
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        JSONObject jSONObject3 = this.j;
        Intrinsics.checkNotNull(jSONObject3);
        if (oTPublishersHeadlessSDK2.getPurposeConsentLocal(jSONObject3.optString("groupId")) == 1) {
            CheckBox checkBox = this.u;
            Intrinsics.checkNotNull(checkBox);
            checkBox.setChecked(true);
        } else {
            CheckBox checkBox2 = this.v;
            Intrinsics.checkNotNull(checkBox2);
            checkBox2.setChecked(true);
        }
    }

    public final void onStart() {
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        super/*androidx.fragment.app.l*/.onStart();
        if (getDialog() == null) {
            return;
        }
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 8388613;
            attributes.width = getResources().getDimensionPixelSize(mi0.b.ot_detail_dialog_width);
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
            View decorView = window.getDecorView();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
            String str = (aVar == null || (zVar = aVar.k) == null) ? null : zVar.a;
            Intrinsics.checkNotNull(str);
            decorView.setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(str)));
        }
    }

    public final void t0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        CheckBox checkBox = this.s;
        Intrinsics.checkNotNull(checkBox);
        androidx.core.widget.c.d(checkBox, new ColorStateList(iArr, iArr2));
        CheckBox checkBox2 = this.u;
        Intrinsics.checkNotNull(checkBox2);
        androidx.core.widget.c.d(checkBox2, new ColorStateList(iArr, iArr2));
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
        com.onetrust.otpublishers.headless.UI.Helper.j.d(textView3, str);
    }

    public final void u0(String str, boolean z) {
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
            OTLogger.g("TVPCDetail", "error while updating parent LI status on TV, err: " + e.getMessage());
        }
    }

    public final void v0(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
        boolean z = this.j != null;
        this.j = jSONObject;
        if (z) {
            D0();
        }
    }

    public final void w0(boolean z) {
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
        lVar.d(oTPublishersHeadlessSDK2, strOptString, z);
    }

    public final void z0() {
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
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.d dVar = this.l;
        Intrinsics.checkNotNull(dVar);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.this.d.a(this.x, z, z2);
        dismiss();
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k.a
    public final void a(int i, boolean z, boolean z2) {
    }
}
