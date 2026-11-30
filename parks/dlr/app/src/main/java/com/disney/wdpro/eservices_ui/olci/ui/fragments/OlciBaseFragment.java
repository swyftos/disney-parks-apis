package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckedInContent;
import com.disney.wdpro.eservices_ui.olci.databinding.CheckedInErrorBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentCheckinBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.view.NavigationHandler;
import com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.ToolbarHandler;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAccessibilityUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
public abstract class OlciBaseFragment extends com.disney.wdpro.commons.f implements Serializable, OlciView {
    protected static final int NO_ACTION = -1;
    public static final long TASK_PERIOD_MILLIS = 1000;
    protected static final int VIEW_ADDRESS_ACTION = 1;
    protected static final int VIEW_ARRIVAL_TIME = 5;
    protected static final int VIEW_CARD_ACTION = 3;
    protected static final int VIEW_PET_POLICY_ACTION = 6;
    protected static final int VIEW_PINS_ACTION = 0;
    protected static final int VIEW_ROOM_LOCATION_ACTION = 2;
    protected static final int VIEW_SERVICE_YOUR_WAY = 4;
    protected int accessibilityAction = -1;
    protected com.disney.wdpro.support.accessibility.a accessibilityListener;
    protected Button btnCta;
    protected FragmentCheckinBinding checkinBinding;
    private CheckedInErrorBinding errorBinding;
    protected NavigationHandler navigationHandler;
    protected OlciAccessibilityUtils olciAccessibilityUtils;
    protected com.disney.wdpro.support.permissions.r permissionsDialogInfo;
    protected RecyclerView recycler;
    protected ToolbarHandler toolbarHandler;
    private View viewToFocus;

    private void hideAnyOpenBanner() {
        com.disney.wdpro.support.dialog.c.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendAccessibilityEvent$0() {
        View view = this.viewToFocus;
        if (view == null || view.isAccessibilityFocused()) {
            return;
        }
        this.viewToFocus.sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCheckedInError$1(View view) {
        getParentFragmentManager().J1(ResortCheckInActivity.FINISH_OLCI_FLOW, new Bundle());
    }

    private void sendAccessibilityEvent(long j) {
        Executors.newSingleThreadScheduledExecutor().schedule(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$sendAccessibilityEvent$0();
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void disableCtaButton() {
        this.btnCta.setEnabled(false);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void enableCtaButton() {
        this.btnCta.setEnabled(true);
    }

    protected void focusViewForAccessibility(View view) {
        this.viewToFocus = view;
        sendAccessibilityEvent(1000L);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super/*androidx.fragment.app.Fragment*/.getActivity();
    }

    Parcelable getRecyclerViewSavedState(String str) {
        return getActivity().getIntent().getParcelableExtra(str);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void hideForm() {
        this.recycler.setVisibility(8);
        this.btnCta.setVisibility(8);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void hidePageAlert() {
        this.checkinBinding.olciEntryError.getRoot().setVisibility(8);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void loginUser() {
        this.navigationHandler.navigateToLoginScreen();
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.olciAccessibilityUtils = new OlciAccessibilityUtils(getContext());
        try {
            this.toolbarHandler = getActivity();
            try {
                this.accessibilityListener = getActivity();
            } catch (ClassCastException unused) {
                throw new ClassCastException("Activity must implement AccessibilityListener interface");
            }
        } catch (ClassCastException unused2) {
            throw new ClassCastException("Activity must implement DismissIconHandler interface");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        FragmentCheckinBinding fragmentCheckinBindingInflate = FragmentCheckinBinding.inflate(layoutInflater, viewGroup, false);
        this.checkinBinding = fragmentCheckinBindingInflate;
        fragmentCheckinBindingInflate.olciCheckedInError.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment.1
            @Override // android.view.ViewStub.OnInflateListener
            public void onInflate(ViewStub viewStub, View view) {
                OlciBaseFragment.this.errorBinding = CheckedInErrorBinding.bind(view);
            }
        });
        return this.checkinBinding.getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.errorBinding = null;
        this.checkinBinding = null;
    }

    public void onPause() {
        super.onPause();
        View view = this.viewToFocus;
        if (view != null && view.isAccessibilityFocused()) {
            this.viewToFocus.sendAccessibilityEvent(65536);
        }
        hideAnyOpenBanner();
    }

    public void onResume() {
        super.onResume();
        if (this.accessibilityAction == -1) {
            sendAccessibilityEvent(1000L);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.disney.wdpro.support.permissions.r rVar = new com.disney.wdpro.support.permissions.r();
        this.permissionsDialogInfo = rVar;
        rVar.a(jm.f.CAMERA, new com.disney.wdpro.support.permissions.p("", getString(R.string.permission_permanently_denied_camera_message)));
    }

    void saveRecyclerViewState(String str) {
        getActivity().getIntent().putExtra(str, this.recycler.getLayoutManager().onSaveInstanceState());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void setButtonText(String str) {
        this.btnCta.setText(str);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void setPageAlertErrorMessage(String str) {
        this.checkinBinding.olciEntryError.olciMessageError.setText(str);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void setRecyclerAdapter(RecyclerView.h hVar) {
        this.recycler.setAdapter(hVar);
    }

    void setRecyclerViewState(Parcelable parcelable) {
        if (parcelable != null) {
            this.recycler.getLayoutManager().onRestoreInstanceState(parcelable);
        }
    }

    public void setTitleAndContentDescription(String str, String str2) {
        this.toolbarHandler.setToolbarTitleAndContentDescription(str, str2);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showCheckedInError(CheckedInContent checkedInContent) {
        hideForm();
        try {
            this.checkinBinding.olciCheckedInError.inflate();
        } catch (Exception unused) {
            LogInstrumentation.i("OlciBaseFragment", "Unable to inflate olciCheckedInError layout resource.");
        }
        if (checkedInContent != null) {
            this.errorBinding.checkedInTitle.setText(checkedInContent.getHeaderText());
            if (!checkedInContent.getImageUrl().isEmpty()) {
                com.squareup.picasso.v.h().l(checkedInContent.getImageUrl()).q(R.drawable.checked_in_icon).j(this.errorBinding.checkedInImage);
            }
            this.errorBinding.okButton.setText(checkedInContent.getCtaButtonText());
            this.errorBinding.okButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$showCheckedInError$1(view);
                }
            });
            this.errorBinding.getRoot().setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showError(int i, int i2) {
        showPageAlert();
        showErrorBanner(i, i2);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showErrorBanner(String str) {
        new com.disney.wdpro.support.dialog.c.b(str, getClass().getSimpleName(), getActivity()).g().w(com.disney.wdpro.support.dialog.c.a.ERROR).y();
    }

    public void showErrorBannerWithRetry(int i, int i2, ErrorBannerFragment.d dVar) {
        new com.disney.wdpro.support.dialog.c.b(getString(i2), getClass().getSimpleName(), getActivity()).C(getString(i)).g().B().c(dVar).w(com.disney.wdpro.support.dialog.c.a.ERROR).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showErrorRetry(int i, int i2, ErrorBannerFragment.d dVar) {
        showPageAlert();
        showErrorBannerWithRetry(i, i2, dVar);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showErrorRetryWithContent(int i, int i2, ErrorBannerFragment.d dVar) {
        showErrorBannerWithRetry(i, i2, dVar);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showForm() {
        this.recycler.setVisibility(0);
        this.btnCta.setVisibility(0);
    }

    public void showNetworkError() {
        showPageAlert();
        new com.disney.wdpro.support.dialog.c.b("getString(R.string.weak_or_no_connection)", getClass().getSimpleName(), getActivity()).A().y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showPageAlert() {
        this.checkinBinding.olciEntryError.getRoot().setVisibility(0);
    }

    protected void focusViewForAccessibility(View view, long j) {
        this.viewToFocus = view;
        sendAccessibilityEvent(j);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showError(int i) {
        showPageAlert();
        showErrorBanner(i);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showError(String str) {
        showPageAlert();
        showErrorBanner(str);
    }

    public void showErrorBanner(int i) {
        new com.disney.wdpro.support.dialog.c.b(Html.fromHtml(getString(i)), getClass().getSimpleName(), getActivity()).g().w(com.disney.wdpro.support.dialog.c.a.ERROR).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showErrorBanner(int i, int i2) {
        new com.disney.wdpro.support.dialog.c.b(getString(i2), getClass().getSimpleName(), getActivity()).g().C(getString(i)).w(com.disney.wdpro.support.dialog.c.a.ERROR).y();
    }
}
