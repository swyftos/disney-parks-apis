package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.digital_key_core.utils.ErrorCodeUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00022\u00020\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/s0;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils$ItemListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class s0 extends BottomSheetDialogFragment implements View.OnKeyListener, OTVendorUtils.ItemListener, View.OnFocusChangeListener {
    public static final /* synthetic */ int Q = 0;
    public Button A;
    public ImageButton B;
    public ArrayList<String> C;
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
    public com.onetrust.otpublishers.headless.UI.UIProperty.u O;
    public com.onetrust.otpublishers.headless.UI.UIProperty.A P;
    public FragmentActivity a;
    public OTPublishersHeadlessSDK b;
    public I c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public RecyclerView e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f;
    public RelativeLayout g;
    public LinearLayout h;
    public ImageView i;
    public boolean k;
    public OTVendorUtils l;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k m;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a n;
    public View o;
    public View p;
    public TextView q;
    public a0 r;
    public ViewOnKeyListenerC0234k s;
    public Button t;
    public Button u;
    public Button v;
    public Button w;
    public Button x;
    public Button y;
    public Button z;
    public HashMap j = new HashMap();
    public String E = OTVendorListMode.IAB;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            s0 s0Var = s0.this;
            int i2 = s0.Q;
            ImageView imageView = s0Var.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView = null;
            }
            imageView.setImportantForAccessibility(2);
            s0Var.dismiss();
            return true;
        }
    }

    public final void a(com.onetrust.otpublishers.headless.UI.UIProperty.u uVar, String str, String str2) {
        C0202c c0202c = uVar.N;
        Intrinsics.checkNotNullExpressionValue(c0202c, "getConfirmMyChoiceProperty(...)");
        String str3 = c0202c.d;
        ImageButton imageButton = null;
        if (str3 == null || str3.length() == 0) {
            Button button = this.w;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button = null;
            }
            a(str, str2, button, uVar);
            Button button2 = this.x;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button2 = null;
            }
            a(str, str2, button2, uVar);
            Button button3 = this.y;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button3 = null;
            }
            a(str, str2, button3, uVar);
            Button button4 = this.z;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button4 = null;
            }
            a(str, str2, button4, uVar);
            ImageButton imageButton2 = this.B;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            } else {
                imageButton = imageButton2;
            }
            a(str, str2, imageButton, uVar);
            return;
        }
        Button button5 = this.w;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button5 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button5, false, c0202c, uVar.Q);
        Button button6 = this.x;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button6 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button6, false, c0202c, uVar.Q);
        Button button7 = this.y;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button7 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button7, false, c0202c, uVar.Q);
        Button button8 = this.z;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button8 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button8, false, c0202c, uVar.Q);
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) imageButton3, a(imageButton), c0202c, uVar.Q);
    }

    public final void c() {
        Context context = this.a;
        RecyclerView recyclerView = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            View view = this.K;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
                view = null;
            }
            view.setVisibility(0);
            View view2 = this.L;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.M;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.N;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
                view4 = null;
            }
            view4.setVisibility(0);
            Button button = this.t;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button, R.id.vl_accessibility_focus_bridge_right);
            Button button2 = this.u;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button2, R.id.vl_accessibility_focus_bridge_right);
            Button button3 = this.v;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button3, R.id.vl_accessibility_focus_bridge_right);
            Button button4 = this.A;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button4 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.k.a(button4, R.id.vl_accessibility_focus_bridge_right);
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
        View view5 = this.K;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
            view5 = null;
        }
        view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                s0.d(this.f$0, view6, z);
            }
        });
        View view6 = this.L;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
            view6 = null;
        }
        view6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view7, boolean z) {
                s0.a(this.f$0, view7, z);
            }
        });
        View view7 = this.M;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
            view7 = null;
        }
        view7.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda6
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view8, boolean z) {
                s0.b(this.f$0, view8, z);
            }
        });
        View view8 = this.N;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
            view8 = null;
        }
        view8.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda7
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view9, boolean z) {
                s0.c(this.f$0, view9, z);
            }
        });
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
        } else {
            recyclerView = recyclerView2;
        }
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.addOnScrollListener(new com.onetrust.otpublishers.headless.UI.Helper.j());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006a A[PHI: r4
  0x006a: PHI (r4v5 android.widget.Button) = (r4v3 android.widget.Button), (r4v6 android.widget.Button), (r4v8 android.widget.Button), (r4v10 android.widget.Button) binds: [B:35:0x0062, B:29:0x004f, B:23:0x003c, B:17:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    public final void e() {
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
            ViewCompat.setImportantForAccessibility(button2, 1);
            button2.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    s0.b(button2);
                }
            }, 300L);
        }
    }

    public final void f() {
        ViewOnKeyListenerC0234k viewOnKeyListenerC0234k;
        this.F = true;
        Button button = null;
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            a0 a0Var = this.r;
            if (a0Var != null) {
                if (a0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                    a0Var = null;
                }
                a0Var.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda10
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        s0.a(this.f$0, lifecycleOwner, event);
                    }
                });
            }
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true) && (viewOnKeyListenerC0234k = this.s) != null) {
            if (viewOnKeyListenerC0234k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                viewOnKeyListenerC0234k = null;
            }
            viewOnKeyListenerC0234k.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda11
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    s0.b(this.f$0, lifecycleOwner, event);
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

    public final void g() {
        ViewOnKeyListenerC0234k viewOnKeyListenerC0234k;
        this.F = true;
        Button button = null;
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            a0 a0Var = this.r;
            if (a0Var != null) {
                if (a0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                    a0Var = null;
                }
                a0Var.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda2
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        s0.c(this.f$0, lifecycleOwner, event);
                    }
                });
            }
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true) && (viewOnKeyListenerC0234k = this.s) != null) {
            if (viewOnKeyListenerC0234k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                viewOnKeyListenerC0234k = null;
            }
            viewOnKeyListenerC0234k.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda3
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    s0.d(this.f$0, lifecycleOwner, event);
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

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public final void h() throws JSONException {
        JSONObject vendorListUI;
        Button button = null;
        if (this.k) {
            OTVendorUtils oTVendorUtils = this.l;
            if (oTVendorUtils != null) {
                HashMap map = this.j;
                if (map == null) {
                    map = new HashMap();
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
                vendorListUI = oTVendorUtils.getVendorsByPurpose(map, oTPublishersHeadlessSDK != null ? oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB) : null);
            } else {
                vendorListUI = null;
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
            if (oTPublishersHeadlessSDK2 != null) {
                vendorListUI = oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.IAB);
            } else {
                vendorListUI = null;
            }
        }
        if (vendorListUI != null && vendorListUI.length() > 0) {
            String string = ((JSONArray) Objects.requireNonNull(vendorListUI.names())).getString(0);
            Intrinsics.checkNotNull(string);
            b(0, string);
        } else {
            Button button2 = this.w;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            } else {
                button = button2;
            }
            button.requestFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[Catch: JSONException -> 0x00b0, TryCatch #0 {JSONException -> 0x00b0, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x000b, B:8:0x0016, B:10:0x001a, B:11:0x0020, B:13:0x0026, B:15:0x002a, B:16:0x002e, B:21:0x003d, B:23:0x0043, B:24:0x0049, B:27:0x0056, B:29:0x005a, B:30:0x005e, B:32:0x0065, B:33:0x0069, B:41:0x0083, B:43:0x0087, B:45:0x008f, B:47:0x009f, B:48:0x00a2, B:50:0x00ac, B:34:0x006d, B:36:0x0071, B:37:0x0075, B:39:0x007c, B:40:0x0080, B:17:0x0032, B:19:0x0036, B:20:0x003a), top: B:55:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0036 A[Catch: JSONException -> 0x00b0, TryCatch #0 {JSONException -> 0x00b0, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x000b, B:8:0x0016, B:10:0x001a, B:11:0x0020, B:13:0x0026, B:15:0x002a, B:16:0x002e, B:21:0x003d, B:23:0x0043, B:24:0x0049, B:27:0x0056, B:29:0x005a, B:30:0x005e, B:32:0x0065, B:33:0x0069, B:41:0x0083, B:43:0x0087, B:45:0x008f, B:47:0x009f, B:48:0x00a2, B:50:0x00ac, B:34:0x006d, B:36:0x0071, B:37:0x0075, B:39:0x007c, B:40:0x0080, B:17:0x0032, B:19:0x0036, B:20:0x003a), top: B:55:0x0000 }] */
    public final void i() {
        View view;
        try {
            Button button = this.u;
            ImageView imageView = null;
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
            if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).m()) {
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
            imageView.setNextFocusUpId(R.id.ot_vl_back);
            if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
                n();
            }
            if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
                m();
            }
        } catch (JSONException e) {
            OTLogger.c("TVVendorList", "error while populating VL fields" + e.getMessage());
        }
    }

    public final void j() {
        final RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.scrollToPosition(this.J);
        recyclerView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                s0.a(recyclerView, this);
            }
        }, 500L);
    }

    public final void k() {
        try {
            Button button = null;
            if (StringsKt.equals(Intrinsics.areEqual(this.E, OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE, OTVendorListMode.GOOGLE, true)) {
                this.E = OTVendorListMode.IAB;
                a();
                n();
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
                if (uVar != null) {
                    C0202c c0202cF = uVar.f();
                    Intrinsics.checkNotNullExpressionValue(c0202cF, "getConfirmMyChoiceProperty(...)");
                    Button button2 = this.A;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    } else {
                        button = button2;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button, c0202cF);
                    a(uVar, c0202cF.a(), c0202cF.e());
                    return;
                }
                return;
            }
            if (StringsKt.equals(Intrinsics.areEqual(this.E, OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE, OTVendorListMode.IAB, true)) {
                this.E = OTVendorListMode.GOOGLE;
                a();
                m();
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
                if (uVar2 != null) {
                    C0202c c0202cF2 = uVar2.f();
                    Intrinsics.checkNotNullExpressionValue(c0202cF2, "getConfirmMyChoiceProperty(...)");
                    Button button3 = this.A;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    } else {
                        button = button3;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button, c0202cF2);
                    a(uVar2, c0202cF2.a(), c0202cF2.e());
                }
            }
        } catch (JSONException e) {
            OTLogger.c("TVVendorList", "onKey: error on setIABVendorData , " + e);
        }
    }

    public final void m() throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        C0202c c0202c;
        OTVendorUtils oTVendorUtils = this.l;
        if (oTVendorUtils == null || (oTPublishersHeadlessSDK = this.b) == null) {
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        Button button = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            fragmentActivity = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a(oTVendorUtils, this, oTPublishersHeadlessSDK, fragmentActivity);
        this.n = aVar;
        Intrinsics.checkNotNullParameter(oTVendorUtils, "otVendorUtils");
        aVar.a = oTVendorUtils;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.i = this.O;
        }
        if (aVar2 != null) {
            aVar2.b();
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
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2 = this.P;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{a2 != null ? a2.i : null, a2 != null ? a2.k : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        Button button2 = this.A;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.A a3 = this.P;
        button2.setText(a3 != null ? a3.j : null);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        if (uVar != null && (c0202c = uVar.N) != null) {
            Button button3 = this.A;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button3 = null;
            }
            Intrinsics.checkNotNull(c0202c);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button3, c0202c);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
        JSONObject vendorListUI = oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.GOOGLE) : null;
        if (vendorListUI != null && vendorListUI.length() > 0) {
            String string = ((JSONArray) Objects.requireNonNull(vendorListUI.names())).getString(0);
            Intrinsics.checkNotNull(string);
            b(0, string);
        } else {
            Button button4 = this.A;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            } else {
                button = button4;
            }
            button.requestFocus();
        }
    }

    public final void n() throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        FragmentActivity fragmentActivity;
        C0202c c0202c;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.B b;
        OTVendorUtils oTVendorUtils = this.l;
        if (oTVendorUtils == null || (oTPublishersHeadlessSDK = this.b) == null) {
            return;
        }
        boolean z = this.k;
        HashMap map = this.j;
        FragmentActivity fragmentActivity2 = this.a;
        Button button = null;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            fragmentActivity = null;
        } else {
            fragmentActivity = fragmentActivity2;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2 = this.P;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k(oTVendorUtils, this, oTPublishersHeadlessSDK, z, map, fragmentActivity, (a2 == null || (b = a2.u) == null) ? null : b.k);
        this.m = kVar;
        kVar.a = oTVendorUtils;
        kVar.l = this.O;
        kVar.c();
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
        com.onetrust.otpublishers.headless.UI.UIProperty.A a3 = this.P;
        imageButton.setVisibility((a3 == null || (hVar = a3.A) == null) ? 0 : hVar.d);
        TextView textView = this.q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.UI.UIProperty.A a4 = this.P;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{a4 != null ? a4.i : null, a4 != null ? a4.j : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        Button button2 = this.A;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.A a5 = this.P;
        button2.setText(a5 != null ? a5.k : null);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        if (uVar != null && (c0202c = uVar.N) != null) {
            Button button3 = this.A;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            } else {
                button = button3;
            }
            Intrinsics.checkNotNull(c0202c);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button, c0202c);
        }
        h();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    public final void onCreate(Bundle bundle) {
        Unit unit;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        JSONObject jSONObject;
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        FragmentActivity activity = getActivity();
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(context);
        this.O = aVarA != null ? aVarA.k : null;
        Context context2 = this.a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        JSONObject jSONObjectB = com.onetrust.otpublishers.headless.cmp.ui.tv.d.b(context2);
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
        boolean z2 = true;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                    z2 = false;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
                z2 = false;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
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
        this.P = jSONObjectB != null ? new com.onetrust.otpublishers.headless.cmp.c(22, context2).a(jSONObjectB, jSONObject, false) : null;
        this.f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.C = new ArrayList<>();
        this.D = "A_F";
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                s0.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return s0.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03d4 A[PHI: r1
  0x03d4: PHI (r1v44 android.view.View) = (r1v36 android.view.View), (r1v40 android.view.View), (r1v42 android.view.View), (r1v52 android.view.View) binds: [B:164:0x0409, B:161:0x0401, B:151:0x03e7, B:141:0x03cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:163:0x0407  */
    /* JADX WARN: Code duplicated, block: B:165:0x040b  */
    /* JADX WARN: Code duplicated, block: B:191:0x046c  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        View view2;
        LinearLayout linearLayout;
        Button button;
        Button button2;
        Button button3;
        View view3;
        Button button4;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = R.layout.ot_vendor_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_grp_list);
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
        View viewFindViewById = viewInflate.findViewById(R.id.tv_vl_main_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tv_btn_vl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ot_vl_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_vl_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.q = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.tv_btn_vl_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.t = (Button) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.tv_btn_vl_accept);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.u = (Button) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.tv_btn_vl_reject);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.v = (Button) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.ot_vl_tv_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.B = (ImageButton) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ot_tv_alphabet_a_f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.w = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.ot_tv_alphabet_g_l);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.x = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.ot_tv_alphabet_m_r);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.y = (Button) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.ot_tv_alphabet_s_z);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.z = (Button) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.tv_iab_tab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.A = (Button) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.ot_vl_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.o = viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.ot_vl_tab_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.p = viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.ot_tv_vl_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.I = (Button) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.ot_tv_vl_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.H = (ImageButton) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.G = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R.id.vl_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.K = viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R.id.vl_accessibility_focus_bridge_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.M = viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R.id.vl_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.L = viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R.id.vl_list_filter_accessibility_focus_bridge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.N = viewFindViewById22;
        ImageButton imageButton = this.B;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(imageButton, R.id.ot_vl_tv_filter);
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.a(imageView, R.id.ot_vl_back);
        ImageButton imageButton2 = this.H;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton2 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(imageButton2, R.id.ot_tv_vl_close);
        Button button5 = this.A;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
            button5 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(button5, R.id.tv_iab_tab);
        c();
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2 = this.P;
        if (a2 != null) {
            String str = a2.a;
            a2.r.getClass();
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
            if (uVar != null) {
                C0202c c0202c = uVar.N;
                Intrinsics.checkNotNullExpressionValue(c0202c, "getConfirmMyChoiceProperty(...)");
                String str2 = c0202c.b;
                String strE = c0202c.e();
                Button button6 = this.t;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                    button6 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, button6);
                C0202c c0202c2 = uVar.L;
                Intrinsics.checkNotNullExpressionValue(c0202c2, "getAcceptAllButtonProperty(...)");
                Button button7 = this.u;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                    button7 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c2, button7);
                C0202c c0202c3 = uVar.M;
                Intrinsics.checkNotNullExpressionValue(c0202c3, "getRejectAllButtonProperty(...)");
                Button button8 = this.v;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                    button8 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c3, button8);
                Button button9 = this.A;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    button9 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, button9);
                a(uVar, str2, strE);
                RelativeLayout relativeLayout = this.g;
                if (relativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlMainLyt");
                    relativeLayout = null;
                }
                relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
                LinearLayout linearLayout2 = this.h;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                    linearLayout2 = null;
                }
                linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
                View view4 = this.e;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
                    view4 = null;
                }
                view4.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, uVar.Q.a));
                C0203d c0203d = uVar.O;
                Intrinsics.checkNotNullExpressionValue(c0203d, "getCloseButtonProperty(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
                String str3 = (uVar2 == null || (c = uVar2.A) == null) ? null : c.c;
                TextView textView = this.q;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView = null;
                }
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                View view5 = this.o;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                    view5 = null;
                }
                view5.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                View view6 = this.p;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabButtonDivider");
                    view6 = null;
                }
                view6.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                ImageButton imageButton3 = this.H;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton3, str3);
                ImageButton imageButton4 = this.H;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton4 = null;
                }
                imageButton4.setVisibility(c0203d.h.c);
                TextView textView2 = this.G;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                    textView2 = null;
                }
                ImageButton imageButton5 = this.H;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton5 = null;
                }
                textView2.setVisibility(imageButton5.getVisibility());
                String strB = c0203d.h.b();
                ImageButton imageButton6 = this.H;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton6 = null;
                }
                if (imageButton6.getVisibility() == 0 && strB != null && strB.length() != 0) {
                    ImageButton imageButton7 = this.H;
                    if (imageButton7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton7 = null;
                    }
                    imageButton7.setContentDescription(strB);
                    TextView textView3 = this.G;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                        textView3 = null;
                    }
                    textView3.setText(strB);
                }
                ImageView imageView2 = this.i;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView2 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, imageView2, str3);
                ImageView imageView3 = this.i;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView3 = null;
                }
                imageView3.setVisibility(0);
                ImageView imageView4 = this.i;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView4 = null;
                }
                imageView4.setContentDescription(uVar.b0.b());
                TextView textView4 = this.G;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                    textView4 = null;
                }
                textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                String strD = c0203d.i.d();
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strD)) {
                    Button button10 = this.I;
                    if (button10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button10 = null;
                    }
                    button10.setText(strD);
                    Button button11 = this.I;
                    if (button11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button11 = null;
                    }
                    button11.setVisibility(0);
                    if (c0203d.g) {
                        String strE2 = c0203d.i.e();
                        Button button12 = this.I;
                        if (button12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button12 = null;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.i.a(button12, strE2, str);
                    } else {
                        C0202c c0202c4 = c0203d.i;
                        Button button13 = this.I;
                        if (button13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button13 = null;
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c4, button13);
                    }
                }
                TextView textView5 = this.q;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView5 = null;
                }
                textView5.setVisibility(0);
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                Object systemService = contextRequireContext.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                if (!accessibilityManager.isEnabled()) {
                    accessibilityManager = null;
                }
                boolean z = accessibilityManager != null;
                ImageButton imageButton8 = this.H;
                if (imageButton8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton8 = null;
                }
                if (imageButton8.getVisibility() == 0) {
                    view = this.H;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        view2 = null;
                    } else {
                        view2 = view;
                    }
                } else {
                    Button button14 = this.I;
                    if (button14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button14 = null;
                    }
                    if (button14.getVisibility() == 0) {
                        view = this.I;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            view2 = null;
                        } else {
                            view2 = view;
                        }
                    } else if (z) {
                        TextView textView6 = this.q;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                            textView6 = null;
                        }
                        if (textView6 == null || textView6.getVisibility() != 0) {
                            view = this.H;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                                view2 = null;
                            } else {
                                view2 = view;
                            }
                        } else {
                            view = this.q;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                                view2 = null;
                            } else {
                                view2 = view;
                            }
                        }
                    } else {
                        view = this.H;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                            view2 = null;
                        } else {
                            view2 = view;
                        }
                    }
                }
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                LinearLayout linearLayout3 = this.h;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                    linearLayout = null;
                } else {
                    linearLayout = linearLayout3;
                }
                Button button15 = this.t;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                    button = null;
                } else {
                    button = button15;
                }
                Button button16 = this.u;
                if (button16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                    button2 = null;
                } else {
                    button2 = button16;
                }
                Button button17 = this.v;
                if (button17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                    button3 = null;
                } else {
                    button3 = button17;
                }
                View view7 = this.o;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                    view3 = null;
                } else {
                    view3 = view7;
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.O;
                Resources resources = getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                Button button18 = this.A;
                if (button18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                    button4 = null;
                } else {
                    button4 = button18;
                }
                com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout, button, button2, button3, view2, view3, uVar3, resources, button4);
            }
        }
        i();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        C0202c c0202c;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        C0203d c0203d;
        C0203d c0203d2;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2;
        C0202c c0202c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3;
        C0202c c0202c3;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4;
        C0202c c0202c4;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5;
        C0202c c0202c5;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6;
        C0202c c0202c6;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7;
        C0202c c0202c7;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar8;
        C0202c c0202c8;
        Intrinsics.checkNotNullParameter(view, "v");
        String str = null;
        if (view.getId() == R.id.tv_btn_vl_confirm) {
            Button button = this.t;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar9 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, uVar9 != null ? uVar9.N : null);
        }
        if (view.getId() == R.id.tv_btn_vl_reject) {
            Button button2 = this.v;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar10 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, uVar10 != null ? uVar10.M : null);
        }
        if (view.getId() == R.id.tv_btn_vl_accept) {
            Button button3 = this.u;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar11 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button3, uVar11 != null ? uVar11.L : null);
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f && (uVar8 = this.O) != null && (c0202c8 = uVar8.N) != null) {
            Button button4 = this.w;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button4 = null;
            }
            a(z, button4, c0202c8);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l && (uVar7 = this.O) != null && (c0202c7 = uVar7.N) != null) {
            Button button5 = this.x;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button5 = null;
            }
            a(z, button5, c0202c7);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r && (uVar6 = this.O) != null && (c0202c6 = uVar6.N) != null) {
            Button button6 = this.y;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button6 = null;
            }
            a(z, button6, c0202c6);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z && (uVar5 = this.O) != null && (c0202c5 = uVar5.N) != null) {
            Button button7 = this.z;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button7 = null;
            }
            a(z, button7, c0202c5);
        }
        if (view.getId() == R.id.tv_iab_tab && (uVar4 = this.O) != null && (c0202c4 = uVar4.N) != null) {
            Button button8 = this.A;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button8 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button8, c0202c4);
        }
        if (view.getId() == R.id.ot_vl_tv_filter && (uVar3 = this.O) != null && (c0202c3 = uVar3.N) != null) {
            ImageButton imageButton = this.B;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton = null;
            }
            a(z, imageButton, c0202c3);
        }
        if (view.getId() == R.id.ot_vl_back && (uVar2 = this.O) != null && (c0202c2 = uVar2.N) != null) {
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar12 = this.O;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c2, imageView, (uVar12 == null || (c2 = uVar12.A) == null) ? null : c2.c);
        }
        if (view.getId() == R.id.ot_tv_vl_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar13 = this.O;
            C0202c c0202c9 = (uVar13 == null || (c0203d2 = uVar13.O) == null) ? null : c0203d2.i;
            if (uVar13 == null || (c0203d = uVar13.O) == null || !c0203d.g) {
                Button button9 = this.I;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button9 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button9, c0202c9);
            } else if (c0202c9 != null) {
                Button button10 = this.I;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button10 = null;
                }
                String strE = c0202c9.e();
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar14 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, button10, c0202c9, strE, uVar14 != null ? uVar14.a : null);
            }
        }
        if (view.getId() != R.id.ot_tv_vl_close || (uVar = this.O) == null || (c0202c = uVar.N) == null) {
            return;
        }
        ImageButton imageButton2 = this.H;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar15 = this.O;
        if (uVar15 != null && (c = uVar15.A) != null) {
            str = c.c;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton2, str);
    }

    @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
    public final void onItemClick(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "vendorMode");
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        ViewOnKeyListenerC0234k viewOnKeyListenerC0234k = null;
        ImageView imageView = null;
        Button button = null;
        if (view.getId() == R.id.ot_vl_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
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
        if (view.getId() == R.id.tv_btn_vl_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            c(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
            return true;
        }
        if ((view.getId() == R.id.tv_btn_vl_accept || view.getId() == R.id.tv_btn_vl_reject || view.getId() == R.id.tv_btn_vl_confirm) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            if (this.F) {
                if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
                    if (this.r == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                    }
                    a0 a0Var = this.r;
                    if (a0Var == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                        a0Var = null;
                    }
                    a0Var.e();
                }
                if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
                    if (this.s == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                    }
                    ViewOnKeyListenerC0234k viewOnKeyListenerC0234k2 = this.s;
                    if (viewOnKeyListenerC0234k2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                    } else {
                        viewOnKeyListenerC0234k = viewOnKeyListenerC0234k2;
                    }
                    viewOnKeyListenerC0234k.a();
                }
            } else {
                if (StringsKt.equals(OTVendorListMode.IAB, this.E, true) && (kVar = this.m) != null) {
                    kVar.notifyDataSetChanged();
                }
                if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true) && (aVar = this.n) != null) {
                    aVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == R.id.tv_btn_vl_accept && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            c(31, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
            return true;
        }
        if (view.getId() == R.id.tv_btn_vl_reject && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            c(32, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
            return true;
        }
        if (view.getId() == R.id.ot_vl_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            l();
            return true;
        }
        if (view.getId() == R.id.ot_tv_vl_close_button && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, this.f);
            return true;
        }
        if (view.getId() == R.id.ot_tv_vl_close && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CLOSE, this.f);
            return true;
        }
        if (view.getId() == R.id.ot_tv_alphabet_a_f && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button2 = this.w;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            a("A_F", button2);
        }
        if (view.getId() == R.id.ot_tv_alphabet_g_l && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button3 = this.x;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button3 = null;
            }
            a("G_L", button3);
        }
        if (view.getId() == R.id.ot_tv_alphabet_m_r && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button4 = this.y;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button4 = null;
            }
            a("M_R", button4);
        }
        if (view.getId() == R.id.ot_tv_alphabet_s_z && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            Button button5 = this.z;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            a("S_Z", button);
        }
        if (view.getId() != R.id.tv_iab_tab || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        k();
        return false;
    }

    public final void onStart() {
        Window window;
        String str;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        if (uVar == null || (str = uVar.a) == null) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, com.onetrust.otpublishers.headless.UI.Helper.i.b(str)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String strA;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, context);
        Context context2 = this.a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.a(context2) != null) {
            TextView textView = this.q;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                textView = null;
            }
            ViewCompat.setAccessibilityHeading(textView, true);
            Context context3 = this.a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            Intrinsics.checkNotNullParameter(context3, "context");
            Object systemService = context3.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
            boolean z = ((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
            String str2 = uVar != null ? uVar.q : null;
            String str3 = uVar != null ? uVar.x : null;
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
                button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "A_F", z, zIsFocused, a(button3), str4));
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
                button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "G_L", z, zIsFocused2, a(button6), str4));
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
                button7.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "M_R", z, zIsFocused3, a(button9), str4));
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
                button10.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "S_Z", z, zIsFocused4, a(button12), str4));
            }
            ImageButton imageButton = this.B;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
            if (uVar2 == null || (str = uVar2.t) == null) {
                strA = null;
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
                strA = com.onetrust.otpublishers.headless.accessibility.a.a(str, z, zIsFocused5, a(imageButton3), str4);
            }
            imageButton.setContentDescription(strA);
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
            imageButton4.setSelected(a(imageButton5));
            b();
            Button button13 = this.u;
            if (button13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button13 = null;
            }
            button13.setAccessibilityDelegate(new l0(this));
            Button button14 = this.v;
            if (button14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button14 = null;
            }
            button14.setAccessibilityDelegate(new m0(this));
            Button button15 = this.t;
            if (button15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button15 = null;
            }
            button15.setAccessibilityDelegate(new n0(this));
            Button button16 = this.I;
            if (button16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button16 = null;
            }
            button16.setAccessibilityDelegate(new o0(this));
            ImageButton imageButton6 = this.H;
            if (imageButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                imageButton6 = null;
            }
            imageButton6.setAccessibilityDelegate(new p0(this));
            Button button17 = this.A;
            if (button17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonTab");
                button17 = null;
            }
            button17.setAccessibilityDelegate(new q0(this));
            Button button18 = this.w;
            if (button18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button18 = null;
            }
            button18.setAccessibilityDelegate(new r0(this));
            Button button19 = this.x;
            if (button19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button19 = null;
            }
            button19.setAccessibilityDelegate(new h0(this));
            Button button20 = this.y;
            if (button20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button20 = null;
            }
            button20.setAccessibilityDelegate(new i0(this));
            Button button21 = this.z;
            if (button21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button21 = null;
            }
            button21.setAccessibilityDelegate(new j0(this));
            ImageButton imageButton7 = this.B;
            if (imageButton7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton7 = null;
            }
            imageButton7.setAccessibilityDelegate(new k0(this));
            Context context4 = this.a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            Intrinsics.checkNotNullParameter(context4, "context");
            Object systemService2 = context4.getSystemService("uimode");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
            if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                Context context5 = this.a;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context5 = null;
                }
                Intrinsics.checkNotNullParameter(context5, "context");
                Object systemService3 = context5.getSystemService("accessibility");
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
                ViewCompat.setAccessibilityHeading(textView2, true);
                TextView textView3 = this.q;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView3 = null;
                }
                StringBuilder sbAppend = sb.append(textView3.getText()).append(". ");
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.O;
                sbAppend.append(uVar3 != null ? uVar3.u : null);
                accessibilityEventObtain.setContentDescription(sb);
                accessibilityEventObtain.getText().add(sb);
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
            }
        }
    }

    public static final void b(s0 s0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from RV item section.");
            int i = s0Var.J;
            s0Var.F = true;
            s0Var.g();
        }
    }

    public static final void d(s0 s0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            s0Var.j();
        }
    }

    public final void l() {
        HashMap map = this.j;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(this, "listener");
        g0 g0Var = new g0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        g0Var.setArguments(bundle);
        Intrinsics.checkNotNullParameter(this, "actionListener");
        g0Var.c = this;
        g0Var.e = map;
        g0.j = this.P;
        g0.k = this.O;
        g0Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public static final void d(s0 s0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            ViewOnKeyListenerC0234k viewOnKeyListenerC0234k = s0Var.s;
            if (viewOnKeyListenerC0234k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                viewOnKeyListenerC0234k = null;
            }
            viewOnKeyListenerC0234k.b();
        }
    }

    public static final void b(s0 s0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            ViewOnKeyListenerC0234k viewOnKeyListenerC0234k = s0Var.s;
            if (viewOnKeyListenerC0234k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                viewOnKeyListenerC0234k = null;
            }
            viewOnKeyListenerC0234k.a();
        }
    }

    public final void d() {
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

    public static final void b(View view) {
        Intrinsics.checkNotNullParameter(view, "$finalTarget");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void b(int i, String str) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        this.J = i;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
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
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = a0.J;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(str, "vendorId");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK4, "otPublishersHeadlessSDK");
                a0 a0Var = new a0();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                a0Var.setArguments(bundle);
                a0Var.y = this;
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK4, "otPublishersHeadlessSDK");
                a0Var.w = oTPublishersHeadlessSDK4;
                Intrinsics.checkNotNullParameter(str, "vendorId");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = a0Var.w;
                a0Var.x = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorDetails(Integer.parseInt(str)) : null;
                a0Var.B = aVar;
                this.r = a0Var;
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
                if (uVar2 != null) {
                    Intrinsics.checkNotNullParameter(uVar2, "<set-?>");
                    a0.J = uVar2;
                }
                a0 a0Var2 = this.r;
                if (a0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                } else {
                    fragment = a0Var2;
                }
                a(fragment);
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
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = ViewOnKeyListenerC0234k.r;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(str, "vendorId");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK7, "otPublishersHeadlessSDK");
                ViewOnKeyListenerC0234k viewOnKeyListenerC0234k = new ViewOnKeyListenerC0234k();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                viewOnKeyListenerC0234k.setArguments(bundle2);
                viewOnKeyListenerC0234k.k = this;
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK7, "otPublishersHeadlessSDK");
                viewOnKeyListenerC0234k.i = oTPublishersHeadlessSDK7;
                Intrinsics.checkNotNullParameter(str, "vendorId");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK8 = viewOnKeyListenerC0234k.i;
                viewOnKeyListenerC0234k.j = oTPublishersHeadlessSDK8 != null ? oTPublishersHeadlessSDK8.getVendorDetails(OTVendorListMode.GOOGLE, str) : null;
                viewOnKeyListenerC0234k.l = aVar2;
                this.s = viewOnKeyListenerC0234k;
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = this.O;
                if (uVar4 != null) {
                    Intrinsics.checkNotNullParameter(uVar4, "<set-?>");
                    ViewOnKeyListenerC0234k.r = uVar4;
                }
                ViewOnKeyListenerC0234k viewOnKeyListenerC0234k2 = this.s;
                if (viewOnKeyListenerC0234k2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                } else {
                    fragment = viewOnKeyListenerC0234k2;
                }
                a(fragment);
            }
        }
    }

    public static final void e(s0 s0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            Button button = s0Var.v;
            Button button2 = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button = null;
            }
            button.clearFocus();
            Button button3 = s0Var.u;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button3 = null;
            }
            button3.clearFocus();
            Button button4 = s0Var.t;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            } else {
                button2 = button4;
            }
            button2.clearFocus();
        }
    }

    public static final void a(s0 s0Var, DialogInterface dialogInterface) {
        com.onetrust.otpublishers.headless.UI.UIProperty.v vVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) s0Var.getActivity(), "OT_VENDOR_LISTonCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(s0Var.requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.UI.UIProperty.A a2 = s0Var.P;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{(a2 == null || (vVar = a2.y) == null || (c = vVar.a) == null) ? null : c.e, a2 != null ? a2.j : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        bottomSheetDialog.setTitle(str);
    }

    public static final boolean a(s0 s0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        ImageView imageView = s0Var.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setImportantForAccessibility(2);
        s0Var.dismiss();
        return true;
    }

    public static final void a(s0 s0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from Button section.");
            int i = s0Var.J;
            s0Var.F = true;
            s0Var.g();
        }
    }

    public final void a(String str, String str2, View view, com.onetrust.otpublishers.headless.UI.UIProperty.u uVar) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (a(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = uVar.Q;
                str2 = nVar.f;
                view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, nVar.e));
            }
            ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2)));
        }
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
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        if (uVar != null) {
            C0202c c0202c = uVar.N;
            Intrinsics.checkNotNullExpressionValue(c0202c, "getConfirmMyChoiceProperty(...)");
            String str = c0202c.b;
            String strE = c0202c.e();
            Button button6 = this.w;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button6 = null;
            }
            a(str, strE, button6, uVar);
            String str2 = c0202c.b;
            String strE2 = c0202c.e();
            Button button7 = this.x;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button7 = null;
            }
            a(str2, strE2, button7, uVar);
            String str3 = c0202c.b;
            String strE3 = c0202c.e();
            Button button8 = this.y;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button8 = null;
            }
            a(str3, strE3, button8, uVar);
            String str4 = c0202c.b;
            String strE4 = c0202c.e();
            Button button9 = this.z;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button2 = button9;
            }
            a(str4, strE4, button2, uVar);
        }
    }

    public final void a(String str, Button button) {
        ArrayList<JSONObject> arrayListB;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            ArrayList<String> arrayList = this.C;
            if (arrayList != null) {
                arrayList.remove(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
            C0202c c0202c = uVar != null ? uVar.N : null;
            a(button, false, c0202c != null ? c0202c.b : null, c0202c != null ? c0202c.e() : null);
            ArrayList<String> arrayList2 = this.C;
            if (arrayList2 != null) {
                if (arrayList2.isEmpty()) {
                    this.D = "A_F";
                } else if (!arrayList2.contains(this.D) && !arrayList2.isEmpty()) {
                    this.D = (String) CollectionsKt.last(arrayList2);
                }
            }
        } else {
            this.D = str;
            ArrayList<String> arrayList3 = this.C;
            if (arrayList3 != null) {
                arrayList3.add(str);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
            com.onetrust.otpublishers.headless.UI.UIProperty.n nVar = uVar2 != null ? uVar2.Q : null;
            a(button, true, nVar != null ? nVar.e : null, nVar != null ? nVar.f : null);
        }
        if (StringsKt.equals(OTVendorListMode.IAB, this.E, true)) {
            ArrayList<String> arrayList4 = this.C;
            if (arrayList4 != null && (kVar = this.m) != null) {
                Intrinsics.checkNotNullParameter(arrayList4, "alphabetBracket");
                kVar.k = arrayList4;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar2 = this.m;
            arrayListB = kVar2 != null ? kVar2.c() : null;
            if (arrayListB != null && arrayListB.isEmpty()) {
                a(arrayListB);
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar3 = this.m;
                if (kVar3 != null) {
                    kVar3.h = 0;
                }
                if (kVar3 != null) {
                    kVar3.notifyDataSetChanged();
                }
                b(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                return;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar4 = this.m;
            if (kVar4 != null) {
                kVar4.h = 0;
            }
            if (kVar4 != null) {
                kVar4.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true)) {
            ArrayList<String> arrayList5 = this.C;
            if (arrayList5 != null && (aVar = this.n) != null) {
                Intrinsics.checkNotNullParameter(arrayList5, "alphabetBracket");
                aVar.h = arrayList5;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar2 = this.n;
            arrayListB = aVar2 != null ? aVar2.b() : null;
            if (arrayListB != null && arrayListB.isEmpty()) {
                a(arrayListB);
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar3 = this.n;
                if (aVar3 != null) {
                    aVar3.e = 0;
                }
                if (aVar3 != null) {
                    aVar3.notifyDataSetChanged();
                }
                b(0, EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                return;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar4 = this.n;
            if (aVar4 != null) {
                aVar4.e = 0;
            }
            if (aVar4 != null) {
                aVar4.notifyDataSetChanged();
            }
        }
    }

    public static final void c(s0 s0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item in filter section.");
            s0Var.e();
        }
    }

    public final void c(int i, String str) {
        I i2 = this.c;
        if (i2 != null) {
            i2.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, str, this.f);
        }
    }

    public static final void c(s0 s0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            a0 a0Var = s0Var.r;
            if (a0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                a0Var = null;
            }
            a0Var.f();
        }
    }

    public final void a(ArrayList<JSONObject> arrayList) {
        com.onetrust.otpublishers.headless.UI.UIProperty.B bD;
        JSONObject jSONObject = new JSONObject();
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.A a2 = this.P;
            jSONObject.put("name", (a2 == null || (bD = a2.d()) == null) ? null : bD.f());
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            OTLogger.a("TvSDKListFilter", "JSONException : " + e);
        }
        arrayList.add(jSONObject);
    }

    public final void a(Button button, boolean z, String str, String str2) {
        C0202c c0202c;
        String str3;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        if (uVar != null && (c0202c = uVar.N) != null && (str3 = c0202c.d) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, (View) button, z, uVar2 != null ? uVar2.N : null, uVar2 != null ? uVar2.Q : null);
                return;
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.O;
        if (uVar3 != null) {
            a(str, str2, button, uVar3);
        }
    }

    public final void a(int i, String str) {
        this.F = false;
        if (str == null) {
            str = "";
        }
        b(i, str);
    }

    public static final void a(s0 s0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            a0 a0Var = s0Var.r;
            if (a0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                a0Var = null;
            }
            a0Var.e();
        }
    }

    public final void a(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.ot_vl_detail_container, fragment).addToBackStack((String) null).commit();
        fragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda1
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                s0.e(this.f$0, lifecycleOwner, event);
            }
        });
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        if (i == 24) {
            if (StringsKt.equals(OTVendorListMode.IAB, this.E, true) && (kVar = this.m) != null) {
                kVar.notifyDataSetChanged();
            }
            if (StringsKt.equals(OTVendorListMode.GOOGLE, this.E, true) && (aVar = this.n) != null) {
                aVar.notifyDataSetChanged();
            }
        }
        if (i == 22) {
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
        }
    }

    public final void a(Map<String, String> map) {
        C0202c c0202cF;
        Intrinsics.checkNotNullParameter(map, "updatedPurposes");
        HashMap map2 = (HashMap) map;
        boolean z = !map2.isEmpty();
        Intrinsics.checkNotNullParameter(map2, "purposeMap");
        this.k = z;
        this.j = map2;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        ImageButton imageButton = null;
        if (uVar != null && (c0202cF = uVar.f()) != null) {
            ImageButton imageButton2 = this.B;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton2 = null;
            }
            a(false, (View) imageButton2, c0202cF);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = this.m;
        if (kVar != null) {
            kVar.a(!map2.isEmpty());
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar2 = this.m;
        if (kVar2 != null) {
            kVar2.a(map2);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar3 = this.m;
        if (kVar3 != null) {
            kVar3.c();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar4 = this.m;
        if (kVar4 != null) {
            kVar4.b();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar5 = this.m;
        if (kVar5 != null) {
            kVar5.notifyDataSetChanged();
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
        imageButton3.setSelected(a(imageButton));
        try {
            h();
        } catch (JSONException e) {
            OTLogger.c("TVVendorList", "error while setting first vendor detail,err " + e);
        }
    }

    public final void b() {
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVar;
        ImageView imageView = this.i;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.s0$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                s0.a(this.f$0);
            }
        });
        ImageView imageView3 = this.i;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
        imageView3.setContentDescription((uVar == null || (jVar = uVar.b0) == null) ? null : jVar.b());
        ImageView imageView4 = this.i;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setAccessibilityDelegate(new a());
    }

    public final void a(boolean z, View view, C0202c c0202c) {
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.n nVar3;
        Drawable background;
        String strA;
        String str;
        String strA2;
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
        if (com.onetrust.otpublishers.headless.accessibility.a.b(context)) {
            String str5 = "Selected";
            if (view instanceof Button) {
                Button button = (Button) view;
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = this.O;
                if (uVar == null || (str2 = uVar.q) == null) {
                    z2 = z;
                    strA2 = null;
                } else {
                    String string = button.getText().toString();
                    boolean zA = a(view);
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = this.O;
                    String str6 = uVar2 != null ? uVar2.x : null;
                    z2 = z;
                    strA2 = com.onetrust.otpublishers.headless.accessibility.a.a(str2, string, true, z2, zA, str6 == null ? "Selected" : str6);
                }
                button.setContentDescription(strA2);
            } else {
                z2 = z;
                if (view instanceof ImageButton) {
                    ImageButton imageButton = (ImageButton) view;
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = this.O;
                    if (uVar3 == null || (str = uVar3.t) == null) {
                        strA = null;
                    } else {
                        ImageButton imageButton2 = this.B;
                        if (imageButton2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                            imageButton2 = null;
                        }
                        boolean zA2 = a(imageButton2);
                        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar4 = this.O;
                        String str7 = uVar4 != null ? uVar4.x : null;
                        if (str7 != null) {
                            Intrinsics.checkNotNull(str7);
                            str5 = str7;
                        }
                        strA = com.onetrust.otpublishers.headless.accessibility.a.a(str, true, z2, zA2, str5);
                    }
                    imageButton.setContentDescription(strA);
                }
            }
        } else {
            z2 = z;
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d) && view != null) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar5 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(true, view, false, uVar5 != null ? uVar5.N : null, uVar5 != null ? uVar5.Q : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.i) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.j)) {
                return;
            }
            if (view != null && (background = view.getBackground()) != null) {
                background.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, c0202c.i));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.j)));
                    return;
                }
                return;
            }
        }
        if (view != null) {
            if (a(view)) {
                if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar6 = this.O;
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, true, uVar6 != null ? uVar6.N : null, uVar6 != null ? uVar6.Q : null);
                    return;
                }
                Drawable background2 = view.getBackground();
                if (background2 != null) {
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar7 = this.O;
                    background2.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, (uVar7 == null || (nVar3 = uVar7.Q) == null) ? null : nVar3.e));
                }
                if (view instanceof Button) {
                    Button button2 = (Button) view;
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar8 = this.O;
                    if (uVar8 != null && (nVar2 = uVar8.Q) != null) {
                        str3 = nVar2.f;
                    }
                    button2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                    return;
                }
                if (view instanceof ImageButton) {
                    ImageView imageView = (ImageView) view;
                    com.onetrust.otpublishers.headless.UI.UIProperty.u uVar9 = this.O;
                    if (uVar9 != null && (nVar = uVar9.Q) != null) {
                        str4 = nVar.f;
                    }
                    ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str4)));
                    return;
                }
                return;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0202c.d)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar10 = this.O;
                com.onetrust.otpublishers.headless.UI.Helper.i.a(false, view, false, uVar10 != null ? uVar10.N : null, uVar10 != null ? uVar10.Q : null);
                return;
            }
            Drawable background3 = view.getBackground();
            if (background3 != null) {
                background3.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, c0202c.b));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.e()));
            } else if (view instanceof ImageButton) {
                ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0202c.e())));
            }
        }
    }

    public static final void a(RecyclerView recyclerView, s0 s0Var) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "$list");
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(s0Var.J)) == null) {
            return;
        }
        viewFindViewByPosition.requestFocus();
        viewFindViewByPosition.sendAccessibilityEvent(8);
    }

    public static final void a(s0 s0Var) {
        Intrinsics.checkNotNullParameter(s0Var, "this$0");
        ImageView imageView = s0Var.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setImportantForAccessibility(1);
    }

    public final boolean a(View view) {
        if (!(view instanceof Button)) {
            HashMap map = this.j;
            return map != null && (map.isEmpty() ^ true);
        }
        Button button = (Button) view;
        return a(button, "A_F", "A") || a(button, "G_L", ErrorCodeUtils.ERROR_CODE_G) || a(button, "M_R", "M") || a(button, "S_Z", "S");
    }

    public final boolean a(Button button, String str, String str2) {
        ArrayList<String> arrayList = this.C;
        return arrayList != null && arrayList.contains(str) && StringsKt.startsWith$default(button.getText().toString(), str2, false, 2, (Object) null);
    }
}
