package com.disney.wdpro.park.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.model.LegalEntry;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class PrivacyAndLegalViewFragment extends BaseFragment {

    @Inject
    @Named("PrivacyAndLegalEntries")
    List<LegalEntry> privacyAndLegalEntries;
    private PrivacyAndLegalListener privacyAndLegalListener;

    public interface PrivacyAndLegalListener {
        void onLinkClicked(LegalEntry legalEntry);
    }

    public static PrivacyAndLegalViewFragment newInstance() {
        PrivacyAndLegalViewFragment privacyAndLegalViewFragment = new PrivacyAndLegalViewFragment();
        privacyAndLegalViewFragment.setArguments(new Bundle());
        return privacyAndLegalViewFragment;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.privacyAndLegalListener = (PrivacyAndLegalListener) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement OnFragmentInteractionListener");
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((ParkLibComponentProvider) getActivity().getApplication()).getParkLibComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_privacy_and_legal_view, viewGroup, false);
        ((TextView) viewInflate.findViewById(com.disney.wdpro.support.R.id.txt_screen_name)).setText(com.disney.wdpro.support.R.string.privacy_legal);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.disney.wdpro.support.R.id.back_imageview);
        imageView.setVisibility(0);
        imageView.setOnClickListener(new DebouncedOnClickListener(1500L) { // from class: com.disney.wdpro.park.fragments.PrivacyAndLegalViewFragment.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                PrivacyAndLegalViewFragment.this.getActivity().finish();
            }
        });
        ViewGroup viewGroup2 = (LinearLayout) viewInflate.findViewById(R.id.privacy_and_legal_elements);
        for (final LegalEntry legalEntry : this.privacyAndLegalEntries) {
            TextView textView = (TextView) layoutInflater.inflate(R.layout.privacy_and_legal_element, viewGroup2, false);
            textView.setText(legalEntry.getTitleResourceId());
            viewGroup2.addView(textView);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.PrivacyAndLegalViewFragment.2
                @Override // android.view.View.OnClickListener
                @SensorsDataInstrumented
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    PrivacyAndLegalViewFragment.this.privacyAndLegalListener.onLinkClicked(legalEntry);
                    SensorsDataAutoTrackHelper.trackViewOnClick(view);
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.privacyAndLegalListener = null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
