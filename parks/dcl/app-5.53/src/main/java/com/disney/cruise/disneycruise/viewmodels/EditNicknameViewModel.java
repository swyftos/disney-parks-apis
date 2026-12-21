package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EditNicknameViewModel extends ViewModel {
    private final ContactRepository contactRepository;
    private final MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private final NickNameManager nickNameManager;
    private final MediatorLiveData<Resource<Void>> updateNicknameMediatorLiveData = new MediatorLiveData<>();
    private LiveData<Resource<Void>> updateNicknameResourceLiveData;

    public EditNicknameViewModel(ContactRepository contactRepository, NickNameManager nickNameManager, MyAccountMetricsAnalytics myAccountMetricsAnalytics) {
        this.contactRepository = contactRepository;
        this.nickNameManager = nickNameManager;
        this.myAccountMetricsAnalytics = myAccountMetricsAnalytics;
    }

    public void updateNickname(final String nickname) {
        this.updateNicknameMediatorLiveData.removeSource(this.updateNicknameResourceLiveData);
        LiveData<Resource<Void>> liveDataUpdateNickname = this.contactRepository.updateNickname(nickname);
        this.updateNicknameResourceLiveData = liveDataUpdateNickname;
        this.updateNicknameMediatorLiveData.addSource(liveDataUpdateNickname, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.EditNicknameViewModel$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.lambda$updateNickname$0(nickname, (Resource) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateNickname$0(String str, Resource resource) {
        if (resource != null && Status.SUCCESS.equals(resource.status)) {
            sendNicknameToOpenFire(str);
        }
        this.updateNicknameMediatorLiveData.setValue(resource);
    }

    private void sendNicknameToOpenFire(final String nickname) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.disney.cruise.disneycruise.viewmodels.EditNicknameViewModel$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$sendNicknameToOpenFire$1(nickname);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendNicknameToOpenFire$1(String str) {
        try {
            this.nickNameManager.sendNickMessage(str);
        } catch (Exception e) {
            this.myAccountMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
    }

    public LiveData<Resource<Void>> getUpdateNicknameStatusLiveData() {
        return this.updateNicknameMediatorLiveData;
    }
}
