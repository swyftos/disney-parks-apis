package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetailsDateDeserializer;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInTravelPlanError;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.CommitOLCIErrorResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.response.GuestCheckInDetailsResponse;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0002\b\u00030\nR\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;", "Lcom/disney/wdpro/httpclient/y;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "environment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;Lcom/disney/wdpro/commons/i18n/a;)V", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/httpclient/l;", "builder", "", RoomCheckInApiClientImpl.QUERY_PARAM_CHECK_IN_SOURCE_PROCESS, "", "addQueryParameter", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/String;)V", "swid", "travelPlanSegmentId", "locale", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "fetchRoomCheckInDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "guestCheckInDetails", "", RoomCheckInApiClientImpl.QUERY_PARAM_BY_PASS_CARD_AUTH, "postRoomCheckInDetails", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;Ljava/lang/String;Z)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "Lcom/disney/wdpro/commons/i18n/a;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class RoomCheckInApiClientImpl implements RoomCheckInApiClient {

    @NotNull
    private static final String API_PATH = "api/v1/reservations/olci-details";

    @NotNull
    private static final String CONTENT_LANG_HEADER = "x-disney-content-lang";

    @NotNull
    private static final String KEY_HEADER_SWID = "swid";

    @NotNull
    private static final String LOBBY_CHECK_IN = "LobbyCheckIn";

    @NotNull
    private static final String QUERY_PARAM_BY_PASS_CARD_AUTH = "byPassCardAuth";

    @NotNull
    private static final String QUERY_PARAM_CHECK_IN_SOURCE_PROCESS = "checkInSourceProcess";

    @NotNull
    private static final String QUERY_PARAM_TRAVEL_PLAN_SEGMENT_ID = "reservationId";

    @NotNull
    private final y client;

    @NotNull
    private final a disneyLocale;

    @NotNull
    private final DTREnvironment environment;
    public static final int $stable = 8;

    @Inject
    public RoomCheckInApiClientImpl(@NotNull y yVar, @NotNull DTREnvironment dTREnvironment, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(yVar, ResortCardsApiClientImpl.PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(dTREnvironment, "environment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.client = yVar;
        this.environment = dTREnvironment;
        this.disneyLocale = aVar;
    }

    private final void addQueryParameter(l.d<?> builder, String checkInSourceProcess) {
        if (Intrinsics.areEqual(checkInSourceProcess, "LobbyCheckIn")) {
            builder.u(QUERY_PARAM_CHECK_IN_SOURCE_PROCESS, checkInSourceProcess);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient
    @NotNull
    public w0<RoomCheckInDetails> fetchRoomCheckInDetails(@Nullable String swid, @NotNull String travelPlanSegmentId, @NotNull String checkInSourceProcess, @NotNull String locale) throws IOException {
        Intrinsics.checkNotNullParameter(travelPlanSegmentId, "travelPlanSegmentId");
        Intrinsics.checkNotNullParameter(checkInSourceProcess, QUERY_PARAM_CHECK_IN_SOURCE_PROCESS);
        Intrinsics.checkNotNullParameter(locale, "locale");
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(Date.class, new RoomCheckInDetailsDateDeserializer());
        l.d<?> dVarR = y.a.d(this.client.c(this.environment.getDTRDetailsApiUrl(), RoomCheckInDetails.class), (List) null, 1, (Object) null).f(API_PATH).t("x-disney-content-lang", this.disneyLocale.d()).t("swid", swid).u("reservationId", travelPlanSegmentId).m().d().y(aVar).r(RoomCheckInTravelPlanError.class);
        Intrinsics.checkNotNull(dVarR);
        addQueryParameter(dVarR, checkInSourceProcess);
        return z.a(dVarR.i().c());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient
    @NotNull
    public w0<Boolean> postRoomCheckInDetails(@Nullable String swid, @Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String checkInSourceProcess, boolean byPassCardAuth) throws IOException {
        Intrinsics.checkNotNullParameter(checkInSourceProcess, QUERY_PARAM_CHECK_IN_SOURCE_PROCESS);
        Gson gsonCreate = new j.b().b().serializeNulls().create();
        l.d<?> dVarR = y.a.d(this.client.d(this.environment.getDTRDetailsApiUrl(), GuestCheckInDetailsResponse.class), (List) null, 1, (Object) null).f(API_PATH).m().d().t("swid", swid).u(QUERY_PARAM_BY_PASS_CARD_AUTH, String.valueOf(byPassCardAuth)).p(gsonCreate == null ? gsonCreate.toJson(guestCheckInDetails) : GsonInstrumentation.toJson(gsonCreate, guestCheckInDetails)).y(new h.a()).r(CommitOLCIErrorResponse.class);
        Intrinsics.checkNotNullExpressionValue(dVarR, "withErrorPayload(...)");
        addQueryParameter(dVarR, checkInSourceProcess);
        dVarR.i();
        return z.a(Boolean.TRUE);
    }
}
