package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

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
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/i1;", "Landroidx/fragment/app/Fragment;", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPBannerTVFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPBannerTVFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPBannerTVFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1345:1\n1#2:1346\n*E\n"})
public final class i1 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public TextView A;
    public LinearLayout B;

    @Nullable
    public androidx.fragment.app.r C;

    @Nullable
    public t D;
    public int E;
    public boolean F;

    @Nullable
    public OTConfiguration G;
    public boolean I;
    public int J;

    @Nullable
    public com.onetrust.otpublishers.headless.accessibility.d L;
    public boolean M;
    public Trace O;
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

    @NotNull
    public final ArrayList<View> K = new ArrayList<>();

    @Nullable
    public com.onetrust.otpublishers.headless.UI.UIProperty.w N = new com.onetrust.otpublishers.headless.UI.UIProperty.w();

    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(@NotNull View view, @NotNull AccessibilityEvent accessibilityEvent) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityEvent, "event");
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText().clear();
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setContentDescription(null);
            accessibilityNodeInfo.setText(null);
        }
    }

    public static final void A0(i1 i1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus to right side of banner view.");
            View view2 = null;
            if (i1Var.I) {
                androidx.fragment.app.r rVar = i1Var.C;
                if (((rVar == null || i1Var.L == null) ? null : com.onetrust.otpublishers.headless.accessibility.d.a(rVar)) != null && i1Var.E0()) {
                    LinearLayout linearLayout = i1Var.u;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    } else {
                        view2 = linearLayout;
                    }
                    view2.requestFocus();
                    return;
                }
            }
            if (!i1Var.I || !i1Var.D0()) {
                i1Var.a(i1Var.J);
                return;
            }
            Button button = i1Var.s;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                button = null;
            }
            if (button.getVisibility() == 0) {
                Button button2 = i1Var.s;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                } else {
                    view2 = button2;
                }
                view2.requestFocus();
                return;
            }
            ImageButton imageButton = i1Var.l;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton = null;
            }
            if (imageButton.getVisibility() == 0) {
                ImageButton imageButton2 = i1Var.l;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                } else {
                    view2 = imageButton2;
                }
                view2.requestFocus();
            }
        }
    }

    public static final void C0(i1 i1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        if (z) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            i1Var.A = (TextView) view;
        }
    }

    public static Button h0(Button button, Button button2, boolean z) {
        if (button.getVisibility() != 0) {
            return button2;
        }
        if (z) {
            button.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
        } else {
            button.setNextFocusLeftId(button.getId());
        }
        button.setNextFocusRightId(button.getId());
        return button;
    }

    public static final void m0(i1 i1Var) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        TextView textView = i1Var.A;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = i1Var.A;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        } else {
            textView2 = textView3;
        }
        textView2.sendAccessibilityEvent(8);
    }

    public static final void o0(final i1 i1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Moving focus from outside the button view");
            if (i1Var.I) {
                i1Var.K0();
                return;
            }
            View view2 = null;
            if (i1Var.M) {
                i1Var.M = false;
                View view3 = i1Var.w;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
                } else {
                    view2 = view3;
                }
                view2.requestFocus();
                return;
            }
            if (i1Var.A == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            }
            View view4 = i1Var.w;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view2 = view4;
            }
            view2.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.f1
                @Override // java.lang.Runnable
                public final void run() {
                    i1.m0(this.a);
                }
            });
        }
    }

    public static boolean s0(Button button, boolean z) {
        if (button.getVisibility() == 0) {
            button.setNextFocusUpId(mi0.d.banner_accessibility_out_of_button);
            button.setNextFocusDownId(button.getId());
            button.setNextFocusForwardId(button.getId());
            if (!z) {
                button.setNextFocusLeftId(button.getId());
                return true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:267:0x0429  */
    /* JADX WARN: Code duplicated, block: B:289:0x046d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    public static final void w0(i1 i1Var) {
        boolean z;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarA;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarA2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarM;
        String strC;
        boolean z2;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        String str;
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        float f = i1Var.getResources().getConfiguration().fontScale;
        TextView textView = i1Var.b;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView = null;
        }
        Integer numValueOf = Integer.valueOf(textView.getMeasuredHeight());
        TextView textView2 = i1Var.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        Integer numValueOf2 = Integer.valueOf(textView2.getMeasuredHeight());
        TextView textView3 = i1Var.k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView3 = null;
        }
        Integer numValueOf3 = Integer.valueOf(textView3.getMeasuredHeight());
        TextView textView4 = i1Var.j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        Integer numValueOf4 = Integer.valueOf(textView4.getMeasuredHeight());
        TextView textView5 = i1Var.o;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
            textView5 = null;
        }
        Integer numValueOf5 = Integer.valueOf(textView5.getMeasuredHeight());
        TextView textView6 = i1Var.p;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
            textView6 = null;
        }
        Integer numValueOf6 = Integer.valueOf(textView6.getMeasuredHeight());
        TextView textView7 = i1Var.n;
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
        View view2 = i1Var.w;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view2 = null;
        }
        i1Var.H = d > ((double) view2.getHeight());
        androidx.fragment.app.r rVar = i1Var.C;
        if (rVar != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = i1Var.N;
            if (wVar == null || (cVar = wVar.e) == null || (str = cVar.e) == null) {
                z2 = false;
            } else {
                Intrinsics.checkNotNull(str);
                if (StringsKt.contains$default(str, "href", false, 2, (Object) null)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            boolean z3 = (i1Var.L != null ? com.onetrust.otpublishers.headless.accessibility.d.a(rVar) : null) != null;
            boolean z4 = i1Var.H || z2 || z3;
            com.onetrust.otpublishers.headless.accessibility.d dVar = i1Var.L;
            Intrinsics.checkNotNull(dVar);
            dVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) == null && (i1Var.H || z2)) {
                Button button = i1Var.s;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button = null;
                }
                button.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
                ImageButton imageButton = i1Var.l;
                if (imageButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton = null;
                }
                imageButton.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
            }
            com.onetrust.otpublishers.headless.accessibility.d dVar2 = i1Var.L;
            Intrinsics.checkNotNull(dVar2);
            dVar2.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) == null && !i1Var.H && !z2) {
                Button button2 = i1Var.s;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button2 = null;
                }
                Button button3 = i1Var.s;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button3 = null;
                }
                button2.setNextFocusLeftId(button3.getId());
                ImageButton imageButton2 = i1Var.l;
                if (imageButton2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton2 = null;
                }
                ImageButton imageButton3 = i1Var.l;
                if (imageButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton3 = null;
                }
                imageButton2.setNextFocusLeftId(imageButton3.getId());
            }
            if (z3) {
                Button button4 = i1Var.s;
                if (button4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button4 = null;
                }
                button4.setNextFocusLeftId(mi0.d.banner_title_tv);
                ImageButton imageButton4 = i1Var.l;
                if (imageButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton4 = null;
                }
                imageButton4.setNextFocusLeftId(mi0.d.banner_title_tv);
                Button button5 = i1Var.s;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button5 = null;
                }
                Button button6 = i1Var.s;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button6 = null;
                }
                button5.setNextFocusUpId(button6.getId());
                ImageButton imageButton5 = i1Var.l;
                if (imageButton5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton5 = null;
                }
                ImageButton imageButton6 = i1Var.l;
                if (imageButton6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                    imageButton6 = null;
                }
                imageButton5.setNextFocusUpId(imageButton6.getId());
            }
            if (z3 && i1Var.E0()) {
                if (z4) {
                    LinearLayout linearLayout = i1Var.u;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                        linearLayout = null;
                    }
                    linearLayout.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
                }
                LinearLayout linearLayout2 = i1Var.u;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    linearLayout2 = null;
                }
                LinearLayout linearLayout3 = i1Var.u;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                    linearLayout3 = null;
                }
                linearLayout2.setNextFocusRightId(linearLayout3.getId());
            }
            if (z3 && z4) {
                TextView textView8 = i1Var.a;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView8 = null;
                }
                textView8.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
                TextView textView9 = i1Var.a;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                    textView9 = null;
                }
                textView9.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
            }
            if (i1Var.I) {
                Button button7 = i1Var.c;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                    button7 = null;
                }
                Intrinsics.checkNotNull(button7);
                boolean zS0 = s0(button7, false);
                Button button8 = i1Var.d;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                    button8 = null;
                }
                Intrinsics.checkNotNull(button8);
                boolean zS1 = s0(button8, zS0);
                Button button9 = i1Var.e;
                if (button9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                    button9 = null;
                }
                boolean zS2 = s0(button9, zS1);
                Button button10 = i1Var.r;
                if (button10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                    button10 = null;
                }
                s0(button10, zS2);
                Button button11 = i1Var.r;
                if (button11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                    button11 = null;
                }
                Button button12 = i1Var.e;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                    button12 = null;
                }
                Button button13 = i1Var.d;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                    button13 = null;
                }
                Intrinsics.checkNotNull(button13);
                Button button14 = i1Var.c;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                    button14 = null;
                }
                Intrinsics.checkNotNull(button14);
                if (button11.getVisibility() == 0) {
                    button11.setNextFocusRightId(button11.getId());
                } else if (button12.getVisibility() == 0) {
                    button12.setNextFocusRightId(button12.getId());
                } else if (button13.getVisibility() == 0) {
                    button13.setNextFocusRightId(button13.getId());
                } else if (button14.getVisibility() == 0) {
                    button14.setNextFocusRightId(button14.getId());
                }
                if (!z4 || i1Var.E0()) {
                    com.onetrust.otpublishers.headless.accessibility.d dVar3 = i1Var.L;
                    Intrinsics.checkNotNull(dVar3);
                    dVar3.getClass();
                    if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) == null) {
                        Button button15 = i1Var.s;
                        if (button15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button15 = null;
                        }
                        button15.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        ImageButton imageButton7 = i1Var.l;
                        if (imageButton7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton7 = null;
                        }
                        imageButton7.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        Button button16 = i1Var.s;
                        if (button16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button16 = null;
                        }
                        button16.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                        ImageButton imageButton8 = i1Var.l;
                        if (imageButton8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton8 = null;
                        }
                        imageButton8.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                    } else if (z3 && !i1Var.E0()) {
                        TextView textView10 = i1Var.q;
                        if (textView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                            textView10 = null;
                        }
                        textView10.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        Button button17 = i1Var.s;
                        if (button17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button17 = null;
                        }
                        button17.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        ImageButton imageButton9 = i1Var.l;
                        if (imageButton9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton9 = null;
                        }
                        imageButton9.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        Button button18 = i1Var.s;
                        if (button18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                            button18 = null;
                        }
                        button18.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                        ImageButton imageButton10 = i1Var.l;
                        if (imageButton10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                            imageButton10 = null;
                        }
                        imageButton10.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                        TextView textView11 = i1Var.q;
                        if (textView11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                            textView11 = null;
                        }
                        textView11.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                    }
                } else {
                    TextView textView12 = i1Var.q;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                        textView12 = null;
                    }
                    textView12.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
                    Button button19 = i1Var.s;
                    if (button19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button19 = null;
                    }
                    button19.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
                    ImageButton imageButton11 = i1Var.l;
                    if (imageButton11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                        imageButton11 = null;
                    }
                    imageButton11.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
                    Button button20 = i1Var.s;
                    if (button20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button20 = null;
                    }
                    button20.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
                    ImageButton imageButton12 = i1Var.l;
                    if (imageButton12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                        imageButton12 = null;
                    }
                    imageButton12.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
                    TextView textView13 = i1Var.q;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                        textView13 = null;
                    }
                    textView13.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
                }
                if (z3 && i1Var.E0()) {
                    LinearLayout linearLayout4 = i1Var.u;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                        linearLayout4 = null;
                    }
                    linearLayout4.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                }
            } else {
                Button button21 = i1Var.c;
                if (button21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                    button21 = null;
                }
                Button button22 = i1Var.c;
                if (button22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                    button22 = null;
                }
                Intrinsics.checkNotNull(button22);
                Intrinsics.checkNotNull(button21);
                Button buttonH0 = h0(button22, button21, z4);
                Button button23 = i1Var.d;
                if (button23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                    button23 = null;
                }
                Intrinsics.checkNotNull(button23);
                Button buttonH1 = h0(button23, buttonH0, z4);
                Button button24 = i1Var.e;
                if (button24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                    button24 = null;
                }
                Button buttonH2 = h0(button24, buttonH1, z4);
                Button button25 = i1Var.r;
                if (button25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                    button25 = null;
                }
                Button buttonH3 = h0(button25, buttonH2, z4);
                if (i1Var.E0()) {
                    com.onetrust.otpublishers.headless.accessibility.d dVar4 = i1Var.L;
                    Intrinsics.checkNotNull(dVar4);
                    dVar4.getClass();
                    if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) == null) {
                        buttonH3.setNextFocusForwardId(buttonH3.getId());
                        buttonH3.setNextFocusDownId(buttonH3.getId());
                    } else {
                        LinearLayout linearLayout5 = i1Var.u;
                        if (linearLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                            linearLayout5 = null;
                        }
                        LinearLayout linearLayout6 = i1Var.u;
                        if (linearLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                            linearLayout6 = null;
                        }
                        linearLayout5.setNextFocusDownId(linearLayout6.getId());
                    }
                } else {
                    buttonH3.setNextFocusForwardId(buttonH3.getId());
                    buttonH3.setNextFocusDownId(buttonH3.getId());
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar2 = i1Var.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVarC = wVar2 != null ? wVar2.c() : null;
        if ((iVarC == null || iVarC.d() != 0) && (iVarC == null || (hVarA2 = iVarC.a()) == null || hVarA2.g() != 0)) {
            if (Boolean.parseBoolean((iVarC == null || (hVarA = iVarC.a()) == null) ? null : hVarA.d())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        i1Var.F = z;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar3 = i1Var.N;
        boolean z5 = (wVar3 == null || (cVarM = wVar3.m()) == null || (strC = cVarM.c()) == null || !StringsKt.contains$default(strC, "href", false, 2, (Object) null)) ? false : true;
        androidx.fragment.app.r rVar2 = i1Var.C;
        boolean z6 = ((rVar2 == null || i1Var.L == null) ? null : com.onetrust.otpublishers.headless.accessibility.d.a(rVar2)) != null;
        boolean z7 = i1Var.F;
        if (!z7 && !i1Var.H && !z5) {
            OTLogger.c("OTTVBanner", "Banner content is not scrollable, setting focus to button layout " + z7);
            View view3 = i1Var.w;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view = view3;
            }
            view.setFocusable(false);
            view.setFocusableInTouchMode(false);
            return;
        }
        if (i1Var.H || z5 || z6) {
            View view4 = i1Var.w;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            } else {
                view = view4;
            }
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            i1Var.p0(i1Var.K);
        }
    }

    public static final void x0(i1 i1Var, View view, boolean z) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus from Banner detail page.");
            i1Var.a(i1Var.J);
        }
    }

    public static final void z0(i1 i1Var) {
        Intrinsics.checkNotNullParameter(i1Var, "this$0");
        TextView textView = i1Var.A;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
            textView = null;
        }
        textView.requestFocus();
        TextView textView3 = i1Var.A;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstFocusedDetailViewItem");
        } else {
            textView2 = textView3;
        }
        textView2.sendAccessibilityEvent(8);
    }

    public final void B0() {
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
        view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.b1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view4, boolean z) {
                i1.x0(this.a, view4, z);
            }
        });
        View view4 = this.y;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightFocusRedirectorView");
            view4 = null;
        }
        view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.c1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view5, boolean z) {
                i1.A0(this.a, view5, z);
            }
        });
        View view5 = this.z;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("movingFocusFromButtonView");
        } else {
            view = view5;
        }
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.d1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view6, boolean z) {
                i1.o0(this.a, view6, z);
            }
        });
    }

    public final boolean D0() {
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

    public final boolean E0() {
        LinearLayout linearLayout = this.u;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
            linearLayout = null;
        }
        return linearLayout.getVisibility() == 0;
    }

    public final void F0() {
        ImageButton imageButton;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        TextView textView;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.N;
        if (StringsKt.equals(wVar != null ? wVar.q : null, "bottom", true)) {
            this.I = true;
            LinearLayout linearLayout = this.g;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.weight = 1.0f;
            layoutParams.setMargins(0, 0, 12, 0);
            layoutParams.gravity = 16;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.weight = 1.0f;
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams2.gravity = 16;
            LinearLayout linearLayout2 = this.h;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout2 = null;
            }
            Button button = this.c;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button = null;
            }
            linearLayout2.removeView(button);
            LinearLayout linearLayout3 = this.h;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout3 = null;
            }
            Button button2 = this.d;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button2 = null;
            }
            linearLayout3.removeView(button2);
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout4 = null;
            }
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button3 = null;
            }
            linearLayout4.removeView(button3);
            LinearLayout linearLayout5 = this.h;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout5 = null;
            }
            Button button4 = this.r;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button4 = null;
            }
            linearLayout5.removeView(button4);
            LinearLayout linearLayout6 = this.g;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout6 = null;
            }
            Button button5 = this.c;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button5 = null;
            }
            linearLayout6.addView(button5, layoutParams);
            LinearLayout linearLayout7 = this.g;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout7 = null;
            }
            Button button6 = this.d;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button6 = null;
            }
            linearLayout7.addView(button6, layoutParams);
            LinearLayout linearLayout8 = this.g;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout8 = null;
            }
            Button button7 = this.e;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button7 = null;
            }
            linearLayout8.addView(button7, layoutParams);
            LinearLayout linearLayout9 = this.g;
            if (linearLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout9 = null;
            }
            Button button8 = this.r;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button8 = null;
            }
            linearLayout9.addView(button8, layoutParams2);
        } else {
            LinearLayout linearLayout10 = this.g;
            if (linearLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout10 = null;
            }
            linearLayout10.setVisibility(8);
            LinearLayout linearLayout11 = this.h;
            if (linearLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutButtonRight");
                linearLayout11 = null;
            }
            linearLayout11.setVisibility(0);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar2 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = wVar2 != null ? wVar2.c : null;
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView2 = null;
        }
        j0(textView2, cVar);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar3 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = wVar3 != null ? wVar3.e : null;
        TextView textView3 = this.b;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView3 = null;
        }
        j0(textView3, cVar2);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar4 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = wVar4 != null ? wVar4.d : null;
        TextView textView4 = this.j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        j0(textView4, cVar3);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar5 = this.N;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = wVar5 != null ? wVar5.f : null;
        TextView textView5 = this.k;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView5 = null;
        }
        j0(textView5, cVar4);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar6 = this.N;
        String str = wVar6 != null ? wVar6.r : null;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar5 = wVar6 != null ? wVar6.g : null;
        if (cVar5 != null && !com.onetrust.otpublishers.headless.Internal.d.v(cVar5.e) && String.valueOf(true).equalsIgnoreCase(cVar5.d)) {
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
                textView.setTextColor(Color.parseColor(cVar5.c));
                androidx.fragment.app.r rVar = this.C;
                if (rVar != null) {
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(rVar, textView, cVar5.e);
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar7 = this.N;
        if (wVar7 != null) {
            l0(wVar7);
            String str2 = wVar7.a;
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerBGLayout");
                relativeLayout = null;
            }
            relativeLayout.setBackgroundColor(Color.parseColor(str2));
            LinearLayout linearLayout12 = this.g;
            if (linearLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonLayoutBottom");
                linearLayout12 = null;
            }
            linearLayout12.setBackgroundColor(Color.parseColor(str2));
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = wVar7.i;
            Intrinsics.checkNotNullExpressionValue(hVar, "getAcceptAllButtonProperty(...)");
            Button button9 = this.c;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button9 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar, button9);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = wVar7.j;
            Intrinsics.checkNotNullExpressionValue(hVar2, "getRejectAllButtonProperty(...)");
            Button button10 = this.d;
            if (button10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button10 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar2, button10);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3 = wVar7.k;
            Intrinsics.checkNotNullExpressionValue(hVar3, "getShowPreferencesButtonProperty(...)");
            Button button11 = this.e;
            if (button11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button11 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar3, button11);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar4 = wVar7.s;
            if (hVar4 != null) {
                Button button12 = this.r;
                if (button12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                    button12 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar4, button12);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2 = wVar7.h;
            Intrinsics.checkNotNullExpressionValue(iVar2, "getCloseButtonProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar5 = wVar7.i;
            Intrinsics.checkNotNullExpressionValue(hVar5, "getAcceptAllButtonProperty(...)");
            q0(false, hVar5);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar6 = iVar2.i;
            if ((hVar6 != null && hVar6.g() == 0) || iVar2.g || iVar2.h.c == 0) {
                LinearLayout linearLayout13 = this.i;
                if (linearLayout13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
                    linearLayout13 = null;
                }
                if (linearLayout13 != null) {
                    linearLayout13.setVisibility(0);
                }
            } else {
                LinearLayout linearLayout14 = this.i;
                if (linearLayout14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLayout");
                    linearLayout14 = null;
                }
                if (linearLayout14 != null) {
                    linearLayout14.setVisibility(8);
                }
            }
            TextView textView6 = this.q;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                textView6 = null;
            }
            if (textView6 != null) {
                textView6.setText(iVar2.h.b());
            }
            ImageButton imageButton2 = this.l;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton2 = null;
            }
            if (imageButton2 != null) {
                imageButton2.setVisibility(iVar2.h.c);
            }
            TextView textView7 = this.q;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
                textView7 = null;
            }
            if (textView7 != null) {
                textView7.setVisibility(iVar2.h.c);
            }
            ImageButton imageButton3 = this.l;
            if (imageButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
                imageButton3 = null;
            }
            if (imageButton3 != null) {
                imageButton3.setContentDescription(iVar2.h.b());
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(iVar2.i.e())) {
                Button button13 = this.s;
                if (button13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button13 = null;
                }
                button13.setText(iVar2.i.e());
                Button button14 = this.s;
                if (button14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                    button14 = null;
                }
                button14.setVisibility(0);
                if (iVar2.g) {
                    String strF = iVar2.i.f();
                    Button button15 = this.s;
                    if (button15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button15 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.j.c(button15, strF, wVar7.a);
                } else {
                    com.onetrust.otpublishers.headless.UI.UIProperty.h hVar7 = iVar2.i;
                    Button button16 = this.s;
                    if (button16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button16 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar7, button16);
                }
            }
            v0(wVar7);
            if (this.E == 0) {
                k0(iVar2);
            } else {
                G0();
            }
        }
        View view = this.w;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.e1
            @Override // java.lang.Runnable
            public final void run() {
                i1.w0(this.a);
            }
        });
        androidx.fragment.app.r rVar2 = this.C;
        if (rVar2 != null && this.L != null && com.onetrust.otpublishers.headless.accessibility.d.a(rVar2) != null) {
            if (this.E == 0) {
                com.onetrust.otpublishers.headless.UI.UIProperty.w wVar8 = this.N;
                if (wVar8 != null && (iVar = wVar8.h) != null) {
                    Intrinsics.checkNotNull(iVar);
                    k0(iVar);
                }
            } else {
                G0();
            }
            TextView textView8 = this.j;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
                textView8 = null;
            }
            if (textView8 != null) {
                androidx.core.view.r0.o0(textView8, true);
            }
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
                textView9 = null;
            }
            if (textView9 != null) {
                androidx.core.view.r0.o0(textView9, true);
                if (textView9.getVisibility() == 0) {
                    textView9.setFocusableInTouchMode(true);
                    textView9.setImportantForAccessibility(1);
                }
            }
        }
        Button button17 = this.e;
        if (button17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            button17 = null;
        }
        button17.setAccessibilityDelegate(new p1(this));
        Button button18 = this.c;
        if (button18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            button18 = null;
        }
        button18.setAccessibilityDelegate(new r1(this));
        Button button19 = this.d;
        if (button19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            button19 = null;
        }
        button19.setAccessibilityDelegate(new t1(this));
        Button button20 = this.r;
        if (button20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
            button20 = null;
        }
        button20.setAccessibilityDelegate(new v1(this));
        Button button21 = this.s;
        if (button21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
            button21 = null;
        }
        button21.setAccessibilityDelegate(new y1(this));
        ImageButton imageButton4 = this.l;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton = null;
        } else {
            imageButton = imageButton4;
        }
        imageButton.setAccessibilityDelegate(new c2(this));
    }

    public final void G0() {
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

    public final void K0() {
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar;
        AccessibilityManager accessibilityManagerA;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        String str;
        View view = null;
        if (!this.H && ((wVar = this.N) == null || (cVar = wVar.e) == null || (str = cVar.e) == null || !StringsKt.contains$default(str, "href", false, 2, (Object) null))) {
            if (this.L != null) {
                androidx.fragment.app.r rVar = this.C;
                Intrinsics.checkNotNull(rVar);
                accessibilityManagerA = com.onetrust.otpublishers.headless.accessibility.d.a(rVar);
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
        view.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.g1
            @Override // java.lang.Runnable
            public final void run() {
                i1.z0(this.a);
            }
        });
    }

    public final void a() {
        int size = this.K.size();
        for (int i = 0; i < size; i++) {
            View view = this.K.get(i);
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() == 0) {
                OTLogger.c("pcTvDownFocusLockedView", "OTBannerTVFragmentChecking the first visible item " + i);
                OTLogger.c("pcTvDownFocusLockedView", "OTBannerTVFragmentChecking the first visible item " + view.getClass().getName());
                if ((view instanceof TextView) && t0((TextView) view)) {
                    return;
                }
            }
        }
    }

    public final void j0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        if (cVar != null) {
            String str = cVar.e;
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
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, cVar.c));
            }
            androidx.fragment.app.r rVar = this.C;
            if (rVar == null || textView == null) {
                return;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(rVar, textView, cVar.e);
        }
    }

    public final void k0(com.onetrust.otpublishers.headless.UI.UIProperty.i iVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.N;
        View view = null;
        if (wVar != null && (hVar3 = wVar.i) != null && hVar3.g() == 0) {
            Button button = this.c;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
            } else {
                view = button;
            }
            view.requestFocus();
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar2 = this.N;
        Integer numValueOf = (wVar2 == null || (hVar2 = wVar2.j) == null) ? null : Integer.valueOf(hVar2.g());
        if (numValueOf != null && numValueOf.intValue() == 0) {
            Button button2 = this.d;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
            } else {
                view = button2;
            }
            view.requestFocus();
            return;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar3 = this.N;
        Integer numValueOf2 = (wVar3 == null || (hVar = wVar3.k) == null) ? null : Integer.valueOf(hVar.g());
        if (numValueOf2 != null && numValueOf2.intValue() == 0) {
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
            } else {
                view = button3;
            }
            view.requestFocus();
            return;
        }
        if (iVar.f == 0) {
            this.F = true;
            ImageButton imageButton = this.l;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            } else {
                view = imageButton;
            }
            if (view != null) {
                view.requestFocus();
                return;
            }
            return;
        }
        if (iVar.i.g() != 0) {
            this.F = false;
            return;
        }
        this.F = true;
        Button button4 = this.s;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
        } else {
            view = button4;
        }
        view.requestFocus();
    }

    public final void l0(com.onetrust.otpublishers.headless.UI.UIProperty.w wVar) {
        String proxyDomainURLString;
        ImageView imageView;
        if (wVar.f().d()) {
            ImageView imageView2 = null;
            if (com.onetrust.otpublishers.headless.Internal.Network.n.b(this.C)) {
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
            if (com.onetrust.otpublishers.headless.Internal.Network.n.c(this.C)) {
                androidx.fragment.app.r rVar = this.C;
                Intrinsics.checkNotNull(rVar);
                if (!com.onetrust.otpublishers.headless.Internal.Network.m.a(rVar)) {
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
            String strB = wVar.f().b();
            try {
                proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB)));
            } catch (MalformedURLException e) {
                OTLogger.g("TV_BANNER", "Error while fetching Banner Logo using proxy" + e.getMessage());
                proxyDomainURLString = null;
            }
            ImageView imageView5 = this.m;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerLogo");
                imageView = null;
            } else {
                imageView = imageView5;
            }
            com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ot, 10000, imageView, proxyDomainURLString, strB, "Banner");
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        TraceMachine.startTracing("a");
        try {
            TraceMachine.enterMethod(this.O, "a#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        this.C = getActivity();
        TraceMachine.exitMethod();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        AccessibilityManager accessibilityManagerA;
        try {
            TraceMachine.enterMethod(this.O, "a#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        androidx.fragment.app.r rVar = this.C;
        Intrinsics.checkNotNull(rVar);
        int i = mi0.e.fragment_ot_tv_banner;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        androidx.fragment.app.r rVar2 = this.C;
        Intrinsics.checkNotNull(rVar2);
        Intrinsics.checkNotNullParameter(rVar2, "context");
        this.N = new com.onetrust.otpublishers.headless.cmp.c(22, rVar2).f(false);
        View viewFindViewById = viewInflate.findViewById(mi0.d.banner_detail_pane_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view = (NestedScrollView) viewFindViewById;
        this.w = view;
        ArrayList<View> arrayList = this.K;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedScrollView");
            view = null;
        }
        arrayList.add(view);
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.banner_ad_after_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.n = textView;
        ArrayList<View> arrayList2 = this.K;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterTitle");
            textView = null;
        }
        arrayList2.add(textView);
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.banner_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.b = textView2;
        ArrayList<View> arrayList3 = this.K;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerDesc");
            textView2 = null;
        }
        arrayList3.add(textView2);
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.banner_ad_after_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        this.o = textView3;
        ArrayList<View> arrayList4 = this.K;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDesc");
            textView3 = null;
        }
        arrayList4.add(textView3);
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.banner_iab_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        this.j = textView4;
        ArrayList<View> arrayList5 = this.K;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabTitle");
            textView4 = null;
        }
        arrayList5.add(textView4);
        View viewFindViewById6 = viewInflate.findViewById(mi0.d.banner_iab_desc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        this.k = textView5;
        ArrayList<View> arrayList6 = this.K;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabDesc");
            textView5 = null;
        }
        arrayList6.add(textView5);
        View viewFindViewById7 = viewInflate.findViewById(mi0.d.banner_ad_after_dpd_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById7;
        this.p = textView6;
        ArrayList<View> arrayList7 = this.K;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerDescriptionTextAfterDPD");
            textView6 = null;
        }
        arrayList7.add(textView6);
        View viewFindViewById8 = viewInflate.findViewById(mi0.d.btn_accept_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.c = (Button) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(mi0.d.btn_reject_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.d = (Button) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(mi0.d.btn_mp_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.e = (Button) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(mi0.d.banner_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.a = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(mi0.d.ot_banner_main);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.f = (RelativeLayout) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(mi0.d.tv_close_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.l = (ImageButton) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(mi0.d.ot_tv_banner_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.m = (ImageView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(mi0.d.btn_VL_link_TV);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.r = (Button) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(mi0.d.tv_close_banner_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.s = (Button) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(mi0.d.button_layout_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.g = (LinearLayout) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(mi0.d.button_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.h = (LinearLayout) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(mi0.d.tv_qr_code_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.u = (LinearLayout) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(mi0.d.qrcode_img_tv_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.t = (ImageView) viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(mi0.d.tv_qr_code_text_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.v = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(mi0.d.tv_close_frame);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.i = (LinearLayout) viewFindViewById22;
        View viewFindViewById23 = viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.q = (TextView) viewFindViewById23;
        View viewFindViewById24 = viewInflate.findViewById(mi0.d.banner_detail_down_focus_redirector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.x = viewFindViewById24;
        View viewFindViewById25 = viewInflate.findViewById(mi0.d.banner_accessibility_focus_bridge_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.y = viewFindViewById25;
        View viewFindViewById26 = viewInflate.findViewById(mi0.d.banner_accessibility_out_of_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.z = viewFindViewById26;
        View viewFindViewById27 = viewInflate.findViewById(mi0.d.ot_progress_banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        this.B = (LinearLayout) viewFindViewById27;
        B0();
        if (getArguments() != null && requireArguments().containsKey("OT_TV_FOCUSED_BTN")) {
            this.E = requireArguments().getInt("OT_TV_FOCUSED_BTN");
        }
        this.L = new com.onetrust.otpublishers.headless.accessibility.d();
        F0();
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
        textView7.setNextFocusLeftId(textView8.getId());
        if (!D0()) {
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
            textView9.setNextFocusRightId(textView10.getId());
        }
        for (View view2 : this.K) {
            if (view2 != null) {
                if (!this.I) {
                    view2.setNextFocusRightId(mi0.d.banner_accessibility_focus_bridge_right);
                } else if (D0()) {
                    view2.setNextFocusRightId(mi0.d.banner_accessibility_focus_bridge_right);
                } else {
                    if (this.L != null) {
                        androidx.fragment.app.r rVar3 = this.C;
                        Intrinsics.checkNotNull(rVar3);
                        accessibilityManagerA = com.onetrust.otpublishers.headless.accessibility.d.a(rVar3);
                    } else {
                        accessibilityManagerA = null;
                    }
                    if (accessibilityManagerA == null || !E0()) {
                        view2.setNextFocusRightId(view2.getId());
                    } else {
                        view2.setNextFocusRightId(mi0.d.banner_accessibility_focus_bridge_right);
                    }
                }
            }
        }
        for (View view3 : this.K) {
            if (view3 != null) {
                view3.setNextFocusLeftId(view3.getId());
            }
        }
        viewInflate.setAccessibilityDelegate(new a());
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar2;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() == mi0.d.btn_accept_TV) {
            if (z) {
                this.J = 1;
            }
            Button button = this.c;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnAcceptTV");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, wVar != null ? wVar.i : null);
        }
        if (view.getId() == mi0.d.btn_reject_TV) {
            if (z) {
                this.J = 2;
            }
            Button button2 = this.d;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnRejectTV");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar2 = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button2, wVar2 != null ? wVar2.j : null);
        }
        if (view.getId() == mi0.d.btn_mp_TV) {
            if (z) {
                this.J = 3;
            }
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnManagePrefTV");
                button3 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar3 = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button3, wVar3 != null ? wVar3.k : null);
        }
        if (view.getId() == mi0.d.btn_VL_link_TV) {
            if (z) {
                this.J = 4;
            }
            Button button4 = this.r;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnVendorListLinkTV");
                button4 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar4 = this.N;
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button4, wVar4 != null ? wVar4.s : null);
        }
        if (view.getId() == mi0.d.tv_close_banner_text) {
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar5 = this.N;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = (wVar5 == null || (iVar2 = wVar5.h) == null) ? null : iVar2.i;
            if (hVar != null) {
                if (Boolean.parseBoolean(hVar.m)) {
                    Button button5 = this.s;
                    if (button5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button5 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.UIProperty.w wVar6 = this.N;
                    com.onetrust.otpublishers.headless.UI.Helper.j.j(z, button5, hVar, (wVar6 == null || (iVar = wVar6.h) == null) ? null : iVar.a, wVar6 != null ? wVar6.a : null);
                } else {
                    Button button6 = this.s;
                    if (button6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnCloseText");
                        button6 = null;
                    }
                    com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button6, hVar);
                }
            }
        }
        if (view.getId() == mi0.d.tv_close_banner) {
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar7 = this.N;
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = wVar7 != null ? wVar7.i : null;
            if (hVar2 != null) {
                q0(z, hVar2);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        t tVar;
        t tVar2;
        t tVar3;
        t tVar4;
        t tVar5;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (view.getId() == mi0.d.btn_accept_TV && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (tVar5 = this.D) != null) {
            tVar5.a(11);
        }
        if (view.getId() == mi0.d.btn_reject_TV && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (tVar4 = this.D) != null) {
            tVar4.a(12);
        }
        if (view.getId() == mi0.d.btn_mp_TV && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (tVar3 = this.D) != null) {
            tVar3.q0(true);
        }
        if (view.getId() == mi0.d.tv_close_banner && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (tVar2 = this.D) != null) {
            tVar2.a(13);
        }
        if (view.getId() == mi0.d.tv_close_banner_text && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && (tVar = this.D) != null) {
            tVar.a(16);
        }
        if (view.getId() != mi0.d.btn_VL_link_TV || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        t tVar6 = this.D;
        if (tVar6 != null) {
            tVar6.a(15);
        }
        return true;
    }

    public final void onPause() {
        super.onPause();
        try {
            androidx.fragment.app.r rVar = this.C;
            if (rVar == null || this.L == null) {
                return;
            }
            com.onetrust.otpublishers.headless.accessibility.d.f(rVar);
        } catch (Exception e) {
            OTLogger.g("OTBannerTVFragment", "Error stopping accessibility reading: " + e.getMessage());
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        androidx.fragment.app.r rVar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        u0();
        a();
        if (this.E != 0 || (rVar = this.C) == null) {
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBannerTitle");
            textView = null;
        }
        CharSequence text = textView.getText();
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.N;
        com.onetrust.otpublishers.headless.accessibility.d.i(rVar, ((Object) text) + ". " + (wVar != null ? wVar.d() : null));
    }

    public final void p0(ArrayList<View> arrayList) {
        for (int size = arrayList.size(); size > 0; size--) {
            View view = arrayList.get(size - 1);
            if (view != null) {
                view.setFocusable(true);
            }
            if (view != null) {
                view.setFocusableInTouchMode(true);
            }
            if (view != null) {
                view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.h1
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z) {
                        i1.C0(this.a, view2, z);
                    }
                });
            }
        }
    }

    public final void q0(boolean z, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.N;
        TextView textView = null;
        ImageButton imageButton = null;
        String str = (wVar == null || (cVar = wVar.e) == null) ? null : cVar.c;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.i) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.j)) {
                return;
            }
            ImageButton imageButton2 = this.l;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            } else {
                imageButton = imageButton2;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(true, hVar, imageButton, str);
            return;
        }
        ImageButton imageButton3 = this.l;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerClose");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageButton3, str);
        TextView textView2 = this.q;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIconText");
        } else {
            textView = textView2;
        }
        textView.setTextColor(Color.parseColor(str));
    }

    public final boolean r0(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.c("pcTvDownFocusLockedView", "OTBannerTVFragmentLocked the Focus to the last visible item confirmed , view : " + view.getClass().getName());
        if (this.I) {
            view.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
            view.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
            return true;
        }
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    public final boolean t0(TextView textView) {
        ViewParent parent = textView.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.c("pcTvDownFocusLockedView", "OTBannerTVFragmentFirst visible view , view : " + textView.getClass().getName());
        this.A = textView;
        return true;
    }

    public final void u0() {
        for (int size = this.K.size(); size > 0; size--) {
            View view = this.K.get(size - 1);
            Intrinsics.checkNotNull(view);
            View view2 = view;
            if (view2.getVisibility() == 0) {
                OTLogger.c("pcTvDownFocusLockedView", "OTBannerTVFragmentLocking the Focus to the last visible item " + size);
                OTLogger.c("pcTvDownFocusLockedView", "OTBannerTVFragmentLocking the Focus to the last visible item " + view2.getClass().getName());
                if ((view2 instanceof RecyclerView) || r0(view2)) {
                    return;
                }
            }
        }
    }

    public final void v0(com.onetrust.otpublishers.headless.UI.UIProperty.w wVar) {
        String string;
        try {
            com.onetrust.otpublishers.headless.UI.UIProperty.q qVarI = wVar.i();
            Intrinsics.checkNotNullExpressionValue(qVarI, "getPolicyLinkProperty(...)");
            String strD = qVarI.d();
            boolean z = com.onetrust.otpublishers.headless.Internal.b.b(qVarI.c()) && !com.onetrust.otpublishers.headless.Internal.d.v(strD) && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
            LinearLayout linearLayout = this.u;
            TextView textView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeLyt");
                linearLayout = null;
            }
            linearLayout.setVisibility(z ? 0 : 8);
            if (z) {
                androidx.fragment.app.r rVar = this.C;
                if (rVar != null && this.L != null && com.onetrust.otpublishers.headless.accessibility.d.a(rVar) != null) {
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
                androidx.fragment.app.r activity = getActivity();
                if (activity != null) {
                    String strB = wVar.b();
                    String strE = wVar.m().e();
                    ImageView imageView = this.t;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("qrCode");
                        imageView = null;
                    }
                    OTQRCodeUtils.b(strD, activity, strB, strE, imageView);
                }
                String strC = qVarI.b().c();
                if (strC != null) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strC)) {
                        strC = null;
                    }
                    if (strC != null) {
                        TextView textView2 = this.v;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                            textView2 = null;
                        }
                        textView2.setText(strC);
                    }
                }
                String strE2 = wVar.m().e();
                if (strE2 != null) {
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strE2)) {
                        strE2 = null;
                    }
                    if (strE2 != null) {
                        TextView textView3 = this.v;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("qrCodeText");
                            textView3 = null;
                        }
                        textView3.setTextColor(Color.parseColor(strE2));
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
                String strJ = wVar.j();
                Intrinsics.checkNotNullExpressionValue(strJ, "getQrCodeAriaLabel(...)");
                linearLayout.setContentDescription(StringsKt.replace(strJ, "<X>", string, true));
            }
        } catch (Exception e) {
            OTLogger.g("TV_BANNER", "setQRCodeIfConfigured() : " + e);
        }
    }

    public final void y0() {
        try {
            LinearLayout linearLayout = this.B;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
        } catch (Exception e) {
            OTLogger.g("OTBannerTVFragment", "Error hiding progress bar: " + e.getMessage());
        }
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.UI.UIProperty.i iVar;
        if (i == 0) {
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.N;
            if (wVar == null || (iVar = wVar.h) == null) {
                return;
            }
            k0(iVar);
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
}
