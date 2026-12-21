package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionPinsViewModelFactory implements ViewModelProvider.Factory {
    private final ContactRepository contactRepository;

    public PermissionPinsViewModelFactory(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(PermissionPinsViewModel.class)) {
            return new PermissionPinsViewModel(this.contactRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
