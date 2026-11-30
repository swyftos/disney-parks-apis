package com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JJ\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderInformationV2Repository;", "", "createGeniePlusOrder", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/v2/OrionOrderWithItemsInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.ORDER_ID, "", "generalProductId", EADetailsManagerImpl.GUEST_IDS, "", "date", "Ljava/time/LocalDate;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionOrderInformationV2Repository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object createGeniePlusOrder$default(OrionOrderInformationV2Repository orionOrderInformationV2Repository, String str, String str2, List list, LocalDate localDate, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createGeniePlusOrder");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return orionOrderInformationV2Repository.createGeniePlusOrder(str, str2, list, localDate, continuation);
    }

    @Nullable
    Object createGeniePlusOrder(@Nullable String str, @NotNull String str2, @NotNull List<String> list, @Nullable LocalDate localDate, @NotNull Continuation<? super Result<OrionOrderWithItemsInformation>> continuation);
}
