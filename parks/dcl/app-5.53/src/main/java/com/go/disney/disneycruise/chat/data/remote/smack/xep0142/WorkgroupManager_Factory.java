package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class WorkgroupManager_Factory implements Factory<WorkgroupManager> {
    private final Provider<ChatMetricsAnalytics> chatAnalyticsProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;
    private final Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider;
    private final Provider<WorkgroupStatusManager> workgroupStatusManagerProvider;

    private WorkgroupManager_Factory(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider, Provider<WorkgroupStatusManager> workgroupStatusManagerProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<GuestData> guestDataProvider, Provider<ChatMetricsAnalytics> chatAnalyticsProvider) {
        this.smackConfigValuesProvider = smackConfigValuesProvider;
        this.workgroupQueueRepositoryProvider = workgroupQueueRepositoryProvider;
        this.workgroupStatusManagerProvider = workgroupStatusManagerProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.guestDataProvider = guestDataProvider;
        this.chatAnalyticsProvider = chatAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WorkgroupManager m609get() {
        return newInstance((SmackConfigValues) this.smackConfigValuesProvider.get(), (WorkgroupQueueRepository) this.workgroupQueueRepositoryProvider.get(), (WorkgroupStatusManager) this.workgroupStatusManagerProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (GuestData) this.guestDataProvider.get(), (ChatMetricsAnalytics) this.chatAnalyticsProvider.get());
    }

    public static WorkgroupManager_Factory create(Provider<SmackConfigValues> smackConfigValuesProvider, Provider<WorkgroupQueueRepository> workgroupQueueRepositoryProvider, Provider<WorkgroupStatusManager> workgroupStatusManagerProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<GuestData> guestDataProvider, Provider<ChatMetricsAnalytics> chatAnalyticsProvider) {
        return new WorkgroupManager_Factory(smackConfigValuesProvider, workgroupQueueRepositoryProvider, workgroupStatusManagerProvider, contactRepositoryProvider, guestDataProvider, chatAnalyticsProvider);
    }

    public static WorkgroupManager newInstance(SmackConfigValues smackConfigValues, WorkgroupQueueRepository workgroupQueueRepository, WorkgroupStatusManager workgroupStatusManager, ContactRepository contactRepository, GuestData guestData, ChatMetricsAnalytics chatAnalytics) {
        return new WorkgroupManager(smackConfigValues, workgroupQueueRepository, workgroupStatusManager, contactRepository, guestData, chatAnalytics);
    }
}
