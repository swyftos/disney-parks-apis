package ko;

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
import com.disney.wdpro.httpclient.c0;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.x;
import com.google.common.base.s;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ,2\u00020\u0001:\u0001\u001cB1\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010)\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*¨\u0006-"}, d2 = {"Lko/f;", "Lko/h;", "Lcom/disney/wdpro/httpclient/x;", "httpApiClient", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "locale", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/facility/model/FacilityEnvironment;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", f.BRAND_PARAM, f.DISCOVERY_SERVICE_QUERY_PARAM, "", "lat", "lng", f.TYPE_PARAM, "Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "i", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "Lcom/disney/wdpro/facility/model/SelectionRequest;", "selectionRequest", "", "l", "(Lcom/disney/wdpro/facility/model/SelectionRequest;)V", "Lcom/disney/wdpro/facility/model/SAYTItemResultsData;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/SAYTItemResultsData;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "b", "(Ljava/lang/String;Ljava/lang/String;DD)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "d", "request", "e", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "HKDL_BRAND", "Ljava/lang/String;", f.SESSION_ID_PARAM, "Companion", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements h {

    @NotNull
    private static final String BRAND_PARAM = "brand";

    @NotNull
    private static final String CLIENT_PARAM = "client";

    @NotNull
    private static final String CLIENT_VALUE = "DXT";

    @NotNull
    private static final String CONTEXT_PARAM = "context";

    @NotNull
    private static final String CONVERSATION_ID_HEADER = "x-conversation-id";

    @NotNull
    private static final String CORRELATION_ID_HEADER = "X-Correlation-Id";

    @NotNull
    private static final String DISCOVERY_SELECTION_PATH = "discovery-svc/v1/analytics/selections";

    @NotNull
    private static final String DISCOVERY_SERVICE_BRAND_PARAM = "brands";

    @NotNull
    private static final String DISCOVERY_SERVICE_PATH = "discovery-svc/v1/discovery/query";

    @NotNull
    private static final String DISCOVERY_SERVICE_QUERY_PARAM = "query";

    @NotNull
    private static final String FEATURES_PARAM = "features";

    @NotNull
    private static final String IDENTIFIERS_PARAM = "identifiers";

    @NotNull
    private static final String LANGUAGE_FORMAT = "%s-%s";

    @NotNull
    private static final String LATITUDE_PARAM = "geolat";

    @NotNull
    private static final String LONGITUDE_PARAM = "geolong";

    @NotNull
    private static final String MODE_PARAM = "mode";

    @NotNull
    private static final String PHOTO_PASS_FEATURE = "photopass";

    @NotNull
    private static final String PLATFORM_PARAM = "platform";

    @NotNull
    private static final String PLATFORM_VALUE = "APP";

    @NotNull
    private static final String QUERY_PARAM = "q";

    @NotNull
    private static final String REGION_PARAM = "region";

    @NotNull
    private static final String RESPONSE_PARAM = "responseType";

    @NotNull
    private static final String RESPONSE_TYPE = "mobile";

    @NotNull
    private static final String SAYT_TYPE = "sayt";

    @NotNull
    private static final String SEARCH_ID = "Search-ID";

    @NotNull
    private static final String SERVICE_PATH = "mobileapi/v1/entities/search";

    @NotNull
    private static final String SESSION_ID_PARAM = "sessionId";

    @NotNull
    private static final String SWID_PARAM = "swid";

    @NotNull
    private static final String TRADITIONAL_TYPE = "traditional";

    @NotNull
    private static final String TYPE_PARAM = "type";

    @NotNull
    private static final String WAY_FINDING_TYPE = "wayfinding_sayt";

    @NotNull
    private final String HKDL_BRAND;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final FacilityEnvironment environment;

    @NotNull
    private final x httpApiClient;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a locale;

    @Nullable
    private String sessionId;

    @Inject
    public f(@Nullable x xVar, @Nullable FacilityEnvironment facilityEnvironment, @Nullable com.disney.wdpro.commons.i18n.a aVar, @Nullable AuthenticationManager authenticationManager) {
        Object objS = s.s(xVar);
        Intrinsics.checkNotNullExpressionValue(objS, "checkNotNull(...)");
        this.httpApiClient = (x) objS;
        Object objS2 = s.s(facilityEnvironment);
        Intrinsics.checkNotNullExpressionValue(objS2, "checkNotNull(...)");
        this.environment = (FacilityEnvironment) objS2;
        Object objS3 = s.s(aVar);
        Intrinsics.checkNotNullExpressionValue(objS3, "checkNotNull(...)");
        this.locale = (com.disney.wdpro.commons.i18n.a) objS3;
        Object objS4 = s.s(authenticationManager);
        Intrinsics.checkNotNullExpressionValue(objS4, "checkNotNull(...)");
        this.authenticationManager = (AuthenticationManager) objS4;
        this.HKDL_BRAND = "hkdl";
    }

    private final SearchItemResultsData i(String brand, String query, double lat, double lng, String type) throws IOException {
        List<SearchItem> results;
        SearchAIAnswer searchAIAnswer;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = brand.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = null;
        if (Intrinsics.areEqual(lowerCase, this.HKDL_BRAND) || Intrinsics.areEqual(type, WAY_FINDING_TYPE)) {
            com.disney.wdpro.httpclient.l.d dVarU = x.a.g(this.httpApiClient.c(this.environment.getSearchServiceUrl(), SearchDTO.class), null, 1, null).f(SERVICE_PATH).u(QUERY_PARAM, query);
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = brand.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            com.disney.wdpro.httpclient.l.d dVarD = dVarU.u(BRAND_PARAM, lowerCase2).u(TYPE_PARAM, type).u(RESPONSE_PARAM, "mobile").u(FEATURES_PARAM, PHOTO_PASS_FEATURE).x(new d0() { // from class: ko.d
                @Override // com.disney.wdpro.httpclient.d0
                public final void intercept(c0 c0Var) {
                    f.j(this.a, c0Var);
                }
            }).d();
            if (this.authenticationManager.getUserSwid() != null) {
                dVarD.u("swid", this.authenticationManager.getUserSwid());
            }
            if (lat != 0.0d && lng != 0.0d) {
                dVarD.u(LATITUDE_PARAM, String.valueOf(lat)).u(LONGITUDE_PARAM, String.valueOf(lng));
            }
            e0 e0VarI = dVarD.i();
            results = ((SearchDTO) e0VarI.c()).getResults();
            Intrinsics.checkNotNullExpressionValue(results, "getResults(...)");
            if (e0VarI.a(SEARCH_ID) == null || e0VarI.a(SEARCH_ID).size() <= 0) {
                searchAIAnswer = null;
            } else {
                str = e0VarI.a(SEARCH_ID).get(0);
                searchAIAnswer = null;
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Locale locale3 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
            String upperCase = brand.toUpperCase(locale3);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            linkedHashMap.put(DISCOVERY_SERVICE_BRAND_PARAM, new String[]{upperCase});
            linkedHashMap.put(PLATFORM_PARAM, PLATFORM_VALUE);
            linkedHashMap.put(CLIENT_PARAM, CLIENT_VALUE);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String userSwid = this.authenticationManager.getUserSwid();
            if (userSwid != null && userSwid.length() != 0) {
                linkedHashMap2.put("swid", String.valueOf(this.authenticationManager.getUserSwid()));
            }
            String str2 = this.sessionId;
            if (str2 != null) {
                linkedHashMap2.put(SESSION_ID_PARAM, String.valueOf(str2));
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(DISCOVERY_SERVICE_QUERY_PARAM, query);
            linkedHashMap3.put(MODE_PARAM, "SEARCH");
            linkedHashMap3.put(CONTEXT_PARAM, linkedHashMap);
            if (!linkedHashMap2.isEmpty()) {
                linkedHashMap3.put(IDENTIFIERS_PARAM, linkedHashMap2);
            }
            e0 e0VarI2 = x.a.g(this.httpApiClient.d(this.environment.getDiscoverySearchServiceUrl(), SearchResponseDTO.class), null, 1, null).f(DISCOVERY_SERVICE_PATH).p(linkedHashMap3).x(new d0() { // from class: ko.e
                @Override // com.disney.wdpro.httpclient.d0
                public final void intercept(c0 c0Var) {
                    f.k(this.a, c0Var);
                }
            }).y(new com.disney.wdpro.httpclient.h.a(new com.disney.wdpro.httpclient.i(CollectionsKt.listOf(new Class[]{SearchHit.class, SearchHitMetadata.class})))).d().i();
            results = ((SearchResponseDTO) e0VarI2.c()).getResults();
            Intrinsics.checkNotNullExpressionValue(results, "getResults(...)");
            this.sessionId = (String) ((SearchResponseDTO) e0VarI2.c()).getSessionId().h();
            str = (String) ((SearchResponseDTO) e0VarI2.c()).getQueryId().h();
            searchAIAnswer = (SearchAIAnswer) ((SearchResponseDTO) e0VarI2.c()).getAiAnswer().h();
        }
        return new SearchItemResultsData(results, str, searchAIAnswer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(f fVar, c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "request");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, LANGUAGE_FORMAT, Arrays.copyOf(new Object[]{fVar.locale.a(), fVar.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        c0Var.k("Accept-Language", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(f fVar, c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "request");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, LANGUAGE_FORMAT, Arrays.copyOf(new Object[]{fVar.locale.a(), fVar.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        c0Var.k("Accept-Language", str);
        c0Var.k("Content-Type", "application/json");
        c0Var.k("Accept", "application/json");
    }

    private final void l(SelectionRequest selectionRequest) throws IOException {
        com.disney.wdpro.httpclient.l.d dVarP = x.a.g(this.httpApiClient.d(this.environment.getDiscoverySearchServiceUrl(), Void.class), null, 1, null).m().f(DISCOVERY_SELECTION_PATH).p(new DiscoverySearchSelectionRequest(selectionRequest.getSwid(), selectionRequest.getSearchId(), selectionRequest.getDocumentId(), selectionRequest.getTitle(), selectionRequest.getPosition()));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, LANGUAGE_FORMAT, Arrays.copyOf(new Object[]{this.locale.a(), this.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dVarP.t("Accept-Language", str).d().i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(f fVar, c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "request");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, LANGUAGE_FORMAT, Arrays.copyOf(new Object[]{fVar.locale.a(), fVar.locale.c()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        c0Var.k("Accept-Language", str);
    }

    @Override // ko.h
    @NotNull
    public SAYTItemResultsData a(@NotNull String brand, @NotNull String query) throws IOException {
        Intrinsics.checkNotNullParameter(brand, BRAND_PARAM);
        Intrinsics.checkNotNullParameter(query, DISCOVERY_SERVICE_QUERY_PARAM);
        com.disney.wdpro.httpclient.l.d dVarU = x.a.g(this.httpApiClient.c(this.environment.getSearchServiceUrl(), SaytDTO.class), null, 1, null).f(SERVICE_PATH).u(QUERY_PARAM, query);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = brand.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        com.disney.wdpro.httpclient.l.d dVarD = dVarU.u(BRAND_PARAM, lowerCase).u(TYPE_PARAM, SAYT_TYPE).u(RESPONSE_PARAM, "mobile").u(FEATURES_PARAM, PHOTO_PASS_FEATURE).x(new d0() { // from class: ko.c
            @Override // com.disney.wdpro.httpclient.d0
            public final void intercept(c0 c0Var) {
                f.m(this.a, c0Var);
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
    @NotNull
    public SearchItemResultsData b(@NotNull String brand, @NotNull String query, double lat, double lng) throws IOException {
        Intrinsics.checkNotNullParameter(brand, BRAND_PARAM);
        Intrinsics.checkNotNullParameter(query, DISCOVERY_SERVICE_QUERY_PARAM);
        return i(brand, query, lat, lng, TRADITIONAL_TYPE);
    }

    @Override // ko.h
    @NotNull
    public SearchItemResultsData c(@NotNull String brand, @NotNull String query) throws IOException {
        Intrinsics.checkNotNullParameter(brand, BRAND_PARAM);
        Intrinsics.checkNotNullParameter(query, DISCOVERY_SERVICE_QUERY_PARAM);
        return b(brand, query, 0.0d, 0.0d);
    }

    @Override // ko.h
    @NotNull
    public SearchItemResultsData d(@NotNull String brand, @NotNull String query, double lat, double lng) throws IOException {
        Intrinsics.checkNotNullParameter(brand, BRAND_PARAM);
        Intrinsics.checkNotNullParameter(query, DISCOVERY_SERVICE_QUERY_PARAM);
        return i(brand, query, lat, lng, WAY_FINDING_TYPE);
    }

    @Override // ko.h
    public void e(@NotNull SelectionRequest request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        l(request);
    }
}
