package co.ujet.android.app.common;

import android.app.Dialog;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.common.util.DialogUtil;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/common/DialogBuilderImpl;", "Lco/ujet/android/app/common/DialogBuilder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class DialogBuilderImpl extends DialogBuilder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogBuilderImpl(BaseDialogFragment baseDialogFragment, UjetStyle ujetStyle) {
        super(baseDialogFragment, ujetStyle);
        Intrinsics.checkNotNullParameter(baseDialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00eb A[PHI: r0 r1
  0x00eb: PHI (r0v6 android.view.View) = (r0v5 android.view.View), (r0v10 android.view.View) binds: [B:32:0x00e9, B:22:0x00d1] A[DONT_GENERATE, DONT_INLINE]
  0x00eb: PHI (r1v6 android.view.ViewGroup) = (r1v5 android.view.ViewGroup), (r1v13 android.view.ViewGroup) binds: [B:32:0x00e9, B:22:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // co.ujet.android.app.common.DialogBuilder
    public final Dialog a() {
        View viewInflate;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Window window;
        WindowManager.LayoutParams attributes;
        ViewGroup viewGroup3;
        Resources resources = this.a.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "dialogFragment.resources");
        ViewGroup viewGroup4 = (ViewGroup) this.l.findViewById(R.id.custom_view_container);
        BaseDialogFragment baseDialogFragment = this.a;
        String str = this.e;
        String str2 = this.f;
        baseDialogFragment.l = viewGroup4;
        baseDialogFragment.c = str;
        baseDialogFragment.d0();
        baseDialogFragment.d = str2;
        baseDialogFragment.m = false;
        baseDialogFragment.Q();
        LinearLayout linearLayout = (LinearLayout) this.l.findViewById(R.id.content_view_container);
        linearLayout.setBackground(DesignUtil.createRoundedRectangleDrawable(this.b.getDialogBackgroundColor(), this.b.getColor(co.ujet.android.ui.R.color.ujet_white), 0, this.b.getButtonRadius()));
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = this.c;
        int i = this.d;
        layoutParams2.height = i;
        int i2 = this.g;
        layoutParams2.gravity = i2;
        if (i2 == 80 && i != -1) {
            layoutParams2.bottomMargin = (int) resources.getDimension(co.ujet.android.ui.R.dimen.ujet_margin);
        } else if (i2 == 48 && i != -1) {
            layoutParams2.topMargin = (int) resources.getDimension(co.ujet.android.ui.R.dimen.ujet_margin);
        }
        int i3 = this.i;
        if (i3 > 0) {
            this.a.i = i3;
            layoutParams2.topMargin = (int) resources.getDimension(co.ujet.android.ui.R.dimen.ujet_margin);
            this.l.findViewById(R.id.exit).setVisibility(0);
        } else {
            this.l.findViewById(R.id.exit).setVisibility(8);
        }
        if (this.k != 0) {
            viewInflate = LayoutInflater.from(this.m).inflate(this.k, viewGroup4, false);
            BaseDialogFragment baseDialogFragment2 = this.a;
            View view = baseDialogFragment2.k;
            if (view != null && (viewGroup3 = baseDialogFragment2.l) != null) {
                viewGroup3.removeView(view);
            }
            baseDialogFragment2.k = viewInflate;
            viewGroup = baseDialogFragment2.l;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        } else {
            viewInflate = this.j;
            if (viewInflate != null) {
                BaseDialogFragment baseDialogFragment3 = this.a;
                View view2 = baseDialogFragment3.k;
                if (view2 != null && (viewGroup2 = baseDialogFragment3.l) != null) {
                    viewGroup2.removeView(view2);
                }
                baseDialogFragment3.k = viewInflate;
                viewGroup = baseDialogFragment3.l;
                if (viewGroup != null) {
                    viewGroup.addView(viewInflate);
                }
            }
        }
        Dialog dialog = new Dialog(this.m);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(this.h);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setContentView(this.l);
        Window window2 = dialog.getWindow();
        FragmentActivity activity = this.a.getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            if ((attributes.flags & 524288) > 0) {
                DisplayMetrics displayMetrics = DesignUtil.getDisplayMetrics(this.m);
                if (window2 != null) {
                    window2.setLayout(displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
            } else if (window2 != null) {
                window2.setLayout(-1, -1);
            }
        }
        if (window2 != null) {
            window2.setBackgroundDrawableResource(android.R.drawable.screen_background_dark_transparent);
        }
        DialogUtil.a(window2);
        return dialog;
    }
}
