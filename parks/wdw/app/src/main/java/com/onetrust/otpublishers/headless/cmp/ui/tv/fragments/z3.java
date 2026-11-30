package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00022\u00020\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/z3;", "Lcom/google/android/material/bottomsheet/b;", "", "Landroid/view/View$OnKeyListener;", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils$ItemListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVVendorListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1816:1\n1#2:1817\n*E\n"})
public final class z3 extends com.google.android.material.bottomsheet.b implements View.OnKeyListener, OTVendorUtils.ItemListener, View.OnFocusChangeListener {
    public static final /* synthetic */ int R = 0;
    public Button A;
    public ImageButton B;

    @Nullable
    public ArrayList<String> C;

    @Nullable
    public String D;
    public boolean F;
    public TextView G;
    public ImageButton H;
    public Button I;
    public int J;
    public View K;
    public View L;
    public View M;
    public View N;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.z O;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.a Q;
    public androidx.fragment.app.r a;

    @Nullable
    public OTPublishersHeadlessSDK b;

    @Nullable
    public t c;

    @Nullable
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public RecyclerView e;

    @Nullable
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f;
    public RelativeLayout g;
    public LinearLayout h;
    public ImageView i;
    public boolean k;

    @Nullable
    public OTVendorUtils l;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 m;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c n;
    public View o;
    public View p;
    public TextView q;
    public n1 r;
    public t2 s;
    public Button t;
    public Button u;
    public Button v;
    public Button w;
    public Button x;
    public Button y;
    public Button z;

    @Nullable
    public HashMap j = new HashMap();

    @NotNull
    public String E = OTVendorListMode.IAB;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            z3 z3Var = z3.this;
            int i2 = z3.R;
            ImageView imageView = z3Var.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView = null;
            }
            imageView.setImportantForAccessibility(2);
            z3Var.dismiss();
            return true;
        }
    }

    public static final void C0(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public static final void D0(z3 z3Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from RV item section.");
            int i = z3Var.J;
            z3Var.F = true;
            z3Var.T0();
        }
    }

    public static final void E0(z3 z3Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            t2 t2Var = z3Var.s;
            if (t2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                t2Var = null;
            }
            t2Var.a();
        }
    }

    public static final void K0(z3 z3Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item in filter section.");
            z3Var.Q0();
        }
    }

    public static final void L0(z3 z3Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            n1 n1Var = z3Var.r;
            if (n1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                n1Var = null;
            }
            n1Var.B0();
        }
    }

    public static final void O0(z3 z3Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            z3Var.W0();
        }
    }

    public static final void P0(z3 z3Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            t2 t2Var = z3Var.s;
            if (t2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                t2Var = null;
            }
            t2Var.l0();
        }
    }

    public static final void R0(z3 z3Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            Button button = z3Var.v;
            Button button2 = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button = null;
            }
            button.clearFocus();
            Button button3 = z3Var.u;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button3 = null;
            }
            button3.clearFocus();
            Button button4 = z3Var.t;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            } else {
                button2 = button4;
            }
            button2.clearFocus();
        }
    }

    public static final void l0(RecyclerView recyclerView, z3 z3Var) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "$list");
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(z3Var.J)) == null) {
            return;
        }
        viewFindViewByPosition.requestFocus();
        viewFindViewByPosition.sendAccessibilityEvent(8);
    }

    public static final void o0(z3 z3Var) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        ImageView imageView = z3Var.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setImportantForAccessibility(1);
    }

    public static final void p0(z3 z3Var, DialogInterface dialogInterface) {
        com.onetrust.otpublishers.headless.UI.UIProperty.a0 a0Var;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(z3Var.getActivity(), "OT_VENDOR_LISTonCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(z3Var.requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = z3Var.Q;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{(aVar2 == null || (a0Var = aVar2.y) == null || (cVar = a0Var.a) == null) ? null : cVar.e, aVar2 != null ? aVar2.j : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        aVar.setTitle(str);
    }

    public static final void q0(z3 z3Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from Button section.");
            int i = z3Var.J;
            z3Var.F = true;
            z3Var.T0();
        }
    }

    public static final void r0(z3 z3Var, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            n1 n1Var = z3Var.r;
            if (n1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                n1Var = null;
            }
            n1Var.A0();
        }
    }

    public static final boolean z0(z3 z3Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(z3Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        ImageView imageView = z3Var.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setImportantForAccessibility(2);
        z3Var.dismiss();
        return true;
    }

    public final void A0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        ImageView imageView = this.i;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.v3
            @Override // java.lang.Runnable
            public final void run() {
                z3.o0(this.a);
            }
        });
        ImageView imageView3 = this.i;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        imageView3.setContentDescription((zVar == null || (oVar = zVar.b0) == null) ? null : oVar.b());
        ImageView imageView4 = this.i;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setAccessibilityDelegate(new a());
    }

    public final void B0(int i, String str) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        this.J = i;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        Fragment fragment = null;
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.b;
            if ((oTPublishersHeadlessSDK3 != null ? oTPublishersHeadlessSDK3.getVendorDetails(OTVendorListMode.IAB, str) : null) == null && (oTPublishersHeadlessSDK2 = this.b) != null) {
                oTPublishersHeadlessSDK2.reInitVendorArray();
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = this.b;
            if (oTPublishersHeadlessSDK4 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = n1.K;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(str, "vendorId");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK4, "otPublishersHeadlessSDK");
                n1 n1Var = new n1();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                n1Var.setArguments(bundle);
                n1Var.y = this;
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK4, "otPublishersHeadlessSDK");
                n1Var.w = oTPublishersHeadlessSDK4;
                Intrinsics.checkNotNullParameter(str, "vendorId");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = n1Var.w;
                n1Var.x = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorDetails(Integer.parseInt(str)) : null;
                n1Var.B = aVar;
                this.r = n1Var;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
                if (zVar2 != null) {
                    Intrinsics.checkNotNullParameter(zVar2, "<set-?>");
                    n1.K = zVar2;
                }
                n1 n1Var2 = this.r;
                if (n1Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                } else {
                    fragment = n1Var2;
                }
                k0(fragment);
                return;
            }
            return;
        }
        if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK6 = this.b;
            if ((oTPublishersHeadlessSDK6 != null ? oTPublishersHeadlessSDK6.getVendorDetails(OTVendorListMode.GOOGLE, str) : null) == null && (oTPublishersHeadlessSDK = this.b) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK7 = this.b;
            if (oTPublishersHeadlessSDK7 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = t2.s;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(str, "vendorId");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK7, "otPublishersHeadlessSDK");
                t2 t2Var = new t2();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                t2Var.setArguments(bundle2);
                t2Var.k = this;
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK7, "otPublishersHeadlessSDK");
                t2Var.i = oTPublishersHeadlessSDK7;
                Intrinsics.checkNotNullParameter(str, "vendorId");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK8 = t2Var.i;
                t2Var.j = oTPublishersHeadlessSDK8 != null ? oTPublishersHeadlessSDK8.getVendorDetails(OTVendorListMode.GOOGLE, str) : null;
                t2Var.l = aVar2;
                this.s = t2Var;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.O;
                if (zVar4 != null) {
                    Intrinsics.checkNotNullParameter(zVar4, "<set-?>");
                    t2.s = zVar4;
                }
                t2 t2Var2 = this.s;
                if (t2Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                } else {
                    fragment = t2Var2;
                }
                k0(fragment);
            }
        }
    }

    public final void F0() {
        Context context = this.a;
        View view = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (com.onetrust.otpublishers.headless.accessibility.d.m(context)) {
            View view2 = this.K;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.L;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.M;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
                view4 = null;
            }
            view4.setVisibility(0);
            View view5 = this.N;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
                view5 = null;
            }
            view5.setVisibility(0);
            Button button = this.t;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button = null;
            }
            button.setNextFocusLeftId(mi0.d.vl_accessibility_focus_bridge_right);
            Button button2 = this.u;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button2 = null;
            }
            button2.setNextFocusLeftId(mi0.d.vl_accessibility_focus_bridge_right);
            Button button3 = this.v;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button3 = null;
            }
            button3.setNextFocusLeftId(mi0.d.vl_accessibility_focus_bridge_right);
            Button button4 = this.A;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button4 = null;
            }
            button4.setNextFocusLeftId(mi0.d.vl_accessibility_focus_bridge_right);
        }
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setOnKeyListener(this);
        Button button5 = this.v;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button5 = null;
        }
        button5.setOnKeyListener(this);
        Button button6 = this.u;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button6 = null;
        }
        button6.setOnKeyListener(this);
        Button button7 = this.t;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            button7 = null;
        }
        button7.setOnKeyListener(this);
        ImageButton imageButton = this.B;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        Button button8 = this.w;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button8 = null;
        }
        button8.setOnKeyListener(this);
        Button button9 = this.x;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button9 = null;
        }
        button9.setOnKeyListener(this);
        Button button10 = this.y;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button10 = null;
        }
        button10.setOnKeyListener(this);
        Button button11 = this.z;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button11 = null;
        }
        button11.setOnKeyListener(this);
        Button button12 = this.A;
        if (button12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button12 = null;
        }
        button12.setOnKeyListener(this);
        ImageView imageView2 = this.i;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView2 = null;
        }
        imageView2.setOnFocusChangeListener(this);
        Button button13 = this.v;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button13 = null;
        }
        button13.setOnFocusChangeListener(this);
        Button button14 = this.u;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button14 = null;
        }
        button14.setOnFocusChangeListener(this);
        Button button15 = this.t;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            button15 = null;
        }
        button15.setOnFocusChangeListener(this);
        ImageButton imageButton2 = this.B;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(this);
        Button button16 = this.w;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button16 = null;
        }
        button16.setOnFocusChangeListener(this);
        Button button17 = this.x;
        if (button17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button17 = null;
        }
        button17.setOnFocusChangeListener(this);
        Button button18 = this.y;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button18 = null;
        }
        button18.setOnFocusChangeListener(this);
        Button button19 = this.z;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button19 = null;
        }
        button19.setOnFocusChangeListener(this);
        Button button20 = this.A;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button20 = null;
        }
        button20.setOnFocusChangeListener(this);
        Button button21 = this.I;
        if (button21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button21 = null;
        }
        button21.setOnFocusChangeListener(this);
        Button button22 = this.I;
        if (button22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button22 = null;
        }
        button22.setOnKeyListener(this);
        ImageButton imageButton3 = this.H;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton3 = null;
        }
        imageButton3.setOnKeyListener(this);
        ImageButton imageButton4 = this.H;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton4 = null;
        }
        imageButton4.setOnFocusChangeListener(this);
        View view6 = this.K;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
            view6 = null;
        }
        view6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.l3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view7, boolean z) {
                z3.O0(this.a, view7, z);
            }
        });
        View view7 = this.L;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
            view7 = null;
        }
        view7.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.q3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view8, boolean z) {
                z3.q0(this.a, view8, z);
            }
        });
        View view8 = this.M;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
            view8 = null;
        }
        view8.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.r3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view9, boolean z) {
                z3.D0(this.a, view9, z);
            }
        });
        View view9 = this.N;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
        } else {
            view = view9;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view10, boolean z) {
                z3.K0(this.a, view10, z);
            }
        });
    }

    public final void G0(int i, String str) {
        t tVar = this.c;
        if (tVar != null) {
            tVar.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, str, this.f);
        }
    }

    public final void M0() {
        Button button = null;
        if (Intrinsics.areEqual(this.D, "A_F")) {
            Button button2 = this.w;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            } else {
                button = button2;
            }
            button.requestFocus();
            return;
        }
        if (Intrinsics.areEqual(this.D, "G_L")) {
            Button button3 = this.x;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            } else {
                button = button3;
            }
            button.requestFocus();
            return;
        }
        if (Intrinsics.areEqual(this.D, "M_R")) {
            Button button4 = this.y;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            } else {
                button = button4;
            }
            button.requestFocus();
            return;
        }
        if (Intrinsics.areEqual(this.D, "S_Z")) {
            Button button5 = this.z;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            button.requestFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031 A[PHI: r4
  0x0031: PHI (r4v5 android.widget.Button) = (r4v3 android.widget.Button), (r4v6 android.widget.Button), (r4v8 android.widget.Button), (r4v10 android.widget.Button) binds: [B:36:0x0064, B:30:0x0051, B:24:0x003e, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    public final void Q0() {
        Button button;
        String str = this.D;
        final Button button2 = null;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 65480) {
                if (iHashCode != 71252) {
                    if (iHashCode != 77024) {
                        if (iHashCode == 82798 && str.equals("S_Z")) {
                            button = this.z;
                            if (button == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                            } else {
                                button2 = button;
                            }
                        }
                    } else if (str.equals("M_R")) {
                        button = this.y;
                        if (button == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                        } else {
                            button2 = button;
                        }
                    }
                } else if (str.equals("G_L")) {
                    button = this.x;
                    if (button == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    } else {
                        button2 = button;
                    }
                }
            } else if (str.equals("A_F")) {
                button = this.w;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                } else {
                    button2 = button;
                }
            }
        }
        if (button2 != null) {
            androidx.core.view.r0.v0(button2, 1);
            button2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.x3
                @Override // java.lang.Runnable
                public final void run() {
                    z3.C0(button2);
                }
            }, 300L);
        }
    }

    public final void S0() {
        this.F = true;
        Button button = null;
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            n1 n1Var = this.r;
            if (n1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                n1Var = null;
            }
            n1Var.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.o3
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    z3.r0(this.a, e0Var, aVar);
                }
            });
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
            t2 t2Var = this.s;
            if (t2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                t2Var = null;
            }
            t2Var.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p3
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    z3.E0(this.a, e0Var, aVar);
                }
            });
        }
        Button button2 = this.v;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button2 = null;
        }
        button2.clearFocus();
        Button button3 = this.u;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button3 = null;
        }
        button3.clearFocus();
        Button button4 = this.t;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
        } else {
            button = button4;
        }
        button.clearFocus();
    }

    public final void T0() {
        this.F = true;
        Button button = null;
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            n1 n1Var = this.r;
            if (n1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                n1Var = null;
            }
            n1Var.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.y3
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    z3.L0(this.a, e0Var, aVar);
                }
            });
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
            t2 t2Var = this.s;
            if (t2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                t2Var = null;
            }
            t2Var.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.m3
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    z3.P0(this.a, e0Var, aVar);
                }
            });
        }
        Button button2 = this.v;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button2 = null;
        }
        button2.clearFocus();
        Button button3 = this.u;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button3 = null;
        }
        button3.clearFocus();
        Button button4 = this.t;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
        } else {
            button = button4;
        }
        button.clearFocus();
    }

    public final void U0() throws JSONException {
        JSONObject vendorListUI = null;
        if (this.k) {
            OTVendorUtils oTVendorUtils = this.l;
            if (oTVendorUtils != null) {
                HashMap map = this.j;
                if (map == null) {
                    map = new HashMap();
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
                vendorListUI = oTVendorUtils.getVendorsByPurpose(map, oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB) : null);
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
            if (oTPublishersHeadlessSDK2 != null) {
                vendorListUI = oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.IAB);
            }
        }
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        String string = jSONArrayNames.getString(0);
        Intrinsics.checkNotNull(string);
        B0(0, string);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f A[Catch: JSONException -> 0x00bc, TryCatch #0 {JSONException -> 0x00bc, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x000b, B:7:0x0013, B:8:0x0019, B:11:0x0023, B:13:0x0027, B:14:0x002d, B:16:0x0033, B:18:0x0037, B:19:0x003b, B:24:0x004a, B:26:0x0050, B:27:0x0056, B:30:0x0063, B:32:0x0067, B:33:0x006b, B:35:0x0072, B:36:0x0076, B:44:0x0090, B:46:0x0094, B:48:0x009b, B:50:0x00ab, B:51:0x00ae, B:53:0x00b8, B:37:0x007a, B:39:0x007e, B:40:0x0082, B:42:0x0089, B:43:0x008d, B:20:0x003f, B:22:0x0043, B:23:0x0047), top: B:58:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[Catch: JSONException -> 0x00bc, TryCatch #0 {JSONException -> 0x00bc, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x000b, B:7:0x0013, B:8:0x0019, B:11:0x0023, B:13:0x0027, B:14:0x002d, B:16:0x0033, B:18:0x0037, B:19:0x003b, B:24:0x004a, B:26:0x0050, B:27:0x0056, B:30:0x0063, B:32:0x0067, B:33:0x006b, B:35:0x0072, B:36:0x0076, B:44:0x0090, B:46:0x0094, B:48:0x009b, B:50:0x00ab, B:51:0x00ae, B:53:0x00b8, B:37:0x007a, B:39:0x007e, B:40:0x0082, B:42:0x0089, B:43:0x008d, B:20:0x003f, B:22:0x0043, B:23:0x0047), top: B:58:0x0000 }] */
    public final void V0() {
        View view;
        try {
            TextView textView = this.q;
            ImageView imageView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                textView = null;
            }
            textView.setVisibility(0);
            Button button = this.u;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button = null;
            }
            if (button.getVisibility() != 8) {
                view = this.o;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                    view = null;
                }
                view.setVisibility(0);
            } else {
                Button button2 = this.v;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                    button2 = null;
                }
                if (button2.getVisibility() == 8) {
                    View view2 = this.o;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                } else {
                    view = this.o;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                        view = null;
                    }
                    view.setVisibility(0);
                }
            }
            Context context = this.a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).C()) {
                Button button3 = this.A;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    button3 = null;
                }
                button3.setVisibility(0);
                View view3 = this.p;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabButtonDivider");
                    view3 = null;
                }
                view3.setVisibility(0);
            } else {
                Button button4 = this.A;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    button4 = null;
                }
                button4.setVisibility(8);
                View view4 = this.p;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabButtonDivider");
                    view4 = null;
                }
                view4.setVisibility(8);
            }
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            } else {
                imageView = imageView2;
            }
            imageView.setNextFocusUpId(mi0.d.ot_vl_back);
            if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
                a1();
            }
            if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
                Z0();
            }
        } catch (JSONException e) {
            OTLogger.g("TVVendorList", "error while populating VL fields" + e.getMessage());
        }
    }

    public final void W0() {
        final RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.scrollToPosition(this.J);
        recyclerView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.n3
            @Override // java.lang.Runnable
            public final void run() {
                z3.l0(recyclerView, this);
            }
        }, 500L);
    }

    public final void X0() {
        try {
            Button button = null;
            if (StringsKt.equals(Intrinsics.areEqual(this.E, OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE, OTVendorListMode.GOOGLE, true)) {
                this.E = OTVendorListMode.IAB;
                a();
                a1();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
                if (zVar != null) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS = zVar.s();
                    Intrinsics.checkNotNullExpressionValue(hVarS, "getConfirmMyChoiceProperty(...)");
                    Button button2 = this.A;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    } else {
                        button = button2;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button, hVarS);
                    m0(zVar, hVarS.a(), hVarS.f());
                    return;
                }
                return;
            }
            if (StringsKt.equals(Intrinsics.areEqual(this.E, OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE, OTVendorListMode.IAB, true)) {
                this.E = OTVendorListMode.GOOGLE;
                a();
                Z0();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
                if (zVar2 != null) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS2 = zVar2.s();
                    Intrinsics.checkNotNullExpressionValue(hVarS2, "getConfirmMyChoiceProperty(...)");
                    Button button3 = this.A;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    } else {
                        button = button3;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button, hVarS2);
                    m0(zVar2, hVarS2.a(), hVarS2.f());
                }
            }
        } catch (JSONException e) {
            OTLogger.g("TVVendorList", "onKey: error on setIABVendorData , " + e);
        }
    }

    public final void Y0() {
        HashMap map = this.j;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(this, "listener");
        b2 b2Var = new b2();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        b2Var.setArguments(bundle);
        Intrinsics.checkNotNullParameter(this, "actionListener");
        b2Var.c = this;
        b2Var.e = map;
        b2.j = this.Q;
        b2.k = this.O;
        b2Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void Z0() throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        OTVendorUtils oTVendorUtils = this.l;
        if (oTVendorUtils == null || (oTPublishersHeadlessSDK = this.b) == null) {
            return;
        }
        androidx.fragment.app.r rVar = this.a;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            rVar = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c(oTVendorUtils, this, oTPublishersHeadlessSDK, rVar);
        this.n = cVar;
        Intrinsics.checkNotNullParameter(oTVendorUtils, "otVendorUtils");
        cVar.a = oTVendorUtils;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar2 = this.n;
        if (cVar2 != null) {
            cVar2.i = this.O;
        }
        if (cVar2 != null) {
            cVar2.g0();
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.setAdapter(this.n);
        ImageButton imageButton = this.B;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton = null;
        }
        imageButton.setVisibility(8);
        TextView textView = this.q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = this.Q;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{aVar != null ? aVar.i : null, aVar != null ? aVar.k : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        Button button = this.A;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = this.Q;
        button.setText(aVar2 != null ? aVar2.j : null);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        if (zVar != null && (hVar = zVar.N) != null) {
            Button button2 = this.A;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button2 = null;
            }
            Intrinsics.checkNotNull(hVar);
            com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button2, hVar);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
        JSONObject vendorListUI = oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.GOOGLE) : null;
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        String string = jSONArrayNames.getString(0);
        Intrinsics.checkNotNull(string);
        B0(0, string);
    }

    public final void a() {
        ArrayList<String> arrayList = this.C;
        if (arrayList != null) {
            arrayList.clear();
        }
        Button button = this.z;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button = null;
        }
        button.setSelected(false);
        Button button3 = this.x;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button3 = null;
        }
        button3.setSelected(false);
        Button button4 = this.y;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button4 = null;
        }
        button4.setSelected(false);
        Button button5 = this.w;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button5 = null;
        }
        button5.setSelected(false);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        if (zVar != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar.N;
            Intrinsics.checkNotNullExpressionValue(hVar, "getConfirmMyChoiceProperty(...)");
            String str = hVar.b;
            String strF = hVar.f();
            Button button6 = this.w;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button6 = null;
            }
            t0(str, strF, button6, zVar);
            String str2 = hVar.b;
            String strF2 = hVar.f();
            Button button7 = this.x;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button7 = null;
            }
            t0(str2, strF2, button7, zVar);
            String str3 = hVar.b;
            String strF3 = hVar.f();
            Button button8 = this.y;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button8 = null;
            }
            t0(str3, strF3, button8, zVar);
            String str4 = hVar.b;
            String strF4 = hVar.f();
            Button button9 = this.z;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button2 = button9;
            }
            t0(str4, strF4, button2, zVar);
        }
    }

    public final void a1() throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        androidx.fragment.app.r rVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.m mVar;
        OTVendorUtils oTVendorUtils = this.l;
        if (oTVendorUtils == null || (oTPublishersHeadlessSDK = this.b) == null) {
            return;
        }
        boolean z = this.k;
        HashMap map = this.j;
        androidx.fragment.app.r rVar2 = this.a;
        Button button = null;
        if (rVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            rVar = null;
        } else {
            rVar = rVar2;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0(oTVendorUtils, this, oTPublishersHeadlessSDK, z, map, rVar);
        this.m = g0Var;
        g0Var.a = oTVendorUtils;
        g0Var.k = this.O;
        g0Var.j0();
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.setAdapter(this.m);
        ImageButton imageButton = this.B;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = this.Q;
        imageButton.setVisibility((aVar == null || (mVar = aVar.A) == null) ? 0 : mVar.d);
        TextView textView = this.q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar2 = this.Q;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{aVar2 != null ? aVar2.i : null, aVar2 != null ? aVar2.j : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        Button button2 = this.A;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar3 = this.Q;
        button2.setText(aVar3 != null ? aVar3.k : null);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        if (zVar != null && (hVar = zVar.N) != null) {
            Button button3 = this.A;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            } else {
                button = button3;
            }
            Intrinsics.checkNotNull(hVar);
            com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button, hVar);
        }
        U0();
    }

    public final void h0(int i, @Nullable String str) {
        this.F = false;
        if (str == null) {
            str = "";
        }
        B0(i, str);
    }

    public final void j0(Button button, boolean z, String str, String str2) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        String str3;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        if (zVar != null && (hVar = zVar.N) != null && (str3 = hVar.d) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button, z, zVar2 != null ? zVar2.N : null, zVar2 != null ? zVar2.Q : null);
                return;
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.O;
        if (zVar3 != null) {
            t0(str, str2, button, zVar3);
        }
    }

    public final void k0(Fragment fragment) {
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        n0VarR.v(mi0.d.ot_vl_detail_container, fragment).i((String) null).k();
        fragment.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.w3
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                z3.R0(this.a, e0Var, aVar);
            }
        });
    }

    public final void m0(com.onetrust.otpublishers.headless.UI.UIProperty.z zVar, String str, String str2) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar.N;
        Intrinsics.checkNotNullExpressionValue(hVar, "getConfirmMyChoiceProperty(...)");
        String str3 = hVar.d;
        ImageButton imageButton = null;
        if (str3 == null || str3.length() == 0) {
            Button button = this.w;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button = null;
            }
            t0(str, str2, button, zVar);
            Button button2 = this.x;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button2 = null;
            }
            t0(str, str2, button2, zVar);
            Button button3 = this.y;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button3 = null;
            }
            t0(str, str2, button3, zVar);
            Button button4 = this.z;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button4 = null;
            }
            t0(str, str2, button4, zVar);
            ImageButton imageButton2 = this.B;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            } else {
                imageButton = imageButton2;
            }
            t0(str, str2, imageButton, zVar);
            return;
        }
        Button button5 = this.w;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button5 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button5, false, hVar, zVar.Q);
        Button button6 = this.x;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button6 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button6, false, hVar, zVar.Q);
        Button button7 = this.y;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button7 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button7, false, hVar, zVar.Q);
        Button button8 = this.z;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button8 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.h(false, button8, false, hVar, zVar.Q);
        ImageButton imageButton3 = this.B;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton3 = null;
        }
        ImageButton imageButton4 = this.B;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
        } else {
            imageButton = imageButton4;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.h(false, imageButton3, x0(imageButton), hVar, zVar.Q);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public final void onCreate(@Nullable Bundle bundle) {
        Unit unit;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        JSONObject jSONObject;
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.a = activity;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            dismiss();
        }
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(context);
        this.O = aVarA != null ? aVarA.k : null;
        Context context2 = this.a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        JSONObject jSONObjectC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c(context2);
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                    z2 = false;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
        String string2 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "{}");
        if (string2 == null || string2.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string2);
            } catch (Exception unused) {
                OTLogger.a("OTCMP", 6, "Error parsing Vendor json");
                jSONObject = new JSONObject();
            }
        }
        this.Q = jSONObjectC != null ? new com.onetrust.otpublishers.headless.cmp.c(22, context2).a(jSONObjectC, jSONObject, false) : null;
        this.f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.C = new ArrayList<>();
        this.D = "A_F";
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                z3.p0(this.a, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.u3
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return z3.z0(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.a;
        Button button = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = mi0.e.ot_vendor_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.tv_grp_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.e = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        View viewFindViewById = viewInflate.findViewById(mi0.d.tv_vl_main_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.tv_btn_vl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.ot_vl_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.tv_vl_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.q = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.tv_btn_vl_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.t = (Button) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(mi0.d.tv_btn_vl_accept);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.u = (Button) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(mi0.d.tv_btn_vl_reject);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.v = (Button) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(mi0.d.ot_vl_tv_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.B = (ImageButton) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_a_f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.w = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_g_l);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.x = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_m_r);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.y = (Button) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(mi0.d.ot_tv_alphabet_s_z);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.z = (Button) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(mi0.d.tv_iab_tab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.A = (Button) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(mi0.d.ot_vl_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.o = viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(mi0.d.ot_vl_tab_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.p = viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(mi0.d.ot_tv_vl_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.I = (Button) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(mi0.d.ot_tv_vl_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.H = (ImageButton) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.G = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(mi0.d.vl_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.K = viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(mi0.d.vl_accessibility_focus_bridge_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.M = viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(mi0.d.vl_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.L = viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(mi0.d.vl_list_filter_accessibility_focus_bridge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.N = viewFindViewById22;
        F0();
        com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = this.Q;
        if (aVar != null) {
            String str = aVar.a;
            aVar.r.getClass();
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
            if (zVar != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar.N;
                Intrinsics.checkNotNullExpressionValue(hVar, "getConfirmMyChoiceProperty(...)");
                String str2 = hVar.b;
                String strF = hVar.f();
                Button button2 = this.t;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                    button2 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar, button2);
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = zVar.L;
                Intrinsics.checkNotNullExpressionValue(hVar2, "getAcceptAllButtonProperty(...)");
                Button button3 = this.u;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar2, button3);
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = zVar.M;
                Intrinsics.checkNotNullExpressionValue(hVar3, "getRejectAllButtonProperty(...)");
                Button button4 = this.v;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                    button4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar3, button4);
                Button button5 = this.A;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    button5 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar, button5);
                m0(zVar, str2, strF);
                RelativeLayout relativeLayout = this.g;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlMainLyt");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
                LinearLayout linearLayout = this.h;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                    linearLayout = null;
                }
                linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
                View view = this.e;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    view = null;
                }
                view.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, zVar.Q.a));
                com.onetrust.otpublishers.headless.UI.UIProperty.i iVar = zVar.O;
                Intrinsics.checkNotNullExpressionValue(iVar, "getCloseButtonProperty(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
                String str3 = (zVar2 == null || (cVar = zVar2.A) == null) ? null : cVar.c;
                TextView textView = this.q;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView = null;
                }
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str3));
                View view2 = this.o;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                    view2 = null;
                }
                view2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str3));
                View view3 = this.p;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabButtonDivider");
                    view3 = null;
                }
                view3.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str3));
                ImageButton imageButton = this.H;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageButton, str3);
                ImageButton imageButton2 = this.H;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton2 = null;
                }
                imageButton2.setVisibility(iVar.h.c);
                TextView textView2 = this.G;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                    textView2 = null;
                }
                ImageButton imageButton3 = this.H;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton3 = null;
                }
                textView2.setVisibility(imageButton3.getVisibility());
                String strB = iVar.h.b();
                ImageButton imageButton4 = this.H;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton4 = null;
                }
                if (imageButton4.getVisibility() == 0 && strB != null && strB.length() != 0) {
                    ImageButton imageButton5 = this.H;
                    if (imageButton5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton5 = null;
                    }
                    imageButton5.setContentDescription(strB);
                    TextView textView3 = this.G;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                        textView3 = null;
                    }
                    textView3.setText(strB);
                }
                ImageView imageView = this.i;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageView, str3);
                ImageView imageView2 = this.i;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView2 = null;
                }
                imageView2.setVisibility(0);
                ImageView imageView3 = this.i;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView3 = null;
                }
                imageView3.setContentDescription(zVar.b0.b());
                TextView textView4 = this.G;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                    textView4 = null;
                }
                textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str3));
                String strE = iVar.i.e();
                if (!com.onetrust.otpublishers.headless.Internal.d.v(strE)) {
                    Button button6 = this.I;
                    if (button6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button6 = null;
                    }
                    button6.setText(strE);
                    Button button7 = this.I;
                    if (button7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button7 = null;
                    }
                    button7.setVisibility(0);
                    if (iVar.g) {
                        String strF2 = iVar.i.f();
                        Button button8 = this.I;
                        if (button8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        } else {
                            button = button8;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.j.c(button, strF2, str);
                    } else {
                        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4 = iVar.i;
                        Button button9 = this.I;
                        if (button9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        } else {
                            button = button9;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar4, button);
                    }
                }
            }
        }
        V0();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar5;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar6;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar7;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar8;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar8;
        Intrinsics.checkNotNullParameter(view, "v");
        String str = null;
        if (view.getId() == mi0.d.tv_btn_vl_confirm) {
            Button button = this.t;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar9 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, zVar9 != null ? zVar9.N : null);
        }
        if (view.getId() == mi0.d.tv_btn_vl_reject) {
            Button button2 = this.v;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar10 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button2, zVar10 != null ? zVar10.M : null);
        }
        if (view.getId() == mi0.d.tv_btn_vl_accept) {
            Button button3 = this.u;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar11 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button3, zVar11 != null ? zVar11.L : null);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_a_f && (zVar8 = this.O) != null && (hVar8 = zVar8.N) != null) {
            Button button4 = this.w;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button4 = null;
            }
            w0(z, button4, hVar8);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_g_l && (zVar7 = this.O) != null && (hVar7 = zVar7.N) != null) {
            Button button5 = this.x;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button5 = null;
            }
            w0(z, button5, hVar7);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_m_r && (zVar6 = this.O) != null && (hVar6 = zVar6.N) != null) {
            Button button6 = this.y;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button6 = null;
            }
            w0(z, button6, hVar6);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_s_z && (zVar5 = this.O) != null && (hVar5 = zVar5.N) != null) {
            Button button7 = this.z;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button7 = null;
            }
            w0(z, button7, hVar5);
        }
        if (view.getId() == mi0.d.tv_iab_tab && (zVar4 = this.O) != null && (hVar4 = zVar4.N) != null) {
            Button button8 = this.A;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button8 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button8, hVar4);
        }
        if (view.getId() == mi0.d.ot_vl_tv_filter && (zVar3 = this.O) != null && (hVar3 = zVar3.N) != null) {
            ImageButton imageButton = this.B;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton = null;
            }
            w0(z, imageButton, hVar3);
        }
        if (view.getId() == mi0.d.ot_vl_back && (zVar2 = this.O) != null && (hVar2 = zVar2.N) != null) {
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar12 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar2, imageView, (zVar12 == null || (cVar2 = zVar12.A) == null) ? null : cVar2.c);
        }
        if (view.getId() == mi0.d.ot_tv_vl_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar13 = this.O;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar9 = (zVar13 == null || (iVar2 = zVar13.O) == null) ? null : iVar2.i;
            if (zVar13 == null || (iVar = zVar13.O) == null || !iVar.g) {
                Button button9 = this.I;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button9 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button9, hVar9);
            } else if (hVar9 != null) {
                Button button10 = this.I;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button10 = null;
                }
                String strF = hVar9.f();
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar14 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, button10, hVar9, strF, zVar14 != null ? zVar14.a : null);
            }
        }
        if (view.getId() != mi0.d.ot_tv_vl_close || (zVar = this.O) == null || (hVar = zVar.N) == null) {
            return;
        }
        ImageButton imageButton2 = this.H;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar15 = this.O;
        if (zVar15 != null && (cVar = zVar15.A) != null) {
            str = cVar.c;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton2, str);
    }

    @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
    public final void onItemClick(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "vendorMode");
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        t2 t2Var = null;
        ImageView imageView = null;
        Button button = null;
        if (view.getId() == mi0.d.ot_vl_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            } else {
                imageView = imageView2;
            }
            imageView.setImportantForAccessibility(2);
            dismiss();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_vl_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            G0(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
            return true;
        }
        if ((view.getId() == mi0.d.tv_btn_vl_accept || view.getId() == mi0.d.tv_btn_vl_reject || view.getId() == mi0.d.tv_btn_vl_confirm) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            if (this.F) {
                if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
                    if (this.r == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                    }
                    n1 n1Var = this.r;
                    if (n1Var == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                        n1Var = null;
                    }
                    n1Var.A0();
                }
                if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
                    if (this.s == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                    }
                    t2 t2Var2 = this.s;
                    if (t2Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                    } else {
                        t2Var = t2Var2;
                    }
                    t2Var.a();
                }
            } else {
                if (StringsKt.equals(OTVendorListMode.IAB, this.E, true) && (g0Var = this.m) != null) {
                    g0Var.notifyDataSetChanged();
                }
                if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true) && (cVar = this.n) != null) {
                    cVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_vl_accept && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            G0(31, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_vl_reject && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            G0(32, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
            return true;
        }
        if (view.getId() == mi0.d.ot_vl_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Y0();
            return true;
        }
        if (view.getId() == mi0.d.ot_tv_vl_close_button && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, this.f);
            return true;
        }
        if (view.getId() == mi0.d.ot_tv_vl_close && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CLOSE, this.f);
            return true;
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_a_f && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button2 = this.w;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            s0("A_F", button2);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_g_l && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button3 = this.x;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button3 = null;
            }
            s0("G_L", button3);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_m_r && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button4 = this.y;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button4 = null;
            }
            s0("M_R", button4);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_s_z && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Button button5 = this.z;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            s0("S_Z", button);
        }
        if (view.getId() != mi0.d.tv_iab_tab || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        X0();
        return false;
    }

    public final void onStart() {
        Window window;
        String str;
        super/*androidx.fragment.app.l*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        if (zVar == null || (str = zVar.a) == null) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, com.onetrust.otpublishers.headless.UI.Helper.j.l(str)));
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String strD;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (com.onetrust.otpublishers.headless.accessibility.d.a(context) != null) {
            TextView textView = this.q;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                textView = null;
            }
            androidx.core.view.r0.o0(textView, true);
            Context context2 = this.a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            Intrinsics.checkNotNullParameter(context2, "context");
            Object systemService = context2.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
            boolean z = ((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
            String str2 = zVar != null ? zVar.q : null;
            String str3 = zVar != null ? zVar.x : null;
            if (str3 == null) {
                str3 = "Selected";
            } else {
                Intrinsics.checkNotNull(str3);
            }
            String str4 = str3;
            if (str2 != null) {
                Button button = this.w;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button = null;
                }
                Button button2 = this.w;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button2 = null;
                }
                boolean zIsFocused = button2.isFocused();
                Button button3 = this.w;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button3 = null;
                }
                button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str2, "A_F", z, zIsFocused, x0(button3), str4));
                Button button4 = this.x;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button4 = null;
                }
                Button button5 = this.x;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button5 = null;
                }
                boolean zIsFocused2 = button5.isFocused();
                Button button6 = this.x;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button6 = null;
                }
                button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str2, "G_L", z, zIsFocused2, x0(button6), str4));
                Button button7 = this.y;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button7 = null;
                }
                Button button8 = this.y;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button8 = null;
                }
                boolean zIsFocused3 = button8.isFocused();
                Button button9 = this.y;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button9 = null;
                }
                button7.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str2, "M_R", z, zIsFocused3, x0(button9), str4));
                Button button10 = this.z;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button10 = null;
                }
                Button button11 = this.z;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button11 = null;
                }
                boolean zIsFocused4 = button11.isFocused();
                Button button12 = this.z;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button12 = null;
                }
                button10.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str2, "S_Z", z, zIsFocused4, x0(button12), str4));
            }
            ImageButton imageButton = this.B;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
            if (zVar2 == null || (str = zVar2.t) == null) {
                strD = null;
            } else {
                Intrinsics.checkNotNull(str);
                ImageButton imageButton2 = this.B;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton2 = null;
                }
                boolean zIsFocused5 = imageButton2.isFocused();
                ImageButton imageButton3 = this.B;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton3 = null;
                }
                strD = com.onetrust.otpublishers.headless.accessibility.d.d(str, z, zIsFocused5, x0(imageButton3), str4);
            }
            imageButton.setContentDescription(strD);
            ImageButton imageButton4 = this.B;
            if (imageButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton4 = null;
            }
            ImageButton imageButton5 = this.B;
            if (imageButton5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton5 = null;
            }
            imageButton4.setSelected(x0(imageButton5));
            A0();
            Button button13 = this.u;
            if (button13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button13 = null;
            }
            button13.setAccessibilityDelegate(new x2(this));
            Button button14 = this.v;
            if (button14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button14 = null;
            }
            button14.setAccessibilityDelegate(new z2(this));
            Button button15 = this.t;
            if (button15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button15 = null;
            }
            button15.setAccessibilityDelegate(new b3(this));
            Button button16 = this.I;
            if (button16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button16 = null;
            }
            button16.setAccessibilityDelegate(new d3(this));
            ImageButton imageButton6 = this.H;
            if (imageButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                imageButton6 = null;
            }
            imageButton6.setAccessibilityDelegate(new f3(this));
            Button button17 = this.A;
            if (button17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button17 = null;
            }
            button17.setAccessibilityDelegate(new h3(this));
            Button button18 = this.w;
            if (button18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button18 = null;
            }
            button18.setAccessibilityDelegate(new j3(this));
            Button button19 = this.x;
            if (button19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button19 = null;
            }
            button19.setAccessibilityDelegate(new l2(this));
            Button button20 = this.y;
            if (button20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button20 = null;
            }
            button20.setAccessibilityDelegate(new m2(this));
            Button button21 = this.z;
            if (button21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button21 = null;
            }
            button21.setAccessibilityDelegate(new o2(this));
            ImageButton imageButton7 = this.B;
            if (imageButton7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton7 = null;
            }
            imageButton7.setAccessibilityDelegate(new s2(this));
            Context context3 = this.a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            Intrinsics.checkNotNullParameter(context3, "context");
            Object systemService2 = context3.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                Context context4 = this.a;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context4 = null;
                }
                Intrinsics.checkNotNullParameter(context4, "context");
                Object systemService3 = context4.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService3;
                if (!accessibilityManager.isEnabled()) {
                    accessibilityManager = null;
                }
                if (accessibilityManager == null) {
                    return;
                }
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(16384);
                StringBuilder sb = new StringBuilder();
                TextView textView2 = this.q;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView2 = null;
                }
                androidx.core.view.r0.o0(textView2, true);
                TextView textView3 = this.q;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView3 = null;
                }
                sb.append(textView3.getText());
                sb.append(". ");
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.O;
                sb.append(zVar3 != null ? zVar3.u : null);
                accessibilityEventObtain.setContentDescription(sb);
                accessibilityEventObtain.getText().add(sb);
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
        }
    }

    public final void s0(String str, Button button) {
        ArrayList<JSONObject> arrayListG0;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var;
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.D = str;
            ArrayList<String> arrayList = this.C;
            if (arrayList != null) {
                arrayList.add(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = zVar != null ? zVar.Q : null;
            j0(button, true, sVar != null ? sVar.e : null, sVar != null ? sVar.f : null);
        } else {
            ArrayList<String> arrayList2 = this.C;
            if (arrayList2 != null) {
                arrayList2.remove(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar2 != null ? zVar2.N : null;
            j0(button, false, hVar != null ? hVar.b : null, hVar != null ? hVar.f() : null);
            ArrayList<String> arrayList3 = this.C;
            if (arrayList3 != null) {
                if (arrayList3.isEmpty()) {
                    this.D = "A_F";
                } else if (!arrayList3.contains(this.D) && !arrayList3.isEmpty()) {
                    this.D = (String) CollectionsKt.last(arrayList3);
                }
            }
        }
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            ArrayList<String> arrayList4 = this.C;
            if (arrayList4 != null && (g0Var = this.m) != null) {
                Intrinsics.checkNotNullParameter(arrayList4, "alphabetBracket");
                g0Var.j = arrayList4;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var2 = this.m;
            arrayListG0 = g0Var2 != null ? g0Var2.j0() : null;
            if (arrayListG0 == null || !arrayListG0.isEmpty()) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var3 = this.m;
                if (g0Var3 != null) {
                    g0Var3.g = 0;
                }
                if (g0Var3 != null) {
                    g0Var3.notifyDataSetChanged();
                    return;
                }
                return;
            }
            u0(arrayListG0);
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var4 = this.m;
            if (g0Var4 != null) {
                g0Var4.g = 0;
            }
            if (g0Var4 != null) {
                g0Var4.notifyDataSetChanged();
            }
            B0(0, "0");
            return;
        }
        if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
            ArrayList<String> arrayList5 = this.C;
            if (arrayList5 != null && (cVar = this.n) != null) {
                Intrinsics.checkNotNullParameter(arrayList5, "alphabetBracket");
                cVar.h = arrayList5;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar2 = this.n;
            arrayListG0 = cVar2 != null ? cVar2.g0() : null;
            if (arrayListG0 == null || !arrayListG0.isEmpty()) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar3 = this.n;
                if (cVar3 != null) {
                    cVar3.e = 0;
                }
                if (cVar3 != null) {
                    cVar3.notifyDataSetChanged();
                    return;
                }
                return;
            }
            u0(arrayListG0);
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar4 = this.n;
            if (cVar4 != null) {
                cVar4.e = 0;
            }
            if (cVar4 != null) {
                cVar4.notifyDataSetChanged();
            }
            B0(0, "0");
        }
    }

    public final void t0(String str, String str2, View view, com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (x0(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = zVar.Q;
                str2 = sVar.f;
                view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, sVar.e));
            }
            androidx.core.widget.e.c((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str2)));
        }
    }

    public final void u0(ArrayList<JSONObject> arrayList) {
        com.onetrust.otpublishers.headless.UI.UIProperty.b bVarD;
        JSONObject jSONObject = new JSONObject();
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.a aVar = this.Q;
            jSONObject.put("name", (aVar == null || (bVarD = aVar.d()) == null) ? null : bVarD.f());
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            OTLogger.c("TvSDKListFilter", "JSONException : " + e);
        }
        arrayList.add(jSONObject);
    }

    public final void v0(@NotNull Map<String, String> map) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarS;
        Intrinsics.checkNotNullParameter(map, "updatedPurposes");
        HashMap map2 = (HashMap) map;
        boolean z = !map2.isEmpty();
        Intrinsics.checkNotNullParameter(map2, "purposeMap");
        this.k = z;
        this.j = map2;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
        ImageButton imageButton = null;
        if (zVar != null && (hVarS = zVar.s()) != null) {
            ImageButton imageButton2 = this.B;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton2 = null;
            }
            w0(false, imageButton2, hVarS);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var = this.m;
        if (g0Var != null) {
            g0Var.g0(!map2.isEmpty());
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var2 = this.m;
        if (g0Var2 != null) {
            g0Var2.f0(map2);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var3 = this.m;
        if (g0Var3 != null) {
            g0Var3.j0();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var4 = this.m;
        if (g0Var4 != null) {
            g0Var4.i0();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var5 = this.m;
        if (g0Var5 != null) {
            g0Var5.notifyDataSetChanged();
        }
        ImageButton imageButton3 = this.B;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton3 = null;
        }
        ImageButton imageButton4 = this.B;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
        } else {
            imageButton = imageButton4;
        }
        imageButton3.setSelected(x0(imageButton));
        try {
            U0();
        } catch (JSONException e) {
            OTLogger.g("TVVendorList", "error while setting first vendor detail,err " + e);
        }
    }

    public final void w0(boolean z, View view, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar3;
        Drawable background;
        String strD;
        String str;
        String strC;
        String str2;
        Context context = this.a;
        str = null;
        String str3 = null;
        str = null;
        String str4 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (com.onetrust.otpublishers.headless.accessibility.d.k(context)) {
            String str5 = "Selected";
            if (view instanceof Button) {
                Button button = (Button) view;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.O;
                if (zVar == null || (str2 = zVar.q) == null) {
                    z2 = z;
                    strC = null;
                } else {
                    String string = button.getText().toString();
                    boolean zX0 = x0(view);
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.O;
                    String str6 = zVar2 != null ? zVar2.x : null;
                    z2 = z;
                    strC = com.onetrust.otpublishers.headless.accessibility.d.c(str2, string, true, z2, zX0, str6 == null ? "Selected" : str6);
                }
                button.setContentDescription(strC);
            } else {
                z2 = z;
                if (view instanceof ImageButton) {
                    ImageButton imageButton = (ImageButton) view;
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = this.O;
                    if (zVar3 == null || (str = zVar3.t) == null) {
                        strD = null;
                    } else {
                        ImageButton imageButton2 = this.B;
                        if (imageButton2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                            imageButton2 = null;
                        }
                        boolean zX1 = x0(imageButton2);
                        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = this.O;
                        String str7 = zVar4 != null ? zVar4.x : null;
                        if (str7 != null) {
                            Intrinsics.checkNotNull(str7);
                            str5 = str7;
                        }
                        strD = com.onetrust.otpublishers.headless.accessibility.d.d(str, true, z2, zX1, str5);
                    }
                    imageButton.setContentDescription(strD);
                }
            }
        } else {
            z2 = z;
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d) && view != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar5 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.j.h(true, view, false, zVar5 != null ? zVar5.N : null, zVar5 != null ? zVar5.Q : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.i) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.j)) {
                return;
            }
            if (view != null && (background = view.getBackground()) != null) {
                background.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16711936, hVar.i));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    androidx.core.widget.e.c((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.j)));
                    return;
                }
                return;
            }
        }
        if (view != null) {
            if (!x0(view)) {
                if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.z zVar6 = this.O;
                    com.onetrust.otpublishers.headless.UI.Helper.j.h(false, view, false, zVar6 != null ? zVar6.N : null, zVar6 != null ? zVar6.Q : null);
                    return;
                }
                Drawable background2 = view.getBackground();
                if (background2 != null) {
                    background2.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16711936, hVar.b));
                }
                if (view instanceof Button) {
                    ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.f()));
                    return;
                } else {
                    if (view instanceof ImageButton) {
                        androidx.core.widget.e.c((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, hVar.f())));
                        return;
                    }
                    return;
                }
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar7 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.j.h(false, view, true, zVar7 != null ? zVar7.N : null, zVar7 != null ? zVar7.Q : null);
                return;
            }
            Drawable background3 = view.getBackground();
            if (background3 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar8 = this.O;
                background3.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16711936, (zVar8 == null || (sVar3 = zVar8.Q) == null) ? null : sVar3.e));
            }
            if (view instanceof Button) {
                Button button2 = (Button) view;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar9 = this.O;
                if (zVar9 != null && (sVar2 = zVar9.Q) != null) {
                    str3 = sVar2.f;
                }
                button2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str3));
                return;
            }
            if (view instanceof ImageButton) {
                ImageView imageView = (ImageView) view;
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar10 = this.O;
                if (zVar10 != null && (sVar = zVar10.Q) != null) {
                    str4 = sVar.f;
                }
                androidx.core.widget.e.c(imageView, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str4)));
            }
        }
    }

    public final boolean x0(View view) {
        if (view instanceof Button) {
            Button button = (Button) view;
            return y0(button, "A_F", "A") || y0(button, "G_L", "G") || y0(button, "M_R", "M") || y0(button, "S_Z", "S");
        }
        HashMap map = this.j;
        return map != null && (map.isEmpty() ^ true);
    }

    public final boolean y0(Button button, String str, String str2) {
        ArrayList<String> arrayList = this.C;
        return arrayList != null && arrayList.contains(str) && StringsKt.startsWith$default(button.getText().toString(), str2, false, 2, (Object) null);
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.c cVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g0 g0Var;
        if (i == 24) {
            if (StringsKt.equals(OTVendorListMode.IAB, this.E, true) && (g0Var = this.m) != null) {
                g0Var.notifyDataSetChanged();
            }
            if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true) && (cVar = this.n) != null) {
                cVar.notifyDataSetChanged();
            }
        }
        if (i == 22) {
            Button button = this.t;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button = null;
            }
            button.requestFocus();
        }
    }
}
