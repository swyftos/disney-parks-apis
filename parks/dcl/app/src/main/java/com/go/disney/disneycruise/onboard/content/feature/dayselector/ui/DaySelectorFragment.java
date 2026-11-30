package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$dimen;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.adapter.DaySelectorAdapter;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModel;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel.DaySelectorViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DaySelectorFragment extends DclFragment {

    @Inject
    DaySelectorAdapter adapter;
    private OnDaySelectedListener listener;
    private DaySelectorViewModel viewModel;

    @Inject
    DaySelectorViewModelFactory viewModelFactory;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static DaySelectorFragment newInstance() {
        return new DaySelectorFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnDaySelectedListener) {
            this.listener = (OnDaySelectedListener) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnDaySelectedListener");
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardDaySelectorComponent().inject(this);
        this.adapter.setOnDaySelectedListener(new OnDaySelectedListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorFragment$$ExternalSyntheticLambda2
            @Override // com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.OnDaySelectedListener
            public final void onDaySelected(DaySelectorItem daySelectorItem) {
                this.f$0.lambda$onCreate$0(daySelectorItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(DaySelectorItem daySelectorItem) {
        this.viewModel.setSelectedDaySelectorItem(daySelectorItem);
        this.listener.onDaySelected(daySelectorItem);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_day_selector, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.adapter);
        DaySelectorViewModel daySelectorViewModel = (DaySelectorViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(DaySelectorViewModel.class);
        this.viewModel = daySelectorViewModel;
        daySelectorViewModel.getDaySelectorItemsLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$1((List) obj);
            }
        });
        this.viewModel.getSelectedDaySelectorItemLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.DaySelectorFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$2(linearLayoutManager, (DaySelectorItem) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(List list) {
        if (list != null) {
            this.adapter.setItemList(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(LinearLayoutManager linearLayoutManager, DaySelectorItem daySelectorItem) {
        if (daySelectorItem != null) {
            linearLayoutManager.scrollToPositionWithOffset(daySelectorItem.getVoyageDayDay() - 1, (int) getResources().getDimension(R$dimen.margin_medium));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }
}
