package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnKeyListenerC0183k extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public Trace _nr_trace;
    public TextView a;
    public Button b;
    public TextView c;
    public RelativeLayout d;
    public LinearLayout e;
    public Context f;
    public OTPublishersHeadlessSDK g;
    public JSONObject h;
    public A0 i;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c j;
    public CheckBox k;
    public com.onetrust.otpublishers.headless.Internal.Event.a l;
    public ScrollView n;
    public String o;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.e p;
    public boolean m = true;
    public final ArrayList<View> q = new ArrayList<>();

    public static /* synthetic */ void b(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void a(View view) {
        TextView textView = (TextView) view.findViewById(R.id.vendor_name_tv);
        this.a = textView;
        this.q.add(textView);
        Button button = (Button) view.findViewById(R.id.vendors_privacy_notice_tv);
        this.b = button;
        this.q.add(button);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.vd_linearLyt_tv);
        this.d = relativeLayout;
        this.q.add(relativeLayout);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tv_vd_card_consent);
        this.e = linearLayout;
        this.q.add(linearLayout);
        TextView textView2 = (TextView) view.findViewById(R.id.vd_consent_label_tv);
        this.c = textView2;
        this.q.add(textView2);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.tv_vd_consent_cb);
        this.k = checkBox;
        this.q.add(checkBox);
        ScrollView scrollView = (ScrollView) view.findViewById(R.id.bg_main);
        this.n = scrollView;
        this.q.add(scrollView);
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.f)) {
            Iterator<View> it = this.q.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(R.id.tv_btn_vl_confirm);
            }
            Iterator<View> it2 = this.q.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(R.id.vl_focus_redirector);
            }
        }
        this.k.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
            }
        });
        this.e.setOnKeyListener(this);
        this.e.setOnFocusChangeListener(this);
        this.b.setOnKeyListener(this);
        this.b.setOnFocusChangeListener(this);
        view.findViewById(R.id.ot_vendors_privacy_li_notice_tv_layout).setVisibility(8);
        view.findViewById(R.id.tv_vd_card_li).setVisibility(8);
        view.findViewById(R.id.vd_purpose_rv).setVisibility(8);
        view.findViewById(R.id.cookie_duration_RL).setVisibility(8);
        this.b.setNextFocusDownId(R.id.vendors_privacy_notice_tv);
        this.e.setNextFocusUpId(R.id.tv_vd_card_consent);
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("k");
        try {
            TraceMachine.enterMethod(this._nr_trace, "k#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "k#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.f = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "k#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "k#onCreateView", (ArrayList) null);
        }
        Context context = this.f;
        int i = R.layout.ot_vendor_details_tv_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.p = com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a();
        a(viewInflate);
        this.p.a(OTVendorListMode.GOOGLE, this.h);
        this.j = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.n.setSmoothScrollingEnabled(true);
        this.a.setText(this.p.c);
        this.b.setText(this.p.f);
        this.c.setText(this.j.g);
        this.e.setVisibility(0);
        this.m = false;
        this.k.setChecked(this.h.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
        this.o = com.onetrust.otpublishers.headless.UI.Helper.i.b(this.j.a());
        String strC = this.j.c();
        this.a.setTextColor(Color.parseColor(strC));
        this.b.setTextColor(Color.parseColor(strC));
        this.d.setBackgroundColor(Color.parseColor(this.j.a()));
        a(strC, this.o);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.b, this.j.j.N);
        JSONObject jSONObject = this.h;
        if (jSONObject != null && !jSONObject.has("IS_EMPTY_OBJECT") && this.h.length() != 0) {
            TraceMachine.exitMethod();
            return viewInflate;
        }
        OTLogger.a("TV", 3, "vendorDetails is empty");
        viewInflate.findViewById(R.id.vd_linearLyt_tv).setVisibility(8);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_vd_card_consent) {
            if (z) {
                C0202c c0202c = this.j.j.N;
                a(c0202c.j, c0202c.i);
            } else {
                a(this.j.c(), this.o);
            }
        }
        if (view.getId() == R.id.vendors_privacy_notice_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.b, this.j.j.N);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (view.getId() == R.id.tv_vd_card_consent && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.m = true;
            CheckBox checkBox = this.k;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() != R.id.vendors_privacy_notice_tv || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            if (i == 4 && keyEvent.getAction() == 1) {
                this.i.a(24);
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
                this.i.a(24);
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 22) {
                return false;
            }
            this.i.a(22);
            return true;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.e eVar = this.p;
        String str = eVar.d;
        String str2 = eVar.f;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.j;
        K k = new K();
        Bundle bundle = new Bundle();
        bundle.putString("OTTVQrCode", "QRCode");
        k.setArguments(bundle);
        k.b = str;
        k.c = str2;
        k.f = cVar;
        k.d = cVar.j.N;
        k.show(getChildFragmentManager(), "QRCode");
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
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(this.f, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        this.c.setLabelFor(this.k.getId());
        this.b.setAccessibilityDelegate(new C0181i(this));
        this.e.setAccessibilityDelegate(new C0182j(this));
    }

    public final void a(CompoundButton compoundButton, boolean z) {
        String strTrim = this.h.optString("id").trim();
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

    public final void a() {
        final View view;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            view = this.e;
        } else {
            Button button = this.b;
            view = (button == null || com.onetrust.otpublishers.headless.Internal.d.d(button.getText().toString())) ? null : this.b;
        }
        if (view != null) {
            ViewCompat.setImportantForAccessibility(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0183k.b(view);
                }
            }, 1000L);
        }
    }

    public final void a(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(new int[][]{new int[]{android.R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.k);
        this.c.setTextColor(Color.parseColor(str));
        this.e.setBackgroundColor(Color.parseColor(str2));
    }
}
