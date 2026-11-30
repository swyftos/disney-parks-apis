package com.go.disney.disneycruise.onboard.content.di;

import android.app.Application;
import android.content.Intent;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDatabase;
import com.go.disney.disneycruise.onboard.content.utils.PortImageDownloader;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;

/* JADX INFO: loaded from: classes5.dex */
@Module
public class DclOnBoardContentModule {
    public static final String ABOUT_THIS_APP_NAMED = "AboutThisAppIntent";
    private final Intent aboutThisAppIntent;

    public DclOnBoardContentModule(Intent aboutThisAppIntent) {
        this.aboutThisAppIntent = aboutThisAppIntent;
    }

    @Provides
    @Named(ABOUT_THIS_APP_NAMED)
    public Intent provideAboutThisAppFragment() {
        return this.aboutThisAppIntent;
    }

    @Provides
    @DclOnBoardContentScope
    ContentDatabase provideContentDatabase(Application application) {
        return ContentDatabase.newInstance(application);
    }

    @Provides
    @DclOnBoardContentScope
    FutureCruiseContentDatabase provideFutureCruiseContentDatabase(Application application) {
        return FutureCruiseContentDatabase.newInstance(application);
    }

    @Provides
    @DclOnBoardContentScope
    PortImageDownloader providePortImageDownloader(Application application) {
        return new PortImageDownloader(application.getApplicationContext());
    }
}
