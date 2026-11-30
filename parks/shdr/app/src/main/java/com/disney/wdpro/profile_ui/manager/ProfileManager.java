package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.UserBaseInfoResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface ProfileManager {

    public static class UserBaseInfoEvent extends ResponseEvent<UserBaseInfoResponse.UserBaseInfoData> {
    }

    @UIEvent
    void bindDeviceWithProfile(String str, String str2, String str3, String str4, String str5);

    @UIEvent
    UserBaseInfoEvent getUserBaseInfo();
}
