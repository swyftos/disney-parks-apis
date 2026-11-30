package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.UiModeManager;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0161k;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class J extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public Trace _nr_trace;
    public FragmentActivity a;
    public OTPublishersHeadlessSDK b;
    public A c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public Button e;
    public Button f;
    public Button g;
    public Button h;
    public RecyclerView i;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c j;
    public RelativeLayout k;
    public RelativeLayout l;
    public View m;
    public TextView n;
    public ImageButton o;
    public ImageButton p;
    public TextView q;
    public ViewOnKeyListenerC0199z r;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.c s;
    public View t;
    public View u;
    public View v;
    public int w = 0;

    public class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            J.this.c.a(21);
            return true;
        }
    }

    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            J.this.c.a(22);
            return true;
        }
    }

    public class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            J.this.c.a(14);
            return true;
        }
    }

    public class d extends View.AccessibilityDelegate {
        public d() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            FragmentActivity activity = J.this.getActivity();
            J j = J.this;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, j.b, j.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, j.j);
            return true;
        }
    }

    public class e extends View.AccessibilityDelegate {
        public e() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            FragmentActivity activity = J.this.getActivity();
            J j = J.this;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(activity, j.b, j.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, j.j);
            return true;
        }
    }

    public class f extends View.AccessibilityDelegate {
        public f() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            J.this.c.a(23);
            return true;
        }
    }

    public final void a(View view, boolean z) {
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            e();
        }
    }

    public final void b(View view, boolean z) {
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from Button section.");
            b(this.w);
        }
    }

    public final void c(View view, boolean z) {
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from RV item section.");
            b(this.w);
        }
    }

    public final /* synthetic */ void d() {
        View viewFindViewByPosition = this.i.getLayoutManager().findViewByPosition(this.w);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final void e() {
        this.i.scrollToPosition(this.w);
        this.i.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        }, 500L);
    }

    public final void f() {
        FragmentActivity fragmentActivity = this.a;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Object systemService = fragmentActivity.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            ViewCompat.setAccessibilityHeading(this.q, true);
            sb.append(this.q.getText()).append(". ").append(com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().f.u);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            this.f.setAccessibilityDelegate(new a());
            this.g.setAccessibilityDelegate(new b());
            this.e.setAccessibilityDelegate(new c());
            this.h.setAccessibilityDelegate(new d());
            this.p.setAccessibilityDelegate(new e());
            this.o.setAccessibilityDelegate(new f());
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("J");
        try {
            TraceMachine.enterMethod(this._nr_trace, "J#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "J#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.a = getActivity();
        this.j = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "J#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "J#onCreateView", (ArrayList) null);
        }
        FragmentActivity fragmentActivity = this.a;
        int i = R.layout.ot_pc_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_grp_list);
        this.i = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.i.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.e = (Button) viewInflate.findViewById(R.id.tv_btn_confirm);
        this.f = (Button) viewInflate.findViewById(R.id.tv_btn_accept_pc);
        this.g = (Button) viewInflate.findViewById(R.id.tv_btn_reject_pc);
        this.h = (Button) viewInflate.findViewById(R.id.ot_tv_pc_close_button);
        this.k = (RelativeLayout) viewInflate.findViewById(R.id.tv_pc_lyt);
        this.l = (RelativeLayout) viewInflate.findViewById(R.id.tv_btn_layout);
        this.p = (ImageButton) viewInflate.findViewById(R.id.ot_tv_pc_close);
        this.n = (TextView) viewInflate.findViewById(R.id.ot_tv_close_icon_text);
        this.o = (ImageButton) viewInflate.findViewById(R.id.ot_pc_tv_back);
        this.q = (TextView) viewInflate.findViewById(R.id.ot_tv_pc_navigation_layer_title);
        this.m = viewInflate.findViewById(R.id.ot_pc_button_div);
        this.t = viewInflate.findViewById(R.id.pc_focus_redirector);
        this.u = viewInflate.findViewById(R.id.accessibility_focus_bridge_right);
        this.v = viewInflate.findViewById(R.id.accessibility_focus_bridge_left);
        b();
        try {
            JSONObject jSONObjectB = this.j.b(this.a);
            this.k.setBackgroundColor(Color.parseColor(this.j.a()));
            this.l.setBackgroundColor(Color.parseColor(this.j.a()));
            this.i.setBackgroundColor(Color.parseColor(this.j.j.Q.a));
            C0202c c0202c = this.j.j.N;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(c0202c, this.e);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(this.j.j.L, this.f);
            com.onetrust.otpublishers.headless.UI.Helper.i.a(this.j.j.M, this.g);
            a(this.e, this.f, this.g);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.j;
            com.onetrust.otpublishers.headless.UI.Helper.c cVar2 = cVar.q;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) this.p, cVar.c());
            this.p.setVisibility(cVar2.o);
            this.n.setVisibility(cVar2.o);
            if (cVar2.o == 0 && !com.onetrust.otpublishers.headless.Internal.d.d(cVar2.d())) {
                this.p.setContentDescription(cVar2.d());
                this.n.setText(cVar2.d());
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) this.o, this.j.c());
            this.o.setVisibility(0);
            this.o.setContentDescription(this.j.r);
            this.n.setTextColor(Color.parseColor(this.j.c()));
            String str = com.onetrust.otpublishers.headless.Internal.d.d(this.j.j.l) ? "Preference Center - Categories" : this.j.j.l;
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                this.q.setTextColor(Color.parseColor(this.j.c()));
                this.q.setVisibility(0);
                this.q.setText(str);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar2.d())) {
                this.h.setText(cVar2.d());
                if (com.onetrust.otpublishers.headless.Internal.b.b(cVar2.r.h)) {
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(cVar2.r, this.h);
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.i.a(this.h, cVar2.e(), this.j.a());
                }
            }
            this.h.setVisibility(cVar2.s);
            if (jSONObjectB != null) {
                JSONArray jSONArrayA = a(jSONObjectB.getJSONArray("Groups"));
                int i2 = (getArguments() == null || !getArguments().containsKey("OT_FOCUSED_PC_LIST_ITEM")) ? 0 : getArguments().getInt("OT_FOCUSED_PC_LIST_ITEM");
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar3 = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.c(this.a, jSONArrayA, this);
                this.s = cVar3;
                this.w = i2;
                cVar3.e = i2;
                this.i.setAdapter(cVar3);
                a(jSONArrayA.getJSONObject(0));
            }
            f();
        } catch (IndexOutOfBoundsException e2) {
            OTLogger.a("TVPreferenceCenter", 6, "error while populating PC list" + e2.getMessage());
        } catch (JSONException e3) {
            C0159i.a(e3, new StringBuilder("JSON error while populating PC fields"), 6, "TVPreferenceCenter");
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_btn_confirm) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.e, this.j.j.N);
        }
        if (view.getId() == R.id.tv_btn_reject_pc) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.g, this.j.j.M);
        }
        if (view.getId() == R.id.tv_btn_accept_pc) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.f, this.j.j.L);
        }
        if (view.getId() == R.id.ot_tv_pc_close_button) {
            C0202c c0202c = this.j.q.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(c0202c.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.h, c0202c);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.i.a(z, this.h, c0202c, this.j.q.e(), this.j.a());
            }
        }
        if (view.getId() == R.id.ot_tv_pc_close) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.j;
            C0202c c0202c2 = cVar.j.N;
            ImageButton imageButton = this.p;
            boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c2, imageButton, cVar.c());
        }
        if (view.getId() == R.id.ot_pc_tv_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.j;
            C0202c c0202c3 = cVar2.j.N;
            ImageButton imageButton2 = this.o;
            boolean z3 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
            com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c3, imageButton2, cVar2.c());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0154, code lost:
    
        if (kotlin.text.StringsKt.equals(android.os.Build.MANUFACTURER, "Amazon", true) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x019d, code lost:
    
        if (kotlin.text.StringsKt.equals(android.os.Build.MANUFACTURER, "Amazon", true) != false) goto L102;
     */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == R.id.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.c.a(14);
        }
        if (view.getId() == R.id.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.r.e();
            return true;
        }
        if (view.getId() == R.id.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.r.e();
            return true;
        }
        if (view.getId() == R.id.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.r.e();
            return true;
        }
        if (view.getId() == R.id.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.c.a(21);
        }
        if (view.getId() == R.id.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.c.a(22);
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            this.c.a(23);
        }
        if (view.getId() == R.id.ot_tv_pc_close && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, this.j);
        }
        if (view.getId() == R.id.ot_tv_pc_close_button && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.i.a(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, this.j);
        }
        if (view.getId() == R.id.ot_pc_tv_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.c.a(23);
        }
        if ((view.getId() == R.id.ot_tv_pc_close || view.getId() == R.id.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 26) {
            this.e.requestFocus();
            return true;
        }
        if ((view.getId() == R.id.ot_tv_pc_close || view.getId() == R.id.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            FragmentActivity fragmentActivity = this.a;
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            Intrinsics.checkNotNullParameter(fragmentActivity, "context");
            Object systemService = fragmentActivity.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager != null) {
                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                Object systemService2 = fragmentActivity.getSystemService("uimode");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService2).getCurrentModeType() == 4) {
                }
            }
            this.o.requestFocus();
            return true;
        }
        if (view.getId() == R.id.ot_pc_tv_back && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            FragmentActivity fragmentActivity2 = this.a;
            Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
            Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
            Object systemService3 = fragmentActivity2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService3;
            if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null) {
                Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                Object systemService4 = fragmentActivity2.getSystemService("uimode");
                Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService4).getCurrentModeType() == 4) {
                }
            }
            com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.j.q;
            if (cVar.o == 0) {
                this.p.requestFocus();
            } else if (cVar.s == 0) {
                this.h.requestFocus();
            } else {
                this.e.requestFocus();
            }
            return true;
        }
        if (view.getId() != R.id.ot_pc_tv_back || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 26) {
            return false;
        }
        this.s.notifyDataSetChanged();
        return true;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a();
    }

    public final void a() {
        this.o.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    public final void b() {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.a)) {
            this.t.setVisibility(0);
            this.u.setVisibility(0);
            this.v.setVisibility(0);
            this.f.setNextFocusLeftId(R.id.accessibility_focus_bridge_right);
            this.g.setNextFocusLeftId(R.id.accessibility_focus_bridge_right);
            this.e.setNextFocusLeftId(R.id.accessibility_focus_bridge_right);
        }
        this.e.setOnKeyListener(this);
        this.f.setOnKeyListener(this);
        this.g.setOnKeyListener(this);
        this.h.setOnKeyListener(this);
        this.p.setOnKeyListener(this);
        this.o.setOnKeyListener(this);
        this.e.setOnFocusChangeListener(this);
        this.f.setOnFocusChangeListener(this);
        this.g.setOnFocusChangeListener(this);
        this.h.setOnFocusChangeListener(this);
        this.p.setOnFocusChangeListener(this);
        this.o.setOnFocusChangeListener(this);
        this.t.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.a(view, z);
            }
        });
        this.u.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.b(view, z);
            }
        });
        this.v.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.c(view, z);
            }
        });
    }

    public final /* synthetic */ void c() {
        this.o.setImportantForAccessibility(1);
    }

    public final void a(Button button, Button button2, Button button3) {
        if (button.getVisibility() == 0 && (button2.getVisibility() == 0 || button3.getVisibility() == 0)) {
            this.m.setVisibility(0);
            this.m.setBackgroundColor(Color.parseColor(this.j.c()));
        } else {
            this.m.setVisibility(8);
        }
    }

    public final void c(int i) {
        if (i == 24) {
            this.s.notifyDataSetChanged();
        }
        if (i == 22) {
            this.e.requestFocus();
        }
        if (18 == i) {
            this.c.a(18);
        }
        if (17 == i) {
            this.c.a(17);
        }
    }

    public final JSONArray a(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray != null) {
            try {
                String str = this.j.j.z.e;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("GroupName", str);
                String str2 = this.j.j.A.e;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("GroupDescription", str2);
                jSONObject.put("isAlertNotice", true);
                jSONArray2.put(jSONObject);
                if (this.j.e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("GroupName", com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().b());
                    jSONObject2.put("GroupDescription", "");
                    jSONObject2.put("IS_PARTNERS_LINK", true);
                    jSONArray2.put(jSONObject2);
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    jSONArray2.put(jSONArray.getJSONObject(i));
                }
            } catch (JSONException e2) {
                C0161k.a(e2, new StringBuilder("Exception while setting alert notice text, err : "), 6, "OneTrust");
                return jSONArray;
            }
        }
        return jSONArray2;
    }

    public final void b(int i) {
        this.r.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda0
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                this.f$0.b(lifecycleOwner, event);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i);
        setArguments(bundle);
    }

    public final /* synthetic */ void b(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.r.f();
        }
    }

    public final void a(int i) {
        this.r.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.J$$ExternalSyntheticLambda5
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                this.f$0.a(lifecycleOwner, event);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i);
        setArguments(bundle);
    }

    public final /* synthetic */ void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.r.e();
        }
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            ViewOnKeyListenerC0199z viewOnKeyListenerC0199z = new ViewOnKeyListenerC0199z();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            viewOnKeyListenerC0199z.setArguments(bundle);
            boolean z = viewOnKeyListenerC0199z.s != null;
            viewOnKeyListenerC0199z.s = jSONObject;
            if (z) {
                viewOnKeyListenerC0199z.b();
            }
            viewOnKeyListenerC0199z.u = aVar;
            viewOnKeyListenerC0199z.v = this;
            viewOnKeyListenerC0199z.i = oTPublishersHeadlessSDK;
            this.r = viewOnKeyListenerC0199z;
            getChildFragmentManager().beginTransaction().replace(R.id.ot_pc_detail_container, this.r).addToBackStack((String) null).commit();
        }
    }
}
