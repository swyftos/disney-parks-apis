package com.disney.cruise.disneycruise.viewmodels;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MyAccountViewModel_Factory implements Factory<MyAccountViewModel> {
    private final Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider;
    private final Provider<ChildPermissionManager> childPermissionManagerProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<MinorPermissionsSettings> minorPermissionsSettingsProvider;

    private MyAccountViewModel_Factory(Provider<ContactRepository> contactRepositoryProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<MinorPermissionsSettings> minorPermissionsSettingsProvider, Provider<GuestData> guestDataProvider) {
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.acceptanceServiceManagerProvider = acceptanceServiceManagerProvider;
        this.childPermissionManagerProvider = childPermissionManagerProvider;
        this.minorPermissionsSettingsProvider = minorPermissionsSettingsProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public MyAccountViewModel get() {
        return newInstance(this.contactRepositoryProvider.get(), this.acceptanceServiceManagerProvider.get(), this.childPermissionManagerProvider.get(), this.minorPermissionsSettingsProvider.get(), this.guestDataProvider.get());
    }

    public static MyAccountViewModel_Factory create(Provider<ContactRepository> contactRepositoryProvider, Provider<AcceptanceServiceManager> acceptanceServiceManagerProvider, Provider<ChildPermissionManager> childPermissionManagerProvider, Provider<MinorPermissionsSettings> minorPermissionsSettingsProvider, Provider<GuestData> guestDataProvider) {
        return new MyAccountViewModel_Factory(contactRepositoryProvider, acceptanceServiceManagerProvider, childPermissionManagerProvider, minorPermissionsSettingsProvider, guestDataProvider);
    }

    public static MyAccountViewModel newInstance(ContactRepository contactRepository, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionManager childPermissionManager, MinorPermissionsSettings minorPermissionsSettings, GuestData guestData) {
        return new MyAccountViewModel(contactRepository, acceptanceServiceManager, childPermissionManager, minorPermissionsSettings, guestData);
    }
}
