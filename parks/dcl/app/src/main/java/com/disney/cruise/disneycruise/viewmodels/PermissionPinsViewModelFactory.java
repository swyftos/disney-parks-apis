package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
