package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.repository;

import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: HawkeyeMbpFirmwareRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareRepository;", "", "get", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", SearchIntents.EXTRA_QUERY, "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareQuery;", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/repository/HawkeyeMbpFirmwareQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface HawkeyeMbpFirmwareRepository {
    Object get(HawkeyeMbpFirmwareQuery hawkeyeMbpFirmwareQuery, Continuation<? super Result<byte[]>> continuation);
}
