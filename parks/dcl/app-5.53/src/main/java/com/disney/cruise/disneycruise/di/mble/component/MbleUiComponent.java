package com.disney.cruise.disneycruise.di.mble.component;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.activities.mble.ui.fragment.MBleLandingFragment;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalyticsBuilderOnAppLaunch;
import com.disney.cruise.disneycruise.di.mble.MBleAnalyticsModule;
import com.disney.cruise.disneycruise.di.mble.MBleNASApiClientModule;
import com.disney.cruise.disneycruise.di.mble.MBleNASRepositoryModule;
import com.disney.cruise.disneycruise.di.mble.MBleUsecaseModule;
import com.disney.cruise.disneycruise.di.mble.MbleLandingModule;
import com.disney.cruise.disneycruise.di.mble.ViewModelModule;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: MbleUiComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(dependencies = {DclCommonsComponent.class}, modules = {MBleNASApiClientModule.class, MBleNASRepositoryModule.class, MBleUsecaseModule.class, ViewModelModule.class, MbleLandingModule.class, MBleAnalyticsModule.class})
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/di/mble/component/MbleUiComponent;", "", "inject", "", "activity", "Lcom/disney/cruise/disneycruise/activities/mble/ui/fragment/MBleLandingFragment;", "getMBleAnalyticsBuilderOnAppLaunch", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalyticsBuilderOnAppLaunch;", "Builder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MbleUiComponent {

    /* JADX INFO: compiled from: MbleUiComponent.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/di/mble/component/MbleUiComponent$Builder;", "", "provideDclCommonsComponent", "dclCommonsComponent", "Lcom/go/disney/disneycruise/di/DclCommonsComponent;", "provideMbleNASApiClientModule", "mBleNASApiClientModule", "Lcom/disney/cruise/disneycruise/di/mble/MBleNASApiClientModule;", "provideMBleNASRepositoryModule", "mBleNASRepositoryModule", "Lcom/disney/cruise/disneycruise/di/mble/MBleNASRepositoryModule;", "provideMBleUsecaseModule", "mBleUsecaseModule", "Lcom/disney/cruise/disneycruise/di/mble/MBleUsecaseModule;", "provideMBleAnalyticsModule", "mBleAnalyticsModule", "Lcom/disney/cruise/disneycruise/di/mble/MBleAnalyticsModule;", "build", "Lcom/disney/cruise/disneycruise/di/mble/component/MbleUiComponent;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Component.Builder
    public interface Builder {
        MbleUiComponent build();

        Builder provideDclCommonsComponent(DclCommonsComponent dclCommonsComponent);

        Builder provideMBleAnalyticsModule(MBleAnalyticsModule mBleAnalyticsModule);

        Builder provideMBleNASRepositoryModule(MBleNASRepositoryModule mBleNASRepositoryModule);

        Builder provideMBleUsecaseModule(MBleUsecaseModule mBleUsecaseModule);

        Builder provideMbleNASApiClientModule(MBleNASApiClientModule mBleNASApiClientModule);
    }

    MBleAnalyticsBuilderOnAppLaunch getMBleAnalyticsBuilderOnAppLaunch();

    void inject(MBleLandingFragment activity);
}
