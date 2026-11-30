package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public class r4 extends Fragment implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d, View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public LinearLayout A;
    public LinearLayout B;
    public LinearLayout C;
    public LinearLayout D;
    public LinearLayout E;
    public LinearLayout F;
    public Button G;
    public Button H;
    public Button I;
    public LinearLayout J;
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public ImageView N;
    public ImageView O;
    public TextView P;
    public CheckBox Q;
    public CheckBox R;
    public CheckBox S;
    public CheckBox T;
    public String U;
    public ImageView V;
    public LinearLayout W;
    public TextView X;
    public View Y;
    public TextView Z;
    public TextView a;
    public final ArrayList<View> a0 = new ArrayList<>();
    public TextView b;
    public Trace b0;
    public TextView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public Context g;
    public TextView h;
    public OTPublishersHeadlessSDK i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public View o;
    public Button p;
    public Button q;
    public TextView r;
    public JSONObject s;
    public LinearLayout t;
    public com.onetrust.otpublishers.headless.Internal.Event.a u;
    public q0 v;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.l w;
    public View x;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c y;
    public LinearLayout z;

    public static boolean t2(View view) {
        if (view instanceof RecyclerView) {
            return true;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && ((ViewGroup) parent).getVisibility() != 0) {
            return false;
        }
        OTLogger.a("pcTvDownFocusLockedView", 3, "TVPCDetailLocked the Focus to the last visible item confirmed , view : ".concat(view.getClass().getName()));
        view.setNextFocusDownId(view.getId());
        view.setNextFocusForwardId(view.getId());
        return true;
    }

    public static /* synthetic */ void z2(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    public final void A2(boolean z) {
        String strOptString = this.s.optString("CustomGroupId");
        this.i.updatePurposeConsent(strOptString, z);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(7);
        bVar.b = strOptString;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.u;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        if (!this.s.optBoolean("IsIabPurpose")) {
            new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).d(this.i, strOptString, z);
        }
        if (this.s.has("SubGroups") && com.onetrust.otpublishers.headless.Internal.d.v(this.s.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            JSONObject jSONObject = this.s;
            for (int i = 0; i < jSONObject.getJSONArray("SubGroups").length(); i++) {
                try {
                    String strOptString2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i).optString("CustomGroupId");
                    oTPublishersHeadlessSDK.updatePurposeConsent(strOptString2, z);
                    if (!this.s.optBoolean("IsIabPurpose")) {
                        new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).d(this.i, strOptString2, z);
                    }
                } catch (Exception e) {
                    com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while updating subgroup status on TV, err : "), 6, "OneTrust");
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = this.w;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
    }

    public final void B2() {
        HashMap map = new HashMap();
        if (!this.s.optString("Type").equals("IAB2_STACK") && !this.s.optString("Type").equals("IAB2V2_STACK")) {
            map.put(this.s.optString("CustomGroupId"), this.s.optString("Type"));
        }
        JSONObject jSONObject = this.s;
        JSONArray jSONArrayOptJSONArray = (jSONObject.optJSONArray("SubGroups") == null || jSONObject.optJSONArray("SubGroups").length() <= 0) ? null : jSONObject.optJSONArray("SubGroups");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject.optBoolean("IsIabPurpose")) {
                    map.put(jSONObjectOptJSONObject.optString("CustomGroupId"), jSONObjectOptJSONObject.optString("Type"));
                }
            }
        }
        s sVar = this.v.c;
        sVar.i = 4;
        sVar.v2(1);
        sVar.t2(map, true, false);
    }

    public final void C2() {
        if (this.s.optBoolean("IS_PARTNERS_LINK")) {
            Context context = this.g;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if ((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                Button button = this.p;
                button.setNextFocusUpId(button.getId());
            }
            this.p.requestFocus();
            return;
        }
        if (this.z.getVisibility() == 0) {
            Context context2 = this.g;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(context2, "context");
            Object systemService2 = context2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService2;
            if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) == null || ((UiModeManager) t2.a(context2, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                LinearLayout linearLayout = this.z;
                linearLayout.setNextFocusUpId(linearLayout.getId());
            }
            this.z.requestFocus();
            return;
        }
        if (this.A.getVisibility() == 0) {
            Context context3 = this.g;
            Intrinsics.checkNotNullParameter(context3, "context");
            Intrinsics.checkNotNullParameter(context3, "context");
            Object systemService3 = context3.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager3 = (AccessibilityManager) systemService3;
            if ((accessibilityManager3.isEnabled() ? accessibilityManager3 : null) == null || ((UiModeManager) t2.a(context3, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                LinearLayout linearLayout2 = this.A;
                linearLayout2.setNextFocusUpId(linearLayout2.getId());
            }
            this.A.requestFocus();
            return;
        }
        if (this.b.getVisibility() == 0) {
            Context context4 = this.g;
            Intrinsics.checkNotNullParameter(context4, "context");
            Intrinsics.checkNotNullParameter(context4, "context");
            Object systemService4 = context4.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager4 = (AccessibilityManager) systemService4;
            if ((accessibilityManager4.isEnabled() ? accessibilityManager4 : null) == null || ((UiModeManager) t2.a(context4, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                TextView textView = this.b;
                textView.setNextFocusUpId(textView.getId());
            }
            this.b.requestFocus();
        }
    }

    public final void D2() {
        final View view;
        if (this.s.optBoolean("IS_PARTNERS_LINK")) {
            view = this.p;
        } else if (this.z.getVisibility() == 0) {
            view = this.z;
        } else if (this.A.getVisibility() == 0) {
            view = this.A;
        } else {
            view = this.b.getVisibility() == 0 ? this.b : null;
        }
        if (view != null) {
            androidx.core.view.q0.t0(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.p4
                @Override // java.lang.Runnable
                public final void run() {
                    r4.z2(view);
                }
            }, 1000L);
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a(int i) {
        this.v.z2(22);
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("z");
        try {
            TraceMachine.enterMethod(this.b0, "z#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "z#onCreate", null);
        }
        super.onCreate(bundle);
        this.g = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.b0, "z#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "z#onCreateView", null);
        }
        Context context = this.g;
        int i = nh0.e.s;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, nh0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        v2(viewInflate);
        u2();
        com.onetrust.otpublishers.headless.UI.Helper.d dVar = this.y.q;
        if (dVar.o == 8 && dVar.s == 8 && dVar.t == 8) {
            this.a.setNextFocusUpId(nh0.d.Y5);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == nh0.d.M6) {
            if (z) {
                this.S.setImportantForAccessibility(1);
                this.Q.setImportantForAccessibility(1);
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.y.j.N;
                r2(hVar.j, hVar.i);
            } else {
                this.S.setImportantForAccessibility(2);
                this.Q.setImportantForAccessibility(2);
                r2(this.y.l(), this.U);
            }
        }
        if (view.getId() == nh0.d.L6) {
            if (z) {
                this.T.setImportantForAccessibility(1);
                this.R.setImportantForAccessibility(1);
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.y.j.N;
                w2(hVar2.j, hVar2.i);
            } else {
                this.T.setImportantForAccessibility(2);
                this.R.setImportantForAccessibility(2);
                w2(this.y.l(), this.U);
            }
        }
        if (view.getId() == nh0.d.C2) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.G, this.y.j.N);
        }
        if (view.getId() == nh0.d.D2) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.H, this.y.j.N);
        }
        if (view.getId() == nh0.d.F2) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.I, this.y.j.N);
        }
        if (view.getId() == nh0.d.K5) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.q, this.y.j.N);
        }
        if (view.getId() == nh0.d.M5) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.p, this.y.j.N);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.g)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 22) {
            this.v.z2(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.v.z2(24);
            return true;
        }
        if (this.y.o()) {
            if (view.getId() == nh0.d.M6 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                boolean z = !this.Q.isChecked();
                this.Q.setChecked(z);
                A2(z);
                androidx.core.view.q0.l0(this.d, new p3(z));
            } else if (view.getId() == nh0.d.L6 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.R;
                checkBox.setChecked(!checkBox.isChecked());
                androidx.core.view.q0.l0(this.e, new r3(this));
            }
            this.d.sendAccessibilityEvent(2048);
        } else {
            if (view.getId() == nh0.d.M6 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                if (!this.S.isChecked()) {
                    A2(true);
                    this.S.setChecked(true);
                    this.T.setChecked(false);
                }
            } else if (view.getId() == nh0.d.L6 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && !this.T.isChecked()) {
                A2(false);
                this.S.setChecked(false);
                this.T.setChecked(true);
            }
            androidx.core.view.q0.l0(this.d, new t3(this));
            androidx.core.view.q0.l0(this.e, new v3(this));
            this.d.sendAccessibilityEvent(2048);
        }
        if (view.getId() == nh0.d.C2 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            B2();
        }
        if (view.getId() == nh0.d.D2 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Fragment fragmentO0 = childFragmentManager.o0(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentO0 == null || !fragmentO0.isAdded()) {
                n3 n3Var = new n3();
                JSONObject jSONObject = this.s;
                boolean z2 = n3Var.e != null;
                n3Var.e = jSONObject;
                if (z2) {
                    n3Var.s2();
                }
                n3Var.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            }
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            this.v.z2(24);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.v.z2(24);
            return true;
        }
        if (view.getId() == nh0.d.T2 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.v.z2(24);
        }
        if (view.getId() == nh0.d.X5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.v.z2(24);
            return true;
        }
        if (view.getId() == nh0.d.Y5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            this.v.z2(24);
        }
        if (view.getId() == nh0.d.K5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.v.z2(18);
        }
        if (view.getId() == nh0.d.M5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.v.z2(17);
        }
        if (view.getId() == nh0.d.F2 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            y2();
        }
        return false;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        for (int size = this.a0.size(); size > 0; size--) {
            View view2 = this.a0.get(size - 1);
            if (view2.getVisibility() == 0 && view2.isFocusable()) {
                OTLogger.a("pcTvDownFocusLockedView", 3, "TVPCDetailLocking the Focus to the last visible item " + size);
                OTLogger.a("pcTvDownFocusLockedView", 3, "TVPCDetailLocking the Focus to the last visible item ".concat(view2.getClass().getName()));
                if (t2(view2)) {
                    break;
                }
            }
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) t2.a(this.g, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        androidx.core.view.q0.m0(this.a, true);
        androidx.core.view.q0.m0(this.c, true);
        androidx.core.view.q0.m0(this.j, true);
        androidx.core.view.q0.m0(this.l, true);
        androidx.core.view.q0.l0(this.d, new x3(this));
        this.H.setAccessibilityDelegate(new z3(this));
        if (this.A.getVisibility() == 0) {
            androidx.core.view.q0.l0(this.e, new b4(this));
        }
        this.G.setAccessibilityDelegate(new d4(this));
        this.I.setAccessibilityDelegate(new f4(this));
        this.p.setAccessibilityDelegate(new h4(this));
        this.q.setAccessibilityDelegate(new j4(this));
        this.z.setAccessibilityDelegate(new l4(this));
        this.A.setAccessibilityDelegate(new n4(this));
        Context context = this.g;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService;
        if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null && ((UiModeManager) t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            this.j.setFocusableInTouchMode(true);
            this.j.setFocusable(true);
            this.k.setFocusableInTouchMode(true);
            this.k.setFocusable(true);
            this.l.setFocusableInTouchMode(true);
            this.l.setFocusable(true);
            this.m.setFocusableInTouchMode(true);
            this.m.setFocusable(true);
            this.n.setFocusableInTouchMode(true);
            this.n.setFocusable(true);
            this.P.setFocusableInTouchMode(true);
            this.P.setFocusable(true);
            this.P.setImportantForAccessibility(1);
            this.h.setFocusable(true);
            this.a.setFocusable(true);
            this.a.setFocusableInTouchMode(true);
            TextView textView = this.a;
            textView.setNextFocusUpId(textView.getId());
            this.r.setFocusable(true);
            this.r.setFocusableInTouchMode(true);
        }
    }

    public final void p2(CompoundButton compoundButton, boolean z) {
        String strOptString = this.s.optString("CustomGroupId");
        this.i.updatePurposeLegitInterest(strOptString, z);
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(11);
        bVar.b = strOptString;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.u;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        if (this.s.has("SubGroups") && com.onetrust.otpublishers.headless.Internal.d.v(this.s.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            JSONObject jSONObject = this.s;
            for (int i = 0; i < jSONObject.getJSONArray("SubGroups").length(); i++) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i).optString("CustomGroupId"), z);
                } catch (Exception e) {
                    com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while updating subgroup LI status on TV, err : "), 6, "OneTrust");
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = this.w;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
    }

    public final void q2(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.c cVar) {
        textView.setText(cVar.e);
        textView.setTextColor(Color.parseColor(this.y.l()));
        textView.setVisibility(cVar.f);
    }

    public final void r2(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.Q);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.S);
        this.P.setTextColor(Color.parseColor(str));
        this.d.setTextColor(Color.parseColor(str));
        this.z.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.j.d(this.d, str);
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void s(int i, boolean z, boolean z2) {
        if (i == 1) {
            s2(z);
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = this.w;
            lVar.notifyItemRangeChanged(0, lVar.getItemCount());
        } else if (i == 2) {
            x2(z2);
        } else {
            if (i != 3) {
                return;
            }
            s2(z);
            x2(z2);
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar2 = this.w;
            lVar2.notifyItemRangeChanged(0, lVar2.getItemCount());
        }
    }

    public final void s2(boolean z) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.s.optString("CustomGroupId"))) {
            return;
        }
        String strOptString = this.s.optString("CustomGroupId");
        if (z) {
            try {
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
                JSONObject jSONObject = cVarH.c;
                JSONArray jSONArrayNames = jSONObject.names();
                if ((jSONArrayNames == null ? jSONArrayNames.toString() : JSONArrayInstrumentation.toString(jSONArrayNames)).contains(strOptString)) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strOptString);
                    int i = 0;
                    while (true) {
                        if (i >= jSONArrayOptJSONArray.length()) {
                            this.i.updatePurposeConsent(strOptString, true);
                            break;
                        } else if (oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while updating parent category status on TV, err: "), 6, "OneTrust");
            }
        } else {
            this.i.updatePurposeConsent(strOptString, false);
        }
        if (this.y.o()) {
            this.Q.setChecked(this.i.getPurposeConsentLocal(strOptString) == 1);
        } else if (this.i.getPurposeConsentLocal(this.s.optString("CustomGroupId")) == 1) {
            this.S.setChecked(true);
            this.T.setChecked(false);
        } else {
            this.T.setChecked(true);
            this.S.setChecked(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:102:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:105:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:106:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x047c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x047e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0481  */
    /* JADX WARN: Code duplicated, block: B:141:0x048c  */
    /* JADX WARN: Code duplicated, block: B:142:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:18:0x008f A[Catch: JSONException -> 0x0056, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x009e A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d6 A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00de A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f9 A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0118  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f A[Catch: JSONException -> 0x009a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x009a, blocks: (B:42:0x011f, B:20:0x0093), top: B:248:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0126 A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0140 A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x0195 A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac A[Catch: JSONException -> 0x0056, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7 A[Catch: JSONException -> 0x0056, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0056, blocks: (B:7:0x0040, B:10:0x0050, B:14:0x005e, B:16:0x0072, B:30:0x00c7, B:33:0x00d6, B:35:0x00e5, B:37:0x00f9, B:49:0x0149, B:55:0x0156, B:62:0x019a, B:64:0x01ac, B:65:0x01c7, B:61:0x0195, B:60:0x017d, B:40:0x011b, B:44:0x0122, B:46:0x012c, B:48:0x0140, B:45:0x0126, B:34:0x00de, B:13:0x0059, B:18:0x008f, B:22:0x0096, B:26:0x00a4, B:28:0x00b8, B:25:0x009e, B:57:0x0176), top: B:247:0x0040, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x03ac  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00f9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u2() {
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVar;
        String str;
        int i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        int i2;
        SharedPreferences sharedPreferences;
        int i3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z2;
        SharedPreferences sharedPreferences2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String string;
        JSONObject jSONObject;
        String strF;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        this.y = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
        Context context = this.g;
        TextView textView = this.a;
        JSONObject jSONObject2 = this.s;
        com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textView, !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("GroupNameOTT")) ? jSONObject2.optString("GroupNameOTT") : jSONObject2.optString("GroupName"));
        try {
            Context context2 = this.g;
            SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z4) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string2);
                    hVar2 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                        hVar2 = null;
                        z2 = false;
                    }
                    sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                    z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                    if (z3) {
                        if (z3) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            hVar3 = hVar2;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string3);
                        }
                        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                            if (z2) {
                                sharedPreferences3 = hVar3;
                            }
                        } else if (z2) {
                            sharedPreferences3 = hVar3;
                        }
                        string = sharedPreferences3.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                        OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                            jSONObject = new JSONObject();
                        } else {
                            jSONObject = new JSONObject(string);
                        }
                        JSONObject jSONObject3 = this.s;
                        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.y;
                        strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject3, cVar.f, cVar.e);
                        if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                            this.Z.setVisibility(8);
                        } else {
                            this.Z.setVisibility(0);
                            this.Z.setText(strF);
                            this.Z.setTextColor(Color.parseColor(this.y.l()));
                        }
                    } else {
                        aVar2 = aVar2;
                    }
                    hVar3 = hVar2;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z2) {
                            sharedPreferences3 = hVar3;
                        }
                    } else if (z2) {
                        sharedPreferences3 = hVar3;
                    }
                    string = sharedPreferences3.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                    OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObject4 = this.s;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.y;
                    strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject4, cVar2.f, cVar2.e);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                        this.Z.setVisibility(0);
                        this.Z.setText(strF);
                        this.Z.setTextColor(Color.parseColor(this.y.l()));
                    } else {
                        this.Z.setVisibility(8);
                    }
                }
                z2 = true;
                sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (z3) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar3 = hVar2;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string4);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                        if (z2) {
                            sharedPreferences3 = hVar3;
                        }
                    } else if (z2) {
                        sharedPreferences3 = hVar3;
                    }
                    string = sharedPreferences3.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                    OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObject5 = this.s;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar3 = this.y;
                    strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject5, cVar3.f, cVar3.e);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                        this.Z.setVisibility(0);
                        this.Z.setText(strF);
                        this.Z.setTextColor(Color.parseColor(this.y.l()));
                    } else {
                        this.Z.setVisibility(8);
                    }
                } else {
                    aVar2 = aVar2;
                }
                hVar3 = hVar2;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z2) {
                    sharedPreferences3 = hVar3;
                }
                string = sharedPreferences3.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject6 = this.s;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar4 = this.y;
                strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject6, cVar4.f, cVar4.e);
                if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                    this.Z.setVisibility(0);
                    this.Z.setText(strF);
                    this.Z.setTextColor(Color.parseColor(this.y.l()));
                } else {
                    this.Z.setVisibility(8);
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    try {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } catch (JSONException e) {
                        e = e;
                        com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("json exception on vendor count calculation"), 6, "OneTrust");
                    }
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                    hVar2 = null;
                    z2 = false;
                }
                sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = com.onetrust.otpublishers.headless.cmp.h.a;
                if (z3) {
                    if (z3) {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar4.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar3 = hVar2;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string5);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                        sharedPreferences3 = aVar2;
                    } else if (z2) {
                        sharedPreferences3 = hVar3;
                    }
                    string = sharedPreferences3.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                    OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (JSONException e2) {
                            OTLogger.a("OTSPUtils", 6, "Error on getting vendor count for categories : " + e2.getMessage());
                            jSONObject = new JSONObject();
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObject7 = this.s;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar5 = this.y;
                    strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject7, cVar5.f, cVar5.e);
                    if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                        this.Z.setVisibility(0);
                        this.Z.setText(strF);
                        this.Z.setTextColor(Color.parseColor(this.y.l()));
                    } else {
                        this.Z.setVisibility(8);
                    }
                } else {
                    aVar2 = aVar2;
                }
                hVar3 = hVar2;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar3.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                    if (z2) {
                        sharedPreferences3 = hVar3;
                    }
                } else if (z2) {
                    sharedPreferences3 = hVar3;
                }
                string = sharedPreferences3.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                if (com.onetrust.otpublishers.headless.Internal.d.v(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONObject jSONObject8 = this.s;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar6 = this.y;
                strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject8, cVar6.f, cVar6.e);
                if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                    this.Z.setVisibility(0);
                    this.Z.setText(strF);
                    this.Z.setTextColor(Color.parseColor(this.y.l()));
                } else {
                    this.Z.setVisibility(8);
                }
            }
        } catch (JSONException e3) {
            e = e3;
        }
        this.d.setText(bVarE.b);
        this.e.setText(bVarE.c);
        TextView textView2 = this.h;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar7 = this.y;
        JSONObject jSONObject9 = this.s;
        cVar7.getClass();
        String strI = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.i(jSONObject9);
        textView2.setVisibility((com.onetrust.otpublishers.headless.Internal.d.v(strI) || !cVar7.e || ComposeSessionReplayConstants.Masking.MASK_CHARACTER.equals(strI)) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.g, this.h, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.i(this.s));
        this.G.setText(this.y.j.T.a.e);
        this.H.setText(this.y.o);
        if (com.onetrust.otpublishers.headless.Internal.d.v(com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b(this.s))) {
            this.b.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.m.z(this.g, this.b, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b(this.s));
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar8 = this.y;
        this.U = com.onetrust.otpublishers.headless.UI.Helper.j.l(cVar8.a());
        String strL = cVar8.l();
        this.b.setTextColor(Color.parseColor(strL));
        this.a.setTextColor(Color.parseColor(strL));
        this.t.setBackgroundColor(Color.parseColor(cVar8.a()));
        this.x.setBackgroundColor(Color.parseColor(strL));
        this.c.setTextColor(Color.parseColor(strL));
        this.h.setTextColor(Color.parseColor(strL));
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.G, cVar8.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.H, cVar8.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.I, cVar8.j.N);
        r2(strL, this.U);
        w2(strL, this.U);
        if (this.i.getPurposeConsentLocal(this.s.optString("CustomGroupId")) == 1) {
            this.S.setChecked(true);
            this.T.setChecked(false);
        } else {
            this.T.setChecked(true);
            this.S.setChecked(false);
        }
        if (this.s.optBoolean("IS_PARTNERS_LINK")) {
            this.z.setVisibility(8);
            this.A.setVisibility(8);
            this.E.setVisibility(8);
            this.F.setVisibility(0);
            this.p.setText(this.y.k);
            this.Z.setVisibility(8);
            Context context3 = getContext();
            TextView textView3 = this.r;
            String str2 = this.y.m;
            if (str2 == null) {
                str2 = "";
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(context3, textView3, str2);
            this.r.setTextColor(Color.parseColor(this.y.l()));
            this.K.getDrawable().setTint(Color.parseColor(this.y.l()));
            this.L.getDrawable().setTint(Color.parseColor(this.y.l()));
            Context context4 = getContext();
            SharedPreferences sharedPreferences4 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z5) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    bVar = bVarE;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences4, string6);
                    z = true;
                } else {
                    bVar = bVarE;
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        z = false;
                    }
                }
                hVar = null;
            } else {
                bVar = bVarE;
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    z = false;
                    hVar = null;
                }
            }
            SharedPreferences sharedPreferences5 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z6) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z6 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = com.onetrust.otpublishers.headless.Internal.Helper.u.a("activeprofileId = ", string7, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                    String strP = dVar.p(string7);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sbA, strP, context4, 0));
                } else {
                    i2 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.h.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences4;
                }
                if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                    this.q.setVisibility(0);
                    this.J.setVisibility(0);
                    this.q.setText(this.y.l);
                    i3 = 8;
                } else {
                    i3 = 8;
                    this.q.setVisibility(8);
                    this.J.setVisibility(8);
                }
                this.C.setVisibility(i3);
                this.D.setVisibility(i3);
                com.onetrust.otpublishers.headless.UI.Helper.j.m(this.y.j.N, this.p);
                com.onetrust.otpublishers.headless.UI.Helper.j.m(this.y.j.N, this.q);
            } else {
                i2 = 0;
                aVar = aVar;
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", i2) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", i2)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                String strP2 = dVar2.p(string8);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, com.onetrust.otpublishers.headless.Internal.Helper.n0.a(sb, strP2, context4, 0));
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a) {
                if (z) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences4;
                }
            } else if (z) {
                sharedPreferences = hVar;
            } else {
                sharedPreferences = sharedPreferences4;
            }
            if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.q.setVisibility(0);
                this.J.setVisibility(0);
                this.q.setText(this.y.l);
                i3 = 8;
            } else {
                i3 = 8;
                this.q.setVisibility(8);
                this.J.setVisibility(8);
            }
            this.C.setVisibility(i3);
            this.D.setVisibility(i3);
            com.onetrust.otpublishers.headless.UI.Helper.j.m(this.y.j.N, this.p);
            com.onetrust.otpublishers.headless.UI.Helper.j.m(this.y.j.N, this.q);
        } else {
            bVar = bVarE;
            if (this.s.optBoolean("isAlertNotice")) {
                this.z.setVisibility(8);
                this.A.setVisibility(8);
                this.Z.setVisibility(8);
                this.D.setVisibility(8);
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.y.j;
                if (Boolean.parseBoolean(zVar.X)) {
                    q2(this.j, zVar.B);
                    q2(this.k, zVar.C);
                    q2(this.l, zVar.D);
                    q2(this.m, zVar.E);
                    q2(this.n, zVar.G);
                    this.o.setBackgroundColor(Color.parseColor(this.y.l()));
                } else {
                    this.E.setVisibility(8);
                }
                com.onetrust.otpublishers.headless.UI.UIProperty.q qVar = this.y.j.S;
                String str3 = qVar.b;
                com.onetrust.otpublishers.headless.UI.UIProperty.c cVar9 = qVar.a;
                String str4 = cVar9.e;
                boolean zEqualsIgnoreCase = String.valueOf(true).equalsIgnoreCase(cVar9.d);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str3) && zEqualsIgnoreCase && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                    this.W.setVisibility(0);
                    try {
                        OTQRCodeUtils.b(str3, getActivity(), this.y.a(), this.y.l(), this.V);
                        this.X.setText(str4);
                        this.X.setTextColor(Color.parseColor(this.y.l()));
                        this.Y.setBackgroundColor(Color.parseColor(this.y.l()));
                        this.W.setContentDescription(com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().f.t.replace("<X>", this.X.getText()));
                    } catch (Exception e4) {
                        OTLogger.a("OneTrust", 6, "Exception while rendering QR code," + e4);
                    }
                } else {
                    this.W.setVisibility(8);
                    if (this.y.j.L.g() == 0) {
                        this.b.setNextFocusDownId(nh0.d.I5);
                    } else if (this.y.j.M.g() == 0) {
                        this.b.setNextFocusDownId(nh0.d.O5);
                    } else {
                        this.b.setNextFocusDownId(nh0.d.J5);
                    }
                    Context context5 = this.g;
                    Intrinsics.checkNotNullParameter(context5, "context");
                    Intrinsics.checkNotNullParameter(context5, "context");
                    Object systemService = context5.getSystemService("accessibility");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                    AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
                    if ((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) t2.a(context5, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                        this.b.setNextFocusUpId(nh0.d.X5);
                    }
                }
            } else {
                this.E.setVisibility(8);
                this.z.setVisibility(this.y.n(this.s));
                this.A.setVisibility(this.y.n(this.s));
                if (this.s.optBoolean("IsIabPurpose")) {
                    this.z.setVisibility(this.s.optBoolean("HasConsentOptOut") ? 0 : 8);
                    this.A.setVisibility(this.s.optBoolean("HasLegIntOptOut") ? 0 : 8);
                }
                this.D.setVisibility(this.y.k(this.s));
                this.I.setText(this.y.j.U.a.e);
                TextView textView4 = this.Z;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar10 = this.y;
                JSONObject jSONObject10 = this.s;
                cVar10.getClass();
                textView4.setVisibility(jSONObject10.optBoolean("IsIabPurpose") ? 0 : 8);
                this.M.getDrawable().setTint(Color.parseColor(this.y.l()));
                this.O.getDrawable().setTint(Color.parseColor(this.y.l()));
                this.N.getDrawable().setTint(Color.parseColor(this.y.l()));
            }
        }
        this.B.setVisibility(this.s.optBoolean("IsIabPurpose") ? 0 : 8);
        this.C.setVisibility((this.s.optBoolean("IsIabPurpose") && com.onetrust.otpublishers.headless.UI.Helper.m.B(this.s)) ? 0 : 8);
        if (this.s.optString("Status").contains("always")) {
            this.z.setVisibility(8);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar11 = this.y;
            String str5 = cVar11.j.J.e;
            if (str5 == null) {
                str5 = cVar11.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                this.P.setVisibility(0);
                this.P.setText(str5);
                this.P.setTextColor(Color.parseColor(this.y.l()));
                this.P.setFocusableInTouchMode(true);
                this.P.setFocusable(true);
                this.P.setImportantForAccessibility(1);
            }
        } else if (this.y.o() && !this.s.optBoolean("isAlertNotice")) {
            OTLogger.a("TVPCDetail", 3, "Showing Consent Toggle UI");
            this.S.setVisibility(8);
            this.T.setVisibility(8);
            TextView textView5 = this.d;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar12 = this.y;
            if (this.s.optBoolean("IsIabPurpose")) {
                str = cVar12.g;
            } else {
                cVar12.getClass();
                str = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().p;
            }
            textView5.setText(str);
            this.e.setText(this.y.h);
            int purposeLegitInterestLocal = this.i.getPurposeLegitInterestLocal(this.s.optString("CustomGroupId"));
            int i4 = (!this.y.i || purposeLegitInterestLocal <= -1) ? 8 : 0;
            this.A.setVisibility(i4);
            this.R.setVisibility(i4);
            this.Q.setVisibility(0);
            if (i4 == 0) {
                i = 1;
                this.R.setChecked(purposeLegitInterestLocal == 1);
            } else {
                i = 1;
            }
            this.Q.setChecked(this.i.getPurposeConsentLocal(this.s.optString("CustomGroupId")) == i ? i : 0);
        }
        this.c.setVisibility(8);
        JSONObject jSONObject11 = this.s;
        if (!jSONObject11.has("SubGroups") || !jSONObject11.optBoolean("ShowSubgroup")) {
            this.x.setVisibility(8);
            this.f.setVisibility(8);
            return;
        }
        JSONArray jSONArrayOptJSONArray = this.s.optJSONArray("SubGroups");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.l(jSONArrayOptJSONArray, this.g, this.i, this);
        this.w = lVar;
        this.f.setAdapter(lVar);
        this.c.setText(bVar.d);
        this.c.setVisibility(0);
        this.x.setVisibility(0);
    }

    public final void v2(View view) {
        this.E = (LinearLayout) view.findViewById(nh0.d.l6);
        this.j = (TextView) view.findViewById(nh0.d.m6);
        this.k = (TextView) view.findViewById(nh0.d.i6);
        this.l = (TextView) view.findViewById(nh0.d.Q6);
        this.m = (TextView) view.findViewById(nh0.d.P6);
        this.n = (TextView) view.findViewById(nh0.d.j6);
        this.o = view.findViewById(nh0.d.k6);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(nh0.d.n6);
        this.t = linearLayout;
        this.a0.add(linearLayout);
        this.a0.add((RelativeLayout) view.findViewById(nh0.d.V3));
        TextView textView = (TextView) view.findViewById(nh0.d.Y5);
        this.a = textView;
        this.a0.add(textView);
        TextView textView2 = (TextView) view.findViewById(nh0.d.Z6);
        this.Z = textView2;
        this.a0.add(textView2);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(nh0.d.w6);
        this.F = linearLayout2;
        this.a0.add(linearLayout2);
        TextView textView3 = (TextView) view.findViewById(nh0.d.c7);
        this.r = textView3;
        this.a0.add(textView3);
        Button button = (Button) view.findViewById(nh0.d.M5);
        this.p = button;
        this.a0.add(button);
        ImageView imageView = (ImageView) view.findViewById(nh0.d.U2);
        this.K = imageView;
        this.a0.add(imageView);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(nh0.d.R2);
        this.J = linearLayout3;
        this.a0.add(linearLayout3);
        Button button2 = (Button) view.findViewById(nh0.d.K5);
        this.q = button2;
        this.a0.add(button2);
        ImageView imageView2 = (ImageView) view.findViewById(nh0.d.L5);
        this.L = imageView2;
        this.a0.add(imageView2);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(nh0.d.M6);
        this.z = linearLayout4;
        this.a0.add(linearLayout4);
        TextView textView4 = (TextView) view.findViewById(nh0.d.b2);
        this.d = textView4;
        this.a0.add(textView4);
        TextView textView5 = (TextView) view.findViewById(nh0.d.N);
        this.P = textView5;
        this.a0.add(textView5);
        CheckBox checkBox = (CheckBox) view.findViewById(nh0.d.d6);
        this.Q = checkBox;
        this.a0.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(nh0.d.g6);
        this.S = checkBox2;
        this.a0.add(checkBox2);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(nh0.d.L6);
        this.A = linearLayout5;
        this.a0.add(linearLayout5);
        TextView textView6 = (TextView) view.findViewById(nh0.d.a2);
        this.e = textView6;
        this.a0.add(textView6);
        CheckBox checkBox3 = (CheckBox) view.findViewById(nh0.d.u6);
        this.R = checkBox3;
        this.a0.add(checkBox3);
        CheckBox checkBox4 = (CheckBox) view.findViewById(nh0.d.e6);
        this.T = checkBox4;
        this.a0.add(checkBox4);
        TextView textView7 = (TextView) view.findViewById(nh0.d.X5);
        this.b = textView7;
        this.a0.add(textView7);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(nh0.d.y6);
        this.W = linearLayout6;
        this.a0.add(linearLayout6);
        View viewFindViewById = view.findViewById(nh0.d.t3);
        this.Y = viewFindViewById;
        this.a0.add(viewFindViewById);
        TextView textView8 = (TextView) view.findViewById(nh0.d.A6);
        this.X = textView8;
        this.a0.add(textView8);
        ImageView imageView3 = (ImageView) view.findViewById(nh0.d.K4);
        this.V = imageView3;
        this.a0.add(imageView3);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(nh0.d.E0);
        this.B = linearLayout7;
        this.a0.add(linearLayout7);
        Button button3 = (Button) view.findViewById(nh0.d.C2);
        this.G = button3;
        this.a0.add(button3);
        ImageView imageView4 = (ImageView) view.findViewById(nh0.d.W2);
        this.M = imageView4;
        this.a0.add(imageView4);
        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(nh0.d.F0);
        this.C = linearLayout8;
        this.a0.add(linearLayout8);
        Button button4 = (Button) view.findViewById(nh0.d.D2);
        this.H = button4;
        this.a0.add(button4);
        ImageView imageView5 = (ImageView) view.findViewById(nh0.d.X2);
        this.N = imageView5;
        this.a0.add(imageView5);
        LinearLayout linearLayout9 = (LinearLayout) view.findViewById(nh0.d.G0);
        this.D = linearLayout9;
        this.a0.add(linearLayout9);
        Button button5 = (Button) view.findViewById(nh0.d.F2);
        this.I = button5;
        this.a0.add(button5);
        ImageView imageView6 = (ImageView) view.findViewById(nh0.d.x3);
        this.O = imageView6;
        this.a0.add(imageView6);
        View viewFindViewById2 = view.findViewById(nh0.d.S2);
        this.x = viewFindViewById2;
        this.a0.add(viewFindViewById2);
        TextView textView9 = (TextView) view.findViewById(nh0.d.B5);
        this.c = textView9;
        this.a0.add(textView9);
        View view2 = (RecyclerView) view.findViewById(nh0.d.O6);
        this.f = view2;
        this.a0.add(view2);
        TextView textView10 = (TextView) view.findViewById(nh0.d.T2);
        this.h = textView10;
        this.a0.add(textView10);
        this.f.setHasFixedSize(true);
        this.f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.R.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.o4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.p2(compoundButton, z);
            }
        });
        this.z.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.z.setOnFocusChangeListener(this);
        this.A.setOnFocusChangeListener(this);
        this.G.setOnKeyListener(this);
        this.G.setOnFocusChangeListener(this);
        this.H.setOnKeyListener(this);
        this.H.setOnFocusChangeListener(this);
        this.I.setOnKeyListener(this);
        this.I.setOnFocusChangeListener(this);
        this.h.setOnKeyListener(this);
        this.b.setOnKeyListener(this);
        this.a.setOnKeyListener(this);
        this.a.setOnFocusChangeListener(this);
        this.p.setOnKeyListener(this);
        this.p.setOnFocusChangeListener(this);
        this.q.setOnFocusChangeListener(this);
        this.q.setOnKeyListener(this);
        this.r.setOnKeyListener(this);
        this.t.setOnKeyListener(this);
        this.r.setOnFocusChangeListener(this);
        this.W.setOnKeyListener(this);
        this.Z.setOnKeyListener(this);
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.g)) {
            Iterator<View> it = this.a0.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(nh0.d.J5);
            }
            Iterator<View> it2 = this.a0.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(nh0.d.v4);
            }
            this.E.setNextFocusRightId(nh0.d.J5);
            this.E.setNextFocusLeftId(nh0.d.v4);
            this.j.setNextFocusRightId(nh0.d.J5);
            this.j.setNextFocusLeftId(nh0.d.v4);
            this.k.setNextFocusRightId(nh0.d.J5);
            this.k.setNextFocusLeftId(nh0.d.v4);
            this.l.setNextFocusRightId(nh0.d.J5);
            this.l.setNextFocusLeftId(nh0.d.v4);
            this.m.setNextFocusRightId(nh0.d.J5);
            this.m.setNextFocusLeftId(nh0.d.v4);
            this.o.setNextFocusRightId(nh0.d.J5);
            this.o.setNextFocusLeftId(nh0.d.v4);
            this.n.setNextFocusRightId(nh0.d.J5);
            this.n.setNextFocusLeftId(nh0.d.v4);
        }
    }

    public final void w2(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.R);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.T);
        this.e.setTextColor(Color.parseColor(str));
        this.A.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.j.d(this.e, str);
    }

    public final void x2(boolean z) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.s.optString("CustomGroupId"))) {
            return;
        }
        String strOptString = this.s.optString("CustomGroupId");
        if (z) {
            try {
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
                JSONObject jSONObject = cVarH.c;
                JSONArray jSONArrayNames = jSONObject.names();
                if ((jSONArrayNames == null ? jSONArrayNames.toString() : JSONArrayInstrumentation.toString(jSONArrayNames)).contains(strOptString)) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strOptString);
                    int i = 0;
                    while (true) {
                        if (i >= jSONArrayOptJSONArray.length()) {
                            this.i.updatePurposeLegitInterest(strOptString, true);
                            break;
                        } else if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while updating parent LI status on TV, err: "), 6, "OneTrust");
            }
        } else {
            this.i.updatePurposeLegitInterest(strOptString, false);
        }
        this.R.setChecked(this.i.getPurposeLegitInterestLocal(strOptString) == 1);
    }

    public final void y2() {
        ArrayList arrayList = new ArrayList();
        if (!com.onetrust.otpublishers.headless.Internal.a.c(this.s.optJSONArray("FirstPartyCookies"))) {
            arrayList.add(this.s.optString("CustomGroupId"));
        }
        JSONObject jSONObject = this.s;
        JSONArray jSONArrayOptJSONArray = (jSONObject.optJSONArray("SubGroups") == null || jSONObject.optJSONArray("SubGroups").length() <= 0) ? null : jSONObject.optJSONArray("SubGroups");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (!jSONObjectOptJSONObject.optBoolean("IsIabPurpose") && jSONObjectOptJSONObject.optBoolean("ShowSDKListLink")) {
                    arrayList.add(jSONObjectOptJSONObject.optString("CustomGroupId"));
                }
            }
        }
        s sVar = this.v.c;
        sVar.i = 6;
        sVar.v2(1);
        com.onetrust.otpublishers.headless.UI.Helper.m mVar = sVar.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(25);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = sVar.f;
        mVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.m.v(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = sVar.f;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = sVar.e;
        r1 r1Var = new r1();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        r1Var.setArguments(bundle);
        r1Var.b = sVar;
        r1Var.i = arrayList;
        r1Var.w = oTPublishersHeadlessSDK;
        r1Var.x = aVar2;
        r1Var.show(sVar.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a() {
        this.v.z2(24);
    }
}
