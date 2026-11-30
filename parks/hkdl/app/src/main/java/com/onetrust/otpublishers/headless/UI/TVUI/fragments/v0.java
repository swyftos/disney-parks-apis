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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class v0 extends com.google.android.material.bottomsheet.b {
    public Context a;
    public String b;
    public String c;
    public com.onetrust.otpublishers.headless.UI.UIProperty.h d;
    public ImageButton e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f;
    public LinearLayout g;
    public LinearLayout h;

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setStyle(0, nh0.g.b);
        this.a = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.s0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.p2(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.t0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.s2(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.a;
        int i = nh0.e.Q;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, nh0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        q2(viewInflate);
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t2(view);
            }
        });
        return viewInflate;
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
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(this.f.a())));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && ((UiModeManager) t2.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            this.e.setNextFocusDownId(this.h.getId());
            this.h.setFocusableInTouchMode(true);
            this.h.setFocusable(true);
            com.onetrust.otpublishers.headless.accessibility.d.e(this.a, this.c + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().f.u);
        }
    }

    public final /* synthetic */ void p2(DialogInterface dialogInterface) {
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.c)) {
            return;
        }
        aVar.setTitle(this.c);
    }

    public final void q2(View view) {
        this.g = (LinearLayout) view.findViewById(nh0.d.A7);
        this.h = (LinearLayout) view.findViewById(nh0.d.Z3);
        TextView textView = (TextView) view.findViewById(nh0.d.Y3);
        ImageView imageView = (ImageView) view.findViewById(nh0.d.X3);
        this.e = (ImageButton) view.findViewById(nh0.d.C6);
        textView.setText(this.c);
        String str = this.d.i;
        String strL = this.f.l();
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            this.g.setBackgroundColor(Color.parseColor(str));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(strL)) {
            textView.setTextColor(Color.parseColor(strL));
        }
        OTQRCodeUtils.b(this.b, getActivity(), "#00000000", strL, imageView);
        this.g.setBackgroundColor(Color.parseColor(this.f.a()));
        com.onetrust.otpublishers.headless.UI.Helper.j.k(false, this.d, this.e, this.f.l());
        this.e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.u0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                this.a.r2(view2, z);
            }
        });
        this.e.setContentDescription(this.f.r);
        view.findViewById(nh0.d.Z3).setContentDescription(com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().f.t.replace("<X>", textView.getText()));
    }

    public final void r2(View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.Helper.j.k(z, this.d, this.e, this.f.l());
    }

    public final /* synthetic */ boolean s2(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        dismiss();
        return true;
    }

    public final /* synthetic */ void t2(View view) {
        dismiss();
    }
}
