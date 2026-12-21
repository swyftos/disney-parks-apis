package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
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
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.R$drawable;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0151d;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/a;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPBannerTVFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPBannerTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPBannerTVFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1400:1\n1549#2:1401\n1620#2,3:1402\n1855#2,2:1405\n1549#2:1407\n1620#2,3:1408\n1864#2,3:1411\n533#2,6:1414\n1549#2:1421\n1620#2,3:1422\n288#2,2:1425\n1#3:1420\n*S KotlinDebug\n*F\n+ 1 OTCMPBannerTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPBannerTVFragment\n*L\n227#1:1401\n227#1:1402,3\n230#1:1405,2\n279#1:1407\n279#1:1408,3\n283#1:1411,3\n308#1:1414,6\n937#1:1421\n937#1:1422,3\n940#1:1425,2\n*E\n"})
public final class ViewOnKeyListenerC0105a extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public View A;
    public TextView B;
    public LinearLayout C;
    public FragmentActivity D;
    public B E;
    public int F;
    public boolean G;
    public OTConfiguration H;
    public boolean J;
    public int K;
    public com.onetrust.otpublishers.headless.accessibility.a M;
    public boolean N;
    public Trace _nr_trace;
    public TextView a;
    public TextView b;
    public Button c;
    public Button d;
    public Button e;
    public RelativeLayout f;
    public LinearLayout g;
    public View h;
    public LinearLayout i;
    public LinearLayout j;
    public TextView k;
    public TextView l;
    public ImageButton m;
    public ImageView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public Button s;
    public Button t;
    public ImageView u;
    public LinearLayout v;
    public TextView w;
    public NestedScrollView x;
    public View y;
    public View z;
    public boolean I = true;
    public final ArrayList<View> L = new ArrayList<>();
    public com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r O = new com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$a, reason: collision with other inner class name */
    public static final class C0075a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityEvent, MMEConstants.CUSTOM_INFO_LOG);
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText().clear();
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setContentDescription(null);
            accessibilityNodeInfo.setText(null);
        }
    }

    public static final void c(final ViewOnKeyListenerC0105a viewOnKeyListenerC0105a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Moving focus from outside the button view");
            if (viewOnKeyListenerC0105a.J) {
                viewOnKeyListenerC0105a.i();
                return;
            }
            View view2 = null;
            if (viewOnKeyListenerC0105a.N) {
                viewOnKeyListenerC0105a.N = false;
                View view3 = viewOnKeyListenerC0105a.x;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                } else {
                    view2 = view3;
                }
                view2.requestFocus();
                return;
            }
            if (viewOnKeyListenerC0105a.B == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            }
            View view4 = viewOnKeyListenerC0105a.x;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view2 = view4;
            }
            view2.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0105a.a(this.f$0);
                }
            });
        }
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c) {
        if (c != null) {
            String str = c.e;
            if (str == null || str.length() == 0) {
                if (textView == null) {
                    return;
                }
                textView.setVisibility(8);
                return;
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, c.c));
            }
            FragmentActivity fragmentActivity = this.D;
            if (fragmentActivity == null || textView == null) {
                return;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(fragmentActivity, textView, c.e);
            if (com.onetrust.otpublishers.headless.Internal.Helper.k.a(fragmentActivity)) {
                textView.setTextAlignment(5);
            }
        }
    }

    public final void b() {
        for (int size = this.L.size(); size > 0; size--) {
            View view = this.L.get(size - 1);
            Intrinsics.checkNotNull(view);
            View view2 = view;
            if (view2.getVisibility() == 0) {
                OTLogger.a("OTCMP", "OTBannerTVFragmentLocking the Focus to the last visible item " + size);
                OTLogger.a("OTCMP", "OTBannerTVFragmentLocking the Focus to the last visible item " + view2.getClass().getName());
                if ((view2 instanceof RecyclerView) || a(view2)) {
                    return;
                }
            }
        }
    }

    public final void d() {
        Button button = this.c;
        View view = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            button = null;
        }
        button.setOnKeyListener(this);
        Button button2 = this.d;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            button2 = null;
        }
        button2.setOnKeyListener(this);
        Button button3 = this.e;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            button3 = null;
        }
        button3.setOnKeyListener(this);
        ImageButton imageButton = this.m;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        Button button4 = this.s;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button4 = null;
        }
        button4.setOnKeyListener(this);
        Button button5 = this.t;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button5 = null;
        }
        button5.setOnKeyListener(this);
        ImageView imageView = this.u;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCode");
            imageView = null;
        }
        imageView.setOnKeyListener(this);
        TextView textView = this.w;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
            textView = null;
        }
        textView.setOnKeyListener(this);
        View view2 = this.x;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view2 = null;
        }
        view2.setOnKeyListener(this);
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
            linearLayout = null;
        }
        linearLayout.setOnKeyListener(this);
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
            linearLayout2 = null;
        }
        linearLayout2.setOnFocusChangeListener(this);
        Button button6 = this.c;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            button6 = null;
        }
        button6.setOnFocusChangeListener(this);
        Button button7 = this.d;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            button7 = null;
        }
        button7.setOnFocusChangeListener(this);
        Button button8 = this.e;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            button8 = null;
        }
        button8.setOnFocusChangeListener(this);
        Button button9 = this.s;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button9 = null;
        }
        button9.setOnFocusChangeListener(this);
        Button button10 = this.t;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button10 = null;
        }
        button10.setOnFocusChangeListener(this);
        ImageButton imageButton2 = this.m;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(this);
        View view3 = this.y;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downButtonRedirectorView");
            view3 = null;
        }
        view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                ViewOnKeyListenerC0105a.a(this.f$0, view4, z);
            }
        });
        View view4 = this.z;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorView");
            view4 = null;
        }
        view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z) {
                ViewOnKeyListenerC0105a.b(this.f$0, view5, z);
            }
        });
        View view5 = this.A;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("movingFocusFromButtonView");
        } else {
            view = view5;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                ViewOnKeyListenerC0105a.c(this.f$0, view6, z);
            }
        });
    }

    public final boolean e() {
        Button button = this.t;
        ImageButton imageButton = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button = null;
        }
        if (button.getVisibility() == 0) {
            return true;
        }
        ImageButton imageButton2 = this.m;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
        } else {
            imageButton = imageButton2;
        }
        return imageButton.getVisibility() == 0;
    }

    public final boolean f() {
        LinearLayout linearLayout = this.v;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
            linearLayout = null;
        }
        return linearLayout.getVisibility() == 0;
    }

    public final void g() {
        LinearLayout linearLayout;
        C0150c c0150c;
        C0150c c0150c2;
        C0150c c0150c3;
        C0150c c0150c4;
        ImageButton imageButton;
        C0151d c0151d;
        TextView textView;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = this.O;
        if (StringsKt.equals(rVar != null ? rVar.q : null, "bottom", true)) {
            this.J = true;
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
            View view = this.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottomDivider");
                view = null;
            }
            view.setVisibility(0);
            LinearLayout linearLayout3 = this.i;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
            linearLayout = this.g;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout = null;
            }
        } else {
            this.J = false;
            LinearLayout linearLayout4 = this.g;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(8);
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottomDivider");
                view2 = null;
            }
            view2.setVisibility(8);
            LinearLayout linearLayout5 = this.i;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout5 = null;
            }
            linearLayout5.setVisibility(0);
            linearLayout = this.i;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout = null;
            }
        }
        LinearLayout linearLayout6 = this.i;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
            linearLayout6 = null;
        }
        Button button = this.c;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            button = null;
        }
        linearLayout6.removeView(button);
        LinearLayout linearLayout7 = this.i;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
            linearLayout7 = null;
        }
        Button button2 = this.d;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            button2 = null;
        }
        linearLayout7.removeView(button2);
        LinearLayout linearLayout8 = this.i;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
            linearLayout8 = null;
        }
        Button button3 = this.e;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            button3 = null;
        }
        linearLayout8.removeView(button3);
        LinearLayout linearLayout9 = this.i;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
            linearLayout9 = null;
        }
        Button button4 = this.s;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button4 = null;
        }
        linearLayout9.removeView(button4);
        if (linearLayout != null) {
            Button button5 = this.c;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button5 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar2 = this.O;
            Pair pair = TuplesKt.to(button5, Integer.valueOf((rVar2 == null || (c0150c4 = rVar2.i) == null) ? 0 : c0150c4.n));
            Button button6 = this.d;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button6 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar3 = this.O;
            Pair pair2 = TuplesKt.to(button6, Integer.valueOf((rVar3 == null || (c0150c3 = rVar3.j) == null) ? 0 : c0150c3.n));
            Button button7 = this.e;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button7 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar4 = this.O;
            Pair pair3 = TuplesKt.to(button7, Integer.valueOf((rVar4 == null || (c0150c2 = rVar4.k) == null) ? 0 : c0150c2.n));
            Button button8 = this.s;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button8 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar5 = this.O;
            List listListOf = CollectionsKt.listOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(button8, Integer.valueOf((rVar5 == null || (c0150c = rVar5.s) == null) ? 0 : c0150c.n))});
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            boolean z = this.J;
            Button button9 = this.t;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                button9 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout, listListOf, z, button9);
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar6 = this.O;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c = rVar6 != null ? rVar6.c : null;
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        a(textView2, c);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar7 = this.O;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2 = rVar7 != null ? rVar7.e : null;
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView3 = null;
        }
        a(textView3, c2);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar8 = this.O;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c3 = rVar8 != null ? rVar8.d : null;
        TextView textView4 = this.k;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        a(textView4, c3);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar9 = this.O;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c4 = rVar9 != null ? rVar9.f : null;
        TextView textView5 = this.l;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView5 = null;
        }
        a(textView5, c4);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar10 = this.O;
        String str = rVar10 != null ? rVar10.r : null;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c5 = rVar10 != null ? rVar10.g : null;
        if (c5 != null && !com.onetrust.otpublishers.headless.Internal.d.a(c5.e) && String.valueOf((boolean) r4).equalsIgnoreCase(c5.d)) {
            if (Intrinsics.areEqual(str, "AfterTitle")) {
                textView = this.o;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterTitle");
                    textView = null;
                }
            } else if (Intrinsics.areEqual(str, "AfterDPD")) {
                textView = this.q;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
                    textView = null;
                }
            } else {
                textView = this.p;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
                    textView = null;
                }
            }
            if (textView != null) {
                textView.setVisibility(0);
                textView.setTextColor(Color.parseColor(c5.c));
                FragmentActivity fragmentActivity = this.D;
                if (fragmentActivity != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.l.b(fragmentActivity, textView, c5.e);
                    textView.setTextAlignment(5);
                }
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar11 = this.O;
        if (rVar11 != null) {
            a(rVar11);
            String str2 = rVar11.a;
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerBGLayout");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(Color.parseColor(str2));
            LinearLayout linearLayout10 = this.g;
            if (linearLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout10 = null;
            }
            linearLayout10.setBackgroundColor(Color.parseColor(str2));
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c6 = rVar11.e;
            String str3 = c6 != null ? c6.c : null;
            if (str3 != null && str3.length() != 0) {
                int color = Color.parseColor(str3);
                View view3 = this.h;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottomDivider");
                    view3 = null;
                }
                if (view3 != null) {
                    view3.setBackgroundColor(color);
                }
                View view4 = this.x;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    view4 = null;
                }
                Drawable verticalScrollbarThumbDrawable = view4.getVerticalScrollbarThumbDrawable();
                if (verticalScrollbarThumbDrawable != null) {
                    verticalScrollbarThumbDrawable.setTint(color);
                }
                View view5 = this.x;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    view5 = null;
                }
                Drawable verticalScrollbarTrackDrawable = view5.getVerticalScrollbarTrackDrawable();
                if (verticalScrollbarTrackDrawable != null) {
                    verticalScrollbarTrackDrawable.setTint(Color.argb(50, Color.red(color), Color.green(color), Color.blue(color)));
                }
            }
            C0150c c0150c5 = rVar11.i;
            Intrinsics.checkNotNullExpressionValue(c0150c5, "getAcceptAllButtonProperty(...)");
            Button button10 = this.c;
            if (button10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button10 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c5, button10);
            C0150c c0150c6 = rVar11.j;
            Intrinsics.checkNotNullExpressionValue(c0150c6, "getRejectAllButtonProperty(...)");
            Button button11 = this.d;
            if (button11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button11 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c6, button11);
            C0150c c0150c7 = rVar11.k;
            Intrinsics.checkNotNullExpressionValue(c0150c7, "getShowPreferencesButtonProperty(...)");
            Button button12 = this.e;
            if (button12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button12 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c7, button12);
            C0150c c0150c8 = rVar11.s;
            if (c0150c8 != null) {
                Button button13 = this.s;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                    button13 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c8, button13);
            }
            C0151d c0151d2 = rVar11.h;
            Intrinsics.checkNotNullExpressionValue(c0151d2, "getCloseButtonProperty(...)");
            C0150c c0150c9 = rVar11.i;
            Intrinsics.checkNotNullExpressionValue(c0150c9, "getAcceptAllButtonProperty(...)");
            a(false, c0150c9);
            C0150c c0150c10 = c0151d2.i;
            if ((c0150c10 != null && c0150c10.l == 0) || c0151d2.g || c0151d2.h.c == 0) {
                LinearLayout linearLayout11 = this.j;
                if (linearLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
                    linearLayout11 = null;
                }
                if (linearLayout11 != null) {
                    linearLayout11.setVisibility(0);
                }
            } else {
                LinearLayout linearLayout12 = this.j;
                if (linearLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
                    linearLayout12 = null;
                }
                if (linearLayout12 != null) {
                    linearLayout12.setVisibility(8);
                }
            }
            TextView textView6 = this.r;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                textView6 = null;
            }
            if (textView6 != null) {
                textView6.setText(c0151d2.h.b());
            }
            ImageButton imageButton2 = this.m;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton2 = null;
            }
            if (imageButton2 != null) {
                imageButton2.setVisibility(c0151d2.h.c);
            }
            TextView textView7 = this.r;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                textView7 = null;
            }
            if (textView7 != null) {
                textView7.setVisibility(c0151d2.h.c);
            }
            ImageButton imageButton3 = this.m;
            if (imageButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton3 = null;
            }
            if (imageButton3 != null) {
                imageButton3.setContentDescription(c0151d2.h.b());
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.a(c0151d2.i.g)) {
                Button button14 = this.t;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button14 = null;
                }
                button14.setText(c0151d2.i.g);
                Button button15 = this.t;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button15 = null;
                }
                button15.setVisibility(0);
                if (c0151d2.g) {
                    String str4 = c0151d2.i.c;
                    Button button16 = this.t;
                    if (button16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button16 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button16, str4, rVar11.a);
                } else {
                    C0150c c0150c11 = c0151d2.i;
                    Button button17 = this.t;
                    if (button17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button17 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(c0150c11, button17);
                }
                Button button18 = this.t;
                if (button18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button18 = null;
                }
                button18.setPadding(5, 5, 5, 5);
            }
            b(rVar11);
            if (this.F == 0) {
                a(c0151d2);
            } else {
                h();
            }
        }
        View view6 = this.x;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view6 = null;
        }
        view6.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnKeyListenerC0105a.b(this.f$0);
            }
        });
        FragmentActivity fragmentActivity2 = this.D;
        if (fragmentActivity2 != null && this.M != null && com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) != null) {
            if (this.F == 0) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar12 = this.O;
                if (rVar12 != null && (c0151d = rVar12.h) != null) {
                    Intrinsics.checkNotNull(c0151d);
                    a(c0151d);
                }
            } else {
                h();
            }
            TextView textView8 = this.k;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
                textView8 = null;
            }
            if (textView8 != null) {
                ViewCompat.setAccessibilityHeading(textView8, true);
            }
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView9 = null;
            }
            if (textView9 != null) {
                ViewCompat.setAccessibilityHeading(textView9, true);
                if (textView9.getVisibility() == 0) {
                    textView9.setFocusableInTouchMode(true);
                    textView9.setImportantForAccessibility(1);
                }
            }
        }
        Button button19 = this.e;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            button19 = null;
        }
        button19.setAccessibilityDelegate(new C0113b(this));
        Button button20 = this.c;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            button20 = null;
        }
        button20.setAccessibilityDelegate(new C0114c(this));
        Button button21 = this.d;
        if (button21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            button21 = null;
        }
        button21.setAccessibilityDelegate(new C0115d(this));
        Button button22 = this.s;
        if (button22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button22 = null;
        }
        button22.setAccessibilityDelegate(new C0116e(this));
        Button button23 = this.t;
        if (button23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button23 = null;
        }
        button23.setAccessibilityDelegate(new C0117f(this));
        ImageButton imageButton4 = this.m;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        } else {
            imageButton = imageButton4;
        }
        imageButton.setAccessibilityDelegate(new C0118g(this));
    }

    public final void h() {
        int i = this.F;
        Button button = null;
        if (i == 1) {
            this.N = true;
            Button button2 = this.e;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            } else {
                button = button2;
            }
            button.requestFocus();
            return;
        }
        if (i == 2) {
            Button button3 = this.s;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            } else {
                button = button3;
            }
            button.requestFocus();
        }
    }

    public final void i() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar;
        AccessibilityManager accessibilityManagerA;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        String str;
        View view = null;
        if (!this.I && ((rVar = this.O) == null || (c = rVar.e) == null || (str = c.e) == null || !StringsKt.contains$default(str, "href", false, 2, (Object) null))) {
            if (this.M != null) {
                FragmentActivity fragmentActivity = this.D;
                Intrinsics.checkNotNull(fragmentActivity);
                accessibilityManagerA = com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity);
            } else {
                accessibilityManagerA = null;
            }
            if (accessibilityManagerA == null) {
                ImageButton imageButton = this.m;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                if (imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = this.m;
                    if (imageButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    } else {
                        view = imageButton2;
                    }
                    view.requestFocus();
                    return;
                }
                Button button = this.t;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                if (button.getVisibility() == 0) {
                    Button button2 = this.t;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    } else {
                        view = button2;
                    }
                    view.requestFocus();
                    return;
                }
                return;
            }
        }
        if (this.N) {
            this.N = false;
            View view2 = this.x;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view = view2;
            }
            view.requestFocus();
            return;
        }
        if (this.B == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        }
        View view3 = this.x;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
        } else {
            view = view3;
        }
        view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnKeyListenerC0105a.c(this.f$0);
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("a");
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "a#onCreate", null);
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        this.D = getActivity();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AccessibilityManager accessibilityManagerA;
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "a#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.D;
        Intrinsics.checkNotNull(fragmentActivity);
        int i = R$layout.fragment_ot_tv_banner;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c((Context) fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        FragmentActivity fragmentActivity2 = this.D;
        Intrinsics.checkNotNull(fragmentActivity2);
        Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
        this.O = new com.onetrust.otpublishers.headless.cmp.d(22, fragmentActivity2).a(false);
        View viewFindViewById = viewInflate.findViewById(R$id.banner_detail_pane_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view = (NestedScrollView) viewFindViewById;
        this.x = view;
        ArrayList<View> arrayList = this.L;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        arrayList.add(view);
        View viewFindViewById2 = viewInflate.findViewById(R$id.banner_ad_after_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.o = textView;
        ArrayList<View> arrayList2 = this.L;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterTitle");
            textView = null;
        }
        arrayList2.add(textView);
        View viewFindViewById3 = viewInflate.findViewById(R$id.banner_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.b = textView2;
        ArrayList<View> arrayList3 = this.L;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView2 = null;
        }
        arrayList3.add(textView2);
        View viewFindViewById4 = viewInflate.findViewById(R$id.banner_ad_after_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.p = textView3;
        ArrayList<View> arrayList4 = this.L;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
            textView3 = null;
        }
        arrayList4.add(textView3);
        View viewFindViewById5 = viewInflate.findViewById(R$id.banner_iab_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.k = textView4;
        ArrayList<View> arrayList5 = this.L;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        arrayList5.add(textView4);
        View viewFindViewById6 = viewInflate.findViewById(R$id.banner_iab_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.l = textView5;
        ArrayList<View> arrayList6 = this.L;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView5 = null;
        }
        arrayList6.add(textView5);
        View viewFindViewById7 = viewInflate.findViewById(R$id.banner_ad_after_dpd_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById7;
        this.q = textView6;
        ArrayList<View> arrayList7 = this.L;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
            textView6 = null;
        }
        arrayList7.add(textView6);
        View viewFindViewById8 = viewInflate.findViewById(R$id.btn_accept_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.c = (Button) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.btn_reject_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.d = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.btn_mp_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.e = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.banner_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.a = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.ot_banner_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.f = (RelativeLayout) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.tv_close_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.m = (ImageButton) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.ot_tv_banner_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.n = (ImageView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R$id.btn_VL_link_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.s = (Button) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R$id.tv_close_banner_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.t = (Button) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R$id.button_layout_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.g = (LinearLayout) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R$id.button_layout_bottom_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.h = viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R$id.button_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.i = (LinearLayout) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R$id.tv_qr_code_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.v = (LinearLayout) viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R$id.qrcode_img_tv_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.u = (ImageView) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R$id.tv_qr_code_text_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.w = (TextView) viewFindViewById22;
        View viewFindViewById23 = viewInflate.findViewById(R$id.tv_close_frame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.j = (LinearLayout) viewFindViewById23;
        View viewFindViewById24 = viewInflate.findViewById(R$id.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.r = (TextView) viewFindViewById24;
        View viewFindViewById25 = viewInflate.findViewById(R$id.banner_detail_down_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.y = viewFindViewById25;
        View viewFindViewById26 = viewInflate.findViewById(R$id.banner_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.z = viewFindViewById26;
        View viewFindViewById27 = viewInflate.findViewById(R$id.banner_accessibility_out_of_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.A = viewFindViewById27;
        View viewFindViewById28 = viewInflate.findViewById(R$id.ot_progress_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        this.C = (LinearLayout) viewFindViewById28;
        ImageButton imageButton = this.m;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(imageButton, R$id.tv_close_banner);
        d();
        if (getArguments() != null && requireArguments().containsKey("OT_TV_FOCUSED_BTN")) {
            this.F = requireArguments().getInt("OT_TV_FOCUSED_BTN");
        }
        this.M = new com.onetrust.otpublishers.headless.accessibility.a();
        g();
        TextView textView7 = this.a;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView7 = null;
        }
        TextView textView8 = this.a;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView8 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(textView7, textView8.getId());
        if (!e()) {
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView9 = null;
            }
            TextView textView10 = this.a;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView10 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(textView9, textView10.getId());
        }
        for (View view2 : this.L) {
            if (view2 != null) {
                if (!this.J) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, R$id.banner_accessibility_focus_bridge_right);
                } else if (e()) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, R$id.banner_accessibility_focus_bridge_right);
                } else {
                    if (this.M != null) {
                        FragmentActivity fragmentActivity3 = this.D;
                        Intrinsics.checkNotNull(fragmentActivity3);
                        accessibilityManagerA = com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity3);
                    } else {
                        accessibilityManagerA = null;
                    }
                    if (accessibilityManagerA == null || !f()) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, view2.getId());
                    } else {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view2, R$id.banner_accessibility_focus_bridge_right);
                    }
                }
            }
        }
        for (View view3 : this.L) {
            if (view3 != null) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(view3, view3.getId());
            }
        }
        viewInflate.setAccessibilityDelegate(new C0075a());
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        C0151d c0151d;
        C0150c c0150c;
        C0151d c0151d2;
        C0151d c0151d3;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() == R$id.btn_accept_TV) {
            if (z) {
                this.K = 1;
            }
            Button button = this.c;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = this.O;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, rVar != null ? rVar.i : null);
        }
        if (view.getId() == R$id.btn_reject_TV) {
            if (z) {
                this.K = 2;
            }
            Button button2 = this.d;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar2 = this.O;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button2, rVar2 != null ? rVar2.j : null);
        }
        if (view.getId() == R$id.btn_mp_TV) {
            if (z) {
                this.K = 3;
            }
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar3 = this.O;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button3, rVar3 != null ? rVar3.k : null);
        }
        if (view.getId() == R$id.btn_VL_link_TV) {
            if (z) {
                this.K = 4;
            }
            Button button4 = this.s;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button4 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar4 = this.O;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button4, rVar4 != null ? rVar4.s : null);
        }
        if (view.getId() == R$id.tv_close_banner_text) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar5 = this.O;
            C0150c c0150c2 = (rVar5 == null || (c0151d3 = rVar5.h) == null) ? null : c0151d3.i;
            if (c0150c2 != null) {
                if (rVar5 == null || (c0151d2 = rVar5.h) == null || c0151d2.g) {
                    Button button5 = this.t;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button5 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar6 = this.O;
                    String str = (rVar6 == null || (c0151d = rVar6.h) == null || (c0150c = c0151d.i) == null) ? null : c0150c.c;
                    String str2 = rVar6 != null ? rVar6.a : null;
                    if (z) {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(true, button5, c0150c2);
                        button5.setPaintFlags(button5.getPaintFlags() | 8);
                    } else {
                        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(button5, str, str2);
                    }
                } else {
                    Button button6 = this.t;
                    if (button6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button6 = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button6, c0150c2);
                }
                Button button7 = this.t;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button7 = null;
                }
                button7.setPadding(5, 5, 5, 5);
            }
        }
        if (view.getId() == R$id.tv_close_banner) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar7 = this.O;
            C0150c c0150c3 = rVar7 != null ? rVar7.i : null;
            if (c0150c3 != null) {
                a(z, c0150c3);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        B b;
        B b2;
        B b3;
        B b4;
        B b5;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (view.getId() == R$id.btn_accept_TV && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21 && (b5 = this.E) != null) {
            b5.a(11);
        }
        if (view.getId() == R$id.btn_reject_TV && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21 && (b4 = this.E) != null) {
            b4.a(12);
        }
        if (view.getId() == R$id.btn_mp_TV && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21 && (b3 = this.E) != null) {
            b3.a(true);
        }
        if (view.getId() == R$id.tv_close_banner && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21 && (b2 = this.E) != null) {
            b2.a(13);
        }
        if (view.getId() == R$id.tv_close_banner_text && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21 && (b = this.E) != null) {
            b.a(16);
        }
        if (view.getId() != R$id.btn_VL_link_TV || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        B b6 = this.E;
        if (b6 != null) {
            b6.a(15);
        }
        return true;
    }

    public final void onPause() {
        super.onPause();
        try {
            FragmentActivity fragmentActivity = this.D;
            if (fragmentActivity == null || this.M == null) {
                return;
            }
            com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity);
        } catch (Exception e) {
            OTLogger.c("OTBannerTVFragment", "Error stopping accessibility reading: " + e.getMessage());
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, (Context) this.D);
        b();
        a();
        if (this.F != 0 || (fragmentActivity = this.D) == null) {
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView = null;
        }
        CharSequence text = textView.getText();
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = this.O;
        com.onetrust.otpublishers.headless.accessibility.a.b((Context) fragmentActivity, ((Object) text) + ". " + (rVar != null ? rVar.d() : null));
    }

    public static final void c(ViewOnKeyListenerC0105a viewOnKeyListenerC0105a) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        TextView textView = viewOnKeyListenerC0105a.B;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = viewOnKeyListenerC0105a.B;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        } else {
            textView2 = textView3;
        }
        textView2.sendAccessibilityEvent(8);
    }

    public final void c() {
        try {
            LinearLayout linearLayout = this.C;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        } catch (Exception e) {
            OTLogger.c("OTBannerTVFragment", "Error hiding progress bar: " + e.getMessage());
        }
    }

    public final void a(C0151d c0151d) {
        View view;
        Object next;
        List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a) it.next()).b);
        }
        Iterator it2 = arrayList.iterator();
        do {
            view = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((Button) next).getVisibility() != 0);
        Button button = (Button) next;
        if (button != null) {
            button.requestFocus();
            return;
        }
        if (c0151d.f == 0) {
            this.G = true;
            ImageButton imageButton = this.m;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            } else {
                view = imageButton;
            }
            view.requestFocus();
            return;
        }
        if (c0151d.i.l == 0) {
            this.G = true;
            Button button2 = this.t;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            } else {
                view = button2;
            }
            view.requestFocus();
            return;
        }
        this.G = false;
    }

    public static final void b(ViewOnKeyListenerC0105a viewOnKeyListenerC0105a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus to right side of banner view.");
            View view2 = null;
            if (viewOnKeyListenerC0105a.J) {
                FragmentActivity fragmentActivity = viewOnKeyListenerC0105a.D;
                if (((fragmentActivity == null || viewOnKeyListenerC0105a.M == null) ? null : com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity)) != null && viewOnKeyListenerC0105a.f()) {
                    LinearLayout linearLayout = viewOnKeyListenerC0105a.v;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    } else {
                        view2 = linearLayout;
                    }
                    view2.requestFocus();
                    return;
                }
            }
            if (viewOnKeyListenerC0105a.J && viewOnKeyListenerC0105a.e()) {
                Button button = viewOnKeyListenerC0105a.t;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                if (button.getVisibility() == 0) {
                    Button button2 = viewOnKeyListenerC0105a.t;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    } else {
                        view2 = button2;
                    }
                    view2.requestFocus();
                    return;
                }
                ImageButton imageButton = viewOnKeyListenerC0105a.m;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                if (imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = viewOnKeyListenerC0105a.m;
                    if (imageButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    } else {
                        view2 = imageButton2;
                    }
                    view2.requestFocus();
                    return;
                }
                return;
            }
            viewOnKeyListenerC0105a.a(viewOnKeyListenerC0105a.K);
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x026f  */
    /* JADX WARN: Code duplicated, block: B:308:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:330:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:348:0x052a  */
    /* JADX WARN: Code duplicated, block: B:350:0x052d  */
    /* JADX WARN: Code duplicated, block: B:351:0x052f  */
    /* JADX WARN: Code duplicated, block: B:371:0x056e  */
    /* JADX WARN: Code duplicated, block: B:373:0x0573  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    public static final void b(ViewOnKeyListenerC0105a viewOnKeyListenerC0105a) {
        boolean z;
        C0150c c0150cA;
        C0150c c0150cA2;
        NestedScrollView nestedScrollView;
        FragmentActivity fragmentActivity;
        NestedScrollView nestedScrollViewA;
        boolean z2;
        boolean z3;
        NestedScrollView nestedScrollView2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cM;
        String strB;
        boolean z4;
        int id;
        Object objPrevious;
        boolean z5;
        int id2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        String str;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        float f = viewOnKeyListenerC0105a.getResources().getConfiguration().fontScale;
        TextView textView = viewOnKeyListenerC0105a.b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView = null;
        }
        Integer numValueOf = Integer.valueOf(textView.getMeasuredHeight());
        TextView textView2 = viewOnKeyListenerC0105a.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        Integer numValueOf2 = Integer.valueOf(textView2.getMeasuredHeight());
        TextView textView3 = viewOnKeyListenerC0105a.l;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView3 = null;
        }
        Integer numValueOf3 = Integer.valueOf(textView3.getMeasuredHeight());
        TextView textView4 = viewOnKeyListenerC0105a.k;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        Integer numValueOf4 = Integer.valueOf(textView4.getMeasuredHeight());
        TextView textView5 = viewOnKeyListenerC0105a.p;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
            textView5 = null;
        }
        Integer numValueOf5 = Integer.valueOf(textView5.getMeasuredHeight());
        TextView textView6 = viewOnKeyListenerC0105a.q;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
            textView6 = null;
        }
        Integer numValueOf6 = Integer.valueOf(textView6.getMeasuredHeight());
        TextView textView7 = viewOnKeyListenerC0105a.o;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterTitle");
            textView7 = null;
        }
        Iterator it = CollectionsKt.listOfNotNull(new Integer[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, Integer.valueOf(textView7.getMeasuredHeight())}).iterator();
        double dIntValue = 0.0d;
        while (it.hasNext()) {
            dIntValue += (double) ((Number) it.next()).intValue();
        }
        double d = dIntValue * ((double) f);
        View view = viewOnKeyListenerC0105a.x;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        viewOnKeyListenerC0105a.I = d > ((double) view.getHeight());
        FragmentActivity fragmentActivity2 = viewOnKeyListenerC0105a.D;
        if (fragmentActivity2 != null) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = viewOnKeyListenerC0105a.O;
            if (rVar == null || (c = rVar.e) == null || (str = c.e) == null) {
                z4 = false;
            } else {
                Intrinsics.checkNotNull(str);
                if (StringsKt.contains$default(str, "href", false, 2, (Object) null)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            boolean z6 = (viewOnKeyListenerC0105a.M != null ? com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) : null) != null;
            boolean z7 = viewOnKeyListenerC0105a.I || z4 || z6;
            com.onetrust.otpublishers.headless.accessibility.a aVar = viewOnKeyListenerC0105a.M;
            Intrinsics.checkNotNull(aVar);
            aVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null && (viewOnKeyListenerC0105a.I || z4)) {
                Button button = viewOnKeyListenerC0105a.t;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button, R$id.banner_accessibility_out_of_button);
                ImageButton imageButton = viewOnKeyListenerC0105a.m;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton, R$id.banner_accessibility_out_of_button);
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar2 = viewOnKeyListenerC0105a.M;
            Intrinsics.checkNotNull(aVar2);
            aVar2.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null && !viewOnKeyListenerC0105a.I && !z4) {
                Button button2 = viewOnKeyListenerC0105a.t;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button2 = null;
                }
                Button button3 = viewOnKeyListenerC0105a.t;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button2, button3.getId());
                ImageButton imageButton2 = viewOnKeyListenerC0105a.m;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton2 = null;
                }
                ImageButton imageButton3 = viewOnKeyListenerC0105a.m;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton2, imageButton3.getId());
            }
            if (z6) {
                Button button4 = viewOnKeyListenerC0105a.t;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button4 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button4, R$id.banner_title_tv);
                ImageButton imageButton4 = viewOnKeyListenerC0105a.m;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton4 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton4, R$id.banner_title_tv);
                Button button5 = viewOnKeyListenerC0105a.t;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button5 = null;
                }
                Button button6 = viewOnKeyListenerC0105a.t;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button6 = null;
                }
                button5.setNextFocusUpId(button6.getId());
                ImageButton imageButton5 = viewOnKeyListenerC0105a.m;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton5 = null;
                }
                ImageButton imageButton6 = viewOnKeyListenerC0105a.m;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton6 = null;
                }
                imageButton5.setNextFocusUpId(imageButton6.getId());
            }
            if (z6 && viewOnKeyListenerC0105a.f()) {
                if (z7) {
                    LinearLayout linearLayout = viewOnKeyListenerC0105a.v;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                        linearLayout = null;
                    }
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(linearLayout, R$id.banner_accessibility_out_of_button);
                }
                LinearLayout linearLayout2 = viewOnKeyListenerC0105a.v;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    linearLayout2 = null;
                }
                LinearLayout linearLayout3 = viewOnKeyListenerC0105a.v;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    linearLayout3 = null;
                }
                com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(linearLayout2, linearLayout3.getId());
            }
            if (z6 && z7) {
                TextView textView8 = viewOnKeyListenerC0105a.a;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView8 = null;
                }
                textView8.setNextFocusForwardId(R$id.banner_accessibility_out_of_button);
                TextView textView9 = viewOnKeyListenerC0105a.a;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView9 = null;
                }
                textView9.setNextFocusDownId(R$id.banner_accessibility_out_of_button);
            }
            if (viewOnKeyListenerC0105a.J) {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                ArrayList<Button> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a) it2.next()).b);
                }
                boolean z8 = false;
                for (Button button7 : arrayList) {
                    Button button8 = viewOnKeyListenerC0105a.t;
                    if (button8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button8 = null;
                    }
                    if (button8.getVisibility() == 0) {
                        z5 = true;
                    } else {
                        ImageButton imageButton7 = viewOnKeyListenerC0105a.m;
                        if (imageButton7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton7 = null;
                        }
                        if (imageButton7.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (button7.getVisibility() == 0) {
                        if (!z7 && !z5) {
                            id2 = button7.getId();
                        } else {
                            id2 = R$id.banner_accessibility_out_of_button;
                        }
                        button7.setNextFocusUpId(id2);
                        button7.setNextFocusDownId(button7.getId());
                        button7.setNextFocusForwardId(button7.getId());
                        if (!z8) {
                            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button7, button7.getId());
                            z8 = true;
                        }
                    }
                }
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (((Button) objPrevious).getVisibility() != 0);
                Button button9 = (Button) objPrevious;
                if (button9 != null) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(button9, button9.getId());
                }
                if (z7 && !viewOnKeyListenerC0105a.f()) {
                    TextView textView10 = viewOnKeyListenerC0105a.r;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                        textView10 = null;
                    }
                    textView10.setNextFocusDownId(R$id.banner_accessibility_out_of_button);
                    Button button10 = viewOnKeyListenerC0105a.t;
                    if (button10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button10 = null;
                    }
                    button10.setNextFocusDownId(R$id.banner_accessibility_out_of_button);
                    ImageButton imageButton8 = viewOnKeyListenerC0105a.m;
                    if (imageButton8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                        imageButton8 = null;
                    }
                    imageButton8.setNextFocusDownId(R$id.banner_accessibility_out_of_button);
                    Button button11 = viewOnKeyListenerC0105a.t;
                    if (button11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button11 = null;
                    }
                    button11.setNextFocusForwardId(R$id.banner_accessibility_out_of_button);
                    ImageButton imageButton9 = viewOnKeyListenerC0105a.m;
                    if (imageButton9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                        imageButton9 = null;
                    }
                    imageButton9.setNextFocusForwardId(R$id.banner_accessibility_out_of_button);
                    TextView textView11 = viewOnKeyListenerC0105a.r;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                        textView11 = null;
                    }
                    textView11.setNextFocusForwardId(R$id.banner_accessibility_out_of_button);
                } else {
                    com.onetrust.otpublishers.headless.accessibility.a aVar3 = viewOnKeyListenerC0105a.M;
                    Intrinsics.checkNotNull(aVar3);
                    aVar3.getClass();
                    if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null) {
                        Button button12 = viewOnKeyListenerC0105a.t;
                        if (button12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button12 = null;
                        }
                        button12.setNextFocusDownId(z7 ? R$id.banner_accessibility_out_of_button : R$id.banner_detail_down_focus_redirector);
                        ImageButton imageButton10 = viewOnKeyListenerC0105a.m;
                        if (imageButton10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton10 = null;
                        }
                        imageButton10.setNextFocusDownId(z7 ? R$id.banner_accessibility_out_of_button : R$id.banner_detail_down_focus_redirector);
                        Button button13 = viewOnKeyListenerC0105a.t;
                        if (button13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button13 = null;
                        }
                        button13.setNextFocusForwardId(R$id.banner_detail_down_focus_redirector);
                        ImageButton imageButton11 = viewOnKeyListenerC0105a.m;
                        if (imageButton11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton11 = null;
                        }
                        imageButton11.setNextFocusForwardId(R$id.banner_detail_down_focus_redirector);
                    } else if (z6 && !viewOnKeyListenerC0105a.f()) {
                        TextView textView12 = viewOnKeyListenerC0105a.r;
                        if (textView12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                            textView12 = null;
                        }
                        textView12.setNextFocusDownId(R$id.banner_detail_down_focus_redirector);
                        Button button14 = viewOnKeyListenerC0105a.t;
                        if (button14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button14 = null;
                        }
                        button14.setNextFocusDownId(R$id.banner_detail_down_focus_redirector);
                        ImageButton imageButton12 = viewOnKeyListenerC0105a.m;
                        if (imageButton12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton12 = null;
                        }
                        imageButton12.setNextFocusDownId(R$id.banner_detail_down_focus_redirector);
                        Button button15 = viewOnKeyListenerC0105a.t;
                        if (button15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button15 = null;
                        }
                        button15.setNextFocusForwardId(R$id.banner_detail_down_focus_redirector);
                        ImageButton imageButton13 = viewOnKeyListenerC0105a.m;
                        if (imageButton13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton13 = null;
                        }
                        imageButton13.setNextFocusForwardId(R$id.banner_detail_down_focus_redirector);
                        TextView textView13 = viewOnKeyListenerC0105a.r;
                        if (textView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                            textView13 = null;
                        }
                        textView13.setNextFocusForwardId(R$id.banner_detail_down_focus_redirector);
                    }
                }
                if (z6 && viewOnKeyListenerC0105a.f()) {
                    LinearLayout linearLayout4 = viewOnKeyListenerC0105a.v;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                        linearLayout4 = null;
                    }
                    linearLayout4.setNextFocusDownId(R$id.banner_detail_down_focus_redirector);
                }
            } else {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0072a) it3.next()).b);
                }
                Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList2);
                int i = 0;
                for (Object obj : arrayList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Button button16 = (Button) obj;
                    boolean z9 = i == 0;
                    Intrinsics.checkNotNull(objFirstOrNull);
                    objFirstOrNull = (Button) objFirstOrNull;
                    if (button16.getVisibility() == 0) {
                        if (z7) {
                            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button16, R$id.banner_accessibility_out_of_button);
                        } else {
                            com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(button16, button16.getId());
                        }
                        com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(button16, button16.getId());
                        if (z9 && viewOnKeyListenerC0105a.e()) {
                            Button button17 = viewOnKeyListenerC0105a.t;
                            if (button17 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                                button17 = null;
                            }
                            if (button17.getVisibility() == 0) {
                                Button button18 = viewOnKeyListenerC0105a.t;
                                if (button18 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                                    button18 = null;
                                }
                                id = button18.getId();
                            } else {
                                ImageButton imageButton14 = viewOnKeyListenerC0105a.m;
                                if (imageButton14 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                                    imageButton14 = null;
                                }
                                id = imageButton14.getId();
                            }
                            button16.setNextFocusUpId(id);
                        }
                        objFirstOrNull = button16;
                    }
                    i = i2;
                }
                Button button19 = (Button) objFirstOrNull;
                if (button19 != null) {
                    if (viewOnKeyListenerC0105a.f()) {
                        com.onetrust.otpublishers.headless.accessibility.a aVar4 = viewOnKeyListenerC0105a.M;
                        Intrinsics.checkNotNull(aVar4);
                        aVar4.getClass();
                        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) != null) {
                            LinearLayout linearLayout5 = viewOnKeyListenerC0105a.v;
                            if (linearLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                                linearLayout5 = null;
                            }
                            button19.setNextFocusDownId(linearLayout5.getId());
                            LinearLayout linearLayout6 = viewOnKeyListenerC0105a.v;
                            if (linearLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                                linearLayout6 = null;
                            }
                            LinearLayout linearLayout7 = viewOnKeyListenerC0105a.v;
                            if (linearLayout7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                                linearLayout7 = null;
                            }
                            linearLayout6.setNextFocusDownId(linearLayout7.getId());
                        } else {
                            button19.setNextFocusForwardId(button19.getId());
                            button19.setNextFocusDownId(button19.getId());
                        }
                    } else {
                        button19.setNextFocusForwardId(button19.getId());
                        button19.setNextFocusDownId(button19.getId());
                    }
                }
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar2 = viewOnKeyListenerC0105a.O;
        C0151d c0151dC = rVar2 != null ? rVar2.c() : null;
        if ((c0151dC != null && c0151dC.d() == 0) || (c0151dC != null && (c0150cA2 = c0151dC.a()) != null && c0150cA2.e() == 0)) {
            z = true;
        } else if (Boolean.parseBoolean((c0151dC == null || (c0150cA = c0151dC.a()) == null) ? null : c0150cA.b())) {
            z = true;
        } else {
            z = false;
        }
        viewOnKeyListenerC0105a.G = z;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar3 = viewOnKeyListenerC0105a.O;
        if (rVar3 != null && (cM = rVar3.m()) != null && (strB = cM.b()) != null) {
            nestedScrollView = null;
            boolean z10 = StringsKt.contains$default(strB, "href", false, 2, (Object) null);
            fragmentActivity = viewOnKeyListenerC0105a.D;
            if (fragmentActivity != null || viewOnKeyListenerC0105a.M == null) {
                nestedScrollViewA = nestedScrollView;
            } else {
                nestedScrollViewA = com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity);
            }
            if (nestedScrollViewA != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = viewOnKeyListenerC0105a.G;
            if (z3 && !viewOnKeyListenerC0105a.I && !z10) {
                OTLogger.a("OTTVBanner", "Banner content is not scrollable, setting focus to button layout " + z3);
                NestedScrollView nestedScrollView3 = viewOnKeyListenerC0105a.x;
                if (nestedScrollView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                } else {
                    nestedScrollView = nestedScrollView3;
                }
                nestedScrollView.setFocusable(false);
                nestedScrollView.setFocusableInTouchMode(false);
                return;
            }
            if (!viewOnKeyListenerC0105a.I || z10 || z2) {
                nestedScrollView2 = viewOnKeyListenerC0105a.x;
                if (nestedScrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                } else {
                    nestedScrollView = nestedScrollView2;
                }
                nestedScrollView.setFocusable(true);
                nestedScrollView.setFocusableInTouchMode(true);
                viewOnKeyListenerC0105a.a(viewOnKeyListenerC0105a.L);
            }
            return;
        }
        nestedScrollView = null;
        fragmentActivity = viewOnKeyListenerC0105a.D;
        if (fragmentActivity != null) {
            nestedScrollViewA = nestedScrollView;
        } else {
            nestedScrollViewA = nestedScrollView;
        }
        if (nestedScrollViewA != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        z3 = viewOnKeyListenerC0105a.G;
        if (z3) {
        }
        if (viewOnKeyListenerC0105a.I) {
        }
        nestedScrollView2 = viewOnKeyListenerC0105a.x;
        if (nestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
        } else {
            nestedScrollView = nestedScrollView2;
        }
        nestedScrollView.setFocusable(true);
        nestedScrollView.setFocusableInTouchMode(true);
        viewOnKeyListenerC0105a.a(viewOnKeyListenerC0105a.L);
    }

    public final void a() {
        int size = this.L.size();
        for (int i = 0; i < size; i++) {
            View view = this.L.get(i);
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() == 0) {
                OTLogger.a("OTCMP", "OTBannerTVFragmentChecking the first visible item " + i);
                OTLogger.a("OTCMP", "OTBannerTVFragmentChecking the first visible item " + view.getClass().getName());
                if ((view instanceof TextView) && a((TextView) view)) {
                    return;
                }
            }
        }
    }

    public static final void d(ViewOnKeyListenerC0105a viewOnKeyListenerC0105a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        if (z) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            viewOnKeyListenerC0105a.B = (TextView) view;
        }
    }

    public final boolean a(TextView textView) {
        ViewParent parent = textView.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.a("OTCMP", "OTBannerTVFragmentFirst visible view , view : " + textView.getClass().getName());
        this.B = textView;
        return true;
    }

    public final boolean a(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.a("OTCMP", "OTBannerTVFragmentLocked the Focus to the last visible item confirmed , view : " + view.getClass().getName());
        if (this.J) {
            view.setNextFocusDownId(R$id.banner_detail_down_focus_redirector);
            view.setNextFocusForwardId(R$id.banner_detail_down_focus_redirector);
            return true;
        }
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    public static final void a(ViewOnKeyListenerC0105a viewOnKeyListenerC0105a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus from Banner detail page.");
            viewOnKeyListenerC0105a.a(viewOnKeyListenerC0105a.K);
        }
    }

    public static final void a(ViewOnKeyListenerC0105a viewOnKeyListenerC0105a) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0105a, "this$0");
        TextView textView = viewOnKeyListenerC0105a.B;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = viewOnKeyListenerC0105a.B;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        } else {
            textView2 = textView3;
        }
        textView2.sendAccessibilityEvent(8);
    }

    public final void a(ArrayList<View> arrayList) {
        for (int size = arrayList.size(); size > 0; size--) {
            View view = arrayList.get(size - 1);
            if (view != null) {
                view.setFocusable(true);
            }
            if (view != null) {
                view.setFocusableInTouchMode(true);
            }
            if (view != null) {
                view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        ViewOnKeyListenerC0105a.d(this.f$0, view2, z);
                    }
                });
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar) {
        String proxyDomainURLString;
        ImageView imageView;
        TextView textView = null;
        ImageView imageView2 = null;
        if (rVar.f().d()) {
            FragmentActivity fragmentActivity = this.D;
            Intrinsics.checkNotNull(fragmentActivity);
            if (com.onetrust.otpublishers.headless.Internal.Network.b.a(fragmentActivity)) {
                String strB = rVar.f().b();
                try {
                    proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB)));
                } catch (MalformedURLException e) {
                    OTLogger.c("TV_BANNER", "Error while fetching Banner Logo using proxy" + e.getMessage());
                    proxyDomainURLString = null;
                }
                ImageView imageView3 = this.n;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
                    imageView = null;
                } else {
                    imageView = imageView3;
                }
                com.onetrust.otpublishers.headless.cmp.ui.extensions.f.a(R$drawable.ic_ot, 10000, imageView, proxyDomainURLString, strB, "Banner");
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.Network.c.a((Context) this.D) || com.onetrust.otpublishers.headless.Internal.Network.c.b(this.D)) {
                OTConfiguration oTConfiguration = this.H;
                if ((oTConfiguration != null ? oTConfiguration.getPcLogo() : null) != null) {
                    OTLogger.a("TV_BANNER", "Device offline. Loading offline logo for Banner.");
                    ImageView imageView4 = this.n;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
                    } else {
                        imageView2 = imageView4;
                    }
                    OTConfiguration oTConfiguration2 = this.H;
                    Intrinsics.checkNotNull(oTConfiguration2);
                    imageView2.setImageDrawable(oTConfiguration2.getPcLogo());
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView5 = this.n;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
            imageView5 = null;
        }
        imageView5.setVisibility(8);
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        if (textView2.getVisibility() == 0) {
            TextView textView3 = this.a;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView3 = null;
            }
            ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                TextView textView4 = this.a;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView4 = null;
                }
                textView4.setLayoutParams(marginLayoutParams);
            }
            TextView textView5 = this.a;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView5 = null;
            }
            TextView textView6 = this.a;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView6 = null;
            }
            int paddingTop = textView6.getPaddingTop();
            TextView textView7 = this.a;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView7 = null;
            }
            int paddingEnd = textView7.getPaddingEnd();
            TextView textView8 = this.a;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            } else {
                textView = textView8;
            }
            textView5.setPaddingRelative(0, paddingTop, paddingEnd, textView.getPaddingBottom());
        }
    }

    public final void a(int i) {
        C0151d c0151d;
        if (i == 0) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = this.O;
            if (rVar == null || (c0151d = rVar.h) == null) {
                return;
            }
            a(c0151d);
            return;
        }
        Button button = null;
        if (i == 1) {
            Button button2 = this.c;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            } else {
                button = button2;
            }
            button.requestFocus();
            return;
        }
        if (i == 2) {
            Button button3 = this.d;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            } else {
                button = button3;
            }
            button.requestFocus();
            return;
        }
        if (i == 3) {
            Button button4 = this.e;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            } else {
                button = button4;
            }
            button.requestFocus();
            return;
        }
        if (i != 4) {
            return;
        }
        Button button5 = this.s;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
        } else {
            button = button5;
        }
        button.requestFocus();
    }

    public final void a(boolean z, C0150c c0150c) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar = this.O;
        TextView textView = null;
        ImageButton imageButton = null;
        String str = (rVar == null || (c = rVar.e) == null) ? null : c.c;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.d.a(c0150c.i) || com.onetrust.otpublishers.headless.Internal.d.a(c0150c.j)) {
                return;
            }
            ImageButton imageButton2 = this.m;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            } else {
                imageButton = imageButton2;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(true, c0150c, (ImageView) imageButton, str);
            return;
        }
        ImageButton imageButton3 = this.m;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, (ImageView) imageButton3, str);
        TextView textView2 = this.r;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
        } else {
            textView = textView2;
        }
        textView.setTextColor(Color.parseColor(str));
    }

    public final void b(com.onetrust.otpublishers.headless.cmp.ui.uiproperty.r rVar) {
        String string;
        try {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.l lVarI = rVar.i();
            Intrinsics.checkNotNullExpressionValue(lVarI, "getPolicyLinkProperty(...)");
            String strD = lVarI.d();
            boolean z = com.onetrust.otpublishers.headless.Internal.b.b(lVarI.c()) && !com.onetrust.otpublishers.headless.Internal.d.a(strD) && com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) getActivity(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
            LinearLayout linearLayout = this.v;
            TextView textView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                linearLayout = null;
            }
            linearLayout.setVisibility(z ? 0 : 8);
            if (z) {
                FragmentActivity fragmentActivity = this.D;
                if (fragmentActivity != null && this.M != null && com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) != null) {
                    linearLayout.setFocusable(true);
                    linearLayout.setFocusableInTouchMode(true);
                    linearLayout.setImportantForAccessibility(1);
                }
                LinearLayout linearLayout2 = this.i;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    String strB = rVar.b();
                    String strC = rVar.m().c();
                    ImageView imageView = this.u;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCode");
                        imageView = null;
                    }
                    OTQRCodeUtils.a(strD, activity, strB, strC, imageView);
                }
                String strB2 = lVarI.b().b();
                if (strB2 != null) {
                    if (com.onetrust.otpublishers.headless.Internal.d.a(strB2)) {
                        strB2 = null;
                    }
                    if (strB2 != null) {
                        TextView textView2 = this.w;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                            textView2 = null;
                        }
                        textView2.setText(strB2);
                    }
                }
                String strC2 = rVar.m().c();
                if (strC2 != null) {
                    if (com.onetrust.otpublishers.headless.Internal.d.a(strC2)) {
                        strC2 = null;
                    }
                    if (strC2 != null) {
                        TextView textView3 = this.w;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                            textView3 = null;
                        }
                        textView3.setTextColor(Color.parseColor(strC2));
                    }
                }
                TextView textView4 = this.w;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                } else {
                    textView = textView4;
                }
                CharSequence text = textView.getText();
                if (text == null || (string = text.toString()) == null) {
                    return;
                }
                String strJ = rVar.j();
                Intrinsics.checkNotNullExpressionValue(strJ, "getQrCodeAriaLabel(...)");
                linearLayout.setContentDescription(StringsKt.replace(strJ, "<X>", string, true));
            }
        } catch (Exception e) {
            OTLogger.c("TV_BANNER", "setQRCodeIfConfigured() : " + e);
        }
    }
}
