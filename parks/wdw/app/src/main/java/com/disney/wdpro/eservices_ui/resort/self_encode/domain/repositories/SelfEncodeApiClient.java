package com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories;

import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.EncodingStatusRequest;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackRequest;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackResponse;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodeApiClient;", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;", "trackRequest", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "trackAsync", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;", "encodingStatusRequest", "", "encodeStatusAsync", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/EncodingStatusRequest;)Lkotlinx/coroutines/w0;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SelfEncodeApiClient {
    @NotNull
    w0<Integer> encodeStatusAsync(@NotNull EncodingStatusRequest encodingStatusRequest) throws IOException;

    @NotNull
    w0<TrackResponse> trackAsync(@NotNull TrackRequest trackRequest) throws IOException;
}
