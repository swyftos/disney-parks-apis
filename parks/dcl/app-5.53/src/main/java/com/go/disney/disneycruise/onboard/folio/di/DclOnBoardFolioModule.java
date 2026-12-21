package com.go.disney.disneycruise.onboard.folio.di;

import android.content.Context;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.folio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import com.go.disney.disneycruise.util.encrypt.EncryptedDatabase;
import com.go.disney.disneycruise.util.encrypt.EncryptedRoomDatabaseBuilder;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DclOnBoardFolioModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\rH\u0007¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/di/DclOnBoardFolioModule;", "", "<init>", "()V", "provideFolioAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "provideFolioMetricsAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/analytics/FolioMetricsAnalytics;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "provideOnboardFolioDataBase", "Lcom/go/disney/disneycruise/onboard/folio/data/local/OnboardFolioDataBase;", "context", "Landroid/content/Context;", "provideFolioConfigDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioConfigDao;", "onboardFolioDataBase", "provideFolioContentDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioContentDao;", "provideFolioOrderDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioOrderDao;", "provideFolioHomeScreenOrderDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenOrderDao;", "provideFolioPersonDetailDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPersonDetailDao;", "provideFolioDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioDao;", "provideFolioHomeScreenDataDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenDataDao;", "provideFolioPaymentListDao", "Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPaymentListDao;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class DclOnBoardFolioModule {
    @DclOnBoardFolioScope
    @Provides
    public final FolioAnalytics provideFolioAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        return new FolioAnalytics(dclOnBoardAnalyticsHelper);
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioMetricsAnalytics provideFolioMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        return new FolioMetricsAnalytics(appMetricsHelper);
    }

    @DclOnBoardFolioScope
    @Provides
    public final OnboardFolioDataBase provideOnboardFolioDataBase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (OnboardFolioDataBase) EncryptedRoomDatabaseBuilder.build$default(context, OnboardFolioDataBase.DATABASE_NAME, EncryptedDatabase.OnBoardFolioDatabase.INSTANCE, Reflection.getOrCreateKotlinClass(OnboardFolioDataBase.class), false, null, 48, null);
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioConfigDao provideFolioConfigDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioConfigDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioContentDao provideFolioContentDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioContentDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioOrderDao provideFolioOrderDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioOrderDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioHomeScreenOrderDao provideFolioHomeScreenOrderDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioHomeScreenOrderDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioPersonDetailDao provideFolioPersonDetailDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioPersonDetailDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioDao provideFolioDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioHomeScreenDataDao provideFolioHomeScreenDataDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioHomeScreenDataDao();
    }

    @DclOnBoardFolioScope
    @Provides
    public final FolioPaymentListDao provideFolioPaymentListDao(OnboardFolioDataBase onboardFolioDataBase) {
        Intrinsics.checkNotNullParameter(onboardFolioDataBase, "onboardFolioDataBase");
        return onboardFolioDataBase.folioPaymentListDao();
    }
}
