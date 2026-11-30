package com.disney.wdpro.reservations_linking_ui.model;

import com.disney.wdpro.friendsservices.model.SuggestedFriend;
import java.io.Serializable;

/* JADX INFO: loaded from: classes26.dex */
public class a implements Serializable, com.disney.wdpro.commons.adapter.g {
    private static final long serialVersionUID = 1;
    private final SuggestedFriend mSuggestedFriend;

    public a(SuggestedFriend suggestedFriend) {
        this.mSuggestedFriend = suggestedFriend;
    }

    public SuggestedFriend a() {
        return this.mSuggestedFriend;
    }

    public int getViewType() {
        return 4;
    }
}
