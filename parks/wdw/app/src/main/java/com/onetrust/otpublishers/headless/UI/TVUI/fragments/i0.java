package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class i0 extends com.google.android.material.bottomsheet.b implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d, View.OnKeyListener, View.OnFocusChangeListener {
    public Button A;
    public Button B;
    public LinearLayout C;
    public Button D;
    public String E;
    public final String F = "#00FFFFFF";
    public TextView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public RecyclerView f;
    public Context g;
    public TextView h;
    public OTPublishersHeadlessSDK i;
    public JSONObject j;
    public LinearLayout k;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.c l;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.l m;
    public View n;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c o;
    public LinearLayout p;
    public LinearLayout q;
    public TextView r;
    public CheckBox s;
    public CheckBox t;
    public CheckBox u;
    public CheckBox v;
    public ImageButton w;
    public int x;
    public LinearLayout y;
    public LinearLayout z;

    public final void A0() {
        if (this.o.o()) {
            CheckBox checkBox = this.t;
            checkBox.setChecked(!checkBox.isChecked());
        } else {
            if (this.v.isChecked()) {
                return;
            }
            m0(false);
            this.u.setChecked(false);
            this.v.setChecked(true);
            this.x = 1;
        }
    }

    public final void B0() {
        if (this.o.o()) {
            boolean z = !this.s.isChecked();
            this.s.setChecked(z);
            m0(z);
            this.x = this.x > 1 ? 3 : 1;
            return;
        }
        if (this.u.isChecked()) {
            return;
        }
        m0(true);
        this.u.setChecked(true);
        this.v.setChecked(false);
        this.x = 1;
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a() {
    }

    public final /* synthetic */ void h0(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        JSONObject jSONObject = this.j;
        if (jSONObject != null) {
            aVar.setTitle(jSONObject.optString("GroupName"));
        }
    }

    public final void j0(View view) {
        this.a = (TextView) view.findViewById(mi0.d.tv_category_title);
        this.b = (TextView) view.findViewById(mi0.d.tv_category_desc);
        this.f = view.findViewById(mi0.d.tv_subgroup_list);
        this.c = (TextView) view.findViewById(mi0.d.subgroup_list_title);
        this.n = view.findViewById(mi0.d.ot_grp_dtl_sg_div);
        this.k = (LinearLayout) view.findViewById(mi0.d.tv_grp_detail_lyt);
        this.p = (LinearLayout) view.findViewById(mi0.d.tv_sg_card_on);
        this.q = (LinearLayout) view.findViewById(mi0.d.tv_sg_card_off);
        this.u = (CheckBox) view.findViewById(mi0.d.tv_consent_on_sg_cb);
        this.v = (CheckBox) view.findViewById(mi0.d.tv_consent_off_sg_cb);
        this.d = (TextView) view.findViewById(mi0.d.group_status_on_tv);
        this.e = (TextView) view.findViewById(mi0.d.group_status_off_tv);
        this.h = (TextView) view.findViewById(mi0.d.ot_iab_legal_desc_tv);
        this.r = (TextView) view.findViewById(mi0.d.always_active_status_iab);
        this.s = (CheckBox) view.findViewById(mi0.d.tv_consent_cb);
        this.t = (CheckBox) view.findViewById(mi0.d.tv_li_cb);
        this.w = (ImageButton) view.findViewById(mi0.d.tv_sub_grp_back);
        this.G = (TextView) view.findViewById(mi0.d.sg_tv_vendor_count);
        this.f.setHasFixedSize(true);
        this.f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.p.setOnFocusChangeListener(this);
        this.q.setOnFocusChangeListener(this);
        this.w.setOnKeyListener(this);
        this.h.setOnKeyListener(this);
        this.w.setOnFocusChangeListener(this);
        this.C = (LinearLayout) view.findViewById(mi0.d.card_list_of_sdks_sg);
        this.D = (Button) view.findViewById(mi0.d.list_of_sdks_sg_tv);
        this.H = (ImageView) view.findViewById(mi0.d.ot_list_of_partners_arrow);
        this.I = (ImageView) view.findViewById(mi0.d.ot_list_of_policy_arrow);
        this.J = (ImageView) view.findViewById(mi0.d.ot_sdk_list_arrow);
        this.t.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.a0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.k0(compoundButton, z);
            }
        });
        this.y = (LinearLayout) view.findViewById(mi0.d.card_list_of_partners);
        this.A = (Button) view.findViewById(mi0.d.list_of_partners_tv);
        this.z = (LinearLayout) view.findViewById(mi0.d.card_list_of_policy_link);
        this.B = (Button) view.findViewById(mi0.d.list_of_policy_link_tv);
        this.A.setOnKeyListener(this);
        this.A.setOnFocusChangeListener(this);
        this.B.setOnKeyListener(this);
        this.B.setOnFocusChangeListener(this);
        this.D.setOnKeyListener(this);
        this.D.setOnFocusChangeListener(this);
        this.p.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.b0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return this.a.p0(view2, i, keyEvent);
            }
        });
        this.q.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.c0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return this.a.t0(view2, i, keyEvent);
            }
        });
        this.w.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.r0(view2);
            }
        });
    }

    public final void k0(CompoundButton compoundButton, boolean z) {
        this.i.updatePurposeLegitInterest(this.j.optString("CustomGroupId"), z);
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        int i = 0;
        if (this.j.has("SubGroups") && com.onetrust.otpublishers.headless.Internal.d.v(this.j.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
            JSONObject jSONObject = this.j;
            while (i < jSONObject.getJSONArray("SubGroups").length()) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i).optString("CustomGroupId"), z);
                    i++;
                } catch (Exception e) {
                    com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while updating subgroup LI status on TV, err : "), 6, "OneTrust");
                }
            }
        } else if (!this.j.has("SubGroups") && !com.onetrust.otpublishers.headless.Internal.d.v(this.j.optString("Parent"))) {
            String strOptString = this.j.optString("Parent");
            if (z) {
                try {
                    com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.i;
                    JSONObject jSONObject2 = cVarH.c;
                    JSONArray jSONArrayNames = jSONObject2.names();
                    if ((jSONArrayNames == null ? jSONArrayNames.toString() : JSONArrayInstrumentation.toString(jSONArrayNames)).contains(strOptString)) {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(strOptString);
                        while (true) {
                            if (i >= jSONArrayOptJSONArray.length()) {
                                this.i.updatePurposeLegitInterest(strOptString, true);
                                break;
                            } else if (oTPublishersHeadlessSDK2.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i)) == 0) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                } catch (JSONException e2) {
                    com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e2, new StringBuilder("error while updating parent LI status on TV, err: "), 6, "OneTrust");
                }
            } else {
                this.i.updatePurposeLegitInterest(strOptString, false);
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = this.m;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
        int i2 = this.x;
        int i3 = 2;
        if (i2 != 0 && i2 != 2) {
            i3 = 3;
        }
        this.x = i3;
    }

    public final void l0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.s);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.u);
        this.r.setTextColor(Color.parseColor(str));
        this.d.setTextColor(Color.parseColor(str));
        this.p.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.j.d(this.d, str);
    }

    public final void m0(boolean z) {
        String strOptString = this.j.optString("CustomGroupId");
        OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        this.i.updatePurposeConsent(strOptString, z);
        if (this.j.optBoolean("IsIabPurpose")) {
            return;
        }
        new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).d(this.i, strOptString, z);
    }

    public final /* synthetic */ boolean o0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            v0();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        if (this.B.hasFocus() && com.onetrust.otpublishers.headless.accessibility.d.a(this.g) != null) {
            x0();
            return true;
        }
        if (this.p.hasFocus() && com.onetrust.otpublishers.headless.accessibility.d.a(this.g) != null) {
            B0();
            return true;
        }
        if (this.q.hasFocus() && com.onetrust.otpublishers.headless.accessibility.d.a(this.g) != null) {
            A0();
            return true;
        }
        if (!this.A.hasFocus()) {
            return false;
        }
        y0();
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setStyle(0, mi0.g.OTRightSlideSheetStyle);
        this.g = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.e0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.f0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.o0(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.g;
        int i = mi0.e.ot_pc_subgroupdetail_tv;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        j0(viewInflate);
        w0();
        AccessibilityManager accessibilityManager = (AccessibilityManager) t2.a(this.g, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager == null) {
            return viewInflate;
        }
        androidx.core.view.r0.o0(this.a, true);
        androidx.core.view.r0.o0(this.c, true);
        this.w.setContentDescription(this.o.r);
        androidx.core.view.r0.n0(this.p, new t(this));
        this.q.setAccessibilityDelegate(new u(this));
        this.B.setAccessibilityDelegate(new v(this));
        this.A.setAccessibilityDelegate(new w(this));
        this.D.setAccessibilityDelegate(new x(this));
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == mi0.d.tv_sg_card_on) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.o.j.N;
                l0(hVar.j, hVar.i);
            } else {
                l0(this.o.l(), this.F);
            }
        }
        if (view.getId() == mi0.d.tv_sg_card_off) {
            if (z) {
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.o.j.N;
                s0(hVar2.j, hVar2.i);
            } else {
                s0(this.o.l(), this.F);
            }
        }
        if (view.getId() == mi0.d.list_of_partners_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.A, this.o.j.N);
        }
        if (view.getId() == mi0.d.list_of_policy_link_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.B, this.o.j.N);
        }
        if (view.getId() == mi0.d.list_of_sdks_sg_tv) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.D, this.o.j.N);
        }
        if (view.getId() == mi0.d.tv_sub_grp_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar.j.N, this.w, cVar.l());
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.g)) {
            return true;
        }
        if (!this.o.o()) {
            if (view.getId() == mi0.d.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                if (!this.u.isChecked()) {
                    m0(true);
                    this.u.setChecked(true);
                    this.v.setChecked(false);
                    this.x = 1;
                }
            } else if (view.getId() == mi0.d.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21 && !this.v.isChecked()) {
                m0(false);
                this.u.setChecked(false);
                this.v.setChecked(true);
                this.x = 1;
            }
            androidx.core.view.r0.n0(this.d, new y(this));
            androidx.core.view.r0.n0(this.e, new z(this));
            this.d.sendAccessibilityEvent(2048);
        } else if (view.getId() == mi0.d.tv_sg_card_on && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            boolean z = !this.s.isChecked();
            this.s.setChecked(z);
            m0(z);
        } else if (view.getId() == mi0.d.tv_sg_card_off && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            CheckBox checkBox = this.t;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() == mi0.d.list_of_partners_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            y0();
            return true;
        }
        if (view.getId() == mi0.d.list_of_policy_link_tv && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            x0();
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            v0();
            return true;
        }
        if (view.getId() != mi0.d.list_of_sdks_sg_tv || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.j.optString("CustomGroupId"));
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.i;
        r1 r1Var = new r1();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        r1Var.setArguments(bundle);
        r1Var.b = null;
        r1Var.i = arrayList;
        r1Var.w = oTPublishersHeadlessSDK;
        r1Var.x = null;
        r1Var.show(getChildFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        return true;
    }

    public final void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        int purposeLegitInterestLocal = this.i.getPurposeLegitInterestLocal(this.j.optString("CustomGroupId"));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
        char c = (!cVar.i || purposeLegitInterestLocal <= -1) ? '\b' : (char) 0;
        if (cVar.o()) {
            if (c == 0) {
                this.t.setChecked(purposeLegitInterestLocal == 1);
            }
            this.s.setChecked(this.i.getPurposeConsentLocal(this.j.optString("CustomGroupId")) == 1);
            return;
        }
        if (this.i.getPurposeConsentLocal(this.j.optString("CustomGroupId")) == 1) {
            this.u.setChecked(true);
        } else {
            this.v.setChecked(true);
        }
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.l*/.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = getResources().getDimensionPixelSize(mi0.b.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(this.o.a())));
    }

    public final /* synthetic */ boolean p0(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        B0();
        return true;
    }

    public final /* synthetic */ void q0() {
        this.p.performAccessibilityAction(64, null);
    }

    public final /* synthetic */ void r0(View view) {
        v0();
    }

    public final void s0(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.t);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.m.a(iArr, iArr2, this.v);
        this.e.setTextColor(Color.parseColor(str));
        this.q.setBackgroundColor(Color.parseColor(str2));
        com.onetrust.otpublishers.headless.UI.Helper.j.d(this.e, str);
    }

    public final /* synthetic */ boolean t0(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        A0();
        return true;
    }

    public final /* synthetic */ void u0() {
        this.q.performAccessibilityAction(64, null);
    }

    public final void v0() {
        boolean z = this.i.getPurposeConsentLocal(this.j.optString("CustomGroupId")) == 1;
        boolean z2 = this.i.getPurposeLegitInterestLocal(this.j.optString("CustomGroupId")) == 1;
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.this.a.a(this.x, z, z2);
        dismiss();
    }

    /* JADX WARN: Code duplicated, block: B:131:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00eb A[Catch: JSONException -> 0x00b2, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ef A[Catch: JSONException -> 0x00b2, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f5 A[Catch: JSONException -> 0x00b2, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x010e A[Catch: JSONException -> 0x00b2, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x011d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0167 A[Catch: JSONException -> 0x00b2, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0176 A[Catch: JSONException -> 0x00b2, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0191 A[Catch: JSONException -> 0x00b2, TryCatch #1 {JSONException -> 0x00b2, blocks: (B:15:0x008f, B:19:0x00ac, B:23:0x00ba, B:25:0x00ce, B:35:0x0121, B:38:0x012f, B:40:0x013a, B:42:0x014e, B:54:0x019a, B:60:0x01a6, B:67:0x01e9, B:69:0x01fb, B:70:0x0216, B:66:0x01e4, B:65:0x01cc, B:39:0x0135, B:43:0x0167, B:47:0x016e, B:51:0x017d, B:53:0x0191, B:50:0x0176, B:22:0x00b5, B:27:0x00eb, B:29:0x00ef, B:31:0x00fa, B:33:0x010e, B:30:0x00f5, B:62:0x01c5), top: B:133:0x008f, inners: #2 }] */
    public final void w0() {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        JSONObject jSONObject;
        this.o = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e();
        Context context = this.g;
        TextView textView = this.a;
        JSONObject jSONObject2 = this.j;
        com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textView, !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject2.optString("GroupNameOTT")) ? jSONObject2.optString("GroupNameOTT") : jSONObject2.optString("GroupName"));
        this.d.setText(bVarE.b);
        this.e.setText(bVarE.c);
        TextView textView2 = this.h;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.o;
        JSONObject jSONObject3 = this.j;
        cVar.getClass();
        String strI = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.i(jSONObject3);
        textView2.setVisibility((com.onetrust.otpublishers.headless.Internal.d.v(strI) || !cVar.e || "*".equals(strI)) ? 8 : 0);
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.g, this.h, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.i(this.j));
        this.A.setText(this.o.j.T.a.e);
        this.B.setText(this.o.o);
        this.w.setVisibility(0);
        try {
            Context context2 = this.g;
            SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                    z = true;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        z = false;
                        aVar = null;
                    }
                }
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string2);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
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
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
            OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string3);
            if (com.onetrust.otpublishers.headless.Internal.d.v(string3)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string3);
                } catch (JSONException e2) {
                    OTLogger.a("OTSPUtils", 6, "Error on getting vendor count for categories : " + e2.getMessage());
                    jSONObject = new JSONObject();
                }
            }
            JSONObject jSONObject4 = this.j;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.o;
            String strF = com.onetrust.otpublishers.headless.UI.Helper.m.f(context2, jSONObject, jSONObject4, cVar2.f, cVar2.e);
            if (com.onetrust.otpublishers.headless.Internal.d.v(strF)) {
                this.G.setVisibility(8);
            } else {
                this.G.setVisibility(0);
                this.G.setText(strF);
                this.G.setTextColor(Color.parseColor(this.o.l()));
            }
        } catch (JSONException e3) {
            e = e3;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b(this.j))) {
            this.b.setVisibility(8);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.m.z(this.g, this.b, com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b(this.j));
        }
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar3 = this.o;
        this.E = com.onetrust.otpublishers.headless.UI.Helper.j.l(cVar3.a());
        String strL = cVar3.l();
        this.b.setTextColor(Color.parseColor(strL));
        this.a.setTextColor(Color.parseColor(strL));
        this.k.setBackgroundColor(Color.parseColor(this.E));
        this.n.setBackgroundColor(Color.parseColor(strL));
        this.c.setTextColor(Color.parseColor(strL));
        this.h.setTextColor(Color.parseColor(strL));
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.A, cVar3.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.B, cVar3.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.D, cVar3.j.N);
        l0(strL, this.F);
        s0(strL, this.F);
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, cVar3.j.N, this.w, cVar3.l());
        this.H.getDrawable().setTint(Color.parseColor(cVar3.l()));
        this.J.getDrawable().setTint(Color.parseColor(cVar3.l()));
        this.I.getDrawable().setTint(Color.parseColor(cVar3.l()));
        this.p.setVisibility(this.o.n(this.j));
        this.q.setVisibility(this.o.n(this.j));
        if (this.j.optBoolean("IsIabPurpose")) {
            this.p.setVisibility(this.j.optBoolean("HasConsentOptOut") ? 0 : 8);
            this.q.setVisibility(this.j.optBoolean("HasLegIntOptOut") ? 0 : 8);
        }
        if (this.p.getVisibility() == 0) {
            this.w.setNextFocusDownId(mi0.d.tv_sg_card_on);
        } else {
            this.w.setNextFocusDownId(mi0.d.tv_category_desc);
        }
        this.y.setVisibility(this.j.optBoolean("IsIabPurpose") ? 0 : 8);
        this.z.setVisibility((this.j.optBoolean("IsIabPurpose") && com.onetrust.otpublishers.headless.UI.Helper.m.B(this.j)) ? 0 : 8);
        this.C.setVisibility(this.o.k(this.j));
        this.D.setText(this.o.j.U.a.e);
        if (this.j.optString("Status").contains("always")) {
            this.p.setVisibility(8);
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar4 = this.o;
            String str2 = cVar4.j.J.e;
            if (str2 == null) {
                str2 = cVar4.b;
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
                this.r.setVisibility(0);
                this.r.setText(str2);
                this.r.setTextColor(Color.parseColor(this.o.l()));
            }
        } else if (this.o.o()) {
            this.u.setVisibility(8);
            this.v.setVisibility(8);
            TextView textView3 = this.d;
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar5 = this.o;
            if (this.j.optBoolean("IsIabPurpose")) {
                str = cVar5.g;
            } else {
                cVar5.getClass();
                str = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().p;
            }
            textView3.setText(str);
            this.e.setText(this.o.h);
            int i = (!this.o.i || this.i.getPurposeLegitInterestLocal(this.j.optString("CustomGroupId")) <= -1) ? 8 : 0;
            this.q.setVisibility(i);
            this.t.setVisibility(i);
            this.s.setVisibility(0);
        }
        this.c.setVisibility(8);
        JSONObject jSONObject5 = this.j;
        if (!jSONObject5.has("SubGroups") || !jSONObject5.optBoolean("ShowSubgroup")) {
            this.n.setVisibility(8);
            return;
        }
        JSONArray jSONArrayOptJSONArray = this.j.optJSONArray("SubGroups");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.l lVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.l(jSONArrayOptJSONArray, this.g, this.i, this);
        this.m = lVar;
        this.f.setAdapter(lVar);
        this.c.setText(bVarE.d);
        this.c.setVisibility(0);
        this.n.setVisibility(this.q.getVisibility());
    }

    public final void x0() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragmentP0 = childFragmentManager.p0("right_docked_dialog");
        if (fragmentP0 == null || !fragmentP0.isAdded()) {
            JSONObject jSONObject = this.j;
            n3 n3Var = new n3();
            Bundle bundle = new Bundle();
            bundle.putString("TVIllustration", "GroupDetails");
            n3Var.setArguments(bundle);
            boolean z = n3Var.e != null;
            n3Var.e = jSONObject;
            if (z) {
                n3Var.l0();
            }
            n3Var.show(childFragmentManager, "");
        }
    }

    public final void y0() {
        HashMap map = new HashMap();
        map.put(this.j.optString("CustomGroupId"), this.j.optString(LSEventsConstantsKt.TYPE));
        r.h0(null, null, this.i, map, true, false).show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
    }

    public final void z0() {
        LinearLayout linearLayout = this.p;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            this.p.requestFocus();
            new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q0();
                }
            }, 100L);
            return;
        }
        LinearLayout linearLayout2 = this.q;
        if (linearLayout2 != null && linearLayout2.getVisibility() == 0) {
            this.q.requestFocus();
            new Handler().postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.u0();
                }
            }, 100L);
            return;
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.requestFocus();
            this.b.sendAccessibilityEvent(32768);
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a(int i, boolean z, boolean z2) {
    }
}
