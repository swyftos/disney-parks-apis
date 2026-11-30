package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class n3 extends com.google.android.material.bottomsheet.b implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d, View.OnFocusChangeListener {
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public Context d;
    public JSONObject e;
    public LinearLayout f;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c g;
    public ImageButton h;

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a() {
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setStyle(0, nh0.g.b);
        this.d = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.k3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.p2(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.l3
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.r2(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.d;
        int i = nh0.e.u;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, nh0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        q2(viewInflate);
        s2();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (view.getId() == nh0.d.s6) {
            com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.g;
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, cVar.j.N, this.h, cVar.l());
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
        attributes.width = getResources().getDimensionPixelSize(nh0.b.b);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(nh0.g.a);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(this.g.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.d;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && ((UiModeManager) t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            this.b.setFocusable(true);
            this.b.setFocusableInTouchMode(true);
        }
    }

    public final /* synthetic */ void p2(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
    }

    public final void q2(View view) {
        this.a = (TextView) view.findViewById(nh0.d.Y5);
        this.b = (TextView) view.findViewById(nh0.d.B5);
        this.c = view.findViewById(nh0.d.O6);
        this.f = (LinearLayout) view.findViewById(nh0.d.n6);
        this.h = (ImageButton) view.findViewById(nh0.d.s6);
        this.c.setHasFixedSize(true);
        this.c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.h.setOnFocusChangeListener(this);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.t2(view2);
            }
        });
    }

    public final /* synthetic */ boolean r2(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void s(int i, boolean z, boolean z2) {
    }

    public final void s2() {
        JSONArray jSONArray;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarH = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.h();
        this.g = cVarH;
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.d, this.a, cVarH.p);
        androidx.core.view.q0.m0(this.a, true);
        Context context = this.d;
        TextView textView = this.b;
        JSONObject jSONObject = this.e;
        com.onetrust.otpublishers.headless.UI.Helper.m.z(context, textView, !com.onetrust.otpublishers.headless.Internal.d.v(jSONObject.optString("GroupNameOTT")) ? jSONObject.optString("GroupNameOTT") : jSONObject.optString("GroupName"));
        androidx.core.view.q0.m0(this.b, true);
        this.h.setVisibility(0);
        this.h.setContentDescription(this.g.r);
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.g;
        String strL = cVar.l();
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = cVar.j;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = zVar.z;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = zVar.H;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar2.a.b)) {
            this.a.setTextSize(Float.parseFloat(cVar2.a.b));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar3.a.b)) {
            this.b.setTextSize(Float.parseFloat(cVar3.a.b));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar2.c)) {
            this.a.setTextColor(Color.parseColor(strL));
        } else {
            this.a.setTextColor(Color.parseColor(cVar2.c));
        }
        if (com.onetrust.otpublishers.headless.Internal.d.v(cVar3.c)) {
            this.b.setTextColor(Color.parseColor(strL));
        } else {
            this.b.setTextColor(Color.parseColor(cVar3.c));
        }
        this.f.setBackgroundColor(Color.parseColor(cVar.a()));
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, cVar.j.N, this.h, cVar.l());
        this.h.setNextFocusDownId(nh0.d.X5);
        if (this.e.has("IabIllustrations")) {
            try {
                jSONArray = this.e.getJSONArray("IabIllustrations");
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.b0.a(e, new StringBuilder("Error on parsing iab illustrations. Error = "), 6, "TVIllustration");
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null || com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
            return;
        }
        String strL2 = this.g.l();
        this.b.setTextColor(Color.parseColor(strL2));
        this.c.setAdapter(new com.onetrust.otpublishers.headless.UI.TVUI.adapter.d(this.d, strL2, jSONArray));
    }

    public final /* synthetic */ void t2(View view) {
        dismiss();
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a(int i) {
    }
}
