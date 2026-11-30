package com.disney.wdpro.commercecheckout.ui.views;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Instrumented
public class LoaderDialogFragment extends l implements TraceFieldInterface {
    public static final String OVERLAY_DIALOG_TAG = "OVERLAY_DIALOG_TAG";
    private static final String TITLE = "TITLE";
    public Trace _nr_trace;
    private String title;
    private VistaRadialLoader vistaRadialLoader;

    public interface ShowProgressOverlay {
        void hideProgressOverlay();

        void showProgressOverlay(String str);

        void updateProgressOverlayMessage(String str);
    }

    public static LoaderDialogFragment newInstance(String str) {
        LoaderDialogFragment loaderDialogFragment = new LoaderDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString(TITLE, str);
        loaderDialogFragment.setArguments(bundle);
        return loaderDialogFragment;
    }

    private void setupVistaRadialLoader() {
        this.vistaRadialLoader.i(new g("genie_loader.json", new i("", (String) null, Integer.valueOf(requireContext().getColor(R.color.dark_blue))), h.LARGE, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("LoadingView", requireActivity().getClass().getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
    }

    private void updateRadialTextModelTitle(String str) {
        this.vistaRadialLoader.x(new i(str, (String) null, Integer.valueOf(requireContext().getColor(R.color.dark_blue))));
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("LoaderDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "LoaderDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LoaderDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.title = getArguments().getString(TITLE);
        }
        setStyle(2, android.R.style.Theme.Black.NoTitleBar);
        setCancelable(false);
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "LoaderDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LoaderDialogFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_loader_dialog, viewGroup, false);
        this.vistaRadialLoader = viewInflate.findViewById(R.id.fragment_vista_loader);
        setupVistaRadialLoader();
        updateMessage(this.title);
        this.vistaRadialLoader.u();
        if (getDialog().getWindow() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getDialog().getWindow().clearFlags(2);
        }
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.vistaRadialLoader.stop();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void updateMessage(String str) {
        updateRadialTextModelTitle(str);
    }
}
