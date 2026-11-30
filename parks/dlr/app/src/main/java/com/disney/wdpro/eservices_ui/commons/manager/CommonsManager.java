package com.disney.wdpro.eservices_ui.commons.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0002\u000f\u0010J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H'J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u000e¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "", "fetchRoomDetails", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$RoomDetailsEvent;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "facilityId", RoomDetailsApiClientImpl.QUERY_PARAM_HOTEL_CODE, "getFinderItem", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "downloadFileSync", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "url", "filename", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FinderItemEvent", "RoomDetailsEvent", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CommonsManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "Lcom/disney/wdpro/commons/t;", "Lro/x;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class FinderItemEvent extends t<x> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$RoomDetailsEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class RoomDetailsEvent extends t<RoomDetails> {
    }

    static /* synthetic */ RoomDetailsEvent fetchRoomDetails$default(CommonsManager commonsManager, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRoomDetails");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return commonsManager.fetchRoomDetails(str, str2, str3);
    }

    @Nullable
    Object downloadFileSync(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super Result<String>> continuation);

    @UIEvent
    @NotNull
    RoomDetailsEvent fetchRoomDetails(@Nullable String reservationNumber, @Nullable String facilityId, @Nullable String hotelCode);

    @UIEvent
    @NotNull
    FinderItemEvent getFinderItem(@Nullable String facilityId);
}
