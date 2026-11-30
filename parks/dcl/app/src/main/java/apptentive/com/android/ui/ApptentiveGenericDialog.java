package apptentive.com.android.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.DialogFragment;
import apptentive.com.android.R$id;
import apptentive.com.android.R$layout;
import apptentive.com.android.R$style;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ApptentiveGenericDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/ui/ApptentiveGenericDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "getGenericDialog", "Landroidx/appcompat/app/AlertDialog;", "context", "Landroid/content/Context;", "title", "", "message", AlertTestTags.POSITIVE_BUTTON, "Lapptentive/com/android/ui/ApptentiveGenericDialog$DialogButton;", AlertTestTags.NEGATIVE_BUTTON, "DialogButton", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class ApptentiveGenericDialog extends DialogFragment implements TraceFieldInterface {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* JADX INFO: compiled from: ApptentiveGenericDialog.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/ui/ApptentiveGenericDialog$DialogButton;", "", "", "title", "Lkotlin/Function0;", "", "action", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lkotlin/jvm/functions/Function0;", "getAction", "()Lkotlin/jvm/functions/Function0;", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DialogButton {
        private final Function0<Unit> action;
        private final String title;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogButton)) {
                return false;
            }
            DialogButton dialogButton = (DialogButton) other;
            return Intrinsics.areEqual(this.title, dialogButton.title) && Intrinsics.areEqual(this.action, dialogButton.action);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.action.hashCode();
        }

        public String toString() {
            return "DialogButton(title=" + this.title + ", action=" + this.action + ')';
        }

        public DialogButton(String title, Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(action, "action");
            this.title = title;
            this.action = action;
        }

        public final Function0<Unit> getAction() {
            return this.action;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final AlertDialog getGenericDialog(Context context, String title, String message, final DialogButton positiveButton, final DialogButton negativeButton) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(positiveButton, "positiveButton");
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(context);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R$style.Theme_Apptentive);
        ThemeHelperKt.overrideTheme(contextThemeWrapper);
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(R$layout.apptentive_generic_dialog, (ViewGroup) null);
        materialAlertDialogBuilder.setView(viewInflate);
        final AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "dialogBuilder.create()");
        MaterialTextView titleView = (MaterialTextView) viewInflate.findViewById(R$id.apptentive_generic_dialog_title);
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        titleView.setVisibility(!(title == null || StringsKt.isBlank(title)) ? 0 : 8);
        titleView.setText(title);
        MaterialTextView messageView = (MaterialTextView) viewInflate.findViewById(R$id.apptentive_generic_dialog_message);
        Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
        messageView.setVisibility(!(message == null || StringsKt.isBlank(message)) ? 0 : 8);
        messageView.setText(message);
        MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R$id.apptentive_generic_dialog_positive);
        materialButton.setText(positiveButton.getTitle());
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.ui.ApptentiveGenericDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ApptentiveGenericDialog.getGenericDialog$lambda$1(positiveButton, alertDialogCreate, view);
            }
        });
        MaterialButton negativeButtonView = (MaterialButton) viewInflate.findViewById(R$id.apptentive_generic_dialog_negative);
        Intrinsics.checkNotNullExpressionValue(negativeButtonView, "negativeButtonView");
        negativeButtonView.setVisibility(negativeButton != null ? 0 : 8);
        if (negativeButton != null) {
            negativeButtonView.setText(negativeButton.getTitle());
            negativeButtonView.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.ui.ApptentiveGenericDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ApptentiveGenericDialog.getGenericDialog$lambda$3$lambda$2(negativeButton, alertDialogCreate, view);
                }
            });
        }
        return alertDialogCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGenericDialog$lambda$1(DialogButton positiveButton, AlertDialog dialog, View view) {
        Intrinsics.checkNotNullParameter(positiveButton, "$positiveButton");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        positiveButton.getAction().invoke();
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGenericDialog$lambda$3$lambda$2(DialogButton negButton, AlertDialog dialog, View view) {
        Intrinsics.checkNotNullParameter(negButton, "$negButton");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        negButton.getAction().invoke();
        dialog.dismiss();
    }
}
