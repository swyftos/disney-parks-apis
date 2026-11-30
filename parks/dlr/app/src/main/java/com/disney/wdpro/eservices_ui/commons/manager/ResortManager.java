package com.disney.wdpro.eservices_ui.commons.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H'J\b\u0010\b\u001a\u00020\tH'J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000fH¦@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "", "getResortReservation", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortEvent;", "feature", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "getResortReservationList", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortListEvent;", "getReservationWithCoroutines", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReservationListAsync", "Lkotlin/Result;", "", "getReservationListAsync-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ResortEvent", "ResortListEvent", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ResortEvent extends t<DisneyResortItem> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortListEvent;", "Lcom/disney/wdpro/commons/t;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class ResortListEvent extends t<List<? extends DisneyResortItem>> {
    }

    @Nullable
    /* JADX INFO: renamed from: getReservationListAsync-IoAF18A, reason: not valid java name */
    Object mo36getReservationListAsyncIoAF18A(@NotNull Continuation<? super Result<? extends List<? extends DisneyResortItem>>> continuation);

    @Nullable
    Object getReservationWithCoroutines(int i, @Nullable String str, @NotNull Continuation<? super com.disney.wdpro.eservices_ui.commons.utils.Result<? extends DisneyResortItem>> continuation);

    @UIEvent
    @NotNull
    ResortEvent getResortReservation(int feature, @Nullable String reservationNumber);

    @UIEvent
    @NotNull
    ResortListEvent getResortReservationList();
}
