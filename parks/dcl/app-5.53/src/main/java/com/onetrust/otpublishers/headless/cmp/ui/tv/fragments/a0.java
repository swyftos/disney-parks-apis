package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
import android.widget.ScrollView;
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
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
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
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00022\u00020\u0002:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/a0;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Lcom/onetrust/otpublishers/headless/Public/uiutils/OTVendorUtils$ItemListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVVendorListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorListFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorListFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2291:1\n1#2:2292\n*E\n"})
public final class a0 extends BottomSheetDialogFragment implements View.OnKeyListener, OTVendorUtils.ItemListener, View.OnFocusChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ArrayList<String> A;
    public String B;
    public boolean D;
    public OTConfiguration E;
    public TextView F;
    public ImageButton G;
    public Button H;
    public ImageView I;
    public RelativeLayout J;
    public View K;
    public int L;
    public Runnable N;
    public boolean P;
    public View Q;
    public LinearLayout R;
    public View S;
    public LinearLayout T;
    public View U;
    public FrameLayout V;
    public View W;
    public View X;
    public View Y;
    public View Z;
    public FragmentActivity a;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u a0;
    public OTPublishersHeadlessSDK b;
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A b0;
    public B c;
    public boolean c0;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public AccessibilityManager d0;
    public RecyclerView e;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a f;
    public RelativeLayout g;
    public LinearLayout h;
    public ImageView i;
    public boolean k;
    public OTVendorUtils l;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k m;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a n;
    public View o;
    public TextView p;
    public T q;
    public ViewOnKeyListenerC0133k r;
    public Button s;
    public Button t;
    public Button u;
    public Button v;
    public Button w;
    public Button x;
    public Button y;
    public ImageButton z;
    public HashMap j = new HashMap();
    public String C = OTVendorListMode.IAB;
    public final Handler M = new Handler(Looper.getMainLooper());
    public a O = a.OTHER;
    public final com.onetrust.otpublishers.headless.accessibility.a e0 = new com.onetrust.otpublishers.headless.accessibility.a();
    public final AccessibilityManager.AccessibilityStateChangeListener f0 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda1
        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public final void onAccessibilityStateChanged(boolean z) {
            a0.a(this.f$0, z);
        }
    };

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$a[], still in use, count: 1, list:
  (r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$a[]) from 0x001a: INVOKE (r0v1 com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$a[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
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
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            a0 a0Var = a0.this;
            int i2 = a0.$r8$clinit;
            ImageView imageView = a0Var.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView = null;
            }
            imageView.setImportantForAccessibility(2);
            a0Var.dismiss();
            return true;
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        public final Object invoke() {
            a0 a0Var = a0.this;
            int i = a0.$r8$clinit;
            a0Var.D = false;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
            a0Var.O = a.BUTTONS;
            return Unit.INSTANCE;
        }
    }

    public static final class d {
        public d() {
        }

        public final Integer a() {
            return a0.this.f();
        }
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public e() {
            super(0);
        }

        public final Object invoke() {
            a0 a0Var = a0.this;
            int i = a0.$r8$clinit;
            a0Var.D = false;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
            a0Var.O = a.BUTTONS;
            return Unit.INSTANCE;
        }
    }

    public static final void a(final a0 a0Var, final boolean z) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        View view = a0Var.K;
        if (view != null) {
            view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    a0.b(this.f$0, z);
                }
            });
        }
    }

    public static final void b(a0 a0Var, boolean z) {
        FragmentActivity activity;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        if (!a0Var.isAdded() || (activity = a0Var.getActivity()) == null || activity.isFinishing() || (activity2 = a0Var.getActivity()) == null || activity2.isDestroyed()) {
            return;
        }
        a0Var.a(z);
    }

    public static final void c(a0 a0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to bottom buttons from RV items.");
            a0Var.D = false;
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
            a0Var.O = a.BUTTONS;
        }
    }

    public static final void e(a0 a0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item in filter section.");
            a0Var.f();
        }
    }

    public final void d() {
        n();
        ImageView imageView = this.i;
        RecyclerView recyclerView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setOnKeyListener(this);
        Button button = this.u;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button = null;
        }
        button.setOnKeyListener(this);
        Button button2 = this.t;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button2 = null;
        }
        button2.setOnKeyListener(this);
        Button button3 = this.s;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            button3 = null;
        }
        button3.setOnKeyListener(this);
        ImageButton imageButton = this.z;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        Button button4 = this.v;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button4 = null;
        }
        button4.setOnKeyListener(this);
        Button button5 = this.w;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button5 = null;
        }
        button5.setOnKeyListener(this);
        Button button6 = this.x;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button6 = null;
        }
        button6.setOnKeyListener(this);
        Button button7 = this.y;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button7 = null;
        }
        button7.setOnKeyListener(this);
        ImageView imageView2 = this.i;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView2 = null;
        }
        imageView2.setOnFocusChangeListener(this);
        Button button8 = this.u;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button8 = null;
        }
        button8.setOnFocusChangeListener(this);
        Button button9 = this.t;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button9 = null;
        }
        button9.setOnFocusChangeListener(this);
        Button button10 = this.s;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            button10 = null;
        }
        button10.setOnFocusChangeListener(this);
        ImageButton imageButton2 = this.z;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(this);
        Button button11 = this.v;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button11 = null;
        }
        button11.setOnFocusChangeListener(this);
        Button button12 = this.w;
        if (button12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button12 = null;
        }
        button12.setOnFocusChangeListener(this);
        Button button13 = this.x;
        if (button13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button13 = null;
        }
        button13.setOnFocusChangeListener(this);
        Button button14 = this.y;
        if (button14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button14 = null;
        }
        button14.setOnFocusChangeListener(this);
        Button button15 = this.H;
        if (button15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button15 = null;
        }
        button15.setOnFocusChangeListener(this);
        Button button16 = this.H;
        if (button16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            button16 = null;
        }
        button16.setOnKeyListener(this);
        ImageButton imageButton3 = this.G;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton3 = null;
        }
        imageButton3.setOnKeyListener(this);
        ImageButton imageButton4 = this.G;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton4 = null;
        }
        imageButton4.setOnFocusChangeListener(this);
        View view = this.W;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
            view = null;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                a0.a(this.f$0, view2, z);
            }
        });
        View view2 = this.X;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
            view2 = null;
        }
        view2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda6
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                a0.b(this.f$0, view3, z);
            }
        });
        View view3 = this.U;
        if (view3 != null) {
            view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda7
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z) {
                    a0.c(this.f$0, view4, z);
                }
            });
        }
        View view4 = this.Y;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
            view4 = null;
        }
        view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z) {
                a0.d(this.f$0, view5, z);
            }
        });
        View view5 = this.Z;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
            view5 = null;
        }
        view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda9
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                a0.e(this.f$0, view6, z);
            }
        });
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
        } else {
            recyclerView = recyclerView2;
        }
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.addOnScrollListener(new com.onetrust.otpublishers.headless.cmp.ui.helper.i());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public final Integer f() {
        Button button;
        String str = this.B;
        if (str == null) {
            button = null;
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != 65480) {
                if (iHashCode != 71252) {
                    if (iHashCode != 77024) {
                        if (iHashCode == 82798 && str.equals("S_Z")) {
                            button = this.y;
                            if (button == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                                button = null;
                            }
                        } else {
                            button = null;
                        }
                    } else if (str.equals("M_R")) {
                        button = this.x;
                        if (button == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                            button = null;
                        }
                    } else {
                        button = null;
                    }
                } else if (str.equals("G_L")) {
                    button = this.w;
                    if (button == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                        button = null;
                    }
                } else {
                    button = null;
                }
            } else if (str.equals("A_F")) {
                button = this.v;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button = null;
                }
            } else {
                button = null;
            }
        }
        if (button != null) {
            return Integer.valueOf(button.getId());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    public final void g() {
        ViewOnKeyListenerC0133k viewOnKeyListenerC0133k;
        View view;
        View viewFindFocus;
        T t;
        if (StringsKt.equals(OTVendorListMode.IAB, this.C, true) && (t = this.q) != null) {
            View view2 = t.getView();
            if (view2 != null) {
                viewFindFocus = view2.findFocus();
            } else {
                viewFindFocus = null;
            }
        } else if (!StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true) || (viewOnKeyListenerC0133k = this.r) == null || (view = viewOnKeyListenerC0133k.getView()) == null) {
            viewFindFocus = null;
        } else {
            viewFindFocus = view.findFocus();
        }
        if (viewFindFocus != null) {
            this.Q = viewFindFocus;
        }
    }

    public final void h() {
        ViewOnKeyListenerC0133k viewOnKeyListenerC0133k;
        this.D = true;
        if (StringsKt.equals(OTVendorListMode.IAB, this.C, true)) {
            T t = this.q;
            if (t != null) {
                t.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda15
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        a0.a(this.f$0, lifecycleOwner, event);
                    }
                });
            }
        } else if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true) && (viewOnKeyListenerC0133k = this.r) != null) {
            viewOnKeyListenerC0133k.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda16
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    a0.b(this.f$0, lifecycleOwner, event);
                }
            });
        }
        Button button = this.u;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button = null;
        }
        button.clearFocus();
        Button button3 = this.t;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button3 = null;
        }
        button3.clearFocus();
        Button button4 = this.s;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
        } else {
            button2 = button4;
        }
        button2.clearFocus();
    }

    public final void i() {
        ViewOnKeyListenerC0133k viewOnKeyListenerC0133k;
        this.D = true;
        View view = this.Q;
        Button button = null;
        if (view != null) {
            view.requestFocus();
            View view2 = this.Q;
            if (view2 != null) {
                view2.sendAccessibilityEvent(8);
            }
            this.Q = null;
        } else {
            this.Q = null;
            if (StringsKt.equals(OTVendorListMode.IAB, this.C, true)) {
                T t = this.q;
                if (t != null) {
                    t.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda11
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            a0.c(this.f$0, lifecycleOwner, event);
                        }
                    });
                }
            } else if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true) && (viewOnKeyListenerC0133k = this.r) != null) {
                viewOnKeyListenerC0133k.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda12
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        a0.d(this.f$0, lifecycleOwner, event);
                    }
                });
            }
        }
        Button button2 = this.u;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            button2 = null;
        }
        button2.clearFocus();
        Button button3 = this.t;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
            button3 = null;
        }
        button3.clearFocus();
        Button button4 = this.s;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
        } else {
            button = button4;
        }
        button.clearFocus();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    public final void j() throws JSONException {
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
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            Button button2 = this.v;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            } else {
                button = button2;
            }
            button.requestFocus();
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        String string = jSONArrayNames.getString(0);
        Intrinsics.checkNotNull(string);
        b(0, string);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[Catch: JSONException -> 0x006a, TryCatch #0 {JSONException -> 0x006a, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x000b, B:8:0x0015, B:10:0x0019, B:11:0x001f, B:13:0x0025, B:15:0x0029, B:16:0x002d, B:21:0x003d, B:23:0x0041, B:25:0x0049, B:27:0x0059, B:28:0x005c, B:30:0x0066, B:17:0x0031, B:19:0x0035, B:20:0x0039), top: B:35:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0035 A[Catch: JSONException -> 0x006a, TryCatch #0 {JSONException -> 0x006a, blocks: (B:2:0x0000, B:4:0x0005, B:5:0x000b, B:8:0x0015, B:10:0x0019, B:11:0x001f, B:13:0x0025, B:15:0x0029, B:16:0x002d, B:21:0x003d, B:23:0x0041, B:25:0x0049, B:27:0x0059, B:28:0x005c, B:30:0x0066, B:17:0x0031, B:19:0x0035, B:20:0x0039), top: B:35:0x0000 }] */
    public final void k() {
        View view;
        try {
            Button button = this.t;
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
                Button button2 = this.u;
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
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            } else {
                imageView = imageView2;
            }
            imageView.setNextFocusUpId(R$id.ot_vl_back);
            if (StringsKt.equals(OTVendorListMode.IAB, this.C, true)) {
                p();
            }
            if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true)) {
                o();
            }
        } catch (JSONException e2) {
            OTLogger.c("TVVendorList", "error while populating VL fields" + e2.getMessage());
        }
    }

    public final void l() {
        this.O = a.OTHER;
        final RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.scrollToPosition(this.L);
        recyclerView.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                a0.a(recyclerView, this);
            }
        }, 500L);
    }

    public final void n() {
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.e0;
        Context context = this.a;
        Button button = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        aVar.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.a.d(context)) {
            View view = this.W;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("focusRedirectorViewForRVItems");
                view = null;
            }
            view.setVisibility(0);
            View view2 = this.X;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorViewForDetailsPage");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.Y;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftFocusRedirectorViewForDetailsPage");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.Z;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFocusRedirectorView");
                view4 = null;
            }
            view4.setVisibility(0);
            if (!this.P) {
                Button button2 = this.s;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                    button2 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button2, R$id.vl_accessibility_focus_bridge_right);
                Button button3 = this.t;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button3, R$id.vl_accessibility_focus_bridge_right);
                Button button4 = this.u;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                } else {
                    button = button4;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button, R$id.vl_accessibility_focus_bridge_right);
                return;
            }
            View view5 = this.U;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            Button button5 = this.s;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button5 = null;
            }
            button5.setNextFocusUpId(R$id.vl_accessibility_focus_bridge_right);
            Button button6 = this.t;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button6 = null;
            }
            button6.setNextFocusUpId(R$id.vl_accessibility_focus_bridge_right);
            Button button7 = this.u;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
            } else {
                button = button7;
            }
            button.setNextFocusUpId(R$id.vl_accessibility_focus_bridge_right);
        }
    }

    public final void o() throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        OTVendorUtils oTVendorUtils = this.l;
        if (oTVendorUtils == null || (oTPublishersHeadlessSDK = this.b) == null) {
            return;
        }
        FragmentActivity fragmentActivity = this.a;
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
            aVar2.i = this.a0;
        }
        if (aVar2 != null) {
            aVar2.j = this.P;
        }
        if (aVar2 != null) {
            aVar2.k = new c();
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar3 = this.n;
        if (aVar3 != null) {
            aVar3.b();
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.setAdapter(this.n);
        TextView textView = this.p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = this.b0;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{a2 != null ? a2.i : null, a2 != null ? a2.k : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        a();
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
        JSONObject vendorListUI = oTPublishersHeadlessSDK2 != null ? oTPublishersHeadlessSDK2.getVendorListUI(OTVendorListMode.GOOGLE) : null;
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        String string = jSONArrayNames.getString(0);
        Intrinsics.checkNotNull(string);
        b(0, string);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public final void onCreate(Bundle bundle) {
        Unit unit;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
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
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.f fVarA = com.onetrust.otpublishers.headless.cmp.ui.tv.d.a(context);
        this.a0 = fVarA != null ? fVarA.k : null;
        Context context2 = this.a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        JSONObject jSONObjectB = com.onetrust.otpublishers.headless.cmp.ui.tv.d.b(context2);
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                    z2 = false;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
                z2 = false;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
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
        this.b0 = jSONObjectB != null ? new com.onetrust.otpublishers.headless.cmp.d(22, context2).a(jSONObjectB, jSONObject, false) : null;
        this.f = com.onetrust.otpublishers.headless.cmp.ui.tv.datautils.a.a();
        this.A = new ArrayList<>();
        this.B = "A_F";
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                a0.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return a0.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x049b A[PHI: r4
  0x049b: PHI (r4v15 android.view.View) = (r4v7 android.view.View), (r4v11 android.view.View), (r4v13 android.view.View), (r4v61 android.view.View) binds: [B:212:0x04d0, B:209:0x04c8, B:199:0x04ae, B:189:0x0493] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:211:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:213:0x04d2  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        View view2;
        LinearLayout linearLayout;
        Button button;
        Button button2;
        Button button3;
        View view3;
        Button button4;
        Button button5;
        Button button6;
        int id;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.h hVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        int i = R$layout.ot_vendor_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        this.K = viewInflate;
        Context context2 = this.a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.preference.a aVar = new com.onetrust.otpublishers.headless.cmp.preference.a(context2);
        ContextWrapper contextWrapper = this.a;
        if (contextWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            contextWrapper = null;
        }
        this.c0 = aVar.a(contextWrapper);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.tv_grp_list);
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
        View viewFindViewById = viewInflate.findViewById(R$id.tv_vl_main_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_btn_vl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.ot_vl_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (ImageView) viewFindViewById3;
        this.I = (ImageView) viewInflate.findViewById(R$id.ot_tv_vl_logo);
        this.J = (RelativeLayout) viewInflate.findViewById(R$id.ot_vl_back_button_container);
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_vl_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.p = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_btn_vl_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.s = (Button) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.tv_btn_vl_accept);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.t = (Button) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.tv_btn_vl_reject);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.u = (Button) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.ot_vl_tv_filter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        ImageButton imageButton = (ImageButton) viewFindViewById8;
        this.z = imageButton;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton = null;
        }
        imageButton.setVisibility((this.c0 || (a2 = this.b0) == null || (hVar = a2.B) == null) ? 0 : hVar.d);
        View viewFindViewById9 = viewInflate.findViewById(R$id.ot_tv_alphabet_a_f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.v = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.ot_tv_alphabet_g_l);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.w = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.ot_tv_alphabet_m_r);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.x = (Button) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.ot_tv_alphabet_s_z);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.y = (Button) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.ot_vl_button_div);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.o = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.ot_tv_vl_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.H = (Button) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.ot_tv_vl_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.G = (ImageButton) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.F = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R$id.vl_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.W = viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R$id.vl_accessibility_focus_bridge_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.Y = viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R$id.vl_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.X = viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R$id.vl_list_filter_accessibility_focus_bridge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.Z = viewFindViewById20;
        this.R = (LinearLayout) viewInflate.findViewById(R$id.tv_btn_vl_layout_bottom);
        this.S = viewInflate.findViewById(R$id.vl_button_layout_bottom_divider);
        this.T = (LinearLayout) viewInflate.findViewById(R$id.vl_bottom_container);
        this.U = viewInflate.findViewById(R$id.vl_accessibility_focus_bridge_down);
        this.V = (FrameLayout) viewInflate.findViewById(R$id.ot_vl_detail_container);
        ImageButton imageButton2 = this.z;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton2, R$id.ot_vl_tv_filter);
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageView, R$id.ot_vl_back);
        ImageButton imageButton3 = this.G;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton3, R$id.ot_tv_vl_close);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
        if (uVar != null) {
            this.P = Intrinsics.areEqual(uVar.c0, "bottom");
        }
        d();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a3 = this.b0;
        if (a3 != null) {
            String str = a3.a;
            a3.s.getClass();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.a0;
            if (uVar2 != null) {
                C0150c c0150c = uVar2.L;
                Intrinsics.checkNotNullExpressionValue(c0150c, "getConfirmMyChoiceProperty(...)");
                String str2 = c0150c.b;
                String str3 = c0150c.c;
                Button button7 = this.s;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                    button7 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c, button7);
                C0150c c0150c2 = uVar2.J;
                Intrinsics.checkNotNullExpressionValue(c0150c2, "getAcceptAllButtonProperty(...)");
                Button button8 = this.t;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                    button8 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c2, button8);
                C0150c c0150c3 = uVar2.K;
                Intrinsics.checkNotNullExpressionValue(c0150c3, "getRejectAllButtonProperty(...)");
                Button button9 = this.u;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                    button9 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c3, button9);
                C0150c c0150c4 = uVar2.L;
                Intrinsics.checkNotNullExpressionValue(c0150c4, "getConfirmMyChoiceProperty(...)");
                String str4 = c0150c4.d;
                if (str4 == null || str4.length() == 0) {
                    Button button10 = this.v;
                    if (button10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                        button10 = null;
                    }
                    a(str2, str3, button10, uVar2);
                    Button button11 = this.w;
                    if (button11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                        button11 = null;
                    }
                    a(str2, str3, button11, uVar2);
                    Button button12 = this.x;
                    if (button12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                        button12 = null;
                    }
                    a(str2, str3, button12, uVar2);
                    Button button13 = this.y;
                    if (button13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                        button13 = null;
                    }
                    a(str2, str3, button13, uVar2);
                    ImageButton imageButton4 = this.z;
                    if (imageButton4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                        imageButton4 = null;
                    }
                    a(str2, str3, imageButton4, uVar2);
                } else {
                    Button button14 = this.v;
                    if (button14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                        button14 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button14, false, c0150c4, uVar2.O);
                    Button button15 = this.w;
                    if (button15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                        button15 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button15, false, c0150c4, uVar2.O);
                    Button button16 = this.x;
                    if (button16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                        button16 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button16, false, c0150c4, uVar2.O);
                    Button button17 = this.y;
                    if (button17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                        button17 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button17, false, c0150c4, uVar2.O);
                    ImageButton imageButton5 = this.z;
                    if (imageButton5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                        imageButton5 = null;
                    }
                    ImageButton imageButton6 = this.z;
                    if (imageButton6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                        imageButton6 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) imageButton5, a(imageButton6), c0150c4, uVar2.O);
                }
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
                view4.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, uVar2.O.a));
                C0151d c0151d = uVar2.M;
                Intrinsics.checkNotNullExpressionValue(c0151d, "getCloseButtonProperty(...)");
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.a0;
                String str5 = (uVar3 == null || (c2 = uVar3.y) == null) ? null : c2.c;
                TextView textView = this.p;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView = null;
                }
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str5));
                View view5 = this.o;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                    view5 = null;
                }
                view5.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str5));
                ImageButton imageButton7 = this.G;
                if (imageButton7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton7 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, (ImageView) imageButton7, str5);
                ImageButton imageButton8 = this.G;
                if (imageButton8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton8 = null;
                }
                imageButton8.setVisibility(c0151d.h.c);
                TextView textView2 = this.F;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                    textView2 = null;
                }
                ImageButton imageButton9 = this.G;
                if (imageButton9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton9 = null;
                }
                textView2.setVisibility(imageButton9.getVisibility());
                String strB = c0151d.h.b();
                ImageButton imageButton10 = this.G;
                if (imageButton10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton10 = null;
                }
                if (imageButton10.getVisibility() == 0 && strB != null && strB.length() != 0) {
                    ImageButton imageButton11 = this.G;
                    if (imageButton11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton11 = null;
                    }
                    imageButton11.setContentDescription(strB);
                    TextView textView3 = this.F;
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
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, imageView2, str5);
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
                imageView4.setContentDescription(uVar2.Z.b());
                TextView textView4 = this.F;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIconLabel");
                    textView4 = null;
                }
                textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str5));
                String str6 = c0151d.i.g;
                if (!com.onetrust.otpublishers.headless.Internal.d.a(str6)) {
                    Button button18 = this.H;
                    if (button18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button18 = null;
                    }
                    button18.setText(str6);
                    Button button19 = this.H;
                    if (button19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button19 = null;
                    }
                    button19.setVisibility(0);
                    if (c0151d.g) {
                        String str7 = c0151d.i.c;
                        Button button20 = this.H;
                        if (button20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button20 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button20, str7, str);
                    } else {
                        C0150c c0150c5 = c0151d.i;
                        Button button21 = this.H;
                        if (button21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button21 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c5, button21);
                    }
                }
                TextView textView5 = this.p;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView5 = null;
                }
                textView5.setVisibility(0);
                a(uVar2);
                a();
                com.onetrust.otpublishers.headless.accessibility.a aVar2 = this.e0;
                Context context3 = this.a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                aVar2.getClass();
                boolean zB = com.onetrust.otpublishers.headless.accessibility.a.b(context3);
                ImageButton imageButton12 = this.G;
                if (imageButton12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton12 = null;
                }
                if (imageButton12.getVisibility() == 0) {
                    view = this.G;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        view2 = null;
                    } else {
                        view2 = view;
                    }
                } else {
                    Button button22 = this.H;
                    if (button22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button22 = null;
                    }
                    if (button22.getVisibility() == 0) {
                        view = this.H;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            view2 = null;
                        } else {
                            view2 = view;
                        }
                    } else if (zB) {
                        TextView textView6 = this.p;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                            textView6 = null;
                        }
                        if (textView6 == null || textView6.getVisibility() != 0) {
                            view = this.G;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                                view2 = null;
                            } else {
                                view2 = view;
                            }
                        } else {
                            view = this.p;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                                view2 = null;
                            } else {
                                view2 = view;
                            }
                        }
                    } else {
                        view = this.G;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                            view2 = null;
                        } else {
                            view2 = view;
                        }
                    }
                }
                if (!zB) {
                    ImageView imageView5 = this.i;
                    if (imageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                        imageView5 = null;
                    }
                    ImageButton imageButton13 = this.G;
                    if (imageButton13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton13 = null;
                    }
                    if (imageButton13.getVisibility() == 0) {
                        ImageButton imageButton14 = this.G;
                        if (imageButton14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                            imageButton14 = null;
                        }
                        id = imageButton14.getId();
                    } else {
                        Button button23 = this.H;
                        if (button23 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button23 = null;
                        }
                        if (button23.getVisibility() == 0) {
                            Button button24 = this.H;
                            if (button24 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                                button24 = null;
                            }
                            id = button24.getId();
                        } else {
                            ImageView imageView6 = this.i;
                            if (imageView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                                imageView6 = null;
                            }
                            id = imageView6.getId();
                        }
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageView5, id);
                    ImageButton imageButton15 = this.G;
                    if (imageButton15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton15 = null;
                    }
                    if (imageButton15.getVisibility() == 0) {
                        ImageButton imageButton16 = this.G;
                        if (imageButton16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                            imageButton16 = null;
                        }
                        ImageView imageView7 = this.i;
                        if (imageView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                            imageView7 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton16, imageView7.getId());
                    }
                    Button button25 = this.H;
                    if (button25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button25 = null;
                    }
                    if (button25.getVisibility() == 0) {
                        Button button26 = this.H;
                        if (button26 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button26 = null;
                        }
                        ImageView imageView8 = this.i;
                        if (imageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                            imageView8 = null;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button26, imageView8.getId());
                    }
                }
                if (this.P) {
                    ImageButton imageButton17 = this.G;
                    if (imageButton17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton17 = null;
                    }
                    if (imageButton17.getVisibility() == 0) {
                        ImageButton imageButton18 = this.G;
                        if (imageButton18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                            imageButton18 = null;
                        }
                        imageButton18.setNextFocusDownId(R$id.tv_vd_card_consent);
                    }
                    Button button27 = this.H;
                    if (button27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button27 = null;
                    }
                    if (button27.getVisibility() == 0) {
                        Button button28 = this.H;
                        if (button28 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button28 = null;
                        }
                        button28.setNextFocusDownId(R$id.tv_vd_card_consent);
                    }
                    LinearLayout linearLayout3 = this.h;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                        linearLayout3 = null;
                    }
                    linearLayout3.setVisibility(8);
                    LinearLayout linearLayout4 = this.T;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    View view6 = this.S;
                    if (view6 != null) {
                        view6.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str5));
                        Unit unit = Unit.INSTANCE;
                    }
                    Button button29 = this.s;
                    if (button29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                        button29 = null;
                    }
                    ViewParent parent = button29.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        Button button30 = this.s;
                        if (button30 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                            button30 = null;
                        }
                        viewGroup2.removeView(button30);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    Button button31 = this.t;
                    if (button31 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                        button31 = null;
                    }
                    ViewParent parent2 = button31.getParent();
                    ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    if (viewGroup3 != null) {
                        Button button32 = this.t;
                        if (button32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                            button32 = null;
                        }
                        viewGroup3.removeView(button32);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    Button button33 = this.u;
                    if (button33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                        button33 = null;
                    }
                    ViewParent parent3 = button33.getParent();
                    ViewGroup viewGroup4 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                    if (viewGroup4 != null) {
                        Button button34 = this.u;
                        if (button34 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                            button34 = null;
                        }
                        viewGroup4.removeView(button34);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    LinearLayout linearLayout5 = this.R;
                    if (linearLayout5 != null) {
                        List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                        Button button35 = this.s;
                        if (button35 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                            button4 = null;
                        } else {
                            button4 = button35;
                        }
                        Button button36 = this.t;
                        if (button36 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                            button5 = null;
                        } else {
                            button5 = button36;
                        }
                        Button button37 = this.u;
                        if (button37 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                            button6 = null;
                        } else {
                            button6 = button37;
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.a0;
                        Resources resources = getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout5, button4, button5, button6, uVar4, resources);
                    }
                    FrameLayout frameLayout = this.V;
                    if (frameLayout != null) {
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                        if (layoutParams2 != null) {
                            layoutParams2.weight = 75.0f;
                        }
                        frameLayout.setLayoutParams(layoutParams2);
                        Unit unit5 = Unit.INSTANCE;
                    }
                } else {
                    LinearLayout linearLayout6 = this.h;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                        linearLayout6 = null;
                    }
                    linearLayout6.setVisibility(0);
                    LinearLayout linearLayout7 = this.T;
                    if (linearLayout7 != null) {
                        linearLayout7.setVisibility(8);
                    }
                    List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                    LinearLayout linearLayout8 = this.h;
                    if (linearLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pcButtonLyt");
                        linearLayout = null;
                    } else {
                        linearLayout = linearLayout8;
                    }
                    Button button38 = this.s;
                    if (button38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                        button = null;
                    } else {
                        button = button38;
                    }
                    Button button39 = this.t;
                    if (button39 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                        button2 = null;
                    } else {
                        button2 = button39;
                    }
                    Button button40 = this.u;
                    if (button40 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                        button3 = null;
                    } else {
                        button3 = button40;
                    }
                    View view7 = this.o;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buttonDivider");
                        view3 = null;
                    } else {
                        view3 = view7;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.a0;
                    Resources resources2 = getResources();
                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                    com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout, button, button2, button3, view2, view3, uVar5, resources2);
                }
            }
        }
        k();
        return viewInflate;
    }

    public final void onDestroyView() {
        Runnable runnable = this.N;
        if (runnable != null) {
            this.M.removeCallbacks(runnable);
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.e0;
        AccessibilityManager accessibilityManager = this.d0;
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.f0;
        aVar.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a(accessibilityManager, accessibilityStateChangeListener);
        this.d0 = null;
        this.K = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ImageView imageView;
        C0150c c0150c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        ImageView imageView2;
        C0151d c0151d;
        C0151d c0151d2;
        ImageView imageView3;
        C0150c c0150c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3;
        ImageView imageView4;
        C0150c c0150c3;
        ImageView imageView5;
        C0150c c0150c4;
        ImageView imageView6;
        C0150c c0150c5;
        ImageView imageView7;
        C0150c c0150c6;
        ImageView imageView8;
        C0150c c0150c7;
        Intrinsics.checkNotNullParameter(view, "v");
        if (z && (view.getId() == R$id.tv_btn_vl_confirm || view.getId() == R$id.tv_btn_vl_accept || view.getId() == R$id.tv_btn_vl_reject)) {
            this.O = a.BUTTONS;
        }
        String str = null;
        if (view.getId() == R$id.tv_btn_vl_confirm) {
            Button button = this.s;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                button = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, uVar != null ? uVar.L : null);
        }
        if (view.getId() == R$id.tv_btn_vl_reject) {
            Button button2 = this.u;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.a0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button2, uVar2 != null ? uVar2.K : null);
        }
        if (view.getId() == R$id.tv_btn_vl_accept) {
            Button button3 = this.t;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.a0;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button3, uVar3 != null ? uVar3.J : null);
        }
        if (view.getId() == R$id.ot_tv_alphabet_a_f) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.a0;
            if (uVar4 != null && (c0150c7 = uVar4.L) != null) {
                Button button4 = this.v;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button4 = null;
                }
                a(z, button4, c0150c7);
            }
            if (z && (imageView8 = this.I) != null) {
                imageView8.setImportantForAccessibility(2);
            }
        }
        if (view.getId() == R$id.ot_tv_alphabet_g_l) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.a0;
            if (uVar5 != null && (c0150c6 = uVar5.L) != null) {
                Button button5 = this.w;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button5 = null;
                }
                a(z, button5, c0150c6);
            }
            if (z && (imageView7 = this.I) != null) {
                imageView7.setImportantForAccessibility(2);
            }
        }
        if (view.getId() == R$id.ot_tv_alphabet_m_r) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = this.a0;
            if (uVar6 != null && (c0150c5 = uVar6.L) != null) {
                Button button6 = this.x;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button6 = null;
                }
                a(z, button6, c0150c5);
            }
            if (z && (imageView6 = this.I) != null) {
                imageView6.setImportantForAccessibility(2);
            }
        }
        if (view.getId() == R$id.ot_tv_alphabet_s_z) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = this.a0;
            if (uVar7 != null && (c0150c4 = uVar7.L) != null) {
                Button button7 = this.y;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button7 = null;
                }
                a(z, button7, c0150c4);
            }
            if (z && (imageView5 = this.I) != null) {
                imageView5.setImportantForAccessibility(2);
            }
        }
        if (view.getId() == R$id.ot_vl_tv_filter) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = this.a0;
            if (uVar8 != null && (c0150c3 = uVar8.L) != null) {
                ImageButton imageButton = this.z;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton = null;
                }
                a(z, imageButton, c0150c3);
            }
            if (z && (imageView4 = this.I) != null) {
                imageView4.setImportantForAccessibility(2);
            }
        }
        if (view.getId() == R$id.ot_vl_back) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = this.a0;
            if (uVar9 != null && (c0150c2 = uVar9.L) != null) {
                ImageView imageView9 = this.i;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                    imageView9 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar10 = this.a0;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c2, imageView9, (uVar10 == null || (c3 = uVar10.y) == null) ? null : c3.c);
            }
            if (z && (imageView3 = this.I) != null) {
                imageView3.setImportantForAccessibility(1);
            }
        }
        if (view.getId() == R$id.ot_tv_vl_close_button) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar11 = this.a0;
            C0150c c0150c8 = (uVar11 == null || (c0151d2 = uVar11.M) == null) ? null : c0151d2.i;
            if (uVar11 == null || (c0151d = uVar11.M) == null || !c0151d.g) {
                Button button8 = this.H;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button8 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button8, c0150c8);
            } else if (c0150c8 != null) {
                Button button9 = this.H;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button9 = null;
                }
                String str2 = c0150c8.c;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar12 = this.a0;
                String str3 = uVar12 != null ? uVar12.a : null;
                if (z) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(true, button9, c0150c8);
                    button9.setPaintFlags(button9.getPaintFlags() | 8);
                } else {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button9, str2, str3);
                }
            }
            if (z && (imageView2 = this.I) != null) {
                imageView2.setImportantForAccessibility(1);
            }
        }
        if (view.getId() == R$id.ot_tv_vl_close) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar13 = this.a0;
            if (uVar13 != null && (c0150c = uVar13.L) != null) {
                ImageButton imageButton2 = this.G;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton2 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar14 = this.a0;
                if (uVar14 != null && (c2 = uVar14.y) != null) {
                    str = c2.c;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton2, str);
            }
            if (!z || (imageView = this.I) == null) {
                return;
            }
            imageView.setImportantForAccessibility(1);
        }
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
        ViewOnKeyListenerC0133k viewOnKeyListenerC0133k = null;
        ImageView imageView = null;
        Button button = null;
        if (view.getId() == R$id.ot_vl_back && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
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
        if (view.getId() == R$id.tv_btn_vl_confirm && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            c(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
            return true;
        }
        boolean z = this.P;
        if ((view.getId() == R$id.tv_btn_vl_accept || view.getId() == R$id.tv_btn_vl_reject || view.getId() == R$id.tv_btn_vl_confirm) && ((com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 24 && !z) || (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 25 && z))) {
            if (this.D) {
                View view2 = this.Q;
                if (view2 != null) {
                    view2.requestFocus();
                    this.Q = null;
                } else {
                    if (StringsKt.equals(OTVendorListMode.IAB, this.C, true)) {
                        if (this.q == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                        }
                        T t = this.q;
                        if (t == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                            t = null;
                        }
                        t.d();
                    }
                    if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true)) {
                        if (this.r == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                        }
                        ViewOnKeyListenerC0133k viewOnKeyListenerC0133k2 = this.r;
                        if (viewOnKeyListenerC0133k2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                        } else {
                            viewOnKeyListenerC0133k = viewOnKeyListenerC0133k2;
                        }
                        viewOnKeyListenerC0133k.b();
                    }
                }
            } else {
                if (StringsKt.equals(OTVendorListMode.IAB, this.C, true) && (kVar = this.m) != null) {
                    kVar.notifyDataSetChanged();
                }
                if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true) && (aVar = this.n) != null) {
                    aVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == R$id.tv_btn_vl_accept && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            c(31, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
            return true;
        }
        if (view.getId() == R$id.tv_btn_vl_reject && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            c(32, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
            return true;
        }
        if (view.getId() == R$id.ot_vl_tv_filter && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            m();
            return true;
        }
        if (view.getId() == R$id.ot_tv_vl_close_button && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, this.f);
            return true;
        }
        if (view.getId() == R$id.ot_tv_vl_close && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CLOSE, this.f);
            return true;
        }
        if (view.getId() == R$id.ot_tv_alphabet_a_f && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button2 = this.v;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button2 = null;
            }
            a("A_F", button2);
        }
        if (view.getId() == R$id.ot_tv_alphabet_g_l && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button3 = this.w;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button3 = null;
            }
            a("G_L", button3);
        }
        if (view.getId() == R$id.ot_tv_alphabet_m_r && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            Button button4 = this.x;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button4 = null;
            }
            a("M_R", button4);
        }
        if (view.getId() != R$id.ot_tv_alphabet_s_z || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        Button button5 = this.y;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
        } else {
            button = button5;
        }
        a("S_Z", button);
        return false;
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
        if (uVar == null || (str = uVar.a) == null) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, context);
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.e0;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            fragmentActivity = null;
        }
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = this.f0;
        aVar.getClass();
        this.d0 = com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, accessibilityStateChangeListener);
        com.onetrust.otpublishers.headless.accessibility.a aVar2 = this.e0;
        Context context3 = this.a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context2 = context3;
        }
        aVar2.getClass();
        a(com.onetrust.otpublishers.headless.accessibility.a.b(context2));
    }

    public final void p() throws JSONException {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        FragmentActivity fragmentActivity;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B b2;
        OTVendorUtils oTVendorUtils = this.l;
        if (oTVendorUtils == null || (oTPublishersHeadlessSDK = this.b) == null) {
            return;
        }
        boolean z = this.k;
        HashMap map = this.j;
        FragmentActivity fragmentActivity2 = this.a;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            fragmentActivity = null;
        } else {
            fragmentActivity = fragmentActivity2;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = this.b0;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k(oTVendorUtils, this, oTPublishersHeadlessSDK, z, map, fragmentActivity, (a2 == null || (b2 = a2.v) == null) ? null : b2.k);
        this.m = kVar;
        kVar.o = new d();
        kVar.a = oTVendorUtils;
        kVar.l = this.a0;
        kVar.m = this.P;
        kVar.n = new e();
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar2 = this.m;
        if (kVar2 != null) {
            kVar2.c();
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST);
            recyclerView = null;
        }
        recyclerView.setAdapter(this.m);
        TextView textView = this.p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a3 = this.b0;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{a3 != null ? a3.i : null, a3 != null ? a3.j : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        a();
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    public static final void a(a0 a0Var, DialogInterface dialogInterface) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.v vVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ?? r3 = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) a0Var.getActivity(), "OT_VENDOR_LISTonCreateDialog")) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(a0Var.requireActivity(), (BottomSheetDialog) r3);
        }
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = a0Var.b0;
        String str = String.format("%s - %s", Arrays.copyOf(new Object[]{(a2 == null || (vVar = a2.z) == null || (c2 = vVar.a) == null) ? null : c2.e, a2 != null ? a2.j : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        r3.setTitle(str);
    }

    public final void m() {
        HashMap map = this.j;
        String str = this.C;
        boolean z = this.c0;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG, "fragmentTag");
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(str, "vendorMode");
        Z z2 = new Z();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        z2.setArguments(bundle);
        Intrinsics.checkNotNullParameter(this, "actionListener");
        z2.c = this;
        z2.e = map;
        z2.s = str;
        z2.t = z;
        Z.u = this.b0;
        Z.v = this.a0;
        z2.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
    }

    public final void e() {
        Button button = null;
        if (Intrinsics.areEqual(this.B, "A_F")) {
            Button button2 = this.v;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            } else {
                button = button2;
            }
            button.requestFocus();
            return;
        }
        if (Intrinsics.areEqual(this.B, "G_L")) {
            Button button3 = this.w;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            } else {
                button = button3;
            }
            button.requestFocus();
            return;
        }
        if (Intrinsics.areEqual(this.B, "M_R")) {
            Button button4 = this.x;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            } else {
                button = button4;
            }
            button.requestFocus();
            return;
        }
        if (Intrinsics.areEqual(this.B, "S_Z")) {
            Button button5 = this.y;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button5;
            }
            button.requestFocus();
        }
    }

    public static final void b(a0 a0Var, View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from Button section.");
            if (!a0Var.D && a0Var.O == a.BUTTONS) {
                if (StringsKt.equals(OTVendorListMode.IAB, a0Var.C, true) && (kVar = a0Var.m) != null) {
                    kVar.notifyDataSetChanged();
                }
                if (StringsKt.equals(OTVendorListMode.GOOGLE, a0Var.C, true) && (aVar = a0Var.n) != null) {
                    aVar.notifyDataSetChanged();
                }
            } else {
                a0Var.D = true;
                a0Var.i();
            }
            a0Var.O = a.OTHER;
        }
    }

    public final void c(int i, String str) {
        B b2 = this.c;
        if (b2 != null) {
            b2.a(i);
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(getActivity(), this.b, this.d, str, this.f);
        }
    }

    public static final void c(a0 a0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            T t = a0Var.q;
            if (t == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                t = null;
            }
            t.e();
        }
    }

    public static final void e(a0 a0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            Button button = null;
            a0Var.Q = null;
            Button button2 = a0Var.u;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                button2 = null;
            }
            button2.clearFocus();
            Button button3 = a0Var.t;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                button3 = null;
            }
            button3.clearFocus();
            Button button4 = a0Var.s;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
            } else {
                button = button4;
            }
            button.clearFocus();
        }
    }

    public final void c() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        ImageView imageView = this.i;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a0.a(this.f$0);
            }
        });
        ImageView imageView3 = this.i;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
        imageView3.setContentDescription((uVar == null || (jVar = uVar.Z) == null) ? null : jVar.b());
        ImageView imageView4 = this.i;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setAccessibilityDelegate(new b());
    }

    public static final boolean a(a0 a0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 23) {
            return false;
        }
        ImageView imageView = a0Var.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlBack");
            imageView = null;
        }
        imageView.setImportantForAccessibility(2);
        a0Var.dismiss();
        return true;
    }

    public final void a(boolean z) {
        ImageView imageView;
        String strA;
        String str;
        Button button;
        Button button2;
        Button button3;
        Button button4;
        if (z) {
            com.onetrust.otpublishers.headless.accessibility.a aVar = this.e0;
            Context context = this.a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            aVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a(context) != null) {
                n();
                com.onetrust.otpublishers.headless.accessibility.a aVar2 = this.e0;
                ImageView imageView2 = this.I;
                aVar2.getClass();
                com.onetrust.otpublishers.headless.accessibility.a.a((View) imageView2, true);
                TextView textView = this.p;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView = null;
                }
                ViewCompat.setAccessibilityHeading(textView, true);
                com.onetrust.otpublishers.headless.accessibility.a aVar3 = this.e0;
                Context context2 = this.a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                aVar3.getClass();
                boolean zE = com.onetrust.otpublishers.headless.accessibility.a.e(context2);
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
                String str2 = uVar != null ? uVar.o : null;
                String str3 = uVar != null ? uVar.v : null;
                if (str3 == null) {
                    str3 = "Selected";
                } else {
                    Intrinsics.checkNotNull(str3);
                }
                String str4 = str3;
                if (str2 != null) {
                    Button button5 = this.v;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                        button = null;
                    } else {
                        button = button5;
                    }
                    com.onetrust.otpublishers.headless.accessibility.a aVar4 = this.e0;
                    Button button6 = this.v;
                    if (button6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                        button6 = null;
                    }
                    boolean zIsFocused = button6.isFocused();
                    Button button7 = this.v;
                    if (button7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                        button7 = null;
                    }
                    boolean zA = a(button7);
                    aVar4.getClass();
                    button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "A_F", zE, zIsFocused, zA, str4));
                    Button button8 = this.w;
                    if (button8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                        button2 = null;
                    } else {
                        button2 = button8;
                    }
                    com.onetrust.otpublishers.headless.accessibility.a aVar5 = this.e0;
                    Button button9 = this.w;
                    if (button9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                        button9 = null;
                    }
                    boolean zIsFocused2 = button9.isFocused();
                    Button button10 = this.w;
                    if (button10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                        button10 = null;
                    }
                    boolean zA2 = a(button10);
                    aVar5.getClass();
                    button2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "G_L", zE, zIsFocused2, zA2, str4));
                    Button button11 = this.x;
                    if (button11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                        button3 = null;
                    } else {
                        button3 = button11;
                    }
                    com.onetrust.otpublishers.headless.accessibility.a aVar6 = this.e0;
                    Button button12 = this.x;
                    if (button12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                        button12 = null;
                    }
                    boolean zIsFocused3 = button12.isFocused();
                    Button button13 = this.x;
                    if (button13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                        button13 = null;
                    }
                    boolean zA3 = a(button13);
                    aVar6.getClass();
                    button3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "M_R", zE, zIsFocused3, zA3, str4));
                    Button button14 = this.y;
                    if (button14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                        button4 = null;
                    } else {
                        button4 = button14;
                    }
                    com.onetrust.otpublishers.headless.accessibility.a aVar7 = this.e0;
                    Button button15 = this.y;
                    if (button15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                        button15 = null;
                    }
                    boolean zIsFocused4 = button15.isFocused();
                    Button button16 = this.y;
                    if (button16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                        button16 = null;
                    }
                    boolean zA4 = a(button16);
                    aVar7.getClass();
                    button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.a.a(str2, "S_Z", zE, zIsFocused4, zA4, str4));
                }
                ImageButton imageButton = this.z;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.a0;
                if (uVar2 == null || (str = uVar2.r) == null) {
                    strA = null;
                } else {
                    Intrinsics.checkNotNull(str);
                    com.onetrust.otpublishers.headless.accessibility.a aVar8 = this.e0;
                    ImageButton imageButton2 = this.z;
                    if (imageButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                        imageButton2 = null;
                    }
                    boolean zIsFocused5 = imageButton2.isFocused();
                    ImageButton imageButton3 = this.z;
                    if (imageButton3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                        imageButton3 = null;
                    }
                    boolean zA5 = a(imageButton3);
                    aVar8.getClass();
                    strA = com.onetrust.otpublishers.headless.accessibility.a.a(str, zE, zIsFocused5, zA5, str4);
                }
                imageButton.setContentDescription(strA);
                ImageButton imageButton4 = this.z;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton4 = null;
                }
                ImageButton imageButton5 = this.z;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton5 = null;
                }
                imageButton4.setSelected(a(imageButton5));
                c();
                Button button17 = this.t;
                if (button17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlAccept");
                    button17 = null;
                }
                button17.setAccessibilityDelegate(new e0(this));
                Button button18 = this.u;
                if (button18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlReject");
                    button18 = null;
                }
                button18.setAccessibilityDelegate(new f0(this));
                Button button19 = this.s;
                if (button19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVlConfirm");
                    button19 = null;
                }
                button19.setAccessibilityDelegate(new g0(this));
                Button button20 = this.H;
                if (button20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                    button20 = null;
                }
                button20.setAccessibilityDelegate(new h0(this));
                ImageButton imageButton6 = this.G;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton6 = null;
                }
                imageButton6.setAccessibilityDelegate(new i0(this));
                Button button21 = this.v;
                if (button21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                    button21 = null;
                }
                button21.setAccessibilityDelegate(new j0(this));
                Button button22 = this.w;
                if (button22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                    button22 = null;
                }
                button22.setAccessibilityDelegate(new k0(this));
                Button button23 = this.x;
                if (button23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                    button23 = null;
                }
                button23.setAccessibilityDelegate(new b0(this));
                Button button24 = this.y;
                if (button24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                    button24 = null;
                }
                button24.setAccessibilityDelegate(new c0(this));
                ImageButton imageButton7 = this.z;
                if (imageButton7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                    imageButton7 = null;
                }
                imageButton7.setAccessibilityDelegate(new d0(this));
                Context context3 = this.a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                Intrinsics.checkNotNullParameter(context3, "context");
                Object systemService = context3.getSystemService("uimode");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                    Context context4 = this.a;
                    if (context4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context4 = null;
                    }
                    Intrinsics.checkNotNullParameter(context4, "context");
                    Intrinsics.checkNotNullParameter(context4, "context");
                    Object systemService2 = context4.getSystemService("accessibility");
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
                    TextView textView2 = this.p;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                        textView2 = null;
                    }
                    ViewCompat.setAccessibilityHeading(textView2, true);
                    TextView textView3 = this.p;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                        textView3 = null;
                    }
                    sb.append(textView3.getText());
                    sb.append(". ");
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.a0;
                    sb.append(uVar3 != null ? uVar3.s : null);
                    accessibilityEventObtain.setContentDescription(sb);
                    accessibilityEventObtain.getText().add(sb);
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView3 = this.I;
        if (imageView3 != null && imageView3.hasFocus()) {
            ImageView imageView4 = this.i;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView = null;
            } else {
                imageView = imageView4;
            }
            imageView.requestFocus();
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar9 = this.e0;
        ImageView imageView5 = this.I;
        aVar9.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a((View) imageView5, false);
    }

    public final void b() {
        ArrayList<String> arrayList = this.A;
        if (arrayList != null) {
            arrayList.clear();
        }
        Button button = this.y;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            button = null;
        }
        button.setSelected(false);
        Button button3 = this.w;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            button3 = null;
        }
        button3.setSelected(false);
        Button button4 = this.x;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            button4 = null;
        }
        button4.setSelected(false);
        Button button5 = this.v;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            button5 = null;
        }
        button5.setSelected(false);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
        if (uVar != null) {
            C0150c c0150c = uVar.L;
            Intrinsics.checkNotNullExpressionValue(c0150c, "getConfirmMyChoiceProperty(...)");
            String str = c0150c.b;
            String str2 = c0150c.c;
            Button button6 = this.v;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                button6 = null;
            }
            a(str, str2, button6, uVar);
            String str3 = c0150c.b;
            String str4 = c0150c.c;
            Button button7 = this.w;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                button7 = null;
            }
            a(str3, str4, button7, uVar);
            String str5 = c0150c.b;
            String str6 = c0150c.c;
            Button button8 = this.x;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                button8 = null;
            }
            a(str5, str6, button8, uVar);
            String str7 = c0150c.b;
            String str8 = c0150c.c;
            Button button9 = this.y;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button2 = button9;
            }
            a(str7, str8, button2, uVar);
        }
    }

    public static final void b(a0 a0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            ViewOnKeyListenerC0133k viewOnKeyListenerC0133k = null;
            a0Var.Q = null;
            ViewOnKeyListenerC0133k viewOnKeyListenerC0133k2 = a0Var.r;
            if (viewOnKeyListenerC0133k2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
            } else {
                viewOnKeyListenerC0133k = viewOnKeyListenerC0133k2;
            }
            viewOnKeyListenerC0133k.b();
        }
    }

    public final void b(int i, final String str) {
        this.L = i;
        Runnable runnable = this.N;
        if (runnable != null) {
            this.M.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                a0.a(this.f$0, str);
            }
        };
        this.N = runnable2;
        Handler handler = this.M;
        Intrinsics.checkNotNull(runnable2);
        handler.postDelayed(runnable2, 200L);
    }

    public static final void d(a0 a0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from RV item section.");
            int i = a0Var.L;
            a0Var.D = true;
            a0Var.i();
        }
    }

    public static final void d(a0 a0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            ViewOnKeyListenerC0133k viewOnKeyListenerC0133k = a0Var.r;
            if (viewOnKeyListenerC0133k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                viewOnKeyListenerC0133k = null;
            }
            viewOnKeyListenerC0133k.c();
        }
    }

    public static final void a(a0 a0Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            a0Var.l();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    public final void a(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar) {
        Unit unit;
        ImageView imageView;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.m mVarS;
        OTConfiguration oTConfiguration;
        Drawable pcLogo;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        String proxyDomainURLString;
        Context context = null;
        if (uVar == null || (mVarS = uVar.s()) == null) {
            unit = null;
        } else {
            if (mVarS.d()) {
                Context context2 = this.a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                if (com.onetrust.otpublishers.headless.Internal.Network.b.a(context2)) {
                    String strB = mVarS.b();
                    try {
                        proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PCLogo(new URL(strB)));
                    } catch (MalformedURLException e2) {
                        OTLogger.c("TVVendorList", "Error while fetching Vendor List Logo using proxy: " + e2.getMessage());
                        proxyDomainURLString = null;
                    }
                    ImageView imageView5 = this.I;
                    if (imageView5 != null) {
                        com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ot, 10000, imageView5, proxyDomainURLString, strB, "Preference Center");
                    }
                    ImageView imageView6 = this.I;
                    if (imageView6 != null) {
                        imageView6.setVisibility(0);
                    }
                    ImageView imageView7 = this.I;
                    if (imageView7 != null) {
                        imageView7.setContentDescription(mVarS.a());
                    }
                } else {
                    Context context3 = this.a;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = null;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.Network.c.a(context3)) {
                        Context context4 = this.a;
                        if (context4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context4 = null;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Network.c.b(context4)) {
                            oTConfiguration = this.E;
                            if (oTConfiguration != null) {
                                pcLogo = oTConfiguration.getPcLogo();
                            } else {
                                pcLogo = null;
                            }
                            if (pcLogo != null) {
                                OTLogger.a("TVVendorList", "Device offline. Loading offline logo for Vendor List.");
                                imageView2 = this.I;
                                if (imageView2 != null) {
                                    OTConfiguration oTConfiguration2 = this.E;
                                    Intrinsics.checkNotNull(oTConfiguration2);
                                    imageView2.setImageDrawable(oTConfiguration2.getPcLogo());
                                }
                                imageView3 = this.I;
                                if (imageView3 != null) {
                                    imageView3.setVisibility(0);
                                }
                                imageView4 = this.I;
                                if (imageView4 != null) {
                                    imageView4.setContentDescription(mVarS.a());
                                }
                            }
                        }
                    } else {
                        oTConfiguration = this.E;
                        if (oTConfiguration != null) {
                            pcLogo = oTConfiguration.getPcLogo();
                        } else {
                            pcLogo = null;
                        }
                        if (pcLogo != null) {
                            OTLogger.a("TVVendorList", "Device offline. Loading offline logo for Vendor List.");
                            imageView2 = this.I;
                            if (imageView2 != null) {
                                OTConfiguration oTConfiguration3 = this.E;
                                Intrinsics.checkNotNull(oTConfiguration3);
                                imageView2.setImageDrawable(oTConfiguration3.getPcLogo());
                            }
                            imageView3 = this.I;
                            if (imageView3 != null) {
                                imageView3.setVisibility(0);
                            }
                            imageView4 = this.I;
                            if (imageView4 != null) {
                                imageView4.setContentDescription(mVarS.a());
                            }
                        }
                    }
                }
            } else {
                ImageView imageView8 = this.I;
                if (imageView8 != null) {
                    imageView8.setVisibility(8);
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null && (imageView = this.I) != null) {
            imageView.setVisibility(8);
        }
        com.onetrust.otpublishers.headless.accessibility.a aVar = this.e0;
        Context context5 = this.a;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context = context5;
        }
        aVar.getClass();
        boolean zB = com.onetrust.otpublishers.headless.accessibility.a.b(context);
        com.onetrust.otpublishers.headless.accessibility.a aVar2 = this.e0;
        ImageView imageView9 = this.I;
        aVar2.getClass();
        com.onetrust.otpublishers.headless.accessibility.a.a(imageView9, zB);
    }

    public final void a() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ImageView imageView = this.I;
        ImageButton imageButton = null;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ImageView imageView2 = this.i;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlBack");
                imageView2 = null;
            }
            if (imageView2.getVisibility() == 8) {
                layoutParams2.removeRule(17);
                layoutParams2.removeRule(8);
                layoutParams2.removeRule(6);
                layoutParams2.removeRule(10);
                layoutParams2.removeRule(20);
                layoutParams2.addRule(13, -1);
                layoutParams2.topMargin = 0;
                ImageView imageView3 = this.I;
                if (imageView3 != null) {
                    imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            } else {
                layoutParams2.removeRule(20);
                layoutParams2.removeRule(8);
                layoutParams2.removeRule(10);
                layoutParams2.removeRule(13);
                layoutParams2.addRule(17, R$id.ot_vl_back);
                layoutParams2.addRule(15);
                layoutParams2.addRule(14);
                layoutParams2.topMargin = 0;
                ImageView imageView4 = this.I;
                if (imageView4 != null) {
                    imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            }
            ImageView imageView5 = this.I;
            if (imageView5 != null) {
                imageView5.setLayoutParams(layoutParams2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.ot_margin_small);
        ImageView imageView6 = this.I;
        if (imageView6 != null && imageView6.getVisibility() == 0) {
            ImageView imageView7 = this.I;
            if (imageView7 != null) {
                imageView7.setNextFocusDownId(R$id.ot_tv_alphabet_a_f);
            }
            RelativeLayout relativeLayout = this.J;
            ViewGroup.LayoutParams layoutParams3 = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.weight = 26.0f;
                RelativeLayout relativeLayout2 = this.J;
                if (relativeLayout2 != null) {
                    relativeLayout2.setLayoutParams(layoutParams4);
                }
            }
            TextView textView = this.p;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                textView = null;
            }
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.weight = 50.0f;
                layoutParams6.setMarginStart(0);
                layoutParams6.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_medium));
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.ot_tv_margin_secondary);
                TextView textView2 = this.p;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView2 = null;
                }
                textView2.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize, 0);
                TextView textView3 = this.p;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView3 = null;
                }
                textView3.setLayoutParams(layoutParams6);
            }
        } else {
            RelativeLayout relativeLayout3 = this.J;
            ViewGroup.LayoutParams layoutParams7 = relativeLayout3 != null ? relativeLayout3.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.weight = 0.0f;
                layoutParams8.width = -2;
                RelativeLayout relativeLayout4 = this.J;
                if (relativeLayout4 != null) {
                    relativeLayout4.setLayoutParams(layoutParams8);
                }
            }
            TextView textView4 = this.p;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                textView4 = null;
            }
            ViewGroup.LayoutParams layoutParams9 = textView4.getLayoutParams();
            LinearLayout.LayoutParams layoutParams10 = layoutParams9 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 != null) {
                layoutParams10.weight = 77.0f;
                layoutParams10.setMarginStart((int) (10 * getResources().getDisplayMetrics().density));
                layoutParams10.setMarginEnd(getResources().getDimensionPixelSize(R$dimen.ot_margin_small));
                TextView textView5 = this.p;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView5 = null;
                }
                textView5.setLayoutParams(layoutParams10);
            }
        }
        TextView textView6 = this.p;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView6 = null;
        }
        CharSequence text = textView6.getText();
        if (!com.onetrust.otpublishers.headless.Internal.d.a(text != null ? text.toString() : null)) {
            TextView textView7 = this.p;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                textView7 = null;
            }
            textView7.setVisibility(0);
            ImageView imageView8 = this.I;
            if (imageView8 == null || imageView8.getVisibility() != 0) {
                RelativeLayout relativeLayout5 = this.J;
                ViewGroup.LayoutParams layoutParams11 = relativeLayout5 != null ? relativeLayout5.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams12 = layoutParams11 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams11 : null;
                if (layoutParams12 != null) {
                    layoutParams12.weight = 0.0f;
                    layoutParams12.width = -2;
                    RelativeLayout relativeLayout6 = this.J;
                    if (relativeLayout6 != null) {
                        relativeLayout6.setLayoutParams(layoutParams12);
                    }
                }
                TextView textView8 = this.p;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                    textView8 = null;
                }
                ViewGroup.LayoutParams layoutParams13 = textView8.getLayoutParams();
                LinearLayout.LayoutParams layoutParams14 = layoutParams13 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams13 : null;
                if (layoutParams14 != null) {
                    layoutParams14.weight = 75.0f;
                    TextView textView9 = this.p;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
                        textView9 = null;
                    }
                    textView9.setLayoutParams(layoutParams14);
                }
                View view = this.K;
                View childAt = (view == null || (linearLayout2 = (LinearLayout) view.findViewById(R$id.ot_tv_vl_navigation_layer)) == null) ? null : linearLayout2.getChildAt(2);
                RelativeLayout relativeLayout7 = childAt instanceof RelativeLayout ? (RelativeLayout) childAt : null;
                if (relativeLayout7 != null) {
                    ViewGroup.LayoutParams layoutParams15 = relativeLayout7.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams16 = layoutParams15 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams15 : null;
                    if (layoutParams16 != null) {
                        layoutParams16.weight = 25.0f;
                        relativeLayout7.setLayoutParams(layoutParams16);
                    }
                }
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.ot_tv_icon_padding);
                ImageButton imageButton2 = this.G;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                } else {
                    imageButton = imageButton2;
                }
                imageButton.setPaddingRelative(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
                return;
            }
            return;
        }
        TextView textView10 = this.p;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView10 = null;
        }
        textView10.setVisibility(8);
        TextView textView11 = this.p;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlTitle");
            textView11 = null;
        }
        textView11.setText("");
        RelativeLayout relativeLayout8 = this.J;
        ViewGroup.LayoutParams layoutParams17 = relativeLayout8 != null ? relativeLayout8.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams18 = layoutParams17 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams17 : null;
        if (layoutParams18 != null) {
            layoutParams18.weight = 77.0f;
            layoutParams18.width = 0;
            RelativeLayout relativeLayout9 = this.J;
            if (relativeLayout9 != null) {
                relativeLayout9.setLayoutParams(layoutParams18);
            }
        }
        View view2 = this.K;
        View childAt2 = (view2 == null || (linearLayout = (LinearLayout) view2.findViewById(R$id.ot_tv_vl_navigation_layer)) == null) ? null : linearLayout.getChildAt(2);
        RelativeLayout relativeLayout10 = childAt2 instanceof RelativeLayout ? (RelativeLayout) childAt2 : null;
        if (relativeLayout10 != null) {
            ViewGroup.LayoutParams layoutParams19 = relativeLayout10.getLayoutParams();
            LinearLayout.LayoutParams layoutParams20 = layoutParams19 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams19 : null;
            if (layoutParams20 != null) {
                layoutParams20.weight = 23.0f;
                relativeLayout10.setLayoutParams(layoutParams20);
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

    public final void a(String str, Button button) {
        ArrayList<JSONObject> arrayListB;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            ArrayList<String> arrayList = this.A;
            if (arrayList != null) {
                arrayList.remove(str);
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
            C0150c c0150c = uVar != null ? uVar.L : null;
            a(button, false, c0150c != null ? c0150c.b : null, c0150c != null ? c0150c.c : null);
            ArrayList<String> arrayList2 = this.A;
            if (arrayList2 != null) {
                if (arrayList2.isEmpty()) {
                    this.B = "A_F";
                } else if (!arrayList2.contains(this.B) && !arrayList2.isEmpty()) {
                    this.B = (String) CollectionsKt.last(arrayList2);
                }
            }
        } else {
            this.B = str;
            ArrayList<String> arrayList3 = this.A;
            if (arrayList3 != null) {
                arrayList3.add(str);
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.a0;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar = uVar2 != null ? uVar2.O : null;
            a(button, true, nVar != null ? nVar.e : null, nVar != null ? nVar.f : null);
        }
        if (StringsKt.equals(OTVendorListMode.IAB, this.C, true)) {
            ArrayList<String> arrayList4 = this.A;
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
                b(0, "0");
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
        if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true)) {
            ArrayList<String> arrayList5 = this.A;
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
                b(0, "0");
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

    public final void a(ArrayList<JSONObject> arrayList) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.B bH;
        JSONObject jSONObject = new JSONObject();
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = this.b0;
            jSONObject.put("name", (a2 == null || (bH = a2.h()) == null) ? null : bH.f());
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e2) {
            OTLogger.a("TvSDKListFilter", "JSONException : " + e2);
        }
        arrayList.add(jSONObject);
    }

    public final void a(Button button, boolean z, String str, String str2) {
        C0150c c0150c;
        String str3;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
        if (uVar != null && (c0150c = uVar.L) != null && (str3 = c0150c.d) != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.a0;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, (View) button, z, uVar2 != null ? uVar2.L : null, uVar2 != null ? uVar2.O : null);
                return;
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.a0;
        if (uVar3 != null) {
            a(str, str2, button, uVar3);
        }
    }

    public final void a(int i, String str) {
        this.D = false;
        if (str == null) {
            str = "";
        }
        b(i, str);
        ImageView imageView = this.I;
        if (imageView == null) {
            return;
        }
        imageView.setImportantForAccessibility(1);
    }

    public static final void a(a0 a0Var, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            T t = null;
            a0Var.Q = null;
            T t2 = a0Var.q;
            if (t2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
            } else {
                t = t2;
            }
            t.d();
        }
    }

    public static final void a(a0 a0Var, String str) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2;
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        Intrinsics.checkNotNullParameter(str, "$vendorId");
        if (!a0Var.isAdded() || a0Var.isDetached() || com.onetrust.otpublishers.headless.Internal.d.a(str)) {
            return;
        }
        int id = -1;
        if (StringsKt.equals(OTVendorListMode.IAB, a0Var.C, true)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = a0Var.b;
            if ((oTPublishersHeadlessSDK3 != null ? oTPublishersHeadlessSDK3.getVendorDetails(OTVendorListMode.IAB, str) : null) == null && (oTPublishersHeadlessSDK2 = a0Var.b) != null) {
                oTPublishersHeadlessSDK2.reInitVendorArray();
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = a0Var.b;
            if (oTPublishersHeadlessSDK4 != null) {
                ImageButton imageButton = a0Var.G;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton = null;
                }
                if (imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = a0Var.G;
                    if (imageButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton2 = null;
                    }
                    id = imageButton2.getId();
                } else {
                    Button button = a0Var.H;
                    if (button == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button = null;
                    }
                    if (button.getVisibility() == 0) {
                        Button button2 = a0Var.H;
                        if (button2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button2 = null;
                        }
                        id = button2.getId();
                    }
                }
                Fragment fragmentFindFragmentByTag = a0Var.getChildFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag instanceof T) {
                    T t = (T) fragmentFindFragmentByTag;
                    if (t.isAdded()) {
                        a0Var.q = t;
                        Intrinsics.checkNotNullParameter(str, "vendorId");
                        Intrinsics.checkNotNullParameter(str, "vendorId");
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK5 = t.w;
                        t.x = oTPublishersHeadlessSDK5 != null ? oTPublishersHeadlessSDK5.getVendorDetails(Integer.parseInt(str)) : null;
                        t.z = new JSONObject();
                        t.F = 0;
                        if (t.k != null) {
                            t.c();
                            ScrollView scrollView = t.t;
                            if (scrollView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                                scrollView = null;
                            }
                            scrollView.scrollTo(0, 0);
                            return;
                        }
                        return;
                    }
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = T.L;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = a0Var.d;
                boolean z = a0Var.P;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(str, "vendorId");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK4, "otPublishersHeadlessSDK");
                T t2 = new T();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                t2.setArguments(bundle);
                t2.y = a0Var;
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK4, "otPublishersHeadlessSDK");
                t2.w = oTPublishersHeadlessSDK4;
                Intrinsics.checkNotNullParameter(str, "vendorId");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK6 = t2.w;
                t2.x = oTPublishersHeadlessSDK6 != null ? oTPublishersHeadlessSDK6.getVendorDetails(Integer.parseInt(str)) : null;
                t2.B = aVar;
                t2.J = z;
                t2.K = id;
                a0Var.q = t2;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = a0Var.a0;
                if (uVar2 != null) {
                    Intrinsics.checkNotNullParameter(uVar2, "<set-?>");
                    T.L = uVar2;
                }
                T t3 = a0Var.q;
                if (t3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vendorDetailTVFragment");
                    t3 = null;
                }
                a0Var.a(t3);
                return;
            }
            return;
        }
        if (StringsKt.equals(OTVendorListMode.GOOGLE, a0Var.C, true)) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK7 = a0Var.b;
            if ((oTPublishersHeadlessSDK7 != null ? oTPublishersHeadlessSDK7.getVendorDetails(OTVendorListMode.GOOGLE, str) : null) == null && (oTPublishersHeadlessSDK = a0Var.b) != null) {
                oTPublishersHeadlessSDK.reInitVendorArray();
            }
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK8 = a0Var.b;
            if (oTPublishersHeadlessSDK8 != null) {
                ImageButton imageButton3 = a0Var.G;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                    imageButton3 = null;
                }
                if (imageButton3.getVisibility() == 0) {
                    ImageButton imageButton4 = a0Var.G;
                    if (imageButton4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vlCloseIcon");
                        imageButton4 = null;
                    }
                    id = imageButton4.getId();
                } else {
                    Button button3 = a0Var.H;
                    if (button3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                        button3 = null;
                    }
                    if (button3.getVisibility() == 0) {
                        Button button4 = a0Var.H;
                        if (button4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
                            button4 = null;
                        }
                        id = button4.getId();
                    }
                }
                Fragment fragmentFindFragmentByTag2 = a0Var.getChildFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag2 instanceof ViewOnKeyListenerC0133k) {
                    ViewOnKeyListenerC0133k viewOnKeyListenerC0133k = (ViewOnKeyListenerC0133k) fragmentFindFragmentByTag2;
                    if (viewOnKeyListenerC0133k.isAdded()) {
                        a0Var.r = viewOnKeyListenerC0133k;
                        Intrinsics.checkNotNullParameter(str, "vendorId");
                        Intrinsics.checkNotNullParameter(str, "vendorId");
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK9 = viewOnKeyListenerC0133k.i;
                        viewOnKeyListenerC0133k.j = oTPublishersHeadlessSDK9 != null ? oTPublishersHeadlessSDK9.getVendorDetails(OTVendorListMode.GOOGLE, str) : null;
                        if (viewOnKeyListenerC0133k.d != null) {
                            viewOnKeyListenerC0133k.a();
                            ScrollView scrollView2 = viewOnKeyListenerC0133k.g;
                            if (scrollView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                                scrollView2 = null;
                            }
                            scrollView2.scrollTo(0, 0);
                            return;
                        }
                        return;
                    }
                }
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = ViewOnKeyListenerC0133k.t;
                com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = a0Var.d;
                boolean z2 = a0Var.P;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(str, "vendorId");
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK8, "otPublishersHeadlessSDK");
                ViewOnKeyListenerC0133k viewOnKeyListenerC0133k2 = new ViewOnKeyListenerC0133k();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                viewOnKeyListenerC0133k2.setArguments(bundle2);
                viewOnKeyListenerC0133k2.k = a0Var;
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK8, "otPublishersHeadlessSDK");
                viewOnKeyListenerC0133k2.i = oTPublishersHeadlessSDK8;
                Intrinsics.checkNotNullParameter(str, "vendorId");
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK10 = viewOnKeyListenerC0133k2.i;
                viewOnKeyListenerC0133k2.j = oTPublishersHeadlessSDK10 != null ? oTPublishersHeadlessSDK10.getVendorDetails(OTVendorListMode.GOOGLE, str) : null;
                viewOnKeyListenerC0133k2.l = aVar2;
                viewOnKeyListenerC0133k2.r = z2;
                viewOnKeyListenerC0133k2.s = id;
                a0Var.r = viewOnKeyListenerC0133k2;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = a0Var.a0;
                if (uVar4 != null) {
                    Intrinsics.checkNotNullParameter(uVar4, "<set-?>");
                    ViewOnKeyListenerC0133k.t = uVar4;
                }
                ViewOnKeyListenerC0133k viewOnKeyListenerC0133k3 = a0Var.r;
                if (viewOnKeyListenerC0133k3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("googleVendorDetailTVFragment");
                    viewOnKeyListenerC0133k3 = null;
                }
                a0Var.a(viewOnKeyListenerC0133k3);
            }
        }
    }

    public final void a(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R$id.ot_vl_detail_container, fragment, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG).commit();
        fragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a0$$ExternalSyntheticLambda14
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                a0.e(this.f$0, lifecycleOwner, event);
            }
        });
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.a aVar;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar;
        if (i == 24) {
            if (StringsKt.equals(OTVendorListMode.IAB, this.C, true) && (kVar = this.m) != null) {
                kVar.notifyDataSetChanged();
            }
            if (StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true) && (aVar = this.n) != null) {
                aVar.notifyDataSetChanged();
            }
        }
        if ((i != 22 || this.P) && !(this.P && i == 26)) {
            return;
        }
        this.D = true;
        g();
        com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(com.onetrust.otpublishers.headless.cmp.ui.tv.a.a);
        this.O = a.BUTTONS;
    }

    public final void a(HashMap map, String str) {
        C0150c c0150cF;
        Intrinsics.checkNotNullParameter(map, "updatedPurposes");
        Intrinsics.checkNotNullParameter(str, "vendorType");
        boolean z = !map.isEmpty();
        Intrinsics.checkNotNullParameter(map, "purposeMap");
        this.k = z;
        this.j = map;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
        ImageButton imageButton = null;
        if (uVar != null && (c0150cF = uVar.f()) != null) {
            ImageButton imageButton2 = this.z;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                imageButton2 = null;
            }
            a(false, (View) imageButton2, c0150cF);
        }
        if (this.c0) {
            if (StringsKt.equals(str, OTVendorListMode.GOOGLE, true)) {
                if (!StringsKt.equals(OTVendorListMode.GOOGLE, this.C, true)) {
                    b();
                }
                this.C = OTVendorListMode.GOOGLE;
                o();
            } else {
                if (!StringsKt.equals(OTVendorListMode.IAB, this.C, true)) {
                    b();
                }
                this.C = OTVendorListMode.IAB;
                p();
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar = this.m;
                if (kVar != null) {
                    kVar.a(!map.isEmpty());
                }
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar2 = this.m;
                if (kVar2 != null) {
                    kVar2.a(map);
                }
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar3 = this.m;
                if (kVar3 != null) {
                    kVar3.c();
                }
                com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar4 = this.m;
                if (kVar4 != null) {
                    kVar4.notifyDataSetChanged();
                }
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar5 = this.m;
            if (kVar5 != null) {
                kVar5.a(!map.isEmpty());
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar6 = this.m;
            if (kVar6 != null) {
                kVar6.a(map);
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar7 = this.m;
            if (kVar7 != null) {
                kVar7.c();
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar8 = this.m;
            if (kVar8 != null) {
                kVar8.b();
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.k kVar9 = this.m;
            if (kVar9 != null) {
                kVar9.notifyDataSetChanged();
            }
            try {
                j();
            } catch (JSONException e2) {
                OTLogger.c("TVVendorList", "error while setting first vendor detail,err " + e2);
            }
        }
        ImageButton imageButton3 = this.z;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
            imageButton3 = null;
        }
        ImageButton imageButton4 = this.z;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
        } else {
            imageButton = imageButton4;
        }
        imageButton3.setSelected(a(imageButton));
    }

    public final void a(boolean z, View view, C0150c c0150c) {
        boolean z2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n nVar3;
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
        if (com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            String str5 = "Selected";
            if (view instanceof Button) {
                Button button = (Button) view;
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = this.a0;
                if (uVar == null || (str2 = uVar.o) == null) {
                    z2 = z;
                    strA2 = null;
                } else {
                    String string = button.getText().toString();
                    boolean zA = a(view);
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = this.a0;
                    String str6 = uVar2 != null ? uVar2.v : null;
                    z2 = z;
                    strA2 = com.onetrust.otpublishers.headless.accessibility.a.a(str2, string, true, z2, zA, str6 == null ? "Selected" : str6);
                }
                button.setContentDescription(strA2);
            } else {
                z2 = z;
                if (view instanceof ImageButton) {
                    ImageButton imageButton = (ImageButton) view;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = this.a0;
                    if (uVar3 == null || (str = uVar3.r) == null) {
                        strA = null;
                    } else {
                        ImageButton imageButton2 = this.z;
                        if (imageButton2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("vlFilter");
                            imageButton2 = null;
                        }
                        boolean zA2 = a(imageButton2);
                        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = this.a0;
                        String str7 = uVar4 != null ? uVar4.v : null;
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
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d) && view != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar5 = this.a0;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(true, view, false, uVar5 != null ? uVar5.L : null, uVar5 != null ? uVar5.O : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c.i) || com.onetrust.otpublishers.headless.Internal.d.a(c0150c.j)) {
                return;
            }
            if (view != null && (background = view.getBackground()) != null) {
                background.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, c0150c.i));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.j)));
                    return;
                }
                return;
            }
        }
        if (view != null) {
            if (a(view)) {
                if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar6 = this.a0;
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, view, true, uVar6 != null ? uVar6.L : null, uVar6 != null ? uVar6.O : null);
                    return;
                }
                Drawable background2 = view.getBackground();
                if (background2 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar7 = this.a0;
                    background2.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, (uVar7 == null || (nVar3 = uVar7.O) == null) ? null : nVar3.e));
                }
                if (view instanceof Button) {
                    Button button2 = (Button) view;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar8 = this.a0;
                    if (uVar8 != null && (nVar2 = uVar8.O) != null) {
                        str3 = nVar2.f;
                    }
                    button2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
                    return;
                }
                if (view instanceof ImageButton) {
                    ImageView imageView = (ImageView) view;
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar9 = this.a0;
                    if (uVar9 != null && (nVar = uVar9.O) != null) {
                        str4 = nVar.f;
                    }
                    ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str4)));
                    return;
                }
                return;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0150c.d)) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar10 = this.a0;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, view, false, uVar10 != null ? uVar10.L : null, uVar10 != null ? uVar10.O : null);
                return;
            }
            Drawable background3 = view.getBackground();
            if (background3 != null) {
                background3.setTint(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16711936, c0150c.b));
            }
            if (view instanceof Button) {
                ((Button) view).setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.c));
            } else if (view instanceof ImageButton) {
                ImageViewCompat.setImageTintList((ImageView) view, ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c0150c.c)));
            }
        }
    }

    public static final void a(RecyclerView recyclerView, a0 a0Var) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "$list");
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(a0Var.L)) == null) {
            return;
        }
        viewFindViewByPosition.requestFocus();
        viewFindViewByPosition.sendAccessibilityEvent(8);
    }

    public static final void a(a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        ImageView imageView = a0Var.i;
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
        return a(button, "A_F", "A") || a(button, "G_L", "G") || a(button, "M_R", "M") || a(button, "S_Z", "S");
    }

    public final boolean a(Button button, String str, String str2) {
        ArrayList<String> arrayList = this.A;
        return arrayList != null && arrayList.contains(str) && StringsKt.startsWith$default(button.getText().toString(), str2, false, 2, (Object) null);
    }
}
