package com.go.disney.disneycruise.onboard.content.feature.spotlight.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.analytics.SpotlightAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.adapter.SpotlightDetailsAdapter;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class SpotlightDetailsFragment extends DclFragment implements OnHyperlinkClickListener {
    public static final String ARGS_KEY_SPOTLIGHT_ITEM = "spotlightItem";
    private SpotlightDetailsAdapter adapter;

    @Inject
    SpotlightAnalytics analytics;

    @Inject
    ShipImageUtils shipImageUtils;
    private SpotlightItem spotlightItem;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static SpotlightDetailsFragment newInstance(SpotlightItem spotlightItem) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARGS_KEY_SPOTLIGHT_ITEM, spotlightItem);
        SpotlightDetailsFragment spotlightDetailsFragment = new SpotlightDetailsFragment();
        spotlightDetailsFragment.setArguments(bundle);
        return spotlightDetailsFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardSpotlightComponent().inject(this);
        this.spotlightItem = (SpotlightItem) getArguments().getSerializable(ARGS_KEY_SPOTLIGHT_ITEM);
        SpotlightDetailsAdapter spotlightDetailsAdapter = new SpotlightDetailsAdapter(this.shipImageUtils, this);
        this.adapter = spotlightDetailsAdapter;
        spotlightDetailsAdapter.setSpotlightInfo(this.spotlightItem);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_spotlight_details, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.spotlight_rv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(this.adapter);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        trackState();
    }

    protected void trackState() {
        this.analytics.trackSpotlightDetailsState(this.spotlightItem);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(final String url) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R$string.misc_openInBrowser);
        builder.setNegativeButton(R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.spotlight.ui.SpotlightDetailsFragment$$ExternalSyntheticLambda0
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

    public static NavigationEntry getNavigationEntry(String name, String description, String imageUrl) {
        return new FragmentNavigationEntry.Builder(newInstance(new SpotlightItem(name, description, imageUrl))).withContainerId(R$id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }
}
