package com.disney.wdpro.ma.das.api;

import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContentType;
import com.disney.wdpro.ma.das.api.model.response.DasAvailabilityResponse;
import com.disney.wdpro.ma.das.api.model.response.DasEligibilityResponse;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H¦@¢\u0006\u0002\u0010\u0006J:\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/api/DasApi;", "", "getEligibility", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/response/DasEligibilityResponse;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilities", "Lcom/disney/wdpro/ma/das/api/model/response/DasAvailabilityResponse;", "facilityId", "", "withAssetType", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;", "parkId", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateEligibilityCache", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface DasApi {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getFacilities$default(DasApi dasApi, String str, DasContentType dasContentType, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFacilities");
        }
        if ((i & 2) != 0) {
            dasContentType = DasContentType.NO_CONTENT;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return dasApi.getFacilities(str, dasContentType, str2, continuation);
    }

    @Nullable
    Object getEligibility(@NotNull Continuation<? super DasResult<DasEligibilityResponse, DasError>> continuation);

    @Nullable
    Object getFacilities(@Nullable String str, @NotNull DasContentType dasContentType, @Nullable String str2, @NotNull Continuation<? super DasResult<DasAvailabilityResponse, DasError>> continuation);

    void invalidateEligibilityCache();
}
