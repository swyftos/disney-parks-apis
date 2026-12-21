package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: HawkeyeFirmwareAndAssetUpdateStateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateStateMachine;", "", "currentStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeFirmwareAndAssetUpdateState;", "getCurrentStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "start", "", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "updateConfig", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;", "mbpConfiguration", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType$AssetAndFirmwareUpdate;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface HawkeyeFirmwareAndAssetUpdateStateMachine {
    StateFlow<HawkeyeFirmwareAndAssetUpdateState> getCurrentStateFlow();

    Object start(MagicBandPlusHub magicBandPlusHub, HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate, HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus magicBandPlus, Continuation<? super Unit> continuation);
}
