package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.vo.Resource;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionPinsViewModel extends ViewModel {
    private final ContactRepository contactRepository;
    private final MutableLiveData<ChatContact> deactivateMinorInputLiveData;
    private final LiveData<Resource<Object>> deactivateMinorLiveData;
    private final MutableLiveData<ChatContact> newPinInputLiveData;
    private final LiveData<Resource<Object>> newPinLiveData;
    private final LiveData<List<ChatContact>> stateroomMinorsLiveData;

    PermissionPinsViewModel(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
        this.stateroomMinorsLiveData = contactRepository.getStateroomMinors();
        MutableLiveData<ChatContact> mutableLiveData = new MutableLiveData<>();
        this.newPinInputLiveData = mutableLiveData;
        this.newPinLiveData = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.PermissionPinsViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$0((ChatContact) obj);
            }
        });
        MutableLiveData<ChatContact> mutableLiveData2 = new MutableLiveData<>();
        this.deactivateMinorInputLiveData = mutableLiveData2;
        this.deactivateMinorLiveData = Transformations.switchMap(mutableLiveData2, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.PermissionPinsViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$1((ChatContact) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$0(ChatContact chatContact) {
        if (chatContact != null) {
            return this.contactRepository.requestNewGuestPin(chatContact.getContactId(), chatContact.getGuestId());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$1(ChatContact chatContact) {
        if (chatContact != null) {
            return this.contactRepository.deactivateGuest(chatContact.getContactId(), chatContact.getGuestId());
        }
        return null;
    }

    public void requestNewGuestPin(final ChatContact chatContact) {
        if (AccountStatus.DEACTIVATED.equals(chatContact.getStatusAsAccountStatus())) {
            this.newPinInputLiveData.setValue(chatContact);
        }
    }

    public void deactivateMinor(final ChatContact chatContact) {
        this.deactivateMinorInputLiveData.setValue(chatContact);
    }

    public LiveData<List<ChatContact>> getStateroomMinorsLiveData() {
        return this.stateroomMinorsLiveData;
    }

    public LiveData<Resource<Object>> getNewPinLiveData() {
        return this.newPinLiveData;
    }

    public LiveData<Resource<Object>> getDeactivateMinorLiveData() {
        return this.deactivateMinorLiveData;
    }
}
