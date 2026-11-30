package com.disney.wdpro.facilityui.fragments;

import android.app.Activity;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.squareup.otto.Subscribe;
import hp.PinStackDialogData;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class m1 extends com.disney.wdpro.facilityui.maps.b implements ep.e, com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a, com.disney.wdpro.facilityui.maps.provider.a.b, z0 {
    protected static final String BOUNDS_ARGS = "boundsArgs";
    private static final String ERROR_BANNER_TAG = "error_banner_tag";
    private static final double TAP_CLUSTER_DISTANCE = 1.0E-4d;
    private com.google.common.collect.a1<String, gp.x> ancestors;
    private com.disney.wdpro.facilityui.event.e charactersEvent;
    private com.disney.wdpro.facilityui.maps.d dialog;

    @Inject
    protected com.disney.wdpro.facilityui.manager.k facetCategoryConfig;
    private List<gp.x> facilities;

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected com.disney.wdpro.facilityui.business.u facilityLocationRule;

    @Inject
    protected com.disney.wdpro.facilityui.business.v facilityStatusRule;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x> groupedFacilities;
    protected com.disney.wdpro.facilityui.adapters.h infoWindowAdapter;
    private com.disney.wdpro.facilityui.adapters.f infoWindowViewHolder;

    @Inject
    LiveConfigurations liveConfigurations;
    protected ep.d mLastSelectedMarker;
    protected int mMapPadding;
    protected h1 mapListener;
    private a mapLocationChangeListener;
    private List<gp.x> nearbyFacilities;

    @Inject
    protected List<gp.a0> parkHours;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;

    @Inject
    protected oo.e0 schedulesRepository;
    private FinderClusterItem selectedItem;
    private boolean showBounds;

    @Inject
    com.disney.wdpro.facilityui.maps.provider.m travelTimeProvider;
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;

    private static class a extends com.disney.wdpro.facilityui.maps.s {
        private final WeakReference<h1> mapListenerRef;
        private final WeakReference<com.disney.wdpro.facilityui.maps.provider.h> mapProviderRef;

        @Override // com.disney.wdpro.facilityui.maps.s, com.disney.wdpro.facilityui.maps.provider.g
        public void onLocationChange(Location location) {
            WeakReference<h1> weakReference = this.mapListenerRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            h1 h1Var = this.mapListenerRef.get();
            if (this.mapConfiguration.getDestinationPropertyBounds().b(new com.disney.wdpro.commons.utils.p(location.getLatitude(), location.getLongitude()))) {
                h1Var.e(true);
                return;
            }
            WeakReference<com.disney.wdpro.facilityui.maps.provider.h> weakReference2 = this.mapProviderRef;
            if (weakReference2 != null && weakReference2.get() != null) {
                this.mapProviderRef.get().setMyLocationEnabled(false);
            }
            h1Var.e(false);
        }

        private a(h1 h1Var, com.disney.wdpro.facilityui.maps.r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar) {
            super(rVar, hVar);
            this.mapListenerRef = new WeakReference<>(h1Var);
            this.mapProviderRef = new WeakReference<>(hVar);
        }
    }

    private gp.x q0(gp.x xVar) {
        com.google.common.collect.a1<String, gp.x> a1Var = this.ancestors;
        gp.x xVar2 = a1Var != null ? (gp.x) a1Var.get(xVar.getAncestorFacilityId()) : null;
        return xVar2 != null ? xVar2 : xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(PinStackDialogData pinStackDialogData) {
        showPinStackDialog(pinStackDialogData, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(int i) {
        ep.d dVar = this.mLastSelectedMarker;
        if (dVar == null || !dVar.b()) {
            return;
        }
        this.mLastSelectedMarker.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t0(FinderClusterItem finderClusterItem, gp.x xVar) {
        return Math.abs(finderClusterItem.c().getLatitude() - xVar.getLatitude()) <= 1.0E-4d && Math.abs(finderClusterItem.c().getLongitude() - xVar.getLongitude()) <= 1.0E-4d && !this.nearbyFacilities.contains(xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(com.disney.wdpro.commons.utils.p pVar) {
        this.mapListener.c();
    }

    private void w0() {
        a aVar = this.mapLocationChangeListener;
        if (aVar != null) {
            aVar.mapListenerRef.clear();
            this.mapLocationChangeListener.mapProviderRef.clear();
        }
    }

    @Override // ep.e
    public void L(final FinderClusterItem finderClusterItem) {
        this.selectedItem = finderClusterItem;
        this.nearbyFacilities.clear();
        this.nearbyFacilities.addAll(finderClusterItem.m1());
        com.google.common.collect.g0.q(this.groupedFacilities.C()).k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.fragments.i1
            public final boolean apply(Object obj) {
                return this.a.t0(finderClusterItem, (gp.x) obj);
            }
        }).j(this.nearbyFacilities);
        this.infoWindowAdapter.n0(this.nearbyFacilities, this.ancestors);
        if (this.nearbyFacilities.size() == 1 && (this.nearbyFacilities.get(0) instanceof gp.v)) {
            gp.v vVar = (gp.v) this.nearbyFacilities.get(0);
            vVar.m(null);
            this.travelTimeProvider.a(vVar);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a
    public View getInfoWindow(ep.d dVar) {
        if (getActivity() != null && this.selectedItem != null) {
            this.mapListener.b();
            if (!this.selectedItem.a() && this.nearbyFacilities.size() <= 1) {
                this.mLastSelectedMarker = dVar;
                if (this.infoWindowViewHolder == null) {
                    this.infoWindowViewHolder = this.infoWindowAdapter.createViewHolder(this.mapProvider.getMapView(), 0);
                }
                com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
                if (iVar != null) {
                    this.infoWindowAdapter.r0(iVar);
                }
                com.disney.wdpro.facilityui.event.g gVar = this.schedulesEvent;
                if (gVar != null) {
                    this.infoWindowAdapter.q0(gVar);
                }
                this.infoWindowAdapter.bindViewHolder(this.infoWindowViewHolder, 0);
                this.mapProvider.setMarkerWithInfoWindow(dVar, ((RecyclerView.g0) this.infoWindowViewHolder).itemView);
                return ((RecyclerView.g0) this.infoWindowViewHolder).itemView;
            }
            final PinStackDialogData pinStackDialogData = new PinStackDialogData(this.infoWindowAdapter.g0(), this.waitTimesEvent, this.schedulesEvent, this.ancestors, new gp.q.a().h());
            this.mapProvider.getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.r0(pinStackDialogData);
                }
            });
        }
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(com.disney.wdpro.facilityui.maps.r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar) {
        return new a(this.mapListener, rVar, hVar);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a
    public View m() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super/*androidx.fragment.app.Fragment*/.onAttach(activity);
        if (!(activity instanceof bn.b)) {
            throw new IllegalStateException("Activity must extends " + bn.b.class.getName());
        }
        if (activity instanceof h1) {
            this.mapListener = (h1) activity;
            return;
        }
        throw new IllegalStateException("Activity must implement " + h1.class.getName());
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() == null || !getArguments().containsKey(BOUNDS_ARGS)) {
            return;
        }
        this.showBounds = getArguments().getBoolean(BOUNDS_ARGS);
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.mMapPadding = (int) getResources().getDimension(com.disney.wdpro.facilityui.h2.margin_small);
        setupMap();
        com.disney.wdpro.facilityui.adapters.h hVar = new com.disney.wdpro.facilityui.adapters.h(requireActivity(), this.facilityLocationRule, this.facilityStatusRule, this.facilityConfig, true, this.liveConfigurations, this.glueTextUtil);
        this.infoWindowAdapter = hVar;
        hVar.o0(new com.disney.wdpro.facilityui.adapters.e.d() { // from class: com.disney.wdpro.facilityui.fragments.j1
            @Override // com.disney.wdpro.facilityui.adapters.e.d
            public final void a(int i) {
                this.a.s0(i);
            }
        });
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public void onDestroy() {
        super.onDestroy();
        this.mapListener = null;
        w0();
        this.mapLocationChangeListener = null;
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onResume() {
        super.onResume();
        this.mapListener.g(this);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a.b
    public void s(ep.d dVar) {
        this.mapListener.d("OpenPinDetail", this.selectedItem);
        this.mapListener.a(q0(this.selectedItem.getFacility()));
    }

    protected void setupMap() {
        this.mapProvider.setInfoWindowAdapter(this);
        this.mapProvider.setOnInfoWindowClickListener(this);
        this.mapProvider.setOnMapClickListener(new com.disney.wdpro.facilityui.maps.provider.h.a() { // from class: com.disney.wdpro.facilityui.fragments.k1
            @Override // com.disney.wdpro.facilityui.maps.provider.h.a
            public final void a(com.disney.wdpro.commons.utils.p pVar) {
                this.a.u0(pVar);
            }
        });
        if (this.showBounds) {
            displayBounds(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.getDestinationPropertyBounds());
        }
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            ((com.disney.wdpro.facilityui.maps.provider.a) bVar).setOnFacilitySelectedListener(this);
        }
        w0();
        a aVar = (a) getMapLocationChangeListener(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration, this.mapProvider);
        this.mapLocationChangeListener = aVar;
        this.mapProvider.setLocationChangeListener(aVar);
    }

    @Subscribe
    public void v0(com.disney.wdpro.facilityui.maps.provider.m.a aVar) {
        if (aVar != null && aVar.b() && this.nearbyFacilities.size() == 1 && this.infoWindowViewHolder != null && (this.nearbyFacilities.get(0) instanceof gp.v)) {
            ((gp.v) this.nearbyFacilities.get(0)).m(aVar.getTravelTimeInMinutes());
            this.infoWindowAdapter.n0(this.nearbyFacilities, this.ancestors);
            this.infoWindowAdapter.bindViewHolder(this.infoWindowViewHolder, 0);
        }
    }
}
