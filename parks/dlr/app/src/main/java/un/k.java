package un;

import com.disney.wdpro.facility.dto.SaytDTO;
import com.disney.wdpro.facility.dto.SearchDTO;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.y;
import com.google.common.base.s;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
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
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final FacilityEnvironment environment;
    private final y httpApiClient;
    private final com.disney.wdpro.commons.i18n.a locale;

    @Inject
    public k(y yVar, FacilityEnvironment facilityEnvironment, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        this.httpApiClient = (y) s.s(yVar);
        this.environment = (FacilityEnvironment) s.s(facilityEnvironment);
        this.locale = (com.disney.wdpro.commons.i18n.a) s.s(aVar);
        this.authenticationManager = (com.disney.wdpro.httpclient.authentication.f) s.s(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(d0 d0Var) throws v {
        d0Var.k("Accept-Language", String.format(Locale.US, LAUNGUAGE_FORMAT, this.locale.a(), this.locale.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(d0 d0Var) throws v {
        d0Var.k("Accept-Language", String.format(Locale.US, LAUNGUAGE_FORMAT, this.locale.a(), this.locale.c()));
    }

    private SearchItemResultsData i(String str, String str2, double d, double d2, String str3) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarD = this.httpApiClient.c(this.environment.getSearchServiceUrl(), SearchDTO.class).e().f(SERVICE_PATH).u(QUERY_PARAM, str2).u(BRAND_PARAM, str.toLowerCase()).u(TYPE_PARAM, str3).u(RESPONSE_PARAM, "mobile").u(FEATURES_PARAM, PHOTO_PASS_FEATURE).x(new e0() { // from class: un.i
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.v */
            public final void intercept(d0 d0Var) throws v {
                this.a.g(d0Var);
            }
        }).d();
        if (this.authenticationManager.getUserSwid() != null) {
            dVarD.u("swid", this.authenticationManager.getUserSwid());
        }
        if (d != 0.0d && d2 != 0.0d) {
            dVarD.u(LATITUDE_PARAM, Double.toString(d)).u(LONGITUDE_PARAM, Double.toString(d2));
        }
        f0 f0VarI = dVarD.i();
        List<SearchItem> results = ((SearchDTO) f0VarI.c()).getResults();
        return (f0VarI.a(SEARCH_ID) == null || f0VarI.a(SEARCH_ID).size() <= 0) ? new SearchItemResultsData(results, null, null) : new SearchItemResultsData(results, (String) f0VarI.a(SEARCH_ID).get(0), null);
    }

    private void j(SelectionRequest selectionRequest) throws IOException {
        this.httpApiClient.d(this.environment.getSearchServiceUrl(), Void.class).e().m().f(SELECTION_PATH).p(selectionRequest).t("Accept-Language", String.format(Locale.US, LAUNGUAGE_FORMAT, this.locale.a(), this.locale.c())).d().i();
    }

    @Override // un.h
    public SAYTItemResultsData a(String str, String str2) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarD = this.httpApiClient.c(this.environment.getSearchServiceUrl(), SaytDTO.class).e().f(SERVICE_PATH).u(QUERY_PARAM, str2).u(BRAND_PARAM, str.toLowerCase()).u(TYPE_PARAM, SAYT_TYPE).u(RESPONSE_PARAM, "mobile").u(FEATURES_PARAM, PHOTO_PASS_FEATURE).x(new e0() { // from class: un.j
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.httpclient.v */
            public final void intercept(d0 d0Var) throws v {
                this.a.h(d0Var);
            }
        }).d();
        if (this.authenticationManager.getUserSwid() != null) {
            dVarD.u("swid", this.authenticationManager.getUserSwid());
        }
        f0 f0VarI = dVarD.i();
        List<SAYTItem> results = ((SaytDTO) f0VarI.c()).getResults();
        return (f0VarI.a(SEARCH_ID) == null || f0VarI.a(SEARCH_ID).size() <= 0) ? new SAYTItemResultsData(results, null) : new SAYTItemResultsData(results, (String) f0VarI.a(SEARCH_ID).get(0));
    }

    @Override // un.h
    public SearchItemResultsData b(String str, String str2, double d, double d2) throws IOException {
        return i(str, str2, d, d2, TRADITIONAL_TYPE);
    }

    @Override // un.h
    public SearchItemResultsData c(String str, String str2) throws IOException {
        return b(str, str2, 0.0d, 0.0d);
    }

    @Override // un.h
    public void d(SelectionRequest selectionRequest) throws IOException {
        j(selectionRequest);
    }
}
