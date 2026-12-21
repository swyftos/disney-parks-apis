package com.go.disney.disneycruise.chat.feature.guestmessaging.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.feature.guestmessaging.analytics.PreferenceCenterAnalytics;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PreferenceCenterAdapter;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PromoPreferenceOptionDelegate;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModel;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModelFactory;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterFragment extends DclFragment implements PromoPreferenceOptionDelegate.OnInteractionListener {

    @Inject
    PreferenceCenterAdapter adapter;

    @Inject
    PreferenceCenterAnalytics analytics;
    PreferenceCenterViewModel preferenceCenterViewModel;

    @Inject
    PreferenceCenterViewModelFactory viewModelFactory;

    public static PreferenceCenterFragment newInstance() {
        return new PreferenceCenterFragment();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardGuestMessagingComponentProvider) getActivity().getApplication()).getDclOnBoardGuestMessagingComponent().inject(this);
        this.preferenceCenterViewModel = (PreferenceCenterViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(PreferenceCenterViewModel.class);
        this.adapter.setPromoSelectedListener(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_preference_center, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.stackListener.updateTitle(getString(R$string.preferenceCenter_label));
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.recyclerview_preference_center);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        this.preferenceCenterViewModel.getPromoPreferenceOptionsLiveData().observe(this, new Observer<Resource<List<PromoPreferenceOption>>>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment.1
            public void onChanged(Resource<List<PromoPreferenceOption>> resource) {
                if (resource != null) {
                    int i = AnonymousClass4.$SwitchMap$com$go$disney$disneycruise$vo$Status[resource.status.ordinal()];
                    if (i == 1) {
                        PreferenceCenterFragment.this.showContentLoadingDialog(R$string.misc_loading);
                        PreferenceCenterFragment.this.adapter.clearItems();
                    } else if (i != 3) {
                        PreferenceCenterFragment.this.hideContentLoadingDialog();
                        PreferenceCenterFragment.this.adapter.setItems(resource.data);
                    } else {
                        PreferenceCenterFragment.this.hideContentLoadingDialog();
                        PreferenceCenterFragment.this.adapter.clearItems();
                        PreferenceCenterFragment.this.showGeneralServiceErrorBanner(true);
                    }
                }
            }
        });
        this.preferenceCenterViewModel.getUpdatePreferenceOptionLiveData().observe(this, new Observer<Resource<Void>>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment.2
            public void onChanged(Resource<Void> promoPreferenceOptionResource) {
                if (promoPreferenceOptionResource != null) {
                    int i = AnonymousClass4.$SwitchMap$com$go$disney$disneycruise$vo$Status[promoPreferenceOptionResource.status.ordinal()];
                    if (i == 1) {
                        PreferenceCenterFragment.this.adapter.setPreferenceOptionsEnabled(false);
                    } else if (i != 3) {
                        PreferenceCenterFragment.this.adapter.setPreferenceOptionsEnabled(true);
                    } else {
                        PreferenceCenterFragment.this.adapter.setPreferenceOptionsEnabled(true);
                        PreferenceCenterFragment.this.showGeneralServiceErrorBanner(false);
                    }
                }
            }
        });
        this.preferenceCenterViewModel.getShipConnectivityLiveData().observe(this, new Observer<Boolean>() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment.3
            public void onChanged(Boolean connected) {
                PreferenceCenterFragment.this.adapter.setPreferenceOptionsEnabled(connected != null && connected.booleanValue());
            }
        });
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterFragment$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$vo$Status;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$com$go$disney$disneycruise$vo$Status = iArr;
            try {
                iArr[Status.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$vo$Status[Status.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$vo$Status[Status.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof DclBaseActivity) {
            getActivity().applyGrayStackSystemBars();
        }
        trackState();
    }

    private void trackState() {
        this.analytics.trackPreferenceCenterState();
    }

    @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PromoPreferenceOptionDelegate.OnInteractionListener
    public void onPromoOptionSelected(PromoPreferenceOption promoPreferenceOption) {
        hideServiceErrorBanner();
        trackPreferenceOptionToggledAction(promoPreferenceOption);
        this.preferenceCenterViewModel.updatePreferenceOption(promoPreferenceOption);
    }

    private void trackPreferenceOptionToggledAction(PromoPreferenceOption preferenceOption) {
        if (preferenceOption.isSelected()) {
            this.analytics.trackPreferenceOptionToggledOnAction(preferenceOption.getLabel());
        } else {
            this.analytics.trackPreferenceOptionToggledOffAction(preferenceOption.getLabel());
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        this.preferenceCenterViewModel.refresh();
    }
}
