package com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories;

import a80.b;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncode;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackResponse;
import com.disney.wdpro.eservices_ui.resort.utils.Result;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH¦@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\bH¦@¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;", "", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "getSelfEncodeModel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "facilityId", "", "reservationId", "mediaIdentifier", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "trackAsync", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La80/b;", "encodingStatus", "encodingMessage", "encodeStatusAsync", "(Ljava/lang/String;La80/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "encodeEligibilityAsync", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SelfEncodingRepository {
    @Nullable
    Object encodeEligibilityAsync(@NotNull String str, @NotNull String str2, @Nullable ResortItem resortItem, @NotNull Continuation<? super Result<? extends SelfEncodeEligibleResponse>> continuation);

    @Nullable
    Object encodeStatusAsync(@NotNull String str, @NotNull b bVar, @NotNull String str2, @NotNull Continuation<? super Result<Integer>> continuation);

    @Nullable
    Object getSelfEncodeModel(@NotNull Continuation<? super Result<SelfEncode>> continuation);

    @Nullable
    Object trackAsync(int i, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<? extends TrackResponse>> continuation);
}
