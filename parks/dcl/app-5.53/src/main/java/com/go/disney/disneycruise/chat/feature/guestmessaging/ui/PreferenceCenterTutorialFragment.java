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
public class PreferenceCenterTutorialFragment extends DclFragment implements PromoPreferenceOptionDelegate.OnInteractionListener {

    @Inject
    PreferenceCenterAdapter adapter;

    @Inject
    PreferenceCenterAnalytics analytics;
    PreferenceCenterViewModel preferenceCenterViewModel;

    @Inject
    PreferenceCenterViewModelFactory viewModelFactory;

    public static PreferenceCenterTutorialFragment newInstance() {
        return new PreferenceCenterTutorialFragment();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardGuestMessagingComponentProvider) getActivity().getApplication()).getDclOnBoardGuestMessagingComponent().inject(this);
        this.preferenceCenterViewModel = (PreferenceCenterViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(PreferenceCenterViewModel.class);
        this.adapter.setPromoSelectedListener(this);
        this.preferenceCenterViewModel.getErrorOnLastUpdateLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((Boolean) obj);
            }
        });
        this.preferenceCenterViewModel.isVisibleLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Boolean bool) {
        if (bool.booleanValue() && ((Boolean) this.preferenceCenterViewModel.isVisibleLiveData().getValue()).booleanValue()) {
            this.preferenceCenterViewModel.setErrorOnLastUpdate(false);
            showGeneralServiceErrorBanner(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Boolean bool) {
        if (bool.booleanValue() && ((Boolean) this.preferenceCenterViewModel.getErrorOnLastUpdateLiveData().getValue()).booleanValue()) {
            this.preferenceCenterViewModel.setErrorOnLastUpdate(false);
            showGeneralServiceErrorBanner(false);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_preference_center_tutorial, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.recyclerview_preference_center);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
    }

    public void fetchDataIfNecessary() {
        PreferenceCenterAdapter preferenceCenterAdapter = this.adapter;
        if (preferenceCenterAdapter == null || preferenceCenterAdapter.getItemCount() != 0) {
            return;
        }
        this.preferenceCenterViewModel.getPromoPreferenceOptionsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.lambda$fetchDataIfNecessary$2((Resource) obj);
            }
        });
        if (!this.preferenceCenterViewModel.getUpdatePreferenceOptionLiveData().hasActiveObservers()) {
            this.preferenceCenterViewModel.getUpdatePreferenceOptionLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment$$ExternalSyntheticLambda1
                public final void onChanged(Object obj) {
                    this.f$0.lambda$fetchDataIfNecessary$3((Resource) obj);
                }
            });
        }
        if (this.preferenceCenterViewModel.getShipConnectivityLiveData().hasActiveObservers()) {
            return;
        }
        this.preferenceCenterViewModel.getShipConnectivityLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$fetchDataIfNecessary$4((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchDataIfNecessary$4(Boolean bool) {
        this.adapter.setPreferenceOptionsEnabled(bool != null && bool.booleanValue());
    }

    private void removeObservers() {
        this.preferenceCenterViewModel.getPromoPreferenceOptionsLiveData().removeObservers(this);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterTutorialFragment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processPromoPreferenceOptionsResult, reason: merged with bridge method [inline-methods] */
    public void lambda$fetchDataIfNecessary$2(Resource<List<PromoPreferenceOption>> resource) {
        if (resource != null) {
            int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$vo$Status[resource.status.ordinal()];
            if (i == 1) {
                showContentLoadingDialog(R$string.misc_loading);
                this.adapter.clearItems();
                return;
            }
            if (i == 2) {
                removeObservers();
            } else if (i == 3) {
                hideContentLoadingDialog();
                this.adapter.clearItems();
                showGeneralServiceErrorBanner(true);
                removeObservers();
                return;
            }
            hideContentLoadingDialog();
            this.adapter.setItems(resource.data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processPromoPreferenceOptionResultUpdate, reason: merged with bridge method [inline-methods] */
    public void lambda$fetchDataIfNecessary$3(Resource<Void> promoPreferenceOptionResource) {
        if (promoPreferenceOptionResource != null) {
            int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$vo$Status[promoPreferenceOptionResource.status.ordinal()];
            if (i == 1) {
                this.adapter.setPreferenceOptionsEnabled(false);
            } else if (i != 3) {
                this.adapter.setPreferenceOptionsEnabled(true);
            } else {
                this.adapter.setPreferenceOptionsEnabled(true);
                this.preferenceCenterViewModel.setErrorOnLastUpdate(true);
            }
        }
    }

    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);
        PreferenceCenterViewModel preferenceCenterViewModel = this.preferenceCenterViewModel;
        if (preferenceCenterViewModel != null) {
            preferenceCenterViewModel.setVisible(menuVisible);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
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
        fetchDataIfNecessary();
    }
}
