package com.disney.wdpro.family_and_friends_ui.di;

import android.content.Context;
import com.disney.wdpro.profile_ui.ui.ResetPinNavigationEntry;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendsUIModule_ProvideResetPinNavigationEntryFactory implements jm0.e<ResetPinNavigationEntry> {
    private final j<Context> contextProvider;
    private final FriendsUIModule module;

    private FriendsUIModule_ProvideResetPinNavigationEntryFactory(FriendsUIModule friendsUIModule, j<Context> jVar) {
        this.module = friendsUIModule;
        this.contextProvider = jVar;
    }

    public static FriendsUIModule_ProvideResetPinNavigationEntryFactory create(FriendsUIModule friendsUIModule, j<Context> jVar) {
        return new FriendsUIModule_ProvideResetPinNavigationEntryFactory(friendsUIModule, jVar);
    }

    public static ResetPinNavigationEntry provideResetPinNavigationEntry(FriendsUIModule friendsUIModule, Context context) {
        return (ResetPinNavigationEntry) i.e(friendsUIModule.provideResetPinNavigationEntry(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResetPinNavigationEntry m108get() {
        return provideResetPinNavigationEntry(this.module, (Context) this.contextProvider.get());
    }
}
