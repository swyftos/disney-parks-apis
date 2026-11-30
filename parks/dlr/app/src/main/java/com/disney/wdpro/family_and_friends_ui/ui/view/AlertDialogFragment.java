package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/widget/TextView;", "textView", "", "textResKey", "textKey", "", "setText", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;", "Landroid/view/View;", "alertView", "Landroid/view/View;", "textTitle", "Landroid/widget/TextView;", "textMessage", "Landroid/widget/Button;", "btnPositive", "Landroid/widget/Button;", "btnNegative", "Companion", "DialogListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class AlertDialogFragment extends androidx.fragment.app.l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String MESSAGE = "message";

    @NotNull
    public static final String MESSAGE_TEXT = "messageText";

    @NotNull
    public static final String NEGATIVE = "negative";

    @NotNull
    public static final String POSITIVE = "positive";

    @NotNull
    public static final String TITLE = "title";

    @NotNull
    public static final String TITLE_TEXT = "titleText";
    public Trace _nr_trace;
    private View alertView;
    private Button btnNegative;
    private Button btnPositive;

    @Nullable
    private DialogListener listener;
    private TextView textMessage;
    private TextView textTitle;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J6\u0010\u0019\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$Companion;", "", "<init>", "()V", "TITLE", "", "TITLE_TEXT", "MESSAGE", "MESSAGE_TEXT", "POSITIVE", "NEGATIVE", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "title", AlertDialogFragment.MESSAGE, "", "positiveTextRes", "", "negativeTextRes", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;", "cancelable", "", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;Z)Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment;", "newInstanceOk", "newInstanceCustomButtons", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlertDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialogFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final AlertDialogFragment newInstance(String title, CharSequence message, Integer positiveTextRes, Integer negativeTextRes, DialogListener listener, boolean cancelable) {
            AlertDialogFragment alertDialogFragment = new AlertDialogFragment();
            Bundle bundle = new Bundle();
            if (title != null) {
                bundle.putString(AlertDialogFragment.TITLE_TEXT, title);
            }
            if (message != null) {
                bundle.putCharSequence(AlertDialogFragment.MESSAGE_TEXT, message);
            }
            if (positiveTextRes != null) {
                bundle.putInt(AlertDialogFragment.POSITIVE, positiveTextRes.intValue());
            }
            if (negativeTextRes != null) {
                bundle.putInt(AlertDialogFragment.NEGATIVE, negativeTextRes.intValue());
            }
            alertDialogFragment.setArguments(bundle);
            alertDialogFragment.setListener(listener);
            alertDialogFragment.setCancelable(cancelable);
            return alertDialogFragment;
        }

        static /* synthetic */ AlertDialogFragment newInstance$default(Companion companion, String str, CharSequence charSequence, Integer num, Integer num2, DialogListener dialogListener, boolean z, int i, Object obj) {
            if ((i & 32) != 0) {
                z = true;
            }
            return companion.newInstance(str, charSequence, num, num2, dialogListener, z);
        }

        public static /* synthetic */ AlertDialogFragment newInstanceOk$default(Companion companion, String str, CharSequence charSequence, DialogListener dialogListener, int i, Object obj) {
            if ((i & 4) != 0) {
                dialogListener = null;
            }
            return companion.newInstanceOk(str, charSequence, dialogListener);
        }

        @JvmStatic
        @NotNull
        public final AlertDialogFragment newInstanceCustomButtons(@Nullable String title, @Nullable CharSequence message, int positiveTextRes, int negativeTextRes, @Nullable DialogListener listener) {
            return newInstance$default(this, title, message, Integer.valueOf(positiveTextRes), Integer.valueOf(negativeTextRes), listener, false, 32, null);
        }

        @JvmStatic
        @NotNull
        public final AlertDialogFragment newInstanceOk(@Nullable String title, @Nullable CharSequence message, @Nullable DialogListener listener) {
            return newInstance$default(this, title, message, Integer.valueOf(R.string.fnf_common_ok), null, listener, false, 32, null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AlertDialogFragment$DialogListener;", "", "onDialogPositiveAnswer", "", "onDialogNegativeAnswer", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DialogListener {
        void onDialogNegativeAnswer();

        void onDialogPositiveAnswer();
    }

    @JvmStatic
    @NotNull
    public static final AlertDialogFragment newInstanceCustomButtons(@Nullable String str, @Nullable CharSequence charSequence, int i, int i2, @Nullable DialogListener dialogListener) {
        return INSTANCE.newInstanceCustomButtons(str, charSequence, i, i2, dialogListener);
    }

    @JvmStatic
    @NotNull
    public static final AlertDialogFragment newInstanceOk(@Nullable String str, @Nullable CharSequence charSequence, @Nullable DialogListener dialogListener) {
        return INSTANCE.newInstanceOk(str, charSequence, dialogListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$2$0(AlertDialogFragment alertDialogFragment, AlertDialog alertDialog, View view) {
        DialogListener dialogListener = alertDialogFragment.listener;
        if (dialogListener != null) {
            dialogListener.onDialogPositiveAnswer();
        }
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$3$0(AlertDialogFragment alertDialogFragment, AlertDialog alertDialog, View view) {
        DialogListener dialogListener = alertDialogFragment.listener;
        if (dialogListener != null) {
            dialogListener.onDialogNegativeAnswer();
        }
        alertDialog.dismiss();
    }

    private final void setText(TextView textView, String textResKey, String textKey) {
        int i = requireArguments().getInt(textResKey);
        if (i > 0) {
            textView.setText(i);
        } else {
            textView.setText(requireArguments().getCharSequence(textKey));
        }
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = null;
        View viewInflate = requireActivity().getLayoutInflater().inflate(R.layout.custom_alert_dialog, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.alertView = viewInflate;
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View view2 = this.alertView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertView");
            view2 = null;
        }
        final AlertDialog alertDialogCreate = builder.setView(view2).create();
        View view3 = this.alertView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertView");
            view3 = null;
        }
        View viewFindViewById = view3.findViewById(R.id.textTitle);
        TextView textView = (TextView) viewFindViewById;
        Intrinsics.checkNotNull(textView);
        setText(textView, "title", TITLE_TEXT);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        this.textTitle = textView;
        View view4 = this.alertView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertView");
            view4 = null;
        }
        View viewFindViewById2 = view4.findViewById(R.id.textMessage);
        TextView textView2 = (TextView) viewFindViewById2;
        Intrinsics.checkNotNull(textView2);
        setText(textView2, MESSAGE, MESSAGE_TEXT);
        CharSequence text = textView2.getText();
        if (text == null || text.length() == 0) {
            textView2.setVisibility(8);
        }
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.textMessage = textView2;
        View view5 = this.alertView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertView");
            view5 = null;
        }
        View viewFindViewById3 = view5.findViewById(R.id.btnPositive);
        Button button = (Button) viewFindViewById3;
        int i = requireArguments().getInt(POSITIVE);
        if (i > 0) {
            button.setText(i);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    AlertDialogFragment.onCreateDialog$lambda$2$0(this.a, alertDialogCreate, view6);
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "apply(...)");
        this.btnPositive = button;
        View view6 = this.alertView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alertView");
        } else {
            view = view6;
        }
        View viewFindViewById4 = view.findViewById(R.id.btnNegative);
        Button button2 = (Button) viewFindViewById4;
        int i2 = requireArguments().getInt(NEGATIVE);
        if (i2 > 0) {
            button2.setText(i2);
            button2.setVisibility(0);
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.view.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    AlertDialogFragment.onCreateDialog$lambda$3$0(this.a, alertDialogCreate, view7);
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "apply(...)");
        this.btnNegative = button2;
        Intrinsics.checkNotNull(alertDialogCreate);
        return alertDialogCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setListener(@Nullable DialogListener listener) {
        this.listener = listener;
    }
}
