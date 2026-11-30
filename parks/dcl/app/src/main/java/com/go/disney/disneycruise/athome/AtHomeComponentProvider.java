package com.go.disney.disneycruise.athome;

import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;

/* JADX INFO: loaded from: classes5.dex */
public interface AtHomeComponentProvider extends CommonsComponentProvider, ProfileUIComponentProvider {
    AtHomeComponent getAtHomeComponent();

    @Override // com.disney.wdpro.commons.di.CommonsComponentProvider
    /* synthetic */ CommonsComponent getCommonsComponent();

    /* synthetic */ ProfileComponent getProfileUiComponent();
}
