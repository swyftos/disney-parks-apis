package gs;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.dto.SaytDTO;
import com.disney.wdpro.facility.dto.SearchDTO;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.v;
import com.disney.wdpro.httpclient.y;
import com.google.common.base.p;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class k implements h {
    private final AuthenticationManager authenticationManager;
    private final FacilityEnvironment environment;
    private final y httpApiClient;
    private final so.a locale;

    @Inject
    public k(y yVar, FacilityEnvironment facilityEnvironment, so.a aVar, AuthenticationManager authenticationManager) {
        this.httpApiClient = (y) p.s(yVar);
        this.environment = (FacilityEnvironment) p.s(facilityEnvironment);
        this.locale = (so.a) p.s(aVar);
        this.authenticationManager = (AuthenticationManager) p.s(authenticationManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(d0 d0Var) throws v {
        d0Var.k("Accept-Language", String.format(Locale.US, "%s-%s", this.locale.a(), this.locale.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(d0 d0Var) throws v {
        d0Var.k("Accept-Language", String.format(Locale.US, "%s-%s", this.locale.a(), this.locale.c()));
    }

    private SearchItemResultsData i(String str, String str2, double d, double d2, String str3) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarD = this.httpApiClient.c(this.environment.getSearchServiceUrl(), SearchDTO.class).e().f("mobileapi/v1/entities/search").u("q", str2).u("brand", str.toLowerCase()).u(UXProxyConstants.FlowControl.TYPE_KEY, str3).u("responseType", "mobile").u("features", "photopass").w(new e0() { // from class: gs.i
            @Override // com.disney.wdpro.httpclient.e0
            public final void intercept(d0 d0Var) throws v {
                this.a.g(d0Var);
            }
        }).d();
        if (this.authenticationManager.getUserSwid() != null) {
            dVarD.u("swid", this.authenticationManager.getUserSwid());
        }
        if (d != 0.0d && d2 != 0.0d) {
            dVarD.u("geolat", Double.toString(d)).u("geolong", Double.toString(d2));
        }
        f0 f0VarI = dVarD.i();
        List<SearchItem> results = ((SearchDTO) f0VarI.c()).getResults();
        return (f0VarI.a("Search-ID") == null || f0VarI.a("Search-ID").size() <= 0) ? new SearchItemResultsData(results, null, null) : new SearchItemResultsData(results, f0VarI.a("Search-ID").get(0), null);
    }

    private void j(SelectionRequest selectionRequest) throws IOException {
        this.httpApiClient.d(this.environment.getSearchServiceUrl(), Void.class).e().m().f("mobileapi/v1/analytics/selections").p(selectionRequest).t("Accept-Language", String.format(Locale.US, "%s-%s", this.locale.a(), this.locale.c())).d().i();
    }

    @Override // gs.h
    public SAYTItemResultsData a(String str, String str2) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarD = this.httpApiClient.c(this.environment.getSearchServiceUrl(), SaytDTO.class).e().f("mobileapi/v1/entities/search").u("q", str2).u("brand", str.toLowerCase()).u(UXProxyConstants.FlowControl.TYPE_KEY, "sayt").u("responseType", "mobile").u("features", "photopass").w(new e0() { // from class: gs.j
            @Override // com.disney.wdpro.httpclient.e0
            public final void intercept(d0 d0Var) throws v {
                this.a.h(d0Var);
            }
        }).d();
        if (this.authenticationManager.getUserSwid() != null) {
            dVarD.u("swid", this.authenticationManager.getUserSwid());
        }
        f0 f0VarI = dVarD.i();
        List<SAYTItem> results = ((SaytDTO) f0VarI.c()).getResults();
        return (f0VarI.a("Search-ID") == null || f0VarI.a("Search-ID").size() <= 0) ? new SAYTItemResultsData(results, null) : new SAYTItemResultsData(results, f0VarI.a("Search-ID").get(0));
    }

    @Override // gs.h
    public SearchItemResultsData b(String str, String str2, double d, double d2) throws IOException {
        return i(str, str2, d, d2, "traditional");
    }

    @Override // gs.h
    public SearchItemResultsData c(String str, String str2) throws IOException {
        return b(str, str2, 0.0d, 0.0d);
    }

    @Override // gs.h
    public void d(SelectionRequest selectionRequest) throws IOException {
        j(selectionRequest);
    }
}
