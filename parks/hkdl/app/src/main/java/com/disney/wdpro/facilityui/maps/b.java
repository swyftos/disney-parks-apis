package com.disney.wdpro.facilityui.maps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import au.x;
import bu.PinStackDialogData;
import com.google.common.collect.j0;
import com.google.common.collect.l0;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class b extends p implements a {
    protected d finderInfoWindowDialogFragment;
    protected r mapConfiguration;
    private s mapLocationChangeListener = null;
    private st.a mapPermissionLifecycleObserver;

    @Inject
    protected st.b mapPermissionLifecycleObserverFactory;
    protected wt.b mapProvider;

    @Inject
    @Named("legacyDisneyMapProviderDelegate")
    protected wt.i mapProviderDelegate;

    @Override // com.disney.wdpro.facilityui.maps.a
    public wt.h currentMapProvider() {
        return this.mapProvider;
    }

    public void displayBounds(bp.q qVar) {
        this.mapProvider.displayBounds(qVar);
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected abstract s getMapLocationChangeListener(r rVar, wt.h hVar);

    @Override // com.disney.wdpro.facilityui.maps.p
    protected wt.b getMapProvider() {
        return this.mapProvider;
    }

    protected int layoutId() {
        return this.mapProvider.mapLayoutResourceId();
    }

    @Override // com.disney.wdpro.facilityui.maps.a
    public wt.i mapProviderDelegate() {
        return this.mapProviderDelegate;
    }

    @Override // com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mapConfiguration = ((ls.b) requireActivity().getApplication()).k().g();
        this.mapPermissionLifecycleObserver = this.mapPermissionLifecycleObserverFactory.a(requireActivity().getActivityResultRegistry());
        getLifecycle().a(this.mapPermissionLifecycleObserver);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mapProvider = this.mapProviderDelegate.a();
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(l2.finder_locate_me, viewGroup, false);
        View viewInflate = layoutInflater.inflate(layoutId(), viewGroup2, false);
        this.mapProvider.onCreate(bundle, viewInflate, this);
        viewGroup2.addView(viewInflate, 0);
        return viewGroup2;
    }

    public void onDestroy() {
        super.onDestroy();
        this.mapProvider.onDestroy();
    }

    @Override // com.disney.wdpro.commons.f
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.mapProvider.onHiddenChanged(z);
        if (z) {
            return;
        }
        this.mapPermissionLifecycleObserver.Y1();
    }

    public void onLowMemory() {
        super.onLowMemory();
        this.mapProvider.onLowMemory();
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        this.mapProvider.onPause();
    }

    @Override // com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        this.mapProvider.onResume();
        reloadMapIfMapProviderConfigIsInvalid(getParentFragmentManager(), this);
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(Bundle bundle) {
        this.mapProvider.onSaveInstanceState(bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.disney.wdpro.commons.f
    public void onStart() {
        super.onStart();
        this.mapProvider.onStart();
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        super.onStop();
        this.mapProvider.onStop();
    }

    @Override // com.disney.wdpro.facilityui.maps.p
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        s mapLocationChangeListener = getMapLocationChangeListener(this.mapConfiguration, this.mapProvider);
        this.mapLocationChangeListener = mapLocationChangeListener;
        this.mapProvider.setLocationChangeListener(mapLocationChangeListener);
    }

    protected void showPinStackDialog(PinStackDialogData pinStackDialogData, boolean z) {
        List<x> listC = pinStackDialogData.c();
        ws.i waitTimesEvent = pinStackDialogData.getWaitTimesEvent();
        ws.g schedulesEvent = pinStackDialogData.getSchedulesEvent();
        l0<String, x> l0VarA = pinStackDialogData.a();
        au.q filter = pinStackDialogData.getFilter();
        if (isAdded() && isVisible() && getFragmentManager().o0("dialog") == null) {
            d dVarV2 = d.v2(j0.q(listC), waitTimesEvent, schedulesEvent, l0VarA, filter, z);
            this.finderInfoWindowDialogFragment = dVarV2;
            dVarV2.show(getFragmentManager(), "dialog");
        }
    }
}
