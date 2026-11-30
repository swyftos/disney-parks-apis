package com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeParams;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingApiClient;", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;", "params", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "selfEncodingEligibleAsync", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;)Lkotlinx/coroutines/w0;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SelfEncodingApiClient {
    @NotNull
    w0<SelfEncodeEligibleResponse> selfEncodingEligibleAsync(@NotNull SelfEncodeParams params) throws IOException;
}
