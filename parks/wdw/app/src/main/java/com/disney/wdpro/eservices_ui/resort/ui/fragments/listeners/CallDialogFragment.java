package com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.support.dialog.Banner;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001c\u001d\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "outState", "onSaveInstanceState", "", "title", "Ljava/lang/String;", CallDialogFragment.PHONE_NUMBER_ARGS, CallDialogFragment.MESSAGE_ARGS, "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment$OnCallOptionClickedListener;", "listener", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment$OnCallOptionClickedListener;", "Companion", "Builder", "OnCallOptionClickedListener", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class CallDialogFragment extends l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String MESSAGE_ARGS = "message";

    @NotNull
    private static final String NO_TELEPHONY_TAG = "NO_TELEPHONY";

    @NotNull
    public static final String PHONE_NUMBER_ARGS = "phoneNumber";

    @NotNull
    public static final String TITLE_ARGS = "title";
    public Trace _nr_trace;

    @Nullable
    private OnCallOptionClickedListener listener;

    @Nullable
    private String message;

    @Nullable
    private String phoneNumber;

    @Nullable
    private String title;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment$Builder;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", CallDialogFragment.PHONE_NUMBER_ARGS, "getPhoneNumber", "setPhoneNumber", CallDialogFragment.MESSAGE_ARGS, "getMessage", "setMessage", "withTitle", "withPhoneNumber", "withMessage", "build", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String message;

        @Nullable
        private String phoneNumber;

        @Nullable
        private String title;

        @NotNull
        public final CallDialogFragment build() {
            return CallDialogFragment.INSTANCE.newInstance(this);
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public final void setMessage(@Nullable String str) {
            this.message = str;
        }

        public final void setPhoneNumber(@Nullable String str) {
            this.phoneNumber = str;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder withMessage(@Nullable String message) {
            this.message = message;
            return this;
        }

        @NotNull
        public final Builder withPhoneNumber(@Nullable String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        @NotNull
        public final Builder withTitle(@Nullable String title) {
            this.title = title;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment$Companion;", "", "<init>", "()V", "TITLE_ARGS", "", "PHONE_NUMBER_ARGS", "MESSAGE_ARGS", "EMPTY_STRING", "NO_TELEPHONY_TAG", "newInstance", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment;", "builder", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment$Builder;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final CallDialogFragment newInstance(@NotNull Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            CallDialogFragment callDialogFragment = new CallDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title", builder.getTitle());
            bundle.putString(CallDialogFragment.PHONE_NUMBER_ARGS, builder.getPhoneNumber());
            bundle.putString(CallDialogFragment.MESSAGE_ARGS, builder.getMessage());
            callDialogFragment.setArguments(bundle);
            return callDialogFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/CallDialogFragment$OnCallOptionClickedListener;", "", "onCallOptionClicked", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnCallOptionClickedListener {
        void onCallOptionClicked();
    }

    @JvmStatic
    @NotNull
    public static final CallDialogFragment newInstance(@NotNull Builder builder) {
        return INSTANCE.newInstance(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$1(r rVar, CallDialogFragment callDialogFragment, DialogInterface dialogInterface, int i) {
        if (!rVar.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Banner.from(GlueTextUtilKt.asEServicesGlueText(rVar.getString(R.string.common_not_supported)), NO_TELEPHONY_TAG, rVar).g().y();
            return;
        }
        OnCallOptionClickedListener onCallOptionClickedListener = callDialogFragment.listener;
        if (onCallOptionClickedListener != null) {
            onCallOptionClickedListener.onCallOptionClicked();
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:" + callDialogFragment.phoneNumber));
        rVar.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$3$0(r rVar, AlertDialog alertDialog, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(rVar);
        Button button = alertDialog.getButton(-2);
        button.setTypeface(typefaceD);
        button.setTextAppearance(R.style.TWDCFont_Heavy_500);
        Button button2 = alertDialog.getButton(-1);
        button2.setTypeface(typefaceD);
        button2.setTextAppearance(R.style.TWDCFont_Heavy_500);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnCallOptionClickedListener) {
            this.listener = (OnCallOptionClickedListener) context;
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("CallDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CallDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CallDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.title = arguments.getString("title");
            this.phoneNumber = arguments.getString(PHONE_NUMBER_ARGS);
            this.message = arguments.getString(MESSAGE_ARGS);
        }
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        final r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        if (savedInstanceState != null) {
            this.title = savedInstanceState.getString("title");
            this.message = savedInstanceState.getString(MESSAGE_ARGS);
            this.phoneNumber = savedInstanceState.getString(PHONE_NUMBER_ARGS);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.message);
        View viewInflate = layoutInflater.inflate(zIsEmpty ? R.layout.call_dialog_only_phone_number : R.layout.call_dialog, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) viewInflate.findViewById(R.id.telephony_dialog_message)).setText(zIsEmpty ? this.phoneNumber : this.message);
        AlertDialog.Builder builder = new AlertDialog.Builder(rVarRequireActivity);
        builder.setView(viewInflate).setTitle(zIsEmpty ? "" : this.title).setPositiveButton(GlueTextUtilKt.asEServicesGlueText(getString(R.string.se_dialog_call)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CallDialogFragment.onCreateDialog$lambda$1(rVarRequireActivity, this, dialogInterface, i);
            }
        }).setNegativeButton(GlueTextUtilKt.asEServicesGlueText(rVarRequireActivity.getString(R.string.se_dialog_cancel)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false);
        final AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.c
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                CallDialogFragment.onCreateDialog$lambda$3$0(rVarRequireActivity, alertDialogCreate, dialogInterface);
            }
        });
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "apply(...)");
        return alertDialogCreate;
    }

    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("title", this.title);
        outState.putString(MESSAGE_ARGS, this.message);
        outState.putString(PHONE_NUMBER_ARGS, this.phoneNumber);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
