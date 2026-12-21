package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.fragments.RefreshableFragment;
import com.disney.cruise.disneycruise.viewmodels.HowDoesItWorkViewModel;
import com.disney.cruise.disneycruise.viewmodels.HowDoesItWorkViewModelFactory;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.analytics.HowDoesItWorkAnalytics;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.widget.HeaderLayout;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkCtaSectionItem;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HowDoesItWorkFragment extends RefreshableFragment implements HowDoesItWorkAdapter.OnInteractionListener {
    private HowDoesItWorkAdapter adapter;
    private HowDoesItWorkAnalytics analytics;
    private HeaderLayout headerLayout;
    private HowDoesItWorkViewModel howDoesItWorkViewModel;
    private OnHowDoesItWorkListener listener;
    private boolean showBookingFlowCta;

    public interface OnHowDoesItWorkListener {
        void onBookingFlowCompleted();
    }

    public static HowDoesItWorkFragment newInstance(Bundle bundle) {
        HowDoesItWorkFragment howDoesItWorkFragment = new HowDoesItWorkFragment();
        howDoesItWorkFragment.setArguments(bundle);
        return howDoesItWorkFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (context instanceof OnHowDoesItWorkListener) {
            this.listener = (OnHowDoesItWorkListener) context;
            if (!(context instanceof DclStackActivityType) && !(context instanceof DclFoundationActivityType)) {
                throw new RuntimeException(" this fragments need to implement DclStackActivityType or DclFoundationActivityType");
            }
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnHowDoesItWorkListener");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.showBookingFlowCta = getArguments().getBoolean("ARG_SHOW_BOOKING_FLOW_CTA", true);
        }
        this.adapter = new HowDoesItWorkAdapter(this);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = getActivity().getApplication().getDclOnBoardCommonsComponent();
        DclOnBoardContentComponent dclOnBoardContentComponent = getActivity().getApplication().getDclOnBoardContentComponent();
        this.analytics = new HowDoesItWorkAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        HowDoesItWorkViewModel howDoesItWorkViewModel = ViewModelProviders.of(this, new HowDoesItWorkViewModelFactory(getActivity().getApplication(), dclOnBoardContentComponent.provideHowDoesItWorkUseCases())).get(HowDoesItWorkViewModel.class);
        this.howDoesItWorkViewModel = howDoesItWorkViewModel;
        howDoesItWorkViewModel.getHowDoesItWorkInfo().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.onHowDoesItWorkDataChanged((List) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_how_does_it_work, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.headerLayout = view.findViewById(R$id.how_does_it_work_header);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.how_does_it_work_rv);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        if (((DclFragment) this).stackListener != null) {
            setupHeaderView();
        } else {
            this.headerLayout.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onViewCreated$0();
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0() {
        this.headerLayout.getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
    }

    private void setupHeaderView() {
        ((DclFragment) this).stackListener.updateTitle(getString(R.string.future_cruise_how_does_it_work_title));
        ((DclFragment) this).stackListener.setTitleAccessibility(getString(R.string.future_cruise_how_does_it_work_title));
        this.headerLayout.getHeaderView().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHowDoesItWorkDataChanged(List<FutureCruiseSection> futureCruiseHowDoesItWork) {
        if (futureCruiseHowDoesItWork != null && futureCruiseHowDoesItWork.size() > 0) {
            for (FutureCruiseSection futureCruiseSection : futureCruiseHowDoesItWork) {
                if (futureCruiseSection.getCode().equals("0000019")) {
                    ((HowDoesItWorkCtaSectionItem) futureCruiseSection.getValue()).setShouldShowCta(this.showBookingFlowCta && ((HowDoesItWorkCtaSectionItem) futureCruiseSection.getValue()).isShouldShowCta());
                }
            }
        }
        this.adapter.setHowDoesItWorkInfo(futureCruiseHowDoesItWork);
    }

    protected void trackState() {
        this.analytics.trackHowDoesItWorkState();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    public void onResume() {
        HowDoesItWorkViewModel howDoesItWorkViewModel = this.howDoesItWorkViewModel;
        if (howDoesItWorkViewModel != null) {
            howDoesItWorkViewModel.getLocalHowDoesItWorkContent();
        }
        super.onResume();
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkAdapter.OnInteractionListener
    public void onHowDoesItWorkCtaClicked() {
        this.analytics.trackReservePlaceholderAction();
        startSecondLevelActivityForResult(PlaceholderBookingFlowActivity.INSTANCE.createIntent(getActivity()), 200);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200 && resultCode == -1) {
            this.listener.onBookingFlowCompleted();
        }
    }
}
