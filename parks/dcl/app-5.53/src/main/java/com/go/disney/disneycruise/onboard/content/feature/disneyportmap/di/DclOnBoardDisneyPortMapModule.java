package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.di;

import android.app.Application;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestOptions;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardDisneyPortMapModule {
    @Provides
    @DclOnBoardDisneyPortMapScope
    RequestManager provideGlideRequestManager(Application application, GtmConfig gtmConfig) {
        return Glide.with(application).setDefaultRequestOptions(new RequestOptions().timeout((int) gtmConfig.getHttpRequestConnectionTimeout()).override(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
}
