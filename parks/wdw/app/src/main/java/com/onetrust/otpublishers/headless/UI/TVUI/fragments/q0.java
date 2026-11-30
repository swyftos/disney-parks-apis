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
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class q0 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public androidx.fragment.app.r a;
    public OTPublishersHeadlessSDK b;
    public s c;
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
    public r4 r;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.i s;
    public View t;
    public View u;
    public View v;
    public int w = 0;
    public Trace x;

    public class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            q0.this.c.a(21);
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
            q0.this.c.a(22);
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
            q0.this.c.a(14);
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
            androidx.fragment.app.r activity = q0.this.getActivity();
            q0 q0Var = q0.this;
            com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, q0Var.b, q0Var.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, q0Var.j);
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
            androidx.fragment.app.r activity = q0.this.getActivity();
            q0 q0Var = q0.this;
            com.onetrust.otpublishers.headless.UI.Helper.j.e(activity, q0Var.b, q0Var.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, q0Var.j);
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
            q0.this.c.a(23);
            return true;
        }
    }

    public final void a() {
        this.o.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s0();
            }
        });
    }

    public final JSONArray h0(JSONArray jSONArray) {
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
                    jSONObject2.put("GroupName", com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().d());
                    jSONObject2.put("GroupDescription", "");
                    jSONObject2.put("IS_PARTNERS_LINK", true);
                    jSONArray2.put(jSONObject2);
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    jSONArray2.put(jSONArray.getJSONObject(i));
                }
            } catch (JSONException e2) {
                com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e2, new StringBuilder("Exception while setting alert notice text, err : "), 6, "OneTrust");
                return jSONArray;
            }
        }
        return jSONArray2;
    }

    public final void j0(View view, boolean z) {
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            w0();
        }
    }

    public final void k0(Button button, Button button2, Button button3) {
        if (button.getVisibility() != 0 || (button2.getVisibility() != 0 && button3.getVisibility() != 0)) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            this.m.setBackgroundColor(Color.parseColor(this.j.l()));
        }
    }

    public final /* synthetic */ void l0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.r.w0();
        }
    }

    public final void m0(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            r4 r4Var = new r4();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            r4Var.setArguments(bundle);
            boolean z = r4Var.s != null;
            r4Var.s = jSONObject;
            if (z) {
                r4Var.o0();
            }
            r4Var.u = aVar;
            r4Var.v = this;
            r4Var.i = oTPublishersHeadlessSDK;
            this.r = r4Var;
            getChildFragmentManager().r().v(mi0.d.ot_pc_detail_container, this.r).i((String) null).k();
        }
    }

    public final void o0() {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            this.t.setVisibility(0);
            this.u.setVisibility(0);
            this.v.setVisibility(0);
            this.f.setNextFocusLeftId(mi0.d.accessibility_focus_bridge_right);
            this.g.setNextFocusLeftId(mi0.d.accessibility_focus_bridge_right);
            this.e.setNextFocusLeftId(mi0.d.accessibility_focus_bridge_right);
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
        this.t.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.j0(view, z);
            }
        });
        this.u.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.q0(view, z);
            }
        });
        this.v.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.u0(view, z);
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("J");
        try {
            TraceMachine.enterMethod(this.x, "J#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "J#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.a = getActivity();
        this.j = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.x, "J#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "J#onCreateView", (ArrayList) null);
        }
        androidx.fragment.app.r rVar = this.a;
        int i = mi0.e.ot_pc_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.tv_grp_list);
        this.i = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.i.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.e = (Button) viewInflate.findViewById(mi0.d.tv_btn_confirm);
        this.f = (Button) viewInflate.findViewById(mi0.d.tv_btn_accept_pc);
        this.g = (Button) viewInflate.findViewById(mi0.d.tv_btn_reject_pc);
        this.h = (Button) viewInflate.findViewById(mi0.d.ot_tv_pc_close_button);
        this.k = (RelativeLayout) viewInflate.findViewById(mi0.d.tv_pc_lyt);
        this.l = (RelativeLayout) viewInflate.findViewById(mi0.d.tv_btn_layout);
        this.p = (ImageButton) viewInflate.findViewById(mi0.d.ot_tv_pc_close);
        this.n = (TextView) viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        this.o = (ImageButton) viewInflate.findViewById(mi0.d.ot_pc_tv_back);
        this.q = (TextView) viewInflate.findViewById(mi0.d.ot_tv_pc_navigation_layer_title);
        this.m = viewInflate.findViewById(mi0.d.ot_pc_button_div);
        this.t = viewInflate.findViewById(mi0.d.pc_focus_redirector);
        this.u = viewInflate.findViewById(mi0.d.accessibility_focus_bridge_right);
        this.v = viewInflate.findViewById(mi0.d.accessibility_focus_bridge_left);
        o0();
        try {
            JSONObject jSONObjectJ = this.j.j(this.a);
            this.k.setBackgroundColor(Color.parseColor(this.j.a()));
            this.l.setBackgroundColor(Color.parseColor(this.j.a()));
            this.i.setBackgroundColor(Color.parseColor(this.j.j.Q.a));
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.j.j.N;
            com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar, this.e);
            com.onetrust.otpublishers.headless.UI.Helper.j.f(this.j.j.L, this.f);
            com.onetrust.otpublishers.headless.UI.Helper.j.f(this.j.j.M, this.g);
            k0(this.e, this.f, this.g);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.j;
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = cVar.q;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, this.p, cVar.l());
            this.p.setVisibility(dVar.o);
            this.n.setVisibility(dVar.o);
            if (dVar.o == 0 && !com.onetrust.otpublishers.headless.Internal.d.v(dVar.e())) {
                this.p.setContentDescription(dVar.e());
                this.n.setText(dVar.e());
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, this.o, this.j.l());
            this.o.setVisibility(0);
            this.o.setContentDescription(this.j.r);
            this.n.setTextColor(Color.parseColor(this.j.l()));
            String str = com.onetrust.otpublishers.headless.Internal.d.v(this.j.j.l) ? "Preference Center - Categories" : this.j.j.l;
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
                this.q.setTextColor(Color.parseColor(this.j.l()));
                this.q.setVisibility(0);
                this.q.setText(str);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.e())) {
                this.h.setText(dVar.e());
                if (com.onetrust.otpublishers.headless.Internal.b.b(dVar.r.h)) {
                    com.onetrust.otpublishers.headless.UI.Helper.j.f(dVar.r, this.h);
                } else {
                    com.onetrust.otpublishers.headless.UI.Helper.j.c(this.h, dVar.f(), this.j.a());
                }
            }
            this.h.setVisibility(dVar.s);
            if (jSONObjectJ != null) {
                JSONArray jSONArrayH0 = h0(jSONObjectJ.getJSONArray("Groups"));
                int i2 = (getArguments() == null || !getArguments().containsKey("OT_FOCUSED_PC_LIST_ITEM")) ? 0 : getArguments().getInt("OT_FOCUSED_PC_LIST_ITEM");
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.i iVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.i(this.a, jSONArrayH0, this);
                this.s = iVar;
                this.w = i2;
                iVar.e = i2;
                this.i.setAdapter(iVar);
                m0(jSONArrayH0.getJSONObject(0));
            }
            x0();
        } catch (IndexOutOfBoundsException e2) {
            OTLogger.a("TVPreferenceCenter", 6, "error while populating PC list" + e2.getMessage());
        } catch (JSONException e3) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e3, new StringBuilder("JSON error while populating PC fields"), 6, "TVPreferenceCenter");
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == mi0.d.tv_btn_confirm) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.e, this.j.j.N);
        }
        if (view.getId() == mi0.d.tv_btn_reject_pc) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.g, this.j.j.M);
        }
        if (view.getId() == mi0.d.tv_btn_accept_pc) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.f, this.j.j.L);
        }
        if (view.getId() == mi0.d.ot_tv_pc_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.j.q.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(hVar.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.h, hVar);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, this.h, hVar, this.j.q.f(), this.j.a());
            }
        }
        if (view.getId() == mi0.d.ot_tv_pc_close) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.j;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar.j.N, this.p, cVar.l());
        }
        if (view.getId() == mi0.d.ot_pc_tv_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.j;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar2.j.N, this.o, cVar2.l());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0153, code lost:
    
        if (kotlin.text.StringsKt.equals(android.os.Build.MANUFACTURER, "Amazon", true) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x019c, code lost:
    
        if (kotlin.text.StringsKt.equals(android.os.Build.MANUFACTURER, "Amazon", true) != false) goto L102;
     */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == mi0.d.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.c.a(14);
        }
        if (view.getId() == mi0.d.tv_btn_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.r.w0();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.r.w0();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.r.w0();
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_accept_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.c.a(21);
        }
        if (view.getId() == mi0.d.tv_btn_reject_pc && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.c.a(22);
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            this.c.a(23);
        }
        if (view.getId() == mi0.d.ot_tv_pc_close && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CLOSE, this.j);
        }
        if (view.getId() == mi0.d.ot_tv_pc_close_button && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING, this.j);
        }
        if (view.getId() == mi0.d.ot_pc_tv_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.c.a(23);
        }
        if ((view.getId() == mi0.d.ot_tv_pc_close || view.getId() == mi0.d.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 26) {
            this.e.requestFocus();
            return true;
        }
        if ((view.getId() == mi0.d.ot_tv_pc_close || view.getId() == mi0.d.ot_tv_pc_close_button) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            androidx.fragment.app.r rVar = this.a;
            Intrinsics.checkNotNullParameter(rVar, "context");
            Intrinsics.checkNotNullParameter(rVar, "context");
            Object systemService = rVar.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager != null) {
                Intrinsics.checkNotNullParameter(rVar, "context");
                Object systemService2 = rVar.getSystemService("uimode");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService2).getCurrentModeType() == 4) {
                }
            }
            this.o.requestFocus();
            return true;
        }
        if (view.getId() == mi0.d.ot_pc_tv_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            androidx.fragment.app.r rVar2 = this.a;
            Intrinsics.checkNotNullParameter(rVar2, "context");
            Intrinsics.checkNotNullParameter(rVar2, "context");
            Object systemService3 = rVar2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService3;
            if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null) {
                Intrinsics.checkNotNullParameter(rVar2, "context");
                Object systemService4 = rVar2.getSystemService("uimode");
                Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService4).getCurrentModeType() == 4) {
                }
            }
            com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.j.q;
            if (dVar.o == 0) {
                this.p.requestFocus();
            } else if (dVar.s == 0) {
                this.h.requestFocus();
            } else {
                this.e.requestFocus();
            }
            return true;
        }
        if (view.getId() != mi0.d.ot_pc_tv_back || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 26) {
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

    public final void p0(int i) {
        this.r.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.n0
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                this.a.r0(e0Var, aVar);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i);
        setArguments(bundle);
    }

    public final void q0(View view, boolean z) {
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from Button section.");
            p0(this.w);
        }
    }

    public final /* synthetic */ void r0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.r.x0();
        }
    }

    public final /* synthetic */ void s0() {
        this.o.setImportantForAccessibility(1);
    }

    public final void t0(int i) {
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

    public final void u0(View view, boolean z) {
        if (z) {
            OTLogger.a("TVPreferenceCenter", 3, "Forwarding focus to last focused item, called from RV item section.");
            p0(this.w);
        }
    }

    public final /* synthetic */ void v0() {
        View viewFindViewByPosition = this.i.getLayoutManager().findViewByPosition(this.w);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final void w0() {
        this.i.scrollToPosition(this.w);
        this.i.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.o0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v0();
            }
        }, 500L);
    }

    public final void x0() {
        androidx.fragment.app.r rVar = this.a;
        Intrinsics.checkNotNullParameter(rVar, "context");
        Object systemService = rVar.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            androidx.core.view.r0.o0(this.q, true);
            sb.append(this.q.getText());
            sb.append(". ");
            sb.append(com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().f.u);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            this.f.setAccessibilityDelegate(new a());
            this.g.setAccessibilityDelegate(new b());
            this.e.setAccessibilityDelegate(new c());
            this.h.setAccessibilityDelegate(new d());
            this.p.setAccessibilityDelegate(new e());
            this.o.setAccessibilityDelegate(new f());
        }
    }

    public final void a(int i) {
        this.r.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.p0
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                this.a.l0(e0Var, aVar);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", i);
        setArguments(bundle);
    }
}
