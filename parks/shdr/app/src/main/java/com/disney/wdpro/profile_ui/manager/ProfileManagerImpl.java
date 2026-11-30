package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.commons.push.JPushConstant;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.ValidatePushRequestBody;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ProfileManagerImpl implements ProfileManager {
    private final Context context;
    private final UserApiClient userApiClient;

    @Inject
    public ProfileManagerImpl(Context context, UserApiClient userApiClient) {
        this.userApiClient = userApiClient;
        this.context = context;
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public void bindDeviceWithProfile(String str, String str2, String str3, String str4, String str5) {
        String string = this.context.getSharedPreferences(MapController.DEFAULT_LAYER_TAG, 0).getString(JPushConstant.REG_ID, "");
        String string2 = this.context.getSharedPreferences(MapController.DEFAULT_LAYER_TAG, 0).getString(JPushConstant.DEVICE_ID, "");
        String string3 = this.context.getSharedPreferences(MapController.DEFAULT_LAYER_TAG, 0).getString(JPushConstant.LOCALE, "");
        this.userApiClient.bindDeviceWithProfile(new ValidatePushRequestBody(str, string, str2, "Android", string2, str3), str, str2, str3, str4, str5, string3);
    }

    @Override // com.disney.wdpro.profile_ui.manager.ProfileManager
    public ProfileManager.UserBaseInfoEvent getUserBaseInfo() {
        ProfileManager.UserBaseInfoEvent userBaseInfoEvent = new ProfileManager.UserBaseInfoEvent();
        try {
            userBaseInfoEvent.setResult(this.userApiClient.getUserBaseInfo().getData());
            userBaseInfoEvent.setResult(true);
            return userBaseInfoEvent;
        } catch (Exception e) {
            userBaseInfoEvent.setException(e);
            return userBaseInfoEvent;
        }
    }
}
