package com.disney.cruise.disneycruise.feature.futurecruise;

import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.feature.futurecruise.vo.AddToQueueResource;
import com.disney.cruise.disneycruise.feature.futurecruise.vo.CheckPositionInQueueResource;
import com.disney.cruise.disneycruise.feature.futurecruise.vo.RemoveFromQueueResource;
import com.disney.cruise.disneycruise.model.PositionInLine;
import com.disney.cruise.disneycruise.model.VenueOperatingHours;
import com.disney.cruise.disneycruise.restclient.MegalodonClient;
import com.disney.cruise.disneycruise.utils.VenueUtils;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.squareup.okhttp.ResponseBody;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class VacationPlanningDeskRepository {
    private static final long CACHE_DURATION_IN_QUEUE_LONG_MILLIS;
    private static final long CACHE_DURATION_IN_QUEUE_SHORT_MILLIS;
    private static final long CACHE_DURATION_NOT_IN_QUEUE_MILLIS;
    private final GuestData guestData = GuestData.getInstance();
    private final CacheControl cacheControl = new CacheControl();

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        CACHE_DURATION_NOT_IN_QUEUE_MILLIS = timeUnit.toMillis(15L);
        CACHE_DURATION_IN_QUEUE_LONG_MILLIS = timeUnit.toMillis(5L);
        CACHE_DURATION_IN_QUEUE_SHORT_MILLIS = timeUnit.toMillis(1L);
    }

    @Inject
    public VacationPlanningDeskRepository() {
    }

    public LiveData<Boolean> isDeskOpen() {
        return Transformations.switchMap(getDeskOperatingHours(), new Function1() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VacationPlanningDeskRepository.$r8$lambda$KELlplNDIFXRca0OZebVeDJQ3xI((List) obj);
            }
        });
    }

    public static /* synthetic */ LiveData $r8$lambda$KELlplNDIFXRca0OZebVeDJQ3xI(List list) {
        boolean zIsVenueWithinOperatingHours = VenueUtils.isVenueWithinOperatingHours(list);
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Boolean.valueOf(zIsVenueWithinOperatingHours));
        return mutableLiveData;
    }

    private LiveData<List<VenueOperatingHours>> getDeskOperatingHours() {
        return DCLDatabaseManager.getInstance().getFrontDB().scheduleTimeDao().getVenueOperatingHoursByVenueIdAndDateLiveData(RemoteConfig.getInstance().getFutureCruisePlanningDeskVenueId(), OnBoardDateUtils.formatCurrentLocalDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long calculateCacheDuration() {
        int vacationPlanningQueuePosition = this.guestData.getVacationPlanningQueuePosition();
        if (vacationPlanningQueuePosition < 0) {
            return CACHE_DURATION_NOT_IN_QUEUE_MILLIS;
        }
        if (vacationPlanningQueuePosition > 10) {
            return CACHE_DURATION_IN_QUEUE_LONG_MILLIS;
        }
        return CACHE_DURATION_IN_QUEUE_SHORT_MILLIS;
    }

    public LiveData<AddToQueueResource> addGuestToQueue() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(AddToQueueResource.loading());
        VoyageData voyageData = VoyageData.getInstance();
        if (OnBoardDateUtils.isValid(voyageData.getEmbarkationDate(), voyageData.getDebarkationDate())) {
            MegalodonClient.getInstance().addToVacationPlanningDeskQueue(new AnonymousClass1(mutableLiveData));
        }
        return mutableLiveData;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$1, reason: invalid class name */
    class AnonymousClass1 extends MegalodonCallback<PositionInLine> {
        final /* synthetic */ MutableLiveData val$result;

        AnonymousClass1(final MutableLiveData val$result) {
            this.val$result = val$result;
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseSuccess(PositionInLine positionInLine, boolean fromCache) {
            VacationPlanningDeskRepository.this.guestData.setVacationPlanningQueuePosition(positionInLine.getPosition());
            VacationPlanningDeskRepository.this.cacheControl.validateCache();
            VacationPlanningDeskRepository.this.cacheControl.setCacheDuration(VacationPlanningDeskRepository.this.calculateCacheDuration());
            postDelayResult(AddToQueueResource.success(positionInLine));
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseError(int errorCode) {
            if (errorCode == 401) {
                DclApplication.getInstance().clearAppData();
                return;
            }
            if (errorCode == 403) {
                postDelayResult(AddToQueueResource.errorGuestNotEligible());
            } else if (errorCode == 423) {
                postDelayResult(AddToQueueResource.errorPlanningDeskClosed());
            } else {
                postDelayResult(AddToQueueResource.errorOther());
            }
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onFailure(Exception e) {
            postDelayResult(AddToQueueResource.errorOther());
        }

        private void postDelayResult(final AddToQueueResource resource) {
            Handler handler = new Handler();
            final MutableLiveData mutableLiveData = this.val$result;
            handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    mutableLiveData.setValue(resource);
                }
            }, 2000L);
        }
    }

    public LiveData<RemoveFromQueueResource> attemptToRemoveFromQueue() {
        final LiveData<List<VenueOperatingHours>> deskOperatingHours = getDeskOperatingHours();
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(deskOperatingHours, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VacationPlanningDeskRepository.$r8$lambda$UEYji84lJjz8agjFWJgOOtQRop8(mediatorLiveData, deskOperatingHours, (List) obj);
            }
        });
        return mediatorLiveData;
    }

    public static /* synthetic */ void $r8$lambda$UEYji84lJjz8agjFWJgOOtQRop8(MediatorLiveData mediatorLiveData, LiveData liveData, List list) {
        mediatorLiveData.removeSource(liveData);
        Date debarkationDate = VoyageData.getInstance().getDebarkationDate();
        if (OnBoardDateUtils.isLastDay(debarkationDate)) {
            mediatorLiveData.setValue(RemoveFromQueueResource.alertCannotRejoin());
            return;
        }
        if (OnBoardDateUtils.isSecondToLastVoyageDay(debarkationDate) && VenueUtils.isVenueClosedRestOfDay(list)) {
            mediatorLiveData.setValue(RemoveFromQueueResource.alertCannotRejoin());
        } else if (!VenueUtils.isVenueWithinOperatingHours(list)) {
            mediatorLiveData.setValue(RemoveFromQueueResource.alertCanRejoinLater());
        } else {
            mediatorLiveData.setValue(RemoveFromQueueResource.alertCanRejoinNow());
        }
    }

    public LiveData<RemoveFromQueueResource> removeFromQueue() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(RemoveFromQueueResource.loading());
        VoyageData voyageData = VoyageData.getInstance();
        if (OnBoardDateUtils.isValid(voyageData.getEmbarkationDate(), voyageData.getDebarkationDate())) {
            MegalodonClient.getInstance().removeMeFromQueue(new AnonymousClass2(mutableLiveData));
        }
        return mutableLiveData;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$2, reason: invalid class name */
    class AnonymousClass2 extends MegalodonCallback<ResponseBody> {
        final /* synthetic */ MutableLiveData val$result;

        AnonymousClass2(final MutableLiveData val$result) {
            this.val$result = val$result;
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseSuccess(ResponseBody responseBody, boolean fromCache) {
            onSuccess();
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onResponseError(int errorCode) {
            if (errorCode == 401) {
                DclApplication.getInstance().clearAppData();
            } else if (errorCode == 404) {
                onSuccess();
            } else {
                onError();
            }
        }

        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
        public void onFailure(Exception e) {
            onError();
        }

        private void onSuccess() {
            VacationPlanningDeskRepository.this.guestData.setVacationPlanningQueuePosition(-1);
            VacationPlanningDeskRepository.this.cacheControl.validateCache();
            VacationPlanningDeskRepository.this.cacheControl.setCacheDuration(VacationPlanningDeskRepository.this.calculateCacheDuration());
            postDelayResult(RemoveFromQueueResource.success());
        }

        private void onError() {
            postDelayResult(RemoveFromQueueResource.error(new PositionInLine(VacationPlanningDeskRepository.this.guestData.getVacationPlanningQueuePosition())));
        }

        private void postDelayResult(final RemoveFromQueueResource resource) {
            Handler handler = new Handler();
            final MutableLiveData mutableLiveData = this.val$result;
            handler.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    mutableLiveData.setValue(resource);
                }
            }, 2000L);
        }
    }

    public LiveData<CheckPositionInQueueResource> checkPositionInQueue() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<PositionInLine> liveDataFetchPositionInQueueFromCache = fetchPositionInQueueFromCache();
        mediatorLiveData.addSource(liveDataFetchPositionInQueueFromCache, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$checkPositionInQueue$3(mediatorLiveData, liveDataFetchPositionInQueueFromCache, (PositionInLine) obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkPositionInQueue$3(final MediatorLiveData mediatorLiveData, LiveData liveData, PositionInLine positionInLine) {
        mediatorLiveData.removeSource(liveData);
        if (positionInLine != null) {
            if (positionInLine.isPositionValid()) {
                mediatorLiveData.setValue(CheckPositionInQueueResource.successGuestPositionInQueue(positionInLine));
            } else {
                mediatorLiveData.setValue(CheckPositionInQueueResource.successGuestNotInQueue());
            }
            if (this.cacheControl.isCacheValid()) {
                return;
            }
            final LiveData<CheckPositionInQueueResource> liveDataFetchPositionInQueueFromRemote = fetchPositionInQueueFromRemote();
            mediatorLiveData.addSource(liveDataFetchPositionInQueueFromRemote, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    VacationPlanningDeskRepository.$r8$lambda$rqfh08E43Vgk2X5LgSj6nYwrskE(mediatorLiveData, liveDataFetchPositionInQueueFromRemote, (CheckPositionInQueueResource) obj);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$rqfh08E43Vgk2X5LgSj6nYwrskE(MediatorLiveData mediatorLiveData, LiveData liveData, CheckPositionInQueueResource checkPositionInQueueResource) {
        mediatorLiveData.removeSource(liveData);
        mediatorLiveData.setValue(checkPositionInQueueResource);
    }

    private LiveData<PositionInLine> fetchPositionInQueueFromCache() {
        PositionInLine positionInLine = new PositionInLine();
        positionInLine.setPosition(this.guestData.getVacationPlanningQueuePosition());
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(positionInLine);
        return mutableLiveData;
    }

    private LiveData<CheckPositionInQueueResource> fetchPositionInQueueFromRemote() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        VoyageData voyageData = VoyageData.getInstance();
        if (OnBoardDateUtils.isValid(voyageData.getEmbarkationDate(), voyageData.getDebarkationDate())) {
            MegalodonClient.getInstance().getGuestPositionInLine(new MegalodonCallback<PositionInLine>() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.VacationPlanningDeskRepository.3
                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onResponseSuccess(PositionInLine positionInLine, boolean fromCache) {
                    VacationPlanningDeskRepository.this.guestData.setVacationPlanningQueuePosition(positionInLine.getPosition());
                    if (!fromCache) {
                        VacationPlanningDeskRepository.this.cacheControl.validateCache();
                    }
                    VacationPlanningDeskRepository.this.cacheControl.setCacheDuration(VacationPlanningDeskRepository.this.calculateCacheDuration());
                    mutableLiveData.setValue(CheckPositionInQueueResource.successGuestPositionInQueue(positionInLine));
                }

                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onResponseError(int errorCode) {
                    if (errorCode == 401) {
                        DclApplication.getInstance().clearAppData();
                        return;
                    }
                    if (errorCode == 404) {
                        VacationPlanningDeskRepository.this.guestData.setVacationPlanningQueuePosition(-1);
                        VacationPlanningDeskRepository.this.cacheControl.validateCache();
                        VacationPlanningDeskRepository.this.cacheControl.setCacheDuration(VacationPlanningDeskRepository.this.calculateCacheDuration());
                        mutableLiveData.setValue(CheckPositionInQueueResource.successGuestNotInQueue());
                        return;
                    }
                    VacationPlanningDeskRepository.this.cacheControl.invalidateCache();
                    mutableLiveData.setValue(CheckPositionInQueueResource.error());
                }

                @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                public void onFailure(Exception e) {
                    VacationPlanningDeskRepository.this.cacheControl.invalidateCache();
                    mutableLiveData.setValue(CheckPositionInQueueResource.error());
                }
            });
        }
        return mutableLiveData;
    }

    public boolean isCacheValid() {
        return this.cacheControl.isCacheValid();
    }

    public long getCacheTime() {
        return this.cacheControl.getCacheTime();
    }

    public long getCacheDuration() {
        return this.cacheControl.getCacheDuration();
    }

    public void invalidatePositionCache() {
        this.guestData.setVacationPlanningQueuePosition(-1);
        this.cacheControl.invalidateCache();
    }
}
