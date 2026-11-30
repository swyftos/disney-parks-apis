package com.disney.wdpro.facilityui.fragments.detail;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitLinearLayoutManager;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.k0;
import com.disney.wdpro.support.bottombar.b0;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import gp.w;
import gp.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import xo.FacilityCtaData;

/* JADX INFO: loaded from: classes3.dex */
public class n extends com.disney.wdpro.commons.viewmodels.b<k0> implements b0 {
    private static final String BACK_NAVIGATION_PARAM = "back_navigation_identifiers";
    private static final String DEEPLINK_CONTEXT_EXPEDITED_ACCESS = "expeditedAccess";
    public static final String DETAILS_CONTEXT_PARAM = "DetailsContext";
    private static final String ENTITLEMENT_ID_PARAM = "entitlementId";
    private static final String FACILITY_ID_PARAM = "facilityId";
    private static final String FACILITY_NAME_PARAM = "facilityName";
    public static final String FACILITY_PARAM = "facility";
    public static final String HEADER_PARAM = "headerValue";
    private static final String HIDE_RELATED_LOCATION_AREA_PARAM = "hideRelatedLocationArea";
    private static final String LOCATION_SOURCE = "locationSource";
    public static final String TAG = "n";
    private com.disney.wdpro.support.util.b accessibilityUtil;
    private com.disney.wdpro.facilityui.fragments.detail.c adapter;
    private ro.f binding;
    private String deeplinkContextValue;
    private String entitlementId;

    @Inject
    protected c expeditedAccessDataProvider;
    private List<FacilityFacet> facets;

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected gp.l facilityDetailScreenConfigsWrapper;
    private String facilityId;

    @Inject
    protected com.disney.wdpro.facilityui.manager.p facilityManager;
    private String facilityName;

    @Inject
    com.disney.wdpro.facilityui.util.p fdsFacilityAvailabilityChecker;
    private p finderDetailModel;
    private x finderItem;

    @Inject
    protected e forecastedWaitTimeDataProvider;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;
    private com.disney.wdpro.support.anim.h headerAnimation;
    ArrayList<String> hideCtasFromDeeplink;
    private int locationSource;

    @Inject
    protected com.disney.wdpro.commons.x time;
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;

    class a implements r {
        final /* synthetic */ String val$currentFacilityId;
        final /* synthetic */ com.disney.wdpro.facilityui.manager.p.b val$event;

        a(String str, com.disney.wdpro.facilityui.manager.p.b bVar) {
            this.val$currentFacilityId = str;
            this.val$event = bVar;
        }

        @Override // com.disney.wdpro.facilityui.fragments.detail.r
        public void a() {
            ((k0) n.this.getViewModel()).J();
            ((k0) n.this.getViewModel()).D(n.this.finderItem, n.this.facilityId);
            ((k0) n.this.getViewModel()).H();
            n nVar = n.this;
            nVar.facilityManager.d(this.val$currentFacilityId, nVar);
            if (n.this.entitlementId == null) {
                ((k0) n.this.getViewModel()).F(n.this.finderItem);
            }
            if (((p) this.val$event.getPayload()).e().getType() == w.a.CHARACTERS) {
                ((k0) n.this.getViewModel()).B(n.this.finderDetailModel);
            }
            n.this.l1();
            HashMap map = new HashMap();
            map.put(FinderDetailsActivity.TRACKING_FACILITY_ID, n.this.finderItem.getId());
            map.put(FinderDetailsActivity.TRACKING_FACILITY_NAME, n.this.finderItem.getName());
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) n.this).crashHelper;
            String str = FinderDetailsActivity.TRACKING_PAGE_LOAD_TIME;
            oVar.trackTimedActionUpdate(str, map);
            ((com.disney.wdpro.commons.f) n.this).crashHelper.trackTimedActionEnd(str);
        }
    }

    public interface b {
        void a(ExpeditedAccessDataModel expeditedAccessDataModel);
    }

    public interface c {
        ExpeditedAccessDataModel a();

        void b(String str, b bVar);
    }

    public interface d {
        void a(List<o80.a> list);
    }

    public interface e {
        void a(String str, d dVar);
    }

    private void C0() {
        this.adapter.p0(this.binding.detailRecyclerView);
        if (this.accessibilityUtil.z()) {
            return;
        }
        this.binding.detailRecyclerView.removeOnScrollListener(this.headerAnimation);
    }

    private void D0(x xVar) {
        this.facilityDetailScreenConfigsWrapper.a(xVar.getBuildingFacilityType().getType()).b().a(xVar);
    }

    private ExpeditedAccessDataModel F0() {
        c cVar = this.expeditedAccessDataProvider;
        if (cVar == null) {
            return null;
        }
        return cVar.a();
    }

    private ArrayList<String> G0(ArrayList<String> arrayList, x xVar) {
        if (arrayList != null) {
            return arrayList;
        }
        return (xVar == null || xVar.hideCTAs() == null) ? new ArrayList<>() : xVar.hideCTAs();
    }

    private void L0() {
        if (this.accessibilityUtil.z()) {
            return;
        }
        this.binding.detailRecyclerView.addOnScrollListener(this.headerAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(String str, final r rVar, final ExpeditedAccessDataModel expeditedAccessDataModel) {
        this.forecastedWaitTimeDataProvider.a(str, new d() { // from class: com.disney.wdpro.facilityui.fragments.detail.m
            @Override // com.disney.wdpro.facilityui.fragments.detail.n.d
            public final void a(List list) {
                this.a.O0(expeditedAccessDataModel, rVar, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0(r rVar, List list) {
        O0(null, list, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(com.disney.wdpro.facilityui.event.i iVar) {
        this.waitTimesEvent = iVar;
        p1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(com.disney.wdpro.dash.couchbase.g gVar) {
        if (gVar.isEmpty()) {
            return;
        }
        this.facets = ((Facility) gVar.get(0)).getFacets();
        n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(Object obj) {
        n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(FacilityCtaData facilityCtaData) {
        if (facilityCtaData != null) {
            o1(facilityCtaData);
        }
    }

    private void W0(final String str, final r rVar) {
        final ExpeditedAccessDataModel expeditedAccessDataModelF0 = F0();
        if (expeditedAccessDataModelF0 != null) {
            this.forecastedWaitTimeDataProvider.a(str, new d() { // from class: com.disney.wdpro.facilityui.fragments.detail.e
                @Override // com.disney.wdpro.facilityui.fragments.detail.n.d
                public final void a(List list) {
                    this.a.M0(expeditedAccessDataModelF0, rVar, list);
                }
            });
        } else if (y.b(this.entitlementId) || y.b(this.deeplinkContextValue) || !this.deeplinkContextValue.equalsIgnoreCase(DEEPLINK_CONTEXT_EXPEDITED_ACCESS)) {
            this.forecastedWaitTimeDataProvider.a(str, new d() { // from class: com.disney.wdpro.facilityui.fragments.detail.g
                @Override // com.disney.wdpro.facilityui.fragments.detail.n.d
                public final void a(List list) {
                    this.a.Q0(rVar, list);
                }
            });
        } else {
            this.expeditedAccessDataProvider.b(this.entitlementId, new b() { // from class: com.disney.wdpro.facilityui.fragments.detail.f
                @Override // com.disney.wdpro.facilityui.fragments.detail.n.b
                public final void a(ExpeditedAccessDataModel expeditedAccessDataModel) {
                    this.a.P0(str, rVar, expeditedAccessDataModel);
                }
            });
        }
    }

    public static n X0(x xVar) {
        return c1(xVar, null, FinderDetailsActivity.b.DEFAULT, false, 3, null);
    }

    public static n Y0(x xVar, String str) {
        return c1(xVar, str, FinderDetailsActivity.b.DEFAULT, false, 3, null);
    }

    public static n Z0(x xVar, String str, FinderDetailsActivity.b bVar, boolean z, int i) {
        return b1(xVar, str, bVar, z, i, null, null, null);
    }

    public static n a1(x xVar, String str, FinderDetailsActivity.b bVar, boolean z, int i, String str2, ArrayList<String> arrayList, String str3, String str4, ArrayList<String> arrayList2) {
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putSerializable(FACILITY_PARAM, xVar);
        bundle.putString(HEADER_PARAM, str);
        bundle.putSerializable(DETAILS_CONTEXT_PARAM, bVar);
        bundle.putBoolean(HIDE_RELATED_LOCATION_AREA_PARAM, z);
        bundle.putInt(LOCATION_SOURCE, i);
        bundle.putString(FACILITY_NAME_PARAM, str2);
        bundle.putStringArrayList(BACK_NAVIGATION_PARAM, arrayList);
        bundle.putString(com.disney.wdpro.facilityui.util.n.DEEPLINK_CONTEXT_PARAM, str3);
        bundle.putString(ENTITLEMENT_ID_PARAM, str4);
        bundle.putStringArrayList(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM, arrayList2);
        nVar.setArguments(bundle);
        return nVar;
    }

    public static n b1(x xVar, String str, FinderDetailsActivity.b bVar, boolean z, int i, String str2, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putSerializable(FACILITY_PARAM, xVar);
        bundle.putString(HEADER_PARAM, str);
        bundle.putSerializable(DETAILS_CONTEXT_PARAM, bVar);
        bundle.putBoolean(HIDE_RELATED_LOCATION_AREA_PARAM, z);
        bundle.putInt(LOCATION_SOURCE, i);
        bundle.putString(FACILITY_NAME_PARAM, str2);
        bundle.putStringArrayList(BACK_NAVIGATION_PARAM, arrayList);
        bundle.putStringArrayList(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM, arrayList2);
        nVar.setArguments(bundle);
        return nVar;
    }

    public static n c1(x xVar, String str, FinderDetailsActivity.b bVar, boolean z, int i, ArrayList<String> arrayList) {
        return b1(xVar, str, bVar, z, i, null, arrayList, null);
    }

    public static n d1(String str, String str2, FinderDetailsActivity.b bVar, boolean z, int i, String str3, ArrayList<String> arrayList, String str4, String str5, ArrayList<String> arrayList2) {
        n nVar = new n();
        Bundle bundle = new Bundle();
        bundle.putSerializable("facilityId", str);
        bundle.putString(HEADER_PARAM, str2);
        bundle.putSerializable(DETAILS_CONTEXT_PARAM, bVar);
        bundle.putBoolean(HIDE_RELATED_LOCATION_AREA_PARAM, z);
        bundle.putInt(LOCATION_SOURCE, i);
        bundle.putString(FACILITY_NAME_PARAM, str3);
        bundle.putStringArrayList(BACK_NAVIGATION_PARAM, arrayList);
        bundle.putString(com.disney.wdpro.facilityui.util.n.DEEPLINK_CONTEXT_PARAM, str4);
        bundle.putString(ENTITLEMENT_ID_PARAM, str5);
        bundle.putStringArrayList(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM, arrayList2);
        nVar.setArguments(bundle);
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void O0(ExpeditedAccessDataModel expeditedAccessDataModel, List<o80.a> list, r rVar) {
        if (getArguments() != null) {
            this.adapter.o0(this.finderDetailModel, (FinderDetailsActivity.b) getArguments().getSerializable(DETAILS_CONTEXT_PARAM), getArguments().getBoolean(HIDE_RELATED_LOCATION_AREA_PARAM, false), this.locationSource, this.facilityName, getArguments().getStringArrayList(BACK_NAVIGATION_PARAM), expeditedAccessDataModel, list, this.entitlementId, this.hideCtasFromDeeplink);
            rVar.a();
        }
    }

    private void j1(p pVar) {
        String name;
        if (getArguments() == null || !getArguments().containsKey(HEADER_PARAM) || TextUtils.isEmpty(getArguments().getString(HEADER_PARAM))) {
            name = !TextUtils.isEmpty(this.facilityName) ? this.facilityName : pVar.g().getName();
        } else {
            name = String.format(getArguments().getString(HEADER_PARAM), pVar.g().getBuildingFacilityType().name());
        }
        try {
            this.binding.detailSnowballHeader.setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).f(name).f(this.glueTextUtil.c(getString(o2.cb_common_header_for_accessibility))).toString());
            this.binding.detailSnowballHeader.setHeaderTitle(name);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l1() {
        if (this.adapter != null) {
            Map mapR = ((com.disney.wdpro.commons.f) this).analyticsHelper.r();
            mapR.putAll(this.adapter.h0());
            ((com.disney.wdpro.commons.f) this).analyticsHelper.d("content/finder/detail", getClass().getSimpleName(), mapR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public void V0(com.disney.wdpro.facilityui.event.e eVar) {
        if (this.adapter != null) {
            this.adapter.n0(eVar.f().get(this.finderDetailModel.g().getId()));
        }
    }

    private void n1() {
        List<FacilityFacet> list;
        com.disney.wdpro.facilityui.fragments.detail.c cVar = this.adapter;
        if (cVar == null || (list = this.facets) == null) {
            return;
        }
        cVar.i0(list);
    }

    private void o1(FacilityCtaData facilityCtaData) {
        com.disney.wdpro.facilityui.fragments.detail.c cVar = this.adapter;
        if (cVar == null || facilityCtaData == null) {
            return;
        }
        cVar.j0(facilityCtaData);
    }

    private void p1() {
        com.disney.wdpro.facilityui.event.i iVar;
        com.disney.wdpro.facilityui.fragments.detail.c cVar = this.adapter;
        if (cVar == null || (iVar = this.waitTimesEvent) == null) {
            return;
        }
        cVar.l0(iVar);
    }

    private void setUpObservers() {
        ((k0) getViewModel()).A().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.detail.h
            public final void onChanged(Object obj) {
                this.a.R0((com.disney.wdpro.facilityui.event.i) obj);
            }
        });
        ((k0) getViewModel()).x().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.detail.i
            public final void onChanged(Object obj) {
                this.a.S0((com.disney.wdpro.dash.couchbase.g) obj);
            }
        });
        ((k0) getViewModel()).z().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.detail.j
            public final void onChanged(Object obj) {
                this.a.T0(obj);
            }
        });
        ((k0) getViewModel()).y().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.detail.k
            public final void onChanged(Object obj) {
                this.a.U0((FacilityCtaData) obj);
            }
        });
        ((k0) getViewModel()).w().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.detail.l
            public final void onChanged(Object obj) {
                this.a.V0((com.disney.wdpro.facilityui.event.e) obj);
            }
        });
    }

    private void setupHeaderVisibility() {
        if (this.accessibilityUtil.z()) {
            this.binding.detailSnowballHeader.setVisibility(8);
        } else {
            this.binding.detailSnowballHeader.setVisibility(0);
        }
    }

    public com.disney.wdpro.facilityui.fragments.detail.c E0() {
        return this.adapter;
    }

    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public k0 getOrCreateViewModel(u1.c cVar) {
        return (k0) v1.d(this, cVar).a(k0.class);
    }

    @Subscribe
    public void e1(com.disney.wdpro.facilityui.manager.p.b bVar) {
        if (!bVar.isSuccess()) {
            requireActivity().finish();
            return;
        }
        this.finderDetailModel = (p) bVar.getPayload();
        x xVar = this.finderItem;
        String baseFacilityId = xVar != null ? xVar.getBaseFacilityId() : this.facilityId;
        j1(this.finderDetailModel);
        W0(baseFacilityId, new a(baseFacilityId, bVar));
    }

    @Subscribe
    public void f1(com.disney.wdpro.facilityui.manager.p.d dVar) {
        if (!dVar.isSuccess()) {
            requireActivity().finish();
            return;
        }
        x xVar = (x) dVar.getPayload();
        this.finderItem = xVar;
        D0(xVar);
    }

    @Subscribe
    public void g1(com.disney.wdpro.facilityui.event.g gVar) {
        com.disney.wdpro.facilityui.fragments.detail.c cVar;
        if (!gVar.e(this) || this.finderDetailModel == null || (cVar = this.adapter) == null) {
            return;
        }
        cVar.k0(gVar);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return androidx.camera.core.i.a(this.binding.detailRecyclerView);
    }

    public void onCreate(Bundle bundle) {
        x xVar;
        super/*com.disney.wdpro.commons.f*/.onCreate(bundle);
        setRetainInstance(true);
        Bundle arguments = getArguments();
        if (arguments == null) {
            throw new IllegalStateException("Fragment called with no arguments");
        }
        if (arguments.containsKey(FACILITY_PARAM)) {
            this.finderItem = (x) arguments.getSerializable(FACILITY_PARAM);
        } else {
            if (!arguments.containsKey("facilityId")) {
                throw new IllegalStateException("Facility Detail called with no facility");
            }
            this.facilityId = arguments.getString("facilityId");
        }
        if (arguments.containsKey(FACILITY_NAME_PARAM)) {
            this.facilityName = arguments.getString(FACILITY_NAME_PARAM);
        }
        if (arguments.containsKey(LOCATION_SOURCE)) {
            this.locationSource = arguments.getInt(LOCATION_SOURCE);
        }
        if (arguments.containsKey(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM) || ((xVar = this.finderItem) != null && xVar.hideCTAs() != null)) {
            this.hideCtasFromDeeplink = G0(arguments.getStringArrayList(com.disney.wdpro.facilityui.util.n.HIDE_CTAS_PARAM), this.finderItem);
        }
        if (getArguments().containsKey(ENTITLEMENT_ID_PARAM)) {
            this.entitlementId = getArguments().getString(ENTITLEMENT_ID_PARAM);
        }
        if (getArguments().containsKey(com.disney.wdpro.facilityui.util.n.DEEPLINK_CONTEXT_PARAM)) {
            this.deeplinkContextValue = getArguments().getString(com.disney.wdpro.facilityui.util.n.DEEPLINK_CONTEXT_PARAM);
        }
        this.accessibilityUtil = com.disney.wdpro.support.util.b.u(getContext());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ro.f fVarC = ro.f.c(layoutInflater, viewGroup, false);
        this.binding = fVarC;
        return fVarC.getRoot();
    }

    public void onPause() {
        super/*com.disney.wdpro.commons.f*/.onPause();
        C0();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        L0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        setUpObservers();
        this.binding.detailRecyclerView.setHasFixedSize(true);
        this.binding.detailRecyclerView.setLayoutManager(new SplitLinearLayoutManager(getContext()));
        this.binding.detailRecyclerView.addItemDecoration(new com.disney.wdpro.support.widget.i(view.getContext()));
        this.headerAnimation = new com.disney.wdpro.support.anim.h(view.getContext(), this.binding.detailSnowballHeader, getResources().getDimension(h2.finder_detail_facility_image_height));
        com.disney.wdpro.facilityui.fragments.detail.c cVar = new com.disney.wdpro.facilityui.fragments.detail.c(requireActivity());
        this.adapter = cVar;
        this.binding.detailRecyclerView.setAdapter(cVar);
        setupHeaderVisibility();
        String str = this.facilityId;
        if (str != null) {
            this.facilityManager.p(str);
            return;
        }
        x xVar = this.finderItem;
        if (xVar != null) {
            D0(xVar);
        } else {
            new IllegalArgumentException("finderItem and facilityId are null");
        }
    }
}
