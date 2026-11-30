package com.disney.wdpro.family_and_friends_ui.di;

import android.content.Context;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendsUIModule_ProvideProfileDeepLinksFactory implements tk0.e<ProfileDeepLinkNavigationProvider> {
    private final j<Context> contextProvider;
    private final j<FnfEmbedIntentProvider> flutterIntentProvider;
    private final j<GuestConnectionMethodsFlutterRouting> guestConnectionMethodsFlutterRoutingProvider;
    private final FriendsUIModule module;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private FriendsUIModule_ProvideProfileDeepLinksFactory(FriendsUIModule friendsUIModule, j<Context> jVar, j<ProfileConfiguration> jVar2, j<GuestConnectionMethodsFlutterRouting> jVar3, j<FnfEmbedIntentProvider> jVar4) {
        this.module = friendsUIModule;
        this.contextProvider = jVar;
        this.profileConfigurationProvider = jVar2;
        this.guestConnectionMethodsFlutterRoutingProvider = jVar3;
        this.flutterIntentProvider = jVar4;
    }

    public static FriendsUIModule_ProvideProfileDeepLinksFactory create(FriendsUIModule friendsUIModule, j<Context> jVar, j<ProfileConfiguration> jVar2, j<GuestConnectionMethodsFlutterRouting> jVar3, j<FnfEmbedIntentProvider> jVar4) {
        return new FriendsUIModule_ProvideProfileDeepLinksFactory(friendsUIModule, jVar, jVar2, jVar3, jVar4);
    }

    public static ProfileDeepLinkNavigationProvider provideProfileDeepLinks(FriendsUIModule friendsUIModule, Context context, ProfileConfiguration profileConfiguration, GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting, FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        return (ProfileDeepLinkNavigationProvider) i.e(friendsUIModule.provideProfileDeepLinks(context, profileConfiguration, guestConnectionMethodsFlutterRouting, fnfEmbedIntentProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileDeepLinkNavigationProvider m106get() {
        return provideProfileDeepLinks(this.module, (Context) this.contextProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get(), (GuestConnectionMethodsFlutterRouting) this.guestConnectionMethodsFlutterRoutingProvider.get(), (FnfEmbedIntentProvider) this.flutterIntentProvider.get());
    }
}
