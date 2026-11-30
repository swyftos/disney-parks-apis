package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import jm0.i;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendsUIModule_ProvideFnfEmbedCompletionHandlerFactory implements jm0.e<FnfEmbedCompletionHandler> {
    private final FriendsUIModule module;

    private FriendsUIModule_ProvideFnfEmbedCompletionHandlerFactory(FriendsUIModule friendsUIModule) {
        this.module = friendsUIModule;
    }

    public static FriendsUIModule_ProvideFnfEmbedCompletionHandlerFactory create(FriendsUIModule friendsUIModule) {
        return new FriendsUIModule_ProvideFnfEmbedCompletionHandlerFactory(friendsUIModule);
    }

    public static FnfEmbedCompletionHandler provideFnfEmbedCompletionHandler(FriendsUIModule friendsUIModule) {
        return (FnfEmbedCompletionHandler) i.e(friendsUIModule.provideFnfEmbedCompletionHandler());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FnfEmbedCompletionHandler m102get() {
        return provideFnfEmbedCompletionHandler(this.module);
    }
}
