package jw;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import au.z;
import bp.a0;
import bp.p;
import bp.q;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.park.fragments.f2;
import com.google.common.collect.u0;
import javax.inject.Inject;
import javax.inject.Singleton;
import pv.j0;
import qt.g0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class c implements r, com.disney.wdpro.commons.k, com.disney.wdpro.commons.i, y0 {
    private static final long DEFAULT_BD09_PROPERTY_BOUNDS_KEY;
    private static final q DEFAULT_DESTINATION_PROPERTY_BOUNDS_WGS84;
    private final bp.a appVersionUtils;
    private long cachedBd09PropertyBoundsKey;
    private q cachedDestinationPropertyBoundsWgs84;
    private final js.j experienceRepository;
    private final f hkdlEnvironment;
    private final LiveConfigurations liveConfigurations;
    private final n parkAppConfiguration;
    private final Resources resources;
    private final bl0.a<o20.j> speedMonitor;

    static {
        double d = Double.parseDouble("22.308863040499");
        double d2 = Double.parseDouble("114.03911673397");
        double d3 = Double.parseDouble("22.336770712345");
        double d4 = Double.parseDouble("114.0695072176");
        DEFAULT_BD09_PROPERTY_BOUNDS_KEY = q(d, d2, d3, d4);
        DEFAULT_DESTINATION_PROPERTY_BOUNDS_WGS84 = xt.n.a(new q(new p(d, d2), new p(d3, d4)));
    }

    @Inject
    public c(bp.a aVar, Context context, n nVar, bl0.a<o20.j> aVar2, LiveConfigurations liveConfigurations, js.j jVar, f fVar) {
        this.appVersionUtils = aVar;
        this.resources = context.getResources();
        this.parkAppConfiguration = nVar;
        this.speedMonitor = aVar2;
        this.experienceRepository = jVar;
        this.liveConfigurations = liveConfigurations;
        this.hkdlEnvironment = fVar;
    }

    private static long q(double d, double d2, double d3, double d4) {
        return (((((Double.doubleToLongBits(d) * 31) + Double.doubleToLongBits(d2)) * 31) + Double.doubleToLongBits(d3)) * 31) + Double.doubleToLongBits(d4);
    }

    private static long r(q qVar) {
        return q(qVar.d().getLatitude(), qVar.d().getLongitude(), qVar.c().getLatitude(), qVar.c().getLongitude());
    }

    private FinderConfigurationModel.DestinationConfig s() {
        return this.liveConfigurations.getDestinationConfig();
    }

    private String u() {
        return this.resources.getString(j0.baidu_map_lang);
    }

    private static double w(String str, String str2) {
        return !TextUtils.isEmpty(str) ? a0.c(str, str2) : Double.parseDouble(str2);
    }

    private q x() {
        FinderConfigurationModel.DestinationConfig destinationConfigS = s();
        return new q(new p(w(destinationConfigS != null ? destinationConfigS.getMapBoundsSWLatitude() : null, "22.308863040499"), w(destinationConfigS != null ? destinationConfigS.getMapBoundsSWLongitude() : null, "114.03911673397")), new p(w(destinationConfigS != null ? destinationConfigS.getMapBoundsNELatitude() : null, "22.336770712345"), w(destinationConfigS != null ? destinationConfigS.getMapBoundsNELongitude() : null, "114.0695072176")));
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public float c() {
        return (s() == null || TextUtils.isEmpty(s().getMapClusterZoomLevel())) ? Float.parseFloat("17.4") : a0.d(s().getMapClusterZoomLevel(), "17.4");
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public q d() {
        double dC = Double.parseDouble("22.336770712345");
        if (s() != null && !TextUtils.isEmpty(s().getMapPanningBoundsNELatitude())) {
            dC = a0.c(s().getMapPanningBoundsNELatitude(), "22.336770712345");
        }
        double dC2 = Double.parseDouble("114.0695072176");
        if (s() != null && !TextUtils.isEmpty(s().getMapPanningBoundsNELongitude())) {
            dC2 = a0.c(s().getMapPanningBoundsNELongitude(), "114.0695072176");
        }
        double dC3 = Double.parseDouble("22.308863040499");
        if (s() != null && !TextUtils.isEmpty(s().getMapPanningBoundsSWLatitude())) {
            dC3 = a0.c(s().getMapPanningBoundsSWLatitude(), "22.308863040499");
        }
        double dC4 = Double.parseDouble("114.03911673397");
        if (s() != null && !TextUtils.isEmpty(s().getMapPanningBoundsSWLongitude())) {
            dC4 = a0.c(s().getMapPanningBoundsSWLongitude(), "114.03911673397");
        }
        return new q(new p(dC3, dC4), new p(dC, dC2));
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public float e() {
        return (s() == null || TextUtils.isEmpty(s().getMapZoomLevel())) ? Float.parseFloat("19.95F") : a0.d(s().getMapZoomLevel(), "19.95F");
    }

    @Override // com.disney.wdpro.facilityui.fragments.y0
    public g0 g() {
        g0.a aVarP = new g0.a().m(false).p(new du.a() { // from class: jw.b
            @Override // du.a
            public final FragmentNavigationEntry a() {
                return new FragmentNavigationEntry.b(new f2()).m().build();
            }
        });
        ew.g gVar = ew.g.DISNEYLAND_PARK;
        g0.a aVarQ = aVarP.s(u0.k(new String[]{gVar.getFacilityId()})).t(u0.k(new Integer[]{Integer.valueOf(gVar.getNameResourceId())})).v().r().n().o(u0.k(new z[]{ew.e.DISNEYLAND_PARK})).q(au.i.d(this.experienceRepository.b()));
        if (this.experienceRepository.a() != null) {
            aVarQ.u(this.experienceRepository.a());
        }
        return aVarQ.l();
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public float getMaxZoom() {
        return (s() == null || TextUtils.isEmpty(s().getMapZoomMax())) ? Float.parseFloat("21") : a0.d(s().getMapZoomMax(), "21");
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public float getMinZoom() {
        return (s() == null || TextUtils.isEmpty(s().getMapZoomMin())) ? Float.parseFloat("15") : a0.d(s().getMapZoomMin(), "15");
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public String h() {
        if (s() == null || TextUtils.isEmpty(s().getMapTilesVersion())) {
            return "31";
        }
        s().getMapTilesVersion();
        return s().getMapTilesVersion();
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public double j() {
        return (s() == null || TextUtils.isEmpty(s().getMapLongitude())) ? Double.parseDouble("114.05286525396") : a0.c(s().getMapLongitude(), "114.05286525396");
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public double k() {
        return (s() == null || TextUtils.isEmpty(s().getMapLatitude())) ? Double.parseDouble("22.315653582545") : a0.c(s().getMapLatitude(), "22.315653582545");
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public float l() {
        return (s() == null || TextUtils.isEmpty(s().getMapDefaultZoomLevel())) ? Float.parseFloat("19.95F") : a0.d(s().getMapDefaultZoomLevel(), "19.95F");
    }

    @Override // com.disney.wdpro.commons.k
    public q m() {
        q qVar;
        q qVarX = x();
        long jR = r(qVarX);
        if (jR == DEFAULT_BD09_PROPERTY_BOUNDS_KEY) {
            return DEFAULT_DESTINATION_PROPERTY_BOUNDS_WGS84;
        }
        if (jR == this.cachedBd09PropertyBoundsKey && (qVar = this.cachedDestinationPropertyBoundsWgs84) != null) {
            return qVar;
        }
        this.cachedBd09PropertyBoundsKey = jR;
        q qVarA = xt.n.a(qVarX);
        this.cachedDestinationPropertyBoundsWgs84 = qVarA;
        return qVarA;
    }

    @Override // com.disney.wdpro.facilityui.maps.r
    public String n() {
        String str = v() ? "heic" : "jpg";
        if (s() == null || TextUtils.isEmpty(s().getMapUrl())) {
            return String.format("%s%s/%s/{z}/{x}/{y}.%s", this.hkdlEnvironment.r(), u(), h(), str);
        }
        s().getMapUrl();
        return String.format("%s/%s/{z}/{x}/{y}.%s", s().getMapUrl().concat(t()), h(), str);
    }

    public String t() {
        return (s() == null || TextUtils.isEmpty(s().getMapTileSubPath())) ? "hkdl-baidu" : s().getMapTileSubPath();
    }

    protected boolean v() {
        if (s() == null) {
            return false;
        }
        return this.appVersionUtils.b(s().getMinAppVersionForHeicTilesAndroid(), false);
    }
}
