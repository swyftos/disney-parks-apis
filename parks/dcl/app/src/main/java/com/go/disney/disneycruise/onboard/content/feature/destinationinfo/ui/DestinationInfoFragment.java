package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter.DestinationInfoAdapter;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModel;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.viewmodel.DestinationInfoViewModelFactory;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.GoingAshoreFragment;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.widget.HeaderLayout;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DestinationInfoFragment extends DclFragment implements OnCruiseItineraryInteractionListener, OnHyperlinkClickListener {
    public static final String ARGS_KEY_VOYAGE_DATE = "voyageDate";
    public static final String ARGS_KEY_VOYAGE_DAY = "voyageDay";
    private DestinationInfoAdapter adapter;
    private HeaderLayout headerLayout;

    @Inject
    ShipImageUtils shipImageUtils;
    private DestinationInfoViewModel viewModel;

    @Inject
    DestinationInfoViewModelFactory viewModelFactory;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.OnCruiseItineraryInteractionListener, com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.OnArticleTopicSelectedListener
    public void onArticleSelected(ArticleItem article) {
    }

    public static DestinationInfoFragment newInstance(String voyageDate) {
        Bundle bundle = new Bundle();
        bundle.putString(ARGS_KEY_VOYAGE_DATE, voyageDate);
        DestinationInfoFragment destinationInfoFragment = new DestinationInfoFragment();
        destinationInfoFragment.setArguments(bundle);
        return destinationInfoFragment;
    }

    public static DestinationInfoFragment newInstance(int day) {
        Bundle bundle = new Bundle();
        bundle.putInt(ARGS_KEY_VOYAGE_DAY, day);
        DestinationInfoFragment destinationInfoFragment = new DestinationInfoFragment();
        destinationInfoFragment.setArguments(bundle);
        return destinationInfoFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof DclFoundationActivityType) {
            return;
        }
        throw new RuntimeException(context.toString() + " Foundation fragments need to implement DclFoundationActivityType");
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardDestinationInfoComponent().inject(this);
        this.viewModel = (DestinationInfoViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(DestinationInfoViewModel.class);
        DestinationInfoAdapter destinationInfoAdapter = new DestinationInfoAdapter(this.shipImageUtils, this, requireContext());
        this.adapter = destinationInfoAdapter;
        destinationInfoAdapter.setOnCruiseItineraryInteractionListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_destination_info, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        String string = getArguments().getString(ARGS_KEY_VOYAGE_DATE, "");
        int i = getArguments().getInt(ARGS_KEY_VOYAGE_DAY, 0);
        if (i != 0) {
            this.viewModel.getDestinationInfoDayLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.updateUI((DestinationInfo) obj);
                }
            });
            this.viewModel.setVoyageDay(i);
        } else {
            this.viewModel.getDestinationInfoLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.updateUI((DestinationInfo) obj);
                }
            });
            DestinationInfoViewModel destinationInfoViewModel = this.viewModel;
            if (string.isEmpty()) {
                string = OnBoardDateUtils.formatCurrentLocalDate();
            }
            destinationInfoViewModel.setDateStr(string);
        }
        this.headerLayout = (HeaderLayout) view.findViewById(R.id.headerLayout);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.destination_info_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(this.adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUI(DestinationInfo destinationInfo) {
        if (destinationInfo != null && destinationInfo.getArticles() != null && !destinationInfo.getArticles().isEmpty()) {
            this.headerLayout.setHeaderText(OnBoardDateUtils.buildDisplayDateFull(destinationInfo.getVoyageDay().getDateStr(), destinationInfo.getVoyageDay().getDay()));
            focusOnViewForAccessibility(this.headerLayout.getHeaderView().getTitleTextView(), 550L);
            this.adapter.setCruiseItinerary(destinationInfo);
            this.viewModel.trackDestinationInfoState(destinationInfo.getPort().getName());
            return;
        }
        showGeneralServiceErrorBanner();
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.OnCruiseItineraryInteractionListener
    public void onGoingAshoreCtaClicked(String voyageDay) {
        this.viewModel.trackGoingAshoreAction();
        this.foundationListener.stepToTheRight(GoingAshoreFragment.newInstance(voyageDay));
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.OnCruiseItineraryInteractionListener
    public void onDisneyPortMapCtaClicked(String portId, String portName) {
        this.viewModel.trackDisneyPortMapAction(portName);
        this.foundationListener.stepToTheRight(DisneyPortMapFragment.newInstance(portId, portName, MapType.PortMap));
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.OnCruiseItineraryInteractionListener
    public void onPortShoppingCtaClicked(String portId, String portName) {
        this.viewModel.trackPortShoppingMapAction(portName);
        this.foundationListener.stepToTheRight(DisneyPortMapFragment.newInstance(portId, getString(R.string.portShoppingMap_label), MapType.PortShoppingMap));
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(final String url) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R$string.misc_openInBrowser);
        builder.setNegativeButton(R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.DestinationInfoFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$onHyperlinkClicked$0(url, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHyperlinkClicked$0(String str, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.putExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, true);
        intent.setData(Uri.parse(str));
        requireActivity().startActivity(intent);
    }

    public static NavigationEntry getNavigationEntry(String dayParam) {
        return new FragmentNavigationEntry.Builder(newInstance((dayParam == null || dayParam.isEmpty()) ? 0 : Integer.parseInt(dayParam))).withContainerId(R$id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }
}
