package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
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
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class r extends com.google.android.material.bottomsheet.b implements View.OnKeyListener, OTVendorUtils.ItemListener, View.OnFocusChangeListener {
    public Button A;
    public Button B;
    public ImageButton C;
    public ArrayList<String> D;
    public String E;
    public boolean G;
    public TextView H;
    public ImageButton I;
    public Button J;
    public View L;
    public View M;
    public View N;
    public View O;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.a Q;
    public androidx.fragment.app.r a;
    public OTPublishersHeadlessSDK b;
    public s c;
    public com.onetrust.otpublishers.headless.Internal.Event.a d;
    public RecyclerView e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.d g;
    public RelativeLayout h;
    public LinearLayout i;
    public ImageView j;
    public boolean l;
    public OTVendorUtils m;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 n;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.c o;
    public View p;
    public View q;
    public TextView r;
    public b3 s;
    public i3 t;
    public Button u;
    public Button v;
    public Button w;
    public Button x;
    public Button y;
    public Button z;
    public HashMap k = new HashMap();
    public String F = OTVendorListMode.IAB;
    public int K = 0;

    public static r R(com.onetrust.otpublishers.headless.Internal.Event.a aVar, s sVar, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, HashMap map, boolean z, boolean z2) {
        r rVar = new r();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        rVar.setArguments(bundle);
        rVar.d = aVar;
        rVar.c = sVar;
        rVar.b = oTPublishersHeadlessSDK;
        rVar.m = oTPublishersHeadlessSDK.getOtVendorUtils();
        rVar.l = z;
        rVar.k = map;
        rVar.F = OTVendorListMode.IAB;
        if (z2) {
            rVar.F = OTVendorListMode.GOOGLE;
        }
        return rVar;
    }

    public static void c0(List list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.e().u);
            jSONObject.put("IS_EMPTY_OBJECT", true);
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.g0.a("JSONException : ", e, 3, "TvSDKListFilter");
        }
        list.add(jSONObject);
    }

    public static /* synthetic */ void k0(View view) {
        view.requestFocus();
        view.sendAccessibilityEvent(8);
        view.sendAccessibilityEvent(32768);
    }

    public final void A0() {
        this.e.scrollToPosition(this.K);
        this.e.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t0();
            }
        }, 500L);
    }

    public final void B0() {
        try {
            if ((this.F.equals(OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE).equalsIgnoreCase(OTVendorListMode.GOOGLE)) {
                this.F = OTVendorListMode.IAB;
                a();
                D0();
                com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.B, this.f.j.N);
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.f.j.N;
                a0(hVar.b, hVar.f());
                return;
            }
            if ((this.F.equals(OTVendorListMode.IAB) ? OTVendorListMode.IAB : OTVendorListMode.GOOGLE).equalsIgnoreCase(OTVendorListMode.IAB)) {
                this.F = OTVendorListMode.GOOGLE;
                a();
                C0();
                com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.B, this.f.j.N);
                com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.f.j.N;
                a0(hVar2.b, hVar2.f());
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.g0.a("onKey: error on setIABVendorData , ", e, 6, "TVVendorList");
        }
    }

    public final void C0() {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.c(this.m, this, this.b, this.a);
        this.o = cVar;
        cVar.I();
        this.e.setAdapter(this.o);
        this.C.setVisibility(8);
        this.r.setText(this.g.d() + EADetailsManagerImpl.TIME_APPENDER + this.f.l);
        this.B.setText(this.f.k);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.B, this.f.j.N);
        JSONObject vendorListUI = this.b.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        S(0, jSONArrayNames.getString(0));
    }

    public final void D0() {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0(this.m, this, this.b, this.l, this.k, this.a);
        this.n = i0Var;
        i0Var.N();
        this.e.setAdapter(this.n);
        if (8 == this.g.g.l) {
            this.C.setVisibility(8);
        } else {
            this.C.setVisibility(0);
        }
        this.r.setText(this.g.d() + EADetailsManagerImpl.TIME_APPENDER + this.f.k);
        this.B.setText(this.f.l);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.B, this.f.j.N);
        z0();
    }

    public final void S(int i, String str) {
        this.K = i;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            if (this.b.getVendorDetails(OTVendorListMode.IAB, str) == null) {
                this.b.reInitVendorArray();
            }
            com.onetrust.otpublishers.headless.Internal.Event.a aVar = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.b;
            b3 b3Var = new b3();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            b3Var.setArguments(bundle);
            b3Var.u = this;
            b3Var.s = oTPublishersHeadlessSDK;
            b3Var.t = oTPublishersHeadlessSDK.getVendorDetails(Integer.parseInt(str));
            b3Var.A = aVar;
            this.s = b3Var;
            V(b3Var);
            return;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            if (this.b.getVendorDetails(OTVendorListMode.GOOGLE, str) == null) {
                this.b.reInitVendorArray();
            }
            com.onetrust.otpublishers.headless.Internal.Event.a aVar2 = this.d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.b;
            i3 i3Var = new i3();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            i3Var.setArguments(bundle2);
            i3Var.i = this;
            i3Var.g = oTPublishersHeadlessSDK2;
            i3Var.h = oTPublishersHeadlessSDK2.getVendorDetails(OTVendorListMode.GOOGLE, str);
            i3Var.l = aVar2;
            this.t = i3Var;
            V(i3Var);
        }
    }

    public final void T(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        aVar.setTitle(this.g.d() + EADetailsManagerImpl.TIME_APPENDER + this.f.k);
    }

    public final void U(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last RV item, called from details and subgroup list items.");
            A0();
        }
    }

    public final void V(Fragment fragment) {
        getChildFragmentManager().r().v(tg0.d.i4, fragment).i((String) null).k();
        fragment.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.i
            public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                this.a.u0(e0Var, aVar);
            }
        });
    }

    public final /* synthetic */ void X(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.s.a0();
        }
    }

    public final void Z(String str, Button button) {
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.E = str;
            this.D.add(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.f.j;
            com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = zVar.Q;
            String str2 = sVar.e;
            String str3 = sVar.f;
            if (com.onetrust.otpublishers.headless.Internal.d.v(zVar.N.d)) {
                b0(str2, str3, button);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(false, button, this.f, true);
            }
        } else {
            this.D.remove(str);
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.f.j.N;
            String str4 = hVar.b;
            String strF = hVar.f();
            if (com.onetrust.otpublishers.headless.Internal.d.v(this.f.j.N.d)) {
                b0(str4, strF, button);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(false, button, this.f, false);
            }
            if (this.D.isEmpty()) {
                this.E = "A_F";
            } else if (!this.D.contains(this.E)) {
                ArrayList<String> arrayList = this.D;
                this.E = arrayList.get(arrayList.size() - 1);
            }
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var = this.n;
            i0Var.k = this.D;
            ArrayList arrayList2 = (ArrayList) i0Var.N();
            if (!arrayList2.isEmpty()) {
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var2 = this.n;
                i0Var2.h = 0;
                i0Var2.notifyDataSetChanged();
                return;
            } else {
                c0(arrayList2);
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var3 = this.n;
                i0Var3.h = 0;
                i0Var3.notifyDataSetChanged();
                S(0, "0");
                return;
            }
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar = this.o;
            cVar.i = this.D;
            ArrayList arrayList3 = (ArrayList) cVar.I();
            if (!arrayList3.isEmpty()) {
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar2 = this.o;
                cVar2.f = 0;
                cVar2.notifyDataSetChanged();
            } else {
                c0(arrayList3);
                com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar3 = this.o;
                cVar3.f = 0;
                cVar3.notifyDataSetChanged();
                S(0, "0");
            }
        }
    }

    public final void a() {
        this.D.clear();
        this.A.setSelected(false);
        this.y.setSelected(false);
        this.z.setSelected(false);
        this.x.setSelected(false);
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.f.j.N;
        b0(hVar.b, hVar.f(), this.x);
        b0(hVar.b, hVar.f(), this.y);
        b0(hVar.b, hVar.f(), this.z);
        b0(hVar.b, hVar.f(), this.A);
    }

    public final void a0(String str, String str2) {
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.f.j.N.d)) {
            b0(str, str2, this.x);
            b0(str, str2, this.y);
            b0(str, str2, this.z);
            b0(str, str2, this.A);
            b0(str, str2, this.C);
            return;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.x, this.f, false);
        com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.y, this.f, false);
        com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.z, this.f, false);
        com.onetrust.otpublishers.headless.UI.Helper.j.g(false, this.A, this.f, false);
        ImageButton imageButton = this.C;
        com.onetrust.otpublishers.headless.UI.Helper.j.g(false, imageButton, this.f, g0(imageButton));
    }

    public final void b0(String str, String str2, View view) {
        if (str == null || str2 == null) {
            return;
        }
        view.getBackground().setTint(Color.parseColor(str));
        if (view instanceof Button) {
            ((Button) view).setTextColor(Color.parseColor(str2));
            return;
        }
        if (view instanceof ImageButton) {
            if (g0(view)) {
                com.onetrust.otpublishers.headless.UI.UIProperty.s sVar = this.f.j.Q;
                str2 = sVar.f;
                view.getBackground().setTint(Color.parseColor(sVar.e));
            }
            androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(str2)));
        }
    }

    public final void e0(boolean z, View view, com.onetrust.otpublishers.headless.UI.UIProperty.h hVar) {
        boolean z2;
        if (!com.onetrust.otpublishers.headless.accessibility.d.k(this.a)) {
            z2 = z;
        } else if (view instanceof Button) {
            z2 = z;
            view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(this.f.j.q, ((Button) view).getText().toString(), true, z2, g0(view), this.f.j.x));
        } else {
            z2 = z;
            if (view instanceof ImageButton) {
                view.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(this.Q.f.v, true, z2, g0(this.C), this.f.j.x));
            }
        }
        if (z2) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(true, view, this.f, false);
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
        if (g0(view)) {
            if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.g(false, view, this.f, true);
                return;
            }
            view.getBackground().setTint(Color.parseColor(this.f.j.Q.e));
            if (view instanceof Button) {
                ((Button) view).setTextColor(Color.parseColor(this.f.j.Q.f));
                return;
            } else {
                if (view instanceof ImageButton) {
                    androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(this.f.j.Q.f)));
                    return;
                }
                return;
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(hVar.d)) {
            com.onetrust.otpublishers.headless.UI.Helper.j.g(false, view, this.f, false);
            return;
        }
        view.getBackground().setTint(Color.parseColor(hVar.b));
        if (view instanceof Button) {
            ((Button) view).setTextColor(Color.parseColor(hVar.f()));
        } else if (view instanceof ImageButton) {
            androidx.core.widget.e.c((ImageButton) view, ColorStateList.valueOf(Color.parseColor(hVar.f())));
        }
    }

    public final boolean f0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        this.j.setImportantForAccessibility(2);
        dismiss();
        return true;
    }

    public final boolean g0(View view) {
        if (view instanceof Button) {
            Button button = (Button) view;
            return h0(button, "A_F", "A") || h0(button, "G_L", "G") || h0(button, "M_R", "M") || h0(button, "S_Z", "S");
        }
        HashMap map = this.k;
        return (map == null || map.isEmpty()) ? false : true;
    }

    public final boolean h0(Button button, String str, String str2) {
        return this.D.contains(str) && button.getText().toString().startsWith(str2);
    }

    public final void i0() {
        this.j.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q0();
            }
        });
        this.j.setContentDescription(this.f.r);
        this.j.setAccessibilityDelegate(new w3(this));
    }

    public final void j0(int i, String str) {
        s sVar = this.c;
        if (sVar != null) {
            sVar.a(i);
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, str, this.f);
        }
    }

    public final void l0(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from Button section.");
            this.G = true;
            y0();
        }
    }

    public final void m0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            i3 i3Var = this.t;
            LinearLayout linearLayout = i3Var.e;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                i3Var.e.requestFocus();
                return;
            }
            Button button = i3Var.b;
            if (button == null || com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) {
                return;
            }
            i3Var.b.requestFocus();
        }
    }

    public final void n0() {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            this.N.setVisibility(0);
            this.O.setVisibility(0);
            this.u.setNextFocusLeftId(tg0.d.W7);
            this.v.setNextFocusLeftId(tg0.d.W7);
            this.w.setNextFocusLeftId(tg0.d.W7);
            this.B.setNextFocusLeftId(tg0.d.W7);
        }
        this.j.setOnKeyListener(this);
        this.w.setOnKeyListener(this);
        this.v.setOnKeyListener(this);
        this.u.setOnKeyListener(this);
        this.C.setOnKeyListener(this);
        this.x.setOnKeyListener(this);
        this.y.setOnKeyListener(this);
        this.z.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.B.setOnKeyListener(this);
        this.j.setOnFocusChangeListener(this);
        this.w.setOnFocusChangeListener(this);
        this.v.setOnFocusChangeListener(this);
        this.u.setOnFocusChangeListener(this);
        this.C.setOnFocusChangeListener(this);
        this.x.setOnFocusChangeListener(this);
        this.y.setOnFocusChangeListener(this);
        this.z.setOnFocusChangeListener(this);
        this.A.setOnFocusChangeListener(this);
        this.B.setOnFocusChangeListener(this);
        this.J.setOnFocusChangeListener(this);
        this.J.setOnKeyListener(this);
        this.I.setOnKeyListener(this);
        this.I.setOnFocusChangeListener(this);
        this.L.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.U(view, z);
            }
        });
        this.M.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.l0(view, z);
            }
        });
        this.N.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.o0(view, z);
            }
        });
        this.O.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.r0(view, z);
            }
        });
    }

    public final void o0(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item, called from RV item section.");
            this.G = true;
            y0();
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        this.a = getActivity();
        this.f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.g = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
        this.Q = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g();
        this.D = new ArrayList<>();
        this.E = "A_F";
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.T(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.f0(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x029d A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x02a1 A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:38:0x02a7 A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x02c0 A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0338 A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x033c A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0343 A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x035d A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0373  */
    /* JADX WARN: Code duplicated, block: B:65:0x0374 A[Catch: JSONException -> 0x023c, TryCatch #0 {JSONException -> 0x023c, blocks: (B:18:0x021f, B:20:0x022e, B:22:0x0236, B:26:0x0244, B:30:0x0261, B:32:0x026c, B:34:0x0280, B:44:0x02d0, B:47:0x02dc, B:49:0x02e7, B:51:0x02fb, B:55:0x0326, B:67:0x0389, B:73:0x0395, B:75:0x039e, B:77:0x03b5, B:79:0x03c6, B:80:0x03c9, B:82:0x03d3, B:76:0x03a9, B:54:0x0322, B:48:0x02e2, B:56:0x0338, B:58:0x033c, B:60:0x0349, B:62:0x035d, B:66:0x0378, B:65:0x0374, B:59:0x0343, B:31:0x0267, B:35:0x029d, B:37:0x02a1, B:39:0x02ac, B:41:0x02c0, B:38:0x02a7, B:25:0x023f), top: B:86:0x021f }] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        androidx.fragment.app.r rVar = this.a;
        int i = tg0.e.Y;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, tg0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(tg0.d.p6);
        this.e = recyclerViewFindViewById;
        recyclerViewFindViewById.setHasFixedSize(true);
        this.e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.h = (RelativeLayout) viewInflate.findViewById(tg0.d.e7);
        this.i = (LinearLayout) viewInflate.findViewById(tg0.d.V5);
        this.j = (ImageView) viewInflate.findViewById(tg0.d.g4);
        this.r = (TextView) viewInflate.findViewById(tg0.d.f7);
        this.u = (Button) viewInflate.findViewById(tg0.d.U5);
        this.v = (Button) viewInflate.findViewById(tg0.d.T5);
        this.w = (Button) viewInflate.findViewById(tg0.d.W5);
        this.C = (ImageButton) viewInflate.findViewById(tg0.d.k4);
        this.x = (Button) viewInflate.findViewById(tg0.d.A3);
        this.y = (Button) viewInflate.findViewById(tg0.d.C3);
        this.z = (Button) viewInflate.findViewById(tg0.d.E3);
        this.A = (Button) viewInflate.findViewById(tg0.d.G3);
        this.B = (Button) viewInflate.findViewById(tg0.d.r6);
        this.p = viewInflate.findViewById(tg0.d.h4);
        this.q = viewInflate.findViewById(tg0.d.j4);
        this.J = (Button) viewInflate.findViewById(tg0.d.d4);
        this.I = (ImageButton) viewInflate.findViewById(tg0.d.c4);
        this.H = (TextView) viewInflate.findViewById(tg0.d.J3);
        this.L = viewInflate.findViewById(tg0.d.X7);
        this.N = viewInflate.findViewById(tg0.d.V7);
        this.M = viewInflate.findViewById(tg0.d.W7);
        this.O = viewInflate.findViewById(tg0.d.Z7);
        n0();
        String strA = this.f.a();
        String strL = this.f.l();
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2 = this.f.j.N;
        String str = hVar2.b;
        String strF = hVar2.f();
        com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar2, this.u);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.f.j.L, this.v);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(this.f.j.M, this.w);
        com.onetrust.otpublishers.headless.UI.Helper.j.f(hVar2, this.B);
        this.h.setBackgroundColor(Color.parseColor(strA));
        this.i.setBackgroundColor(Color.parseColor(strA));
        this.e.setBackgroundColor(Color.parseColor(this.f.j.Q.a));
        this.r.setTextColor(Color.parseColor(strL));
        a0(str, strF);
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar2, this.j, this.f.l());
        this.p.setBackgroundColor(Color.parseColor(strL));
        this.q.setBackgroundColor(Color.parseColor(strL));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.f;
        com.onetrust.otpublishers.headless.UI.Helper.d dVar2 = cVar.q;
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar2, this.I, cVar.l());
        this.I.setVisibility(dVar2.o);
        this.H.setVisibility(dVar2.o);
        if (dVar2.o == 0 && !com.onetrust.otpublishers.headless.Internal.d.v(dVar2.e())) {
            this.I.setContentDescription(dVar2.e());
            this.H.setText(dVar2.e());
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(dVar2.e())) {
            this.J.setText(dVar2.e());
            if (com.onetrust.otpublishers.headless.Internal.b.b(dVar2.r.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.f(dVar2.r, this.J);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.c(this.J, dVar2.f(), this.f.a());
            }
        }
        this.J.setVisibility(dVar2.s);
        this.H.setTextColor(Color.parseColor(this.f.l()));
        try {
            this.r.setVisibility(0);
            if (this.v.getVisibility() == 8 && this.w.getVisibility() == 8) {
                this.p.setVisibility(8);
            } else {
                this.p.setVisibility(0);
            }
            androidx.fragment.app.r rVar2 = this.a;
            SharedPreferences sharedPreferences = rVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar2, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                    } else {
                        z = false;
                        hVar = null;
                    }
                    aVar = null;
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
            SharedPreferences sharedPreferences2 = rVar2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar2);
                    String strP2 = dVar3.p(string2);
                    if (strP2 == null) {
                        strP2 = dVar3.o();
                    }
                    sb.append(strP2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar2.getSharedPreferences(sb.toString(), 0));
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar2);
                        strP = dVar.p(string3);
                        if (strP != null) {
                            strP = dVar.o();
                        }
                        sb2.append(strP);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar2.getSharedPreferences(sb2.toString(), 0));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(rVar2);
                    strP = dVar.p(string4);
                    if (strP != null) {
                        strP = dVar.o();
                    }
                    sb3.append(strP);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, rVar2.getSharedPreferences(sb3.toString(), 0));
                }
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.B.setVisibility(0);
                this.q.setVisibility(0);
            } else {
                this.B.setVisibility(8);
                this.q.setVisibility(8);
            }
            this.j.setNextFocusUpId(tg0.d.g4);
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
                D0();
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
                C0();
            }
            return viewInflate;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("error while populating VL fields"), 6, "TVVendorList");
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == tg0.d.U5) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.u, this.f.j.N);
        }
        if (view.getId() == tg0.d.W5) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.w, this.f.j.M);
        }
        if (view.getId() == tg0.d.T5) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.v, this.f.j.L);
        }
        if (view.getId() == tg0.d.A3) {
            e0(z, this.x, this.f.j.N);
        }
        if (view.getId() == tg0.d.C3) {
            e0(z, this.y, this.f.j.N);
        }
        if (view.getId() == tg0.d.E3) {
            e0(z, this.z, this.f.j.N);
        }
        if (view.getId() == tg0.d.G3) {
            e0(z, this.A, this.f.j.N);
        }
        if (view.getId() == tg0.d.r6) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.B, this.f.j.N);
        }
        if (view.getId() == tg0.d.k4) {
            e0(z, this.C, this.f.j.N);
        }
        if (view.getId() == tg0.d.g4) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.f;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar.j.N, this.j, cVar.l());
        }
        if (view.getId() == tg0.d.d4) {
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = this.f.q.r;
            if (com.onetrust.otpublishers.headless.Internal.b.b(hVar.h)) {
                com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.J, hVar);
            } else {
                com.onetrust.otpublishers.headless.UI.Helper.j.j(z, this.J, hVar, this.f.q.f(), this.f.a());
            }
        }
        if (view.getId() == tg0.d.c4) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar2 = this.f;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar2.j.N, this.I, cVar2.l());
        }
    }

    @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
    public final void onItemClick(String str, boolean z) {
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar;
        i3 i3Var;
        b3 b3Var;
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.a)) {
            return true;
        }
        if (view.getId() == tg0.d.g4 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            this.j.setImportantForAccessibility(2);
            dismiss();
            return true;
        }
        if (view.getId() == tg0.d.U5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            j0(33, OTConsentInteractionType.VENDOR_LIST_CONFIRM);
            return true;
        }
        if ((view.getId() == tg0.d.T5 || view.getId() == tg0.d.W5 || view.getId() == tg0.d.U5) && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 24) {
            if (this.G) {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.F) && (b3Var = this.s) != null) {
                    b3Var.a0();
                }
                if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F) && (i3Var = this.t) != null) {
                    LinearLayout linearLayout = i3Var.e;
                    if (linearLayout == null || linearLayout.getVisibility() != 0) {
                        Button button = i3Var.b;
                        if (button != null && !com.onetrust.otpublishers.headless.Internal.d.v(button.getText().toString())) {
                            i3Var.b.requestFocus();
                        }
                    } else {
                        i3Var.e.requestFocus();
                    }
                }
            } else {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
                    this.n.notifyDataSetChanged();
                }
                if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F) && (cVar = this.o) != null) {
                    cVar.notifyDataSetChanged();
                }
            }
            return true;
        }
        if (view.getId() == tg0.d.T5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            j0(31, OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL);
            return true;
        }
        if (view.getId() == tg0.d.W5 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            j0(32, OTConsentInteractionType.VENDOR_LIST_REJECT_ALL);
            return true;
        }
        if (view.getId() == tg0.d.k4 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            HashMap map = this.k;
            h3 h3Var = new h3();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            h3Var.setArguments(bundle);
            h3Var.c = this;
            h3Var.g = map;
            h3Var.show(getChildFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            return true;
        }
        if (view.getId() == tg0.d.d4 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING, this.f);
            return true;
        }
        if (view.getId() == tg0.d.c4 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.Helper.j.e(getActivity(), this.b, this.d, OTConsentInteractionType.VENDOR_LIST_CLOSE, this.f);
            return true;
        }
        if (view.getId() == tg0.d.A3 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Z("A_F", this.x);
        }
        if (view.getId() == tg0.d.C3 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Z("G_L", this.y);
        }
        if (view.getId() == tg0.d.E3 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Z("M_R", this.z);
        }
        if (view.getId() == tg0.d.G3 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            Z("S_Z", this.A);
        }
        if (view.getId() != tg0.d.r6 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        B0();
        return false;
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
        window.setWindowAnimations(tg0.g.a);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(this.f.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (com.onetrust.otpublishers.headless.accessibility.d.a(this.a) == null) {
            return;
        }
        androidx.core.view.r0.o0(this.r, true);
        androidx.fragment.app.r rVar = this.a;
        Intrinsics.checkNotNullParameter(rVar, "context");
        Object systemService = rVar.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
        boolean z = ((UiModeManager) systemService).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.f.j;
        String str = zVar.q;
        String str2 = zVar.x;
        Button button = this.x;
        button.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "A_F", z, button.isFocused(), g0(this.x), str2));
        Button button2 = this.y;
        button2.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "G_L", z, button2.isFocused(), g0(this.y), str2));
        Button button3 = this.z;
        button3.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "M_R", z, button3.isFocused(), g0(this.z), str2));
        Button button4 = this.A;
        button4.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.c(str, "S_Z", z, button4.isFocused(), g0(this.A), str2));
        ImageButton imageButton = this.C;
        imageButton.setContentDescription(com.onetrust.otpublishers.headless.accessibility.d.d(this.Q.f.v, z, imageButton.isFocused(), g0(this.C), str2));
        ImageButton imageButton2 = this.C;
        imageButton2.setSelected(g0(imageButton2));
        i0();
        this.v.setAccessibilityDelegate(new y3(this));
        this.w.setAccessibilityDelegate(new a4(this));
        this.u.setAccessibilityDelegate(new c4(this));
        this.J.setAccessibilityDelegate(new e4(this));
        this.I.setAccessibilityDelegate(new g4(this));
        this.B.setAccessibilityDelegate(new i4(this));
        this.x.setAccessibilityDelegate(new k4(this));
        this.y.setAccessibilityDelegate(new m4(this));
        this.z.setAccessibilityDelegate(new q4(this));
        this.A.setAccessibilityDelegate(new s3(this));
        this.C.setAccessibilityDelegate(new u3(this));
        androidx.fragment.app.r rVar2 = this.a;
        Intrinsics.checkNotNullParameter(rVar2, "context");
        Object systemService2 = rVar2.getSystemService("uimode");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
        if (((UiModeManager) systemService2).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            androidx.fragment.app.r rVar3 = this.a;
            Intrinsics.checkNotNullParameter(rVar3, "context");
            Object systemService3 = rVar3.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService3;
            if (!accessibilityManager.isEnabled()) {
                accessibilityManager = null;
            }
            if (accessibilityManager == null) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            StringBuilder sb = new StringBuilder();
            androidx.core.view.r0.o0(this.r, true);
            sb.append(this.r.getText());
            sb.append(". ");
            sb.append(this.Q.f.u);
            accessibilityEventObtain.setContentDescription(sb);
            accessibilityEventObtain.getText().add(sb);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public final /* synthetic */ void p0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.s.f0();
        }
    }

    public final /* synthetic */ void q0() {
        this.j.setImportantForAccessibility(1);
    }

    public final void r0(View view, boolean z) {
        if (z) {
            OTLogger.a("TVVendorList", 3, "Forwarding focus to last focused item in filter section.");
            w0();
        }
    }

    public final /* synthetic */ void s0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.t.a();
        }
    }

    public final /* synthetic */ void t0() {
        View viewFindViewByPosition = this.e.getLayoutManager().findViewByPosition(this.K);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.sendAccessibilityEvent(8);
        }
    }

    public final /* synthetic */ void u0(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        if (aVar.compareTo(androidx.lifecycle.u.a.ON_RESUME) == 0) {
            this.w.clearFocus();
            this.v.clearFocus();
            this.u.clearFocus();
        }
    }

    public final void v0() {
        if (this.E.equals("A_F")) {
            this.x.requestFocus();
            return;
        }
        if (this.E.equals("G_L")) {
            this.y.requestFocus();
        } else if (this.E.equals("M_R")) {
            this.z.requestFocus();
        } else if (this.E.equals("S_Z")) {
            this.A.requestFocus();
        }
    }

    public final void w0() {
        final Button button;
        if (this.E.equals("A_F")) {
            button = this.x;
        } else if (this.E.equals("G_L")) {
            button = this.y;
        } else if (this.E.equals("M_R")) {
            button = this.z;
        } else {
            button = this.E.equals("S_Z") ? this.A : null;
        }
        if (button != null) {
            androidx.core.view.r0.v0(button, 1);
            button.postDelayed(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.e
                @Override // java.lang.Runnable
                public final void run() {
                    r.k0(button);
                }
            }, 300L);
        }
    }

    public final void x0() {
        this.G = true;
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            this.s.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.p
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    this.a.X(e0Var, aVar);
                }
            });
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            this.t.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.q
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    this.a.m0(e0Var, aVar);
                }
            });
        }
        this.w.clearFocus();
        this.v.clearFocus();
        this.u.clearFocus();
    }

    public final void y0() {
        this.G = true;
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.F)) {
            this.s.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.f
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    this.a.p0(e0Var, aVar);
                }
            });
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F)) {
            this.t.getLifecycle().a(new androidx.lifecycle.b0() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.g
                public final void onStateChanged(androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
                    this.a.s0(e0Var, aVar);
                }
            });
        }
        this.w.clearFocus();
        this.v.clearFocus();
        this.u.clearFocus();
    }

    public final void z0() {
        JSONObject vendorsByPurpose = this.l ? this.m.getVendorsByPurpose(this.k, this.b.getVendorListUI(OTVendorListMode.IAB)) : this.b.getVendorListUI(OTVendorListMode.IAB);
        if (vendorsByPurpose == null || vendorsByPurpose.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorsByPurpose.names();
        Objects.requireNonNull(jSONArrayNames);
        S(0, jSONArrayNames.getString(0));
    }

    public final void a(int i) {
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.c cVar;
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var;
        if (i == 24) {
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.F) && (i0Var = this.n) != null) {
                i0Var.notifyDataSetChanged();
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.F) && (cVar = this.o) != null) {
                cVar.notifyDataSetChanged();
            }
        }
        if (i == 22) {
            this.u.requestFocus();
        }
    }
}
