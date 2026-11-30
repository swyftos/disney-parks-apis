package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class N extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
    public Trace _nr_trace;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RelativeLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public Context i;
    public JSONObject j;
    public CheckBox k;
    public CheckBox l;
    public CheckBox m;
    public U n;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c o;
    public String p;
    public String q;
    public com.onetrust.otpublishers.headless.Internal.Event.a r;
    public OTPublishersHeadlessSDK s;
    public final ArrayList<View> t = new ArrayList<>();

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.k);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.l);
        this.b.setTextColor(Color.parseColor(str));
        this.e.setTextColor(Color.parseColor(str));
        this.g.setBackgroundColor(Color.parseColor(str2));
    }

    public final void b(String str, String str2) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}, this.m);
        this.c.setTextColor(Color.parseColor(str));
        this.e.setTextColor(Color.parseColor(str));
        this.h.setBackgroundColor(Color.parseColor(str2));
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing(CoreConstants.Wrapper.Type.NONE);
        try {
            TraceMachine.enterMethod(this._nr_trace, "N#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "N#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.i = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "N#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "N#onCreateView", (ArrayList) null);
        }
        Context context = this.i;
        int i = com.onetrust.otpublishers.headless.R.layout.ot_sdk_details_tv_fragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, com.onetrust.otpublishers.headless.R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.sdk_linearLyt_tv);
        this.f = relativeLayout;
        this.t.add(relativeLayout);
        TextView textView = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.sdk_name_tv);
        this.a = textView;
        this.t.add(textView);
        this.t.add((NestedScrollView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.bg_main));
        TextView textView2 = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.tv_sdk_always_active);
        this.e = textView2;
        this.t.add(textView2);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent);
        this.g = linearLayout;
        this.t.add(linearLayout);
        TextView textView3 = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.sdk_consent_label_tv);
        this.b = textView3;
        this.t.add(textView3);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.tv_sdk_consent_cb);
        this.k = checkBox;
        this.t.add(checkBox);
        CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.tv_sdk_on_cb);
        this.l = checkBox2;
        this.t.add(checkBox2);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_off);
        this.h = linearLayout2;
        this.t.add(linearLayout2);
        TextView textView4 = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.sdk_off_label_tv);
        this.c = textView4;
        this.t.add(textView4);
        CheckBox checkBox3 = (CheckBox) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.sdk_off_cb);
        this.m = checkBox3;
        this.t.add(checkBox3);
        TextView textView5 = (TextView) viewInflate.findViewById(com.onetrust.otpublishers.headless.R.id.sdk_desc_tv);
        this.d = textView5;
        this.t.add(textView5);
        this.d.setOnKeyListener(this);
        this.g.setOnKeyListener(this);
        this.h.setOnKeyListener(this);
        this.g.setOnFocusChangeListener(this);
        this.h.setOnFocusChangeListener(this);
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.i)) {
            Iterator<View> it = this.t.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(com.onetrust.otpublishers.headless.R.id.tv_btn_sdk_confirm);
            }
            Iterator<View> it2 = this.t.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(com.onetrust.otpublishers.headless.R.id.sdk_list_focus_redirector);
            }
        }
        this.o = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        this.q = this.j.optString("SdkId");
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
        this.h.setVisibility(8);
        this.g.setVisibility(8);
        if (!this.j.has("IS_EMPTY_OBJECT")) {
            boolean zB = com.onetrust.otpublishers.headless.Internal.b.b(this.o.j.i);
            C0155e.a("setToggleVisibility: ", zB, 3, "TVSDKList");
            int consentStatusForSDKId = this.s.getConsentStatusForSDKId(this.q);
            OTLogger.a("TVSDKList", 3, "setToggleVisibility: status " + consentStatusForSDKId + ": sdkId " + this.q);
            boolean z = consentStatusForSDKId == 1;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
            boolean zA = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a(requireContext(), this.q);
            if (zB) {
                if (zA) {
                    this.g.setVisibility(8);
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
                    String str = cVar.j.J.e;
                    if (str == null) {
                        str = cVar.b;
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                        this.e.setVisibility(0);
                        this.e.setText(str);
                        this.e.setTextColor(Color.parseColor(this.o.c()));
                    }
                } else {
                    if (this.o.d()) {
                        this.l.setVisibility(8);
                        this.g.setVisibility(0);
                        TextView textView6 = this.b;
                        this.o.getClass();
                        textView6.setText(com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().p);
                    } else {
                        this.g.setVisibility(0);
                        this.h.setVisibility(0);
                        this.k.setVisibility(8);
                        this.b.setText(bVarB.b);
                        this.c.setText(bVarB.c);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(this.q)) {
                        OTLogger.a("TVSDKList", 3, "setSavedStatus: empty sdkId");
                    } else {
                        OTLogger.a("TVSDKList", 3, "setSavedStatus: SDK- " + this.q + ", status- " + z);
                        if (this.o.d()) {
                            this.k.setChecked(z);
                        } else if (z) {
                            this.l.setChecked(true);
                            this.m.setChecked(false);
                        } else {
                            this.m.setChecked(true);
                            this.l.setChecked(false);
                        }
                    }
                }
            }
        }
        if (this.j.has("IS_EMPTY_OBJECT")) {
            this.a.setText("");
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.n.b(requireContext(), this.a, this.j.optString("Name"));
        }
        String strOptString = this.j.optString("Description");
        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString) || NewRelicUtils.NULL_STRING.equalsIgnoreCase(strOptString)) {
            this.d.setVisibility(8);
            Context context2 = this.i;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(context2, "context");
            Object systemService = context2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if ((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) C0180h.a(context2, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                this.g.setNextFocusUpId(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent);
            }
            if (this.h.getVisibility() == 0) {
                this.g.setNextFocusDownId(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_off);
                this.h.setNextFocusDownId(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_off);
            } else {
                this.g.setNextFocusDownId(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent);
            }
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.n.b(requireContext(), this.d, strOptString);
            if (this.g.getVisibility() == 0) {
                this.d.setNextFocusUpId(com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent);
            } else {
                Context context3 = this.i;
                Intrinsics.checkNotNullParameter(context3, "context");
                Intrinsics.checkNotNullParameter(context3, "context");
                Object systemService2 = context3.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService2;
                if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) == null || ((UiModeManager) C0180h.a(context3, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                    this.d.setNextFocusUpId(com.onetrust.otpublishers.headless.R.id.sdk_desc_tv);
                }
            }
        }
        String strA = this.o.a();
        this.p = com.onetrust.otpublishers.headless.UI.Helper.i.b(strA);
        String strC = this.o.c();
        this.a.setTextColor(Color.parseColor(strC));
        this.d.setTextColor(Color.parseColor(strC));
        this.e.setTextColor(Color.parseColor(strC));
        this.f.setBackgroundColor(Color.parseColor(strA));
        a(strC, this.p);
        b(strC, this.p);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent) {
            if (z) {
                this.k.setImportantForAccessibility(1);
                this.l.setImportantForAccessibility(1);
                C0202c c0202c = this.o.j.N;
                a(c0202c.j, c0202c.i);
            } else {
                this.k.setImportantForAccessibility(2);
                this.l.setImportantForAccessibility(2);
                a(this.o.c(), this.p);
            }
        }
        if (view.getId() == com.onetrust.otpublishers.headless.R.id.tv_sdk_card_off) {
            if (!z) {
                this.m.setImportantForAccessibility(2);
                b(this.o.c(), this.p);
            } else {
                this.m.setImportantForAccessibility(1);
                C0202c c0202c2 = this.o.j.N;
                b(c0202c2.j, c0202c2.i);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.i)) {
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            U u = this.n;
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar = u.j;
            if (hVar != null) {
                hVar.notifyDataSetChanged();
            }
            u.getClass();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            U u2 = this.n;
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.h hVar2 = u2.j;
            if (hVar2 != null) {
                hVar2.notifyDataSetChanged();
            }
            u2.getClass();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.n.m.requestFocus();
            return true;
        }
        if (this.o.d()) {
            if (view.getId() == com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                boolean z = !this.k.isChecked();
                this.k.setChecked(z);
                a(z);
            }
        } else if (view.getId() == com.onetrust.otpublishers.headless.R.id.tv_sdk_card_consent && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            if (!this.l.isChecked()) {
                a(true);
                this.l.setChecked(true);
                this.m.setChecked(false);
            }
        } else if (view.getId() == com.onetrust.otpublishers.headless.R.id.tv_sdk_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && !this.m.isChecked()) {
            a(false);
            this.l.setChecked(false);
            this.m.setChecked(true);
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
        for (int size = this.t.size(); size > 0; size--) {
            View view2 = this.t.get(size - 1);
            if (view2.getVisibility() == 0 && view2.isFocusable()) {
                OTLogger.a("pcTvDownFocusLockedView", 3, "TVSDKListLocking the Focus to the last visible item " + size);
                OTLogger.a("pcTvDownFocusLockedView", 3, "TVSDKListLocking the Focus to the last visible item ".concat(view2.getClass().getName()));
                if (ViewOnKeyListenerC0199z.a(view2)) {
                    break;
                }
            }
        }
        ViewCompat.setAccessibilityHeading(this.a, true);
        this.g.setAccessibilityDelegate(new L(this));
        this.h.setAccessibilityDelegate(new M(this));
        Context context = this.i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            this.e.setFocusable(true);
            this.e.setFocusableInTouchMode(true);
            this.a.setFocusable(true);
            this.a.setFocusableInTouchMode(true);
            TextView textView = this.a;
            textView.setNextFocusUpId(textView.getId());
            this.a.setOnKeyListener(this);
        }
    }

    public final void a(boolean z) {
        this.s.updateSDKConsentStatus(this.q, z);
        String str = this.q;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(24);
        bVar.b = str;
        bVar.c = z ? 1 : 0;
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.r;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void a() {
        final View view;
        if (this.g.getVisibility() == 0) {
            view = this.g;
        } else if (com.onetrust.otpublishers.headless.Internal.d.d(this.d.getText().toString())) {
            view = null;
        } else {
            this.d.setFocusableInTouchMode(true);
            view = this.d;
        }
        if (view != null) {
            ViewCompat.setImportantForAccessibility(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.N$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    N.a(view);
                }
            }, 1000L);
        }
    }

    public static /* synthetic */ void a(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }
}
