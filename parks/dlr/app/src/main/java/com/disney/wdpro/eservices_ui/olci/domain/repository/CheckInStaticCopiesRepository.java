package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H¦@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CheckInStaticCopiesRepository;", "", "getCheckInStaticCopies", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopies;", "getCheckInStaticCopies-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInStaticCopiesRepository {
    @Nullable
    /* JADX INFO: renamed from: getCheckInStaticCopies-IoAF18A */
    Object mo173getCheckInStaticCopiesIoAF18A(@NotNull Continuation<? super Result<CheckInStaticCopies>> continuation);
}
