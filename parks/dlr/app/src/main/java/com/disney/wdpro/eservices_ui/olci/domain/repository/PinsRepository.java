package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PinsContent;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/PinsRepository;", "", "fetchPinsContent", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PinsContent;", "fetchPinsContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSavePins", "", "pins", "", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "getLoggedUserId", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PinsRepository {
    @Nullable
    /* JADX INFO: renamed from: fetchPinsContent-IoAF18A */
    Object mo180fetchPinsContentIoAF18A(@NotNull Continuation<? super Result<PinsContent>> continuation);

    @NotNull
    String getLoggedUserId();

    void onSavePins(@NotNull List<? extends Pin> pins);
}
