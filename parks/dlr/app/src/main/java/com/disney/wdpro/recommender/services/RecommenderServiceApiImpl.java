package com.disney.wdpro.recommender.services;

import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.recommender.services.model.GetHomeTileResponse;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0012\u001a\f\u0012\u0004\u0012\u00028\u00000\u000fR\u00020\u0010\"\u0004\b\u0000\u0010\u000e*\f\u0012\u0004\u0012\u00028\u00000\u000fR\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u001eJ-\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/services/RecommenderServiceApiImpl;", "Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "environment", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "recommenderSecretConfig", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;)V", "", RecommenderServiceConstants.PARK_ID, "getParkIdNumber", "(Ljava/lang/String;)Ljava/lang/String;", "T", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "secretConfig", "appendGenieVASMockDataIfEnabled", "(Lcom/disney/wdpro/httpclient/l$d;Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;)Lcom/disney/wdpro/httpclient/l$d;", "", RecommenderServiceConstants.REGION_IDS, "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "getHomeTile", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "type", RecommenderServiceConstants.DATE, "Lcom/disney/wdpro/recommender/services/EmptyResponse;", "removeReminder", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "facilityId", "removeRecommendation", "addMustDo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "noCache", "()Lcom/disney/wdpro/recommender/services/RecommenderServiceApi;", "preload", "", "cleanCache", "()V", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "Companion", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderServiceApiImpl implements RecommenderServiceApi {

    @NotNull
    public static final String ERROR_DATE_NULL = "date cannot be null";

    @NotNull
    public static final String ERROR_END_TIME_NULL = "endTime cannot be null";

    @NotNull
    public static final String ERROR_FACILITY_IDS_NULL = "facilityIds cannot be null";

    @NotNull
    public static final String ERROR_FACILITY_ID_NULL = "facilityId cannot be null";

    @NotNull
    public static final String ERROR_FILTER_INELIGIBLE_NULL = "filterIneligible cannot be null";

    @NotNull
    public static final String ERROR_GUESTS_IDS_NULL = "guestIds cannot be null";

    @NotNull
    public static final String ERROR_GUESTS_NULL = "guests cannot be null";

    @NotNull
    public static final String ERROR_GUEST_AFFILIATIONS_NULL = "guestAffiliations cannot be null";

    @NotNull
    public static final String ERROR_ITINERARY_ITEM_ID_NULL = "itineraryItemId cannot be null";

    @NotNull
    public static final String ERROR_NEW_ITINERARY_ITEM_ID_NULL = "newItineraryItemId cannot be null";

    @NotNull
    public static final String ERROR_OLD_ITINERARY_ITEM_ID_NULL = "oldItineraryItemId cannot be null";

    @NotNull
    public static final String ERROR_PARK_ID_NULL = "parkId cannot be null";

    @NotNull
    public static final String ERROR_PARK_ID_NULL_OR_EMPTY = "parkId cannot be null or empty";

    @NotNull
    public static final String ERROR_PRIMARY_GUEST_ID_NULL = "primaryGuestId cannot be null";

    @NotNull
    public static final String ERROR_PRIORITY_EXPERIENCES_NULL = "priorityExperiences cannot be null";

    @NotNull
    public static final String ERROR_PRIORITY_INTERESTS_NULL = "priorityInterests cannot be null";

    @NotNull
    public static final String ERROR_QUEUE_ID_NULL = "queueId cannot be null";

    @NotNull
    public static final String ERROR_SELECTED_DATE_NULL_OR_EMPTY = "selectedDate cannot be null or empty";

    @NotNull
    public static final String ERROR_SELECTED_END_DATE_BEFORE_START_TIME = "selectedEndDateTime cannot be before selectedStartDateTime";

    @NotNull
    public static final String ERROR_SELECTED_END_DATE_NULL_OR_EPOCH_TIME = "selectedEndDateTime cannot be null or epoch time (1970-01-01)";

    @NotNull
    public static final String ERROR_SELECTED_START_DATE_NULL_OR_EPOCH_TIME = "selectedStartDateTime cannot be null or epoch time (1970-01-01)";

    @NotNull
    public static final String ERROR_START_TIME_NULL = "startTime cannot be null";

    @NotNull
    public static final String ERROR_TICKET_MODS_REQUEST_NULL = "ticketModsRequest cannot be null";

    @NotNull
    private RecommenderEnvironment environment;

    @NotNull
    private y oAuthApiClient;

    @NotNull
    private RecommenderSecretConfig recommenderSecretConfig;

    @Inject
    public RecommenderServiceApiImpl(@NotNull y yVar, @NotNull RecommenderEnvironment recommenderEnvironment, @NotNull RecommenderSecretConfig recommenderSecretConfig) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(recommenderEnvironment, "environment");
        Intrinsics.checkNotNullParameter(recommenderSecretConfig, "recommenderSecretConfig");
        this.oAuthApiClient = yVar;
        this.environment = recommenderEnvironment;
        this.recommenderSecretConfig = recommenderSecretConfig;
    }

    private final <T> l.d<T> appendGenieVASMockDataIfEnabled(l.d<T> dVar, RecommenderSecretConfig recommenderSecretConfig) {
        if (recommenderSecretConfig.getRecommenderGenieVASMockDataState() == f.b.ENABLED) {
            dVar.t(RecommenderServiceConstants.Header.GENIE_VAS_MOCK_DATA_KEY, RecommenderServiceConstants.Header.TRUE_VALUE);
            return dVar;
        }
        dVar.t(RecommenderServiceConstants.Header.GENIE_VAS_MOCK_DATA_KEY, RecommenderServiceConstants.Header.FALSE_VALUE);
        return dVar;
    }

    static /* synthetic */ l.d appendGenieVASMockDataIfEnabled$default(RecommenderServiceApiImpl recommenderServiceApiImpl, l.d dVar, RecommenderSecretConfig recommenderSecretConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderSecretConfig = recommenderServiceApiImpl.recommenderSecretConfig;
        }
        return recommenderServiceApiImpl.appendGenieVASMockDataIfEnabled(dVar, recommenderSecretConfig);
    }

    private final String getParkIdNumber(String parkId) {
        if (parkId != null) {
            return StringsKt.substringBefore$default(parkId, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.services.RecommenderServiceApi
    @NotNull
    public f0<EmptyResponse> addMustDo(@NotNull String date, @NotNull String facilityId, @NotNull String parkId) throws IOException {
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        s.u(date, ERROR_DATE_NULL, new Object[0]);
        s.u(facilityId, ERROR_FACILITY_ID_NULL, new Object[0]);
        s.u(parkId, ERROR_PARK_ID_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.DATE, date);
        mapT.put("facilityId", facilityId);
        mapT.put(RecommenderServiceConstants.PARK_ID, getParkIdNumber(parkId));
        l.d dVarM = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderServiceUrl(), EmptyResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(RecommenderServiceConstants.Path.PATH_ADD_MUST_DO).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<EmptyResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.RecommenderServiceApi
    public void cleanCache() {
    }

    @Override // com.disney.wdpro.recommender.services.RecommenderServiceApi
    @NotNull
    public f0<GetHomeTileResponse> getHomeTile(@Nullable String parkId, @Nullable List<String> regionIds) throws IOException {
        l.d dVarM = y.a.d(this.oAuthApiClient.c(this.environment.getRecommenderServiceUrl(), GetHomeTileResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(RecommenderServiceConstants.Path.PATH_GET_HOME_TILE).y(new h.a()).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        l.d dVarAppendGenieVASMockDataIfEnabled$default = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null);
        if (regionIds != null && !regionIds.isEmpty()) {
            dVarAppendGenieVASMockDataIfEnabled$default = dVarAppendGenieVASMockDataIfEnabled$default.p(MapsKt.mapOf(TuplesKt.to(RecommenderServiceConstants.REGION_IDS, regionIds)));
            Intrinsics.checkNotNullExpressionValue(dVarAppendGenieVASMockDataIfEnabled$default, "withBody(...)");
        }
        if (parkId != null) {
            dVarAppendGenieVASMockDataIfEnabled$default = dVarAppendGenieVASMockDataIfEnabled$default.u(RecommenderServiceConstants.PARK_ID, getParkIdNumber(parkId));
            Intrinsics.checkNotNullExpressionValue(dVarAppendGenieVASMockDataIfEnabled$default, "withParam(...)");
        }
        f0<GetHomeTileResponse> f0VarI = dVarAppendGenieVASMockDataIfEnabled$default.i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Nullable
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceApi m0noCache() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceApi m1preload() {
        return null;
    }

    @Override // com.disney.wdpro.recommender.services.RecommenderServiceApi
    @NotNull
    public f0<EmptyResponse> removeRecommendation(@NotNull String date, @NotNull String facilityId) throws IOException {
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        s.u(date, ERROR_DATE_NULL, new Object[0]);
        s.u(facilityId, ERROR_FACILITY_ID_NULL, new Object[0]);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put(RecommenderServiceConstants.DATE, date);
        mapT.put("facilityId", facilityId);
        l.d dVarM = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderServiceUrl(), EmptyResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(RecommenderServiceConstants.Path.PATH_REMOVE_RECOMMENDATION_ITEM_V3).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<EmptyResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @Override // com.disney.wdpro.recommender.services.RecommenderServiceApi
    @NotNull
    public f0<EmptyResponse> removeReminder(@NotNull String type, @NotNull String date) throws IOException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        h.a aVar = new h.a();
        HashMap mapT = q1.t();
        Intrinsics.checkNotNull(mapT);
        mapT.put("type", type);
        mapT.put(RecommenderServiceConstants.DATE, date);
        l.d dVarM = y.a.d(this.oAuthApiClient.d(this.environment.getRecommenderServiceUrl(), EmptyResponse.class), (List) null, 1, (Object) null).t(RecommenderServiceConstants.Header.CACHE_CONTROL_KEY, RecommenderServiceConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(RecommenderServiceConstants.Path.PATH_REMOVE_REMINDER_V4).q(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).v(RecommenderServiceConstants.CONNECTION_TIMEOUT_MILLISECONDS).p(mapT).y(aVar).d().m();
        Intrinsics.checkNotNullExpressionValue(dVarM, "setJsonContentType(...)");
        f0<EmptyResponse> f0VarI = appendGenieVASMockDataIfEnabled$default(this, dVarM, null, 1, null).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
