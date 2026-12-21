package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.mvp.BaseView;
import kotlin.Metadata;

/* JADX INFO: compiled from: AvatarSelectorView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/AvatarSelectorView;", "Lcom/disney/wdpro/profile_ui/mvp/BaseView;", "close", "", "renderError", "setUiAvatarValue", "avatar", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "showAllAvatars", "event", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchAllAvatarsEvent;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface AvatarSelectorView extends BaseView {
    void close();

    void renderError();

    void setUiAvatarValue(UiAvatar avatar);

    void showAllAvatars(ProfileManager.FetchAllAvatarsEvent event);
}
