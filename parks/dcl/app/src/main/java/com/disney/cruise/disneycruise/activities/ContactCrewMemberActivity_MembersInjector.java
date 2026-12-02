package com.disney.cruise.disneycruise.activities;

import com.disney.cruise.disneycruise.viewmodels.ContactCrewMemberViewModel;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ContactCrewMemberActivity_MembersInjector implements MembersInjector<ContactCrewMemberActivity> {
    public static void injectViewModelFactory(ContactCrewMemberActivity instance, DclViewModelFactory<ContactCrewMemberViewModel> viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
