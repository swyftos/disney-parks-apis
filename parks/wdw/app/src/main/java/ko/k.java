package ko;

import com.disney.wdpro.facility.dto.SaytDTO;
import com.disney.wdpro.facility.dto.SearchDTO;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.u;
import com.disney.wdpro.httpclient.x;
import com.google.common.base.s;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class k implements h {
    private static final String BRAND_PARAM = "brand";
    private static final String DISCOVERY_SELECTION_PATH = "mobileapi/v1/discovery/analytics/selections";
    private static final String DISCOVERY_SERVICE_PATH = "mobileapi/v1/discovery/search";
    private static final String FEATURES_PARAM = "features";
    private static final String LATITUDE_PARAM = "geolat";
    private static final String LAUNGUAGE_FORMAT = "%s-%s";
    private static final String LONGITUDE_PARAM = "geolong";
    private static final String PHOTO_PASS_FEATURE = "photopass";
    private static final String QUERY_PARAM = "q";
    private static final String REGION_PARAM = "region";
    private static final String RESPONSE_PARAM = "responseType";
    private static final String RESPONSE_TYPE = "mobile";
    private static final String SAYT_TYPE = "sayt";
    private static final String SEARCH_ID = "Search-ID";
    private static final String SELECTION_PATH = "mobileapi/v1/analytics/selections";
    private static final String SERVICE_PATH = "mobileapi/v1/entities/search";
    private static final String SWID_PARAM = "swid";
    private static final String TRADITIONAL_TYPE = "traditional";
    private static final String TYPE_PARAM = "type";
    private static final String WAY_FINDING_TYPE = "wayfinding_sayt";
    private final AuthenticationManager authenticationManager;
    private final FacilityEnvironment environment;
    private final x httpApiClient;
    private final com.disney.wdpro.commons.i18n.a locale;

    @Inject
    public k(x xVar, FacilityEnvironment facilityEnvironment, com.disney.wdpro.commons.i18n.a aVar, AuthenticationManager authenticationManager) {
        this.httpApiClient = (x) s.s(xVar);
        this.environment = (FacilityEnvironment) s.s(facilityEnvironment);
        this.locale = (com.disney.wdpro.commons.i18n.a) s.s(aVar);
        this.authenticationManager = (AuthenticationManager) s.s(authenticationManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(c0 c0Var) throws u {
        c0Var.k("Accept-Language", String.format(Locale.US, LAUNGUAGE_FORMAT, this.locale.a(), this.locale.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(c0 c0Var) throws u {
        c0Var.k("Accept-Language", String.format(Locale.US, LAUNGUAGE_FORMAT, this.locale.a(), this.locale.c()));
    }

    private SearchItemResultsData j(String str, String str2, double d, double d2, String str3) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarD = this.httpApiClient.c(this.environment.getSearchServiceUrl(), SearchDTO.class).e().f(SERVICE_PATH).u(QUERY_PARAM, str2).u(BRAND_PARAM, str.toLowerCase()).u(TYPE_PARAM, str3).u(RESPONSE_PARAM, "mobile").u(FEATURES_PARAM, PHOTO_PASS_FEATURE).x(new d0() { // from class: ko.i
            @Override // com.disney.wdpro.httpclient.d0
            public final void intercept(c0 c0Var) throws u {
                this.a.h(c0Var);
            }
        }).d();
        if (this.authenticationManager.getUserSwid() != null) {
            dVarD.u("swid", this.authenticationManager.getUserSwid());
        }
        if (d != 0.0d && d2 != 0.0d) {
            dVarD.u(LATITUDE_PARAM, Double.toString(d)).u(LONGITUDE_PARAM, Double.toString(d2));
        }
        e0 e0VarI = dVarD.i();
        List<SearchItem> results = ((SearchDTO) e0VarI.c()).getResults();
        return (e0VarI.a(SEARCH_ID) == null || e0VarI.a(SEARCH_ID).size() <= 0) ? new SearchItemResultsData(results, null, null) : new SearchItemResultsData(results, e0VarI.a(SEARCH_ID).get(0), null);
    }

    private void k(SelectionRequest selectionRequest) throws IOException {
        this.httpApiClient.d(this.environment.getSearchServiceUrl(), Void.class).e().m().f(SELECTION_PATH).p(selectionRequest).t("Accept-Language", String.format(Locale.US, LAUNGUAGE_FORMAT, this.locale.a(), this.locale.c())).d().i();
    }

    @Override // ko.h
    public SAYTItemResultsData a(String str, String str2) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarD = this.httpApiClient.c(this.environment.getSearchServiceUrl(), SaytDTO.class).e().f(SERVICE_PATH).u(QUERY_PARAM, str2).u(BRAND_PARAM, str.toLowerCase()).u(TYPE_PARAM, SAYT_TYPE).u(RESPONSE_PARAM, "mobile").u(FEATURES_PARAM, PHOTO_PASS_FEATURE).x(new d0() { // from class: ko.j
            @Override // com.disney.wdpro.httpclient.d0
            public final void intercept(c0 c0Var) throws u {
                this.a.i(c0Var);
            }
        }).d();
        if (this.authenticationManager.getUserSwid() != null) {
            dVarD.u("swid", this.authenticationManager.getUserSwid());
        }
        e0 e0VarI = dVarD.i();
        List<SAYTItem> results = ((SaytDTO) e0VarI.c()).getResults();
        return (e0VarI.a(SEARCH_ID) == null || e0VarI.a(SEARCH_ID).size() <= 0) ? new SAYTItemResultsData(results, null) : new SAYTItemResultsData(results, e0VarI.a(SEARCH_ID).get(0));
    }

    @Override // ko.h
    public SearchItemResultsData b(String str, String str2, double d, double d2) throws IOException {
        return j(str, str2, d, d2, TRADITIONAL_TYPE);
    }

    @Override // ko.h
    public SearchItemResultsData c(String str, String str2) throws IOException {
        return b(str, str2, 0.0d, 0.0d);
    }

    @Override // ko.h
    public SearchItemResultsData d(String str, String str2, double d, double d2) throws IOException {
        return j(str, str2, d, d2, WAY_FINDING_TYPE);
    }

    @Override // ko.h
    public void e(SelectionRequest selectionRequest) throws IOException {
        k(selectionRequest);
    }
}
