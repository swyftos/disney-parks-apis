package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationStatusViewModel extends ViewModel {
    private final GuestData guestData;
    private final GuestRepository guestRepository;
    private MediatorLiveData<UserAuthenticationState> guestStateLiveData = new MediatorLiveData<>();
    private boolean refreshGuestStateInProgress = false;

    public enum UserAuthenticationState {
        NO_STATE,
        MINOR_DEACTIVATED,
        USER_NOT_AUTHENTICATED,
        USER_AUTHENTICATED
    }

    public AuthenticationStatusViewModel(GuestRepository guestRepository, GuestData guestData) {
        this.guestRepository = guestRepository;
        this.guestData = guestData;
    }

    public void init() {
        this.guestStateLiveData.setValue(UserAuthenticationState.NO_STATE);
    }

    private boolean isRefreshGuestStateInProgress() {
        return this.refreshGuestStateInProgress;
    }

    public void refreshGuestState() {
        if (isRefreshGuestStateInProgress()) {
            return;
        }
        this.refreshGuestStateInProgress = true;
        if (this.guestData.isDeactivated()) {
            this.guestStateLiveData.addSource(this.guestRepository.checkGuestStatus(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel$$ExternalSyntheticLambda0
                public final void onChanged(Object obj) {
                    this.f$0.lambda$refreshGuestState$0((Resource) obj);
                }
            });
        } else if (!this.guestData.isAuthenticated()) {
            this.guestStateLiveData.setValue(UserAuthenticationState.USER_NOT_AUTHENTICATED);
            executionFinished();
        } else {
            this.guestStateLiveData.setValue(UserAuthenticationState.USER_AUTHENTICATED);
            executionFinished();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshGuestState$0(Resource resource) {
        if (Status.SUCCESS.equals(resource.status)) {
            if (resource.data == AccountStatus.DEACTIVATED) {
                this.guestStateLiveData.setValue(UserAuthenticationState.MINOR_DEACTIVATED);
            } else {
                this.guestStateLiveData.setValue(UserAuthenticationState.USER_NOT_AUTHENTICATED);
            }
            executionFinished();
            return;
        }
        if (Status.ERROR.equals(resource.status)) {
            this.guestStateLiveData.setValue(UserAuthenticationState.MINOR_DEACTIVATED);
            executionFinished();
        }
    }

    private void executionFinished() {
        this.refreshGuestStateInProgress = false;
    }

    public LiveData<UserAuthenticationState> getGuestStateLiveData() {
        return this.guestStateLiveData;
    }
}
