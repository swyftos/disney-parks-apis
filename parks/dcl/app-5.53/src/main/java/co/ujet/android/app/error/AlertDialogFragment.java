package co.ujet.android.app.error;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.core.os.BundleKt;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/error/AlertDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class AlertDialogFragment extends BaseDialogFragment {
    public static final /* synthetic */ int t = 0;
    public String o;
    public String p;
    public String q;
    public boolean r;
    public Function0 s;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lco/ujet/android/app/error/AlertDialogFragment$Companion;", "", "", "ARGS_CONFIRM_MESSAGE", "Ljava/lang/String;", "ARGS_IS_ALERT_ICON_ENABLED", "ARGS_IS_ERROR_DIALOG", "ARGS_MESSAGE", "ARGS_TITLE", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static AlertDialogFragment a(String str, int i, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "requestKey");
            Intrinsics.checkNotNullParameter(str2, "message");
            AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
            alertDialogFragment.setArguments(BundleKt.bundleOf(new Pair[]{TuplesKt.to("title", (Object) null), TuplesKt.to("message", str2), TuplesKt.to(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, Boolean.FALSE), TuplesKt.to("alert_icon_enabled", Boolean.valueOf(z)), TuplesKt.to("args_request_key", str), TuplesKt.to("args_request_code", Integer.valueOf(i))}));
            return alertDialogFragment;
        }
    }

    @Keep
    public AlertDialogFragment() {
    }

    public static final void a(AlertDialogFragment alertDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(alertDialogFragment, "this$0");
        alertDialogFragment.g(-1);
        alertDialogFragment.dismiss();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        g(0);
        dismiss();
    }

    public final void dismiss() {
        if (isAdded() && !isRemoving()) {
            super.dismiss();
        }
        Function0 function0 = this.s;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void g(int i) {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("args_request_key", null) : null;
        Bundle arguments2 = getArguments();
        Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to("request_code", Integer.valueOf(arguments2 != null ? arguments2.getInt("args_request_code", Integer.MIN_VALUE) : Integer.MIN_VALUE)), TuplesKt.to("result_code", Integer.valueOf(i))});
        if (string != null) {
            getParentFragmentManager().setFragmentResult(string, bundleBundleOf);
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.p = arguments.getString("message");
            this.q = arguments.getString("confirm_button_message");
            this.o = arguments.getString("title", arguments.getBoolean(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, false) ? getString(R.string.ujet_common_error) : null);
            this.r = arguments.getBoolean("alert_icon_enabled", false);
        }
        if (this.p == null) {
            dismiss();
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_alert;
        dialogBuilderImpl.e = this.o;
        dialogBuilderImpl.g = 17;
        dialogBuilderImpl.d = -2;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        this.d = this.p;
        this.m = false;
        Q();
        ImageView imageView = (ImageView) dialogA.findViewById(R.id.icon);
        imageView.setImageResource(R.drawable.ujet_ic_alert);
        imageView.setVisibility(this.r ? 0 : 8);
        View viewFindViewById = dialogA.findViewById(R.id.confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "dialog.findViewById(R.id.confirm)");
        FancyButton fancyButton = (FancyButton) viewFindViewById;
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        String str = this.q;
        if (str != null) {
            fancyButton.setText(str);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.error.AlertDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialogFragment.a(this.f$0, view);
            }
        });
        return dialogA;
    }
}
