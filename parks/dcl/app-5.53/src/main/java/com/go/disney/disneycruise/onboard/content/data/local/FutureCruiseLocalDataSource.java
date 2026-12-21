package com.go.disney.disneycruise.onboard.content.data.local;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseContent;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import java.util.concurrent.Executors;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseLocalDataSource {
    private FutureCruiseContentDatabase contentDatabase;
    private ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper;

    @Inject
    public FutureCruiseLocalDataSource(FutureCruiseContentDatabase contentDatabase, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        this.contentDatabase = contentDatabase;
        this.contentMetricsAnalyticsHelper = contentMetricsAnalyticsHelper;
    }

    public void getLanding(final FutureCruiseContentCallback callback) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getLanding$0(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLanding$0(FutureCruiseContentCallback futureCruiseContentCallback) {
        try {
            futureCruiseContentCallback.onSuccess(this.contentDatabase.futureCruiseContentDao().loadTemplate(FutureCruiseContentDao.COLUMN_LANDING));
        } catch (Exception e) {
            this.contentMetricsAnalyticsHelper.recordHandledException(e);
            futureCruiseContentCallback.onError();
        }
    }

    public void getHowDoesItWork(final FutureCruiseContentCallback callback) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getHowDoesItWork$1(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getHowDoesItWork$1(FutureCruiseContentCallback futureCruiseContentCallback) {
        try {
            futureCruiseContentCallback.onSuccess(this.contentDatabase.futureCruiseContentDao().loadTemplate(FutureCruiseContentDao.COLUMN_HOW_DOES_IT_WORK));
        } catch (Exception e) {
            this.contentMetricsAnalyticsHelper.recordHandledException(e);
            futureCruiseContentCallback.onError();
        }
    }

    public void getBooking(final FutureCruiseContentCallback callback) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getBooking$2(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBooking$2(FutureCruiseContentCallback futureCruiseContentCallback) {
        try {
            futureCruiseContentCallback.onSuccess(this.contentDatabase.futureCruiseContentDao().loadTemplate(FutureCruiseContentDao.COLUMN_BOOK_PLACEHOLDER));
        } catch (Exception e) {
            this.contentMetricsAnalyticsHelper.recordHandledException(e);
            futureCruiseContentCallback.onError();
        }
    }

    public void getDashboard(final FutureCruiseContentCallback callback) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getDashboard$3(callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDashboard$3(FutureCruiseContentCallback futureCruiseContentCallback) {
        try {
            futureCruiseContentCallback.onSuccess(this.contentDatabase.futureCruiseContentDao().loadTemplate(FutureCruiseContentDao.COLUMN_DASHBOARD));
        } catch (Exception e) {
            this.contentMetricsAnalyticsHelper.recordHandledException(e);
            futureCruiseContentCallback.onError();
        }
    }

    public void saveFutureCruiseContent(final FutureCruiseContent content, final FutureCruiseRefreshContentCallback callback) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseLocalDataSource$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveFutureCruiseContent$4(content, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveFutureCruiseContent$4(FutureCruiseContent futureCruiseContent, FutureCruiseRefreshContentCallback futureCruiseRefreshContentCallback) {
        try {
            this.contentDatabase.futureCruiseContentDao().update(futureCruiseContent);
            futureCruiseRefreshContentCallback.onSuccess();
        } catch (Exception e) {
            this.contentMetricsAnalyticsHelper.recordHandledException(e);
            futureCruiseRefreshContentCallback.onError();
        }
    }
}
