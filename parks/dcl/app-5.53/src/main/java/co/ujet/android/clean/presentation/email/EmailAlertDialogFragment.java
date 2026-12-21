package co.ujet.android.clean.presentation.email;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/presentation/email/EmailAlertDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EmailAlertDialogFragment extends BaseDialogFragment {
    public static final /* synthetic */ int u = 0;
    public String o;
    public String p;
    public boolean q;
    public boolean r;
    public String s;
    public int t;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\r"}, d2 = {"Lco/ujet/android/clean/presentation/email/EmailAlertDialogFragment$Companion;", "", "", "ARGS_ENABLE_CHANGES_LOST_ALERT_DIALOG", "Ljava/lang/String;", "ARGS_IS_EMAIL_DELIVERED", "ARGS_MESSAGE", "ARGS_TITLE", "", "CONFIRM_BUTTON_ANNOUNCEMENT_DELAY_DURATION", "J", "EXTRAS_IS_DISCARD_BUTTON_CLICKED", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static EmailAlertDialogFragment a(String str, int i, String str2, String str3, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "requestKey");
            Intrinsics.checkNotNullParameter(str3, "message");
            Bundle bundle = new Bundle();
            bundle.putString("title", str2);
            bundle.putString("message", str3);
            bundle.putBoolean("changes_lost_alert_dialog", z);
            bundle.putBoolean("is_email_delivered", z2);
            bundle.putString("args_request_key", str);
            bundle.putInt("args_request_code", i);
            EmailAlertDialogFragment emailAlertDialogFragment = new EmailAlertDialogFragment();
            emailAlertDialogFragment.setArguments(bundle);
            return emailAlertDialogFragment;
        }
    }

    @Keep
    public EmailAlertDialogFragment() {
    }

    public static final void a(EmailAlertDialogFragment emailAlertDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(emailAlertDialogFragment, "this$0");
        emailAlertDialogFragment.u(false);
    }

    public static final void b(EmailAlertDialogFragment emailAlertDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(emailAlertDialogFragment, "this$0");
        emailAlertDialogFragment.u(false);
    }

    public static final void c(EmailAlertDialogFragment emailAlertDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(emailAlertDialogFragment, "this$0");
        emailAlertDialogFragment.u(true);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", this.t);
        bundle.putInt("result_code", 0);
        String str = this.s;
        if (str != null) {
            getParentFragmentManager().setFragmentResult(str, bundle);
        }
        dismiss();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.p = arguments.getString("message");
            this.o = arguments.getString("title", null);
            this.q = arguments.getBoolean("changes_lost_alert_dialog", false);
            this.r = arguments.getBoolean("is_email_delivered", false);
            this.s = arguments.getString("args_request_key");
            this.t = arguments.getInt("args_request_code");
        }
        if (this.p == null) {
            dismiss();
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_alert_email;
        dialogBuilderImpl.e = this.o;
        dialogBuilderImpl.g = 17;
        dialogBuilderImpl.d = -2;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        this.d = this.p;
        this.m = false;
        Q();
        ImageView imageView = (ImageView) dialogA.findViewById(R.id.email_success_icon);
        imageView.setImageResource(O().getEmailSuccessIcon());
        imageView.setVisibility(this.r ? 0 : 8);
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.confirm);
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.email.EmailAlertDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailAlertDialogFragment.a(this.f$0, view);
            }
        });
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.continue_button);
        UjetStyle ujetStyleO2 = O();
        if (fancyButton2 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO2, fancyButton2);
        }
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.email.EmailAlertDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailAlertDialogFragment.b(this.f$0, view);
            }
        });
        FancyButton fancyButton3 = (FancyButton) dialogA.findViewById(R.id.discard_button);
        UjetStyle ujetStyleO3 = O();
        if (fancyButton3 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO3, fancyButton3);
        }
        fancyButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.email.EmailAlertDialogFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmailAlertDialogFragment.c(this.f$0, view);
            }
        });
        LinearLayout linearLayout = (LinearLayout) dialogA.findViewById(R.id.buttonContainer);
        if (this.q) {
            linearLayout.setVisibility(0);
            fancyButton.setVisibility(8);
        } else {
            linearLayout.setVisibility(8);
            fancyButton.setVisibility(0);
        }
        if (Degrees.a(Degrees.a(getContext()))) {
            LinearLayout linearLayout2 = (LinearLayout) dialogA.findViewById(R.id.descriptionLayout);
            linearLayout2.setMinimumHeight(0);
            linearLayout2.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(45, 45, 45, 20);
                imageView.setLayoutParams(layoutParams);
            }
        }
        return dialogA;
    }

    public final void u(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", this.t);
        bundle.putInt("result_code", -1);
        bundle.putBoolean("extras_clicked_button_details", z);
        String str = this.s;
        if (str != null) {
            getParentFragmentManager().setFragmentResult(str, bundle);
        }
        dismiss();
    }
}
