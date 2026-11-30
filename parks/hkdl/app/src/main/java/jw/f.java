package jw;

import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import y20.t;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class f extends t implements HKDLProfileEnvironment, LocationRegionsEnvironment, FdsEnvironment, MADetailEnvironment {
    private String baiduMapKey;
    private String fdsServiceUrl;
    private String hkdlProfileWebViewBaseUrl;
    private String locationServicesBaseUrl;
    private String mapTilesTemplateUrl;

    public f(so.a aVar) {
        super(aVar);
    }

    public String getFdsVasBaseUrl() {
        return this.fdsServiceUrl;
    }

    @Override // com.disney.hkdlprofile.model.HKDLProfileEnvironment
    public String getHKDLProfileWebViewBaseUrl() {
        return this.hkdlProfileWebViewBaseUrl;
    }

    public String getLocationServicesBaseUrl() {
        return this.locationServicesBaseUrl;
    }

    public String getMagicAccessDetailBaseUrl() {
        return "";
    }

    public String q() {
        return this.baiduMapKey;
    }

    public String r() {
        return this.mapTilesTemplateUrl;
    }
}
