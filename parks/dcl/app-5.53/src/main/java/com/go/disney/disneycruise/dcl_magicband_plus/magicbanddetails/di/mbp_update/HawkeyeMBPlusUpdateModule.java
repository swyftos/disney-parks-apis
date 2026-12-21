package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeManageMagicBandPlusContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.config.HawkeyeMagicBandPlusConfigRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeConfiguration$HawkeyeMediaTypeConfiguration;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMBPlusUpdateModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000eJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u0012J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0001¢\u0006\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/mbp_update/HawkeyeMBPlusUpdateModule;", "", "<init>", "()V", "provideDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "context", "Landroid/content/Context;", "provideDimensionTransformer$dcl_magicband_plus_release", "provideContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeManageMagicBandPlusContentRepository;", "client", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "provideContentRepository$dcl_magicband_plus_release", "provideUpdateContentRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent;", "provideUpdateContentRepository$dcl_magicband_plus_release", "provideMagicBandPlusConfigurationRepository", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeConfiguration$HawkeyeMediaTypeConfiguration$MagicBandPlus;", "provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_release", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module(includes = {HawkeyeMbpUpdateDomainModule.class, HawkeyeHeadlessModule.class})
public final class HawkeyeMBPlusUpdateModule {
    @Provides
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$dcl_magicband_plus_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MADimensionToPixelTransformer();
    }

    @Provides
    public final HawkeyeManageMagicBandPlusContentRepository provideContentRepository$dcl_magicband_plus_release(AssemblyServiceApiClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new HawkeyeManageMagicBandPlusContentRepository(client);
    }

    @Provides
    public final HawkeyeContentRepository<HawkeyeMbpUpdateContent> provideUpdateContentRepository$dcl_magicband_plus_release(AssemblyServiceApiClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        return new HawkeyeMbpUpdateContentRepository(client);
    }

    @Provides
    public final HawkeyeContentRepository<HawkeyeConfiguration$HawkeyeMediaTypeConfiguration.MagicBandPlus> provideMagicBandPlusConfigurationRepository$dcl_magicband_plus_release() {
        return new HawkeyeMagicBandPlusConfigRepository();
    }
}
