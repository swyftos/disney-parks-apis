package com.disney.wdpro.eservices_ui.resort.business;

import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/business/DTRApiClient;", "", "", "reservationNumber", "jwtToken", "", "shouldFetchOlciEligibility", "", "facilityId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/dto/DTRDetails;", "fetchDTRDetails", "(Ljava/lang/String;Ljava/lang/String;ZI)Lkotlinx/coroutines/w0;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DTRApiClient {
    @CacheEvict
    @NotNull
    w0<DTRDetails> fetchDTRDetails(@NotNull String reservationNumber, @NotNull String jwtToken, boolean shouldFetchOlciEligibility, int facilityId) throws IOException;
}
