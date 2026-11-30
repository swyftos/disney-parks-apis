package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l;
import androidx.fragment.app.n0;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Instrumented
public class ProgressDialogFragment extends l implements TraceFieldInterface {
    private static final String EXTRA_MESSAGE_KEY = "progress_dialog_message";
    private static final int PROGRESS_ANIMATION_DURATION = 700;
    private static final String TAG_KEY = "progress_dialog";
    public Trace _nr_trace;
    private int messageResId;

    public static class ProgressDialogManager {
        private l mDialog;

        @Inject
        public ProgressDialogManager() {
        }

        public void hideProgressDialog() {
            l lVar = this.mDialog;
            if (lVar != null) {
                lVar.dismissAllowingStateLoss();
                this.mDialog = null;
            }
        }

        public l showProgressDialog(FragmentManager fragmentManager) {
            return showProgressDialog(fragmentManager, R.string.ticket_sales_loading);
        }

        public l showProgressDialog(FragmentManager fragmentManager, int i) {
            l lVar = this.mDialog;
            if (lVar == null) {
                ProgressDialogFragment progressDialogFragmentNewInstance = ProgressDialogFragment.newInstance(i);
                this.mDialog = progressDialogFragmentNewInstance;
                progressDialogFragmentNewInstance.setCancelable(false);
                n0 n0VarR = fragmentManager.r();
                n0VarR.f(this.mDialog, ProgressDialogFragment.TAG_KEY);
                n0VarR.l();
            } else {
                if (lVar.getView() != null && this.mDialog.getView().findViewById(R.id.txt_message) != null) {
                    TextView textView = (TextView) this.mDialog.getView().findViewById(R.id.txt_message);
                    textView.setText(i);
                    textView.setContentDescription(this.mDialog.getString(i));
                }
                Fragment fragmentO0 = fragmentManager.o0(ProgressDialogFragment.TAG_KEY);
                if (!this.mDialog.isVisible() && !this.mDialog.isAdded() && fragmentO0 != null) {
                    this.mDialog.show(fragmentManager, ProgressDialogFragment.TAG_KEY);
                }
            }
            return this.mDialog;
        }
    }

    public static ProgressDialogFragment newInstance(int i) {
        ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(EXTRA_MESSAGE_KEY, i);
        progressDialogFragment.setArguments(bundle);
        return progressDialogFragment;
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("ProgressDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "ProgressDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ProgressDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        setStyle(2, 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.messageResId = arguments.getInt(EXTRA_MESSAGE_KEY);
        }
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ProgressDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ProgressDialogFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_progress_dialog, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.txt_message);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.img_spinner_ring);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.ts_rotate_around_center);
        animationLoadAnimation.setDuration(700L);
        imageView.setAnimation(animationLoadAnimation);
        textView.setText(this.messageResId);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
