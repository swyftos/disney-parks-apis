package co.ujet.android.app.error;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/error/ResizeTextDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ResizeTextDialogFragment extends BaseDialogFragment {
    public static final /* synthetic */ int p = 0;
    public String o;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/error/ResizeTextDialogFragment$Companion;", "", "", "ARGS_DIALOG_MESSAGE", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public ResizeTextDialogFragment() {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        a(null);
    }

    public final void a(FragmentManager fragmentManager) {
        try {
            if (!isAdded() || isRemoving()) {
                return;
            }
            super.dismiss();
        } catch (Exception e) {
            Logger.c("failed to dismiss reconnection dialog: " + e.getMessage(), new Object[0]);
            if (((ResizeTextDialogFragment) (fragmentManager != null ? fragmentManager.findFragmentByTag("Resize Text Dialog Fragment") : null)) != null) {
                super.dismiss();
            }
        }
    }

    public final void dismiss() {
        a(null);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("dialog_message");
            if (string == null) {
                string = getString(R.string.ujet_greeting_navigation_title);
            }
            this.o = string;
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        int iDpToPx = (context == null || ResizeTextAccessibilityUtil.INSTANCE.isFontSizeExceededLimit(context)) ? -2 : DesignUtil.getDisplayMetrics(context).widthPixels - ((int) DesignUtil.dpToPx(context, context.getResources().getDimension(co.ujet.android.ui.R.dimen.ujet_picker_layout_margin)));
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_resize_text;
        dialogBuilderImpl.g = 17;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.c = iDpToPx;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        this.d = this.o;
        this.m = true;
        Q();
        View viewFindViewById = dialogA.findViewById(R.id.dialog_layout_view);
        LinearLayout linearLayout = viewFindViewById instanceof LinearLayout ? (LinearLayout) viewFindViewById : null;
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(O().getDividerBackgroundColor());
        }
        return dialogA;
    }

    public final void show(FragmentManager fragmentManager, String str) {
        Intrinsics.checkNotNullParameter(fragmentManager, "manager");
        Dialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing() || isRemoving()) {
            super.show(fragmentManager, str);
        }
    }
}
