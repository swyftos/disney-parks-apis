package gs;

import com.disney.id.android.OneIDRecoveryContext;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.dto.SaytDTO;
import com.disney.wdpro.facility.dto.SearchDTO;
import com.disney.wdpro.facility.dto.SearchResponseDTO;
import com.disney.wdpro.facility.model.DiscoverySearchSelectionRequest;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchAIAnswer;
import com.disney.wdpro.facility.model.SearchHit;
import com.disney.wdpro.facility.model.SearchHitMetadata;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import com.google.common.base.p;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 +2\u00020\u0001:\u0001\u001cB1\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010(\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006,"}, d2 = {"Lgs/f;", "Lgs/h;", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "environment", "Lso/a;", "locale", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/facility/model/FacilityEnvironment;Lso/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "brand", "query", "", "lat", "lng", UXProxyConstants.FlowControl.TYPE_KEY, "Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "h", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "Lcom/disney/wdpro/facility/model/SelectionRequest;", "selectionRequest", "", "k", "(Lcom/disney/wdpro/facility/model/SelectionRequest;)V", "Lcom/disney/wdpro/facility/model/SAYTItemResultsData;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/SAYTItemResultsData;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "b", "(Ljava/lang/String;Ljava/lang/String;DD)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "request", "d", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "Lso/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "HKDL_BRAND", "Ljava/lang/String;", OneIDRecoveryContext.SESSION_ID, "Companion", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements h {
    private final String HKDL_BRAND;
    private final AuthenticationManager authenticationManager;
    private final FacilityEnvironment environment;
    private final y httpApiClient;
    private final so.a locale;
    private String sessionId;

    @Inject
    public f(y yVar, FacilityEnvironment facilityEnvironment, so.a aVar, AuthenticationManager authenticationManager) {
        Object objS = p.s(yVar);
        Intrinsics.checkNotNullExpressionValue(objS, "checkNotNull(...)");
        this.httpApiClient = (y) objS;
        Object objS2 = p.s(facilityEnvironment);
        Intrinsics.checkNotNullExpressionValue(objS2, "checkNotNull(...)");
        this.environment = (FacilityEnvironment) objS2;
        Object objS3 = p.s(aVar);
        Intrinsics.checkNotNullExpressionValue(objS3, "checkNotNull(...)");
        this.locale = (so.a) objS3;
        Object objS4 = p.s(authenticationManager);
        Intrinsics.checkNotNullExpressionValue(objS4, "checkNotNull(...)");
        this.authenticationManager = (AuthenticationManager) objS4;
        this.HKDL_BRAND = "hkdl";
    }

    private final SearchItemResultsData h(String brand, String query, double lat, double lng, String type) throws IOException {
        List<SearchItem> results;
        SearchAIAnswer searchAIAnswer;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = brand.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = null;
        if (Intrinsics.areEqual(lowerCase, this.HKDL_BRAND) || Intrinsics.areEqual(type, "wayfinding_sayt")) {
            com.disney.wdpro.httpclient.l.d dVarU = y.a.g(this.httpApiClient.c(this.environment.getSearchServiceUrl(), SearchDTO.class), null, 1, null).f("mobileapi/v1/entities/search").u("q", query);
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = brand.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            com.disney.wdpro.httpclient.l.d dVarD = dVarU.u("brand", lowerCase2).u(UXProxyConstants.FlowControl.TYPE_KEY, type).u("responseType", "mobile").u("features", "photopass").w(new e0() { // from class: gs.d
                @Override // com.disney.wdpro.httpclient.e0
                public final void intercept(d0 d0Var) {
                    f.i(this.a, d0Var);
                }
            }).d();
            if (this.authenticationManager.getUserSwid() != null) {
                dVarD.u("swid", this.authenticationManager.getUserSwid());
            }
            if (lat != 0.0d && lng != 0.0d) {
                dVarD.u("geolat", String.valueOf(lat)).u("geolong", String.valueOf(lng));
            }
            f0 f0VarI = dVarD.i();
            results = ((SearchDTO) f0VarI.c()).getResults();
            Intrinsics.checkNotNullExpressionValue(results, "getResults(...)");
            if (f0VarI.a("Search-ID") == null || f0VarI.a("Search-ID").size() <= 0) {
                searchAIAnswer = null;
            } else {
                str = f0VarI.a("Search-ID").get(0);
                searchAIAnswer = null;
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Locale locale3 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
            String upperCase = brand.toUpperCase(locale3);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            linkedHashMap.put("brands", new String[]{upperCase});
            linkedHashMap.put("platform", "APP");
            linkedHashMap.put("client", "DXT");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null && userSwid.length() != 0) {
                linkedHashMap2.put("swid", String.valueOf(this.authenticationManager.getUserSwid()));
            }
            String str2 = this.sessionId;
            if (str2 != null) {
                linkedHashMap2.put(OneIDRecoveryContext.SESSION_ID, String.valueOf(str2));
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("query", query);
            linkedHashMap3.put("mode", "SEARCH");
            linkedHashMap3.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, linkedHashMap);
            if (!linkedHashMap2.isEmpty()) {
                linkedHashMap3.put("identifiers", linkedHashMap2);
            }
            f0 f0VarI2 = y.a.g(this.httpApiClient.d(this.environment.getDiscoverySearchServiceUrl(), SearchResponseDTO.class), null, 1, null).f("discovery-svc/v1/discovery/query").p(linkedHashMap3).w(new e0() { // from class: gs.e
                @Override // com.disney.wdpro.httpclient.e0
                public final void intercept(d0 d0Var) {
                    f.j(this.a, d0Var);
                }
            }).x(new com.disney.wdpro.httpclient.h.a(new com.disney.wdpro.httpclient.i(CollectionsKt.listOf(new Class[]{SearchHit.class, SearchHitMetadata.class})))).d().i();
            results = ((SearchResponseDTO) f0VarI2.c()).getResults();
            Intrinsics.checkNotNullExpressionValue(results, "getResults(...)");
            this.sessionId = (String) ((SearchResponseDTO) f0VarI2.c()).getSessionId().g();
            str = (String) ((SearchResponseDTO) f0VarI2.c()).getQueryId().g();
            searchAIAnswer = (SearchAIAnswer) ((SearchResponseDTO) f0VarI2.c()).getAiAnswer().g();
        }
        return new SearchItemResultsData(results, str, searchAIAnswer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(f fVar, d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "request");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s-%s", Arrays.copyOf(new Object[]{fVar.locale.a(), fVar.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        d0Var.k("Accept-Language", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(f fVar, d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "request");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s-%s", Arrays.copyOf(new Object[]{fVar.locale.a(), fVar.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        d0Var.k("Accept-Language", str);
        d0Var.k("Content-Type", "application/json");
        d0Var.k("Accept", "application/json");
    }

    private final void k(SelectionRequest selectionRequest) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarP = y.a.g(this.httpApiClient.d(this.environment.getDiscoverySearchServiceUrl(), Void.class), null, 1, null).m().f("discovery-svc/v1/analytics/selections").p(new DiscoverySearchSelectionRequest(selectionRequest.getSwid(), selectionRequest.getSearchId(), selectionRequest.getDocumentId(), selectionRequest.getTitle(), selectionRequest.getPosition()));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s-%s", Arrays.copyOf(new Object[]{this.locale.a(), this.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarP.t("Accept-Language", str).d().i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(f fVar, d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "request");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s-%s", Arrays.copyOf(new Object[]{fVar.locale.a(), fVar.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        d0Var.k("Accept-Language", str);
    }

    @Override // gs.h
    public SAYTItemResultsData a(String brand, String query) throws IOException {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(query, "query");
        com.disney.wdpro.httpclient.l.d dVarU = y.a.g(this.httpApiClient.c(this.environment.getSearchServiceUrl(), SaytDTO.class), null, 1, null).f("mobileapi/v1/entities/search").u("q", query);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = brand.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        com.disney.wdpro.httpclient.l.d dVarD = dVarU.u("brand", lowerCase).u(UXProxyConstants.FlowControl.TYPE_KEY, "sayt").u("responseType", "mobile").u("features", "photopass").w(new e0() { // from class: gs.c
            @Override // com.disney.wdpro.httpclient.e0
            public final void intercept(d0 d0Var) {
                f.l(this.a, d0Var);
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
    public SearchItemResultsData b(String brand, String query, double lat, double lng) throws IOException {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(query, "query");
        return h(brand, query, lat, lng, "traditional");
    }

    @Override // gs.h
    public SearchItemResultsData c(String brand, String query) throws IOException {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(query, "query");
        return b(brand, query, 0.0d, 0.0d);
    }

    @Override // gs.h
    public void d(SelectionRequest request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        k(request);
    }
}
