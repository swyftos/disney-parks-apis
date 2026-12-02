package com.disney.cruise.disneycruise.feature.linkreservation;

import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
