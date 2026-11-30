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
import androidx.appcompat.view.ContextThemeWrapper;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class K extends BottomSheetDialogFragment {
    public Context a;
    public String b;
    public String c;
    public C0202c d;
    public ImageButton e;
    public com.onetrust.otpublishers.headless.UI.TVUI.datautils.c f;
    public LinearLayout g;
    public LinearLayout h;

    public final /* synthetic */ void a(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.c)) {
            return;
        }
        bottomSheetDialog.setTitle(this.c);
    }

    public final /* synthetic */ void b(View view) {
        dismiss();
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setStyle(0, R.style.OTRightSlideSheetStyle);
        this.a = getContext();
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.K$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.K$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.a(dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.a;
        int i = R.layout.ot_tv_vendor_qrcode;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        a(viewInflate);
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.K$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(view);
            }
        });
        return viewInflate;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        if (getDialog() == null || (window = getDialog().getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = getResources().getDimensionPixelSize(R.dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(R.style.OTRightDialogAnimation);
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(this.f.a())));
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
        if (accessibilityManager != null && ((UiModeManager) C0180h.a(context, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            this.e.setNextFocusDownId(this.h.getId());
            this.h.setFocusableInTouchMode(true);
            this.h.setFocusable(true);
            com.onetrust.otpublishers.headless.accessibility.a.a(this.a, this.c + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().f.u);
        }
    }

    public final /* synthetic */ boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 23) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void a(View view) {
        this.g = (LinearLayout) view.findViewById(R.id.vendor_qrcode_tv_layout);
        this.h = (LinearLayout) view.findViewById(R.id.ot_tv_qrcode_layout);
        TextView textView = (TextView) view.findViewById(R.id.ot_tv_qr_code_vendor_title);
        ImageView imageView = (ImageView) view.findViewById(R.id.ot_tv_qr_code_vendor);
        this.e = (ImageButton) view.findViewById(R.id.tv_qrcode_back);
        textView.setText(this.c);
        String str = this.d.i;
        String strC = this.f.c();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            this.g.setBackgroundColor(Color.parseColor(str));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(strC)) {
            textView.setTextColor(Color.parseColor(strC));
        }
        OTQRCodeUtils.a(this.b, getActivity(), "#00000000", strC, imageView);
        this.g.setBackgroundColor(Color.parseColor(this.f.a()));
        C0202c c0202c = this.d;
        ImageButton imageButton = this.e;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.f;
        boolean z = com.onetrust.otpublishers.headless.UI.Helper.i.a;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton, cVar.c());
        this.e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.K$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z2) {
                this.f$0.a(view2, z2);
            }
        });
        this.e.setContentDescription(this.f.r);
        view.findViewById(R.id.ot_tv_qrcode_layout).setContentDescription(com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b().f.t.replace("<X>", textView.getText()));
    }

    public final void a(View view, boolean z) {
        C0202c c0202c = this.d;
        ImageButton imageButton = this.e;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVar = this.f;
        boolean z2 = com.onetrust.otpublishers.headless.UI.Helper.i.a;
        com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, cVar.c());
    }
}
