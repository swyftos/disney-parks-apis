package zs;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import au.w;
import au.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.detail.split.SplitLinearLayoutManager;
import com.disney.wdpro.facilityui.fragments.y0;
import com.google.common.base.v;
import com.squareup.otto.Subscribe;
import et.FacilityCtaData;
import gu.p;
import iu.k0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import ls.g2;
import ls.n2;
import s70.b0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class k extends cp.b<k0> implements b0 {
    public static final String TAG = "k";
    private v80.b accessibilityUtil;
    private zs.b adapter;
    private rs.f binding;
    private String deeplinkContextValue;
    private String entitlementId;

    @Inject
    protected c expeditedAccessDataProvider;
    private List<FacilityFacet> facets;

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected au.l facilityDetailScreenConfigsWrapper;
    private String facilityId;

    @Inject
    protected qt.m facilityManager;
    private String facilityName;

    @Inject
    p fdsFacilityAvailabilityChecker;
    private m finderDetailModel;
    private x finderItem;

    @Inject
    protected e forecastedWaitTimeDataProvider;

    @Inject
    protected bp.l glueTextUtil;
    private p70.f headerAnimation;
    ArrayList<String> hideCtasFromDeeplink;
    private int locationSource;

    @Inject
    protected com.disney.wdpro.commons.x time;
    private ws.i waitTimesEvent;

    class a implements o {
        final /* synthetic */ String val$currentFacilityId;
        final /* synthetic */ qt.m.b val$event;

        a(String str, qt.m.b bVar) {
            this.val$currentFacilityId = str;
            this.val$event = bVar;
        }

        @Override // zs.o
        public void a() {
            ((k0) k.this.q2()).W();
            ((k0) k.this.q2()).Q(k.this.finderItem, k.this.facilityId);
            ((k0) k.this.q2()).U();
            k kVar = k.this;
            kVar.facilityManager.a(this.val$currentFacilityId, kVar);
            if (k.this.entitlementId == null) {
                ((k0) k.this.q2()).S(k.this.finderItem);
            }
            if (((m) this.val$event.getPayload()).e().getType() == w.a.CHARACTERS) {
                ((k0) k.this.q2()).O(k.this.finderDetailModel);
            }
            k.this.d3();
            HashMap map = new HashMap();
            map.put(FinderDetailsActivity.TRACKING_FACILITY_ID, k.this.finderItem.getId());
            map.put(FinderDetailsActivity.TRACKING_FACILITY_NAME, k.this.finderItem.getName());
            qm.n nVar = k.this.crashHelper;
            String str = FinderDetailsActivity.TRACKING_PAGE_LOAD_TIME;
            nVar.trackTimedActionUpdate(str, map);
            k.this.crashHelper.trackTimedActionEnd(str);
        }
    }

    public interface b {
    }

    public interface c {
        void a(String str, b bVar);

        zs.a b();
    }

    public interface d {
        void a(List<y70.a> list);
    }

    public interface e {
        void a(String str, d dVar);
    }

    private void J2() {
        this.adapter.X(this.binding.detailRecyclerView);
        if (this.accessibilityUtil.o()) {
            return;
        }
        this.binding.detailRecyclerView.B1(this.headerAnimation);
    }

    private void K2(x xVar) {
        this.facilityDetailScreenConfigsWrapper.a(xVar.F1().getType()).b().a(xVar);
    }

    private zs.a M2() {
        c cVar = this.expeditedAccessDataProvider;
        if (cVar == null) {
            return null;
        }
        cVar.b();
        return null;
    }

    private ArrayList<String> N2(ArrayList<String> arrayList, x xVar) {
        if (arrayList != null) {
            return arrayList;
        }
        return (xVar == null || xVar.p1() == null) ? new ArrayList<>() : xVar.p1();
    }

    private void P2() {
        if (this.accessibilityUtil.o()) {
            return;
        }
        this.binding.detailRecyclerView.w(this.headerAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q2(o oVar, List list) {
        Z2(null, list, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R2(ws.i iVar) {
        this.waitTimesEvent = iVar;
        h3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void S2(ln0.g gVar) {
        if (gVar.isEmpty()) {
            return;
        }
        this.facets = ((Facility) gVar.get(0)).getFacets();
        f3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T2(Object obj) {
        f3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(FacilityCtaData facilityCtaData) {
        if (facilityCtaData != null) {
            g3(facilityCtaData);
        }
    }

    private void W2(final String str, final o oVar) {
        M2();
        if (v.b(this.entitlementId) || v.b(this.deeplinkContextValue) || !this.deeplinkContextValue.equalsIgnoreCase("expeditedAccess")) {
            this.forecastedWaitTimeDataProvider.a(str, new d() { // from class: zs.e
                @Override // zs.k.d
                public final void a(List list) {
                    this.a.Q2(oVar, list);
                }
            });
        } else {
            this.expeditedAccessDataProvider.a(this.entitlementId, new b() { // from class: zs.d
            });
        }
    }

    public static k X2(x xVar, String str, FinderDetailsActivity.b bVar, boolean z, int i, String str2, ArrayList<String> arrayList, String str3, String str4, ArrayList<String> arrayList2) {
        k kVar = new k();
        Bundle bundle = new Bundle();
        bundle.putSerializable("facility", xVar);
        bundle.putString("headerValue", str);
        bundle.putSerializable("DetailsContext", bVar);
        bundle.putBoolean("hideRelatedLocationArea", z);
        bundle.putInt("locationSource", i);
        bundle.putString("facilityName", str2);
        bundle.putStringArrayList("back_navigation_identifiers", arrayList);
        bundle.putString("deeplinkContext", str3);
        bundle.putString("entitlementId", str4);
        bundle.putStringArrayList("hideCTA", arrayList2);
        kVar.setArguments(bundle);
        return kVar;
    }

    public static k Y2(String str, String str2, FinderDetailsActivity.b bVar, boolean z, int i, String str3, ArrayList<String> arrayList, String str4, String str5, ArrayList<String> arrayList2) {
        k kVar = new k();
        Bundle bundle = new Bundle();
        bundle.putSerializable("facilityId", str);
        bundle.putString("headerValue", str2);
        bundle.putSerializable("DetailsContext", bVar);
        bundle.putBoolean("hideRelatedLocationArea", z);
        bundle.putInt("locationSource", i);
        bundle.putString("facilityName", str3);
        bundle.putStringArrayList("back_navigation_identifiers", arrayList);
        bundle.putString("deeplinkContext", str4);
        bundle.putString("entitlementId", str5);
        bundle.putStringArrayList("hideCTA", arrayList2);
        kVar.setArguments(bundle);
        return kVar;
    }

    private void Z2(zs.a aVar, List<y70.a> list, o oVar) {
        if (getArguments() != null) {
            this.adapter.W(this.finderDetailModel, (FinderDetailsActivity.b) getArguments().getSerializable("DetailsContext"), getArguments().getBoolean("hideRelatedLocationArea", false), this.locationSource, this.facilityName, getArguments().getStringArrayList("back_navigation_identifiers"), aVar, list, this.entitlementId, this.hideCtasFromDeeplink);
            oVar.a();
        }
    }

    private void a3(m mVar) {
        String name;
        if (getArguments() == null || !getArguments().containsKey("headerValue") || TextUtils.isEmpty(getArguments().getString("headerValue"))) {
            name = !TextUtils.isEmpty(this.facilityName) ? this.facilityName : mVar.g().getName();
        } else {
            name = String.format(getArguments().getString("headerValue"), mVar.g().F1().name());
        }
        try {
            this.binding.detailSnowballHeader.setContentDescription(new k70.d(getContext()).e(name).e(this.glueTextUtil.c(getString(n2.cb_common_header_for_accessibility))).toString());
            this.binding.detailSnowballHeader.setHeaderTitle(name);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void b3() {
        q2().N().observe(getViewLifecycleOwner(), new s0() { // from class: zs.f
            public final void onChanged(Object obj) {
                this.a.R2((ws.i) obj);
            }
        });
        q2().K().observe(getViewLifecycleOwner(), new s0() { // from class: zs.g
            public final void onChanged(Object obj) {
                this.a.S2((ln0.g) obj);
            }
        });
        q2().M().observe(getViewLifecycleOwner(), new s0() { // from class: zs.h
            public final void onChanged(Object obj) {
                this.a.T2(obj);
            }
        });
        q2().L().observe(getViewLifecycleOwner(), new s0() { // from class: zs.i
            public final void onChanged(Object obj) {
                this.a.U2((FacilityCtaData) obj);
            }
        });
        q2().J().observe(getViewLifecycleOwner(), new s0() { // from class: zs.j
            public final void onChanged(Object obj) {
                this.a.V2((ws.e) obj);
            }
        });
    }

    private void c3() {
        if (this.accessibilityUtil.o()) {
            this.binding.detailSnowballHeader.setVisibility(8);
        } else {
            this.binding.detailSnowballHeader.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3() {
        if (this.adapter != null) {
            Map<String, String> mapO = this.analyticsHelper.o();
            mapO.putAll(this.adapter.P());
            this.analyticsHelper.d("content/finder/detail", getClass().getSimpleName(), mapO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e3, reason: merged with bridge method [inline-methods] */
    public void V2(ws.e eVar) {
        if (this.adapter != null) {
            this.adapter.V(eVar.f().J(this.finderDetailModel.g().getId()));
        }
    }

    private void f3() {
        List<FacilityFacet> list;
        zs.b bVar = this.adapter;
        if (bVar == null || (list = this.facets) == null) {
            return;
        }
        bVar.Q(list);
    }

    private void g3(FacilityCtaData facilityCtaData) {
        zs.b bVar = this.adapter;
        if (bVar == null || facilityCtaData == null) {
            return;
        }
        bVar.R(facilityCtaData);
    }

    private void h3() {
        ws.i iVar;
        zs.b bVar = this.adapter;
        if (bVar == null || (iVar = this.waitTimesEvent) == null) {
            return;
        }
        bVar.T(iVar);
    }

    public zs.b L2() {
        return this.adapter;
    }

    @Override // cp.b
    /* JADX INFO: renamed from: O2, reason: merged with bridge method [inline-methods] */
    public k0 p2(u1.c cVar) {
        return (k0) v1.c(this, cVar).a(k0.class);
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return q4.f.a(this.binding.detailRecyclerView);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        x xVar;
        super.onCreate(bundle);
        setRetainInstance(true);
        Bundle arguments = getArguments();
        if (arguments == null) {
            throw new IllegalStateException("Fragment called with no arguments");
        }
        if (arguments.containsKey("facility")) {
            this.finderItem = (x) arguments.getSerializable("facility");
        } else {
            if (!arguments.containsKey("facilityId")) {
                throw new IllegalStateException("Facility Detail called with no facility");
            }
            this.facilityId = arguments.getString("facilityId");
        }
        if (arguments.containsKey("facilityName")) {
            this.facilityName = arguments.getString("facilityName");
        }
        if (arguments.containsKey("locationSource")) {
            this.locationSource = arguments.getInt("locationSource");
        }
        if (arguments.containsKey("hideCTA") || ((xVar = this.finderItem) != null && xVar.p1() != null)) {
            this.hideCtasFromDeeplink = N2(arguments.getStringArrayList("hideCTA"), this.finderItem);
        }
        if (getArguments().containsKey("entitlementId")) {
            this.entitlementId = getArguments().getString("entitlementId");
        }
        if (getArguments().containsKey("deeplinkContext")) {
            this.deeplinkContextValue = getArguments().getString("deeplinkContext");
        }
        this.accessibilityUtil = v80.b.k(getContext());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        rs.f fVarC = rs.f.c(layoutInflater, viewGroup, false);
        this.binding = fVarC;
        return fVarC.getRoot();
    }

    @Subscribe
    public void onFacilityInformation(qt.m.b bVar) {
        if (!bVar.isSuccess()) {
            requireActivity().finish();
            return;
        }
        this.finderDetailModel = (m) bVar.getPayload();
        x xVar = this.finderItem;
        String strQ0 = xVar != null ? xVar.q0() : this.facilityId;
        a3(this.finderDetailModel);
        W2(strQ0, new a(strQ0, bVar));
    }

    @Subscribe
    public void onFacilityRetrieved(qt.m.d dVar) {
        if (!dVar.isSuccess()) {
            requireActivity().finish();
            return;
        }
        x xVar = (x) dVar.getPayload();
        this.finderItem = xVar;
        K2(xVar);
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        J2();
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        P2();
    }

    @Subscribe
    public void onSchedulesUpdated(ws.g gVar) {
        zs.b bVar;
        if (!gVar.e(this) || this.finderDetailModel == null || (bVar = this.adapter) == null) {
            return;
        }
        bVar.S(gVar);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        b3();
        this.binding.detailRecyclerView.setHasFixedSize(true);
        this.binding.detailRecyclerView.setLayoutManager(new SplitLinearLayoutManager(getContext()));
        this.binding.detailRecyclerView.s(new com.disney.wdpro.support.widget.i(view.getContext()));
        this.headerAnimation = new p70.f(view.getContext(), this.binding.detailSnowballHeader, getResources().getDimension(g2.finder_detail_facility_image_height));
        zs.b bVar = new zs.b(requireActivity());
        this.adapter = bVar;
        this.binding.detailRecyclerView.setAdapter(bVar);
        c3();
        String str = this.facilityId;
        if (str != null) {
            this.facilityManager.n(str);
            return;
        }
        x xVar = this.finderItem;
        if (xVar != null) {
            K2(xVar);
        } else {
            new IllegalArgumentException("finderItem and facilityId are null");
        }
    }
}
