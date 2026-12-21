package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/C;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C extends BottomSheetDialogFragment {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u g;
    public Context a;
    public String b;
    public String c;
    public ImageButton d;
    public LinearLayout e;
    public LinearLayout f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    public static final void a(C c, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(c, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ?? r3 = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) c.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(c.requireActivity(), (BottomSheetDialog) r3);
        }
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        if (com.onetrust.otpublishers.headless.Internal.d.a(c.c)) {
            return;
        }
        r3.setTitle(c.c);
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setStyle(0, R$style.OTRightSlideSheetStyle);
        this.a = getContext();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.C$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.C$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return C.a(dialogOnCreateDialog, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.a;
        if (context == null) {
            return layoutInflater.inflate(R$layout.ot_tv_vendor_qrcode, viewGroup, false);
        }
        int i = R$layout.ot_tv_vendor_qrcode;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        a(viewInflate);
        ImageButton imageButton = this.d;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.C$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C.a(this.f$0, view);
            }
        });
        return viewInflate;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final void onStart() {
        Window window;
        String str;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a ? 8388611 : 8388613;
        attributes.width = getResources().getDimensionPixelSize(R$dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(window);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = g;
        if (uVar == null || (str = uVar.a) == null) {
            return;
        }
        String strA = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str);
        Intrinsics.checkNotNullExpressionValue(strA, "getLighterColor(...)");
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, strA));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, this.a);
        ImageButton imageButton = this.d;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton, R$id.tv_qrcode_back);
        Context context = this.a;
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.a.c(context)) {
            return;
        }
        ImageButton imageButton2 = this.d;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton2 = null;
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLayout");
            linearLayout = null;
        }
        imageButton2.setNextFocusDownId(linearLayout.getId());
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLayout");
            linearLayout2 = null;
        }
        linearLayout2.setFocusableInTouchMode(true);
        LinearLayout linearLayout3 = this.f;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLayout");
            linearLayout3 = null;
        }
        linearLayout3.setFocusable(true);
        String str = this.c;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = g;
        com.onetrust.otpublishers.headless.accessibility.a.a(context, str + ". " + (uVar != null ? uVar.n() : null));
    }

    public static final boolean a(Dialog dialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dialog.dismiss();
        return true;
    }

    public static final void a(C c, View view) {
        Intrinsics.checkNotNullParameter(c, "this$0");
        c.dismiss();
    }

    public final void a(View view) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVar;
        String str;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c;
        View viewFindViewById = view.findViewById(R$id.vendor_qrcode_tv_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.e = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.ot_tv_qrcode_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f = (LinearLayout) viewFindViewById2;
        TextView textView = (TextView) view.findViewById(R$id.ot_tv_qr_code_vendor_title);
        ImageView imageView = (ImageView) view.findViewById(R$id.ot_tv_qr_code_vendor);
        View viewFindViewById3 = view.findViewById(R$id.tv_qrcode_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (ImageButton) viewFindViewById3;
        textView.setText(this.c);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = g;
        final C0150c c0150c = uVar != null ? uVar.L : null;
        String str2 = c0150c != null ? c0150c.i : null;
        final String str3 = (uVar == null || (c = uVar.y) == null) ? null : c.c;
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str2)) {
            LinearLayout linearLayout = this.e;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                linearLayout = null;
            }
            linearLayout.setBackgroundColor(Color.parseColor(str2));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(str3)) {
            textView.setTextColor(Color.parseColor(str3));
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (str = this.b) != null) {
            OTQRCodeUtils.a(str, activity, "#00000000", str3, imageView);
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout2 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = g;
        linearLayout2.setBackgroundColor(Color.parseColor(uVar2 != null ? uVar2.a : null));
        if (c0150c != null) {
            ImageButton imageButton = this.d;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, (ImageView) imageButton, str3);
        }
        ImageButton imageButton2 = this.d;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.C$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                C.a(c0150c, this, str3, view2, z);
            }
        });
        ImageButton imageButton3 = this.d;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = g;
        imageButton3.setContentDescription((uVar3 == null || (jVar = uVar3.Z) == null) ? null : jVar.b());
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar4 = g;
        String str4 = uVar4 != null ? uVar4.t : null;
        if (str4 == null || str4.length() == 0) {
            return;
        }
        view.findViewById(R$id.ot_tv_qrcode_layout).setContentDescription(StringsKt.replace$default(str4, "<X>", textView.getText().toString(), false, 4, (Object) null));
    }

    public static final void a(C0150c c0150c, C c, String str, View view, boolean z) {
        Intrinsics.checkNotNullParameter(c, "this$0");
        if (c0150c != null) {
            ImageButton imageButton = c.d;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton, str);
        }
    }
}
