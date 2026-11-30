package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.common.view.MessageWithIconView;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.analytics.DisneyPortMapAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModel;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel.DisneyPortMapViewModelFactory;
import com.go.disney.disneycruise.onboard.content.widget.photoview.PhotoViewAttacher;
import com.go.disney.disneycruise.onboard.data.content.model.MapType;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.widget.HeaderLayout;
import com.google.common.base.Strings;
import java.util.Locale;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DisneyPortMapFragment extends DclFragment {
    private static final String FROM_CONTEXTUAL_DASHBOARD = "FromContextualDashboard";
    private static final String FROM_DEEP_LINK = "FromDeepLink";
    private static final String KEY_CMP = "cmp";
    private static final String KEY_ID = "keyID";
    private static final String KEY_TITLE = "keyTitle";
    private static final String MAP_TYPE = "MapType";
    private static final String PORT_ID_SUFFIX = ";type=port";

    @Inject
    DisneyPortMapAnalytics analytics;
    private String analyticsPageName;
    private HeaderLayout headerLayout;
    private RelativeLayout loader;
    private ImageView mapImageView;
    private MessageWithIconView messageWithIconView;
    private DisneyPortMapViewModel viewModel;

    @Inject
    DisneyPortMapViewModelFactory viewModelFactory;
    private String portId = "";
    private String mapType = "";
    private String cmp = "";
    private boolean fromDeepLink = false;
    private boolean fromContextualDashboard = false;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static DisneyPortMapFragment newInstance(String id, MapType mapTye) {
        return newInstance(id, null, mapTye, false, null);
    }

    public static DisneyPortMapFragment newInstance(String id, String title, MapType mapTye) {
        return newInstance(id, title, mapTye, false, null);
    }

    public static DisneyPortMapFragment newInstance(String id, String title, MapType mapTye, boolean fromDeepLink, String cmp) {
        DisneyPortMapFragment disneyPortMapFragment = new DisneyPortMapFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_ID, id);
        bundle.putString(KEY_TITLE, title);
        bundle.putString(MAP_TYPE, mapTye.getValue());
        bundle.putBoolean(FROM_DEEP_LINK, fromDeepLink);
        bundle.putString("cmp", cmp);
        disneyPortMapFragment.setArguments(bundle);
        return disneyPortMapFragment;
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [com.disney.wdpro.aligator.FragmentNavigationEntry] */
    public static FragmentNavigationEntry getNavigationEntry(String id, String cmp) {
        DisneyPortMapFragment disneyPortMapFragment = new DisneyPortMapFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_ID, id);
        bundle.putBoolean(FROM_DEEP_LINK, false);
        bundle.putBoolean(FROM_CONTEXTUAL_DASHBOARD, true);
        bundle.putString("cmp", cmp);
        disneyPortMapFragment.setArguments(bundle);
        return new FragmentNavigationEntry.Builder(disneyPortMapFragment).withContainerId(R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) requireActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardDisneyPortMapComponent().inject(this);
        DisneyPortMapViewModel disneyPortMapViewModel = (DisneyPortMapViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(DisneyPortMapViewModel.class);
        this.viewModel = disneyPortMapViewModel;
        disneyPortMapViewModel.getDisneyPortMapLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Resource resource) {
        if (resource instanceof Resource.Success) {
            hideLoader();
            hideErrorMessage();
            this.mapImageView.setImageDrawable((Drawable) resource.getData());
        } else {
            if (resource instanceof Resource.Error) {
                hideLoader();
                if (this.fromDeepLink) {
                    showErrorMessage();
                    return;
                } else {
                    showGeneralServiceErrorBanner(true);
                    return;
                }
            }
            if (resource instanceof Resource.Loading) {
                hideErrorMessage();
                showLoader();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_disney_port_map, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mapImageView = (ImageView) view.findViewById(R.id.disney_port_map_imageView);
        this.loader = (RelativeLayout) view.findViewById(R.id.spinner_layout);
        this.headerLayout = (HeaderLayout) view.findViewById(R.id.headerLayout);
        this.messageWithIconView = (MessageWithIconView) view.findViewById(R.id.port_error);
        if (getArguments() != null) {
            this.mapType = getArguments().getString(MAP_TYPE);
            String string = getArguments().getString(KEY_TITLE);
            if (string != null) {
                this.headerLayout.setHeaderText(string);
                String strReplace = string.toLowerCase(Locale.US).replace(" ", "");
                this.analyticsPageName = strReplace;
                trackState(strReplace);
            }
            boolean z = getArguments().getBoolean(FROM_DEEP_LINK);
            this.fromDeepLink = z;
            if (z) {
                this.headerLayout.getHeaderView().setVisibility(8);
            }
            this.portId = getPortId();
            this.cmp = getArguments().getString("cmp");
            this.fromContextualDashboard = getArguments().getBoolean(FROM_CONTEXTUAL_DASHBOARD);
        }
        if (this.fromContextualDashboard) {
            setPortMapFromContextual();
        } else {
            this.viewModel.setupPortNameLiveData(this.portId);
            if (Objects.equals(MapType.PortShoppingMap.getValue(), this.mapType)) {
                this.mapImageView.setContentDescription(getString(R.string.portShoppingMap_description));
                this.viewModel.getPortNameLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment$$ExternalSyntheticLambda2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.f$0.lambda$onViewCreated$1((String) obj);
                    }
                });
            } else {
                this.viewModel.getPortNameLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment$$ExternalSyntheticLambda3
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.f$0.lambda$onViewCreated$2((String) obj);
                    }
                });
            }
        }
        new PhotoViewAttacher(this.mapImageView).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.viewModel.setupDisneyPortMapImageUrlLiveData(this.portId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(String str) {
        if (Strings.isNullOrEmpty(str)) {
            return;
        }
        this.analytics.trackPortShoppingMapState(str, this.fromDeepLink, this.cmp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(String str) {
        this.mapImageView.setContentDescription(String.format(getString(R.string.portMap_description), str));
    }

    private String getPortId() {
        String string = getArguments().getString(KEY_ID);
        if (Strings.isNullOrEmpty(string) || string.contains(PORT_ID_SUFFIX)) {
            return string;
        }
        return string + PORT_ID_SUFFIX;
    }

    private void showErrorMessage() {
        this.messageWithIconView.setVisibility(0);
    }

    private void hideErrorMessage() {
        this.messageWithIconView.setVisibility(8);
    }

    private void hideLoader() {
        this.loader.setVisibility(4);
        this.mapImageView.setVisibility(0);
    }

    private void setPortMapFromContextual() {
        this.viewModel.getPortLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.DisneyPortMapFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$setPortMapFromContextual$3((Port) obj);
            }
        });
        this.viewModel.getPortDataLiveData(this.portId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPortMapFromContextual$3(Port port) {
        if (port.getMapType().equals(MapType.PortShoppingMap.getValue())) {
            this.mapImageView.setContentDescription(getString(R.string.portShoppingMap_description));
            if (Strings.isNullOrEmpty(port.getName())) {
                return;
            }
            this.analytics.trackPortShoppingMapState(port.getName(), this.fromDeepLink, this.cmp);
            return;
        }
        this.mapType = port.getMapType();
        this.mapImageView.setContentDescription(String.format(getString(R.string.portMap_description), port.getName()));
        this.headerLayout.setHeaderText(port.getShortName());
        String strReplace = port.getShortName().toLowerCase(Locale.US).replace(" ", "");
        this.analyticsPageName = strReplace;
        trackState(strReplace);
    }

    private void showLoader() {
        hideServiceErrorBanner();
        this.mapImageView.setVisibility(4);
        this.loader.setVisibility(0);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        hideServiceErrorBanner();
        this.viewModel.refresh();
    }

    protected void trackState(String pageName) {
        if (MapType.PortShoppingMap.getValue().equals(this.mapType) || this.mapType == null) {
            return;
        }
        this.analytics.trackDisneyPortMapState(pageName);
    }
}
