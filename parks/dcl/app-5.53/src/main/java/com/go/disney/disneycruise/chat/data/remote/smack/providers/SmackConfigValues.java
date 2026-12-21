package com.go.disney.disneycruise.chat.data.remote.smack.providers;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.GtmConfig;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SmackConfigValues {
    private final GtmConfig gtmConfig;
    private final GuestData guestData;
    private final SharedPreferences prefs;
    private final RemoteConfig remoteConfig;
    private String versionName;

    @Inject
    public SmackConfigValues(@Named("SmackConfigValuesSharedPreferences") SharedPreferences prefs, @Named("SMACK_CONFIG_VERSION_NAME") String versionName, GtmConfig gtmConfig, RemoteConfig remoteConfig, GuestData guestData) {
        this.prefs = prefs;
        this.gtmConfig = gtmConfig;
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
        this.versionName = versionName;
    }

    @SuppressLint({"ApplySharedPref"})
    public String getAppInstanceId() {
        String string = this.prefs.getString("appInstanceId", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString("appInstanceId", string2);
        editorEdit.commit();
        return string2;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public String getDomain() {
        return this.gtmConfig.getChatUserDomain();
    }

    public String getGroupChatDomain() {
        return this.gtmConfig.getChatGroupDomain();
    }

    public String getHost() {
        return this.gtmConfig.getOpenfireChatDomain();
    }

    public Integer getPort() {
        return Integer.valueOf((int) this.gtmConfig.getOpenfireChatPort());
    }

    public String getResource() {
        return getAppInstanceId().toUpperCase(Locale.US) + "-Android-" + getVersionName();
    }

    public String getChatNumber() {
        return String.valueOf(this.guestData.getChatNumber());
    }

    public String getUserJid() {
        return this.guestData.getJid();
    }

    public String getUserLocalpart() {
        return String.valueOf(this.guestData.getChatNumber());
    }

    public String getUserGroupChatNickname() {
        return this.guestData.getJid();
    }

    public Integer getConnectTimeOut() {
        return 20000;
    }

    public Integer getReplyTimeOut() {
        return Integer.valueOf(Constants.IMAGE_DURATION);
    }

    public Long getFixedReconnectionDelay() {
        return Long.valueOf(this.remoteConfig.getOpenfireRetryDelay());
    }

    public Integer getPingInterval() {
        return 30;
    }

    public boolean useServerTimestamp() {
        return this.remoteConfig.isChatServerTimeEnabled();
    }
}
