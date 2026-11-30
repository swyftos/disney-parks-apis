package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.content.Context;
import android.graphics.Color;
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
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0203d;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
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
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/a;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ViewOnKeyListenerC0217a extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public TextView A;
    public LinearLayout B;
    public FragmentActivity C;
    public I D;
    public int E;
    public boolean F;
    public OTConfiguration G;
    public boolean I;
    public int J;
    public com.onetrust.otpublishers.headless.accessibility.a L;
    public boolean M;
    public Trace _nr_trace;
    public TextView a;
    public TextView b;
    public Button c;
    public Button d;
    public Button e;
    public RelativeLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public LinearLayout i;
    public TextView j;
    public TextView k;
    public ImageButton l;
    public ImageView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public Button r;
    public Button s;
    public ImageView t;
    public LinearLayout u;
    public TextView v;
    public NestedScrollView w;
    public View x;
    public View y;
    public View z;
    public boolean H = true;
    public final ArrayList<View> K = new ArrayList<>();
    public com.onetrust.otpublishers.headless.UI.UIProperty.r N = new com.onetrust.otpublishers.headless.UI.UIProperty.r();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$a, reason: collision with other inner class name */
    public static final class C0037a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityEvent, "event");
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText().clear();
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setContentDescription(null);
            accessibilityNodeInfo.setText(null);
        }
    }

    public static final void c(final ViewOnKeyListenerC0217a viewOnKeyListenerC0217a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Moving focus from outside the button view");
            if (viewOnKeyListenerC0217a.I) {
                viewOnKeyListenerC0217a.i();
                return;
            }
            View view2 = null;
            if (viewOnKeyListenerC0217a.M) {
                viewOnKeyListenerC0217a.M = false;
                View view3 = viewOnKeyListenerC0217a.w;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                } else {
                    view2 = view3;
                }
                view2.requestFocus();
                return;
            }
            if (viewOnKeyListenerC0217a.A == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            }
            View view4 = viewOnKeyListenerC0217a.w;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view2 = view4;
            }
            view2.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0217a.a(this.f$0);
                }
            });
        }
    }

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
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
            FragmentActivity fragmentActivity = this.C;
            if (fragmentActivity == null || textView == null) {
                return;
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.b(fragmentActivity, textView, c.e);
            if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(fragmentActivity)) {
                textView.setTextAlignment(5);
            }
        }
    }

    public final void b() {
        for (int size = this.K.size(); size > 0; size--) {
            View view = this.K.get(size - 1);
            Intrinsics.checkNotNull(view);
            View view2 = view;
            if (view2.getVisibility() == 0) {
                OTLogger.a("pcTvDownFocusLockedView", "OTBannerTVFragmentLocking the Focus to the last visible item " + size);
                OTLogger.a("pcTvDownFocusLockedView", "OTBannerTVFragmentLocking the Focus to the last visible item " + view2.getClass().getName());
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
        ImageButton imageButton = this.l;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        Button button4 = this.r;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button4 = null;
        }
        button4.setOnKeyListener(this);
        Button button5 = this.s;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button5 = null;
        }
        button5.setOnKeyListener(this);
        ImageView imageView = this.t;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCode");
            imageView = null;
        }
        imageView.setOnKeyListener(this);
        TextView textView = this.v;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
            textView = null;
        }
        textView.setOnKeyListener(this);
        View view2 = this.w;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view2 = null;
        }
        view2.setOnKeyListener(this);
        LinearLayout linearLayout = this.i;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
            linearLayout = null;
        }
        linearLayout.setOnKeyListener(this);
        LinearLayout linearLayout2 = this.i;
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
        Button button9 = this.r;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button9 = null;
        }
        button9.setOnFocusChangeListener(this);
        Button button10 = this.s;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button10 = null;
        }
        button10.setOnFocusChangeListener(this);
        ImageButton imageButton2 = this.l;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(this);
        View view3 = this.x;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downButtonRedirectorView");
            view3 = null;
        }
        view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                ViewOnKeyListenerC0217a.a(this.f$0, view4, z);
            }
        });
        View view4 = this.y;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorView");
            view4 = null;
        }
        view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z) {
                ViewOnKeyListenerC0217a.b(this.f$0, view5, z);
            }
        });
        View view5 = this.z;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("movingFocusFromButtonView");
        } else {
            view = view5;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                ViewOnKeyListenerC0217a.c(this.f$0, view6, z);
            }
        });
    }

    public final boolean e() {
        Button button = this.s;
        ImageButton imageButton = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button = null;
        }
        if (button.getVisibility() == 0) {
            return true;
        }
        ImageButton imageButton2 = this.l;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
        } else {
            imageButton = imageButton2;
        }
        return imageButton.getVisibility() == 0;
    }

    public final boolean f() {
        LinearLayout linearLayout = this.u;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
            linearLayout = null;
        }
        return linearLayout.getVisibility() == 0;
    }

    public final void g() {
        LinearLayout linearLayout;
        ImageButton imageButton;
        C0203d c0203d;
        TextView textView;
        C0202c c0202c;
        C0202c c0202c2;
        C0202c c0202c3;
        C0202c c0202c4;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.N;
        if (StringsKt.equals(rVar != null ? rVar.q : null, "bottom", true)) {
            this.I = true;
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
            LinearLayout linearLayout3 = this.h;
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
            this.I = false;
            LinearLayout linearLayout4 = this.g;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(8);
            LinearLayout linearLayout5 = this.h;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout5 = null;
            }
            linearLayout5.setVisibility(0);
            linearLayout = this.h;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout = null;
            }
        }
        LinearLayout linearLayout6 = this.h;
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
        LinearLayout linearLayout7 = this.h;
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
        LinearLayout linearLayout8 = this.h;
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
        LinearLayout linearLayout9 = this.h;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
            linearLayout9 = null;
        }
        Button button4 = this.r;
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
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar2 = this.N;
            Pair pair = TuplesKt.to(button5, Integer.valueOf((rVar2 == null || (c0202c4 = rVar2.i) == null) ? 0 : c0202c4.n));
            Button button6 = this.d;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button6 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar3 = this.N;
            Pair pair2 = TuplesKt.to(button6, Integer.valueOf((rVar3 == null || (c0202c3 = rVar3.j) == null) ? 0 : c0202c3.n));
            Button button7 = this.e;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button7 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar4 = this.N;
            Pair pair3 = TuplesKt.to(button7, Integer.valueOf((rVar4 == null || (c0202c2 = rVar4.k) == null) ? 0 : c0202c2.n));
            Button button8 = this.r;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button8 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar5 = this.N;
            List listListOf = CollectionsKt.listOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(button8, Integer.valueOf((rVar5 == null || (c0202c = rVar5.s) == null) ? 0 : c0202c.n))});
            List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
            boolean z = this.I;
            Button button9 = this.s;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                button9 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.a.a(linearLayout, listListOf, z, button9);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar6 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c = rVar6 != null ? rVar6.c : null;
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        a(textView2, c);
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar7 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = rVar7 != null ? rVar7.e : null;
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView3 = null;
        }
        a(textView3, c2);
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar8 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c3 = rVar8 != null ? rVar8.d : null;
        TextView textView4 = this.j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        a(textView4, c3);
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar9 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c4 = rVar9 != null ? rVar9.f : null;
        TextView textView5 = this.k;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView5 = null;
        }
        a(textView5, c4);
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar10 = this.N;
        String str = rVar10 != null ? rVar10.r : null;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c5 = rVar10 != null ? rVar10.g : null;
        if (c5 != null && !com.onetrust.otpublishers.headless.Internal.d.d(c5.e) && String.valueOf(true).equalsIgnoreCase(c5.d)) {
            if (Intrinsics.areEqual(str, "AfterTitle")) {
                textView = this.n;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterTitle");
                    textView = null;
                }
            } else if (Intrinsics.areEqual(str, "AfterDPD")) {
                textView = this.p;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
                    textView = null;
                }
            } else {
                textView = this.o;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
                    textView = null;
                }
            }
            if (textView != null) {
                textView.setVisibility(0);
                textView.setTextColor(Color.parseColor(c5.c));
                FragmentActivity fragmentActivity = this.C;
                if (fragmentActivity != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.n.b(fragmentActivity, textView, c5.e);
                    textView.setTextAlignment(5);
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar11 = this.N;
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
            C0202c c0202c5 = rVar11.i;
            Intrinsics.checkNotNullExpressionValue(c0202c5, "getAcceptAllButtonProperty(...)");
            Button button10 = this.c;
            if (button10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button10 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c5, button10);
            C0202c c0202c6 = rVar11.j;
            Intrinsics.checkNotNullExpressionValue(c0202c6, "getRejectAllButtonProperty(...)");
            Button button11 = this.d;
            if (button11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button11 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c6, button11);
            C0202c c0202c7 = rVar11.k;
            Intrinsics.checkNotNullExpressionValue(c0202c7, "getShowPreferencesButtonProperty(...)");
            Button button12 = this.e;
            if (button12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button12 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c7, button12);
            C0202c c0202c8 = rVar11.s;
            if (c0202c8 != null) {
                Button button13 = this.r;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                    button13 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c8, button13);
            }
            C0203d c0203d2 = rVar11.h;
            Intrinsics.checkNotNullExpressionValue(c0203d2, "getCloseButtonProperty(...)");
            C0202c c0202c9 = rVar11.i;
            Intrinsics.checkNotNullExpressionValue(c0202c9, "getAcceptAllButtonProperty(...)");
            a(false, c0202c9);
            C0202c c0202c10 = c0203d2.i;
            if ((c0202c10 != null && c0202c10.f() == 0) || c0203d2.g || c0203d2.h.c == 0) {
                LinearLayout linearLayout11 = this.i;
                if (linearLayout11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
                    linearLayout11 = null;
                }
                if (linearLayout11 != null) {
                    linearLayout11.setVisibility(0);
                }
            } else {
                LinearLayout linearLayout12 = this.i;
                if (linearLayout12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
                    linearLayout12 = null;
                }
                if (linearLayout12 != null) {
                    linearLayout12.setVisibility(8);
                }
            }
            TextView textView6 = this.q;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                textView6 = null;
            }
            if (textView6 != null) {
                textView6.setText(c0203d2.h.b());
            }
            ImageButton imageButton2 = this.l;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton2 = null;
            }
            if (imageButton2 != null) {
                imageButton2.setVisibility(c0203d2.h.c);
            }
            TextView textView7 = this.q;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                textView7 = null;
            }
            if (textView7 != null) {
                textView7.setVisibility(c0203d2.h.c);
            }
            ImageButton imageButton3 = this.l;
            if (imageButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton3 = null;
            }
            if (imageButton3 != null) {
                imageButton3.setContentDescription(c0203d2.h.b());
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(c0203d2.i.d())) {
                Button button14 = this.s;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button14 = null;
                }
                button14.setText(c0203d2.i.d());
                Button button15 = this.s;
                if (button15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button15 = null;
                }
                button15.setVisibility(0);
                if (c0203d2.g) {
                    String strE = c0203d2.i.e();
                    Button button16 = this.s;
                    if (button16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button16 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(button16, strE, rVar11.a);
                } else {
                    C0202c c0202c11 = c0203d2.i;
                    Button button17 = this.s;
                    if (button17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button17 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c11, button17);
                }
            }
            b(rVar11);
            if (this.E == 0) {
                a(c0203d2);
            } else {
                h();
            }
        }
        View view = this.w;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnKeyListenerC0217a.b(this.f$0);
            }
        });
        FragmentActivity fragmentActivity2 = this.C;
        if (fragmentActivity2 != null && this.L != null && com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) != null) {
            if (this.E == 0) {
                com.onetrust.otpublishers.headless.UI.UIProperty.r rVar12 = this.N;
                if (rVar12 != null && (c0203d = rVar12.h) != null) {
                    Intrinsics.checkNotNull(c0203d);
                    a(c0203d);
                }
            } else {
                h();
            }
            TextView textView8 = this.j;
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
        Button button18 = this.e;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            button18 = null;
        }
        button18.setAccessibilityDelegate(new C0218b(this));
        Button button19 = this.c;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            button19 = null;
        }
        button19.setAccessibilityDelegate(new C0219c(this));
        Button button20 = this.d;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            button20 = null;
        }
        button20.setAccessibilityDelegate(new C0220d(this));
        Button button21 = this.r;
        if (button21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button21 = null;
        }
        button21.setAccessibilityDelegate(new C0221e(this));
        Button button22 = this.s;
        if (button22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button22 = null;
        }
        button22.setAccessibilityDelegate(new C0222f(this));
        ImageButton imageButton4 = this.l;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        } else {
            imageButton = imageButton4;
        }
        imageButton.setAccessibilityDelegate(new C0223g(this));
    }

    public final void h() {
        int i = this.E;
        Button button = null;
        if (i == 1) {
            this.M = true;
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
            Button button3 = this.r;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            } else {
                button = button3;
            }
            button.requestFocus();
        }
    }

    public final void i() {
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar;
        AccessibilityManager accessibilityManagerA;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        String str;
        View view = null;
        if (!this.H && ((rVar = this.N) == null || (c = rVar.e) == null || (str = c.e) == null || !StringsKt.contains$default(str, "href", false, 2, (Object) null))) {
            if (this.L != null) {
                FragmentActivity fragmentActivity = this.C;
                Intrinsics.checkNotNull(fragmentActivity);
                accessibilityManagerA = com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity);
            } else {
                accessibilityManagerA = null;
            }
            if (accessibilityManagerA == null) {
                ImageButton imageButton = this.l;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                if (imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = this.l;
                    if (imageButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    } else {
                        view = imageButton2;
                    }
                    view.requestFocus();
                    return;
                }
                Button button = this.s;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                if (button.getVisibility() == 0) {
                    Button button2 = this.s;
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
        if (this.M) {
            this.M = false;
            View view2 = this.w;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view = view2;
            }
            view.requestFocus();
            return;
        }
        if (this.A == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        }
        View view3 = this.w;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
        } else {
            view = view3;
        }
        view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ViewOnKeyListenerC0217a.c(this.f$0);
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("a");
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        this.C = getActivity();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AccessibilityManager accessibilityManagerA;
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.C;
        Intrinsics.checkNotNull(fragmentActivity);
        int i = R.layout.fragment_ot_tv_banner;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        FragmentActivity fragmentActivity2 = this.C;
        Intrinsics.checkNotNull(fragmentActivity2);
        Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
        this.N = new com.onetrust.otpublishers.headless.cmp.c(22, fragmentActivity2).a(false);
        View viewFindViewById = viewInflate.findViewById(R.id.banner_detail_pane_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view = (NestedScrollView) viewFindViewById;
        this.w = view;
        ArrayList<View> arrayList = this.K;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        arrayList.add(view);
        View viewFindViewById2 = viewInflate.findViewById(R.id.banner_ad_after_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.n = textView;
        ArrayList<View> arrayList2 = this.K;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterTitle");
            textView = null;
        }
        arrayList2.add(textView);
        View viewFindViewById3 = viewInflate.findViewById(R.id.banner_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.b = textView2;
        ArrayList<View> arrayList3 = this.K;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView2 = null;
        }
        arrayList3.add(textView2);
        View viewFindViewById4 = viewInflate.findViewById(R.id.banner_ad_after_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.o = textView3;
        ArrayList<View> arrayList4 = this.K;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
            textView3 = null;
        }
        arrayList4.add(textView3);
        View viewFindViewById5 = viewInflate.findViewById(R.id.banner_iab_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.j = textView4;
        ArrayList<View> arrayList5 = this.K;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        arrayList5.add(textView4);
        View viewFindViewById6 = viewInflate.findViewById(R.id.banner_iab_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.k = textView5;
        ArrayList<View> arrayList6 = this.K;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView5 = null;
        }
        arrayList6.add(textView5);
        View viewFindViewById7 = viewInflate.findViewById(R.id.banner_ad_after_dpd_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById7;
        this.p = textView6;
        ArrayList<View> arrayList7 = this.K;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
            textView6 = null;
        }
        arrayList7.add(textView6);
        View viewFindViewById8 = viewInflate.findViewById(R.id.btn_accept_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.c = (Button) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.btn_reject_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.d = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.btn_mp_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.e = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.banner_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.a = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.ot_banner_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.f = (RelativeLayout) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.tv_close_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.l = (ImageButton) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.ot_tv_banner_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.m = (ImageView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.btn_VL_link_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.r = (Button) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.tv_close_banner_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.s = (Button) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.button_layout_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.g = (LinearLayout) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R.id.button_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R.id.tv_qr_code_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.u = (LinearLayout) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R.id.qrcode_img_tv_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.t = (ImageView) viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R.id.tv_qr_code_text_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.v = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R.id.tv_close_frame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.i = (LinearLayout) viewFindViewById22;
        View viewFindViewById23 = viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.q = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewInflate.findViewById(R.id.banner_detail_down_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.x = viewFindViewById24;
        View viewFindViewById25 = viewInflate.findViewById(R.id.banner_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.y = viewFindViewById25;
        View viewFindViewById26 = viewInflate.findViewById(R.id.banner_accessibility_out_of_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.z = viewFindViewById26;
        View viewFindViewById27 = viewInflate.findViewById(R.id.ot_progress_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.B = (LinearLayout) viewFindViewById27;
        ImageButton imageButton = this.l;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.b(imageButton, R.id.tv_close_banner);
        d();
        if (getArguments() != null && requireArguments().containsKey("OT_TV_FOCUSED_BTN")) {
            this.E = requireArguments().getInt("OT_TV_FOCUSED_BTN");
        }
        this.L = new com.onetrust.otpublishers.headless.accessibility.a();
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
        com.onetrust.otpublishers.headless.UI.Helper.k.a(textView7, textView8.getId());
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
            com.onetrust.otpublishers.headless.UI.Helper.k.b(textView9, textView10.getId());
        }
        for (View view2 : this.K) {
            if (view2 != null) {
                if (!this.I) {
                    com.onetrust.otpublishers.headless.UI.Helper.k.b(view2, R.id.banner_accessibility_focus_bridge_right);
                } else if (e()) {
                    com.onetrust.otpublishers.headless.UI.Helper.k.b(view2, R.id.banner_accessibility_focus_bridge_right);
                } else {
                    if (this.L != null) {
                        FragmentActivity fragmentActivity3 = this.C;
                        Intrinsics.checkNotNull(fragmentActivity3);
                        accessibilityManagerA = com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity3);
                    } else {
                        accessibilityManagerA = null;
                    }
                    if (accessibilityManagerA == null || !f()) {
                        com.onetrust.otpublishers.headless.UI.Helper.k.b(view2, view2.getId());
                    } else {
                        com.onetrust.otpublishers.headless.UI.Helper.k.b(view2, R.id.banner_accessibility_focus_bridge_right);
                    }
                }
            }
        }
        for (View view3 : this.K) {
            if (view3 != null) {
                com.onetrust.otpublishers.headless.UI.Helper.k.a(view3, view3.getId());
            }
        }
        viewInflate.setAccessibilityDelegate(new C0037a());
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        C0203d c0203d;
        C0203d c0203d2;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() == R.id.btn_accept_TV) {
            if (z) {
                this.J = 1;
            }
            Button button = this.c;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, rVar != null ? rVar.i : null);
        }
        if (view.getId() == R.id.btn_reject_TV) {
            if (z) {
                this.J = 2;
            }
            Button button2 = this.d;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar2 = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, rVar2 != null ? rVar2.j : null);
        }
        if (view.getId() == R.id.btn_mp_TV) {
            if (z) {
                this.J = 3;
            }
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar3 = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button3, rVar3 != null ? rVar3.k : null);
        }
        if (view.getId() == R.id.btn_VL_link_TV) {
            if (z) {
                this.J = 4;
            }
            Button button4 = this.r;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button4 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar4 = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button4, rVar4 != null ? rVar4.s : null);
        }
        if (view.getId() == R.id.tv_close_banner_text) {
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar5 = this.N;
            C0202c c0202c = (rVar5 == null || (c0203d2 = rVar5.h) == null) ? null : c0203d2.i;
            if (c0202c != null) {
                if (Boolean.parseBoolean(c0202c.m)) {
                    Button button5 = this.s;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button5 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.r rVar6 = this.N;
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(z, button5, c0202c, (rVar6 == null || (c0203d = rVar6.h) == null) ? null : c0203d.a, rVar6 != null ? rVar6.a : null);
                } else {
                    Button button6 = this.s;
                    if (button6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button6 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button6, c0202c);
                }
            }
        }
        if (view.getId() == R.id.tv_close_banner) {
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar7 = this.N;
            C0202c c0202c2 = rVar7 != null ? rVar7.i : null;
            if (c0202c2 != null) {
                a(z, c0202c2);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        I i2;
        I i3;
        I i4;
        I i5;
        I i6;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (view.getId() == R.id.btn_accept_TV && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (i6 = this.D) != null) {
            i6.a(11);
        }
        if (view.getId() == R.id.btn_reject_TV && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (i5 = this.D) != null) {
            i5.a(12);
        }
        if (view.getId() == R.id.btn_mp_TV && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (i4 = this.D) != null) {
            i4.a(true);
        }
        if (view.getId() == R.id.tv_close_banner && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (i3 = this.D) != null) {
            i3.a(13);
        }
        if (view.getId() == R.id.tv_close_banner_text && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && (i2 = this.D) != null) {
            i2.a(16);
        }
        if (view.getId() != R.id.btn_VL_link_TV || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            return false;
        }
        I i7 = this.D;
        if (i7 != null) {
            i7.a(15);
        }
        return true;
    }

    public final void onPause() {
        super.onPause();
        try {
            FragmentActivity fragmentActivity = this.C;
            if (fragmentActivity == null || this.L == null) {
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
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, (Context) this.C);
        b();
        a();
        if (this.E != 0 || (fragmentActivity = this.C) == null) {
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView = null;
        }
        CharSequence text = textView.getText();
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.N;
        com.onetrust.otpublishers.headless.accessibility.a.b((Context) fragmentActivity, ((Object) text) + ". " + (rVar != null ? rVar.d() : null));
    }

    public static final void c(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        TextView textView = viewOnKeyListenerC0217a.A;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = viewOnKeyListenerC0217a.A;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        } else {
            textView2 = textView3;
        }
        textView2.sendAccessibilityEvent(8);
    }

    public final void c() {
        try {
            LinearLayout linearLayout = this.B;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        } catch (Exception e) {
            OTLogger.c("OTBannerTVFragment", "Error hiding progress bar: " + e.getMessage());
        }
    }

    public final void a(C0203d c0203d) {
        View view;
        Object next;
        List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a) it.next()).b);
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
        if (c0203d.f == 0) {
            this.F = true;
            ImageButton imageButton = this.l;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            } else {
                view = imageButton;
            }
            view.requestFocus();
            return;
        }
        if (c0203d.i.f() == 0) {
            this.F = true;
            Button button2 = this.s;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            } else {
                view = button2;
            }
            view.requestFocus();
            return;
        }
        this.F = false;
    }

    public static final void b(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus to right side of banner view.");
            View view2 = null;
            if (viewOnKeyListenerC0217a.I) {
                FragmentActivity fragmentActivity = viewOnKeyListenerC0217a.C;
                if (((fragmentActivity == null || viewOnKeyListenerC0217a.L == null) ? null : com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity)) != null && viewOnKeyListenerC0217a.f()) {
                    LinearLayout linearLayout = viewOnKeyListenerC0217a.u;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    } else {
                        view2 = linearLayout;
                    }
                    view2.requestFocus();
                    return;
                }
            }
            if (viewOnKeyListenerC0217a.I && viewOnKeyListenerC0217a.e()) {
                Button button = viewOnKeyListenerC0217a.s;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                if (button.getVisibility() == 0) {
                    Button button2 = viewOnKeyListenerC0217a.s;
                    if (button2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    } else {
                        view2 = button2;
                    }
                    view2.requestFocus();
                    return;
                }
                ImageButton imageButton = viewOnKeyListenerC0217a.l;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                if (imageButton.getVisibility() == 0) {
                    ImageButton imageButton2 = viewOnKeyListenerC0217a.l;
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
            viewOnKeyListenerC0217a.a(viewOnKeyListenerC0217a.J);
        }
    }

    /* JADX WARN: Code duplicated, block: B:273:0x0478  */
    /* JADX WARN: Code duplicated, block: B:295:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:313:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:315:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:316:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:336:0x052d  */
    /* JADX WARN: Code duplicated, block: B:337:0x0532  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    public static final void b(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a) {
        boolean z;
        C0202c c0202cA;
        C0202c c0202cA2;
        NestedScrollView nestedScrollView;
        FragmentActivity fragmentActivity;
        NestedScrollView nestedScrollViewA;
        boolean z2;
        boolean z3;
        NestedScrollView nestedScrollView2;
        NestedScrollView nestedScrollView3;
        NestedScrollView nestedScrollView4;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cM;
        String strB;
        boolean z4;
        Object objPrevious;
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        String str;
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        float f = viewOnKeyListenerC0217a.getResources().getConfiguration().fontScale;
        TextView textView = viewOnKeyListenerC0217a.b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView = null;
        }
        Integer numValueOf = Integer.valueOf(textView.getMeasuredHeight());
        TextView textView2 = viewOnKeyListenerC0217a.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        Integer numValueOf2 = Integer.valueOf(textView2.getMeasuredHeight());
        TextView textView3 = viewOnKeyListenerC0217a.k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView3 = null;
        }
        Integer numValueOf3 = Integer.valueOf(textView3.getMeasuredHeight());
        TextView textView4 = viewOnKeyListenerC0217a.j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        Integer numValueOf4 = Integer.valueOf(textView4.getMeasuredHeight());
        TextView textView5 = viewOnKeyListenerC0217a.o;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
            textView5 = null;
        }
        Integer numValueOf5 = Integer.valueOf(textView5.getMeasuredHeight());
        TextView textView6 = viewOnKeyListenerC0217a.p;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
            textView6 = null;
        }
        Integer numValueOf6 = Integer.valueOf(textView6.getMeasuredHeight());
        TextView textView7 = viewOnKeyListenerC0217a.n;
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
        View view = viewOnKeyListenerC0217a.w;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        viewOnKeyListenerC0217a.H = d > ((double) view.getHeight());
        FragmentActivity fragmentActivity2 = viewOnKeyListenerC0217a.C;
        if (fragmentActivity2 != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = viewOnKeyListenerC0217a.N;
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
            boolean z5 = (viewOnKeyListenerC0217a.L != null ? com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) : null) != null;
            boolean z6 = viewOnKeyListenerC0217a.H || z4 || z5;
            com.onetrust.otpublishers.headless.accessibility.a aVar = viewOnKeyListenerC0217a.L;
            Intrinsics.checkNotNull(aVar);
            aVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null && (viewOnKeyListenerC0217a.H || z4)) {
                Button button = viewOnKeyListenerC0217a.s;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.a(button, R.id.banner_accessibility_out_of_button);
                ImageButton imageButton = viewOnKeyListenerC0217a.l;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton, R.id.banner_accessibility_out_of_button);
            }
            com.onetrust.otpublishers.headless.accessibility.a aVar2 = viewOnKeyListenerC0217a.L;
            Intrinsics.checkNotNull(aVar2);
            aVar2.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null && !viewOnKeyListenerC0217a.H && !z4) {
                Button button2 = viewOnKeyListenerC0217a.s;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button2 = null;
                }
                Button button3 = viewOnKeyListenerC0217a.s;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.a(button2, button3.getId());
                ImageButton imageButton2 = viewOnKeyListenerC0217a.l;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton2 = null;
                }
                ImageButton imageButton3 = viewOnKeyListenerC0217a.l;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton2, imageButton3.getId());
            }
            if (z5) {
                Button button4 = viewOnKeyListenerC0217a.s;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.a(button4, R.id.banner_title_tv);
                ImageButton imageButton4 = viewOnKeyListenerC0217a.l;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton4, R.id.banner_title_tv);
                Button button5 = viewOnKeyListenerC0217a.s;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button5 = null;
                }
                Button button6 = viewOnKeyListenerC0217a.s;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button6 = null;
                }
                button5.setNextFocusUpId(button6.getId());
                ImageButton imageButton5 = viewOnKeyListenerC0217a.l;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton5 = null;
                }
                ImageButton imageButton6 = viewOnKeyListenerC0217a.l;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton6 = null;
                }
                imageButton5.setNextFocusUpId(imageButton6.getId());
            }
            if (z5 && viewOnKeyListenerC0217a.f()) {
                if (z6) {
                    LinearLayout linearLayout = viewOnKeyListenerC0217a.u;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                        linearLayout = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.k.a(linearLayout, R.id.banner_accessibility_out_of_button);
                }
                LinearLayout linearLayout2 = viewOnKeyListenerC0217a.u;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    linearLayout2 = null;
                }
                LinearLayout linearLayout3 = viewOnKeyListenerC0217a.u;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    linearLayout3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.k.b(linearLayout2, linearLayout3.getId());
            }
            if (z5 && z6) {
                TextView textView8 = viewOnKeyListenerC0217a.a;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView8 = null;
                }
                textView8.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
                TextView textView9 = viewOnKeyListenerC0217a.a;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView9 = null;
                }
                textView9.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
            }
            if (viewOnKeyListenerC0217a.I) {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                ArrayList<Button> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a) it2.next()).b);
                }
                boolean z7 = false;
                for (Button button7 : arrayList) {
                    Button button8 = viewOnKeyListenerC0217a.s;
                    if (button8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button8 = null;
                    }
                    if (button8.getVisibility() != 0) {
                        ImageButton imageButton7 = viewOnKeyListenerC0217a.l;
                        if (imageButton7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton7 = null;
                        }
                        imageButton7.getVisibility();
                    }
                    if (button7.getVisibility() == 0) {
                        button7.setNextFocusUpId(R.id.banner_accessibility_out_of_button);
                        button7.setNextFocusDownId(button7.getId());
                        button7.setNextFocusForwardId(button7.getId());
                        if (!z7) {
                            com.onetrust.otpublishers.headless.UI.Helper.k.a(button7, button7.getId());
                            z7 = true;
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
                    com.onetrust.otpublishers.headless.UI.Helper.k.b(button9, button9.getId());
                }
                if (z6 && !viewOnKeyListenerC0217a.f()) {
                    TextView textView10 = viewOnKeyListenerC0217a.q;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                        textView10 = null;
                    }
                    textView10.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
                    Button button10 = viewOnKeyListenerC0217a.s;
                    if (button10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button10 = null;
                    }
                    button10.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
                    ImageButton imageButton8 = viewOnKeyListenerC0217a.l;
                    if (imageButton8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                        imageButton8 = null;
                    }
                    imageButton8.setNextFocusDownId(R.id.banner_accessibility_out_of_button);
                    Button button11 = viewOnKeyListenerC0217a.s;
                    if (button11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button11 = null;
                    }
                    button11.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
                    ImageButton imageButton9 = viewOnKeyListenerC0217a.l;
                    if (imageButton9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                        imageButton9 = null;
                    }
                    imageButton9.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
                    TextView textView11 = viewOnKeyListenerC0217a.q;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                        textView11 = null;
                    }
                    textView11.setNextFocusForwardId(R.id.banner_accessibility_out_of_button);
                } else {
                    com.onetrust.otpublishers.headless.accessibility.a aVar3 = viewOnKeyListenerC0217a.L;
                    Intrinsics.checkNotNull(aVar3);
                    aVar3.getClass();
                    if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) == null) {
                        Button button12 = viewOnKeyListenerC0217a.s;
                        if (button12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button12 = null;
                        }
                        button12.setNextFocusDownId(z6 ? R.id.banner_accessibility_out_of_button : R.id.banner_detail_down_focus_redirector);
                        ImageButton imageButton10 = viewOnKeyListenerC0217a.l;
                        if (imageButton10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton10 = null;
                        }
                        imageButton10.setNextFocusDownId(z6 ? R.id.banner_accessibility_out_of_button : R.id.banner_detail_down_focus_redirector);
                        Button button13 = viewOnKeyListenerC0217a.s;
                        if (button13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button13 = null;
                        }
                        button13.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                        ImageButton imageButton11 = viewOnKeyListenerC0217a.l;
                        if (imageButton11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton11 = null;
                        }
                        imageButton11.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                    } else if (z5 && !viewOnKeyListenerC0217a.f()) {
                        TextView textView12 = viewOnKeyListenerC0217a.q;
                        if (textView12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                            textView12 = null;
                        }
                        textView12.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        Button button14 = viewOnKeyListenerC0217a.s;
                        if (button14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button14 = null;
                        }
                        button14.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        ImageButton imageButton12 = viewOnKeyListenerC0217a.l;
                        if (imageButton12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton12 = null;
                        }
                        imageButton12.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                        Button button15 = viewOnKeyListenerC0217a.s;
                        if (button15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button15 = null;
                        }
                        button15.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                        ImageButton imageButton13 = viewOnKeyListenerC0217a.l;
                        if (imageButton13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton13 = null;
                        }
                        imageButton13.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                        TextView textView13 = viewOnKeyListenerC0217a.q;
                        if (textView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                            textView13 = null;
                        }
                        textView13.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
                    }
                }
                if (z5 && viewOnKeyListenerC0217a.f()) {
                    LinearLayout linearLayout4 = viewOnKeyListenerC0217a.u;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                        linearLayout4 = null;
                    }
                    linearLayout4.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
                }
            } else {
                List<com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a> list2 = com.onetrust.otpublishers.headless.cmp.ui.tv.a.a;
                ArrayList<Button> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((com.onetrust.otpublishers.headless.cmp.ui.tv.a.C0034a) it3.next()).b);
                }
                Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList2);
                for (Button button16 : arrayList2) {
                    Intrinsics.checkNotNull(objFirstOrNull);
                    objFirstOrNull = (Button) objFirstOrNull;
                    if (button16.getVisibility() == 0) {
                        if (z6) {
                            com.onetrust.otpublishers.headless.UI.Helper.k.a(button16, R.id.banner_accessibility_out_of_button);
                        } else {
                            com.onetrust.otpublishers.headless.UI.Helper.k.a(button16, button16.getId());
                        }
                        com.onetrust.otpublishers.headless.UI.Helper.k.b(button16, button16.getId());
                        objFirstOrNull = button16;
                    }
                }
                Button button17 = (Button) objFirstOrNull;
                if (button17 != null) {
                    if (viewOnKeyListenerC0217a.f()) {
                        com.onetrust.otpublishers.headless.accessibility.a aVar4 = viewOnKeyListenerC0217a.L;
                        Intrinsics.checkNotNull(aVar4);
                        aVar4.getClass();
                        if (com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2) != null) {
                            LinearLayout linearLayout5 = viewOnKeyListenerC0217a.u;
                            if (linearLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                                linearLayout5 = null;
                            }
                            button17.setNextFocusDownId(linearLayout5.getId());
                            LinearLayout linearLayout6 = viewOnKeyListenerC0217a.u;
                            if (linearLayout6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                                linearLayout6 = null;
                            }
                            LinearLayout linearLayout7 = viewOnKeyListenerC0217a.u;
                            if (linearLayout7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                                linearLayout7 = null;
                            }
                            linearLayout6.setNextFocusDownId(linearLayout7.getId());
                        } else {
                            button17.setNextFocusForwardId(button17.getId());
                            button17.setNextFocusDownId(button17.getId());
                        }
                    } else {
                        button17.setNextFocusForwardId(button17.getId());
                        button17.setNextFocusDownId(button17.getId());
                    }
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar2 = viewOnKeyListenerC0217a.N;
        C0203d c0203dC = rVar2 != null ? rVar2.c() : null;
        if ((c0203dC != null && c0203dC.d() == 0) || (c0203dC != null && (c0202cA2 = c0203dC.a()) != null && c0202cA2.f() == 0)) {
            z = true;
        } else if (Boolean.parseBoolean((c0203dC == null || (c0202cA = c0203dC.a()) == null) ? null : c0202cA.c())) {
            z = true;
        } else {
            z = false;
        }
        viewOnKeyListenerC0217a.F = z;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar3 = viewOnKeyListenerC0217a.N;
        if (rVar3 != null && (cM = rVar3.m()) != null && (strB = cM.b()) != null) {
            nestedScrollView = null;
            boolean z8 = StringsKt.contains$default(strB, "href", false, 2, (Object) null);
            fragmentActivity = viewOnKeyListenerC0217a.C;
            if (fragmentActivity != null || viewOnKeyListenerC0217a.L == null) {
                nestedScrollViewA = nestedScrollView;
            } else {
                nestedScrollViewA = com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity);
            }
            if (nestedScrollViewA != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = viewOnKeyListenerC0217a.F;
            if (z3 && !viewOnKeyListenerC0217a.H && !z8) {
                OTLogger.a("OTTVBanner", "Banner content is not scrollable, setting focus to button layout " + z3);
                NestedScrollView nestedScrollView5 = viewOnKeyListenerC0217a.w;
                if (nestedScrollView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    nestedScrollView4 = nestedScrollView;
                } else {
                    nestedScrollView4 = nestedScrollView5;
                }
                nestedScrollView4.setFocusable(false);
                nestedScrollView4.setFocusableInTouchMode(false);
                return;
            }
            if (!viewOnKeyListenerC0217a.H || z8 || z2) {
                nestedScrollView2 = viewOnKeyListenerC0217a.w;
                if (nestedScrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                    nestedScrollView3 = nestedScrollView;
                } else {
                    nestedScrollView3 = nestedScrollView2;
                }
                nestedScrollView3.setFocusable(true);
                nestedScrollView3.setFocusableInTouchMode(true);
                viewOnKeyListenerC0217a.a(viewOnKeyListenerC0217a.K);
            }
            return;
        }
        nestedScrollView = null;
        fragmentActivity = viewOnKeyListenerC0217a.C;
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
        z3 = viewOnKeyListenerC0217a.F;
        if (z3) {
        }
        if (viewOnKeyListenerC0217a.H) {
        }
        nestedScrollView2 = viewOnKeyListenerC0217a.w;
        if (nestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            nestedScrollView3 = nestedScrollView;
        } else {
            nestedScrollView3 = nestedScrollView2;
        }
        nestedScrollView3.setFocusable(true);
        nestedScrollView3.setFocusableInTouchMode(true);
        viewOnKeyListenerC0217a.a(viewOnKeyListenerC0217a.K);
    }

    public final void a() {
        int size = this.K.size();
        for (int i = 0; i < size; i++) {
            View view = this.K.get(i);
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() == 0) {
                OTLogger.a("pcTvDownFocusLockedView", "OTBannerTVFragmentChecking the first visible item " + i);
                OTLogger.a("pcTvDownFocusLockedView", "OTBannerTVFragmentChecking the first visible item " + view.getClass().getName());
                if ((view instanceof TextView) && a((TextView) view)) {
                    return;
                }
            }
        }
    }

    public static final void d(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        if (z) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            viewOnKeyListenerC0217a.A = (TextView) view;
        }
    }

    public final boolean a(TextView textView) {
        ViewParent parent = textView.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.a("pcTvDownFocusLockedView", "OTBannerTVFragmentFirst visible view , view : " + textView.getClass().getName());
        this.A = textView;
        return true;
    }

    public final boolean a(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.a("pcTvDownFocusLockedView", "OTBannerTVFragmentLocked the Focus to the last visible item confirmed , view : " + view.getClass().getName());
        if (this.I) {
            view.setNextFocusDownId(R.id.banner_detail_down_focus_redirector);
            view.setNextFocusForwardId(R.id.banner_detail_down_focus_redirector);
            return true;
        }
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    public static final void a(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a, View view, boolean z) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus from Banner detail page.");
            viewOnKeyListenerC0217a.a(viewOnKeyListenerC0217a.J);
        }
    }

    public static final void a(ViewOnKeyListenerC0217a viewOnKeyListenerC0217a) {
        Intrinsics.checkNotNullParameter(viewOnKeyListenerC0217a, "this$0");
        TextView textView = viewOnKeyListenerC0217a.A;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = viewOnKeyListenerC0217a.A;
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
                view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        ViewOnKeyListenerC0217a.d(this.f$0, view2, z);
                    }
                });
            }
        }
    }

    public final void a(com.onetrust.otpublishers.headless.UI.UIProperty.r rVar) {
        String proxyDomainURLString;
        ImageView imageView;
        if (rVar.f().d()) {
            ImageView imageView2 = null;
            if (com.onetrust.otpublishers.headless.Internal.Network.g.a(this.C)) {
                OTConfiguration oTConfiguration = this.G;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                }
                ImageView imageView3 = this.m;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
                    imageView3 = null;
                }
                OTConfiguration oTConfiguration2 = this.G;
                imageView3.setImageDrawable(oTConfiguration2 != null ? oTConfiguration2.getPcLogo() : null);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.Network.g.b(this.C)) {
                FragmentActivity fragmentActivity = this.C;
                Intrinsics.checkNotNull(fragmentActivity);
                if (!com.onetrust.otpublishers.headless.Internal.Network.f.a(fragmentActivity)) {
                    OTConfiguration oTConfiguration3 = this.G;
                    if (oTConfiguration3 == null || oTConfiguration3.getPcLogo() == null) {
                        return;
                    }
                    ImageView imageView4 = this.m;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
                    } else {
                        imageView2 = imageView4;
                    }
                    OTConfiguration oTConfiguration4 = this.G;
                    Intrinsics.checkNotNull(oTConfiguration4);
                    imageView2.setImageDrawable(oTConfiguration4.getPcLogo());
                    return;
                }
            }
            String strB = rVar.f().b();
            try {
                proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB)));
            } catch (MalformedURLException e) {
                OTLogger.c("TV_BANNER", "Error while fetching Banner Logo using proxy" + e.getMessage());
                proxyDomainURLString = null;
            }
            ImageView imageView5 = this.m;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
                imageView = null;
            } else {
                imageView = imageView5;
            }
            com.onetrust.otpublishers.headless.UI.extensions.f.a(R.drawable.ic_ot, 10000, imageView, proxyDomainURLString, strB, "Banner");
        }
    }

    public final void a(int i) {
        C0203d c0203d;
        if (i == 0) {
            com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.N;
            if (rVar == null || (c0203d = rVar.h) == null) {
                return;
            }
            a(c0203d);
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
        Button button5 = this.r;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
        } else {
            button = button5;
        }
        button.requestFocus();
    }

    public final void a(boolean z, C0202c c0202c) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c;
        com.onetrust.otpublishers.headless.UI.UIProperty.r rVar = this.N;
        TextView textView = null;
        ImageButton imageButton = null;
        String str = (rVar == null || (c = rVar.e) == null) ? null : c.c;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.d.d(c0202c.i) || com.onetrust.otpublishers.headless.Internal.d.d(c0202c.j)) {
                return;
            }
            ImageButton imageButton2 = this.l;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            } else {
                imageButton = imageButton2;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(true, c0202c, (ImageView) imageButton, str);
            return;
        }
        ImageButton imageButton3 = this.l;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton3, str);
        TextView textView2 = this.q;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
        } else {
            textView = textView2;
        }
        textView.setTextColor(Color.parseColor(str));
    }

    public final void b(com.onetrust.otpublishers.headless.UI.UIProperty.r rVar) {
        String string;
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.l lVarI = rVar.i();
            Intrinsics.checkNotNullExpressionValue(lVarI, "getPolicyLinkProperty(...)");
            String strD = lVarI.d();
            boolean z = com.onetrust.otpublishers.headless.Internal.b.b(lVarI.c()) && !com.onetrust.otpublishers.headless.Internal.d.d(strD) && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
            LinearLayout linearLayout = this.u;
            TextView textView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                linearLayout = null;
            }
            linearLayout.setVisibility(z ? 0 : 8);
            if (z) {
                FragmentActivity fragmentActivity = this.C;
                if (fragmentActivity != null && this.L != null && com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) != null) {
                    linearLayout.setFocusable(true);
                    linearLayout.setFocusableInTouchMode(true);
                    linearLayout.setImportantForAccessibility(1);
                }
                LinearLayout linearLayout2 = this.h;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(0);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    String strB = rVar.b();
                    String strC = rVar.m().c();
                    ImageView imageView = this.t;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCode");
                        imageView = null;
                    }
                    OTQRCodeUtils.a(strD, activity, strB, strC, imageView);
                }
                String strB2 = lVarI.b().b();
                if (strB2 != null) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strB2)) {
                        strB2 = null;
                    }
                    if (strB2 != null) {
                        TextView textView2 = this.v;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                            textView2 = null;
                        }
                        textView2.setText(strB2);
                    }
                }
                String strC2 = rVar.m().c();
                if (strC2 != null) {
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strC2)) {
                        strC2 = null;
                    }
                    if (strC2 != null) {
                        TextView textView3 = this.v;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                            textView3 = null;
                        }
                        textView3.setTextColor(Color.parseColor(strC2));
                    }
                }
                TextView textView4 = this.v;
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
