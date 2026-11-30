package com.disney.wdpro.ticketsandpasses.linking.ui.fragments;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.support.activities.n;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.y;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementLinkingDownFragment extends com.disney.wdpro.commons.f {
    protected TextView buttonText;

    @Inject
    protected j commonsEnvironment;
    private String dfmButtonText;
    private String dfmMessage;
    private String dfmTitle;
    private String dfmUrl;
    protected TextView downMessage;
    protected FrameLayout goToUrlButton;

    @Inject
    LinkResourceManager linkResourceManager;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$0(String str, View view) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
        }
    }

    public static EntitlementLinkingDownFragment newInstance() {
        return new EntitlementLinkingDownFragment();
    }

    public String getAnalyticsPageName() {
        return null;
    }

    public void onActivityCreated(Bundle bundle) {
        final String str;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.dfmTitle = this.linkResourceManager.getErrorTitle(EntitlementLinkingConstants.WILL_CALL_ORDER);
        this.dfmMessage = this.linkResourceManager.getErrorMessage(EntitlementLinkingConstants.WILL_CALL_ORDER);
        this.dfmButtonText = this.linkResourceManager.getErrorButtonText(EntitlementLinkingConstants.WILL_CALL_ORDER);
        this.dfmUrl = this.linkResourceManager.getErrorUrl(EntitlementLinkingConstants.WILL_CALL_ORDER);
        this.downMessage.setText(this.dfmMessage);
        this.buttonText.setText(this.dfmButtonText);
        if (y.b(this.dfmButtonText)) {
            this.goToUrlButton.setVisibility(8);
            return;
        }
        this.goToUrlButton.setVisibility(0);
        if (y.b(this.dfmUrl)) {
            return;
        }
        if (this.dfmUrl.startsWith("http")) {
            str = this.dfmUrl;
        } else {
            str = this.commonsEnvironment.getWebBaseUrl() + this.dfmUrl;
        }
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onActivityCreated$0(str, view);
            }
        });
    }

    public void onAttach(Activity activity) {
        super/*androidx.fragment.app.Fragment*/.onAttach(activity);
        ((EntitlementLinkingComponentProvider) getActivity().getApplication()).getTicketsAndPassesLinkingComponent().inject(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_linking_down, viewGroup, false);
        this.downMessage = (TextView) viewInflate.findViewById(R.id.linking_down_message);
        this.buttonText = (TextView) viewInflate.findViewById(R.id.btn_go_to_url_text);
        this.goToUrlButton = (FrameLayout) viewInflate.findViewById(R.id.btn_go_to_url);
        return viewInflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        getActivity().getStackComponent().showHeaderNoAnimation(true);
        int dimension = (int) getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize}).getDimension(0, 0.0f);
        AppBarLayout appBarLayoutFindViewById = getActivity().findViewById(R.id.toolbar_container);
        if (appBarLayoutFindViewById != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) appBarLayoutFindViewById.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) fVar).height = dimension;
            appBarLayoutFindViewById.setLayoutParams(fVar);
            TextSwitcher headerViewTitle = getActivity().getStackComponent().getToolbar().getHeaderViewTitle();
            if (headerViewTitle != null) {
                headerViewTitle.setMeasureAllChildren(false);
            }
        }
    }

    public void onResume() {
        super.onResume();
        if (y.b(this.dfmTitle)) {
            return;
        }
        n stackComponent = getActivity().getStackComponent();
        String str = this.dfmTitle;
        stackComponent.setTitleAndContentDescription(str, str);
    }
}
