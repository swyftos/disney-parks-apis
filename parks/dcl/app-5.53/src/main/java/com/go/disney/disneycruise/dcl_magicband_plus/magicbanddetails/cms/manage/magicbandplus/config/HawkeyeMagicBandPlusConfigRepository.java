package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.config;

import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusConfigRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J,\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0006j\b\u0012\u0004\u0012\u00020\u0002`\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/config/HawkeyeMagicBandPlusConfigRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "<init>", "()V", "getContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "configuration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeMagicBandPlusConfigRepository implements HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> {
    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository
    public Result<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> getContent(Assets assets, MagicBandConfiguration configuration) {
        return new Result.Success(new HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus(90, 60));
    }
}
