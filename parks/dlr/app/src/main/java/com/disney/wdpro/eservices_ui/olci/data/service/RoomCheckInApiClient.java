package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J9\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ9\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;", "", "", "swid", "travelPlanSegmentId", "checkInSourceProcess", "locale", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "fetchRoomCheckInDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "guestCheckInDetails", "", "byPassCardAuth", "postRoomCheckInDetails", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;Ljava/lang/String;Z)Lkotlinx/coroutines/w0;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RoomCheckInApiClient {
    @NotNull
    w0<RoomCheckInDetails> fetchRoomCheckInDetails(@Nullable String swid, @NotNull String travelPlanSegmentId, @NotNull String checkInSourceProcess, @NotNull String locale) throws IOException;

    @CacheEvict(regions = {"MyPlans"})
    @NotNull
    w0<Boolean> postRoomCheckInDetails(@Nullable String swid, @Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String checkInSourceProcess, boolean byPassCardAuth) throws IOException;
}
