package com.disney.wdpro.support.dialog;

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
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CallDialogFragment extends DialogFragment implements TraceFieldInterface {
    private static final String EMPTY_STRING = "";
    private static final String MESSAGE_ARGS = "message";
    private static final String PHONE_NUMBER_ARGS = "phoneNumber";
    private static final String TITLE_ARGS = "title";
    public Trace _nr_trace;
    private OnCallOptionClickedListener listener;
    private String message;
    private String phoneNumber;
    private String title;

    public interface OnCallOptionClickedListener {
        void onCallOptionClicked();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CallDialogFragment newInstance(Builder builder) {
        CallDialogFragment callDialogFragment = new CallDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString(TITLE_ARGS, builder.title);
        bundle.putString(PHONE_NUMBER_ARGS, builder.phoneNumber);
        bundle.putString("message", builder.message);
        callDialogFragment.setArguments(bundle);
        return callDialogFragment;
    }

    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("CallDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CallDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CallDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.title = getArguments().getString(TITLE_ARGS);
            this.phoneNumber = getArguments().getString(PHONE_NUMBER_ARGS);
            this.message = getArguments().getString("message");
        }
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnCallOptionClickedListener) {
            this.listener = (OnCallOptionClickedListener) context;
        } else {
            DLog.d("Activity does not implement NavigationHandler interface", new Object[0]);
        }
    }

    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final FragmentActivity fragmentActivityRequireActivity = requireActivity();
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        if (savedInstanceState != null) {
            this.title = savedInstanceState.getString(TITLE_ARGS);
            this.message = savedInstanceState.getString("message");
            this.phoneNumber = savedInstanceState.getString(PHONE_NUMBER_ARGS);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.message);
        View viewInflate = layoutInflater.inflate(zIsEmpty ? R.layout.call_dialog_only_phone_number : R.layout.call_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.telephony_dialog_message)).setText(zIsEmpty ? this.phoneNumber : this.message);
        AlertDialog.Builder builder = new AlertDialog.Builder(fragmentActivityRequireActivity);
        builder.setView(viewInflate).setTitle(zIsEmpty ? "" : this.title).setPositiveButton(R.string.dialog_call, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CallDialogFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m68x2ed5c73b(fragmentActivityRequireActivity, dialogInterface, i);
            }
        }).setNegativeButton(R.string.dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.dialog.CallDialogFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.support.dialog.CallDialogFragment$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                CallDialogFragment.lambda$onCreateDialog$2(fragmentActivityRequireActivity, dialogInterface);
            }
        });
        return alertDialogCreate;
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$0$com-disney-wdpro-support-dialog-CallDialogFragment, reason: not valid java name */
    /* synthetic */ void m68x2ed5c73b(FragmentActivity fragmentActivity, DialogInterface dialogInterface, int i) {
        if (fragmentActivity.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            OnCallOptionClickedListener onCallOptionClickedListener = this.listener;
            if (onCallOptionClickedListener != null) {
                onCallOptionClickedListener.onCallOptionClicked();
            }
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setData(Uri.parse("tel:".concat(this.phoneNumber)));
            fragmentActivity.startActivity(intent);
            return;
        }
        Banner.from(fragmentActivity.getString(R.string.common_not_supported), "NO_TELEPHONY", fragmentActivity).cancelable().show();
    }

    static /* synthetic */ void lambda$onCreateDialog$2(FragmentActivity fragmentActivity, DialogInterface dialogInterface) {
        Typeface avenirHeavyTypeface = DisneyFonts.getAvenirHeavyTypeface(fragmentActivity);
        AlertDialog alertDialog = (AlertDialog) dialogInterface;
        alertDialog.getButton(-2).setTypeface(avenirHeavyTypeface);
        alertDialog.getButton(-1).setTypeface(avenirHeavyTypeface);
    }

    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(TITLE_ARGS, this.title);
        outState.putString("message", this.message);
        outState.putString(PHONE_NUMBER_ARGS, this.phoneNumber);
    }

    public static class Builder {
        private String message;
        private String phoneNumber;
        private String title;

        public Builder withTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder withPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder withMessage(String message) {
            this.message = message;
            return this;
        }

        public CallDialogFragment build() {
            return CallDialogFragment.newInstance(this);
        }
    }
}
