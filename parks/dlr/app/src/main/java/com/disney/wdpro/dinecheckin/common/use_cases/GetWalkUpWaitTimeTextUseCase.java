package com.disney.wdpro.dinecheckin.common.use_cases;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.model.WalkUpWaitTimeText;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086\u0002¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/use_cases/GetWalkUpWaitTimeTextUseCase;", "", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "invoke", "Lcom/disney/wdpro/dinecheckin/common/use_cases/model/WalkUpWaitTimeText;", "walkUpSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "waitTimeInMinutes", "", "distanceInMeters", "", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/disney/wdpro/dinecheckin/common/use_cases/model/WalkUpWaitTimeText;", "fromSession", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetWalkUpWaitTimeTextUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CheckInSession checkInSession;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @Inject
    public GetWalkUpWaitTimeTextUseCase(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        this.copyProvider = dineCheckInCopyProvider;
        this.checkInSession = checkInSession;
    }

    @NotNull
    public final WalkUpWaitTimeText fromSession(int waitTimeInMinutes) {
        return invoke(this.checkInSession.getLocationSettingsResponse().getWalkupSettings(), Integer.valueOf(waitTimeInMinutes), this.checkInSession.getWalkUpDistanceInMeters());
    }

    @NotNull
    public final WalkUpWaitTimeText invoke(@Nullable WalkUpSettings walkUpSettings, @Nullable Integer waitTimeInMinutes, @Nullable Float distanceInMeters) {
        if (walkUpSettings == null || waitTimeInMinutes == null || distanceInMeters == null) {
            return waitTimeInMinutes != null ? new WalkUpWaitTimeText(String.valueOf(waitTimeInMinutes.intValue()), this.copyProvider.getWaitTimeEstimatedUnit()) : new WalkUpWaitTimeText("", null, 2, null);
        }
        return (distanceInMeters.floatValue() > ((float) walkUpSettings.getDistanceInMetersWalkUpFlowNow()) || waitTimeInMinutes.intValue() > walkUpSettings.getWaitTimeNowInMinutes()) ? new WalkUpWaitTimeText(String.valueOf(waitTimeInMinutes.intValue()), this.copyProvider.getWaitTimeEstimatedUnit()) : new WalkUpWaitTimeText(this.copyProvider.getEstimatedWaitTimeNow(), null, 2, null);
    }
}
