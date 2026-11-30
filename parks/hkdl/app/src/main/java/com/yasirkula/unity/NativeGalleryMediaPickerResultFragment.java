package com.yasirkula.unity;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class NativeGalleryMediaPickerResultFragment extends DialogFragment implements TraceFieldInterface {
    public static String progressBarLabel = "Please wait...";
    public static int uiUpdateInterval = 100;
    public Trace _nr_trace;
    private ProgressBar progressBar;
    private final Runnable progressBarUpdateTask;
    private final NativeGalleryMediaPickerResultOperation resultOperation;
    private final Handler uiUpdateHandler;

    public NativeGalleryMediaPickerResultFragment() {
        this.uiUpdateHandler = new Handler(Looper.getMainLooper());
        this.progressBarUpdateTask = new Runnable() { // from class: com.yasirkula.unity.NativeGalleryMediaPickerResultFragment.1
            @Override // java.lang.Runnable
            public void run() {
                if (NativeGalleryMediaPickerResultFragment.this.resultOperation.finished) {
                    NativeGalleryMediaPickerResultFragment.this.resultOperation.sendResultToUnity();
                    NativeGalleryMediaPickerResultFragment.this.dismiss();
                    return;
                }
                try {
                    if (NativeGalleryMediaPickerResultFragment.this.progressBar != null) {
                        if (NativeGalleryMediaPickerResultFragment.this.resultOperation.progress >= 0) {
                            if (NativeGalleryMediaPickerResultFragment.this.progressBar.isIndeterminate()) {
                                NativeGalleryMediaPickerResultFragment.this.progressBar.setIndeterminate(false);
                            }
                            NativeGalleryMediaPickerResultFragment.this.progressBar.setProgress(NativeGalleryMediaPickerResultFragment.this.resultOperation.progress);
                        } else if (!NativeGalleryMediaPickerResultFragment.this.progressBar.isIndeterminate()) {
                            NativeGalleryMediaPickerResultFragment.this.progressBar.setIndeterminate(true);
                        }
                    }
                } finally {
                    NativeGalleryMediaPickerResultFragment.this.uiUpdateHandler.postDelayed(NativeGalleryMediaPickerResultFragment.this.progressBarUpdateTask, NativeGalleryMediaPickerResultFragment.uiUpdateInterval);
                }
            }
        };
        this.resultOperation = null;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.progressBarUpdateTask.run();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("NativeGalleryMediaPickerResultFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NativeGalleryMediaPickerResultFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NativeGalleryMediaPickerResultFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        new Thread(new Runnable() { // from class: com.yasirkula.unity.NativeGalleryMediaPickerResultFragment.2
            @Override // java.lang.Runnable
            public void run() {
                NativeGalleryMediaPickerResultFragment.this.resultOperation.execute();
            }
        }).start();
        TraceMachine.exitMethod();
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(30, 30, 30, 30);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.width = (int) (getActivity().getResources().getDisplayMetrics().density * 175.0f);
        ProgressBar progressBar = new ProgressBar(getActivity(), null, R.attr.progressBarStyleHorizontal);
        this.progressBar = progressBar;
        progressBar.setIndeterminate(true);
        this.progressBar.setPadding(0, 30, 0, 0);
        this.progressBar.setLayoutParams(layoutParams2);
        String str = progressBarLabel;
        if (str != null && str.length() > 0) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 17;
            TextView textView = new TextView(getActivity());
            textView.setText(progressBarLabel);
            textView.setTextColor(-16777216);
            textView.setTextSize(20.0f);
            textView.setLayoutParams(layoutParams3);
            linearLayout.addView(textView);
        }
        linearLayout.addView(this.progressBar);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity()).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.yasirkula.unity.NativeGalleryMediaPickerResultFragment.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                NativeGalleryMediaPickerResultFragment.this.resultOperation.cancel();
                NativeGalleryMediaPickerResultFragment.this.resultOperation.sendResultToUnity();
                NativeGalleryMediaPickerResultFragment.this.dismiss();
            }
        }).setCancelable(false).setView(linearLayout).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.setCanceledOnTouchOutside(false);
        return alertDialogCreate;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.resultOperation.sendResultToUnity();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        this.progressBar = null;
        this.uiUpdateHandler.removeCallbacks(this.progressBarUpdateTask);
        super.onDetach();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.resultOperation.sendResultToUnity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public NativeGalleryMediaPickerResultFragment(NativeGalleryMediaPickerResultOperation nativeGalleryMediaPickerResultOperation) {
        this.uiUpdateHandler = new Handler(Looper.getMainLooper());
        this.progressBarUpdateTask = new Runnable() { // from class: com.yasirkula.unity.NativeGalleryMediaPickerResultFragment.1
            @Override // java.lang.Runnable
            public void run() {
                if (NativeGalleryMediaPickerResultFragment.this.resultOperation.finished) {
                    NativeGalleryMediaPickerResultFragment.this.resultOperation.sendResultToUnity();
                    NativeGalleryMediaPickerResultFragment.this.dismiss();
                    return;
                }
                try {
                    if (NativeGalleryMediaPickerResultFragment.this.progressBar != null) {
                        if (NativeGalleryMediaPickerResultFragment.this.resultOperation.progress >= 0) {
                            if (NativeGalleryMediaPickerResultFragment.this.progressBar.isIndeterminate()) {
                                NativeGalleryMediaPickerResultFragment.this.progressBar.setIndeterminate(false);
                            }
                            NativeGalleryMediaPickerResultFragment.this.progressBar.setProgress(NativeGalleryMediaPickerResultFragment.this.resultOperation.progress);
                        } else if (!NativeGalleryMediaPickerResultFragment.this.progressBar.isIndeterminate()) {
                            NativeGalleryMediaPickerResultFragment.this.progressBar.setIndeterminate(true);
                        }
                    }
                } finally {
                    NativeGalleryMediaPickerResultFragment.this.uiUpdateHandler.postDelayed(NativeGalleryMediaPickerResultFragment.this.progressBarUpdateTask, NativeGalleryMediaPickerResultFragment.uiUpdateInterval);
                }
            }
        };
        this.resultOperation = nativeGalleryMediaPickerResultOperation;
    }
}
