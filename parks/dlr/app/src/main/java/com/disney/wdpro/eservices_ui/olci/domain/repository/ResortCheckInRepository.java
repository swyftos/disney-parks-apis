package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0003H¦@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ResortCheckInRepository;", "", "fetchResortItem", "Lkotlin/Result;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "fetchResortItem-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchResortItemList", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "fetchResortItemList-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTimeQRScanned", "", "time", "Ljava/util/Date;", "(Ljava/util/Date;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ResortCheckInRepository {
    @Nullable
    /* JADX INFO: renamed from: fetchResortItem-gIAlu-s */
    Object mo182fetchResortItemgIAlus(@Nullable String str, @NotNull Continuation<? super Result<? extends ResortItem>> continuation);

    @Nullable
    /* JADX INFO: renamed from: fetchResortItemList-IoAF18A */
    Object mo183fetchResortItemListIoAF18A(@NotNull Continuation<? super Result<? extends List<? extends DisneyResortItem>>> continuation);

    @Nullable
    Object saveTimeQRScanned(@NotNull Date date, @NotNull Continuation<? super Unit> continuation);
}
