package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;", "", "fetchArrivalTimeData", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedTimeSlot", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "saveSelectedTimeSlot", "", "timeSlot", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ArrivalTimeRepository {
    @Nullable
    Object fetchArrivalTimeData(@NotNull Continuation<? super ArrivalTimeData> continuation);

    @Nullable
    ArrivalTimeRange getSelectedTimeSlot();

    void saveSelectedTimeSlot(@NotNull ArrivalTimeRange timeSlot);
}
