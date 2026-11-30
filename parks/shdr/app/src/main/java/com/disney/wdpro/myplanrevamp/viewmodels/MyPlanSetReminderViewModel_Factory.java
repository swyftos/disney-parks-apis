package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanSetReminderViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<FinderReminderCallManager> reminderCallManagerProvider;
    private final Provider<Time> timeProvider;

    public MyPlanSetReminderViewModel_Factory(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<Time> provider3, Provider<StickyEventBus> provider4, Provider<FinderReminderCallManager> provider5, Provider<MyPlanTrackingHelper> provider6) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.timeProvider = provider3;
        this.eventBusProvider = provider4;
        this.reminderCallManagerProvider = provider5;
        this.myPlanTrackingHelperProvider = provider6;
    }

    public static MyPlanSetReminderViewModel_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<Time> provider3, Provider<StickyEventBus> provider4, Provider<FinderReminderCallManager> provider5, Provider<MyPlanTrackingHelper> provider6) {
        return new MyPlanSetReminderViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static MyPlanSetReminderViewModel newMyPlanSetReminderViewModel(Context context, ACPUtils aCPUtils, Time time, StickyEventBus stickyEventBus, FinderReminderCallManager finderReminderCallManager, MyPlanTrackingHelper myPlanTrackingHelper) {
        return new MyPlanSetReminderViewModel(context, aCPUtils, time, stickyEventBus, finderReminderCallManager, myPlanTrackingHelper);
    }

    public static MyPlanSetReminderViewModel provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<Time> provider3, Provider<StickyEventBus> provider4, Provider<FinderReminderCallManager> provider5, Provider<MyPlanTrackingHelper> provider6) {
        return new MyPlanSetReminderViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get());
    }

    @Override // javax.inject.Provider
    public MyPlanSetReminderViewModel get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.timeProvider, this.eventBusProvider, this.reminderCallManagerProvider, this.myPlanTrackingHelperProvider);
    }
}
