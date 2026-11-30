package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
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
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class e2 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public TextView A;
    public OTConfiguration B;
    public NestedScrollView C;
    public boolean E;
    public View F;
    public View G;
    public View H;
    public com.onetrust.otpublishers.headless.accessibility.d K;
    public TextView L;
    public Trace N;
    public TextView a;
    public TextView b;
    public Button c;
    public Button d;
    public Button e;
    public androidx.fragment.app.r f;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.a g;
    public s h;
    public RelativeLayout i;
    public LinearLayout j;
    public LinearLayout k;
    public LinearLayout l;
    public TextView m;
    public TextView n;
    public ImageButton o;
    public ImageView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public Button u;
    public Button v;
    public int w;
    public boolean x;
    public ImageView y;
    public LinearLayout z;
    public boolean D = true;
    public int I = 0;
    public final ArrayList<View> J = new ArrayList<>();
    public boolean M = false;

    public class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            accessibilityEvent.getText().clear();
            return true;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setContentDescription(null);
            accessibilityNodeInfo.setText(null);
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

    public static boolean p0(Button button, boolean z) {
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

    public final void a() {
        this.c.setOnKeyListener(this);
        this.d.setOnKeyListener(this);
        this.e.setOnKeyListener(this);
        this.o.setOnKeyListener(this);
        this.u.setOnKeyListener(this);
        this.v.setOnKeyListener(this);
        this.y.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.C.setOnKeyListener(this);
        this.l.setOnKeyListener(this);
        this.l.setOnFocusChangeListener(this);
        this.c.setOnFocusChangeListener(this);
        this.d.setOnFocusChangeListener(this);
        this.e.setOnFocusChangeListener(this);
        this.u.setOnFocusChangeListener(this);
        this.v.setOnFocusChangeListener(this);
        this.o.setOnFocusChangeListener(this);
        this.F.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.y1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.j0(view, z);
            }
        });
        this.G.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.z1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.q0(view, z);
            }
        });
        this.H.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.u0(view, z);
            }
        });
    }

    public final void j0(View view, boolean z) {
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus from Banner detail page.");
            a(this.I);
        }
    }

    public final void k0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        textView.setVisibility(cVar.f);
        textView.setTextColor(Color.parseColor(cVar.c));
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.f, textView, cVar.e);
    }

    public final void l0(com.onetrust.otpublishers.headless.UI.Helper.d dVar) {
        if (this.g.f.i.g() == 0) {
            this.c.requestFocus();
            return;
        }
        if (this.g.f.j.g() == 0) {
            this.d.requestFocus();
            return;
        }
        if (this.g.f.k.g() == 0) {
            this.e.requestFocus();
            return;
        }
        int i = dVar.o;
        int i2 = dVar.s;
        if (i == 0) {
            this.x = true;
            this.o.requestFocus();
        } else if (i2 != 0) {
            this.x = false;
        } else {
            this.x = true;
            this.v.requestFocus();
        }
    }

    public final void m0(ArrayList<View> arrayList) {
        for (int size = arrayList.size(); size > 0; size--) {
            View view = arrayList.get(size - 1);
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.b2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    this.a.w0(view2, z);
                }
            });
        }
    }

    public final void o0(boolean z, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        if (!z) {
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, this.o, this.g.f.e.c);
            this.t.setTextColor(Color.parseColor(this.g.f.e.c));
        } else {
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.i) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.j)) {
                return;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(true, hVar, this.o, this.g.f.e.c);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("a");
        try {
            TraceMachine.enterMethod(this.N, "a#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f = getActivity();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.N, "a#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#onCreateView", (ArrayList) null);
        }
        androidx.fragment.app.r rVar = this.f;
        int i = mi0.e.ot_banner_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        View view = (NestedScrollView) viewInflate.findViewById(mi0.d.banner_detail_pane_tv);
        this.C = view;
        this.J.add(view);
        TextView textView = (TextView) viewInflate.findViewById(mi0.d.banner_ad_after_title_tv);
        this.q = textView;
        this.J.add(textView);
        TextView textView2 = (TextView) viewInflate.findViewById(mi0.d.banner_desc_tv);
        this.b = textView2;
        this.J.add(textView2);
        TextView textView3 = (TextView) viewInflate.findViewById(mi0.d.banner_ad_after_desc_tv);
        this.r = textView3;
        this.J.add(textView3);
        TextView textView4 = (TextView) viewInflate.findViewById(mi0.d.banner_iab_title_tv);
        this.m = textView4;
        this.J.add(textView4);
        TextView textView5 = (TextView) viewInflate.findViewById(mi0.d.banner_iab_desc_tv);
        this.n = textView5;
        this.J.add(textView5);
        TextView textView6 = (TextView) viewInflate.findViewById(mi0.d.banner_ad_after_dpd_tv);
        this.s = textView6;
        this.J.add(textView6);
        this.c = (Button) viewInflate.findViewById(mi0.d.btn_accept_TV);
        this.d = (Button) viewInflate.findViewById(mi0.d.btn_reject_TV);
        this.e = (Button) viewInflate.findViewById(mi0.d.btn_mp_TV);
        this.a = (TextView) viewInflate.findViewById(mi0.d.banner_title_tv);
        this.i = (RelativeLayout) viewInflate.findViewById(mi0.d.banner_tv_layout);
        this.o = (ImageButton) viewInflate.findViewById(mi0.d.tv_close_banner);
        this.p = (ImageView) viewInflate.findViewById(mi0.d.ot_tv_banner_logo);
        this.u = (Button) viewInflate.findViewById(mi0.d.btn_VL_link_TV);
        this.v = (Button) viewInflate.findViewById(mi0.d.tv_close_banner_text);
        this.j = (LinearLayout) viewInflate.findViewById(mi0.d.button_layout_bottom);
        this.k = (LinearLayout) viewInflate.findViewById(mi0.d.button_layout);
        this.z = (LinearLayout) viewInflate.findViewById(mi0.d.tv_qr_code_banner);
        this.y = (ImageView) viewInflate.findViewById(mi0.d.qrcode_img_tv_banner);
        this.A = (TextView) viewInflate.findViewById(mi0.d.tv_qr_code_text_banner);
        this.l = (LinearLayout) viewInflate.findViewById(mi0.d.tv_close_frame);
        this.t = (TextView) viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        this.F = viewInflate.findViewById(mi0.d.banner_detail_down_focus_redirector);
        this.G = viewInflate.findViewById(mi0.d.banner_accessibility_focus_bridge_right);
        this.H = viewInflate.findViewById(mi0.d.banner_accessibility_out_of_button);
        a();
        if (getArguments() != null && getArguments().containsKey("OT_TV_FOCUSED_BTN")) {
            this.w = getArguments().getInt("OT_TV_FOCUSED_BTN");
        }
        this.g = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
        this.K = new com.onetrust.otpublishers.headless.accessibility.d();
        y0();
        TextView textView7 = this.a;
        textView7.setNextFocusLeftId(textView7.getId());
        if (this.v.getVisibility() != 0 && this.o.getVisibility() != 0) {
            TextView textView8 = this.a;
            textView8.setNextFocusRightId(textView8.getId());
        }
        for (View view2 : this.J) {
            if (!this.E) {
                view2.setNextFocusRightId(mi0.d.banner_accessibility_focus_bridge_right);
            } else if (this.v.getVisibility() == 0 || this.o.getVisibility() == 0) {
                view2.setNextFocusRightId(mi0.d.banner_accessibility_focus_bridge_right);
            } else {
                com.onetrust.otpublishers.headless.accessibility.d dVar = this.K;
                androidx.fragment.app.r rVar2 = this.f;
                dVar.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar2) == null || !s0()) {
                    view2.setNextFocusRightId(view2.getId());
                } else {
                    view2.setNextFocusRightId(mi0.d.banner_accessibility_focus_bridge_right);
                }
            }
        }
        for (View view3 : this.J) {
            view3.setNextFocusLeftId(view3.getId());
        }
        viewInflate.setAccessibilityDelegate(new a());
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == mi0.d.btn_accept_TV) {
            if (z) {
                this.I = 1;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.c, this.g.f.i);
        }
        if (view.getId() == mi0.d.btn_reject_TV) {
            if (z) {
                this.I = 2;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.d, this.g.f.j);
        }
        if (view.getId() == mi0.d.btn_mp_TV) {
            if (z) {
                this.I = 3;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.e, this.g.f.k);
        }
        if (view.getId() == mi0.d.btn_VL_link_TV) {
            if (z) {
                this.I = 4;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.u, this.g.g);
        }
        if (view.getId() == mi0.d.tv_close_banner_text) {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.g.e.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(hVar.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.v, hVar);
            } else {
                Button button = this.v;
                String strF = this.g.e.f();
                String str = this.g.f.a;
                if (str == null) {
                    str = "#FFFFFF";
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, button, hVar, strF, str);
            }
        }
        if (view.getId() == mi0.d.tv_close_banner) {
            o0(z, this.g.f.i);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == mi0.d.btn_accept_TV && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.h.a(11);
        }
        if (view.getId() == mi0.d.btn_reject_TV && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.h.a(12);
        }
        if (view.getId() == mi0.d.btn_mp_TV && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            s sVar = this.h;
            sVar.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED));
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
            bVar.f = oTUIDisplayReason;
            com.onetrust.otpublishers.headless.UI.Helper.m mVar = sVar.h;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = sVar.f;
            mVar.getClass();
            com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
            sVar.a();
            sVar.p0(1);
        }
        if (view.getId() == mi0.d.tv_close_banner && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.h.a(13);
        }
        if (view.getId() == mi0.d.tv_close_banner_text && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.h.a(16);
        }
        if (view.getId() != mi0.d.btn_VL_link_TV || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        this.h.a(15);
        return true;
    }

    public final void onPause() {
        super.onPause();
        com.onetrust.otpublishers.headless.accessibility.d dVar = this.K;
        androidx.fragment.app.r rVar = this.f;
        dVar.getClass();
        com.onetrust.otpublishers.headless.accessibility.d.f(rVar);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        for (int size = this.J.size(); size > 0; size--) {
            View view2 = this.J.get(size - 1);
            if (view2.getVisibility() == 0) {
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentLocking the Focus to the last visible item " + size);
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentLocking the Focus to the last visible item ".concat(view2.getClass().getName()));
                if (view2 instanceof RecyclerView) {
                    break;
                }
                ViewParent parent = view2.getParent();
                if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getVisibility() == 0) {
                    OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentLocked the Focus to the last visible item confirmed , view : ".concat(view2.getClass().getName()));
                    if (this.E) {
                        view2.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        view2.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                        break;
                    } else {
                        view2.setNextFocusDownId(view2.getId());
                        view2.setNextFocusForwardId(view2.getId());
                        break;
                    }
                }
            }
        }
        for (int i = 0; i < this.J.size(); i++) {
            View view3 = this.J.get(i);
            if (view3.getVisibility() == 0) {
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentChecking the first visible item " + i);
                OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentChecking the first visible item ".concat(view3.getClass().getName()));
                if (view3 instanceof TextView) {
                    TextView textView = (TextView) view3;
                    ViewParent parent2 = textView.getParent();
                    if (!(parent2 instanceof ViewGroup) || ((ViewGroup) parent2).getVisibility() == 0) {
                        OTLogger.a("pcTvDownFocusLockedView", 3, "OTBannerTVFragmentFirst visible view , view : ".concat(textView.getClass().getName()));
                        this.L = textView;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (this.w == 0) {
            com.onetrust.otpublishers.headless.accessibility.d.i(this.f, ((Object) this.a.getText()) + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().f.u);
        }
    }

    public final void q0(View view, boolean z) {
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Forwarding focus to right side of banner view.");
            if (this.E) {
                com.onetrust.otpublishers.headless.accessibility.d dVar = this.K;
                androidx.fragment.app.r rVar = this.f;
                dVar.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) != null && s0()) {
                    this.z.requestFocus();
                    return;
                }
            }
            if (!this.E || (this.v.getVisibility() != 0 && this.o.getVisibility() != 0)) {
                a(this.I);
            } else if (this.v.getVisibility() == 0) {
                this.v.requestFocus();
            } else if (this.o.getVisibility() == 0) {
                this.o.requestFocus();
            }
        }
    }

    public final void r0(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        textView.setVisibility(0);
        textView.setTextColor(Color.parseColor(cVar.c));
        String str = cVar.e;
        if (str != null) {
            com.onetrust.otpublishers.headless.UI.Helper.m.z(this.f, textView, str);
        }
    }

    public final boolean s0() {
        return this.z.getVisibility() == 0;
    }

    public final /* synthetic */ void t0() {
        this.L.requestFocus();
        this.L.sendAccessibilityEvent(8);
    }

    public final void u0(View view, boolean z) {
        if (z) {
            OTLogger.a("OTBannerTVFragment", 3, "Moving focus from outside the button view");
            if (this.E) {
                z0();
                return;
            }
            if (this.M) {
                this.M = false;
                this.C.requestFocus();
            } else if (this.L != null) {
                this.C.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.c2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.t0();
                    }
                });
            } else {
                this.C.requestFocus();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:80:0x028a  */
    public final void v0() {
        boolean z;
        boolean z2 = ((((((((double) this.b.getMeasuredHeight()) + ((double) this.a.getMeasuredHeight())) + ((double) this.n.getMeasuredHeight())) + ((double) this.m.getMeasuredHeight())) + ((double) this.r.getMeasuredHeight())) + ((double) this.s.getMeasuredHeight())) + ((double) this.q.getMeasuredHeight())) * ((double) getResources().getConfiguration().fontScale) > ((double) this.C.getHeight());
        this.D = z2;
        if (z2 || this.g.f.e.e.contains("href")) {
            z = true;
        } else {
            com.onetrust.otpublishers.headless.accessibility.d dVar = this.K;
            androidx.fragment.app.r rVar = this.f;
            dVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) != null) {
                z = true;
            } else {
                z = false;
            }
        }
        com.onetrust.otpublishers.headless.accessibility.d dVar2 = this.K;
        androidx.fragment.app.r rVar2 = this.f;
        dVar2.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar2) == null && (this.D || this.g.f.e.e.contains("href"))) {
            this.v.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
            this.o.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
        }
        com.onetrust.otpublishers.headless.accessibility.d dVar3 = this.K;
        androidx.fragment.app.r rVar3 = this.f;
        dVar3.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar3) == null && !this.D && !this.g.f.e.e.contains("href")) {
            Button button = this.v;
            button.setNextFocusLeftId(button.getId());
            ImageButton imageButton = this.o;
            imageButton.setNextFocusLeftId(imageButton.getId());
        }
        com.onetrust.otpublishers.headless.accessibility.d dVar4 = this.K;
        androidx.fragment.app.r rVar4 = this.f;
        dVar4.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar4) != null) {
            this.v.setNextFocusLeftId(mi0.d.banner_title_tv);
            this.o.setNextFocusLeftId(mi0.d.banner_title_tv);
            Button button2 = this.v;
            button2.setNextFocusUpId(button2.getId());
            ImageButton imageButton2 = this.o;
            imageButton2.setNextFocusUpId(imageButton2.getId());
        }
        com.onetrust.otpublishers.headless.accessibility.d dVar5 = this.K;
        androidx.fragment.app.r rVar5 = this.f;
        dVar5.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar5) != null && s0()) {
            if (z) {
                this.z.setNextFocusLeftId(mi0.d.banner_accessibility_out_of_button);
            }
            LinearLayout linearLayout = this.z;
            linearLayout.setNextFocusRightId(linearLayout.getId());
        }
        com.onetrust.otpublishers.headless.accessibility.d dVar6 = this.K;
        androidx.fragment.app.r rVar6 = this.f;
        dVar6.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar6) != null && z) {
            this.a.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
            this.a.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
        }
        if (this.E) {
            p0(this.u, p0(this.e, p0(this.d, p0(this.c, false))));
            Button button3 = this.u;
            Button button4 = this.e;
            Button button5 = this.d;
            Button button6 = this.c;
            if (button3.getVisibility() == 0) {
                button3.setNextFocusRightId(button3.getId());
            } else if (button4.getVisibility() == 0) {
                button4.setNextFocusRightId(button4.getId());
            } else if (button5.getVisibility() == 0) {
                button5.setNextFocusRightId(button5.getId());
            } else if (button6.getVisibility() == 0) {
                button6.setNextFocusRightId(button6.getId());
            }
            if (!z || s0()) {
                com.onetrust.otpublishers.headless.accessibility.d dVar7 = this.K;
                androidx.fragment.app.r rVar7 = this.f;
                dVar7.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar7) == null) {
                    this.v.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                    this.o.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                    this.v.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                    this.o.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                } else {
                    com.onetrust.otpublishers.headless.accessibility.d dVar8 = this.K;
                    androidx.fragment.app.r rVar8 = this.f;
                    dVar8.getClass();
                    if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar8) != null && !s0()) {
                        this.t.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        this.v.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        this.o.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
                        this.v.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                        this.o.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                        this.t.setNextFocusForwardId(mi0.d.banner_detail_down_focus_redirector);
                    }
                }
            } else {
                this.t.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
                this.v.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
                this.o.setNextFocusDownId(mi0.d.banner_accessibility_out_of_button);
                this.v.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
                this.o.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
                this.t.setNextFocusForwardId(mi0.d.banner_accessibility_out_of_button);
            }
            com.onetrust.otpublishers.headless.accessibility.d dVar9 = this.K;
            androidx.fragment.app.r rVar9 = this.f;
            dVar9.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar9) != null && s0()) {
                this.z.setNextFocusDownId(mi0.d.banner_detail_down_focus_redirector);
            }
        } else {
            Button button7 = this.c;
            Button buttonH0 = h0(this.u, h0(this.e, h0(this.d, h0(button7, button7, z), z), z), z);
            if (s0()) {
                com.onetrust.otpublishers.headless.accessibility.d dVar10 = this.K;
                androidx.fragment.app.r rVar10 = this.f;
                dVar10.getClass();
                if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar10) == null) {
                    buttonH0.setNextFocusForwardId(buttonH0.getId());
                    buttonH0.setNextFocusDownId(buttonH0.getId());
                } else {
                    LinearLayout linearLayout2 = this.z;
                    linearLayout2.setNextFocusDownId(linearLayout2.getId());
                }
            } else {
                buttonH0.setNextFocusForwardId(buttonH0.getId());
                buttonH0.setNextFocusDownId(buttonH0.getId());
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar = this.g;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar11 = aVar.e;
        boolean z3 = dVar11.o == 0 || dVar11.s == 0 || dVar11.t == 0;
        this.x = z3;
        if (!z3 && !this.D && !aVar.f.e.e.contains("href")) {
            OTLogger.a("OTTVBanner", 3, "Banner content is not scrollable, setting focus to button layout" + this.x);
            this.C.setFocusable(false);
            this.C.setFocusableInTouchMode(false);
            return;
        }
        if (!this.D && !this.g.f.e.e.contains("href")) {
            com.onetrust.otpublishers.headless.accessibility.d dVar12 = this.K;
            androidx.fragment.app.r rVar11 = this.f;
            dVar12.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar11) == null) {
                return;
            }
        }
        this.C.setFocusable(true);
        this.C.setFocusableInTouchMode(true);
        m0(this.J);
    }

    public final /* synthetic */ void w0(View view, boolean z) {
        if (z) {
            this.L = (TextView) view;
        }
    }

    public final /* synthetic */ void x0() {
        this.L.requestFocus();
        this.L.sendAccessibilityEvent(8);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0153  */
    /* JADX WARN: Code duplicated, block: B:33:0x0157  */
    /* JADX WARN: Code duplicated, block: B:34:0x015d  */
    /* JADX WARN: Code duplicated, block: B:37:0x016e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0179  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0202  */
    /* JADX WARN: Code duplicated, block: B:91:0x0284  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    public final void y0() {
        ?? r4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        boolean zU;
        String proxyDomainURLString;
        int i = 0;
        if (com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().q.equalsIgnoreCase("bottom")) {
            this.E = true;
            this.j.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.weight = 1.0f;
            layoutParams.setMargins(0, 0, 12, 0);
            layoutParams.gravity = 16;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.weight = 1.0f;
            layoutParams2.setMargins(0, 0, 0, 0);
            layoutParams2.gravity = 16;
            this.k.removeView(this.c);
            this.k.removeView(this.d);
            this.k.removeView(this.e);
            this.k.removeView(this.u);
            this.j.addView(this.c, layoutParams);
            this.j.addView(this.d, layoutParams);
            this.j.addView(this.e, layoutParams);
            this.j.addView(this.u, layoutParams2);
        } else {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
        }
        k0(this.a, this.g.f.c);
        k0(this.b, this.g.f.e);
        k0(this.m, this.g.f.d);
        k0(this.n, this.g.f.f);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar2 = this.g;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = aVar2.f.g;
        String str = cVar.e;
        String str2 = aVar2.d;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str) && String.valueOf(true).equalsIgnoreCase(cVar.d)) {
            str2.getClass();
            if (str2.equals("AfterTitle")) {
                r0(this.q, cVar);
            } else if (str2.equals("AfterDPD")) {
                r0(this.s, cVar);
            } else {
                r0(this.r, cVar);
            }
        }
        if (this.g.f.n.d()) {
            androidx.fragment.app.r rVar = this.f;
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                zU = com.onetrust.otpublishers.headless.cmp.h.u(rVar);
            } else {
                SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z2) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
                        hVar = null;
                    } else {
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z = false;
                            aVar = null;
                            hVar = null;
                        }
                    }
                    z = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                SharedPreferences sharedPreferences2 = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA = com.onetrust.otpublishers.headless.Internal.Helper.u.a("activeprofileId = ", string2, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                        String strP2 = dVar2.p(string2);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        sbA.append(strP2);
                        SharedPreferences sharedPreferences3 = rVar.getSharedPreferences(sbA.toString(), 0);
                        sharedPreferences2.edit();
                        sharedPreferences3.edit();
                    } else {
                        i = 0;
                        if (com.onetrust.otpublishers.headless.cmp.h.a) {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", i);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                            strP = dVar.p(string3);
                            if (strP == null) {
                                strP = dVar.o();
                            }
                            sb.append(strP);
                            SharedPreferences sharedPreferences4 = rVar.getSharedPreferences(sb.toString(), 0);
                            sharedPreferences2.edit();
                            sharedPreferences4.edit();
                        }
                    }
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", i);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar);
                        strP = dVar.p(string4);
                        if (strP == null) {
                            strP = dVar.o();
                        }
                        sb2.append(strP);
                        SharedPreferences sharedPreferences5 = rVar.getSharedPreferences(sb2.toString(), 0);
                        sharedPreferences2.edit();
                        sharedPreferences5.edit();
                    }
                }
                if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                zU = sharedPreferences.getBoolean("OTT_LOAD_OFFLINE_DATA", false);
            }
            if (zU) {
                OTConfiguration oTConfiguration = this.B;
                if (oTConfiguration != null && oTConfiguration.getPcLogo() != null) {
                    this.p.setImageDrawable(this.B.getPcLogo());
                }
            } else if (com.onetrust.otpublishers.headless.Internal.Network.n.c(this.f)) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z4 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                com.onetrust.otpublishers.headless.Internal.Helper.x.a("isConnected = ", z4, 4, "NWUtils");
                if (z4) {
                    String strB = this.g.f.n.b();
                    proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB)));
                    com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ot, 10000, this.p, proxyDomainURLString, strB, "Banner");
                } else {
                    OTConfiguration oTConfiguration2 = this.B;
                    if (oTConfiguration2 != null && oTConfiguration2.getPcLogo() != null) {
                        this.p.setImageDrawable(this.B.getPcLogo());
                    }
                }
            } else {
                String strB2 = this.g.f.n.b();
                try {
                    proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.BannerLogo(new URL(strB2)));
                } catch (MalformedURLException e) {
                    OTLogger.a("TV_BANNER", 6, "Error while fetching Banner Logo using proxy" + e.getMessage());
                    proxyDomainURLString = null;
                }
                com.onetrust.otpublishers.headless.UI.extensions.g.a(mi0.c.ic_ot, 10000, this.p, proxyDomainURLString, strB2, "Banner");
            }
        }
        String str3 = this.g.f.a;
        if (str3 == null) {
            str3 = "#FFFFFF";
        }
        this.i.setBackgroundColor(Color.parseColor(str3));
        this.j.setBackgroundColor(Color.parseColor(str3));
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.g.f.i, this.c);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.g.f.j, this.d);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.g.f.k, this.e);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.g.g, this.u);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVar3 = this.g;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar3 = aVar3.e;
        o0(false, aVar3.f.i);
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = dVar3.r;
        if ((hVar2 == null || hVar2.g() != 0) && dVar3.o != 0) {
            this.l.setVisibility(8);
        } else {
            this.l.setVisibility(0);
        }
        this.t.setText(dVar3.e());
        this.o.setVisibility(dVar3.o);
        this.t.setVisibility(dVar3.o);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar3.e())) {
            this.v.setText(dVar3.e());
            this.o.setContentDescription(dVar3.e());
            if (com.onetrust.otpublishers.headless.Internal.b.b(dVar3.r.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.f(dVar3.r, this.v);
            } else {
                String strF = dVar3.f();
                Button button = this.v;
                String str4 = this.g.f.a;
                if (str4 == null) {
                    str4 = "#FFFFFF";
                }
                com.onetrust.otpublishers.headless.UI.Helper.j.c(button, strF, str4);
            }
        }
        this.v.setVisibility(dVar3.s);
        LinearLayout linearLayout = this.z;
        com.onetrust.otpublishers.headless.accessibility.d dVar4 = this.K;
        androidx.fragment.app.r rVar2 = this.f;
        dVar4.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar2) != null) {
            linearLayout.setFocusable(true);
            linearLayout.setFocusableInTouchMode(true);
            linearLayout.setImportantForAccessibility(1);
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.q qVar = this.g.f.l;
        String str5 = qVar.b;
        try {
            if (com.onetrust.otpublishers.headless.Internal.b.b(qVar.d) && !com.onetrust.otpublishers.headless.Internal.d.v(str5) && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                this.z.setVisibility(0);
                this.k.setVisibility(0);
                androidx.fragment.app.r activity = getActivity();
                com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = this.g.f;
                String str6 = wVar.a;
                OTQRCodeUtils.b(str5, activity, str6 != null ? str6 : "#FFFFFF", wVar.e.c, this.y);
                String str7 = qVar.a.e;
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str7)) {
                    this.A.setText(str7);
                }
                if (!com.onetrust.otpublishers.headless.Internal.d.v(this.g.f.e.c)) {
                    this.A.setTextColor(Color.parseColor(this.g.f.e.c));
                }
                this.z.setContentDescription(this.g.f.t.replace("<X>", this.A.getText()));
            } else {
                this.z.setVisibility(8);
            }
        } catch (Exception e2) {
            OTLogger.a("TV_BANNER", 6, "setQRCodeIfConfigured() : " + e2);
        }
        int i2 = this.w;
        if (i2 == 0) {
            l0(dVar3);
        } else if (i2 == 1) {
            this.M = true;
            this.e.requestFocus();
        } else if (i2 == 2) {
            this.u.requestFocus();
        }
        this.C.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.x1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v0();
            }
        });
        com.onetrust.otpublishers.headless.accessibility.d dVar5 = this.K;
        androidx.fragment.app.r rVar3 = this.f;
        dVar5.getClass();
        if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar3) != null) {
            int i3 = this.w;
            if (i3 == 0) {
                l0(this.g.e);
                r4 = 1;
            } else {
                r4 = 1;
                r4 = 1;
                r4 = 1;
                if (i3 == 1) {
                    this.M = true;
                    this.e.requestFocus();
                } else if (i3 == 2) {
                    this.u.requestFocus();
                }
            }
            androidx.core.view.r0.o0(this.m, (boolean) r4);
            androidx.core.view.r0.o0(this.a, (boolean) r4);
            if (this.a.getVisibility() == 0) {
                this.a.setFocusableInTouchMode(r4);
                this.a.setImportantForAccessibility(r4);
            }
        }
        this.e.setAccessibilityDelegate(new h2(this));
        this.c.setAccessibilityDelegate(new j2(this));
        this.d.setAccessibilityDelegate(new l2(this));
        this.u.setAccessibilityDelegate(new n2(this));
        this.v.setAccessibilityDelegate(new p2(this));
        this.o.setAccessibilityDelegate(new r2(this));
    }

    public final void z0() {
        if (!this.D && !this.g.f.e.e.contains("href")) {
            com.onetrust.otpublishers.headless.accessibility.d dVar = this.K;
            androidx.fragment.app.r rVar = this.f;
            dVar.getClass();
            if (com.onetrust.otpublishers.headless.accessibility.d.a(rVar) == null) {
                if (this.o.getVisibility() == 0) {
                    this.o.requestFocus();
                    return;
                } else {
                    if (this.v.getVisibility() == 0) {
                        this.v.requestFocus();
                        return;
                    }
                    return;
                }
            }
        }
        if (this.M) {
            this.M = false;
            this.C.requestFocus();
        } else if (this.L != null) {
            this.C.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.d2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.x0();
                }
            });
        } else {
            this.C.requestFocus();
        }
    }

    public final void a(int i) {
        if (1 == i) {
            this.c.requestFocus();
            return;
        }
        if (2 == i) {
            this.d.requestFocus();
            return;
        }
        if (3 == i) {
            this.e.requestFocus();
        } else if (4 == i) {
            this.u.requestFocus();
        } else if (i == 0) {
            l0(this.g.e);
        }
    }
}
