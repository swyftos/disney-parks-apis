package com.go.disney.disneycruise.athome;

import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface AtHomeComponentProvider extends CommonsComponentProvider, ProfileUIComponentProvider {
    AtHomeComponent getAtHomeComponent();

    /* synthetic */ CommonsComponent getCommonsComponent();

    /* synthetic */ ProfileComponent getProfileUiComponent();
}
