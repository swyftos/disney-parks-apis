package com.disney.wdpro.facilityui.maps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.facilityui.m2;
import com.google.common.collect.a1;
import com.google.common.collect.y0;
import gp.x;
import hp.PinStackDialogData;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends p implements a {
    protected d finderInfoWindowDialogFragment;
    protected r mapConfiguration;
    private s mapLocationChangeListener = null;
    private cp.a mapPermissionLifecycleObserver;

    @Inject
    protected cp.b mapPermissionLifecycleObserverFactory;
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
        this.mapConfiguration = ((com.disney.wdpro.facilityui.b) requireActivity().getApplication()).q().c();
        this.mapPermissionLifecycleObserver = this.mapPermissionLifecycleObserverFactory.a(requireActivity().getActivityResultRegistry());
        getLifecycle().a(this.mapPermissionLifecycleObserver);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mapProvider = this.mapProviderDelegate.a();
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(m2.finder_locate_me, viewGroup, false);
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
        this.mapPermissionLifecycleObserver.H0();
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
        a1<String, x> a1VarA = pinStackDialogData.a();
        gp.q filter = pinStackDialogData.getFilter();
        if (isAdded() && isVisible() && getFragmentManager().p0("dialog") == null) {
            d dVarP0 = d.p0(y0.s(listC), waitTimesEvent, schedulesEvent, a1VarA, filter, z);
            this.finderInfoWindowDialogFragment = dVarP0;
            dVarP0.show(getFragmentManager(), "dialog");
        }
    }
}
