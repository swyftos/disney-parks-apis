package com.disney.wdpro.park.manager;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.park.model.PropertiesEvents;
import com.disney.wdpro.park.model.SplashAnimationEntry;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.FileDownloadUtils;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SplashAnimationManagerlmpl implements SplashAnimationManager {
    private static final String PATH_URL = "api/v1/shdrmw/splash-animation";
    private static final String SPLASH_ANIMATION_VIDEO_PATH = "splash_animation_video";
    private static final String SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY = "SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY";
    private Context context;
    private final OAuthApiClient httpApiClient;
    private final Settings settings;

    @Inject
    public SplashAnimationManagerlmpl(OAuthApiClient oAuthApiClient, Settings<?> settings) {
        this.httpApiClient = oAuthApiClient;
        this.settings = settings;
    }

    private static SplashAnimationEntry getVideoMessage(Context context) {
        String string = SharedPreferenceUtility.getString(context, SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY, null);
        if (string == null) {
            return null;
        }
        return (SplashAnimationEntry) new Gson().fromJson(string, SplashAnimationEntry.class);
    }

    private void getVideoResources(SplashAnimationEntry splashAnimationEntry) {
        String strRenameFileName;
        if (splashAnimationEntry == null || splashAnimationEntry.getSplashAnimationEntryProperties() == null || splashAnimationEntry.getSplashAnimationEntryProperties().getEvents() == null) {
            return;
        }
        List<PropertiesEvents> events = splashAnimationEntry.getSplashAnimationEntryProperties().getEvents();
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i) != null && events.get(i).getVideo() != null && (strRenameFileName = FileDownloadUtils.renameFileName(FileDownloadUtils.downloadResource(events.get(i).getVideo(), this.context, SPLASH_ANIMATION_VIDEO_PATH))) != null) {
                events.get(i).setVideoLocalAddress(strRenameFileName);
            }
        }
        saveVideoMessage(splashAnimationEntry);
    }

    private boolean isExpired(SplashAnimationEntry splashAnimationEntry) {
        SplashAnimationEntry videoMessage = getVideoMessage(this.context);
        if (splashAnimationEntry != null && splashAnimationEntry.getUpdateDate() != null) {
            if ((videoMessage == null || videoMessage.getUpdateDate() == null) && splashAnimationEntry.getUpdateDate() != null) {
                return true;
            }
            if (videoMessage != null && (videoMessage.getUpdateDate() != null || splashAnimationEntry.getUpdateDate() != null)) {
                return !splashAnimationEntry.getUpdateDate().equals(videoMessage.getUpdateDate());
            }
        }
        return false;
    }

    private void saveVideoMessage(SplashAnimationEntry splashAnimationEntry) {
        if (splashAnimationEntry == null || splashAnimationEntry.getSplashAnimationEntryProperties() == null || splashAnimationEntry.getSplashAnimationEntryProperties().getEvents() == null || splashAnimationEntry.getSplashAnimationEntryProperties().getEvents().size() == 0) {
            return;
        }
        SharedPreferenceUtility.putString(this.context, SPLASH_ANIMATION_VIDEO_SHARED_PREFERENCE_KEY, new Gson().toJson(splashAnimationEntry));
    }

    @Override // com.disney.wdpro.park.manager.SplashAnimationManager
    public SplashAnimationManager.SplashAnimationEvent fetchSplashAnimationResources(Context context) {
        this.context = context;
        SplashAnimationManager.SplashAnimationEvent splashAnimationEvent = new SplashAnimationManager.SplashAnimationEvent();
        try {
            SplashAnimationEntry splashAnimationEntry = (SplashAnimationEntry) this.httpApiClient.get(this.settings.getEnvironment().getACPBaseUrl(), SplashAnimationEntry.class).withPublicAuthentication().appendEncodedPath(PATH_URL).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
            if (!isExpired(splashAnimationEntry)) {
                return splashAnimationEvent;
            }
            getVideoResources(splashAnimationEntry);
            return splashAnimationEvent;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            return splashAnimationEvent;
        }
    }
}
