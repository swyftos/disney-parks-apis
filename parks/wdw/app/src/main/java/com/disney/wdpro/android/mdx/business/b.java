package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: classes32.dex */
public interface b {

    public static class a extends ResponseEvent<Avatar> {
    }

    @UIEvent
    a a(String str, Avatar.AvatarMedia avatarMedia);
}
