package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di;

import android.app.Application;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestOptions;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes5.dex */
@Module
public class DclOnBoardDisneyPortMapModule {
    @Provides
    @DclOnBoardDisneyPortMapScope
    RequestManager provideGlideRequestManager(Application application, GtmConfig gtmConfig) {
        return Glide.with(application).setDefaultRequestOptions(new RequestOptions().timeout((int) gtmConfig.getHttpRequestConnectionTimeout()).override(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
}
