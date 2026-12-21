package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class EditNicknameViewModelFactory implements ViewModelProvider.Factory {
    private final ContactRepository contactRepository;
    private final MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private final NickNameManager nickNameManager;

    public EditNicknameViewModelFactory(ContactRepository contactRepository, NickNameManager nickNameManager, MyAccountMetricsAnalytics myAccountMetricsAnalytics) {
        this.contactRepository = contactRepository;
        this.nickNameManager = nickNameManager;
        this.myAccountMetricsAnalytics = myAccountMetricsAnalytics;
    }

    public EditNicknameViewModel create(Class modelClass) {
        return new EditNicknameViewModel(this.contactRepository, this.nickNameManager, this.myAccountMetricsAnalytics);
    }
}
