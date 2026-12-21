package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase;

import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareQuery;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository.HawkeyeMbpFirmwareRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetFirmwareImageUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/GetFirmwareImageUseCase;", "", "firmwareRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareRepository;", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareRepository;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "version", "", "downloadUrl", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GetFirmwareImageUseCase {
    private final HawkeyeMbpFirmwareRepository firmwareRepository;

    public GetFirmwareImageUseCase(HawkeyeMbpFirmwareRepository hawkeyeMbpFirmwareRepository) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpFirmwareRepository, "firmwareRepository");
        this.firmwareRepository = hawkeyeMbpFirmwareRepository;
    }

    public final Object invoke(String str, String str2, Continuation<? super Result<byte[]>> continuation) {
        return this.firmwareRepository.get(new HawkeyeMbpFirmwareQuery(str, str2), continuation);
    }
}
