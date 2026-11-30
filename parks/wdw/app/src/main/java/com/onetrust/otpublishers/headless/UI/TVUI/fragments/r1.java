package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class r1 extends com.google.android.material.bottomsheet.b implements View.OnKeyListener, View.OnFocusChangeListener {
    public ImageButton A;
    public Button B;
    public View C;
    public View D;
    public View E;
    public View F;
    public View G;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.a I;
    public androidx.fragment.app.r a;
    public s b;
    public RecyclerView c;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c d;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.d e;
    public RelativeLayout f;
    public LinearLayout g;
    public ImageButton h;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.u j;
    public TextView k;
    public z0 l;
    public Button m;
    public Button n;
    public Button o;
    public Button p;
    public Button q;
    public Button r;
    public Button s;
    public ImageButton t;
    public ArrayList<String> u;
    public String v;
    public OTPublishersHeadlessSDK w;
    public com.onetrust.otpublishers.headless.Internal.Event.a x;
    public boolean y;
    public TextView z;
    public ArrayList i = new ArrayList();
    public int H = 0;

    public class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i == 16) {
                r1.this.dismiss();
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public static /* synthetic */ void x0(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void A0(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from RV item section.");
            this.y = true;
            this.l.a();
        }
    }

    public final /* synthetic */ void B0() {
        View viewFindViewByPosition = this.c.getLayoutManager().findViewByPosition(this.H);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final void C0(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item in filter section.");
            D0();
        }
    }

    public final void D0() {
        final Button button;
        if (this.v.equals("A_F")) {
            button = this.p;
        } else if (this.v.equals("G_L")) {
            button = this.q;
        } else if (this.v.equals("M_R")) {
            button = this.r;
        } else {
            button = this.v.equals("S_Z") ? this.s : null;
        }
        if (button != null) {
            androidx.core.view.r0.v0(button, 1);
            button.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.p1
                @Override // java.lang.Runnable
                public final void run() {
                    r1.x0(button);
                }
            }, 300L);
        }
    }

    public final void E0() {
        this.c.scrollToPosition(this.H);
        this.c.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.q1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.B0();
            }
        }, 500L);
    }

    public final void a() {
        this.h.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.h1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.z0();
            }
        });
        this.h.setContentDescription(this.d.r);
        this.h.setAccessibilityDelegate(new a());
    }

    public final void h0(int i, String str) {
        s sVar = this.b;
        if (sVar != null) {
            sVar.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.w, this.x, str, this.d);
        }
    }

    public final /* synthetic */ void j0(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
    }

    public final void k0(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            E0();
        }
    }

    public final /* synthetic */ void l0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.o.clearFocus();
            this.n.clearFocus();
            this.m.clearFocus();
        }
    }

    public final void m0(z0 z0Var) {
        getChildFragmentManager().r().v(mi0.d.ot_sdk_detail_container, z0Var).i((String) null).k();
        z0Var.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.i1
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                this.a.l0(e0Var, aVar);
            }
        });
    }

    public final void o0(String str, Button button) {
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.v = str;
            this.u.add(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.d.j;
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = zVar.Q;
            String str2 = sVar.e;
            String str3 = sVar.f;
            if (com.onetrust.otpublishers.headless.Internal.d.v(zVar.N.d)) {
                p0(str2, str3, button);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(false, button, this.d, true);
            }
        } else {
            this.u.remove(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.d.j;
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2 = zVar2.Q;
            String str4 = sVar2.e;
            String str5 = sVar2.f;
            if (com.onetrust.otpublishers.headless.Internal.d.v(zVar2.N.d)) {
                p0(str4, str5, button);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(false, button, this.d, false);
            }
            if (this.u.size() == 0) {
                this.v = "A_F";
            } else if (!this.u.contains(this.v)) {
                ArrayList<String> arrayList = this.u;
                this.v = arrayList.get(arrayList.size() - 1);
            }
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.u uVar = this.j;
        uVar.g = this.u;
        ArrayList arrayList2 = (ArrayList) uVar.b0();
        if (arrayList2.isEmpty()) {
            r0(arrayList2);
            return;
        }
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.u uVar2 = this.j;
        uVar2.e = 0;
        uVar2.notifyDataSetChanged();
        if (arrayList2.isEmpty()) {
            return;
        }
        JSONObject jSONObject = (JSONObject) arrayList2.get(0);
        com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.x;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.w;
        z0 z0Var = new z0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        z0Var.setArguments(bundle);
        z0Var.n = this;
        z0Var.j = jSONObject;
        z0Var.r = aVar;
        z0Var.s = oTPublishersHeadlessSDK;
        this.l = z0Var;
        m0(z0Var);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        this.a = getActivity();
        this.d = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
        this.I = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
        this.u = new ArrayList<>();
        this.v = "A_F";
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.n1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.j0(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.o1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.t0(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.fragment.app.r rVar = this.a;
        int i = mi0.e.ot_sdk_list_tvfragment;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.tv_sdk_list);
        this.c = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f = (RelativeLayout) viewInflate.findViewById(mi0.d.tv_sdk_main_lyt);
        this.g = (LinearLayout) viewInflate.findViewById(mi0.d.tv_btn_sdk_layout);
        this.h = (ImageButton) viewInflate.findViewById(mi0.d.ot_sdk_back);
        this.k = (TextView) viewInflate.findViewById(mi0.d.tv_sdk_title);
        this.m = (Button) viewInflate.findViewById(mi0.d.tv_btn_sdk_confirm);
        this.n = (Button) viewInflate.findViewById(mi0.d.tv_btn_sdk_accept);
        this.o = (Button) viewInflate.findViewById(mi0.d.tv_btn_sdk_reject);
        this.t = (ImageButton) viewInflate.findViewById(mi0.d.ot_sdk_tv_filter);
        this.p = (Button) viewInflate.findViewById(mi0.d.ot_tv_alphabet_a_f_sdk);
        this.q = (Button) viewInflate.findViewById(mi0.d.ot_tv_alphabet_g_l_sdk);
        this.r = (Button) viewInflate.findViewById(mi0.d.ot_tv_alphabet_m_r_sdk);
        this.s = (Button) viewInflate.findViewById(mi0.d.ot_tv_alphabet_s_z_sdk);
        this.C = viewInflate.findViewById(mi0.d.ot_sdk_button_div);
        this.B = (Button) viewInflate.findViewById(mi0.d.ot_tv_sdk_close_button);
        this.A = (ImageButton) viewInflate.findViewById(mi0.d.ot_tv_sdk_close);
        this.z = (TextView) viewInflate.findViewById(mi0.d.ot_tv_close_icon_text);
        this.D = viewInflate.findViewById(mi0.d.sdk_list_focus_redirector);
        this.E = viewInflate.findViewById(mi0.d.sdk_list_accessibility_focus_bridge_right);
        this.F = viewInflate.findViewById(mi0.d.sdk_list_accessibility_focus_bridge_left);
        this.G = viewInflate.findViewById(mi0.d.sdk_list_filter_accessibility_focus_bridge);
        w0();
        String strA = this.d.a();
        String strL = this.d.l();
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.d.j.N;
        String str = hVar.b;
        String strF = hVar.f();
        com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar, this.m);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.d.j.L, this.n);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.d.j.M, this.o);
        this.f.setBackgroundColor(Color.parseColor(strA));
        this.g.setBackgroundColor(Color.parseColor(strA));
        this.c.setBackgroundColor(Color.parseColor(this.d.j.Q.a));
        this.k.setTextColor(Color.parseColor(strL));
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.d.j.N.d)) {
            p0(str, strF, this.p);
            p0(str, strF, this.q);
            p0(str, strF, this.r);
            p0(str, strF, this.s);
            p0(str, strF, this.t);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.p, this.d, false);
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.q, this.d, false);
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.r, this.d, false);
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.s, this.d, false);
            ImageButton imageButton = this.t;
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, imageButton, this.d, u0(imageButton));
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, this.h, this.d.l());
        this.C.setBackgroundColor(Color.parseColor(strL));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.d;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar = cVar.q;
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, this.A, cVar.l());
        this.A.setVisibility(dVar.o);
        this.z.setVisibility(dVar.o);
        if (dVar.o == 0 && !com.onetrust.otpublishers.headless.Internal.d.v(dVar.e())) {
            this.A.setContentDescription(dVar.e());
            this.z.setText(dVar.e());
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar.e())) {
            this.B.setText(dVar.e());
            if (com.onetrust.otpublishers.headless.Internal.b.b(dVar.r.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.f(dVar.r, this.B);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.c(this.B, dVar.f(), this.d.a());
            }
        }
        this.B.setVisibility(dVar.s);
        this.h.setContentDescription(this.d.r);
        this.z.setTextColor(Color.parseColor(this.d.l()));
        this.k.setVisibility(0);
        this.k.setText(this.e.e);
        this.h.setNextFocusUpId(mi0.d.ot_sdk_back);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.u uVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.u(getContext(), this, this.i);
        this.j = uVar;
        List<JSONObject> listB0 = uVar.b0();
        this.c.setAdapter(this.j);
        if (8 == this.e.g.l) {
            this.t.setVisibility(8);
        } else {
            this.t.setVisibility(0);
        }
        if (listB0 != null) {
            ArrayList arrayList = (ArrayList) listB0;
            if (!arrayList.isEmpty()) {
                JSONObject jSONObject = (JSONObject) arrayList.get(0);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.x;
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.w;
                z0 z0Var = new z0();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
                z0Var.setArguments(bundle2);
                z0Var.n = this;
                z0Var.j = jSONObject;
                z0Var.r = aVar;
                z0Var.s = oTPublishersHeadlessSDK;
                this.l = z0Var;
                m0(z0Var);
            }
        }
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == mi0.d.tv_btn_sdk_confirm) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.m, this.d.j.N);
        }
        if (view.getId() == mi0.d.tv_btn_sdk_reject) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.o, this.d.j.M);
        }
        if (view.getId() == mi0.d.tv_btn_sdk_accept) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.n, this.d.j.L);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_a_f_sdk) {
            s0(z, this.p, this.d.j.N);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_g_l_sdk) {
            s0(z, this.q, this.d.j.N);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_m_r_sdk) {
            s0(z, this.r, this.d.j.N);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_s_z_sdk) {
            s0(z, this.s, this.d.j.N);
        }
        if (view.getId() == mi0.d.ot_sdk_tv_filter) {
            s0(z, this.t, this.d.j.N);
        }
        if (view.getId() == mi0.d.ot_sdk_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.d;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar.j.N, this.h, cVar.l());
        }
        if (view.getId() == mi0.d.ot_tv_sdk_close_button) {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.d.q.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(hVar.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.B, hVar);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, this.B, hVar, this.d.q.f(), this.d.a());
            }
        }
        if (view.getId() == mi0.d.ot_tv_sdk_close) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.d;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar2.j.N, this.A, cVar2.l());
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            return true;
        }
        if (view.getId() == mi0.d.ot_sdk_back && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            ArrayList arrayList = this.i;
            new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).e((arrayList == null || arrayList.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().b(this.a) : this.i, this.w);
            this.h.setImportantForAccessibility(2);
            dismiss();
        }
        if (view.getId() == mi0.d.tv_btn_sdk_confirm && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            ArrayList arrayList2 = this.i;
            new com.onetrust.otpublishers.headless.Internal.Helper.l(requireContext()).e((arrayList2 == null || arrayList2.isEmpty()) ? com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().b(this.a) : this.i, this.w);
            h0(43, OTConsentInteractionType.SDK_LIST_CONFIRM);
        }
        if ((view.getId() == mi0.d.tv_btn_sdk_accept || view.getId() == mi0.d.tv_btn_sdk_reject || view.getId() == mi0.d.tv_btn_sdk_confirm) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            if (this.y) {
                z0 z0Var = this.l;
                if (z0Var.g.getVisibility() == 0) {
                    z0Var.g.requestFocus();
                } else {
                    z0Var.d.setFocusableInTouchMode(true);
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(z0Var.d.getText().toString())) {
                        z0Var.d.requestFocus();
                    }
                }
            } else {
                this.j.notifyDataSetChanged();
            }
            return true;
        }
        if (view.getId() == mi0.d.tv_btn_sdk_accept && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            h0(41, OTConsentInteractionType.SDK_LIST_ALLOW_ALL);
        }
        if (view.getId() == mi0.d.tv_btn_sdk_reject && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            h0(12, OTConsentInteractionType.SDK_LIST_REJECT_ALL);
        }
        if (view.getId() == mi0.d.ot_sdk_tv_filter && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            ArrayList arrayList3 = this.i;
            c1 c1Var = new c1();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
            c1Var.setArguments(bundle);
            c1Var.g = arrayList3;
            c1Var.c = this;
            c1Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_a_f_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            o0("A_F", this.p);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_g_l_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            o0("G_L", this.q);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_m_r_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            o0("M_R", this.r);
        }
        if (view.getId() == mi0.d.ot_tv_alphabet_s_z_sdk && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            o0("S_Z", this.s);
        }
        if (view.getId() == mi0.d.ot_tv_sdk_close_button && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.w, this.x, OTConsentInteractionType.SDK_LIST_CONTINUE_WITHOUT_ACCEPTING, this.d);
            return true;
        }
        if (view.getId() != mi0.d.ot_tv_sdk_close || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.w, this.x, OTConsentInteractionType.SDK_LIST_CLOSE, this.d);
        return true;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.l*/.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(this.d.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (com.onetrust.otpublishers.headless.accessibility.d.a(this.a) == null) {
            return;
        }
        androidx.core.view.r0.o0(this.k, true);
        boolean zN = com.onetrust.otpublishers.headless.accessibility.d.n(this.a);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.d.j;
        String str = zVar.q;
        String str2 = zVar.x;
        Button button = this.p;
        button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "A_F", zN, button.isFocused(), u0(this.p), str2));
        Button button2 = this.q;
        button2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "G_L", zN, button2.isFocused(), u0(this.q), str2));
        Button button3 = this.r;
        button3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "M_R", zN, button3.isFocused(), u0(this.r), str2));
        Button button4 = this.s;
        button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "S_Z", zN, button4.isFocused(), u0(this.s), str2));
        a();
        ImageButton imageButton = this.t;
        imageButton.setSelected(u0(imageButton));
        ImageButton imageButton2 = this.t;
        imageButton2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(this.I.f.v, zN, imageButton2.isFocused(), u0(this.t), str2));
        this.n.setAccessibilityDelegate(new s1(this));
        this.o.setAccessibilityDelegate(new t1(this));
        this.m.setAccessibilityDelegate(new u1(this));
        this.B.setAccessibilityDelegate(new v1(this));
        this.A.setAccessibilityDelegate(new w1(this));
        this.p.setAccessibilityDelegate(new f2(this));
        this.q.setAccessibilityDelegate(new g2(this));
        this.r.setAccessibilityDelegate(new i2(this));
        this.s.setAccessibilityDelegate(new k2(this));
        this.t.setAccessibilityDelegate(new g1(this));
        androidx.fragment.app.r rVar = this.a;
        Intrinsics.checkNotNullParameter(rVar, "context");
        Object systemService = rVar.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
        if (((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            androidx.fragment.app.r rVar2 = this.a;
            Intrinsics.checkNotNullParameter(rVar2, "context");
            Object systemService2 = rVar2.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService2;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager == null) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            androidx.core.view.r0.o0(this.k, true);
            sb.append(this.k.getText());
            sb.append(". ");
            sb.append(this.I.f.u);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public final void p0(String str, String str2, View view) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(Color.parseColor(str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(Color.parseColor(str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (u0(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.d.j.Q;
                str2 = sVar.f;
                view.getBackground().setTint(Color.parseColor(sVar.e));
            }
            androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(str2)));
        }
    }

    public final void q0(ArrayList arrayList) {
        this.i = arrayList;
        this.j.d = arrayList;
        s0(false, this.t, this.d.j.N);
        ArrayList arrayList2 = (ArrayList) this.j.b0();
        if (arrayList2.isEmpty()) {
            r0(arrayList2);
        } else {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.u uVar = this.j;
            uVar.e = 0;
            uVar.notifyDataSetChanged();
            if (!arrayList2.isEmpty()) {
                JSONObject jSONObject = (JSONObject) arrayList2.get(0);
                com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.x;
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.w;
                z0 z0Var = new z0();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
                z0Var.setArguments(bundle);
                z0Var.n = this;
                z0Var.j = jSONObject;
                z0Var.r = aVar;
                z0Var.s = oTPublishersHeadlessSDK;
                this.l = z0Var;
                m0(z0Var);
            }
        }
        View view = this.t;
        view.setSelected(u0(view));
        if (com.onetrust.otpublishers.headless.accessibility.d.k(this.a)) {
            ImageButton imageButton = this.t;
            imageButton.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(this.I.f.v, true, imageButton.isFocused(), u0(this.t), this.d.j.x));
        }
    }

    public final void r0(List<JSONObject> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Name", com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().u);
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.g0.a("JSONException : ", e, 3, "TvSDKListFilter");
        }
        list.add(jSONObject);
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.u uVar = this.j;
        uVar.e = 0;
        uVar.notifyDataSetChanged();
    }

    public final void s0(boolean z, View view, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        boolean z2;
        if (!com.onetrust.otpublishers.headless.accessibility.d.k(this.a)) {
            z2 = z;
        } else if (view instanceof Button) {
            z2 = z;
            view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(this.d.j.q, ((Button) view).getText().toString(), true, z2, u0(view), this.d.j.x));
        } else {
            z2 = z;
            if (view instanceof ImageButton) {
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(this.I.f.v, true, z2, u0(this.t), this.d.j.x));
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(true, view, this.d, false);
                return;
            }
            if (com.onetrust.otpublishers.headless.Internal.d.v(hVar.i) || com.onetrust.otpublishers.headless.Internal.d.v(hVar.j)) {
                return;
            }
            view.getBackground().setTint(Color.parseColor(hVar.i));
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(hVar.j));
                return;
            } else {
                if (view instanceof ImageButton) {
                    androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(hVar.j)));
                    return;
                }
                return;
            }
        }
        if (u0(view)) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(false, view, this.d, true);
                return;
            }
            view.getBackground().setTint(Color.parseColor(this.d.j.Q.e));
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(this.d.j.Q.f));
                return;
            } else {
                if (view instanceof ImageButton) {
                    androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(this.d.j.Q.f)));
                    return;
                }
                return;
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, view, this.d, false);
            return;
        }
        view.getBackground().setTint(Color.parseColor(hVar.b));
        if (view instanceof Button) {
            ((Button) view).setTextColor(Color.parseColor(hVar.f()));
        } else if (view instanceof ImageButton) {
            androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(hVar.f())));
        }
    }

    public final /* synthetic */ boolean t0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        this.h.setImportantForAccessibility(2);
        dismiss();
        return true;
    }

    public final boolean u0(View view) {
        if (view instanceof Button) {
            Button button = (Button) view;
            return v0(button, "A_F", "A") || v0(button, "G_L", "G") || v0(button, "M_R", "M") || v0(button, "S_Z", "S");
        }
        ArrayList arrayList = this.i;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final boolean v0(Button button, String str, String str2) {
        return this.u.contains(str) && button.getText().toString().startsWith(str2);
    }

    public final void w0() {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            this.D.setVisibility(0);
            this.E.setVisibility(0);
            this.F.setVisibility(0);
            this.G.setVisibility(0);
            this.m.setNextFocusLeftId(mi0.d.sdk_list_accessibility_focus_bridge_right);
            this.n.setNextFocusLeftId(mi0.d.sdk_list_accessibility_focus_bridge_right);
            this.o.setNextFocusLeftId(mi0.d.sdk_list_accessibility_focus_bridge_right);
        }
        this.h.setOnKeyListener(this);
        this.o.setOnKeyListener(this);
        this.n.setOnKeyListener(this);
        this.m.setOnKeyListener(this);
        this.t.setOnKeyListener(this);
        this.p.setOnKeyListener(this);
        this.q.setOnKeyListener(this);
        this.r.setOnKeyListener(this);
        this.s.setOnKeyListener(this);
        this.h.setOnFocusChangeListener(this);
        this.o.setOnFocusChangeListener(this);
        this.n.setOnFocusChangeListener(this);
        this.m.setOnFocusChangeListener(this);
        this.t.setOnFocusChangeListener(this);
        this.p.setOnFocusChangeListener(this);
        this.q.setOnFocusChangeListener(this);
        this.r.setOnFocusChangeListener(this);
        this.s.setOnFocusChangeListener(this);
        this.B.setOnFocusChangeListener(this);
        this.B.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.A.setOnFocusChangeListener(this);
        this.D.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.k0(view, z);
            }
        });
        this.E.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.y0(view, z);
            }
        });
        this.F.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.A0(view, z);
            }
        });
        this.G.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.m1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.C0(view, z);
            }
        });
    }

    public final void y0(View view, boolean z) {
        if (z) {
            OTLogger.a("TV_PC_CONTENT", 3, "Forwarding focus to last focused item, called from Button section.");
            this.y = true;
            this.l.a();
        }
    }

    public final /* synthetic */ void z0() {
        this.h.setImportantForAccessibility(1);
    }
}
