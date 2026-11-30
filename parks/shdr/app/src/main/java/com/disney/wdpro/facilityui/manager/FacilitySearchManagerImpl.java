package com.disney.wdpro.facilityui.manager;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.facilityui.model.FacilitySearchHotWordResponse;
import com.disney.wdpro.facilityui.model.FacilitySearchListResponse;
import com.disney.wdpro.facilityui.model.SearchBody;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\"\u0010\u0015\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FacilitySearchManagerImpl;", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;", "httpApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "environment", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/facility/model/FacilityEnvironment;)V", "searchHotWordUrl", "", "searchListUrl", "searchKeywordsKey", "searchClientKey", "searchClientValue", "guestIdKey", "businessTypeKey", "getSearchHotWord", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchHotWordResponseEvent;", "businessType", "getSearchList", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchListResponseEvent;", "query", "planDate", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilitySearchManagerImpl implements FacilitySearchManager {
    private final AuthenticationManager authenticationManager;
    private final String businessTypeKey;
    private final FacilityEnvironment environment;
    private final String guestIdKey;
    private final OAuthApiClient httpApiClient;
    private final String searchClientKey;
    private final String searchClientValue;
    private final String searchHotWordUrl;
    private final String searchKeywordsKey;
    private final String searchListUrl;

    @Inject
    public FacilitySearchManagerImpl(OAuthApiClient httpApiClient, AuthenticationManager authenticationManager, FacilityEnvironment environment) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.httpApiClient = httpApiClient;
        this.authenticationManager = authenticationManager;
        this.environment = environment;
        this.searchHotWordUrl = "/search-orchestration-service/es/config/words/client";
        this.searchListUrl = "/search-orchestration-service/es/engine/search";
        this.searchKeywordsKey = "keywords";
        this.searchClientKey = "client";
        this.searchClientValue = "Android";
        this.guestIdKey = "x-guest-id";
        this.businessTypeKey = "businessType";
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilitySearchManager
    public FacilitySearchManager.FacilitySearchHotWordResponseEvent getSearchHotWord() {
        return getSearchHotWord(null);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilitySearchManager
    public FacilitySearchManager.FacilitySearchHotWordResponseEvent getSearchHotWord(String businessType) {
        FacilitySearchManager.FacilitySearchHotWordResponseEvent facilitySearchHotWordResponseEvent = new FacilitySearchManager.FacilitySearchHotWordResponseEvent();
        HashMap mapNewHashMap = Maps.newHashMap();
        Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
        HttpApiClient.RequestBuilder jsonContentType = this.httpApiClient.post(this.environment.getAppApiGwUrl() + this.searchHotWordUrl, FacilitySearchHotWordResponse.class).withPublicAuthentication().withBody(mapNewHashMap).withHeader(this.searchClientKey, this.searchClientValue).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType();
        if (businessType != null && businessType.length() != 0) {
            jsonContentType.withHeader(this.businessTypeKey, businessType);
        }
        try {
            facilitySearchHotWordResponseEvent.setResult(jsonContentType.execute());
            return facilitySearchHotWordResponseEvent;
        } catch (IOException e) {
            facilitySearchHotWordResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return facilitySearchHotWordResponseEvent;
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilitySearchManager
    public FacilitySearchManager.FacilitySearchListResponseEvent getSearchList(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return getSearchList(null, query, "");
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilitySearchManager
    public FacilitySearchManager.FacilitySearchListResponseEvent getSearchList(String businessType, String query, String planDate) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        FacilitySearchManager.FacilitySearchListResponseEvent facilitySearchListResponseEvent = new FacilitySearchManager.FacilitySearchListResponseEvent();
        SearchBody searchBody = new SearchBody(query);
        if (!TextUtils.isEmpty(planDate)) {
            searchBody.setAddition(planDate);
        }
        HttpApiClient.RequestBuilder jsonContentType = this.httpApiClient.post(this.environment.getAppApiGwUrl() + this.searchListUrl, FacilitySearchListResponse.class).withPublicAuthentication().withBody(searchBody).withHeader(this.searchClientKey, this.searchClientValue).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType();
        if (this.authenticationManager.isUserAuthenticated()) {
            jsonContentType.withHeader(this.guestIdKey, this.authenticationManager.getUserSwid());
        }
        if (businessType != null && businessType.length() != 0) {
            jsonContentType.withHeader(this.businessTypeKey, businessType);
        }
        try {
            facilitySearchListResponseEvent.setResult(jsonContentType.execute());
            return facilitySearchListResponseEvent;
        } catch (IOException e) {
            facilitySearchListResponseEvent.setResult(false);
            ExceptionHandler.normal(e).handleException();
            return facilitySearchListResponseEvent;
        }
    }
}
