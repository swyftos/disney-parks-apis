package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.mapper;

import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.data.model.PickupMaterialErrorResponse;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/mapper/PickupMaterialErrorMapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "fromServiceFailure", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "httpStatusCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cause", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "extractDetail", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "HTTP_SUCCESS_RANGE", "Lkotlin/ranges/IntRange;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PickupMaterialErrorMapper {

    @NotNull
    public static final PickupMaterialErrorMapper INSTANCE = new PickupMaterialErrorMapper();

    @NotNull
    private static final IntRange HTTP_SUCCESS_RANGE = new IntRange(200, 299);
    public static final int $stable = 8;

    private PickupMaterialErrorMapper() {
    }

    private final String extractDetail(Throwable cause) {
        List errors;
        i0.a aVar;
        if (!(cause instanceof j0)) {
            return null;
        }
        Object serviceError = ((j0) cause).getServiceError();
        if (serviceError instanceof PickupMaterialErrorResponse) {
            return ((PickupMaterialErrorResponse) serviceError).getDetail();
        }
        if (!(serviceError instanceof i0) || (errors = ((i0) serviceError).getErrors()) == null || (aVar = (i0.a) CollectionsKt.firstOrNull(errors)) == null) {
            return null;
        }
        return aVar.getTypeId();
    }

    @Nullable
    public final PickupMaterialError fromServiceFailure(int httpStatusCode, @Nullable Throwable cause) {
        if ((cause instanceof IOException) && !(cause instanceof j0)) {
            return null;
        }
        String strExtractDetail = extractDetail(cause);
        if (strExtractDetail != null) {
            return PickupMaterialError.INSTANCE.fromDetail(strExtractDetail);
        }
        IntRange intRange = HTTP_SUCCESS_RANGE;
        return (httpStatusCode > intRange.getLast() || intRange.getFirst() > httpStatusCode) ? PickupMaterialError.OTHER : PickupMaterialError.OTHER;
    }
}
