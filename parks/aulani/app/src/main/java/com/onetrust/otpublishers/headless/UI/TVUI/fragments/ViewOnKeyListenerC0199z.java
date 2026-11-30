package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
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
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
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

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.TVUI.fragments.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ViewOnKeyListenerC0199z extends Fragment implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d, View.OnKeyListener, View.OnFocusChangeListener, TraceFieldInterface {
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
    public Trace _nr_trace;
    public TextView a;
    public final ArrayList<View> a0 = new ArrayList<>();
    public TextView b;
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
    public J v;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.d w;
    public View x;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c y;
    public LinearLayout z;

    public final void a(TextView textView, com.onetrust.otpublishers.headless.UI.UIProperty.C c) {
        textView.setText(c.e);
        textView.setTextColor(Color.parseColor(this.y.c()));
        textView.setVisibility(c.f);
    }

    public final void b(View view) {
        this.E = (LinearLayout) view.findViewById(R.id.tv_dsid_layout);
        this.j = (TextView) view.findViewById(R.id.tv_dsid_title);
        this.k = (TextView) view.findViewById(R.id.tv_dsid);
        this.l = (TextView) view.findViewById(R.id.tv_timestamp_title);
        this.m = (TextView) view.findViewById(R.id.tv_timestamp);
        this.n = (TextView) view.findViewById(R.id.tv_dsid_description);
        this.o = view.findViewById(R.id.tv_dsid_divider);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tv_grp_detail_lyt);
        this.t = linearLayout;
        this.a0.add(linearLayout);
        this.a0.add((RelativeLayout) view.findViewById(R.id.ot_tv_pc_detail_parent_lyt));
        TextView textView = (TextView) view.findViewById(R.id.tv_category_title);
        this.a = textView;
        this.a0.add(textView);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_vendor_count);
        this.Z = textView2;
        this.a0.add(textView2);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.tv_partners_layout);
        this.F = linearLayout2;
        this.a0.add(linearLayout2);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_vl_desc);
        this.r = textView3;
        this.a0.add(textView3);
        Button button = (Button) view.findViewById(R.id.tv_btn_iab_vendor);
        this.p = button;
        this.a0.add(button);
        ImageView imageView = (ImageView) view.findViewById(R.id.ot_iab_vendor_arrow_right);
        this.K = imageView;
        this.a0.add(imageView);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.ot_google_vendor_layout);
        this.J = linearLayout3;
        this.a0.add(linearLayout3);
        Button button2 = (Button) view.findViewById(R.id.tv_btn_google_vendor);
        this.q = button2;
        this.a0.add(button2);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.tv_btn_google_vendor_arrow);
        this.L = imageView2;
        this.a0.add(imageView2);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.tv_sg_card_on);
        this.z = linearLayout4;
        this.a0.add(linearLayout4);
        TextView textView4 = (TextView) view.findViewById(R.id.group_status_on_tv);
        this.d = textView4;
        this.a0.add(textView4);
        TextView textView5 = (TextView) view.findViewById(R.id.always_active_status_iab);
        this.P = textView5;
        this.a0.add(textView5);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.tv_consent_cb);
        this.Q = checkBox;
        this.a0.add(checkBox);
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.tv_consent_on_cb);
        this.S = checkBox2;
        this.a0.add(checkBox2);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.tv_sg_card_off);
        this.A = linearLayout5;
        this.a0.add(linearLayout5);
        TextView textView6 = (TextView) view.findViewById(R.id.group_status_off_tv);
        this.e = textView6;
        this.a0.add(textView6);
        CheckBox checkBox3 = (CheckBox) view.findViewById(R.id.tv_li_cb);
        this.R = checkBox3;
        this.a0.add(checkBox3);
        CheckBox checkBox4 = (CheckBox) view.findViewById(R.id.tv_consent_off_cb);
        this.T = checkBox4;
        this.a0.add(checkBox4);
        TextView textView7 = (TextView) view.findViewById(R.id.tv_category_desc);
        this.b = textView7;
        this.a0.add(textView7);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.tv_qr_code);
        this.W = linearLayout6;
        this.a0.add(linearLayout6);
        View viewFindViewById = view.findViewById(R.id.ot_qr_code_tv_div);
        this.Y = viewFindViewById;
        this.a0.add(viewFindViewById);
        TextView textView8 = (TextView) view.findViewById(R.id.tv_qr_code_text);
        this.X = textView8;
        this.a0.add(textView8);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.qrcode_img_tv);
        this.V = imageView3;
        this.a0.add(imageView3);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(R.id.card_list_of_partners);
        this.B = linearLayout7;
        this.a0.add(linearLayout7);
        Button button3 = (Button) view.findViewById(R.id.list_of_partners_tv);
        this.G = button3;
        this.a0.add(button3);
        ImageView imageView4 = (ImageView) view.findViewById(R.id.ot_list_of_partners_arrow);
        this.M = imageView4;
        this.a0.add(imageView4);
        LinearLayout linearLayout8 = (LinearLayout) view.findViewById(R.id.card_list_of_policy_link);
        this.C = linearLayout8;
        this.a0.add(linearLayout8);
        Button button4 = (Button) view.findViewById(R.id.list_of_policy_link_tv);
        this.H = button4;
        this.a0.add(button4);
        ImageView imageView5 = (ImageView) view.findViewById(R.id.ot_list_of_policy_arrow);
        this.N = imageView5;
        this.a0.add(imageView5);
        LinearLayout linearLayout9 = (LinearLayout) view.findViewById(R.id.card_list_of_sdks);
        this.D = linearLayout9;
        this.a0.add(linearLayout9);
        Button button5 = (Button) view.findViewById(R.id.list_of_sdks_tv);
        this.I = button5;
        this.a0.add(button5);
        ImageView imageView6 = (ImageView) view.findViewById(R.id.ot_sdk_list_arrow);
        this.O = imageView6;
        this.a0.add(imageView6);
        View viewFindViewById2 = view.findViewById(R.id.ot_grp_dtl_sg_div);
        this.x = viewFindViewById2;
        this.a0.add(viewFindViewById2);
        TextView textView9 = (TextView) view.findViewById(R.id.subgroup_list_title);
        this.c = textView9;
        this.a0.add(textView9);
        View view2 = (RecyclerView) view.findViewById(R.id.tv_subgroup_list);
        this.f = view2;
        this.a0.add(view2);
        TextView textView10 = (TextView) view.findViewById(R.id.ot_iab_legal_desc_tv);
        this.h = textView10;
        this.a0.add(textView10);
        this.f.setHasFixedSize(true);
        this.f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.R.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.z$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.a(compoundButton, z);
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
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.g)) {
            Iterator<View> it = this.a0.iterator();
            while (it.hasNext()) {
                it.next().setNextFocusRightId(R.id.tv_btn_confirm);
            }
            Iterator<View> it2 = this.a0.iterator();
            while (it2.hasNext()) {
                it2.next().setNextFocusLeftId(R.id.pc_focus_redirector);
            }
            this.E.setNextFocusRightId(R.id.tv_btn_confirm);
            this.E.setNextFocusLeftId(R.id.pc_focus_redirector);
            this.j.setNextFocusRightId(R.id.tv_btn_confirm);
            this.j.setNextFocusLeftId(R.id.pc_focus_redirector);
            this.k.setNextFocusRightId(R.id.tv_btn_confirm);
            this.k.setNextFocusLeftId(R.id.pc_focus_redirector);
            this.l.setNextFocusRightId(R.id.tv_btn_confirm);
            this.l.setNextFocusLeftId(R.id.pc_focus_redirector);
            this.m.setNextFocusRightId(R.id.tv_btn_confirm);
            this.m.setNextFocusLeftId(R.id.pc_focus_redirector);
            this.o.setNextFocusRightId(R.id.tv_btn_confirm);
            this.o.setNextFocusLeftId(R.id.pc_focus_redirector);
            this.n.setNextFocusRightId(R.id.tv_btn_confirm);
            this.n.setNextFocusLeftId(R.id.pc_focus_redirector);
        }
    }

    public final void c() {
        ArrayList arrayList = new ArrayList();
        if (!com.onetrust.otpublishers.headless.Internal.a.a(this.s.optJSONArray("FirstPartyCookies"))) {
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
        A a = this.v.c;
        a.i = 6;
        a.b(1);
        com.onetrust.otpublishers.headless.UI.Helper.n nVar = a.h;
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(25);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = a.f;
        nVar.getClass();
        com.onetrust.otpublishers.headless.UI.Helper.n.a(bVar, aVar);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = a.f;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = a.e;
        U u = new U();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        u.setArguments(bundle);
        u.b = a;
        u.i = arrayList;
        u.w = oTPublishersHeadlessSDK;
        u.x = aVar2;
        u.show(a.getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    public final void d() {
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
        A a = this.v.c;
        a.i = 4;
        a.b(1);
        a.a(map, true, false);
    }

    public final void e() {
        if (this.s.optBoolean("IS_PARTNERS_LINK")) {
            Context context = this.g;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if ((accessibilityManager.isEnabled() ? accessibilityManager : null) == null || ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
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
            if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) == null || ((UiModeManager) C0180h.a(context2, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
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
            if ((accessibilityManager3.isEnabled() ? accessibilityManager3 : null) == null || ((UiModeManager) C0180h.a(context3, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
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
            if ((accessibilityManager4.isEnabled() ? accessibilityManager4 : null) == null || ((UiModeManager) C0180h.a(context4, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                TextView textView = this.b;
                textView.setNextFocusUpId(textView.getId());
            }
            this.b.requestFocus();
        }
    }

    public final void f() {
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
            ViewCompat.setImportantForAccessibility(view, 1);
            view.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.z$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnKeyListenerC0199z.c(view);
                }
            }, 1000L);
        }
    }

    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("z");
        try {
            TraceMachine.enterMethod(this._nr_trace, "z#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "z#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.g = getContext();
        TraceMachine.exitMethod();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "z#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "z#onCreateView", (ArrayList) null);
        }
        Context context = this.g;
        int i = R.layout.ot_pc_groupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        b(viewInflate);
        b();
        com.onetrust.otpublishers.headless.UI.Helper.c cVar = this.y.q;
        if (cVar.o == 8 && cVar.s == 8 && cVar.t == 8) {
            this.a.setNextFocusUpId(R.id.tv_category_title);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == R.id.tv_sg_card_on) {
            if (z) {
                this.S.setImportantForAccessibility(1);
                this.Q.setImportantForAccessibility(1);
                C0202c c0202c = this.y.j.N;
                a(c0202c.j, c0202c.i);
            } else {
                this.S.setImportantForAccessibility(2);
                this.Q.setImportantForAccessibility(2);
                a(this.y.c(), this.U);
            }
        }
        if (view.getId() == R.id.tv_sg_card_off) {
            if (z) {
                this.T.setImportantForAccessibility(1);
                this.R.setImportantForAccessibility(1);
                C0202c c0202c2 = this.y.j.N;
                b(c0202c2.j, c0202c2.i);
            } else {
                this.T.setImportantForAccessibility(2);
                this.R.setImportantForAccessibility(2);
                b(this.y.c(), this.U);
            }
        }
        if (view.getId() == R.id.list_of_partners_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.G, this.y.j.N);
        }
        if (view.getId() == R.id.list_of_policy_link_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.H, this.y.j.N);
        }
        if (view.getId() == R.id.list_of_sdks_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.I, this.y.j.N);
        }
        if (view.getId() == R.id.tv_btn_google_vendor) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.q, this.y.j.N);
        }
        if (view.getId() == R.id.tv_btn_iab_vendor) {
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, this.p, this.y.j.N);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.g)) {
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 22) {
            this.v.c(22);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.v.c(24);
            return true;
        }
        if (this.y.d()) {
            if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                boolean z = !this.Q.isChecked();
                this.Q.setChecked(z);
                c(z);
                ViewCompat.setAccessibilityDelegate(this.d, new C0187m(z));
            } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                CheckBox checkBox = this.R;
                checkBox.setChecked(!checkBox.isChecked());
                ViewCompat.setAccessibilityDelegate(this.e, new C0188n(this));
            }
            this.d.sendAccessibilityEvent(2048);
        } else {
            if (view.getId() == R.id.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                if (!this.S.isChecked()) {
                    c(true);
                    this.S.setChecked(true);
                    this.T.setChecked(false);
                }
            } else if (view.getId() == R.id.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21 && !this.T.isChecked()) {
                c(false);
                this.S.setChecked(false);
                this.T.setChecked(true);
            }
            ViewCompat.setAccessibilityDelegate(this.d, new C0189o(this));
            ViewCompat.setAccessibilityDelegate(this.e, new C0190p(this));
            this.d.sendAccessibilityEvent(2048);
        }
        if (view.getId() == R.id.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            d();
        }
        if (view.getId() == R.id.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                ViewOnFocusChangeListenerC0186l viewOnFocusChangeListenerC0186l = new ViewOnFocusChangeListenerC0186l();
                JSONObject jSONObject = this.s;
                boolean z2 = viewOnFocusChangeListenerC0186l.e != null;
                viewOnFocusChangeListenerC0186l.e = jSONObject;
                if (z2) {
                    viewOnFocusChangeListenerC0186l.b();
                }
                viewOnFocusChangeListenerC0186l.show(childFragmentManager, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
            }
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            this.v.c(24);
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.v.c(24);
            return true;
        }
        if (view.getId() == R.id.ot_iab_legal_desc_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.v.c(24);
        }
        if (view.getId() == R.id.tv_category_desc && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.v.c(24);
            return true;
        }
        if (view.getId() == R.id.tv_category_title && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 24) {
            this.v.c(24);
        }
        if (view.getId() == R.id.tv_btn_google_vendor && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.v.c(18);
        }
        if (view.getId() == R.id.tv_btn_iab_vendor && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            this.v.c(17);
        }
        if (view.getId() == R.id.list_of_sdks_tv && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
            c();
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
                if (a(view2)) {
                    break;
                }
            }
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(this.g, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return;
        }
        ViewCompat.setAccessibilityHeading(this.a, true);
        ViewCompat.setAccessibilityHeading(this.c, true);
        ViewCompat.setAccessibilityHeading(this.j, true);
        ViewCompat.setAccessibilityHeading(this.l, true);
        ViewCompat.setAccessibilityDelegate(this.d, new C0191q(this));
        this.H.setAccessibilityDelegate(new r(this));
        if (this.A.getVisibility() == 0) {
            ViewCompat.setAccessibilityDelegate(this.e, new C0192s(this));
        }
        this.G.setAccessibilityDelegate(new C0193t(this));
        this.I.setAccessibilityDelegate(new C0194u(this));
        this.p.setAccessibilityDelegate(new C0195v(this));
        this.q.setAccessibilityDelegate(new C0196w(this));
        this.z.setAccessibilityDelegate(new C0197x(this));
        this.A.setAccessibilityDelegate(new C0198y(this));
        Context context = this.g;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager2 = (AccessibilityManager) systemService;
        if ((accessibilityManager2.isEnabled() ? accessibilityManager2 : null) != null && ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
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

    public static boolean a(View view) {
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

    public final void a(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.Q);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.S);
        this.P.setTextColor(Color.parseColor(str));
        this.d.setTextColor(Color.parseColor(str));
        this.z.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.d, str);
    }

    public final void c(boolean z) {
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
            new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a(this.i, strOptString, z);
        }
        if (this.s.has("SubGroups") && com.onetrust.otpublishers.headless.Internal.d.d(this.s.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            JSONObject jSONObject = this.s;
            for (int i = 0; i < jSONObject.getJSONArray("SubGroups").length(); i++) {
                try {
                    String strOptString2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i).optString("CustomGroupId");
                    oTPublishersHeadlessSDK.updatePurposeConsent(strOptString2, z);
                    if (!this.s.optBoolean("IsIabPurpose")) {
                        new com.onetrust.otpublishers.headless.Internal.Helper.K(requireContext()).a(this.i, strOptString2, z);
                    }
                } catch (Exception e) {
                    C0160j.a(e, new StringBuilder("error while updating subgroup status on TV, err : "), 6, "OneTrust");
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar = this.w;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0408  */
    /* JADX WARN: Code duplicated, block: B:102:0x0416  */
    /* JADX WARN: Code duplicated, block: B:105:0x0425 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0427  */
    /* JADX WARN: Code duplicated, block: B:107:0x042f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0442  */
    /* JADX WARN: Code duplicated, block: B:113:0x0459  */
    /* JADX WARN: Code duplicated, block: B:115:0x0468  */
    /* JADX WARN: Code duplicated, block: B:116:0x046a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0471  */
    /* JADX WARN: Code duplicated, block: B:11:0x007c A[Catch: JSONException -> 0x01c1, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0477  */
    /* JADX WARN: Code duplicated, block: B:123:0x0488  */
    /* JADX WARN: Code duplicated, block: B:126:0x049f  */
    /* JADX WARN: Code duplicated, block: B:130:0x04b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x04b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:134:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:138:0x04da  */
    /* JADX WARN: Code duplicated, block: B:140:0x0508  */
    /* JADX WARN: Code duplicated, block: B:142:0x0512  */
    /* JADX WARN: Code duplicated, block: B:144:0x053b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0547  */
    /* JADX WARN: Code duplicated, block: B:147:0x0549  */
    /* JADX WARN: Code duplicated, block: B:150:0x055a  */
    /* JADX WARN: Code duplicated, block: B:151:0x055c  */
    /* JADX WARN: Code duplicated, block: B:155:0x058c  */
    /* JADX WARN: Code duplicated, block: B:156:0x058e  */
    /* JADX WARN: Code duplicated, block: B:158:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:160:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:161:0x0623  */
    /* JADX WARN: Code duplicated, block: B:172:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:174:0x06da  */
    /* JADX WARN: Code duplicated, block: B:175:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:177:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:178:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:181:0x071a  */
    /* JADX WARN: Code duplicated, block: B:183:0x071d  */
    /* JADX WARN: Code duplicated, block: B:188:0x073b  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x074c  */
    /* JADX WARN: Code duplicated, block: B:192:0x074e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0767  */
    /* JADX WARN: Code duplicated, block: B:201:0x077c  */
    /* JADX WARN: Code duplicated, block: B:204:0x078e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0796  */
    /* JADX WARN: Code duplicated, block: B:208:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:214:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:215:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5 A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0823  */
    /* JADX WARN: Code duplicated, block: B:224:0x0837  */
    /* JADX WARN: Code duplicated, block: B:226:0x083c  */
    /* JADX WARN: Code duplicated, block: B:227:0x083e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0843  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:232:0x0854  */
    /* JADX WARN: Code duplicated, block: B:233:0x0856  */
    /* JADX WARN: Code duplicated, block: B:243:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c3 A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00cb A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6 A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0103  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116 A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0130 A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    /* JADX WARN: Code duplicated, block: B:56:0x0187 A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x019e A[Catch: JSONException -> 0x01c1, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b9 A[Catch: JSONException -> 0x01c1, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01c1, blocks: (B:3:0x002f, B:6:0x003f, B:8:0x004a, B:10:0x005e, B:24:0x00b4, B:27:0x00c3, B:29:0x00d2, B:31:0x00e6, B:44:0x0139, B:50:0x0146, B:57:0x018c, B:59:0x019e, B:60:0x01b9, B:56:0x0187, B:55:0x016e, B:33:0x0105, B:37:0x010e, B:41:0x011c, B:43:0x0130, B:40:0x0116, B:28:0x00cb, B:7:0x0045, B:11:0x007c, B:15:0x0083, B:19:0x0091, B:21:0x00a5, B:18:0x008b, B:52:0x0167), top: B:242:0x002f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0229  */
    /* JADX WARN: Code duplicated, block: B:74:0x0282  */
    /* JADX WARN: Code duplicated, block: B:75:0x0290  */
    /* JADX WARN: Code duplicated, block: B:78:0x031a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0326  */
    /* JADX WARN: Code duplicated, block: B:82:0x033d  */
    /* JADX WARN: Code duplicated, block: B:85:0x036f  */
    /* JADX WARN: Code duplicated, block: B:88:0x03b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:90:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:93:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:94:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:96:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:97:0x03f6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v47, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r2v35, types: [android.widget.CheckBox, android.widget.CompoundButton] */
    public final void b() {
        String strReplace;
        int i;
        Object hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar;
        String str;
        AccessibilityManager accessibilityManager;
        JSONObject jSONObject;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean zOptBoolean;
        int i6;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar;
        String str2;
        int purposeLegitInterestLocal;
        int i7;
        int i8;
        int purposeConsentLocal;
        ?? r14;
        boolean z;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2;
        String str3;
        String str4;
        Context context;
        SharedPreferences sharedPreferences;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z3;
        SharedPreferences sharedPreferences2;
        boolean z4;
        int i9;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        ?? r11;
        int i10;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        SharedPreferences sharedPreferences3;
        boolean z6;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        String string;
        JSONObject jSONObject3;
        String strA;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        this.y = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.a, com.onetrust.otpublishers.headless.UI.Helper.i.a(this.s));
        try {
            Context context2 = this.g;
            SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z7 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z7) {
                if (z7) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string2);
                    z5 = true;
                    hVar2 = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z5 = true;
                    } else {
                        z5 = false;
                        hVar2 = null;
                    }
                    aVar2 = null;
                }
                sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z6) {
                    if (z6) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar3 = hVar2;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string3);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                        if (z5) {
                            sharedPreferences4 = hVar3;
                        }
                    } else if (z5) {
                        sharedPreferences4 = hVar3;
                    }
                    string = sharedPreferences4.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                    OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        jSONObject3 = new JSONObject(string);
                    } else {
                        jSONObject3 = new JSONObject();
                    }
                    JSONObject jSONObject4 = this.s;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar3 = this.y;
                    strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, jSONObject3, jSONObject4, cVar3.f, cVar3.e);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                        this.Z.setVisibility(0);
                        this.Z.setText(strA);
                        this.Z.setTextColor(Color.parseColor(this.y.c()));
                    } else {
                        this.Z.setVisibility(8);
                    }
                } else {
                    z5 = z5;
                }
                hVar3 = hVar2;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z5) {
                        sharedPreferences4 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar3;
                }
                string = sharedPreferences4.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject3 = new JSONObject(string);
                } else {
                    jSONObject3 = new JSONObject();
                }
                JSONObject jSONObject5 = this.s;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar4 = this.y;
                strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, jSONObject3, jSONObject5, cVar4.f, cVar4.e);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                    this.Z.setVisibility(0);
                    this.Z.setText(strA);
                    this.Z.setTextColor(Color.parseColor(this.y.c()));
                } else {
                    this.Z.setVisibility(8);
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    try {
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } catch (JSONException e) {
                        e = e;
                        C0159i.a(e, new StringBuilder("json exception on vendor count calculation"), 6, "OneTrust");
                        this.d.setText(bVarB.b);
                        this.e.setText(bVarB.c);
                        TextView textView = this.h;
                        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar5 = this.y;
                        JSONObject jSONObject6 = this.s;
                        cVar5.getClass();
                        strReplace = new SpannableStringBuilder(Html.fromHtml(jSONObject6.optString("DescriptionLegal"), null, new com.onetrust.otpublishers.headless.UI.Helper.n.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", "");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(strReplace)) {
                            i = 8;
                        } else {
                            i = 8;
                        }
                        textView.setVisibility(i);
                        hVar = null;
                        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.h, new SpannableStringBuilder(Html.fromHtml(this.s.optString("DescriptionLegal"), null, new com.onetrust.otpublishers.headless.UI.Helper.n.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", ""));
                        this.G.setText(this.y.j.T.a.e);
                        this.H.setText(this.y.o);
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.a(this.s))) {
                            com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.b, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.a(this.s));
                        } else {
                            this.b.setVisibility(8);
                        }
                        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar6 = this.y;
                        this.U = com.onetrust.otpublishers.headless.UI.Helper.i.b(cVar6.a());
                        String strC = cVar6.c();
                        this.b.setTextColor(Color.parseColor(strC));
                        this.a.setTextColor(Color.parseColor(strC));
                        this.t.setBackgroundColor(Color.parseColor(cVar6.a()));
                        this.x.setBackgroundColor(Color.parseColor(strC));
                        this.c.setTextColor(Color.parseColor(strC));
                        this.h.setTextColor(Color.parseColor(strC));
                        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.G, cVar6.j.N);
                        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.H, cVar6.j.N);
                        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.I, cVar6.j.N);
                        a(strC, this.U);
                        b(strC, this.U);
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
                            TextView textView2 = this.r;
                            str4 = this.y.m;
                            if (str4 == null) {
                                str4 = "";
                            }
                            com.onetrust.otpublishers.headless.UI.Helper.n.b(context3, textView2, str4);
                            this.r.setTextColor(Color.parseColor(this.y.c()));
                            this.K.getDrawable().setTint(Color.parseColor(this.y.c()));
                            this.L.getDrawable().setTint(Color.parseColor(this.y.c()));
                            context = getContext();
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (!z2) {
                                if (z2) {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string4 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string4);
                                } else {
                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        aVar = null;
                                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    } else {
                                        aVar = null;
                                        z3 = false;
                                    }
                                }
                                z3 = true;
                            } else {
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    aVar = null;
                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z3 = true;
                                } else {
                                    aVar = null;
                                    z3 = false;
                                }
                            }
                            sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (z4) {
                                if (z4) {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string5 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sbA = C0152b.a("activeprofileId = ", string5, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strD2 = dVar2.d(string5);
                                    if (strD2 == null) {
                                        strD2 = dVar2.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA, strD2, context, 0));
                                } else {
                                    i9 = 0;
                                }
                                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                    if (z3) {
                                        r11 = hVar;
                                    } else {
                                        r11 = sharedPreferences;
                                    }
                                } else if (z3) {
                                    r11 = hVar;
                                } else {
                                    r11 = sharedPreferences;
                                }
                                if (r11.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                                    this.q.setVisibility(0);
                                    this.J.setVisibility(0);
                                    this.q.setText(this.y.l);
                                    i10 = 8;
                                } else {
                                    i10 = 8;
                                    this.q.setVisibility(8);
                                    this.J.setVisibility(8);
                                }
                                this.C.setVisibility(i10);
                                this.D.setVisibility(i10);
                                com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.p);
                                com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.q);
                            } else {
                                z3 = z3;
                                i9 = 0;
                            }
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i9);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i9);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strD = dVar.d(string6);
                                if (strD == null) {
                                    strD = dVar.d();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb, strD, context, 0));
                            }
                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                if (z3) {
                                    r11 = hVar;
                                } else {
                                    r11 = sharedPreferences;
                                }
                            } else if (z3) {
                                r11 = hVar;
                            } else {
                                r11 = sharedPreferences;
                            }
                            if (r11.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                                this.q.setVisibility(0);
                                this.J.setVisibility(0);
                                this.q.setText(this.y.l);
                                i10 = 8;
                            } else {
                                i10 = 8;
                                this.q.setVisibility(8);
                                this.J.setVisibility(8);
                            }
                            this.C.setVisibility(i10);
                            this.D.setVisibility(i10);
                            com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.p);
                            com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.q);
                        } else if (!this.s.optBoolean("isAlertNotice")) {
                            this.E.setVisibility(8);
                            this.z.setVisibility(this.y.c(this.s));
                            this.A.setVisibility(this.y.c(this.s));
                            if (this.s.optBoolean("IsIabPurpose")) {
                                LinearLayout linearLayout = this.z;
                                if (this.s.optBoolean("HasConsentOptOut")) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                                linearLayout.setVisibility(i3);
                                LinearLayout linearLayout2 = this.A;
                                if (this.s.optBoolean("HasLegIntOptOut")) {
                                    i4 = 0;
                                } else {
                                    i4 = 8;
                                }
                                linearLayout2.setVisibility(i4);
                            }
                            this.D.setVisibility(this.y.b(this.s));
                            this.I.setText(this.y.j.U.a.e);
                            TextView textView3 = this.Z;
                            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar7 = this.y;
                            jSONObject = this.s;
                            cVar7.getClass();
                            if (jSONObject.optBoolean("IsIabPurpose")) {
                                i2 = 0;
                            } else {
                                i2 = 8;
                            }
                            textView3.setVisibility(i2);
                            this.M.getDrawable().setTint(Color.parseColor(this.y.c()));
                            this.O.getDrawable().setTint(Color.parseColor(this.y.c()));
                            this.N.getDrawable().setTint(Color.parseColor(this.y.c()));
                        } else {
                            this.z.setVisibility(8);
                            this.A.setVisibility(8);
                            this.Z.setVisibility(8);
                            this.D.setVisibility(8);
                            uVar = this.y.j;
                            if (Boolean.parseBoolean(uVar.X)) {
                                a(this.j, uVar.B);
                                a(this.k, uVar.C);
                                a(this.l, uVar.D);
                                a(this.m, uVar.E);
                                a(this.n, uVar.G);
                                this.o.setBackgroundColor(Color.parseColor(this.y.c()));
                            } else {
                                this.E.setVisibility(8);
                            }
                            com.onetrust.otpublishers.headless.UI.UIProperty.l lVar = this.y.j.S;
                            str = lVar.b;
                            com.onetrust.otpublishers.headless.UI.UIProperty.C c = lVar.a;
                            String str5 = c.e;
                            boolean zEqualsIgnoreCase = String.valueOf(true).equalsIgnoreCase(c.d);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                this.W.setVisibility(8);
                                if (this.y.j.L.f() == 0) {
                                    this.b.setNextFocusDownId(R.id.tv_btn_accept_pc);
                                } else if (this.y.j.M.f() == 0) {
                                    this.b.setNextFocusDownId(R.id.tv_btn_reject_pc);
                                } else {
                                    this.b.setNextFocusDownId(R.id.tv_btn_confirm);
                                }
                                Context context4 = this.g;
                                Intrinsics.checkNotNullParameter(context4, "context");
                                Intrinsics.checkNotNullParameter(context4, "context");
                                Object systemService = context4.getSystemService("accessibility");
                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                                accessibilityManager = (AccessibilityManager) systemService;
                                if ((accessibilityManager.isEnabled() ? accessibilityManager : null) != null) {
                                    this.b.setNextFocusUpId(R.id.tv_category_desc);
                                } else {
                                    this.b.setNextFocusUpId(R.id.tv_category_desc);
                                }
                            } else {
                                this.W.setVisibility(8);
                                if (this.y.j.L.f() == 0) {
                                    this.b.setNextFocusDownId(R.id.tv_btn_accept_pc);
                                } else if (this.y.j.M.f() == 0) {
                                    this.b.setNextFocusDownId(R.id.tv_btn_reject_pc);
                                } else {
                                    this.b.setNextFocusDownId(R.id.tv_btn_confirm);
                                }
                                Context context5 = this.g;
                                Intrinsics.checkNotNullParameter(context5, "context");
                                Intrinsics.checkNotNullParameter(context5, "context");
                                Object systemService2 = context5.getSystemService("accessibility");
                                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                                accessibilityManager = (AccessibilityManager) systemService2;
                                if ((accessibilityManager.isEnabled() ? accessibilityManager : null) != null) {
                                    this.b.setNextFocusUpId(R.id.tv_category_desc);
                                } else {
                                    this.b.setNextFocusUpId(R.id.tv_category_desc);
                                }
                            }
                        }
                        LinearLayout linearLayout3 = this.B;
                        if (this.s.optBoolean("IsIabPurpose")) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        linearLayout3.setVisibility(i5);
                        LinearLayout linearLayout4 = this.C;
                        zOptBoolean = this.s.optBoolean("IsIabPurpose");
                        JSONObject jSONObject7 = this.s;
                        if (zOptBoolean) {
                            i6 = 8;
                        } else {
                            i6 = 8;
                        }
                        linearLayout4.setVisibility(i6);
                        if (this.s.optString("Status").contains("always")) {
                            this.z.setVisibility(8);
                            cVar2 = this.y;
                            str3 = cVar2.j.J.e;
                            if (str3 == null) {
                                str3 = cVar2.b;
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                                this.P.setVisibility(0);
                                this.P.setText(str3);
                                this.P.setTextColor(Color.parseColor(this.y.c()));
                                this.P.setFocusableInTouchMode(true);
                                this.P.setFocusable(true);
                                this.P.setImportantForAccessibility(1);
                            }
                        } else if (this.y.d()) {
                            OTLogger.a("TVPCDetail", 3, "Showing Consent Toggle UI");
                            this.S.setVisibility(8);
                            this.T.setVisibility(8);
                            TextView textView4 = this.d;
                            cVar = this.y;
                            if (!this.s.optBoolean("IsIabPurpose")) {
                                cVar.getClass();
                                str2 = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().p;
                            } else {
                                str2 = cVar.g;
                            }
                            textView4.setText(str2);
                            this.e.setText(this.y.h);
                            purposeLegitInterestLocal = this.i.getPurposeLegitInterestLocal(this.s.optString("CustomGroupId"));
                            if (this.y.i) {
                                i7 = 8;
                            } else {
                                i7 = 8;
                            }
                            this.A.setVisibility(i7);
                            this.R.setVisibility(i7);
                            this.Q.setVisibility(0);
                            if (i7 == 0) {
                                CheckBox checkBox = this.R;
                                i8 = 1;
                                if (purposeLegitInterestLocal == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                checkBox.setChecked(z);
                            } else {
                                i8 = 1;
                            }
                            purposeConsentLocal = this.i.getPurposeConsentLocal(this.s.optString("CustomGroupId"));
                            ?? r2 = this.Q;
                            if (purposeConsentLocal == i8) {
                                r14 = i8;
                            } else {
                                r14 = 0;
                            }
                            r2.setChecked(r14);
                        }
                        this.c.setVisibility(8);
                        jSONObject2 = this.s;
                        if (!jSONObject2.has("SubGroups")) {
                        }
                        this.x.setVisibility(8);
                        this.f.setVisibility(8);
                    }
                } else {
                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar5.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z5 = true;
                } else {
                    z5 = false;
                    hVar2 = null;
                }
                aVar2 = null;
                sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z6 = com.onetrust.otpublishers.headless.cmp.g.a;
                if (z6) {
                    if (z6) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string7 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                        hVar3 = hVar2;
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string7);
                    }
                    if (!com.onetrust.otpublishers.headless.cmp.g.a && z5) {
                        sharedPreferences4 = aVar2;
                    } else if (z5) {
                        sharedPreferences4 = hVar3;
                    }
                    string = sharedPreferences4.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                    OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                        try {
                            jSONObject3 = new JSONObject(string);
                        } catch (JSONException e2) {
                            OTLogger.a("OTSPUtils", 6, "Error on getting vendor count for categories : " + e2.getMessage());
                            jSONObject3 = new JSONObject();
                        }
                    } else {
                        jSONObject3 = new JSONObject();
                    }
                    JSONObject jSONObject8 = this.s;
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar8 = this.y;
                    strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, jSONObject3, jSONObject8, cVar8.f, cVar8.e);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                        this.Z.setVisibility(0);
                        this.Z.setText(strA);
                        this.Z.setTextColor(Color.parseColor(this.y.c()));
                    } else {
                        this.Z.setVisibility(8);
                    }
                } else {
                    z5 = z5;
                }
                hVar3 = hVar2;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    try {
                        eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } catch (JSONException e3) {
                        e = e3;
                        C0159i.a(e, new StringBuilder("json exception on vendor count calculation"), 6, "OneTrust");
                    }
                } else {
                    eVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                    if (z5) {
                        sharedPreferences4 = hVar3;
                    }
                } else if (z5) {
                    sharedPreferences4 = hVar3;
                }
                string = sharedPreferences4.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
                OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject3 = new JSONObject(string);
                } else {
                    jSONObject3 = new JSONObject();
                }
                JSONObject jSONObject9 = this.s;
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar9 = this.y;
                strA = com.onetrust.otpublishers.headless.UI.Helper.n.a(context2, jSONObject3, jSONObject9, cVar9.f, cVar9.e);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(strA)) {
                    this.Z.setVisibility(0);
                    this.Z.setText(strA);
                    this.Z.setTextColor(Color.parseColor(this.y.c()));
                } else {
                    this.Z.setVisibility(8);
                }
            }
        } catch (JSONException e4) {
            e = e4;
        }
        this.d.setText(bVarB.b);
        this.e.setText(bVarB.c);
        TextView textView5 = this.h;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar10 = this.y;
        JSONObject jSONObject10 = this.s;
        cVar10.getClass();
        strReplace = new SpannableStringBuilder(Html.fromHtml(jSONObject10.optString("DescriptionLegal"), null, new com.onetrust.otpublishers.headless.UI.Helper.n.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(strReplace) || !cVar10.e || "*".equals(strReplace)) {
            i = 8;
        } else {
            i = 0;
        }
        textView5.setVisibility(i);
        hVar = null;
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.h, new SpannableStringBuilder(Html.fromHtml(this.s.optString("DescriptionLegal"), null, new com.onetrust.otpublishers.headless.UI.Helper.n.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", ""));
        this.G.setText(this.y.j.T.a.e);
        this.H.setText(this.y.o);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.a(this.s))) {
            com.onetrust.otpublishers.headless.UI.Helper.n.b(this.g, this.b, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.a(this.s));
        } else {
            this.b.setVisibility(8);
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar11 = this.y;
        this.U = com.onetrust.otpublishers.headless.UI.Helper.i.b(cVar11.a());
        String strC2 = cVar11.c();
        this.b.setTextColor(Color.parseColor(strC2));
        this.a.setTextColor(Color.parseColor(strC2));
        this.t.setBackgroundColor(Color.parseColor(cVar11.a()));
        this.x.setBackgroundColor(Color.parseColor(strC2));
        this.c.setTextColor(Color.parseColor(strC2));
        this.h.setTextColor(Color.parseColor(strC2));
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.G, cVar11.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.H, cVar11.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, this.I, cVar11.j.N);
        a(strC2, this.U);
        b(strC2, this.U);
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
            Context context6 = getContext();
            TextView textView6 = this.r;
            str4 = this.y.m;
            if (str4 == null) {
                str4 = "";
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.b(context6, textView6, str4);
            this.r.setTextColor(Color.parseColor(this.y.c()));
            this.K.getDrawable().setTint(Color.parseColor(this.y.c()));
            this.L.getDrawable().setTint(Color.parseColor(this.y.c()));
            context = getContext();
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z2 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (!z2) {
                if (z2) {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string8);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        aVar = null;
                        z3 = false;
                    }
                }
                z3 = true;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    aVar = null;
                    z3 = false;
                }
            }
            sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z4) {
                if (z4) {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA2 = C0152b.a("activeprofileId = ", string9, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    strD2 = dVar2.d(string9);
                    if (strD2 == null) {
                        strD2 = dVar2.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sbA2, strD2, context, 0));
                } else {
                    i9 = 0;
                }
                if (!com.onetrust.otpublishers.headless.cmp.g.a && z3) {
                    r11 = aVar;
                } else if (z3) {
                    r11 = hVar;
                } else {
                    r11 = sharedPreferences;
                }
                if (r11.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                    this.q.setVisibility(0);
                    this.J.setVisibility(0);
                    this.q.setText(this.y.l);
                    i10 = 8;
                } else {
                    i10 = 8;
                    this.q.setVisibility(8);
                    this.J.setVisibility(8);
                }
                this.C.setVisibility(i10);
                this.D.setVisibility(i10);
                com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.p);
                com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.q);
            } else {
                z3 = z3;
                i9 = 0;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i9);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i9);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strD = dVar.d(string10);
                if (strD == null) {
                    strD = dVar.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, com.onetrust.otpublishers.headless.Internal.Helper.t.a(sb2, strD, context, 0));
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                if (z3) {
                    r11 = hVar;
                } else {
                    r11 = sharedPreferences;
                }
            } else if (z3) {
                r11 = hVar;
            } else {
                r11 = sharedPreferences;
            }
            if (r11.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.q.setVisibility(0);
                this.J.setVisibility(0);
                this.q.setText(this.y.l);
                i10 = 8;
            } else {
                i10 = 8;
                this.q.setVisibility(8);
                this.J.setVisibility(8);
            }
            this.C.setVisibility(i10);
            this.D.setVisibility(i10);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.p);
            com.onetrust.otpublishers.headless.UI.Helper.i.b(this.y.j.N, this.q);
        } else if (!this.s.optBoolean("isAlertNotice")) {
            this.E.setVisibility(8);
            this.z.setVisibility(this.y.c(this.s));
            this.A.setVisibility(this.y.c(this.s));
            if (this.s.optBoolean("IsIabPurpose")) {
                LinearLayout linearLayout5 = this.z;
                if (this.s.optBoolean("HasConsentOptOut")) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                linearLayout5.setVisibility(i3);
                LinearLayout linearLayout6 = this.A;
                if (this.s.optBoolean("HasLegIntOptOut")) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                linearLayout6.setVisibility(i4);
            }
            this.D.setVisibility(this.y.b(this.s));
            this.I.setText(this.y.j.U.a.e);
            TextView textView7 = this.Z;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar12 = this.y;
            jSONObject = this.s;
            cVar12.getClass();
            if (jSONObject.optBoolean("IsIabPurpose")) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView7.setVisibility(i2);
            this.M.getDrawable().setTint(Color.parseColor(this.y.c()));
            this.O.getDrawable().setTint(Color.parseColor(this.y.c()));
            this.N.getDrawable().setTint(Color.parseColor(this.y.c()));
        } else {
            this.z.setVisibility(8);
            this.A.setVisibility(8);
            this.Z.setVisibility(8);
            this.D.setVisibility(8);
            uVar = this.y.j;
            if (Boolean.parseBoolean(uVar.X)) {
                a(this.j, uVar.B);
                a(this.k, uVar.C);
                a(this.l, uVar.D);
                a(this.m, uVar.E);
                a(this.n, uVar.G);
                this.o.setBackgroundColor(Color.parseColor(this.y.c()));
            } else {
                this.E.setVisibility(8);
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.l lVar2 = this.y.j.S;
            str = lVar2.b;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = lVar2.a;
            String str6 = c2.e;
            boolean zEqualsIgnoreCase2 = String.valueOf(true).equalsIgnoreCase(c2.d);
            if (com.onetrust.otpublishers.headless.Internal.d.d(str) && zEqualsIgnoreCase2 && com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                this.W.setVisibility(0);
                try {
                    OTQRCodeUtils.a(str, getActivity(), this.y.a(), this.y.c(), this.V);
                    this.X.setText(str6);
                    this.X.setTextColor(Color.parseColor(this.y.c()));
                    this.Y.setBackgroundColor(Color.parseColor(this.y.c()));
                    this.W.setContentDescription(com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().f.t.replace("<X>", this.X.getText()));
                } catch (Exception e5) {
                    OTLogger.a("OneTrust", 6, "Exception while rendering QR code," + e5);
                }
            } else {
                this.W.setVisibility(8);
                if (this.y.j.L.f() == 0) {
                    this.b.setNextFocusDownId(R.id.tv_btn_accept_pc);
                } else if (this.y.j.M.f() == 0) {
                    this.b.setNextFocusDownId(R.id.tv_btn_reject_pc);
                } else {
                    this.b.setNextFocusDownId(R.id.tv_btn_confirm);
                }
                Context context7 = this.g;
                Intrinsics.checkNotNullParameter(context7, "context");
                Intrinsics.checkNotNullParameter(context7, "context");
                Object systemService3 = context7.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                accessibilityManager = (AccessibilityManager) systemService3;
                if ((accessibilityManager.isEnabled() ? accessibilityManager : null) != null || ((UiModeManager) C0180h.a(context7, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() != 4 || !StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
                    this.b.setNextFocusUpId(R.id.tv_category_desc);
                }
            }
        }
        LinearLayout linearLayout7 = this.B;
        if (this.s.optBoolean("IsIabPurpose")) {
            i5 = 0;
        } else {
            i5 = 8;
        }
        linearLayout7.setVisibility(i5);
        LinearLayout linearLayout8 = this.C;
        zOptBoolean = this.s.optBoolean("IsIabPurpose");
        JSONObject jSONObject11 = this.s;
        if (zOptBoolean || !com.onetrust.otpublishers.headless.UI.Helper.n.b(jSONObject11)) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        linearLayout8.setVisibility(i6);
        if (this.s.optString("Status").contains("always")) {
            this.z.setVisibility(8);
            cVar2 = this.y;
            str3 = cVar2.j.J.e;
            if (str3 == null) {
                str3 = cVar2.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                this.P.setVisibility(0);
                this.P.setText(str3);
                this.P.setTextColor(Color.parseColor(this.y.c()));
                this.P.setFocusableInTouchMode(true);
                this.P.setFocusable(true);
                this.P.setImportantForAccessibility(1);
            }
        } else if (this.y.d() && !this.s.optBoolean("isAlertNotice")) {
            OTLogger.a("TVPCDetail", 3, "Showing Consent Toggle UI");
            this.S.setVisibility(8);
            this.T.setVisibility(8);
            TextView textView8 = this.d;
            cVar = this.y;
            if (!this.s.optBoolean("IsIabPurpose")) {
                cVar.getClass();
                str2 = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b().p;
            } else {
                str2 = cVar.g;
            }
            textView8.setText(str2);
            this.e.setText(this.y.h);
            purposeLegitInterestLocal = this.i.getPurposeLegitInterestLocal(this.s.optString("CustomGroupId"));
            if (this.y.i || purposeLegitInterestLocal <= -1) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            this.A.setVisibility(i7);
            this.R.setVisibility(i7);
            this.Q.setVisibility(0);
            if (i7 == 0) {
                CheckBox checkBox2 = this.R;
                i8 = 1;
                if (purposeLegitInterestLocal == 1) {
                    z = true;
                } else {
                    z = false;
                }
                checkBox2.setChecked(z);
            } else {
                i8 = 1;
            }
            purposeConsentLocal = this.i.getPurposeConsentLocal(this.s.optString("CustomGroupId"));
            ?? r3 = this.Q;
            if (purposeConsentLocal == i8) {
                r14 = i8;
            } else {
                r14 = 0;
            }
            r3.setChecked(r14);
        }
        this.c.setVisibility(8);
        jSONObject2 = this.s;
        if (!jSONObject2.has("SubGroups") && jSONObject2.optBoolean("ShowSubgroup")) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar3 = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.d((JSONArray) Objects.requireNonNull(this.s.optJSONArray("SubGroups")), this.g, this.i, this);
            this.w = dVar3;
            this.f.setAdapter(dVar3);
            this.c.setText(bVarB.d);
            this.c.setVisibility(0);
            this.x.setVisibility(0);
            return;
        }
        this.x.setVisibility(8);
        this.f.setVisibility(8);
    }

    public static /* synthetic */ void c(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void b(String str, String str2) {
        int[][] iArr = {new int[]{android.R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.R);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.e.a(iArr, iArr2, this.T);
        this.e.setTextColor(Color.parseColor(str));
        this.A.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.i.a(this.e, str);
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i) {
        this.v.c(22);
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a() {
        this.v.c(24);
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i, boolean z, boolean z2) {
        if (i == 1) {
            a(z);
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar = this.w;
            dVar.notifyItemRangeChanged(0, dVar.getItemCount());
        } else if (i == 2) {
            b(z2);
        } else {
            if (i != 3) {
                return;
            }
            a(z);
            b(z2);
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar2 = this.w;
            dVar2.notifyItemRangeChanged(0, dVar2.getItemCount());
        }
    }

    public final void a(CompoundButton compoundButton, boolean z) {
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
        if (this.s.has("SubGroups") && com.onetrust.otpublishers.headless.Internal.d.d(this.s.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            JSONObject jSONObject = this.s;
            for (int i = 0; i < jSONObject.getJSONArray("SubGroups").length(); i++) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i).optString("CustomGroupId"), z);
                } catch (Exception e) {
                    C0160j.a(e, new StringBuilder("error while updating subgroup LI status on TV, err : "), 6, "OneTrust");
                }
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar = this.w;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    public final void a(boolean z) {
        String string;
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.s.optString("CustomGroupId"))) {
            return;
        }
        String strOptString = this.s.optString("CustomGroupId");
        if (!z) {
            this.i.updatePurposeConsent(strOptString, false);
        } else {
            try {
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
                JSONObject jSONObject = cVarB.c;
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames instanceof JSONArray) {
                    JSONArray jSONArray = jSONArrayNames;
                    string = JSONArrayInstrumentation.toString(jSONArrayNames);
                } else {
                    string = jSONArrayNames.toString();
                }
                if (string.contains(strOptString)) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strOptString);
                    int i = 0;
                    while (true) {
                        if (i < jSONArrayOptJSONArray.length()) {
                            if (oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            this.i.updatePurposeConsent(strOptString, true);
                            break;
                        }
                    }
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while updating parent category status on TV, err: "), 6, "OneTrust");
            }
        }
        if (this.y.d()) {
            this.Q.setChecked(this.i.getPurposeConsentLocal(strOptString) == 1);
        } else if (this.i.getPurposeConsentLocal(this.s.optString("CustomGroupId")) == 1) {
            this.S.setChecked(true);
            this.T.setChecked(false);
        } else {
            this.T.setChecked(true);
            this.S.setChecked(false);
        }
    }

    public final void b(boolean z) {
        String string;
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.s.optString("CustomGroupId"))) {
            return;
        }
        String strOptString = this.s.optString("CustomGroupId");
        if (!z) {
            this.i.updatePurposeLegitInterest(strOptString, false);
        } else {
            try {
                com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
                JSONObject jSONObject = cVarB.c;
                JSONArray jSONArrayNames = jSONObject.names();
                if (jSONArrayNames instanceof JSONArray) {
                    JSONArray jSONArray = jSONArrayNames;
                    string = JSONArrayInstrumentation.toString(jSONArrayNames);
                } else {
                    string = jSONArrayNames.toString();
                }
                if (string.contains(strOptString)) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strOptString);
                    int i = 0;
                    while (true) {
                        if (i < jSONArrayOptJSONArray.length()) {
                            if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            this.i.updatePurposeLegitInterest(strOptString, true);
                            break;
                        }
                    }
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while updating parent LI status on TV, err: "), 6, "OneTrust");
            }
        }
        this.R.setChecked(this.i.getPurposeLegitInterestLocal(strOptString) == 1);
    }
}
