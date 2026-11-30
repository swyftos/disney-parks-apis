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
import androidx.fragment.app.r;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
@Instrumented
public class f extends androidx.fragment.app.l implements TraceFieldInterface {
    private static final String EMPTY_STRING = "";
    private static final String MESSAGE_ARGS = "message";
    private static final String PHONE_NUMBER_ARGS = "phoneNumber";
    private static final String TITLE_ARGS = "title";
    public Trace _nr_trace;
    private b listener;
    private String message;
    private String phoneNumber;
    private String title;

    public static class a {
        private String message;
        private String phoneNumber;
        private String title;

        public f d() {
            return f.o0(this);
        }

        public a e(String str) {
            this.message = str;
            return this;
        }

        public a f(String str) {
            this.phoneNumber = str;
            return this;
        }

        public a g(String str) {
            this.title = str;
            return this;
        }
    }

    public interface b {
        void onCallOptionClicked();
    }

    public static /* synthetic */ void j0(r rVar, DialogInterface dialogInterface) {
        Typeface typefaceD = com.disney.wdpro.support.font.a.d(rVar);
        AlertDialog alertDialog = (AlertDialog) dialogInterface;
        alertDialog.getButton(-2).setTypeface(typefaceD);
        alertDialog.getButton(-1).setTypeface(typefaceD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(r rVar, DialogInterface dialogInterface, int i) {
        if (!rVar.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Banner.from(com.disney.wdpro.commons.utils.m.a(rVar.getString(h80.l.common_not_supported)), "NO_TELEPHONY", rVar).g().y();
            return;
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.onCallOptionClicked();
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:".concat(this.phoneNumber)));
        rVar.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f o0(a aVar) {
        f fVar = new f();
        Bundle bundle = new Bundle();
        bundle.putString(TITLE_ARGS, aVar.title);
        bundle.putString(PHONE_NUMBER_ARGS, aVar.phoneNumber);
        bundle.putString(MESSAGE_ARGS, aVar.message);
        fVar.setArguments(bundle);
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof b) {
            this.listener = (b) context;
        }
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("CallDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CallDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CallDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.title = getArguments().getString(TITLE_ARGS);
            this.phoneNumber = getArguments().getString(PHONE_NUMBER_ARGS);
            this.message = getArguments().getString(MESSAGE_ARGS);
        }
        TraceMachine.exitMethod();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        final r rVarRequireActivity = requireActivity();
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        if (bundle != null) {
            this.title = bundle.getString(TITLE_ARGS);
            this.message = bundle.getString(MESSAGE_ARGS);
            this.phoneNumber = bundle.getString(PHONE_NUMBER_ARGS);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.message);
        View viewInflate = layoutInflater.inflate(zIsEmpty ? h80.i.call_dialog_only_phone_number : h80.i.call_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(h80.g.telephony_dialog_message)).setText(zIsEmpty ? this.phoneNumber : this.message);
        AlertDialog.Builder builder = new AlertDialog.Builder(rVarRequireActivity);
        builder.setView(viewInflate).setTitle(zIsEmpty ? EMPTY_STRING : this.title).setPositiveButton(com.disney.wdpro.commons.utils.m.a(getString(h80.l.dialog_call)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.dialog.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.m0(rVarRequireActivity, dialogInterface, i);
            }
        }).setNegativeButton(com.disney.wdpro.commons.utils.m.a(getString(h80.l.dialog_cancel)), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.dialog.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.support.dialog.e
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                f.j0(rVarRequireActivity, dialogInterface);
            }
        });
        return alertDialogCreate;
    }

    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(TITLE_ARGS, this.title);
        bundle.putString(MESSAGE_ARGS, this.message);
        bundle.putString(PHONE_NUMBER_ARGS, this.phoneNumber);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
