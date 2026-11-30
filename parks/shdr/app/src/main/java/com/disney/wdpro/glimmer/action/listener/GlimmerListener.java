package com.disney.wdpro.glimmer.action.listener;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.glimmer.action.model.GlimmerTrackingModel;
import com.disney.wdpro.glimmer.action.model.OpenUploadMemoryAuthModel;
import com.disney.wdpro.glimmer.action.model.ShareGlimmerDataModel;
import com.disney.wdpro.mstemplate.bean.Template;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface GlimmerListener {
    void accessTokenCallback(String str);

    void appLanguageCallback();

    void backToLandingPage();

    void changeGYROStatus(Boolean bool);

    void cocosEngineCompleted();

    void fetchDownloadDir();

    void fetchNotificationStatus();

    FragmentActivity getGlimmerActivity();

    void launchActivity(Intent intent);

    void logout();

    void nativeBaseInfo();

    void navigateToLoginPageWithBusinessCode(String str, boolean z);

    void navigateToSystemAlbum(int i);

    void navigateToVideoTemplate(Template template);

    void onGlimmerTracking(GlimmerTrackingModel glimmerTrackingModel);

    void openUploadMemoryAuthDialog(OpenUploadMemoryAuthModel openUploadMemoryAuthModel);

    void playVideo(String str, boolean z);

    void prepareShareActivities(ShareGlimmerDataModel shareGlimmerDataModel);

    void removeLandingPage();

    void transferStorageData(String str);

    void transferStorageDataAndRemove(String str);
}
