package co.ujet.android.app.error;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Keep;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.widgets.UjetProgressBar;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/error/ConnectivityDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ConnectivityDialogFragment extends BaseDialogFragment {
    public static final /* synthetic */ int r = 0;
    public String o;
    public String p;
    public Function0 q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/app/error/ConnectivityDialogFragment$Companion;", "", "", "ARGS_BUTTON_TEXT", "Ljava/lang/String;", "ARGS_DIALOG_MESSAGE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public ConnectivityDialogFragment() {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
    }

    public final void a(FragmentManager fragmentManager) {
        try {
            if (!isAdded() || isRemoving()) {
                return;
            }
            super.dismiss();
        } catch (Exception e) {
            Logger.c("failed to dismiss reconnection dialog: " + e.getMessage(), new Object[0]);
            if (((ConnectivityDialogFragment) (fragmentManager != null ? fragmentManager.findFragmentByTag("Connectivity Dialog Fragment") : null)) != null) {
                super.dismiss();
            }
        }
    }

    public final void dismiss() {
        a(null);
        Function0 function0 = this.q;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("dialog_message");
            if (string == null) {
                string = getString(R.string.ujet_call_network_connection_lost);
            }
            this.o = string;
            String string2 = arguments.getString("button_text");
            if (string2 == null) {
                string2 = getString(R.string.ujet_incall_disconnect);
            }
            this.p = string2;
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_connectivity;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_error_connectivity_issue);
        dialogBuilderImpl.g = 17;
        dialogBuilderImpl.d = -2;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        this.d = this.o;
        this.m = false;
        Q();
        View viewFindViewById = dialogA.findViewById(R.id.confirm);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type co.ujet.android.ui.button.FancyButton");
        FancyButton fancyButton = (FancyButton) viewFindViewById;
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        fancyButton.setText(this.p);
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.error.ConnectivityDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConnectivityDialogFragment.a(this.f$0, view);
            }
        });
        View viewFindViewById2 = dialogA.findViewById(R.id.progressBar);
        UjetProgressBar ujetProgressBar = viewFindViewById2 instanceof UjetProgressBar ? (UjetProgressBar) viewFindViewById2 : null;
        if (ujetProgressBar != null) {
            ujetProgressBar.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(O().getColorPrimary(), BlendModeCompat.SRC_IN));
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

    public static final void a(ConnectivityDialogFragment connectivityDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(connectivityDialogFragment, "this$0");
        connectivityDialogFragment.dismiss();
    }
}
