package com.disney.wdpro.secommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.o;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponentProvider;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SpecialEventDisableFeatureFragment extends SpecialEventCommerceBaseFragment {
    private NavigationListener navigationListener;
    private SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider;
    private SpecialEventDisableFeatureConfiguration specialEventDisableFeatureConfiguration;

    public interface NavigationListener {
        void navigateToBrowser(String str);
    }

    public interface SpecialEventDisableFeatureConfiguration {
        String getButtonText();

        String getIcon();

        String getMessageText();

        String getTitleText();

        boolean shouldShowDownScreen();
    }

    private static String addBaseUrlToLinks(String str, String str2) {
        if (str.startsWith("http")) {
            return str;
        }
        return str2 + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.navigationListener.navigateToBrowser(addBaseUrlToLinks(this.specialEventCommerceResourceProvider.provideUpdateButtonUrl(this.configuration), this.commonsEnvironment.getWebBaseUrl()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        this.navigationListener.navigateToBrowser(addBaseUrlToLinks(this.specialEventCommerceResourceProvider.provideBuyTicketUrl(this.configuration), this.commonsEnvironment.getWebBaseUrl()));
    }

    public static SpecialEventDisableFeatureFragment newInstance(SpecialEventDisableFeatureConfiguration specialEventDisableFeatureConfiguration) {
        SpecialEventDisableFeatureFragment specialEventDisableFeatureFragment = new SpecialEventDisableFeatureFragment();
        specialEventDisableFeatureFragment.setSpecialEventDisableFeatureConfiguration(specialEventDisableFeatureConfiguration);
        return specialEventDisableFeatureFragment;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() != null && getActivity().getApplication() != null) {
            SpecialEventCommerceComponentProvider specialEventCommerceComponentProvider = (SpecialEventCommerceComponentProvider) getActivity().getApplication();
            specialEventCommerceComponentProvider.getSpecialEventCommerceComponent().inject(this);
            this.specialEventCommerceResourceProvider = specialEventCommerceComponentProvider.getSpecialEventCommerceComponent().getSpecialEventCommerceResourceProvider();
        }
        this.navigationListener = (NavigationListener) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_special_event_disable_feature, viewGroup, false);
        ((TextView) viewInflate.findViewById(R.id.special_event_disable_feature_message)).setText(this.specialEventDisableFeatureConfiguration.getMessageText());
        ((TextView) viewInflate.findViewById(R.id.special_event_disable_feature_icon)).setText(o.a(this.specialEventDisableFeatureConfiguration.getIcon()));
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.update_app_button_layout);
        if (this.specialEventDisableFeatureConfiguration.shouldShowDownScreen()) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.fragments.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onCreateView$0(view);
                }
            });
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.buy_ticket_button);
        textView.setText(this.specialEventDisableFeatureConfiguration.getButtonText());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.secommerce.ui.fragments.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$1(view);
            }
        });
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        setScreenTitle(this.specialEventDisableFeatureConfiguration.getTitleText());
    }

    public void setSpecialEventDisableFeatureConfiguration(SpecialEventDisableFeatureConfiguration specialEventDisableFeatureConfiguration) {
        this.specialEventDisableFeatureConfiguration = specialEventDisableFeatureConfiguration;
    }
}
