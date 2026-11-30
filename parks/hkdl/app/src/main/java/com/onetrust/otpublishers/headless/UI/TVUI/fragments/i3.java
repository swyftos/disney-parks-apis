package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public class i3 extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public TextView a;
    public Button b;
    public TextView c;
    public RelativeLayout d;
    public LinearLayout e;
    public Context f;
    public OTPublishersHeadlessSDK g;
    public JSONObject h;
    public r i;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c j;
    public CheckBox k;
    public com.onetrust.otpublishers.headless.Internal.Event.a l;
    public ScrollView n;
    public String o;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.e p;
    public Trace r;
    public boolean m = true;
    public final ArrayList<View> q = new ArrayList<>();

    public static /* synthetic */ void s2(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(MessageValidator.MAX_MESSAGE_LEN);
    }

    public final void a() {
        final View view;
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            Button button = this.b;
            view = (button == null || com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) ? null : this.b;
        } else {
            view = this.e;
        }
        if (view != null) {
            androidx.core.view.q0.t0(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.e3
                @Override // java.lang.Runnable
                public final void run() {
                    i3.s2(view);
                }
            }, 1000L);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("k");
        try {
            TraceMachine.enterMethod(this.r, "k#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "k#onCreate", null);
        }
        super.onCreate(bundle);
        this.f = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.r, "k#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "k#onCreateView", null);
        }
        Context context = this.f;
        int i = nh0.e.V;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, nh0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.p = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
        p2(viewInflate);
        this.p.d(OTVendorListMode.GOOGLE, this.h);
        this.j = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.n.setSmoothScrollingEnabled(true);
        this.a.setText(this.p.c);
        this.b.setText(this.p.f);
        this.c.setText(this.j.g);
        this.e.setVisibility(0);
        this.m = false;
        this.k.setChecked(this.h.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
        this.o = com.onetrust.otpublishers.headless.UI.Helper.j.l(this.j.a());
        String strL = this.j.l();
        this.a.setTextColor(Color.parseColor(strL));
        this.b.setTextColor(Color.parseColor(strL));
        this.d.setBackgroundColor(Color.parseColor(this.j.a()));
        r2(strL, this.o);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.b, this.j.j.N);
        JSONObject jSONObject = this.h;
        if (jSONObject != null && !jSONObject.has("IS_EMPTY_OBJECT") && this.h.length() != 0) {
            TraceMachine.exitMethod();
            return viewInflate;
        }
        OTLogger.a("TV", 3, "vendorDetails is empty");
        viewInflate.findViewById(nh0.d.q7).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == nh0.d.R6) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.j.j.N;
                r2(hVar.j, hVar.i);
            } else {
                r2(this.j.l(), this.o);
            }
        }
        if (view.getId() == nh0.d.I7) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.b, this.j.j.N);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == nh0.d.R6 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.m = true;
            CheckBox checkBox = this.k;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() != nh0.d.I7 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            if (i == 4 && keyEvent.getAction() == 1) {
                this.i.a(24);
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
                this.i.a(24);
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 22) {
                return false;
            }
            this.i.a(22);
            return true;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.p;
        String str = eVar.d;
        String str2 = eVar.f;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.j;
        v0 v0Var = new v0();
        Bundle bundle = new Bundle();
        bundle.putString("OTTVQrCode", "QRCode");
        v0Var.setArguments(bundle);
        v0Var.b = str;
        v0Var.c = str2;
        v0Var.f = cVar;
        v0Var.d = cVar.j.N;
        v0Var.show(getChildFragmentManager(), "QRCode");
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
        AccessibilityManager accessibilityManager = (AccessibilityManager) t2.a(this.f, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        this.c.setLabelFor(this.k.getId());
        this.b.setAccessibilityDelegate(new w2(this));
        this.e.setAccessibilityDelegate(new c3(this));
    }

    public final void p2(View view) {
        TextView textView = (TextView) view.findViewById(nh0.d.z7);
        this.a = textView;
        this.q.add(textView);
        Button button = (Button) view.findViewById(nh0.d.I7);
        this.b = button;
        this.q.add(button);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(nh0.d.q7);
        this.d = relativeLayout;
        this.q.add(relativeLayout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(nh0.d.R6);
        this.e = linearLayout;
        this.q.add(linearLayout);
        TextView textView2 = (TextView) view.findViewById(nh0.d.k7);
        this.c = textView2;
        this.q.add(textView2);
        CheckBox checkBox = (CheckBox) view.findViewById(nh0.d.V6);
        this.k = checkBox;
        this.q.add(checkBox);
        ScrollView scrollView = (ScrollView) view.findViewById(nh0.d.n0);
        this.n = scrollView;
        this.q.add(scrollView);
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.f)) {
            Iterator<View> it = this.q.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(nh0.d.U5);
            }
            Iterator<View> it2 = this.q.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(nh0.d.X7);
            }
        }
        this.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.d3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.q2(compoundButton, z);
            }
        });
        this.e.setOnKeyListener(this);
        this.e.setOnFocusChangeListener(this);
        this.b.setOnKeyListener(this);
        this.b.setOnFocusChangeListener(this);
        view.findViewById(nh0.d.e4).setVisibility(8);
        view.findViewById(nh0.d.S6).setVisibility(8);
        view.findViewById(nh0.d.s7).setVisibility(8);
        view.findViewById(nh0.d.c1).setVisibility(8);
        this.b.setNextFocusDownId(nh0.d.I7);
        this.e.setNextFocusUpId(nh0.d.R6);
    }

    public final void q2(CompoundButton compoundButton, boolean z) {
        String strTrim = this.h.optString(DistributedTracing.NR_ID_ATTRIBUTE).trim();
        this.g.updateVendorConsent(OTVendorListMode.GOOGLE, strTrim, z);
        if (this.m) {
            com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(15);
            bVar.b = strTrim;
            bVar.c = z ? 1 : 0;
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.l;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
        this.i.getClass();
    }

    public final void r2(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.k);
        this.c.setTextColor(Color.parseColor(str));
        this.e.setBackgroundColor(Color.parseColor(str2));
    }
}
