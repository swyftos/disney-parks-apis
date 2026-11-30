package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;

/* JADX INFO: loaded from: classes3.dex */
public class EditNicknameViewModelFactory implements ViewModelProvider.Factory {
    private final ContactRepository contactRepository;
    private final MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private final NickNameManager nickNameManager;

    public EditNicknameViewModelFactory(ContactRepository contactRepository, NickNameManager nickNameManager, MyAccountMetricsAnalytics myAccountMetricsAnalytics) {
        this.contactRepository = contactRepository;
        this.nickNameManager = nickNameManager;
        this.myAccountMetricsAnalytics = myAccountMetricsAnalytics;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public EditNicknameViewModel create(Class modelClass) {
        return new EditNicknameViewModel(this.contactRepository, this.nickNameManager, this.myAccountMetricsAnalytics);
    }
}
