package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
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
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/H;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVSDKListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVSDKListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1852:1\n1#2:1853\n*E\n"})
public final class H extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u V;
    public static boolean W;
    public static com.onetrust.otpublishers.headless.cmp.ui.datamodels.f X;
    public OTConfiguration B;
    public boolean C;
    public View D;
    public TextView E;
    public ImageButton F;
    public Button G;
    public View H;
    public View I;
    public View J;
    public View K;
    public View L;
    public View M;
    public LinearLayout N;
    public View O;
    public FrameLayout P;
    public int Q;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w R;
    public AccessibilityManager S;
    public FragmentActivity a;
    public B b;
    public RecyclerView c;
    public RelativeLayout d;
    public LinearLayout e;
    public ImageButton f;
    public ImageView g;
    public RelativeLayout h;
    public View i;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f k;
    public TextView l;
    public F m;
    public Button n;
    public Button o;
    public Button p;
    public Button q;
    public Button r;
    public Button s;
    public Button t;
    public ImageButton u;
    public ArrayList<String> v;
    public String w;
    public OTPublishersHeadlessSDK x;
    public com.onetrust.otpublishers.headless.Internal.Event.a y;
    public boolean z;
    public ArrayList<String> j = new ArrayList<>();
    public a A = a.OTHER;
    public final com.onetrust.otpublishers.headless.accessibility.a T = new com.onetrust.otpublishers.headless.accessibility.a();
    public final AccessibilityManager.AccessibilityStateChangeListener U = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda8
        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public final void onAccessibilityStateChanged(boolean z) {
            H.a(this.f$0, z);
        }
    };

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$a[], still in use, count: 1, list:
  (r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$a[]) from 0x001a: INVOKE (r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$a[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        BUTTONS,
        OTHER;

        static {
            EnumEntriesKt.enumEntries(aVarArr);
        }

        public a() {
            super(str, i);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    public static final class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i == 16) {
                H.this.dismiss();
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public static final class c {
        public c() {
        }

        public final Integer a() {
            return H.this.d();
        }
    }

    public static final void a(final H h, final boolean z) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        View view = h.i;
        if (view != null) {
            view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    H.b(this.f$0, z);
                }
            });
        }
    }

    public static final void b(H h, boolean z) {
        FragmentActivity activity;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(h, "this$0");
        if (!h.isAdded() || (activity = h.getActivity()) == null || activity.isFinishing() || (activity2 = h.getActivity()) == null || activity2.isDestroyed()) {
            return;
        }
        h.a(z);
    }

    public static final void d(H h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        if (z) {
            h.c();
        }
    }

    public final void f() {
        LinearLayout linearLayout;
        H h;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        LinearLayout linearLayout2;
        TextView textView = this.l;
        ImageButton imageButton = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = this.R;
        textView.setText(wVar != null ? wVar.f : null);
        ImageView imageView = this.g;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ImageButton imageButton2 = this.f;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton2 = null;
            }
            if (imageButton2.getVisibility() == 8) {
                layoutParams2.removeRule(17);
                layoutParams2.removeRule(8);
                layoutParams2.removeRule(6);
                layoutParams2.removeRule(10);
                layoutParams2.removeRule(20);
                layoutParams2.addRule(13, -1);
                layoutParams2.topMargin = 0;
                ImageView imageView2 = this.g;
                if (imageView2 != null) {
                    imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            } else {
                layoutParams2.removeRule(20);
                layoutParams2.removeRule(8);
                layoutParams2.removeRule(10);
                layoutParams2.removeRule(13);
                layoutParams2.addRule(17, R$id.ot_sdk_back);
                layoutParams2.addRule(15);
                layoutParams2.addRule(14);
                layoutParams2.topMargin = 0;
                ImageView imageView3 = this.g;
                if (imageView3 != null) {
                    imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            }
            ImageView imageView4 = this.g;
            if (imageView4 != null) {
                imageView4.setLayoutParams(layoutParams2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.ot_margin_small);
        ImageView imageView5 = this.g;
        if (imageView5 == null || imageView5.getVisibility() != 0) {
            RelativeLayout relativeLayout = this.h;
            ViewGroup.LayoutParams layoutParams3 = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.weight = 0.0f;
                layoutParams4.width = -2;
                RelativeLayout relativeLayout2 = this.h;
                if (relativeLayout2 != null) {
                    relativeLayout2.setLayoutParams(layoutParams4);
                }
            }
            TextView textView2 = this.l;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                textView2 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = textView2.getLayoutParams();
            LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.weight = 77.0f;
                layoutParams6.setMarginStart((int) (10 * getResources().getDisplayMetrics().density));
                layoutParams6.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_margin_small));
                TextView textView3 = this.l;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView3 = null;
                }
                textView3.setLayoutParams(layoutParams6);
            }
        } else {
            ImageView imageView6 = this.g;
            if (imageView6 != null) {
                imageView6.setNextFocusDownId(R$id.ot_tv_alphabet_a_f_sdk);
            }
            RelativeLayout relativeLayout3 = this.h;
            ViewGroup.LayoutParams layoutParams7 = relativeLayout3 != null ? relativeLayout3.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.weight = 26.0f;
                RelativeLayout relativeLayout4 = this.h;
                if (relativeLayout4 != null) {
                    relativeLayout4.setLayoutParams(layoutParams8);
                }
            }
            TextView textView4 = this.l;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                textView4 = null;
            }
            ViewGroup.LayoutParams layoutParams9 = textView4.getLayoutParams();
            LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 != null) {
                layoutParams10.weight = 50.0f;
                layoutParams10.setMarginStart(0);
                layoutParams10.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_medium));
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary);
                TextView textView5 = this.l;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView5 = null;
                }
                textView5.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize, 0);
                TextView textView6 = this.l;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView6 = null;
                }
                textView6.setLayoutParams(layoutParams10);
            }
        }
        TextView textView7 = this.l;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView7 = null;
        }
        CharSequence text = textView7.getText();
        if (com.onetrust.otpublishers.headless.Internal.d.a(text != null ? text.toString() : null)) {
            TextView textView8 = this.l;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                textView8 = null;
            }
            textView8.setVisibility(8);
            TextView textView9 = this.l;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                textView9 = null;
            }
            textView9.setText("");
            RelativeLayout relativeLayout5 = this.h;
            ViewGroup.LayoutParams layoutParams11 = relativeLayout5 != null ? relativeLayout5.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
            if (layoutParams12 != null) {
                layoutParams12.weight = 77.0f;
                layoutParams12.width = 0;
                RelativeLayout relativeLayout6 = this.h;
                if (relativeLayout6 != null) {
                    relativeLayout6.setLayoutParams(layoutParams12);
                }
            }
            View view = this.i;
            View childAt = (view == null || (linearLayout = (LinearLayout) view.findViewById(R$id.ot_tv_sdk_navigation_layer)) == null) ? null : linearLayout.getChildAt(2);
            RelativeLayout relativeLayout7 = childAt instanceof RelativeLayout ? (RelativeLayout) childAt : null;
            if (relativeLayout7 != null) {
                ViewGroup.LayoutParams layoutParams13 = relativeLayout7.getLayoutParams();
                LinearLayout.LayoutParams layoutParams14 = layoutParams13 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams13 : null;
                if (layoutParams14 != null) {
                    layoutParams14.weight = 23.0f;
                    relativeLayout7.setLayoutParams(layoutParams14);
                }
            }
        } else {
            TextView textView10 = this.l;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                textView10 = null;
            }
            textView10.setVisibility(0);
            ImageView imageView7 = this.g;
            if (imageView7 == null || imageView7.getVisibility() != 0) {
                RelativeLayout relativeLayout8 = this.h;
                ViewGroup.LayoutParams layoutParams15 = relativeLayout8 != null ? relativeLayout8.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams16 = layoutParams15 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams15 : null;
                if (layoutParams16 != null) {
                    layoutParams16.weight = 0.0f;
                    layoutParams16.width = -2;
                    RelativeLayout relativeLayout9 = this.h;
                    if (relativeLayout9 != null) {
                        relativeLayout9.setLayoutParams(layoutParams16);
                    }
                }
                TextView textView11 = this.l;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView11 = null;
                }
                ViewGroup.LayoutParams layoutParams17 = textView11.getLayoutParams();
                LinearLayout.LayoutParams layoutParams18 = layoutParams17 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams17 : null;
                if (layoutParams18 != null) {
                    layoutParams18.weight = 75.0f;
                    TextView textView12 = this.l;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                        textView12 = null;
                    }
                    textView12.setLayoutParams(layoutParams18);
                }
                View view2 = this.i;
                View childAt2 = (view2 == null || (linearLayout2 = (LinearLayout) view2.findViewById(R$id.ot_tv_sdk_navigation_layer)) == null) ? null : linearLayout2.getChildAt(2);
                RelativeLayout relativeLayout10 = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
                if (relativeLayout10 != null) {
                    ViewGroup.LayoutParams layoutParams19 = relativeLayout10.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams20 = layoutParams19 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams19 : null;
                    if (layoutParams20 != null) {
                        layoutParams20.weight = 25.0f;
                        relativeLayout10.setLayoutParams(layoutParams20);
                    }
                }
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.ot_tv_icon_padding);
                ImageButton imageButton3 = this.F;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    imageButton3 = null;
                }
                imageButton3.setPaddingRelative(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
            }
        }
        ImageButton imageButton4 = this.f;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton4 = null;
        }
        imageButton4.setNextFocusUpId(R$id.ot_sdk_back);
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null || (uVar = V) == null) {
            h = this;
            fVar = null;
        } else {
            h = this;
            fVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f(fragmentActivity, h, this.j, uVar, this.C);
        }
        h.k = fVar;
        if (fVar != null) {
            fVar.j = h.new c();
        }
        ArrayList<JSONObject> arrayListB = fVar != null ? fVar.b() : null;
        RecyclerView recyclerView = h.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        recyclerView.setAdapter(h.k);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar2 = h.R;
        if (wVar2 == null || (hVar = wVar2.t) == null || 8 != hVar.d) {
            ImageButton imageButton5 = h.u;
            if (imageButton5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            } else {
                imageButton = imageButton5;
            }
            imageButton.setVisibility(0);
        } else {
            ImageButton imageButton6 = h.u;
            if (imageButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            } else {
                imageButton = imageButton6;
            }
            imageButton.setVisibility(8);
        }
        if (arrayListB == null || arrayListB.isEmpty()) {
            return;
        }
        h.a(arrayListB.get(0));
    }

    public final void g() {
        this.A = a.OTHER;
        RecyclerView recyclerView = this.c;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        recyclerView.scrollToPosition(this.Q);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
        } else {
            view = view2;
        }
        view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                H.b(this.f$0);
            }
        }, 500L);
    }

    public final void h() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = G.p;
        ArrayList<String> arrayList = this.j;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(this, "listener");
        G g = new G();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        g.setArguments(bundle);
        if (arrayList != null) {
            g.e = arrayList;
        }
        if (arrayList != null) {
            G.r = arrayList;
        }
        Intrinsics.checkNotNullParameter(this, "actionListener");
        g.c = this;
        G.p = V;
        G.q = this.R;
        g.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void i() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            this.T.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.d(fragmentActivity)) {
                View view = this.I;
                Button button = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
                    view = null;
                }
                view.setVisibility(0);
                View view2 = this.J;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
                    view2 = null;
                }
                view2.setVisibility(0);
                View view3 = this.K;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
                    view3 = null;
                }
                view3.setVisibility(0);
                View view4 = this.L;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
                    view4 = null;
                }
                view4.setVisibility(0);
                if (!this.C) {
                    Button button2 = this.n;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                        button2 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button2, R$id.sdk_list_accessibility_focus_bridge_right);
                    Button button3 = this.o;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                        button3 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button3, R$id.sdk_list_accessibility_focus_bridge_right);
                    Button button4 = this.p;
                    if (button4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    } else {
                        button = button4;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button, R$id.sdk_list_accessibility_focus_bridge_right);
                    return;
                }
                View view5 = this.M;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downFocusRedirectorViewFromRVItems");
                    view5 = null;
                }
                view5.setVisibility(0);
                Button button5 = this.o;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                    button5 = null;
                }
                button5.setNextFocusUpId(R$id.sdk_list_accessibility_focus_bridge_right);
                Button button6 = this.p;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    button6 = null;
                }
                button6.setNextFocusUpId(R$id.sdk_list_accessibility_focus_bridge_right);
                Button button7 = this.n;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                } else {
                    button = button7;
                }
                button.setNextFocusUpId(R$id.sdk_list_accessibility_focus_bridge_right);
            }
        }
    }

    public final void j() {
        ArrayList<String> arrayListA;
        ArrayList<String> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            FragmentActivity fragmentActivity = this.a;
            Intrinsics.checkNotNull(fragmentActivity);
            arrayListA = com.onetrust.otpublishers.headless.cmp.h.a(fragmentActivity);
        } else {
            arrayListA = this.j;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.x;
        if (oTPublishersHeadlessSDK != null) {
            com.onetrust.otpublishers.headless.Internal.Helper.l lVar = new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext());
            if (arrayListA == null || arrayListA.isEmpty()) {
                return;
            }
            for (String str : arrayListA) {
                JSONArray jSONArrayB = lVar.b(str);
                int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(str);
                int length = jSONArrayB.length();
                if (length == 1) {
                    int consentStatusForSDKId = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArrayB.optString(0));
                    if (purposeConsentLocal != consentStatusForSDKId) {
                        oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId == 1, true);
                    }
                } else {
                    for (int i = 1; i < length; i++) {
                        int consentStatusForSDKId2 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArrayB.optString(i - 1));
                        int consentStatusForSDKId3 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArrayB.optString(i));
                        if (consentStatusForSDKId2 != consentStatusForSDKId3) {
                            break;
                        }
                        if (i == length - 1) {
                            oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId3 == 1, true);
                        }
                    }
                }
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.a = getActivity();
        this.v = new ArrayList<>();
        this.w = "A_F";
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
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

    /* JADX WARN: Code duplicated, block: B:21:0x009d  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:278:0x058d A[PHI: r2
  0x058d: PHI (r2v119 android.view.View) = (r2v111 android.view.View), (r2v115 android.view.View), (r2v117 android.view.View), (r2v163 android.view.View) binds: [B:297:0x05c0, B:294:0x05b8, B:285:0x05a0, B:275:0x0585] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:296:0x05be  */
    /* JADX WARN: Code duplicated, block: B:298:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f6  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        JSONObject jSONObject;
        String str;
        boolean zB;
        View view;
        View view2;
        LinearLayout linearLayout;
        Button button;
        Button button2;
        Button button3;
        View view3;
        int id;
        ImageButton imageButton;
        Button button4;
        Button button5;
        Button button6;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        C0150c c0150c;
        C0150c c0150c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return layoutInflater.inflate(R$layout.ot_sdk_list_tvfragment, viewGroup, false);
        }
        int i = R$layout.ot_sdk_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c((Context) fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        JSONObject jSONObjectB = com.onetrust.otpublishers.headless.cmp.ui.tv.d.b(fragmentActivity);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVarA = jSONObjectB != null ? new com.onetrust.otpublishers.headless.cmp.d(22, fragmentActivity).a(jSONObjectB) : null;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                z = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            gVar = null;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("vendorListUIData");
        int i2 = Intrinsics.areEqual((jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL)) == null) ? null : Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("showFilterIcon")), Boolean.FALSE) ? 8 : 0;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVar = wVarA != null ? wVarA.t : null;
        if (hVar != null) {
            hVar.d = i2;
        }
        this.R = wVarA;
        this.i = viewInflate;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.tv_sdk_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.c = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        View viewFindViewById = viewInflate.findViewById(R$id.tv_sdk_main_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_btn_sdk_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.ot_sdk_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (ImageButton) viewFindViewById3;
        this.g = (ImageView) viewInflate.findViewById(R$id.ot_tv_sdk_logo);
        this.h = (RelativeLayout) viewInflate.findViewById(R$id.ot_sdk_back_button_container);
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_sdk_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.l = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_btn_sdk_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.n = (Button) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.tv_btn_sdk_accept);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.o = (Button) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.tv_btn_sdk_reject);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.p = (Button) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.ot_sdk_tv_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.u = (ImageButton) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.ot_tv_alphabet_a_f_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.q = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.ot_tv_alphabet_g_l_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.r = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.ot_tv_alphabet_m_r_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.s = (Button) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.ot_tv_alphabet_s_z_sdk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.t = (Button) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.ot_sdk_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.H = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.ot_tv_sdk_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.G = (Button) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.ot_tv_sdk_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.F = (ImageButton) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.E = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R$id.sdk_list_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.I = viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R$id.sdk_list_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.J = viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R$id.sdk_list_accessibility_focus_bridge_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.K = viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R$id.sdk_list_filter_accessibility_focus_bridge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.L = viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R$id.sdk_list_accessibility_focus_bridge_down);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.M = viewFindViewById21;
        this.N = (LinearLayout) viewInflate.findViewById(R$id.tv_btn_sdk_layout_bottom);
        this.O = viewInflate.findViewById(R$id.sdk_list_button_layout_bottom_divider);
        this.P = (FrameLayout) viewInflate.findViewById(R$id.ot_sdk_detail_container);
        ImageButton imageButton2 = this.u;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton2, R$id.ot_sdk_tv_filter);
        ImageButton imageButton3 = this.f;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton3, R$id.ot_sdk_back);
        ImageButton imageButton4 = this.F;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton4 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton4, R$id.ot_tv_sdk_close);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
        if (Intrinsics.areEqual(uVar != null ? uVar.c0 : null, "bottom")) {
            this.C = true;
        }
        b();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = this.R;
        String str2 = wVar != null ? wVar.a : null;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
        if (uVar2 == null || (c3 = uVar2.y) == null || (str = c3.c) == null) {
            str = "#696969";
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = "#696969";
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = V;
        if (uVar3 != null) {
            C0150c c0150c3 = uVar3.L;
            Intrinsics.checkNotNullExpressionValue(c0150c3, "getConfirmMyChoiceProperty(...)");
            String str3 = c0150c3.b;
            String str4 = c0150c3.c;
            Button button7 = this.n;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button7 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c3, button7);
            C0150c c0150c4 = uVar3.J;
            Intrinsics.checkNotNullExpressionValue(c0150c4, "getAcceptAllButtonProperty(...)");
            Button button8 = this.o;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button8 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c4, button8);
            C0150c c0150c5 = uVar3.K;
            Intrinsics.checkNotNullExpressionValue(c0150c5, "getRejectAllButtonProperty(...)");
            Button button9 = this.p;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button9 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c5, button9);
            C0150c c0150c6 = uVar3.L;
            Intrinsics.checkNotNullExpressionValue(c0150c6, "getConfirmMyChoiceProperty(...)");
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar2 = uVar3.O;
            Intrinsics.checkNotNullExpressionValue(nVar2, "getMenuProperty(...)");
            String str5 = c0150c6.d;
            if (str5 == null || str5.length() == 0) {
                Button button10 = this.q;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button10 = null;
                }
                a(str3, str4, button10, uVar3);
                Button button11 = this.r;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button11 = null;
                }
                a(str3, str4, button11, uVar3);
                Button button12 = this.s;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button12 = null;
                }
                a(str3, str4, button12, uVar3);
                Button button13 = this.t;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button13 = null;
                }
                a(str3, str4, button13, uVar3);
                ImageButton imageButton5 = this.u;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton5 = null;
                }
                a(str3, str4, imageButton5, uVar3);
            } else {
                Button button14 = this.q;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button14 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button14, false, c0150c6, nVar2);
                Button button15 = this.r;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button15 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button15, false, c0150c6, nVar2);
                Button button16 = this.s;
                if (button16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button16 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button16, false, c0150c6, nVar2);
                Button button17 = this.t;
                if (button17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button17 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button17, false, c0150c6, nVar2);
                ImageButton imageButton6 = this.u;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton6 = null;
                }
                ImageButton imageButton7 = this.u;
                if (imageButton7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton7 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) imageButton6, a(imageButton7), c0150c6, nVar2);
            }
            ImageButton imageButton8 = this.f;
            if (imageButton8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton8 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c3, (ImageView) imageButton8, str);
            ImageButton imageButton9 = this.F;
            if (imageButton9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton9 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c3, (ImageView) imageButton9, str);
            Unit unit = Unit.INSTANCE;
        }
        ImageButton imageButton10 = this.f;
        if (imageButton10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton10 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = V;
        imageButton10.setContentDescription((uVar4 == null || (jVar = uVar4.Z) == null) ? null : jVar.b());
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkMainLyt");
            relativeLayout = null;
        }
        relativeLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str2));
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
            linearLayout2 = null;
        }
        linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str2));
        View view4 = this.c;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            view4 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = V;
        view4.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, (uVar5 == null || (nVar = uVar5.O) == null) ? null : nVar.a));
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView = null;
        }
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        View view5 = this.H;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
            view5 = null;
        }
        view5.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = V;
        C0151d c0151d = uVar6 != null ? uVar6.M : null;
        ImageButton imageButton11 = this.F;
        if (imageButton11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton11 = null;
        }
        imageButton11.setVisibility(c0151d != null ? c0151d.h.c : 8);
        TextView textView2 = this.E;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
            textView2 = null;
        }
        ImageButton imageButton12 = this.F;
        if (imageButton12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton12 = null;
        }
        textView2.setVisibility(imageButton12.getVisibility());
        String strB = c0151d != null ? c0151d.h.b() : null;
        ImageButton imageButton13 = this.F;
        if (imageButton13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton13 = null;
        }
        if (imageButton13.getVisibility() == 0 && strB != null && strB.length() != 0) {
            ImageButton imageButton14 = this.F;
            if (imageButton14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton14 = null;
            }
            imageButton14.setContentDescription(strB);
            TextView textView3 = this.E;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
                textView3 = null;
            }
            textView3.setText(strB);
        }
        TextView textView4 = this.E;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIconLabel");
            textView4 = null;
        }
        textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        a(V);
        String str6 = (c0151d == null || (c0150c2 = c0151d.i) == null) ? null : c0150c2.g;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
            Button button18 = this.G;
            if (button18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button18 = null;
            }
            button18.setText(str6);
            Button button19 = this.G;
            if (button19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button19 = null;
            }
            button19.setVisibility(0);
            if (c0151d != null && c0151d.g) {
                C0150c c0150c7 = c0151d.i;
                String str7 = c0150c7 != null ? c0150c7.c : null;
                Button button20 = this.G;
                if (button20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button20 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button20, str7, str2);
                Button button21 = this.G;
                if (button21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button21 = null;
                }
                button21.setGravity(8388613);
            } else if (c0151d != null && (c0150c = c0151d.i) != null) {
                Button button22 = this.G;
                if (button22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button22 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c, button22);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        TextView textView5 = this.l;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
            textView5 = null;
        }
        textView5.setVisibility(0);
        FragmentActivity fragmentActivity2 = this.a;
        if (fragmentActivity2 != null) {
            this.T.getClass();
            zB = com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity2);
        } else {
            zB = false;
        }
        ImageButton imageButton15 = this.F;
        if (imageButton15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton15 = null;
        }
        if (imageButton15.getVisibility() == 0) {
            view = this.F;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                view2 = null;
            } else {
                view2 = view;
            }
        } else {
            Button button23 = this.G;
            if (button23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button23 = null;
            }
            if (button23.getVisibility() == 0) {
                view = this.G;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    view2 = null;
                } else {
                    view2 = view;
                }
            } else if (zB) {
                TextView textView6 = this.l;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                    textView6 = null;
                }
                if (textView6.getVisibility() == 0) {
                    view = this.l;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                        view2 = null;
                    } else {
                        view2 = view;
                    }
                } else {
                    view = this.F;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                        view2 = null;
                    } else {
                        view2 = view;
                    }
                }
            } else {
                view = this.F;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    view2 = null;
                } else {
                    view2 = view;
                }
            }
        }
        if (this.C) {
            LinearLayout linearLayout3 = this.N;
            LinearLayout linearLayout4 = this.e;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(8);
            LinearLayout linearLayout5 = this.N;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(0);
            }
            View view6 = this.O;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = this.O;
            if (view7 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = V;
                view7.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, (uVar7 == null || (c2 = uVar7.y) == null) ? null : c2.c));
                Unit unit3 = Unit.INSTANCE;
            }
            Button button24 = this.n;
            if (button24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button24 = null;
            }
            ViewParent parent = button24.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                Button button25 = this.n;
                if (button25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                    button25 = null;
                }
                viewGroup2.removeView(button25);
                Unit unit4 = Unit.INSTANCE;
            }
            Button button26 = this.o;
            if (button26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button26 = null;
            }
            ViewParent parent2 = button26.getParent();
            ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup3 != null) {
                Button button27 = this.o;
                if (button27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                    button27 = null;
                }
                viewGroup3.removeView(button27);
                Unit unit5 = Unit.INSTANCE;
            }
            Button button28 = this.p;
            if (button28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button28 = null;
            }
            ViewParent parent3 = button28.getParent();
            ViewGroup viewGroup4 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            if (viewGroup4 != null) {
                Button button29 = this.p;
                if (button29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    button29 = null;
                }
                viewGroup4.removeView(button29);
                Unit unit6 = Unit.INSTANCE;
            }
            if (linearLayout3 != null) {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                Button button30 = this.n;
                if (button30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                    button4 = null;
                } else {
                    button4 = button30;
                }
                Button button31 = this.o;
                if (button31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                    button5 = null;
                } else {
                    button5 = button31;
                }
                Button button32 = this.p;
                if (button32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    button6 = null;
                } else {
                    button6 = button32;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = V;
                Resources resources = getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout3, button4, button5, button6, uVar8, resources);
            }
            FrameLayout frameLayout = this.P;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.weight = 75.0f;
                }
                frameLayout.setLayoutParams(layoutParams2);
                Unit unit7 = Unit.INSTANCE;
            }
        } else {
            LinearLayout linearLayout6 = this.e;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                linearLayout6 = null;
            }
            linearLayout6.setVisibility(0);
            LinearLayout linearLayout7 = this.N;
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(8);
            }
            View view8 = this.O;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            LinearLayout linearLayout8 = this.e;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                linearLayout = null;
            } else {
                linearLayout = linearLayout8;
            }
            Button button33 = this.n;
            if (button33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button = null;
            } else {
                button = button33;
            }
            Button button34 = this.o;
            if (button34 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button2 = null;
            } else {
                button2 = button34;
            }
            Button button35 = this.p;
            if (button35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button3 = null;
            } else {
                button3 = button35;
            }
            View view9 = this.H;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                view3 = null;
            } else {
                view3 = view9;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = V;
            Resources resources2 = getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout, button, button2, button3, view2, view3, uVar9, resources2);
        }
        if (!zB) {
            ImageButton imageButton16 = this.f;
            if (imageButton16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton16 = null;
            }
            ImageButton imageButton17 = this.F;
            if (imageButton17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton17 = null;
            }
            if (imageButton17.getVisibility() == 0) {
                ImageButton imageButton18 = this.F;
                if (imageButton18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    imageButton18 = null;
                }
                id = imageButton18.getId();
            } else {
                Button button36 = this.G;
                if (button36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button36 = null;
                }
                if (button36.getVisibility() == 0) {
                    Button button37 = this.G;
                    if (button37 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button37 = null;
                    }
                    id = button37.getId();
                } else {
                    ImageButton imageButton19 = this.f;
                    if (imageButton19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                        imageButton19 = null;
                    }
                    id = imageButton19.getId();
                }
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton16, id);
            ImageButton imageButton20 = this.F;
            if (imageButton20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton20 = null;
            }
            if (imageButton20.getVisibility() == 0) {
                ImageButton imageButton21 = this.F;
                if (imageButton21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    imageButton21 = null;
                }
                ImageButton imageButton22 = this.f;
                if (imageButton22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                    imageButton22 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton21, imageButton22.getId());
            }
            Button button38 = this.G;
            if (button38 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button38 = null;
            }
            if (button38.getVisibility() == 0) {
                Button button39 = this.G;
                if (button39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button39 = null;
                }
                ImageButton imageButton23 = this.f;
                if (imageButton23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                    imageButton = null;
                } else {
                    imageButton = imageButton23;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button39, imageButton.getId());
            }
        }
        f();
        return viewInflate;
    }

    public final void onDestroyView() {
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.T;
        AccessibilityManager accessibilityManager = this.S;
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.U;
        aVar.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a(accessibilityManager, accessibilityStateChangeListener);
        this.S = null;
        this.i = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        Button button;
        C0151d c0151d;
        Button button2;
        C0151d c0151d2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(view, "v");
        if (z && (view.getId() == R$id.tv_btn_sdk_confirm || view.getId() == R$id.tv_btn_sdk_accept || view.getId() == R$id.tv_btn_sdk_reject || view.getId() == R$id.ot_tv_sdk_close_button || view.getId() == R$id.ot_tv_sdk_close || view.getId() == R$id.ot_sdk_back)) {
            this.A = a.BUTTONS;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
        C0150c c0150c = uVar != null ? uVar.L : null;
        if (uVar == null || (c2 = uVar.y) == null || (str = c2.c) == null) {
            str = "#696969";
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = "#696969";
            }
        }
        if (c0150c != null) {
            if (view.getId() == R$id.tv_btn_sdk_confirm) {
                Button button3 = this.n;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button3, c0150c);
            }
            if (view.getId() == R$id.tv_btn_sdk_reject) {
                Button button4 = this.p;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                    button4 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button4, c0150c);
            }
            if (view.getId() == R$id.tv_btn_sdk_accept) {
                Button button5 = this.o;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                    button5 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button5, c0150c);
            }
            if (view.getId() == R$id.ot_tv_alphabet_a_f_sdk) {
                Button button6 = this.q;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button6 = null;
                }
                a(z, button6, c0150c);
            }
            if (view.getId() == R$id.ot_tv_alphabet_g_l_sdk) {
                Button button7 = this.r;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button7 = null;
                }
                a(z, button7, c0150c);
            }
            if (view.getId() == R$id.ot_tv_alphabet_m_r_sdk) {
                Button button8 = this.s;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button8 = null;
                }
                a(z, button8, c0150c);
            }
            if (view.getId() == R$id.ot_tv_alphabet_s_z_sdk) {
                Button button9 = this.t;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button9 = null;
                }
                a(z, button9, c0150c);
            }
            if (view.getId() == R$id.ot_sdk_tv_filter) {
                ImageButton imageButton = this.u;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                    imageButton = null;
                }
                a(z, imageButton, c0150c);
            }
            if (view.getId() == R$id.ot_sdk_back) {
                ImageButton imageButton2 = this.f;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                    imageButton2 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton2, str);
            }
            if (view.getId() == R$id.ot_tv_sdk_close) {
                ImageButton imageButton3 = this.F;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                    imageButton3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton3, str);
            }
        }
        if (view.getId() == R$id.ot_tv_sdk_close_button) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
            C0150c c0150c2 = (uVar2 == null || (c0151d2 = uVar2.M) == null) ? null : c0151d2.i;
            if (uVar2 == null || (c0151d = uVar2.M) == null || !c0151d.g) {
                Button button10 = this.G;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button = null;
                } else {
                    button = button10;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, c0150c2);
                return;
            }
            if (c0150c2 != null) {
                Button button11 = this.G;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button11 = null;
                }
                int paddingStart = button11.getPaddingStart();
                Button button12 = this.G;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button12 = null;
                }
                int paddingTop = button12.getPaddingTop();
                Button button13 = this.G;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button13 = null;
                }
                int paddingEnd = button13.getPaddingEnd();
                Button button14 = this.G;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button14 = null;
                }
                int paddingBottom = button14.getPaddingBottom();
                Button button15 = this.G;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button15 = null;
                }
                ViewGroup.LayoutParams layoutParams = button15.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                int marginStart = layoutParams2 != null ? layoutParams2.getMarginStart() : 0;
                Button button16 = this.G;
                if (button16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button16 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = button16.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
                int i = layoutParams4 != null ? layoutParams4.topMargin : 0;
                Button button17 = this.G;
                if (button17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button17 = null;
                }
                ViewGroup.LayoutParams layoutParams5 = button17.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                int marginEnd = layoutParams6 != null ? layoutParams6.getMarginEnd() : 0;
                Button button18 = this.G;
                if (button18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button18 = null;
                }
                ViewGroup.LayoutParams layoutParams7 = button18.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams8 = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
                int i2 = layoutParams8 != null ? layoutParams8.bottomMargin : 0;
                Button button19 = this.G;
                if (button19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button19 = null;
                }
                String str2 = c0150c2.c;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = V;
                String str3 = uVar3 != null ? uVar3.a : null;
                if (z) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(true, button19, c0150c2);
                    button19.setPaintFlags(button19.getPaintFlags() | 8);
                } else {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button19, str2, str3);
                }
                Button button20 = this.G;
                if (button20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button20 = null;
                }
                button20.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
                Button button21 = this.G;
                if (button21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button21 = null;
                }
                ViewGroup.LayoutParams layoutParams9 = button21.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams10 = layoutParams9 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams9 : null;
                if (layoutParams10 != null) {
                    layoutParams10.setMargins(marginStart, i, marginEnd, i2);
                    Button button22 = this.G;
                    if (button22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button22 = null;
                    }
                    button22.setLayoutParams(layoutParams10);
                }
                Button button23 = this.G;
                if (button23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button2 = null;
                } else {
                    button2 = button23;
                }
                button2.setGravity(8388613);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        Button button = null;
        if (view.getId() == R$id.ot_sdk_back && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            j();
            ImageButton imageButton = this.f;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                imageButton = null;
            }
            imageButton.setImportantForAccessibility(2);
            dismiss();
        }
        if (view.getId() == R$id.tv_btn_sdk_confirm && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            j();
            a(43, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
        if ((view.getId() == R$id.tv_btn_sdk_accept || view.getId() == R$id.tv_btn_sdk_reject || view.getId() == R$id.tv_btn_sdk_confirm) && ((com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 24 && !this.C) || (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 25 && this.C))) {
            if (this.z) {
                View view2 = this.D;
                if (view2 != null) {
                    view2.requestFocus();
                    this.D = null;
                } else {
                    F f = this.m;
                    if (f != null) {
                        f.b(false);
                    }
                }
            } else {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = this.k;
                if (fVar != null) {
                    fVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == R$id.tv_btn_sdk_accept && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            a(41, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (view.getId() == R$id.tv_btn_sdk_reject && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            a(12, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (view.getId() == R$id.ot_sdk_tv_filter && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            h();
        }
        if (view.getId() == R$id.ot_tv_alphabet_a_f_sdk && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button2 = this.q;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            a("A_F", button2);
        }
        if (view.getId() == R$id.ot_tv_alphabet_g_l_sdk && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button3 = this.r;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button3 = null;
            }
            a("G_L", button3);
        }
        if (view.getId() == R$id.ot_tv_alphabet_m_r_sdk && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button4 = this.s;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button4 = null;
            }
            a("M_R", button4);
        }
        if (view.getId() == R$id.ot_tv_alphabet_s_z_sdk && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button5 = this.t;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            a("S_Z", button);
        }
        if (view.getId() == R$id.ot_tv_sdk_close_button && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.x, this.y, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
            return true;
        }
        if (view.getId() != R$id.ot_tv_sdk_close || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.x, this.y, OTConsentInteractionType.SDK_LIST_CLOSE, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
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
        window.setWindowAnimations(R$style.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
        if (uVar == null || (str = uVar.a) == null) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, (Context) this.a);
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.T;
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.U;
        aVar.getClass();
        this.S = com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, accessibilityStateChangeListener);
        this.T.getClass();
        a(com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity));
    }

    public static final void c(H h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item in filter section.");
            h.d();
        }
    }

    public static final void e(H h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            h.g();
        }
    }

    public final void a(boolean z) {
        ImageButton imageButton = null;
        if (!z) {
            ImageView imageView = this.g;
            if (imageView != null && imageView.hasFocus()) {
                ImageButton imageButton2 = this.f;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
                } else {
                    imageButton = imageButton2;
                }
                imageButton.requestFocus();
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar = this.T;
            ImageView imageView2 = this.g;
            aVar.getClass();
            com.onetrust.otpublishers.headless.accessibility.a.a((View) imageView2, false);
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return;
        }
        this.T.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity)) {
            i();
            com.onetrust.otpublishers.headless.accessibility.a aVar2 = this.T;
            ImageView imageView3 = this.g;
            aVar2.getClass();
            com.onetrust.otpublishers.headless.accessibility.a.a((View) imageView3, true);
            this.T.getClass();
            boolean zE = com.onetrust.otpublishers.headless.accessibility.a.e(fragmentActivity);
            TextView textView = this.l;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                textView = null;
            }
            ViewCompat.setAccessibilityHeading(textView, true);
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
            String str = uVar != null ? uVar.o : null;
            if (str == null) {
                str = "";
            }
            String str2 = uVar != null ? uVar.v : null;
            if (str2 == null) {
                str2 = "Selected";
            }
            String str3 = str2;
            Button button = this.q;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button = null;
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar3 = this.T;
            Button button2 = this.q;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            boolean zIsFocused = button2.isFocused();
            Button button3 = this.q;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button3 = null;
            }
            boolean zA = a(button3);
            aVar3.getClass();
            button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "A_F", zE, zIsFocused, zA, str3));
            Button button4 = this.r;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button4 = null;
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar4 = this.T;
            Button button5 = this.r;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button5 = null;
            }
            boolean zIsFocused2 = button5.isFocused();
            Button button6 = this.r;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button6 = null;
            }
            boolean zA2 = a(button6);
            aVar4.getClass();
            button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "G_L", zE, zIsFocused2, zA2, str3));
            Button button7 = this.s;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button7 = null;
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar5 = this.T;
            Button button8 = this.s;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button8 = null;
            }
            boolean zIsFocused3 = button8.isFocused();
            Button button9 = this.s;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button9 = null;
            }
            boolean zA3 = a(button9);
            aVar5.getClass();
            button7.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "M_R", zE, zIsFocused3, zA3, str3));
            Button button10 = this.t;
            if (button10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button10 = null;
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar6 = this.T;
            Button button11 = this.t;
            if (button11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button11 = null;
            }
            boolean zIsFocused4 = button11.isFocused();
            Button button12 = this.t;
            if (button12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button12 = null;
            }
            boolean zA4 = a(button12);
            aVar6.getClass();
            button10.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, "S_Z", zE, zIsFocused4, zA4, str3));
            a();
            ImageButton imageButton3 = this.u;
            if (imageButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton3 = null;
            }
            ImageButton imageButton4 = this.u;
            if (imageButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton4 = null;
            }
            imageButton3.setSelected(a(imageButton4));
            ImageButton imageButton5 = this.u;
            if (imageButton5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton5 = null;
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar7 = this.T;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
            String str4 = uVar2 != null ? uVar2.r : null;
            String str5 = str4 != null ? str4 : "";
            ImageButton imageButton6 = this.u;
            if (imageButton6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton6 = null;
            }
            boolean zIsFocused5 = imageButton6.isFocused();
            ImageButton imageButton7 = this.u;
            if (imageButton7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton7 = null;
            }
            boolean zA5 = a(imageButton7);
            aVar7.getClass();
            imageButton5.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str5, zE, zIsFocused5, zA5, str3));
            Button button13 = this.o;
            if (button13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button13 = null;
            }
            button13.setAccessibilityDelegate(new J(this));
            Button button14 = this.p;
            if (button14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button14 = null;
            }
            button14.setAccessibilityDelegate(new K(this));
            Button button15 = this.n;
            if (button15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button15 = null;
            }
            button15.setAccessibilityDelegate(new L(this));
            Button button16 = this.G;
            if (button16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                button16 = null;
            }
            button16.setAccessibilityDelegate(new M(this));
            ImageButton imageButton8 = this.F;
            if (imageButton8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton8 = null;
            }
            imageButton8.setAccessibilityDelegate(new N(this));
            Button button17 = this.q;
            if (button17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button17 = null;
            }
            button17.setAccessibilityDelegate(new O(this));
            Button button18 = this.r;
            if (button18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button18 = null;
            }
            button18.setAccessibilityDelegate(new P(this));
            Button button19 = this.s;
            if (button19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button19 = null;
            }
            button19.setAccessibilityDelegate(new Q(this));
            Button button20 = this.t;
            if (button20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button20 = null;
            }
            button20.setAccessibilityDelegate(new S(this));
            ImageButton imageButton9 = this.u;
            if (imageButton9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton9 = null;
            }
            imageButton9.setAccessibilityDelegate(new I(this));
            FragmentActivity fragmentActivity2 = this.a;
            if (fragmentActivity2 != null) {
                Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                Object systemService = fragmentActivity2.getSystemService("uimode");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                    Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                    Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                    Object systemService2 = fragmentActivity2.getSystemService("accessibility");
                    AccessibilityManager accessibilityManager = systemService2 instanceof AccessibilityManager ? (AccessibilityManager) systemService2 : null;
                    if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                        accessibilityManager = null;
                    }
                    if (accessibilityManager == null) {
                        return;
                    }
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(16384);
                    StringBuilder sb = new StringBuilder();
                    TextView textView2 = this.l;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                        textView2 = null;
                    }
                    ViewCompat.setAccessibilityHeading(textView2, true);
                    TextView textView3 = this.l;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListTitle");
                        textView3 = null;
                    }
                    sb.append(textView3.getText());
                    sb.append(". ");
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = V;
                    sb.append(uVar3 != null ? uVar3.s : null);
                    accessibilityEventObtain.setContentDescription(sb);
                    accessibilityEventObtain.getText().add(sb);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                }
            }
        }
    }

    public final Integer d() {
        Button button;
        if (Intrinsics.areEqual(this.w, "A_F")) {
            button = this.q;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button = null;
            }
        } else if (Intrinsics.areEqual(this.w, "G_L")) {
            button = this.r;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button = null;
            }
        } else if (Intrinsics.areEqual(this.w, "M_R")) {
            button = this.s;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button = null;
            }
        } else if (Intrinsics.areEqual(this.w, "S_Z")) {
            button = this.t;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                button = null;
            }
        } else {
            button = null;
        }
        if (button != null) {
            return Integer.valueOf(button.getId());
        }
        return null;
    }

    public final void b() {
        i();
        ImageButton imageButton = this.f;
        RecyclerView recyclerView = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        Button button = this.p;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button = null;
        }
        button.setOnKeyListener(this);
        Button button2 = this.o;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button2 = null;
        }
        button2.setOnKeyListener(this);
        Button button3 = this.n;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button3 = null;
        }
        button3.setOnKeyListener(this);
        ImageButton imageButton2 = this.u;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton2 = null;
        }
        imageButton2.setOnKeyListener(this);
        Button button4 = this.q;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button4 = null;
        }
        button4.setOnKeyListener(this);
        Button button5 = this.r;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button5 = null;
        }
        button5.setOnKeyListener(this);
        Button button6 = this.s;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button6 = null;
        }
        button6.setOnKeyListener(this);
        Button button7 = this.t;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button7 = null;
        }
        button7.setOnKeyListener(this);
        ImageButton imageButton3 = this.f;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton3 = null;
        }
        imageButton3.setOnFocusChangeListener(this);
        Button button8 = this.p;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
            button8 = null;
        }
        button8.setOnFocusChangeListener(this);
        Button button9 = this.o;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
            button9 = null;
        }
        button9.setOnFocusChangeListener(this);
        Button button10 = this.n;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
            button10 = null;
        }
        button10.setOnFocusChangeListener(this);
        ImageButton imageButton4 = this.u;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton4 = null;
        }
        imageButton4.setOnFocusChangeListener(this);
        Button button11 = this.q;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button11 = null;
        }
        button11.setOnFocusChangeListener(this);
        Button button12 = this.r;
        if (button12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button12 = null;
        }
        button12.setOnFocusChangeListener(this);
        Button button13 = this.s;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button13 = null;
        }
        button13.setOnFocusChangeListener(this);
        Button button14 = this.t;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button14 = null;
        }
        button14.setOnFocusChangeListener(this);
        Button button15 = this.G;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button15 = null;
        }
        button15.setOnFocusChangeListener(this);
        Button button16 = this.G;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button16 = null;
        }
        button16.setOnKeyListener(this);
        ImageButton imageButton5 = this.F;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton5 = null;
        }
        imageButton5.setOnKeyListener(this);
        ImageButton imageButton6 = this.F;
        if (imageButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
            imageButton6 = null;
        }
        imageButton6.setOnFocusChangeListener(this);
        View view = this.I;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
            view = null;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                H.e(this.f$0, view2, z);
            }
        });
        View view2 = this.J;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
            view2 = null;
        }
        view2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                H.a(this.f$0, view3, z);
            }
        });
        View view3 = this.K;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
            view3 = null;
        }
        view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                H.b(this.f$0, view4, z);
            }
        });
        View view4 = this.L;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
            view4 = null;
        }
        view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z) {
                H.c(this.f$0, view5, z);
            }
        });
        View view5 = this.M;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downFocusRedirectorViewFromRVItems");
            view5 = null;
        }
        view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda6
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                H.d(this.f$0, view6, z);
            }
        });
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
        } else {
            recyclerView = recyclerView2;
        }
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.addOnScrollListener(new com.onetrust.otpublishers.headless.cmp.ui.helper.i());
    }

    public final void c() {
        this.z = false;
        com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
        this.A = a.BUTTONS;
    }

    public final void e() {
        View view;
        F f = this.m;
        View viewFindFocus = (f == null || (view = f.getView()) == null) ? null : view.findFocus();
        if (viewFindFocus != null) {
            this.D = viewFindFocus;
        }
    }

    public static final void b(H h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from RV item section.");
            int i = h.Q;
            h.z = true;
            View view2 = h.D;
            if (view2 != null) {
                view2.requestFocus();
                View view3 = h.D;
                if (view3 != null) {
                    view3.sendAccessibilityEvent(8);
                }
                h.D = null;
                return;
            }
            h.D = null;
            F f = h.m;
            if (f != null) {
                f.c();
            }
        }
    }

    public static final void b(H h) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        RecyclerView recyclerView = h.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_SDK_LIST);
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(h.Q) : null;
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final void b(ArrayList<JSONObject> arrayList) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B bC;
        JSONObject jSONObject = new JSONObject();
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = this.R;
            jSONObject.put("Name", (wVar == null || (bC = wVar.c()) == null) ? null : bC.f());
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            OTLogger.a("TvSDKListFilter", "JSONException : " + e);
        }
        arrayList.add(jSONObject);
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = this.k;
        if (fVar != null) {
            fVar.a();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar2 = this.k;
        if (fVar2 != null) {
            fVar2.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(H h, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) h.getActivity(), "OT_SDK_LISTonCreateDialog")) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(h.requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
    }

    public static final boolean a(H h, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ImageButton imageButton = h.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setImportantForAccessibility(2);
        h.dismiss();
        return true;
    }

    public final void a() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        ImageButton imageButton = this.f;
        ImageButton imageButton2 = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                H.a(this.f$0);
            }
        });
        ImageButton imageButton3 = this.f;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
        imageButton3.setContentDescription((uVar == null || (jVar = uVar.Z) == null) ? null : jVar.b());
        ImageButton imageButton4 = this.f;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
        } else {
            imageButton2 = imageButton4;
        }
        imageButton2.setAccessibilityDelegate(new b());
    }

    public static final void a(H h) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        ImageButton imageButton = h.f;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListBack");
            imageButton = null;
        }
        imageButton.setImportantForAccessibility(1);
    }

    public static final void a(H h, View view, boolean z) {
        Intrinsics.checkNotNullParameter(h, "this$0");
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from Button section.");
            if (!h.z && h.A == a.BUTTONS) {
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = h.k;
                if (fVar != null) {
                    fVar.notifyDataSetChanged();
                    return;
                }
                return;
            }
            h.z = true;
            View view2 = h.D;
            if (view2 != null) {
                view2.requestFocus();
                View view3 = h.D;
                if (view3 != null) {
                    view3.sendAccessibilityEvent(8);
                }
                h.D = null;
                return;
            }
            h.D = null;
            F f = h.m;
            if (f != null) {
                f.c();
            }
        }
    }

    public final void a(String str, String str2, View view, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar) {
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
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar = uVar.O;
                str2 = nVar.f;
                view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, nVar.e));
            }
            ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str2)));
        }
    }

    public final void a(int i, String str) {
        B b2 = this.b;
        if (b2 != null) {
            b2.a(i);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.x, this.y, str, com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a());
        }
    }

    public final void a(String str, Button button) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar2;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar4;
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            ArrayList<String> arrayList = this.v;
            if (arrayList != null) {
                arrayList.remove(str);
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
            a(button, false, (uVar == null || (nVar4 = uVar.O) == null) ? null : nVar4.e, (uVar == null || (nVar3 = uVar.O) == null) ? null : nVar3.f);
            ArrayList<String> arrayList2 = this.v;
            Intrinsics.checkNotNull(arrayList2);
            if (arrayList2.size() == 0) {
                this.w = "A_F";
            } else {
                ArrayList<String> arrayList3 = this.v;
                Intrinsics.checkNotNull(arrayList3);
                if (!CollectionsKt.contains(arrayList3, this.w)) {
                    ArrayList<String> arrayList4 = this.v;
                    Intrinsics.checkNotNull(arrayList4);
                    ArrayList<String> arrayList5 = this.v;
                    Intrinsics.checkNotNull(arrayList5);
                    this.w = arrayList4.get(arrayList5.size() - 1);
                }
            }
        } else {
            this.w = str;
            ArrayList<String> arrayList6 = this.v;
            if (arrayList6 != null) {
                arrayList6.add(str);
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
            a(button, true, (uVar2 == null || (nVar2 = uVar2.O) == null) ? null : nVar2.e, (uVar2 == null || (nVar = uVar2.O) == null) ? null : nVar.f);
        }
        ArrayList<String> arrayList7 = this.v;
        if (arrayList7 != null && (fVar = this.k) != null) {
            Intrinsics.checkNotNullParameter(arrayList7, "alphabetBracket");
            fVar.g = arrayList7;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar2 = this.k;
        ArrayList<JSONObject> arrayListB = fVar2 != null ? fVar2.b() : null;
        if (arrayListB != null && arrayListB.isEmpty()) {
            b(arrayListB);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar3 = this.k;
        if (fVar3 != null) {
            fVar3.e = 0;
        }
        if (fVar3 != null) {
            fVar3.notifyDataSetChanged();
        }
        if (arrayListB == null || arrayListB.isEmpty()) {
            return;
        }
        a(arrayListB.get(0));
    }

    public final void a(Button button, boolean z, String str, String str2) {
        C0150c c0150c;
        String str3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
        if (uVar != null && (c0150c = uVar.L) != null && (str3 = c0150c.d) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button, z, uVar2 != null ? uVar2.L : null, uVar2 != null ? uVar2.O : null);
                return;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = V;
        if (uVar3 != null) {
            a(str, str2, button, uVar3);
        }
    }

    public final void a(JSONObject jSONObject) {
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.y;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.x;
        boolean z = this.C;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_SDK_DETAIL_FRAGMENT, "fragmentTag");
        Intrinsics.checkNotNullParameter(jSONObject, "firstSDKDetail");
        F f = new F();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        f.setArguments(bundle);
        f.o = this;
        Intrinsics.checkNotNullParameter(jSONObject, "sdkDetails");
        f.n = jSONObject;
        f.r = aVar;
        f.s = oTPublishersHeadlessSDK;
        f.v = z;
        this.m = f;
        F.z = V;
        F.A = this.R;
        F.B = W;
        F.C = X;
        a(f);
        if (this.C) {
            ImageButton imageButton = this.F;
            Integer numValueOf = null;
            ImageButton imageButton2 = null;
            Button button = null;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                imageButton = null;
            }
            if (imageButton.getVisibility() == 0) {
                ImageButton imageButton3 = this.F;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                } else {
                    imageButton2 = imageButton3;
                }
                numValueOf = Integer.valueOf(imageButton2.getId());
            } else {
                Button button2 = this.G;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button2 = null;
                }
                if (button2.getVisibility() == 0) {
                    Button button3 = this.G;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    } else {
                        button = button3;
                    }
                    numValueOf = Integer.valueOf(button.getId());
                }
            }
            f.x = numValueOf;
            if (f.y) {
                f.a();
            }
        }
    }

    public final void a(final F f) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R$id.ot_sdk_detail_container, f).addToBackStack((String) null).commit();
        f.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H$$ExternalSyntheticLambda9
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                H.a(this.f$0, f, lifecycleOwner, event);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    public static final void a(H h, Fragment fragment, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int id;
        Intrinsics.checkNotNullParameter(h, "this$0");
        Intrinsics.checkNotNullParameter(fragment, "$fragment");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            Button button = null;
            h.D = null;
            Button button2 = h.p;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button2 = null;
            }
            button2.clearFocus();
            Button button3 = h.o;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button3 = null;
            }
            button3.clearFocus();
            Button button4 = h.n;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button4 = null;
            }
            button4.clearFocus();
            if (h.C && (fragment instanceof F)) {
                F f = (F) fragment;
                if (f.y) {
                    LinearLayout linearLayout = f.g;
                    if (linearLayout == null || linearLayout.getVisibility() != 0) {
                        LinearLayout linearLayout2 = f.h;
                        if (linearLayout2 == null || linearLayout2.getVisibility() != 0) {
                            TextView textView = f.d;
                            if (textView == null || textView.getVisibility() != 0) {
                                id = -1;
                            } else {
                                TextView textView2 = f.d;
                                if (textView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("sdkDesc");
                                    textView2 = null;
                                }
                                id = textView2.getId();
                            }
                        } else {
                            LinearLayout linearLayout3 = f.h;
                            if (linearLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("offCard");
                                linearLayout3 = null;
                            }
                            id = linearLayout3.getId();
                        }
                    } else {
                        LinearLayout linearLayout4 = f.g;
                        if (linearLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consentOrOnCard");
                            linearLayout4 = null;
                        }
                        id = linearLayout4.getId();
                    }
                } else {
                    id = -1;
                }
                int iC = com.onetrust.otpublishers.headless.cmp.ui.tv.a.c();
                if (id == -1) {
                    id = iC;
                }
                if (id != -1) {
                    ImageButton imageButton = h.F;
                    if (imageButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                        imageButton = null;
                    }
                    if (imageButton.getVisibility() == 0) {
                        ImageButton imageButton2 = h.F;
                        if (imageButton2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sdkCloseIcon");
                            imageButton2 = null;
                        }
                        imageButton2.setNextFocusDownId(id);
                    }
                    Button button5 = h.G;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button5 = null;
                    }
                    if (button5.getVisibility() == 0) {
                        Button button6 = h.G;
                        if (button6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        } else {
                            button = button6;
                        }
                        button.setNextFocusDownId(id);
                    }
                }
            }
        }
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar;
        if (i == 24 && (fVar = this.k) != null) {
            fVar.notifyDataSetChanged();
        }
        if ((i != 22 || this.C) && !(this.C && i == 26)) {
            return;
        }
        this.z = true;
        e();
        com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
        this.A = a.BUTTONS;
    }

    public final void a(ArrayList<String> arrayList) {
        C0150c c0150c;
        Intrinsics.checkNotNullParameter(arrayList, "updatedPurposes");
        this.j = arrayList;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar = this.k;
        if (fVar != null) {
            Intrinsics.checkNotNullParameter(arrayList, "selectedMap");
            fVar.d = arrayList;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
        if (uVar != null && (c0150c = uVar.L) != null) {
            ImageButton imageButton = this.u;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                imageButton = null;
            }
            a(false, (View) imageButton, c0150c);
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar2 = this.k;
        ArrayList<JSONObject> arrayListB = fVar2 != null ? fVar2.b() : null;
        if (arrayListB != null && arrayListB.isEmpty()) {
            b(arrayListB);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f fVar3 = this.k;
            if (fVar3 != null) {
                fVar3.e = 0;
            }
            if (fVar3 != null) {
                fVar3.notifyDataSetChanged();
            }
            if (arrayListB != null && !arrayListB.isEmpty()) {
                a(arrayListB.get(0));
            }
        }
        ImageButton imageButton2 = this.u;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton2 = null;
        }
        ImageButton imageButton3 = this.u;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton3 = null;
        }
        imageButton2.setSelected(a(imageButton3));
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null || !com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity)) {
            return;
        }
        ImageButton imageButton4 = this.u;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton4 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
        String str = uVar2 != null ? uVar2.r : null;
        if (str == null) {
            str = "";
        } else {
            Intrinsics.checkNotNull(str);
        }
        ImageButton imageButton5 = this.u;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton5 = null;
        }
        boolean zIsFocused = imageButton5.isFocused();
        ImageButton imageButton6 = this.u;
        if (imageButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
            imageButton6 = null;
        }
        boolean zA = a(imageButton6);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = V;
        String str2 = uVar3 != null ? uVar3.v : null;
        if (str2 == null) {
            str2 = "Selected";
        } else {
            Intrinsics.checkNotNull(str2);
        }
        imageButton4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, true, zIsFocused, zA, str2));
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar) {
        ImageView imageView;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m mVarS;
        boolean zB = false;
        Unit proxyDomainURLString = null;
        if (uVar != null && (mVarS = uVar.s()) != null) {
            if (mVarS.d()) {
                FragmentActivity fragmentActivity = this.a;
                Intrinsics.checkNotNull(fragmentActivity);
                if (com.onetrust.otpublishers.headless.Internal.Network.b.a(fragmentActivity)) {
                    String strB = mVarS.b();
                    try {
                        proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strB)));
                    } catch (MalformedURLException e) {
                        OTLogger.c("TV_SDK_LIST", "Error while fetching SDK List Logo using proxy: " + e.getMessage());
                    }
                    Unit unit = proxyDomainURLString;
                    ImageView imageView2 = this.g;
                    if (imageView2 != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ot, 10000, imageView2, unit, strB, "Preference Center");
                    }
                    ImageView imageView3 = this.g;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    ImageView imageView4 = this.g;
                    if (imageView4 != null) {
                        imageView4.setContentDescription(mVarS.a());
                    }
                } else if (com.onetrust.otpublishers.headless.Internal.Network.c.a((Context) this.a) || com.onetrust.otpublishers.headless.Internal.Network.c.b(this.a)) {
                    OTConfiguration oTConfiguration = this.B;
                    if ((oTConfiguration != null ? oTConfiguration.getPcLogo() : null) != null) {
                        OTLogger.a("TV_SDK_LIST", "Device offline. Loading offline logo for SDK List.");
                        ImageView imageView5 = this.g;
                        if (imageView5 != null) {
                            OTConfiguration oTConfiguration2 = this.B;
                            Intrinsics.checkNotNull(oTConfiguration2);
                            imageView5.setImageDrawable(oTConfiguration2.getPcLogo());
                        }
                        ImageView imageView6 = this.g;
                        if (imageView6 != null) {
                            imageView6.setVisibility(0);
                        }
                        ImageView imageView7 = this.g;
                        if (imageView7 != null) {
                            imageView7.setContentDescription(mVarS.a());
                        }
                    }
                }
            } else {
                ImageView imageView8 = this.g;
                if (imageView8 != null) {
                    imageView8.setVisibility(8);
                }
            }
            proxyDomainURLString = Unit.INSTANCE;
        }
        if (proxyDomainURLString == null && (imageView = this.g) != null) {
            imageView.setVisibility(8);
        }
        FragmentActivity fragmentActivity2 = this.a;
        if (fragmentActivity2 != null) {
            this.T.getClass();
            zB = com.onetrust.otpublishers.headless.accessibility.a.b(fragmentActivity2);
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.T;
        ImageView imageView9 = this.g;
        aVar.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a(imageView9, zB);
    }

    public final void a(boolean z, View view, C0150c c0150c) {
        boolean z2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar3;
        Drawable background;
        String str;
        String str2;
        FragmentActivity fragmentActivity = this.a;
        str = null;
        String str3 = null;
        str = null;
        String str4 = null;
        if (fragmentActivity == null || !com.onetrust.otpublishers.headless.accessibility.a.c(fragmentActivity)) {
            z2 = z;
        } else {
            String str5 = "Selected";
            String str6 = "";
            if (view instanceof Button) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = V;
                String str7 = uVar != null ? uVar.o : null;
                if (str7 == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(str7);
                    str = str7;
                }
                String string = ((Button) view).getText().toString();
                boolean zA = a(view);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = V;
                String str8 = uVar2 != null ? uVar2.v : null;
                if (str8 == null) {
                    str2 = "Selected";
                } else {
                    Intrinsics.checkNotNull(str8);
                    str2 = str8;
                }
                z2 = z;
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str, string, true, z2, zA, str2));
            } else {
                z2 = z;
                if (view instanceof ImageButton) {
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = V;
                    String str9 = uVar3 != null ? uVar3.r : null;
                    if (str9 != null) {
                        Intrinsics.checkNotNull(str9);
                        str6 = str9;
                    }
                    ImageButton imageButton = this.u;
                    if (imageButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sdkListFilter");
                        imageButton = null;
                    }
                    boolean zA2 = a(imageButton);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = V;
                    String str10 = uVar4 != null ? uVar4.v : null;
                    if (str10 != null) {
                        Intrinsics.checkNotNull(str10);
                        str5 = str10;
                    }
                    view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str6, true, z2, zA2, str5));
                }
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = V;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(true, view, false, uVar5 != null ? uVar5.L : null, uVar5 != null ? uVar5.O : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c.i) || com.onetrust.otpublishers.headless.Internal.d.a(c0150c.j)) {
                return;
            }
            if (view != null && (background = view.getBackground()) != null) {
                background.setTint(Color.parseColor(c0150c.i));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(c0150c.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(Color.parseColor(c0150c.j)));
                    return;
                }
                return;
            }
        }
        if (a(view)) {
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = V;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, view, true, uVar6 != null ? uVar6.L : null, uVar6 != null ? uVar6.O : null);
                return;
            }
            Drawable background2 = view.getBackground();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = V;
            background2.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, (uVar7 == null || (nVar3 = uVar7.O) == null) ? null : nVar3.e));
            if (view instanceof Button) {
                Button button = (Button) view;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = V;
                if (uVar8 != null && (nVar2 = uVar8.O) != null) {
                    str3 = nVar2.f;
                }
                button.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                return;
            }
            if (view instanceof ImageButton) {
                ImageView imageView = (ImageView) view;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = V;
                if (uVar9 != null && (nVar = uVar9.O) != null) {
                    str4 = nVar.f;
                }
                ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str4)));
                return;
            }
            return;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar10 = V;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, view, false, uVar10 != null ? uVar10.L : null, uVar10 != null ? uVar10.O : null);
            return;
        }
        view.getBackground().setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, c0150c.b));
        if (view instanceof Button) {
            ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.c));
        } else if (view instanceof ImageButton) {
            ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.c)));
        }
    }

    public final boolean a(View view) {
        if (!(view instanceof Button)) {
            ArrayList<String> arrayList = this.j;
            return arrayList != null && (arrayList.isEmpty() ^ true);
        }
        Button button = (Button) view;
        return a(button, "A_F", "A") || a(button, "G_L", "G") || a(button, "M_R", "M") || a(button, "S_Z", "S");
    }

    public final boolean a(Button button, String str, String str2) {
        ArrayList<String> arrayList = this.v;
        return arrayList != null && arrayList.contains(str) && StringsKt.startsWith$default(button.getText().toString(), str2, false, 2, (Object) null);
    }
}
