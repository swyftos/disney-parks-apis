package com.disney.cruise.disneycruise.feature.linkreservation;

import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LinkYourReservationFragment_MembersInjector implements MembersInjector<LinkYourReservationFragment> {
    public static void injectLinkYourReservationFragmentViewModelFactory(LinkYourReservationFragment instance, DclViewModelFactory<LinkYourReservationFragmentViewModel> linkYourReservationFragmentViewModelFactory) {
        instance.linkYourReservationFragmentViewModelFactory = linkYourReservationFragmentViewModelFactory;
    }

    public static void injectActivityViewModelFactory(LinkYourReservationFragment instance, OnBoardFoundationActivityViewModelFactory activityViewModelFactory) {
        instance.activityViewModelFactory = activityViewModelFactory;
    }

    public static void injectAuthenticationStatusViewModelFactory(LinkYourReservationFragment instance, AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory) {
        instance.authenticationStatusViewModelFactory = authenticationStatusViewModelFactory;
    }
}
