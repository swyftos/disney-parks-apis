package com.go.disney.disneycruise.onboard.eservices.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.R;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceTakeoverViewModel;
import com.go.disney.disneycruise.onboard.eservices.ui.viewmodel.RoomServiceTakeoverViewModelFactory;
import com.go.disney.disneycruise.onboard.eservices.ui.vo.RoomServiceTakeover;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceTakeoverFragment extends DclFragment {
    private RoomServiceTakeoverViewModel viewModel;

    @Inject
    RoomServiceTakeoverViewModelFactory viewModelFactory;

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((DclOnboardEServicesComponentProvider) getActivity().getApplication()).getDclOnboardEServicesComponent().inject(this);
        this.viewModel = (RoomServiceTakeoverViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(RoomServiceTakeoverViewModel.class);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_room_services_takeover, viewGroup, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RoomServiceTakeover roomServiceTakeover = this.viewModel.getRoomServiceTakeover();
        Glide.with(this).setDefaultRequestOptions(new RequestOptions().placeholder(((DclOnBoardCommonsComponentProvider) getActivity().getApplication()).getDclOnBoardCommonsComponent().provideShipImageUtils().getPlaceHolderImageIdForShip())).load(Integer.valueOf(R.drawable.takeover_cove_poc_header_gif)).into((ImageView) view.findViewById(R.id.imageview_take_over));
        ((TextView) view.findViewById(R.id.textview_title)).setText(R.string.takeover_title_cove_poc);
        ((TextView) view.findViewById(R.id.textview_body)).setText(R.string.takeover_content_cove_poc);
        ((Button) view.findViewById(R.id.button_cta)).setText(roomServiceTakeover.getCta());
        view.findViewById(R.id.button_cta).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.eservices.ui.RoomServiceTakeoverFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                RoomServiceTakeoverFragment.this.setInfoAcknowledged(EservicesMetricsAnalytics.EVENT_NAME_OKAY);
                RoomServiceTakeoverFragment.this.getActivity().finish();
            }
        });
    }

    public void setInfoAcknowledged(String str) {
        this.viewModel.setInfoAcknowledged();
        this.viewModel.trackCustomEnvent(str);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
    }
}
