package com.disney.wdpro.commercecheckout.ui.mvp.views;

import com.disney.wdpro.family_and_friends_ui.model.UIFriend;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface FriendsAndFamilyView extends BaseView {
    void friendSelected(UIFriend uIFriend);

    void showAlertDialog(String str, UIFriend uIFriend);
}
