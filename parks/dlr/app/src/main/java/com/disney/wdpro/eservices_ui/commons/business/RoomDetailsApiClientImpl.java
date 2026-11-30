package com.disney.wdpro.eservices_ui.commons.business;

import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClient;", "Lcom/disney/wdpro/httpclient/y;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsEnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsEnvironment;)V", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "facilityId", RoomDetailsApiClientImpl.QUERY_PARAM_HOTEL_CODE, "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "fetchRoomDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/eservices_ui/commons/business/RoomDetailsEnvironment;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomDetailsApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDetailsApiClientImpl.kt\ncom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClientImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,53:1\n37#2,2:54\n*S KotlinDebug\n*F\n+ 1 RoomDetailsApiClientImpl.kt\ncom/disney/wdpro/eservices_ui/commons/business/RoomDetailsApiClientImpl\n*L\n33#1:54,2\n*E\n"})
public final class RoomDetailsApiClientImpl implements RoomDetailsApiClient {

    @NotNull
    public static final String API_PATH = "api/v1/room-details";

    @NotNull
    public static final String DLR_API_PATH = "api/v1/olci-guest-room/%s";

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    private static final String HEADER_REQUEST_TIMESTAMP = "x-request-timestamp";

    @NotNull
    public static final String QUERY_PARAM_FACILITY_ID = "facilityId";

    @NotNull
    public static final String QUERY_PARAM_HOTEL_CODE = "hotelCode";

    @NotNull
    public static final String QUERY_PARAM_RESERVATION_NUMBER = "reservationNumber";

    @NotNull
    public static final String SEPARATOR = ";";

    @NotNull
    private final y client;

    @NotNull
    private final RoomDetailsEnvironment environment;

    @Inject
    public RoomDetailsApiClientImpl(@NotNull y yVar, @NotNull RoomDetailsEnvironment roomDetailsEnvironment) {
        Intrinsics.checkNotNullParameter(yVar, ResortCardsApiClientImpl.PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(roomDetailsEnvironment, "environment");
        this.client = yVar;
        this.environment = roomDetailsEnvironment;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient
    @Nullable
    public RoomDetails fetchRoomDetails(@NotNull String reservationNumber, @Nullable String facilityId, @Nullable String hotelCode) throws IOException {
        String str;
        List listSplit;
        String[] strArr;
        Intrinsics.checkNotNullParameter(reservationNumber, QUERY_PARAM_RESERVATION_NUMBER);
        h.a aVar = new h.a();
        l.d dVarD = y.a.d(this.client.c(this.environment.getRoomDetailsApiUrl(), RoomDetails.class), (List) null, 1, (Object) null);
        if (hotelCode != null) {
            String str2 = String.format(DLR_API_PATH, Arrays.copyOf(new Object[]{reservationNumber}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            dVarD.f(str2).u(QUERY_PARAM_HOTEL_CODE, hotelCode).t(HEADER_REQUEST_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
        } else {
            l.d dVarU = dVarD.f(API_PATH).u(QUERY_PARAM_RESERVATION_NUMBER, reservationNumber);
            if (facilityId == null || (listSplit = new Regex(";").split(facilityId, 0)) == null || (strArr = (String[]) listSplit.toArray(new String[0])) == null || (str = strArr[0]) == null) {
                str = "";
            }
            dVarU.u("facilityId", str);
        }
        dVarD.m().d().y(aVar);
        return (RoomDetails) dVarD.i().c();
    }
}
