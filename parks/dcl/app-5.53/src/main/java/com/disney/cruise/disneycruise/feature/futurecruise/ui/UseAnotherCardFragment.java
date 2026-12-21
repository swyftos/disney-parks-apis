package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.fragments.RefreshableFragment;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UseAnotherCardFragment extends RefreshableFragment {
    private BookingFlowViewModel bookingFlowViewModel;

    public static UseAnotherCardFragment newInstance(Bundle bundle) {
        UseAnotherCardFragment useAnotherCardFragment = new UseAnotherCardFragment();
        useAnotherCardFragment.setArguments(bundle);
        return useAnotherCardFragment;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_use_another_card, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.bookingFlowViewModel = (BookingFlowViewModel) new ViewModelProvider(requireActivity(), requireActivity().getBookingFlowViewModelFactory()).get(BookingFlowViewModel.class);
    }

    protected void trackState() {
        this.bookingFlowViewModel.trackAnotherCardState();
    }
}
