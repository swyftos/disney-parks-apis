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
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/y;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
public final class y extends com.google.android.material.bottomsheet.b {

    @Nullable
    public static com.onetrust.otpublishers.headless.UI.UIProperty.z g;

    @Nullable
    public Context a;

    @Nullable
    public String b;

    @Nullable
    public String c;
    public ImageButton d;
    public LinearLayout e;
    public LinearLayout f;

    public static final void j0(com.onetrust.otpublishers.headless.UI.UIProperty.h hVar, y yVar, String str, View view, boolean z) {
        Intrinsics.checkNotNullParameter(yVar, "this$0");
        if (hVar != null) {
            ImageButton imageButton = yVar.d;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton, str);
        }
    }

    public static final void k0(y yVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(yVar, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(yVar.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(yVar.requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        if (com.onetrust.otpublishers.headless.Internal.d.v(yVar.c)) {
            return;
        }
        aVar.setTitle(yVar.c);
    }

    public static final void l0(y yVar, View view) {
        Intrinsics.checkNotNullParameter(yVar, "this$0");
        yVar.dismiss();
    }

    public static final boolean m0(y yVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(yVar, "this$0");
        if (keyEvent == null || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 23) {
            return false;
        }
        yVar.dismiss();
        return true;
    }

    public final void h0(View view) {
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVar;
        String str;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        View viewFindViewById = view.findViewById(mi0.d.vendor_qrcode_tv_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.e = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(mi0.d.ot_tv_qrcode_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f = (LinearLayout) viewFindViewById2;
        TextView textView = (TextView) view.findViewById(mi0.d.ot_tv_qr_code_vendor_title);
        ImageView imageView = (ImageView) view.findViewById(mi0.d.ot_tv_qr_code_vendor);
        View viewFindViewById3 = view.findViewById(mi0.d.tv_qrcode_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (ImageButton) viewFindViewById3;
        textView.setText(this.c);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = g;
        final com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar != null ? zVar.N : null;
        String str2 = hVar != null ? hVar.i : null;
        final String str3 = (zVar == null || (cVar = zVar.A) == null) ? null : cVar.c;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            LinearLayout linearLayout = this.e;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
                linearLayout = null;
            }
            linearLayout.setBackgroundColor(Color.parseColor(str2));
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
            textView.setTextColor(Color.parseColor(str3));
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (str = this.b) != null) {
            OTQRCodeUtils.b(str, activity, "#00000000", str3, imageView);
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = g;
        linearLayout2.setBackgroundColor(Color.parseColor(zVar2 != null ? zVar2.a : null));
        if (hVar != null) {
            ImageButton imageButton = this.d;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageButton, str3);
        }
        ImageButton imageButton2 = this.d;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.x
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                y.j0(hVar, this, str3, view2, z);
            }
        });
        ImageButton imageButton3 = this.d;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton3 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = g;
        imageButton3.setContentDescription((zVar3 == null || (oVar = zVar3.b0) == null) ? null : oVar.b());
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = g;
        String str4 = zVar4 != null ? zVar4.v : null;
        if (str4 == null || str4.length() == 0) {
            return;
        }
        view.findViewById(mi0.d.ot_tv_qrcode_layout).setContentDescription(StringsKt.replace$default(str4, "<X>", textView.getText().toString(), false, 4, (Object) null));
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setStyle(0, mi0.g.OTRightSlideSheetStyle);
        this.a = getContext();
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.v
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                y.k0(this.a, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.w
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return y.m0(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = this.a;
        if (context == null) {
            return layoutInflater.inflate(mi0.e.ot_tv_vendor_qrcode, viewGroup, false);
        }
        int i = mi0.e.ot_tv_vendor_qrcode;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        h0(viewInflate);
        ImageButton imageButton = this.d;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y.l0(this.a, view);
            }
        });
        return viewInflate;
    }

    public final void onStart() {
        Window window;
        String str;
        super/*androidx.fragment.app.l*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = getResources().getDimensionPixelSize(mi0.b.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = g;
        if (zVar == null || (str = zVar.a) == null) {
            return;
        }
        String strL = com.onetrust.otpublishers.headless.UI.Helper.j.l(str);
        Intrinsics.checkNotNullExpressionValue(strL, "getLighterColor(...)");
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, strL));
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context context = this.a;
        if (context == null || !com.onetrust.otpublishers.headless.accessibility.d.k(context)) {
            return;
        }
        ImageButton imageButton = this.d;
        LinearLayout linearLayout = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLayout");
            linearLayout2 = null;
        }
        imageButton.setNextFocusDownId(linearLayout2.getId());
        LinearLayout linearLayout3 = this.f;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLayout");
            linearLayout3 = null;
        }
        linearLayout3.setFocusableInTouchMode(true);
        LinearLayout linearLayout4 = this.f;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLayout");
        } else {
            linearLayout = linearLayout4;
        }
        linearLayout.setFocusable(true);
        com.onetrust.otpublishers.headless.accessibility.d.e(context, this.c + ". " + com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.g().a());
    }
}
