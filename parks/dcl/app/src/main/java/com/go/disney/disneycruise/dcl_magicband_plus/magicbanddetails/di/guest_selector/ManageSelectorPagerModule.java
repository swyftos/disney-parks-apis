package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManageSelectorPagerModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/guest_selector/ManageSelectorPagerModule;", "", "<init>", "()V", "provideHawkeyeGuestTabConfigurationStrategy", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/TabConfigurationStrategy;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class ManageSelectorPagerModule {
    @Provides
    public final TabConfigurationStrategy provideHawkeyeGuestTabConfigurationStrategy() {
        return new TabConfigurationStrategy();
    }
}
