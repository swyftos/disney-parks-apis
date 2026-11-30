package com.disney.wdpro.android.mdx.views;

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
import com.disney.wdpro.commons.utils.m;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import vk.g;
import vk.i;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
@Instrumented
public class f extends l implements TraceFieldInterface {
    private static final String EXTRA_TEXT = "progress_dialog_text";
    private static final String TAG = "progress_dialog";
    public Trace _nr_trace;
    private int textResId;

    public static class a {
        private l mDialog;

        @Inject
        public a() {
        }

        public void a() {
            l lVar = this.mDialog;
            if (lVar != null) {
                lVar.dismissAllowingStateLoss();
                this.mDialog = null;
            }
        }

        public l b(FragmentManager fragmentManager) {
            return c(fragmentManager, k.common_loading);
        }

        public l c(FragmentManager fragmentManager, int i) {
            l lVar = this.mDialog;
            if (lVar == null) {
                f fVarH0 = f.h0(i);
                this.mDialog = fVarH0;
                fVarH0.setCancelable(false);
                n0 n0VarR = fragmentManager.r();
                n0VarR.f(this.mDialog, f.TAG);
                n0VarR.l();
            } else {
                if (lVar.getView() != null && this.mDialog.getView().findViewById(g.txt_message) != null) {
                    ((TextView) this.mDialog.getView().findViewById(g.txt_message)).setText(m.a(this.mDialog.getString(i)));
                }
                Fragment fragmentP0 = fragmentManager.p0(f.TAG);
                if (!this.mDialog.isVisible() && !this.mDialog.isAdded() && fragmentP0 != null) {
                    this.mDialog.show(fragmentManager, f.TAG);
                }
            }
            return this.mDialog;
        }
    }

    public static f h0(int i) {
        f fVar = new f();
        Bundle bundle = new Bundle();
        bundle.putInt(EXTRA_TEXT, i);
        fVar.setArguments(bundle);
        return fVar;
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
            this.textResId = arguments.getInt(EXTRA_TEXT);
        }
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "ProgressDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ProgressDialogFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(i.progress_dialog, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(g.txt_message);
        ImageView imageView = (ImageView) viewInflate.findViewById(g.img_spinner_ring);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(requireActivity(), vk.a.rotate_around_center);
        animationLoadAnimation.setDuration(700L);
        imageView.setAnimation(animationLoadAnimation);
        textView.setText(m.a(getString(this.textResId)));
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
