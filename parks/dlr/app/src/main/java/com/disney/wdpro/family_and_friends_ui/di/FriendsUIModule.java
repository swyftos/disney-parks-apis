package com.disney.wdpro.family_and_friends_ui.di;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedCompletionHandlerImpl;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedFlowCompletionCoordinator;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManagerImpl;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManagerImpl;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinStackActivity;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.AvatarApiClientImpl;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClientImpl;
import com.disney.wdpro.friendsservices.business.ResetPinApiClient;
import com.disney.wdpro.friendsservices.business.ResetPinApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProviders;
import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvidersMapKey;
import com.disney.wdpro.profile_ui.ui.ResetPinNavigationEntry;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J(\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0007J\b\u0010%\u001a\u00020&H\u0007¨\u0006'"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/di/FriendsUIModule;", "", "<init>", "()V", "provideAvatarApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "impl", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClientImpl;", "provideFriendApiClient", "Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "Lcom/disney/wdpro/friendsservices/business/FriendApiClientImpl;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "provideFriendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManager;", "friendManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/FriendManagerImpl;", "provideResetPinApiClient", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClient;", "resetPinApiClient", "Lcom/disney/wdpro/friendsservices/business/ResetPinApiClientImpl;", "provideResetPinManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "resetPinManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManagerImpl;", "provideResetPinNavigationEntry", "Lcom/disney/wdpro/profile_ui/ui/ResetPinNavigationEntry;", "context", "Landroid/content/Context;", "provideProfileDeepLinks", "Lcom/disney/wdpro/profile_ui/di/ProfileDeepLinkNavigationProvider;", "guestConnectionMethodsFlutterRouting", "Lcom/disney/wdpro/family_and_friends_ui/util/GuestConnectionMethodsFlutterRouting;", "flutterIntentProvider", "Lcom/disney/wdpro/family_and_friends_ui/flutter/FnfEmbedIntentProvider;", "provideFnfEmbedCompletionHandler", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedCompletionHandler;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendsUIModule {
    @Singleton
    @NotNull
    public final AvatarApiClient provideAvatarApiClient(@NotNull ProxyFactory proxyFactory, @NotNull AvatarApiClientImpl impl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNull(objCreateProxy, "null cannot be cast to non-null type com.disney.wdpro.friendsservices.business.AvatarApiClient");
        return (AvatarApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final FnfEmbedCompletionHandler provideFnfEmbedCompletionHandler() {
        FnfEmbedCompletionHandlerImpl fnfEmbedCompletionHandlerImpl = new FnfEmbedCompletionHandlerImpl();
        FnfEmbedFlowCompletionCoordinator.INSTANCE.setCompletionHandler(fnfEmbedCompletionHandlerImpl);
        return fnfEmbedCompletionHandlerImpl;
    }

    @Singleton
    @NotNull
    public final FriendApiClient provideFriendApiClient(@NotNull ProxyFactory proxyFactory, @NotNull FriendApiClientImpl impl, @NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        impl.setQrCodeLive(profileConfiguration.getQrCodeLinkingConfig().isQRCodeLinkingEnabled());
        Object objCreateProxy = proxyFactory.createProxy(impl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (FriendApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final FriendManager provideFriendManager(@NotNull ProxyFactory proxyFactory, @NotNull FriendManagerImpl friendManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(friendManager, "friendManager");
        Object objCreateProxy = proxyFactory.createProxy(friendManager);
        Intrinsics.checkNotNull(objCreateProxy, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.manager.FriendManager");
        return (FriendManager) objCreateProxy;
    }

    @ProfileDeepLinkNavigationProviders
    @NotNull
    @Singleton
    @ProfileDeepLinkNavigationProvidersMapKey(FriendsDeepLinkNavigationProvider.class)
    public final ProfileDeepLinkNavigationProvider provideProfileDeepLinks(@NotNull Context context, @NotNull ProfileConfiguration profileConfiguration, @NotNull GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting, @NotNull FnfEmbedIntentProvider flutterIntentProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(guestConnectionMethodsFlutterRouting, "guestConnectionMethodsFlutterRouting");
        Intrinsics.checkNotNullParameter(flutterIntentProvider, "flutterIntentProvider");
        return new FriendsDeepLinkNavigationProvider(context, profileConfiguration, guestConnectionMethodsFlutterRouting, flutterIntentProvider);
    }

    @Singleton
    @NotNull
    public final ResetPinApiClient provideResetPinApiClient(@NotNull ProxyFactory proxyFactory, @NotNull ResetPinApiClientImpl resetPinApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resetPinApiClient, "resetPinApiClient");
        Object objCreateProxy = proxyFactory.createProxy(resetPinApiClient);
        Intrinsics.checkNotNull(objCreateProxy, "null cannot be cast to non-null type com.disney.wdpro.friendsservices.business.ResetPinApiClient");
        return (ResetPinApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ResetPinManager provideResetPinManager(@NotNull ProxyFactory proxyFactory, @NotNull ResetPinManagerImpl resetPinManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(resetPinManager, "resetPinManager");
        Object objCreateProxy = proxyFactory.createProxy(resetPinManager);
        Intrinsics.checkNotNull(objCreateProxy, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager");
        return (ResetPinManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final ResetPinNavigationEntry provideResetPinNavigationEntry(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ResetPinNavigationEntry() { // from class: com.disney.wdpro.family_and_friends_ui.di.FriendsUIModule.provideResetPinNavigationEntry.1
            public IntentNavigationEntry getNavigationEntry() {
                return new IntentNavigationEntry.b(ResetPinStackActivity.INSTANCE.newInstance(context)).m();
            }
        };
    }
}
