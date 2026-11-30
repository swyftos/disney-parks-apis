package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatBaseViewModel;
import com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/MyAccountViewModel;", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatBaseViewModel;", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactRepository", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "childPermissionManager", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "minorPermissionsSettings", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;Lcom/go/disney/disneycruise/cache/GuestData;)V", "Landroidx/lifecycle/LiveData;", "", "hasMinorsLiveData", "()Landroidx/lifecycle/LiveData;", "", "checkMinorFeatureEnabled", "()V", "Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;", "myAccountAnalytics", "checkFeatureFlow", "(Lcom/disney/cruise/disneycruise/analytics/MyAccountAnalytics;)V", "checkChargingPrivileges", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "getContactRepository", "()Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "getAcceptanceServiceManager", "()Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "getChildPermissionManager", "()Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "getMinorPermissionsSettings", "()Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "Lcom/go/disney/disneycruise/cache/GuestData;", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyAccountViewModel extends ChatBaseViewModel {
    private final AcceptanceServiceManager acceptanceServiceManager;
    private final ChildPermissionManager childPermissionManager;
    private final ContactRepository contactRepository;
    private final GuestData guestData;
    private final MinorPermissionsSettings minorPermissionsSettings;

    @Inject
    public MyAccountViewModel(ContactRepository contactRepository, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionManager childPermissionManager, MinorPermissionsSettings minorPermissionsSettings, GuestData guestData) {
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "acceptanceServiceManager");
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        Intrinsics.checkNotNullParameter(minorPermissionsSettings, "minorPermissionsSettings");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.contactRepository = contactRepository;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionManager = childPermissionManager;
        this.minorPermissionsSettings = minorPermissionsSettings;
        this.guestData = guestData;
        setBaseContactRepository(contactRepository);
        getMinorContactList();
    }

    public final LiveData<Boolean> hasMinorsLiveData() {
        return this.contactRepository.hasMinors();
    }

    public final void checkMinorFeatureEnabled() {
        ChildPermissionProcessViewState childPermissionProcessViewState;
        MediatorLiveData<ChildPermissionProcessViewState> childPermissionViewStateLiveData = getChildPermissionViewStateLiveData();
        if (childPermissionViewStateLiveData != null) {
            if (this.minorPermissionsSettings.isMinorPermissionFeatureEnabled()) {
                if (this.guestData.isKeyAvailableInPreference("canSetMinorPermission")) {
                    childPermissionProcessViewState = ChildPermissionProcessViewState.KeyAvailable.INSTANCE;
                } else {
                    childPermissionProcessViewState = ChildPermissionProcessViewState.KeyNotAvailable.INSTANCE;
                }
            } else {
                childPermissionProcessViewState = ChildPermissionProcessViewState.MinorPermissionFeatureNotEnable.INSTANCE;
            }
            childPermissionViewStateLiveData.setValue(childPermissionProcessViewState);
        }
    }

    public final void checkFeatureFlow(MyAccountAnalytics myAccountAnalytics) {
        ChildPermissionProcessViewState childPermissionProcessViewState;
        Intrinsics.checkNotNullParameter(myAccountAnalytics, "myAccountAnalytics");
        MediatorLiveData<ChildPermissionProcessViewState> childPermissionViewStateLiveData = getChildPermissionViewStateLiveData();
        if (childPermissionViewStateLiveData != null) {
            if (this.minorPermissionsSettings.isMinorPermissionFeatureEnabled()) {
                myAccountAnalytics.childPermissionCTAAction();
                getUserAcceptance(this.acceptanceServiceManager, this.childPermissionManager);
                childPermissionProcessViewState = ChildPermissionProcessViewState.Loading.INSTANCE;
            } else {
                childPermissionProcessViewState = ChildPermissionProcessViewState.PinFeatureFLow.INSTANCE;
            }
            childPermissionViewStateLiveData.setValue(childPermissionProcessViewState);
        }
    }

    public final void checkChargingPrivileges() {
        ChargingPrivilegesManager.getInstance().execute(true, new ChargingPrivilegesManager.Callback() { // from class: com.disney.cruise.disneycruise.viewmodels.MyAccountViewModel.checkChargingPrivileges.1
            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionSuccessful() {
                MediatorLiveData<ChildPermissionProcessViewState> childPermissionViewStateLiveData = MyAccountViewModel.this.getChildPermissionViewStateLiveData();
                if (childPermissionViewStateLiveData != null) {
                    childPermissionViewStateLiveData.setValue(ChildPermissionProcessViewState.RefreshData.INSTANCE);
                }
            }

            @Override // com.go.disney.disneycruise.onboard.app.state.ChargingPrivilegesManager.Callback
            public void onExecutionFailure() {
                MediatorLiveData<ChildPermissionProcessViewState> childPermissionViewStateLiveData = MyAccountViewModel.this.getChildPermissionViewStateLiveData();
                if (childPermissionViewStateLiveData != null) {
                    childPermissionViewStateLiveData.setValue(ChildPermissionProcessViewState.RefreshData.INSTANCE);
                }
            }
        });
    }
}
