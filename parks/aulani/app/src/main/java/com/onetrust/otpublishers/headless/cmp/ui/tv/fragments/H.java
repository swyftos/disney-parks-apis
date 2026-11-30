package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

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
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.C0180h;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/H;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/c$a;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class H extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a, View.OnKeyListener, View.OnFocusChangeListener {
    public static final /* synthetic */ int N = 0;
    public Button A;
    public Button B;
    public LinearLayout C;
    public Button D;
    public String E;
    public TextView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a K;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.b L;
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

    public static final boolean b(H h, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        h.i();
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a() {
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.a
    public final void a(int i, boolean z, boolean z2) {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:252:0x051d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    public final void c() {
        boolean z;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA;
        JSONObject jSONObject;
        String strOptString;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar;
        int i;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVarC;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA2;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA3;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cN;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA4;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarF;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA5;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarP;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB2;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA6;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarF2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB3;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA7;
        com.onetrust.otpublishers.headless.UI.UIProperty.l lVarP2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cB4;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA8;
        com.onetrust.otpublishers.headless.UI.UIProperty.t tVarA9;
        JSONObject jSONObject2 = this.j;
        String strL = null;
        this.L = jSONObject2 != null ? com.onetrust.otpublishers.headless.cmp.f.a(jSONObject2) : null;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.K;
        if (aVar2 == null || !aVar2.d()) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.K;
            String strH = (aVar3 == null || (tVarA = aVar3.a()) == null) ? null : tVarA.h();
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
        com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext, textView, jSONObject3 != null ? jSONObject3.optString("groupName") : null);
        if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
            TextView textView2 = this.a;
            Intrinsics.checkNotNull(textView2);
            textView2.setTextAlignment(5);
        }
        TextView textView3 = this.d;
        Intrinsics.checkNotNull(textView3);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar4 = this.K;
        textView3.setText((aVar4 == null || (tVarA9 = aVar4.a()) == null) ? null : tVarA9.a());
        TextView textView4 = this.e;
        Intrinsics.checkNotNull(textView4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar5 = this.K;
        textView4.setText((aVar5 == null || (tVarA8 = aVar5.a()) == null) ? null : tVarA8.g());
        TextView textView5 = this.h;
        Intrinsics.checkNotNull(textView5);
        textView5.setVisibility(8);
        TextView textView6 = this.b;
        Intrinsics.checkNotNull(textView6);
        textView6.setVisibility(8);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.L;
        Boolean boolValueOf = bVar != null ? Boolean.valueOf(bVar.g()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject jSONObject4 = this.j;
            Intrinsics.checkNotNull(jSONObject4);
            if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject4.optString("descriptionLegal"))) {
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
                com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext2, textView8, strOptString);
                if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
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
                com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext3, textView11, jSONObject5 != null ? jSONObject5.optString("descriptionLegal") : null);
                if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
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
            com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext4, textView14, strOptString);
            if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
                TextView textView15 = this.b;
                Intrinsics.checkNotNull(textView15);
                textView15.setTextAlignment(5);
            }
        }
        Button button = this.A;
        Intrinsics.checkNotNull(button);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar6 = this.K;
        button.setText((aVar6 == null || (tVarA7 = aVar6.a()) == null || (lVarP2 = tVarA7.p()) == null || (cB4 = lVarP2.b()) == null) ? null : cB4.b());
        Button button2 = this.B;
        Intrinsics.checkNotNull(button2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar7 = this.K;
        button2.setText((aVar7 == null || (tVarA6 = aVar7.a()) == null || (lVarF2 = tVarA6.f()) == null || (cB3 = lVarF2.b()) == null) ? null : cB3.b());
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
            String strB = (aVar8 == null || (tVarA5 = aVar8.a()) == null || (lVarP = tVarA5.p()) == null || (cB2 = lVarP.b()) == null) ? null : cB2.b();
            if (strB != null && strB.length() != 0) {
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
            String strB2 = (aVar9 == null || (tVarA4 = aVar9.a()) == null || (lVarF = tVarA4.f()) == null || (cB = lVarF.b()) == null) ? null : cB.b();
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
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString2)) {
                TextView textView16 = this.G;
                Intrinsics.checkNotNull(textView16);
                textView16.setVisibility(8);
            } else {
                Context contextRequireContext5 = requireContext();
                TextView textView17 = this.G;
                Intrinsics.checkNotNull(textView17);
                com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext5, textView17, strOptString2);
                if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
                    TextView textView18 = this.G;
                    Intrinsics.checkNotNull(textView18);
                    textView18.setTextAlignment(5);
                }
                TextView textView19 = this.G;
                Intrinsics.checkNotNull(textView19);
                textView19.setVisibility(0);
                TextView textView20 = this.G;
                Intrinsics.checkNotNull(textView20);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar10 = this.K;
                String strC = (aVar10 == null || (tVarA3 = aVar10.a()) == null || (cN = tVarA3.n()) == null) ? null : cN.c();
                Intrinsics.checkNotNull(strC);
                textView20.setTextColor(Color.parseColor(strC));
            }
        } catch (JSONException e) {
            OTLogger.c("TVPCDetail", "json exception on vendor count calculation" + e.getMessage());
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar11 = this.K;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVarB = aVar11 != null ? aVar11.b() : null;
        Intrinsics.checkNotNull(uVarB);
        String str2 = uVarB.a;
        Intrinsics.checkNotNull(str2);
        this.E = com.onetrust.otpublishers.headless.UI.Helper.i.b(str2);
        String str3 = uVarB.A.c;
        String str4 = "#696969";
        if (str3 == null || str3.length() <= 0) {
            str = "#696969";
        } else {
            str = uVarB.A.c;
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
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.A, uVarB.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.B, uVarB.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.D, uVarB.N);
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
        String str5 = uVarB.A.c;
        if (str5 != null && str5.length() != 0) {
            str4 = uVarB.A.c;
            Intrinsics.checkNotNull(str4);
        }
        C0202c c0202c = uVarB.N;
        ImageButton imageButton2 = this.w;
        Intrinsics.checkNotNull(imageButton2);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton2, str4);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4 = this.L;
        Intrinsics.checkNotNull(bVar4);
        Intrinsics.checkNotNullParameter(bVar4, "purposeData");
        boolean z3 = bVar4.e;
        boolean z4 = bVar4.a;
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
            imageButton3.setNextFocusDownId(R.id.tv_sg_card_on);
        } else {
            ImageButton imageButton4 = this.w;
            Intrinsics.checkNotNull(imageButton4);
            imageButton4.setNextFocusDownId(R.id.tv_category_desc);
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar5 = this.L;
        Intrinsics.checkNotNull(bVar5);
        if (bVar5.f) {
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar12 = this.K;
            String str6 = (aVar12 == null || (tVar3 = aVar12.l) == null || (lVar2 = tVar3.r) == null || (c2 = lVar2.a) == null) ? null : c2.e;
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
        button3.setText((aVar13 == null || (tVar2 = aVar13.l) == null || (lVar = tVar2.q) == null || (c = lVar.a) == null) ? null : c.e);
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
                    TextView textView25 = this.d;
                    Intrinsics.checkNotNull(textView25);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar14 = this.K;
                    textView25.setText(aVar14 != null ? aVar14.c : null);
                } else {
                    TextView textView26 = this.d;
                    Intrinsics.checkNotNull(textView26);
                    com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar15 = this.K;
                    textView26.setText((aVar15 == null || (tVar = aVar15.l) == null) ? null : tVar.h);
                }
                TextView textView27 = this.e;
                Intrinsics.checkNotNull(textView27);
                com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar16 = this.K;
                Intrinsics.checkNotNull(aVar16);
                textView27.setText(aVar16.d);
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
                if (!this.M && !bVar7.a) {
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
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar17 = this.K;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVarB2 = aVar17 != null ? aVar17.b() : null;
            Intrinsics.checkNotNull(uVarB2);
            String str7 = uVarB2.J.e;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str7)) {
                TextView textView28 = this.r;
                Intrinsics.checkNotNull(textView28);
                textView28.setVisibility(0);
                TextView textView29 = this.r;
                Intrinsics.checkNotNull(textView29);
                textView29.setText(str7);
                TextView textView30 = this.r;
                Intrinsics.checkNotNull(textView30);
                textView30.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, uVarB2.A.c));
            }
        }
        TextView textView31 = this.c;
        Intrinsics.checkNotNull(textView31);
        textView31.setVisibility(8);
        View view2 = this.o;
        Intrinsics.checkNotNull(view2);
        LinearLayout linearLayout18 = this.y;
        Intrinsics.checkNotNull(linearLayout18);
        view2.setVisibility(linearLayout18.getVisibility());
        View view3 = this.o;
        Intrinsics.checkNotNull(view3);
        LinearLayout linearLayout19 = this.z;
        Intrinsics.checkNotNull(linearLayout19);
        view3.setVisibility(linearLayout19.getVisibility());
        if (this.m || (aVar = this.K) == null || (bVarC = aVar.c()) == null || !bVarC.d()) {
            View view4 = this.o;
            Intrinsics.checkNotNull(view4);
            view4.setVisibility(8);
            return;
        }
        JSONObject jSONObject10 = this.j;
        Intrinsics.checkNotNull(jSONObject10);
        Object objRequireNonNull = Objects.requireNonNull(jSONObject10.optJSONArray("children"));
        Intrinsics.checkNotNullExpressionValue(objRequireNonNull, "requireNonNull(...)");
        Context contextRequireContext6 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar18 = this.K;
        Intrinsics.checkNotNull(aVar18);
        this.n = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c((JSONArray) objRequireNonNull, contextRequireContext6, oTPublishersHeadlessSDK2, this, aVar18, 0, 96);
        RecyclerView recyclerView = this.f;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setAdapter(this.n);
        TextView textView32 = this.c;
        Intrinsics.checkNotNull(textView32);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar19 = this.K;
        if (aVar19 != null && (tVarA2 = aVar19.a()) != null) {
            strL = tVarA2.l();
        }
        textView32.setText(strL);
        TextView textView33 = this.c;
        Intrinsics.checkNotNull(textView33);
        textView33.setVisibility(0);
        View view5 = this.o;
        Intrinsics.checkNotNull(view5);
        LinearLayout linearLayout20 = this.q;
        Intrinsics.checkNotNull(linearLayout20);
        view5.setVisibility(linearLayout20.getVisibility());
    }

    public final void d() {
        ViewOnFocusChangeListenerC0235l viewOnFocusChangeListenerC0235l;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("right_docked_dialog");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
            JSONObject jSONObject = this.j;
            if (jSONObject != null) {
                int i = ViewOnFocusChangeListenerC0235l.h;
                Intrinsics.checkNotNullParameter("GroupDetails", "fragmentTag");
                Intrinsics.checkNotNullParameter(jSONObject, "groupData");
                viewOnFocusChangeListenerC0235l = new ViewOnFocusChangeListenerC0235l();
                Bundle bundle = new Bundle();
                bundle.putString("TVIllustration", "GroupDetails");
                viewOnFocusChangeListenerC0235l.setArguments(bundle);
                Intrinsics.checkNotNullParameter(jSONObject, "groupDetails");
                boolean z = viewOnFocusChangeListenerC0235l.f != null;
                viewOnFocusChangeListenerC0235l.f = jSONObject;
                if (z) {
                    viewOnFocusChangeListenerC0235l.b();
                }
            } else {
                viewOnFocusChangeListenerC0235l = null;
            }
            if (viewOnFocusChangeListenerC0235l != null) {
                viewOnFocusChangeListenerC0235l.g = this.K;
            }
            if (viewOnFocusChangeListenerC0235l != null) {
                viewOnFocusChangeListenerC0235l.show(childFragmentManager, "");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    public final void e() {
        Z z;
        boolean z2;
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
            z = new Z();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            z.setArguments(bundle);
            z.b = null;
            z.g = arrayList;
            z.u = oTPublishersHeadlessSDK;
            z.v = null;
        } else {
            z = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        Z.H = aVar != null ? aVar.k : null;
        if (aVar != null) {
            z2 = aVar.b;
        }
        Z.I = z2;
        if (z != null) {
            z.show(getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        }
    }

    public final void f() {
        String strOptString;
        JSONObject jSONObject;
        String strOptString2;
        HashMap map = new HashMap();
        JSONObject jSONObject2 = this.j;
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("groupId")) != null && (jSONObject = this.j) != null && (strOptString2 = jSONObject.optString("type")) != null) {
            Intrinsics.checkNotNull(strOptString2);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        s0 s0Var = null;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            s0 s0Var2 = new s0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            s0Var2.setArguments(bundle);
            s0Var2.d = null;
            s0Var2.c = null;
            Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
            s0Var2.b = oTPublishersHeadlessSDK;
            s0Var2.l = oTPublishersHeadlessSDK.getOtVendorUtils();
            Intrinsics.checkNotNullParameter(map, "purposeMap");
            s0Var2.k = true;
            s0Var2.j = map;
            s0Var2.E = OTVendorListMode.IAB;
            s0Var = s0Var2;
        }
        if (s0Var != null) {
            s0Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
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
                new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        H.a(this.f$0);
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
                new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        H.b(this.f$0);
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
        setStyle(0, R.style.OTRightSlideSheetStyle);
        this.g = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                H.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return H.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context contextRequireContext = requireContext();
        int i = R.layout.ot_pc_subgroupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(contextRequireContext) ? layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        a(viewInflate);
        c();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(contextRequireContext2, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        String strB = null;
        if (!accessibilityManager.isEnabled()) {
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        if (aVar != null && (uVar = aVar.k) != null && (jVar = uVar.b0) != null) {
            strB = jVar.b();
        }
        Intrinsics.checkNotNull(strB);
        imageButton.setContentDescription(strB);
        LinearLayout linearLayout = this.p;
        Intrinsics.checkNotNull(linearLayout);
        ViewCompat.setAccessibilityDelegate(linearLayout, new A(this));
        LinearLayout linearLayout2 = this.q;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setAccessibilityDelegate(new B(this));
        Button button = this.B;
        Intrinsics.checkNotNull(button);
        button.setAccessibilityDelegate(new C(this));
        Button button2 = this.A;
        Intrinsics.checkNotNull(button2);
        button2.setAccessibilityDelegate(new D(this));
        Button button3 = this.D;
        Intrinsics.checkNotNull(button3);
        button3.setAccessibilityDelegate(new E(this));
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = aVar != null ? aVar.k : null;
        Intrinsics.checkNotNull(uVar);
        String str2 = uVar.A.c;
        String str3 = "#696969";
        if (str2 == null || str2.length() <= 0) {
            str = "#696969";
        } else {
            str = uVar.A.c;
            Intrinsics.checkNotNull(str);
        }
        if (view.getId() == R.id.tv_sg_card_on) {
            if (z) {
                String str4 = uVar.N.j;
                Intrinsics.checkNotNull(str4);
                String str5 = uVar.N.i;
                Intrinsics.checkNotNull(str5);
                a(str4, str5);
            } else {
                a(str, this.F);
            }
        }
        if (view.getId() == R.id.tv_sg_card_off) {
            if (z) {
                String str6 = uVar.N.j;
                Intrinsics.checkNotNull(str6);
                String str7 = uVar.N.i;
                Intrinsics.checkNotNull(str7);
                b(str6, str7);
            } else {
                b(str, this.F);
            }
        }
        if (view.getId() == R.id.list_of_partners_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.A, uVar.N);
        }
        if (view.getId() == R.id.list_of_policy_link_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.B, uVar.N);
        }
        if (view.getId() == R.id.list_of_sdks_sg_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.D, uVar.N);
        }
        if (view.getId() == R.id.tv_sub_grp_back) {
            String str8 = uVar.A.c;
            if (str8 != null && str8.length() != 0) {
                str3 = uVar.A.c;
                Intrinsics.checkNotNull(str3);
            }
            C0202c c0202c = uVar.N;
            ImageButton imageButton = this.w;
            Intrinsics.checkNotNull(imageButton);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, str3);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (!this.M) {
            if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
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
            } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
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
            ViewCompat.setAccessibilityDelegate(textView, new F(this));
            TextView textView2 = this.e;
            Intrinsics.checkNotNull(textView2);
            ViewCompat.setAccessibilityDelegate(textView2, new G(this));
            TextView textView3 = this.d;
            Intrinsics.checkNotNull(textView3);
            textView3.sendAccessibilityEvent(2048);
        } else if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            CheckBox checkBox7 = this.s;
            Intrinsics.checkNotNull(checkBox7);
            boolean z = !checkBox7.isChecked();
            CheckBox checkBox8 = this.s;
            Intrinsics.checkNotNull(checkBox8);
            checkBox8.setChecked(z);
            a(z);
        } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            CheckBox checkBox9 = this.t;
            Intrinsics.checkNotNull(checkBox9);
            CheckBox checkBox10 = this.t;
            Intrinsics.checkNotNull(checkBox10);
            checkBox9.setChecked(!checkBox10.isChecked());
        }
        if (view.getId() == R.id.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            f();
            return true;
        }
        if (view.getId() == R.id.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            d();
            return true;
        }
        if (view.getId() == R.id.tv_sub_grp_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            b();
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            b();
        }
        if (view.getId() != R.id.list_of_sdks_sg_tv || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
        if (aVar != null && aVar.b) {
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

    public final void onStart() {
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (getDialog() == null) {
            return;
        }
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = com.onetrust.otpublishers.headless.UI.Helper.i.a ? 8388611 : 8388613;
            attributes.width = getResources().getDimensionPixelSize(R.dimen.ot_detail_dialog_width);
            attributes.height = -1;
            window.setAttributes(attributes);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(window);
            View decorView = window.getDecorView();
            com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.K;
            String str = (aVar == null || (uVar = aVar.k) == null) ? null : uVar.a;
            Intrinsics.checkNotNull(str);
            decorView.setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(str)));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, this.g);
        ImageButton imageButton = this.w;
        if (imageButton == null) {
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton, R.id.tv_sub_grp_back);
    }

    public final void a(OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        this.i = oTPublishersHeadlessSDK;
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "pcData");
        this.K = aVar;
    }

    public static final void a(H h, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) h.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(h.requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        JSONObject jSONObject = h.j;
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject);
            bottomSheetDialog.setTitle(jSONObject.optString("groupName"));
        }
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
        Intrinsics.checkNotNull(dVar);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c.this.d.a(this.x, z, z2);
        dismiss();
    }

    public static final boolean a(H h, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            h.b();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        Button button = h.B;
        Intrinsics.checkNotNull(button);
        if (button.hasFocus()) {
            Context contextRequireContext = h.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext) != null) {
                h.d();
                return true;
            }
        }
        LinearLayout linearLayout = h.p;
        Intrinsics.checkNotNull(linearLayout);
        if (linearLayout.hasFocus()) {
            Context contextRequireContext2 = h.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext2) != null) {
                h.j();
                return true;
            }
        }
        LinearLayout linearLayout2 = h.q;
        Intrinsics.checkNotNull(linearLayout2);
        if (linearLayout2.hasFocus()) {
            Context contextRequireContext3 = h.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            if (com.onetrust.otpublishers.headless.accessibility.a.a(contextRequireContext3) != null) {
                h.i();
                return true;
            }
        }
        Button button2 = h.A;
        Intrinsics.checkNotNull(button2);
        if (!button2.hasFocus()) {
            return false;
        }
        h.f();
        return true;
    }

    public static final void b(H h) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        LinearLayout linearLayout = h.q;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.performAccessibilityAction(64, null);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(textView2, str);
    }

    public final void a(View view) {
        this.a = (TextView) view.findViewById(R.id.tv_category_title);
        this.b = (TextView) view.findViewById(R.id.tv_category_desc);
        this.f = view.findViewById(R.id.tv_subgroup_list);
        this.c = (TextView) view.findViewById(R.id.subgroup_list_title);
        this.o = view.findViewById(R.id.ot_grp_dtl_sg_div);
        this.k = (LinearLayout) view.findViewById(R.id.tv_grp_detail_lyt);
        this.p = (LinearLayout) view.findViewById(R.id.tv_sg_card_on);
        this.q = (LinearLayout) view.findViewById(R.id.tv_sg_card_off);
        this.u = (CheckBox) view.findViewById(R.id.tv_consent_on_sg_cb);
        this.v = (CheckBox) view.findViewById(R.id.tv_consent_off_sg_cb);
        this.d = (TextView) view.findViewById(R.id.group_status_on_tv);
        this.e = (TextView) view.findViewById(R.id.group_status_off_tv);
        this.h = (TextView) view.findViewById(R.id.ot_iab_legal_desc_tv);
        this.r = (TextView) view.findViewById(R.id.always_active_status_iab);
        this.s = (CheckBox) view.findViewById(R.id.tv_consent_cb);
        this.t = (CheckBox) view.findViewById(R.id.tv_li_cb);
        this.w = (ImageButton) view.findViewById(R.id.tv_sub_grp_back);
        this.G = (TextView) view.findViewById(R.id.sg_tv_vendor_count);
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
        this.C = (LinearLayout) view.findViewById(R.id.card_list_of_sdks_sg);
        this.D = (Button) view.findViewById(R.id.list_of_sdks_sg_tv);
        this.H = (ImageView) view.findViewById(R.id.ot_list_of_partners_arrow);
        this.I = (ImageView) view.findViewById(R.id.ot_list_of_policy_arrow);
        this.J = (ImageView) view.findViewById(R.id.ot_sdk_list_arrow);
        CheckBox checkBox = this.t;
        Intrinsics.checkNotNull(checkBox);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                H.a(this.f$0, compoundButton, z);
            }
        });
        this.y = (LinearLayout) view.findViewById(R.id.card_list_of_partners);
        this.A = (Button) view.findViewById(R.id.list_of_partners_tv);
        this.z = (LinearLayout) view.findViewById(R.id.card_list_of_policy_link);
        this.B = (Button) view.findViewById(R.id.list_of_policy_link_tv);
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
        linearLayout3.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda5
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return H.a(this.f$0, view2, i, keyEvent);
            }
        });
        LinearLayout linearLayout4 = this.q;
        Intrinsics.checkNotNull(linearLayout4);
        linearLayout4.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda6
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return H.b(this.f$0, view2, i, keyEvent);
            }
        });
        ImageButton imageButton3 = this.w;
        Intrinsics.checkNotNull(imageButton3);
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                H.a(this.f$0, view2);
            }
        });
    }

    public static final boolean a(H h, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        h.j();
        return true;
    }

    public static final void a(H h, View view) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        h.b();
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
        com.onetrust.otpublishers.headless.Internal.Helper.K k = new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext());
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
        k.a(oTPublishersHeadlessSDK2, strOptString, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0050  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    public static final void a(H h, CompoundButton compoundButton, boolean z) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(h, "this$0");
        JSONObject jSONObject3 = h.j;
        Intrinsics.checkNotNull(jSONObject3);
        String strOptString = jSONObject3.optString("groupId");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = h.i;
        Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
        oTPublishersHeadlessSDK.updatePurposeLegitInterest(strOptString, z);
        Intrinsics.checkNotNull(strOptString);
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        JSONObject jSONObject4 = h.j;
        Intrinsics.checkNotNull(jSONObject4);
        if (jSONObject4.has("children")) {
            JSONObject jSONObject5 = h.j;
            Intrinsics.checkNotNull(jSONObject5);
            if (com.onetrust.otpublishers.headless.Internal.d.d(jSONObject5.optString("parent"))) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = h.i;
                Intrinsics.checkNotNull(oTPublishersHeadlessSDK2);
                JSONObject jSONObject6 = h.j;
                Intrinsics.checkNotNull(jSONObject6);
                a(oTPublishersHeadlessSDK2, jSONObject6, z);
            } else {
                jSONObject = h.j;
                Intrinsics.checkNotNull(jSONObject);
                if (!jSONObject.has("children")) {
                    jSONObject2 = h.j;
                    Intrinsics.checkNotNull(jSONObject2);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject2.optString("parent"))) {
                        JSONObject jSONObject7 = h.j;
                        Intrinsics.checkNotNull(jSONObject7);
                        String strOptString2 = jSONObject7.optString("parent");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        h.a(strOptString2, z);
                    }
                }
            }
        } else {
            jSONObject = h.j;
            Intrinsics.checkNotNull(jSONObject);
            if (!jSONObject.has("children")) {
                jSONObject2 = h.j;
                Intrinsics.checkNotNull(jSONObject2);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONObject2.optString("parent"))) {
                    JSONObject jSONObject8 = h.j;
                    Intrinsics.checkNotNull(jSONObject8);
                    String strOptString3 = jSONObject8.optString("parent");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    h.a(strOptString3, z);
                }
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = h.n;
        if (cVar != null) {
            Intrinsics.checkNotNull(cVar);
            cVar.notifyDataSetChanged();
        }
        int i = h.x;
        int i2 = 2;
        if (i != 0 && i != 2) {
            i2 = 3;
        }
        h.x = i2;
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

    public static final void a(H h) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        LinearLayout linearLayout = h.p;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.performAccessibilityAction(64, null);
    }

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(textView3, str);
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
}
