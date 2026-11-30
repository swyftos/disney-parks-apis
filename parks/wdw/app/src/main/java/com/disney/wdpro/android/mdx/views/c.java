package com.disney.wdpro.android.mdx.views;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.l;
import com.disney.wdpro.commons.utils.m;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import vk.g;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
@Instrumented
public class c extends l implements TraceFieldInterface {
    public static final String MESSAGE = "message";
    public static final String MESSAGE_TEXT = "messageText";
    public static final String NEGATIVE = "negative";
    public static final String POSITIVE = "positive";
    public static final String TITLE = "title";
    public static final String TITLE_TEXT = "titleText";
    public Trace _nr_trace;
    private View alertView;
    private Button btnNegative;
    private Button btnPositive;
    private a listener;
    private TextView textMessage;
    private TextView textTitle;

    public interface a {
        void onDialogNegativeAnswer();

        void onDialogPositiveAnswer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(AlertDialog alertDialog, View view) {
        a aVar = this.listener;
        if (aVar != null) {
            aVar.onDialogPositiveAnswer();
        }
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(AlertDialog alertDialog, View view) {
        a aVar = this.listener;
        if (aVar != null) {
            aVar.onDialogNegativeAnswer();
        }
        alertDialog.dismiss();
    }

    private static c m0(String str, CharSequence charSequence, boolean z, boolean z2, int i, int i2, a aVar) {
        return o0(str, charSequence, z, z2, i, i2, aVar, true);
    }

    private static c o0(String str, CharSequence charSequence, boolean z, boolean z2, int i, int i2, a aVar, boolean z3) {
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("titleText", str);
        }
        if (charSequence != null) {
            bundle.putCharSequence(MESSAGE_TEXT, charSequence);
        }
        if (z) {
            bundle.putInt(POSITIVE, i);
        }
        if (z2) {
            bundle.putInt(NEGATIVE, i2);
        }
        c cVar = new c();
        cVar.setArguments(bundle);
        cVar.r0(aVar);
        cVar.setCancelable(z3);
        return cVar;
    }

    public static c p0(String str, CharSequence charSequence) {
        return m0(str, charSequence, true, false, k.common_ok, R.string.cancel, null);
    }

    public static c q0(String str, CharSequence charSequence, a aVar) {
        return m0(str, charSequence, true, false, k.common_ok, R.string.cancel, aVar);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        Bundle arguments = getArguments();
        int i = arguments.getInt("title");
        int i2 = arguments.getInt(MESSAGE);
        int i3 = arguments.getInt(POSITIVE);
        int i4 = arguments.getInt(NEGATIVE);
        CharSequence charSequence = arguments.getCharSequence(MESSAGE_TEXT);
        String string = arguments.getString("titleText");
        View viewInflate = requireActivity().getLayoutInflater().inflate(i.custom_alert_dialog, (ViewGroup) null);
        this.alertView = viewInflate;
        this.textTitle = (TextView) viewInflate.findViewById(g.textTitle);
        this.textMessage = (TextView) this.alertView.findViewById(g.textMessage);
        this.btnPositive = (Button) this.alertView.findViewById(g.btnPositive);
        this.btnNegative = (Button) this.alertView.findViewById(g.btnNegative);
        builder.setView(this.alertView);
        final AlertDialog alertDialogCreate = builder.create();
        if (i > 0) {
            this.textTitle.setText(i);
        } else {
            this.textTitle.setText(string);
        }
        if (i2 > 0) {
            this.textMessage.setText(i2);
        } else {
            this.textMessage.setText(charSequence);
        }
        if (this.textMessage.getText() == null || this.textMessage.getText().toString().isEmpty()) {
            this.textMessage.setVisibility(8);
        }
        if (i3 > 0) {
            this.btnPositive.setText(m.a(getString(i3)));
            this.btnPositive.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.views.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.k0(alertDialogCreate, view);
                }
            });
        }
        if (i4 > 0) {
            this.btnNegative.setText(m.a(getString(i4)));
            this.btnNegative.setVisibility(0);
            this.btnNegative.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.android.mdx.views.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.l0(alertDialogCreate, view);
                }
            });
        }
        return alertDialogCreate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void r0(a aVar) {
        this.listener = aVar;
    }
}
