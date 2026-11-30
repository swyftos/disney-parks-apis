package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCheckInModule_ProvideGuestCheckInDetailsBuilderFactory implements e<GuestCheckInDetails.Builder> {
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideGuestCheckInDetailsBuilderFactory(ResortCheckInModule resortCheckInModule) {
        this.module = resortCheckInModule;
    }

    public static ResortCheckInModule_ProvideGuestCheckInDetailsBuilderFactory create(ResortCheckInModule resortCheckInModule) {
        return new ResortCheckInModule_ProvideGuestCheckInDetailsBuilderFactory(resortCheckInModule);
    }

    public static GuestCheckInDetails.Builder provideGuestCheckInDetailsBuilder(ResortCheckInModule resortCheckInModule) {
        return (GuestCheckInDetails.Builder) i.e(resortCheckInModule.provideGuestCheckInDetailsBuilder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestCheckInDetails.Builder m14get() {
        return provideGuestCheckInDetailsBuilder(this.module);
    }
}
