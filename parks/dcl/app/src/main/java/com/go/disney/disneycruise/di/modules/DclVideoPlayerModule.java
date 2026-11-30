package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.couchbase.lite.CouchbaseLite;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dash.dao.CBDashboardDao;
import com.disney.wdpro.dash.dao.CBExperienceDAO;
import com.disney.wdpro.dash.dao.CBFinderConfigDAO;
import com.disney.wdpro.dash.dao.CBGlueTextDAO;
import com.disney.wdpro.facility.repository.DashboardRepository;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import com.disney.wdpro.support.video.VideoPlayerDelegate;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.cb.DclCouchBaseChannel;
import com.go.disney.disneycruise.di.video.EmptyCrashHelper;
import com.go.disney.disneycruise.video.DclVideoPlayerDelegate;
import com.go.disney.disneycruise.video.VideoPlayerAnalytics;
import com.google.common.collect.Lists;
import dagger.Module;
import dagger.Provides;
import java.util.ArrayList;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DclVideoPlayerModule.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0019J\u001d\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eJ\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020\u0007H\u0007J\b\u0010#\u001a\u00020\tH\u0007J\b\u0010$\u001a\u00020!H\u0007J\b\u0010%\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/di/modules/DclVideoPlayerModule;", "", "videoPlayerAnalytics", "Lcom/go/disney/disneycruise/video/VideoPlayerAnalytics;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "context", "Landroid/content/Context;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "<init>", "(Lcom/go/disney/disneycruise/video/VideoPlayerAnalytics;Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;Landroid/content/Context;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "providesVideoPlayerDelegate", "Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "providesVideoPlayerDelegate$dcl_commons_release", "provideExperienceRepository", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "database", "Lcom/disney/wdpro/dash/couchbase/Database;", "provideExperienceRepository$dcl_commons_release", "provideFinderConfigurationRepository", "Lcom/disney/wdpro/facility/repository/FinderConfigurationRepository;", "provideFinderConfigurationRepository$dcl_commons_release", "provideGlueTextRepository", "Lcom/disney/wdpro/facility/repository/GlueTextRepository;", "provideGlueTextRepository$dcl_commons_release", "provideDashboardRepository", "Lcom/disney/wdpro/facility/repository/DashboardRepository;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "provideDashboardRepository$dcl_commons_release", "provideFinderDB", "emptyCrashHelper", "Lcom/go/disney/disneycruise/di/video/EmptyCrashHelper;", "provideContext", "provideParkAppConfiguration", "provideEmptyCrashHelper", "provideCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "provideSecretConfig", "Lcom/disney/wdpro/commons/settings/SecretConfig;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class DclVideoPlayerModule {
    private final BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private final Context context;
    private final ParkAppConfiguration parkAppConfiguration;
    private final VideoPlayerAnalytics videoPlayerAnalytics;

    public DclVideoPlayerModule(VideoPlayerAnalytics videoPlayerAnalytics, BrazeNewRelicAnalytics brazeNewRelicAnalytics, Context context, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(videoPlayerAnalytics, "videoPlayerAnalytics");
        Intrinsics.checkNotNullParameter(brazeNewRelicAnalytics, "brazeNewRelicAnalytics");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        this.videoPlayerAnalytics = videoPlayerAnalytics;
        this.brazeNewRelicAnalytics = brazeNewRelicAnalytics;
        this.context = context;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    @Provides
    @Singleton
    public final VideoPlayerDelegate providesVideoPlayerDelegate$dcl_commons_release() {
        return new DclVideoPlayerDelegate(this.videoPlayerAnalytics, this.brazeNewRelicAnalytics);
    }

    @Provides
    @Singleton
    public final ExperienceRepository provideExperienceRepository$dcl_commons_release(Database database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new CBExperienceDAO(database, new CouchBaseChannel() { // from class: com.go.disney.disneycruise.di.modules.DclVideoPlayerModule$provideExperienceRepository$1
            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public boolean isMultiLanguage() {
                return false;
            }

            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public String getCompleteName() {
                return "EXPERIENCE";
            }
        });
    }

    @Provides
    @Singleton
    public final FinderConfigurationRepository provideFinderConfigurationRepository$dcl_commons_release(Database database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new CBFinderConfigDAO(database, new CouchBaseChannel() { // from class: com.go.disney.disneycruise.di.modules.DclVideoPlayerModule$provideFinderConfigurationRepository$1
            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public boolean isMultiLanguage() {
                return false;
            }

            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public String getCompleteName() {
                return "EXPERIENCE";
            }
        });
    }

    @Provides
    @Singleton
    public final GlueTextRepository provideGlueTextRepository$dcl_commons_release(Database database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new CBGlueTextDAO(database, new CouchBaseChannel() { // from class: com.go.disney.disneycruise.di.modules.DclVideoPlayerModule$provideGlueTextRepository$1
            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public boolean isMultiLanguage() {
                return false;
            }

            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public String getCompleteName() {
                return "GLUETEXT";
            }
        });
    }

    @Provides
    @Singleton
    public final DashboardRepository provideDashboardRepository$dcl_commons_release(Database database, AppVersionUtils appVersionUtils) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return new CBDashboardDao(database, new CouchBaseChannel() { // from class: com.go.disney.disneycruise.di.modules.DclVideoPlayerModule$provideDashboardRepository$1
            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public boolean isMultiLanguage() {
                return false;
            }

            @Override // com.disney.wdpro.dash.couchbase.CouchBaseChannel
            public String getCompleteName() {
                return "EXPERIENCE";
            }
        }, appVersionUtils);
    }

    @Provides
    public final Database provideFinderDB(Context context, EmptyCrashHelper emptyCrashHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(emptyCrashHelper, "emptyCrashHelper");
        CouchbaseLite.init(context);
        ArrayList arrayListNewArrayList = Lists.newArrayList(DclCouchBaseChannel.PERMISSIONS);
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
        Database databaseBuild = new Database.Builder(context, emptyCrashHelper).withDBName("finderDclDb").withChannels(arrayListNewArrayList).build();
        Intrinsics.checkNotNullExpressionValue(databaseBuild, "build(...)");
        return databaseBuild;
    }

    @Provides
    /* JADX INFO: renamed from: provideContext, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Provides
    /* JADX INFO: renamed from: provideParkAppConfiguration, reason: from getter */
    public final ParkAppConfiguration getParkAppConfiguration() {
        return this.parkAppConfiguration;
    }

    @Provides
    @Singleton
    public final EmptyCrashHelper provideEmptyCrashHelper() {
        return new EmptyCrashHelper();
    }

    @Provides
    @Named("ioDispatcher")
    public final CoroutineDispatcher provideCoroutineDispatcher() {
        return Dispatchers.getIO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Provides
    public final SecretConfig provideSecretConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SecretConfig(context, null, 2, 0 == true ? 1 : 0);
    }
}
