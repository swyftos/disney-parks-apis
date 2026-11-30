package com.disney.wdpro.facilityui.maps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.l2;
import com.google.common.collect.v0;
import com.google.common.collect.x0;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import ro.x;
import so.PinStackDialogData;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class b extends p implements a {
    protected d finderInfoWindowDialogFragment;
    protected r mapConfiguration;
    private s mapLocationChangeListener = null;
    private no.a mapPermissionLifecycleObserver;

    @Inject
    protected no.b mapPermissionLifecycleObserverFactory;
    protected com.disney.wdpro.facilityui.maps.provider.b mapProvider;

    @Inject
    @Named(com.disney.wdpro.facilityui.d.LEGACY_DISNEY_MAP_PROVIDER_DELEGATE)
    protected com.disney.wdpro.facilityui.maps.provider.i mapProviderDelegate;

    @Override // com.disney.wdpro.facilityui.maps.a
    public com.disney.wdpro.facilityui.maps.provider.h currentMapProvider() {
        return this.mapProvider;
    }

    public void displayBounds(com.disney.wdpro.commons.utils.q qVar) {
        this.mapProvider.displayBounds(qVar);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected abstract s getMapLocationChangeListener(r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar);

    @Override // com.disney.wdpro.facilityui.maps.p
    protected com.disney.wdpro.facilityui.maps.provider.b getMapProvider() {
        return this.mapProvider;
    }

    protected int layoutId() {
        return this.mapProvider.mapLayoutResourceId();
    }

    @Override // com.disney.wdpro.facilityui.maps.a
    public com.disney.wdpro.facilityui.maps.provider.i mapProviderDelegate() {
        return this.mapProviderDelegate;
    }

    @Override // com.disney.wdpro.facilityui.maps.p
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mapConfiguration = ((com.disney.wdpro.facilityui.b) requireActivity().getApplication()).m().c();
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
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        this.mapProvider.onDestroy();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.mapProvider.onHiddenChanged(z);
        if (z) {
            return;
        }
        this.mapPermissionLifecycleObserver.O();
    }

    public void onLowMemory() {
        super/*androidx.fragment.app.Fragment*/.onLowMemory();
        this.mapProvider.onLowMemory();
    }

    public void onPause() {
        super.onPause();
        this.mapProvider.onPause();
    }

    @Override // com.disney.wdpro.facilityui.maps.p
    public void onResume() {
        super.onResume();
        this.mapProvider.onResume();
        reloadMapIfMapProviderConfigIsInvalid(getParentFragmentManager(), this);
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.mapProvider.onSaveInstanceState(bundle);
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        this.mapProvider.onStart();
    }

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
        com.disney.wdpro.facilityui.event.i waitTimesEvent = pinStackDialogData.getWaitTimesEvent();
        com.disney.wdpro.facilityui.event.g schedulesEvent = pinStackDialogData.getSchedulesEvent();
        x0<String, x> x0VarA = pinStackDialogData.a();
        ro.q filter = pinStackDialogData.getFilter();
        if (isAdded() && isVisible() && getFragmentManager().o0("dialog") == null) {
            d dVarZ = d.Z(v0.r(listC), waitTimesEvent, schedulesEvent, x0VarA, filter, z);
            this.finderInfoWindowDialogFragment = dVarZ;
            dVarZ.show(getFragmentManager(), "dialog");
        }
    }
}
