package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import com.disney.wdpro.profile_ui.avatar_selector.presentation.presenter.AvatarSelectorPresenter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class AvatarSelectorFragment_MembersInjector implements MembersInjector<AvatarSelectorFragment> {
    public static void injectPresenter(AvatarSelectorFragment avatarSelectorFragment, AvatarSelectorPresenter avatarSelectorPresenter) {
        avatarSelectorFragment.presenter = avatarSelectorPresenter;
    }
}
