package com.disney.wdpro.myplanrevamp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.maps.DisneyMapFragment;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.maps.provider.MyPlanMapMarkerBean;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\u0016\u0010\u0015\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0016\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanMapFragment;", "Lcom/disney/wdpro/facilityui/maps/DisneyMapFragment;", "<init>", "()V", "mapListViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanMapListViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "", "observeLiveData", "loadMapPins", "markerBean", "", "Lcom/disney/wdpro/facilityui/maps/provider/MyPlanMapMarkerBean;", "refreshBounds", "markerBeans", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanMapFragment extends DisneyMapFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private MyPlanMapListViewModel mapListViewModel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanMapFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanMapFragment;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MyPlanMapFragment newInstance() {
            return new MyPlanMapFragment(null);
        }
    }

    private MyPlanMapFragment() {
    }

    public /* synthetic */ MyPlanMapFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void loadMapPins(List<MyPlanMapMarkerBean> markerBean) {
        getMapProvider().setPlanListMapFacilities(markerBean);
        refreshBounds(markerBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeLiveData() {
        MyPlanMapListViewModel myPlanMapListViewModel = this.mapListViewModel;
        if (myPlanMapListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
            myPlanMapListViewModel = null;
        }
        myPlanMapListViewModel.getMapMarkerList().observe(getViewLifecycleOwner(), new MyPlanMapFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanMapFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanMapFragment.observeLiveData$lambda$1(this.f$0, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(MyPlanMapFragment myPlanMapFragment, List list) {
        Intrinsics.checkNotNull(list);
        myPlanMapFragment.loadMapPins(list);
        return Unit.INSTANCE;
    }

    private final void refreshBounds(List<MyPlanMapMarkerBean> markerBeans) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = markerBeans.iterator();
        while (it.hasNext()) {
            FinderItem finderItem = ((MyPlanMapMarkerBean) it.next()).getFinderItem();
            LatLng latLng = (finderItem.getLatitude() == TangramUtils.DEFAULT_ZERO_MARGIN || finderItem.getLongitude() == TangramUtils.DEFAULT_ZERO_MARGIN) ? null : new LatLng(finderItem.getLatitude(), finderItem.getLongitude());
            if (latLng != null) {
                arrayList.add(latLng);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            LatLng latLng2 = (LatLng) CollectionsKt.first((List) arrayList);
            getMapProvider().moveCamera(new LatitudeLongitude(latLng2.latitude, latLng2.longitude), getMapConfiguration().getDefZoom());
            return;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builder.include((LatLng) it2.next());
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        int dimension = (int) getResources().getDimension(R.dimen.padding_large);
        getMapProvider().getBaiduMap().animateMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBoundsBuild, dimension, dimension, dimension, dimension));
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) application).getMyPlanRevampUIComponent().inject(this);
        this.mapListViewModel = (MyPlanMapListViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanMapListViewModel.class);
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.facilityui.maps.DisneyMapFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getMapProvider().setMapLoadedListener(new BaseMapProvider.MapLoadedListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanMapFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.facilityui.maps.provider.BaseMapProvider.MapLoadedListener
            public final void onMapLoaded() {
                this.f$0.observeLiveData();
            }
        });
    }
}
