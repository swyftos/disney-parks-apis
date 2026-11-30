package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h3 extends com.google.android.material.bottomsheet.b implements View.OnKeyListener, View.OnFocusChangeListener {
    public TextView a;
    public androidx.fragment.app.r b;
    public r c;
    public RecyclerView d;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.d f;
    public HashMap g = new HashMap();
    public Button h;
    public Button i;
    public com.onetrust.otpublishers.headless.UI.TVUI.adapter.z j;
    public ImageButton k;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            h3.this.d.removeOnLayoutChangeListener(this);
            if (h3.this.d.getChildCount() > 0) {
                h3.this.d.getChildAt(0).requestFocus();
            }
        }
    }

    public final void a() {
        r rVar = this.c;
        HashMap map = this.g;
        rVar.getClass();
        rVar.l = !map.isEmpty();
        rVar.k = map;
        rVar.t0(false, rVar.C, rVar.f.j.N);
        rVar.n.f = !map.isEmpty();
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var = rVar.n;
        i0Var.g = map;
        i0Var.g0();
        com.onetrust.otpublishers.headless.UI.TVUI.adapter.i0 i0Var2 = rVar.n;
        i0Var2.h = 0;
        i0Var2.notifyDataSetChanged();
        ImageButton imageButton = rVar.C;
        imageButton.setSelected(rVar.v0(imageButton));
        try {
            rVar.S0();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.d0.a(e, new StringBuilder("error while setting first vendor detail,err "), 6, "TVVendorList");
        }
        dismiss();
    }

    public final void h0(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        aVar.setTitle(this.f.f.n);
    }

    public final /* synthetic */ boolean j0(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        this.b = getActivity();
        setStyle(0, mi0.g.OTRightSlideSheetStyle);
        this.e = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.f = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.f3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.h0(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.g3
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.j0(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.fragment.app.r rVar = this.b;
        int i = mi0.e.ot_tv_purpose_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(mi0.d.ot_tv_filter_title);
        this.d = viewInflate.findViewById(mi0.d.ot_tv_filter_list);
        this.i = (Button) viewInflate.findViewById(mi0.d.ot_tv_filter_clear);
        this.h = (Button) viewInflate.findViewById(mi0.d.ot_tv_filter_apply);
        ((LinearLayout) viewInflate.findViewById(mi0.d.ot_tv_filter_layout)).setBackgroundColor(Color.parseColor(this.e.a()));
        this.a.requestFocus();
        this.k = (ImageButton) viewInflate.findViewById(mi0.d.tv_vl_filter_back);
        this.h.setOnKeyListener(this);
        this.i.setOnKeyListener(this);
        this.h.setOnFocusChangeListener(this);
        this.i.setOnFocusChangeListener(this);
        this.k.setOnKeyListener(this);
        this.k.setOnFocusChangeListener(this);
        String strL = this.e.l();
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.h, this.e.j.N);
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, this.i, this.e.j.N);
        this.a.setTextColor(Color.parseColor(strL));
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.e;
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, cVar.j.N, this.k, cVar.l());
        try {
            this.i.setText(this.f.d);
            this.h.setText(this.f.c);
            JSONObject jSONObjectJ = this.e.j(this.b);
            this.a.setText(this.f.f.n);
            if (this.g == null) {
                this.g = new HashMap();
            }
            if (jSONObjectJ != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectJ.optJSONArray("Groups");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                this.j = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.z(com.onetrust.otpublishers.headless.UI.Helper.m.j(jSONArrayOptJSONArray), this.e.l(), this.g, this);
                this.d.setLayoutManager(new LinearLayoutManager(this.b));
                this.d.setAdapter(this.j);
            }
            return viewInflate;
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error while populating VL fields"), 6, "TVVendorListFilter");
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == mi0.d.ot_tv_filter_clear) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.i, this.e.j.N);
        }
        if (view.getId() == mi0.d.ot_tv_filter_apply) {
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, this.h, this.e.j.N);
        }
        if (view.getId() == mi0.d.tv_vl_filter_back) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.e;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar.j.N, this.k, cVar.l());
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.b)) {
            return true;
        }
        if (view.getId() == mi0.d.ot_tv_filter_clear && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.z zVar = this.j;
            HashMap map = new HashMap();
            zVar.getClass();
            zVar.d = new HashMap(map);
            this.j.notifyDataSetChanged();
            this.g = new HashMap();
            com.onetrust.otpublishers.headless.accessibility.d.g(this.b, this.e.j.r);
            return true;
        }
        if (view.getId() == mi0.d.ot_tv_filter_apply && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
            a();
            return true;
        }
        if (view.getId() != mi0.d.tv_vl_filter_back || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        dismiss();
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
        attributes.width = getResources().getDimensionPixelSize(mi0.b.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(this.e.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (com.onetrust.otpublishers.headless.accessibility.d.a(this.b) != null) {
            androidx.core.view.r0.o0(this.a, true);
            this.h.setAccessibilityDelegate(new m3(this));
            this.i.setAccessibilityDelegate(new o3(this));
            this.k.setContentDescription(this.e.r);
            this.k.setAccessibilityDelegate(new q3(this));
            if (com.onetrust.otpublishers.headless.accessibility.d.n(this.b)) {
                com.onetrust.otpublishers.headless.accessibility.d.e(this.b, this.a.getText().toString() + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().f.u);
            }
        }
        this.d.addOnLayoutChangeListener(new a());
    }
}
