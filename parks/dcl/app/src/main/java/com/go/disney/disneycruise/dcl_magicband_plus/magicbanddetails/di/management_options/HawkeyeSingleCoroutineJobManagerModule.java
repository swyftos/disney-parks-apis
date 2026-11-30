package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.disney.wdpro.ma.support.images.drawable.spec.di.MADrawableSpecModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.MAStringMapSingleCoroutineJobManager;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeSingleCoroutineJobManagerModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/management_options/HawkeyeSingleCoroutineJobManagerModule;", "", "<init>", "()V", "bindSingleCoroutineJobManager", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/SingleCoroutineJobManager;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module(includes = {MADrawableSpecModule.class})
public final class HawkeyeSingleCoroutineJobManagerModule {
    @Provides
    public final SingleCoroutineJobManager bindSingleCoroutineJobManager() {
        return new MAStringMapSingleCoroutineJobManager();
    }
}
