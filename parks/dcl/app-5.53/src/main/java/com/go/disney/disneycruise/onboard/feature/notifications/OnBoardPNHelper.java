package com.go.disney.disneycruise.onboard.feature.notifications;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentScope;
import com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardPNHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardComponentScope
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/notifications/OnBoardPNHelper;", "", "onBoardPNRepository", "Lcom/go/disney/disneycruise/onboard/repositories/OnBoardPNRepository;", "<init>", "(Lcom/go/disney/disneycruise/onboard/repositories/OnBoardPNRepository;)V", "trackPushNotificationReceived", "", "notificationData", "Lcom/go/disney/disneycruise/braze/DclPushNotificationData;", "trackPushNotificationTapped", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnBoardPNHelper {
    private final OnBoardPNRepository onBoardPNRepository;

    @Inject
    public OnBoardPNHelper(OnBoardPNRepository onBoardPNRepository) {
        Intrinsics.checkNotNullParameter(onBoardPNRepository, "onBoardPNRepository");
        this.onBoardPNRepository = onBoardPNRepository;
    }

    public final void trackPushNotificationReceived(DclPushNotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        this.onBoardPNRepository.trackNotificationReceived(notificationData);
    }

    public final void trackPushNotificationTapped(DclPushNotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        this.onBoardPNRepository.trackNotificationTapped(notificationData);
    }
}
