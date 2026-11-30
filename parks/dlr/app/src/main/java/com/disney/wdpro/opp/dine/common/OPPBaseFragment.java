package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.google.common.base.s;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Instrumented
public abstract class OPPBaseFragment extends Fragment implements MvpView, TraceFieldInterface {
    public Trace _nr_trace;
    protected OppActionsActivity activityActions;
    private MvpPresenter presenter;

    public interface LoginCallback {
        void onCancel();

        void onError();

        void onSuccess();
    }

    public interface OppActivityActionsProvider {
        OppActionsActivity getOppActionsActivity();
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    protected abstract MvpPresenter createPresenter();

    protected abstract int getContentViewResId();

    protected MvpPresenter getPresenter() {
        return this.presenter;
    }

    protected RecyclerView getRecyclerView() {
        return null;
    }

    public void launchLogin(String str, com.disney.wdpro.aligator.c cVar, final LoginCallback loginCallback) {
        if (cVar == null) {
            loginCallback.onError();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("LightBoxCallbacks", new LightBoxCallbacks() { // from class: com.disney.wdpro.opp.dine.common.OPPBaseFragment.1
            public boolean onCancel() {
                loginCallback.onCancel();
                return true;
            }

            public boolean onError() {
                loginCallback.onError();
                return true;
            }

            public boolean onSuccess() {
                loginCallback.onSuccess();
                return true;
            }
        });
        cVar.o(new DeepLinkNavigationEntry.b("//" + g0.LOGIN.getLink()).m(str).o(bundle).k());
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.activityActions = getActivity().getOppActionsActivity();
        this.presenter.onAttachView();
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof OppActivityActionsProvider, "activity must implement " + OppActivityActionsProvider.class.getName());
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OPPBaseFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OPPBaseFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OPPBaseFragment#onCreate", (ArrayList) null);
        }
        MvpPresenter mvpPresenterCreatePresenter = createPresenter();
        this.presenter = mvpPresenterCreatePresenter;
        mvpPresenterCreatePresenter.setView(this);
        super.onCreate(bundle);
        if (bundle != null) {
            this.presenter.onRestore(bundle);
        }
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OPPBaseFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OPPBaseFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(getContentViewResId(), viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroy() {
        super.onDestroy();
        this.presenter.onDestroy();
    }

    public void onPause() {
        super.onPause();
        this.presenter.onPause();
    }

    public void onResume() {
        super.onResume();
        this.presenter.onResume();
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || !AccessibilityUtil.isAccessibilityManagerEnabled(getContext())) {
            return;
        }
        AccessibilityUtil.setImportantForAccessibilityDelayed(recyclerView);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.presenter.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        this.presenter.onStart();
    }

    public void onStop() {
        super.onStop();
        this.presenter.onStop();
    }
}
