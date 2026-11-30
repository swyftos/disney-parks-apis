package com.disney.wdpro.mmdp.data.endpoints;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H¦@¢\u0006\u0002\u0010\bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H¦@¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/data/endpoints/MmdpGuestDigitalPassInformationService;", "", "getGuestPassesDetails", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "listOfGuestIds", "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePasses", "guests", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "updatePassTheme", "", "payload", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpGuestDigitalPassInformationService {
    @Nullable
    Object getGuestPassesDetails(@NotNull List<String> list, @NotNull Continuation<? super Result<MmdpGuestPassesDetail>> continuation);

    @Nullable
    Object savePasses(@NotNull List<MmdpDigitalPassInformation> list, @NotNull Continuation<? super Result<String>> continuation);

    @Nullable
    Object updatePassTheme(@NotNull List<MmdpDigitalPassInformation> list, @NotNull Continuation<? super Result<Unit>> continuation);
}
